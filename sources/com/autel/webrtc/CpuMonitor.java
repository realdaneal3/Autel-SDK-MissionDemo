package com.autel.webrtc;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.autel.base.proguard.w;
import com.autel.drone.sdk.log.SDKLog;
import de.tavendo.autobahn.WebSocket;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@TargetApi(19)
/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/CpuMonitor.class */
class CpuMonitor {
    private static final String TAG = "CpuMonitor";
    private static final int MOVING_AVERAGE_SAMPLES = 5;
    private static final int CPU_STAT_SAMPLE_PERIOD_MS = 2000;
    private static final int CPU_STAT_LOG_PERIOD_MS = 6000;
    private final Context appContext;
    private final MovingAverage userCpuUsage;
    private final MovingAverage systemCpuUsage;
    private final MovingAverage totalCpuUsage;
    private final MovingAverage frequencyScale;

    @Nullable
    private ScheduledExecutorService executor;
    private long lastStatLogTimeMs;
    private long[] cpuFreqMax;
    private int cpusPresent;
    private int actualCpusPresent;
    private boolean initialized;
    private boolean cpuOveruse;
    private String[] maxPath;
    private String[] curPath;
    private double[] curFreqScales;

    @Nullable
    private ProcStat lastProcStat;

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/CpuMonitor$MovingAverage.class */
    public static class MovingAverage {
        private final int size;
        private double sum;
        private double currentValue;
        private double[] circBuffer;
        private int circBufferIndex;

        public MovingAverage(int i) {
            if (i <= 0) {
                throw new AssertionError("Size value in MovingAverage ctor should be positive.");
            }
            this.size = i;
            this.circBuffer = new double[i];
        }

        public void reset() {
            Arrays.fill(this.circBuffer, 0.0d);
            this.circBufferIndex = 0;
            this.sum = 0.0d;
            this.currentValue = 0.0d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void addValue(double d) {
            double d2 = this.sum;
            double[] dArr = this.circBuffer;
            int i = this.circBufferIndex;
            this.sum = d2 - dArr[i];
            int i2 = i + 1;
            this.circBufferIndex = i2;
            dArr[i] = d;
            this.currentValue = d;
            this.sum = this + d;
            if (i2 >= this.size) {
                this.circBufferIndex = 0;
            }
        }

        public double getCurrent() {
            return this.currentValue;
        }

        public double getAverage() {
            return this.sum / this.size;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/CpuMonitor$ProcStat.class */
    public static class ProcStat {
        public final long userTime;
        public final long systemTime;
        public final long idleTime;

        public ProcStat(long j, long j2, long j3) {
            this.userTime = j;
            this.systemTime = j2;
            this.idleTime = j3;
        }
    }

    public static boolean isSupported() {
        int i = Build.VERSION.SDK_INT;
        return i >= 19 && i < 24;
    }

    public CpuMonitor(Context context) {
        if (!isSupported()) {
            throw new RuntimeException("CpuMonitor is not supported on this Android version.");
        }
        SDKLog.d(TAG, "CpuMonitor ctor.");
        this.appContext = context.getApplicationContext();
        this.userCpuUsage = new MovingAverage(5);
        this.systemCpuUsage = new MovingAverage(5);
        this.totalCpuUsage = new MovingAverage(5);
        this.frequencyScale = new MovingAverage(5);
        this.lastStatLogTimeMs = SystemClock.elapsedRealtime();
        scheduleCpuUtilizationTask();
    }

    private void scheduleCpuUtilizationTask() {
        ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.executor = null;
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.executor = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new Runnable() { // from class: com.autel.webrtc.CpuMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                CpuMonitor.this.cpuUtilizationTask();
            }
        }, 0L, 2000L, TimeUnit.MILLISECONDS);
    }

    private void cpuUtilizationTask() {
        if (!sampleCpuUtilization() || SystemClock.elapsedRealtime() - this.lastStatLogTimeMs < 6000) {
            return;
        }
        this.lastStatLogTimeMs = SystemClock.elapsedRealtime();
        SDKLog.d(TAG, getStatString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.Scanner] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.FileInputStream, java.io.InputStream] */
    private void init() {
        Throwable fileInputStream;
        try {
            fileInputStream = new FileInputStream("/sys/devices/system/cpu/present");
        } catch (FileNotFoundException unused) {
            SDKLog.e(TAG, "Cannot do CPU stats since /sys/devices/system/cpu/present is missing");
        } catch (IOException unused2) {
            SDKLog.e(TAG, "Error closing file");
        } catch (Exception unused3) {
            SDKLog.e(TAG, "Cannot do CPU stats due to /sys/devices/system/cpu/present parsing problem");
        }
        try {
            InputStreamReader inputStreamReader = new InputStreamReader((InputStream) fileInputStream, Charset.forName(WebSocket.UTF8_ENCODING));
            try {
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    Scanner scannerUseDelimiter = new Scanner(bufferedReader).useDelimiter("[-\n]");
                    try {
                        scannerUseDelimiter.nextInt();
                        this.cpusPresent = scannerUseDelimiter.nextInt() + 1;
                        scannerUseDelimiter.close();
                        scannerUseDelimiter.close();
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                        int i = this.cpusPresent;
                        this.cpuFreqMax = new long[i];
                        this.maxPath = new String[i];
                        this.curPath = new String[i];
                        this.curFreqScales = new double[i];
                        for (int i2 = 0; i2 < this.cpusPresent; i2++) {
                            this.cpuFreqMax[i2] = 0;
                            this.curFreqScales[i2] = 0.0d;
                            this.maxPath[i2] = w.a("/sys/devices/system/cpu/cpu", i2, "/cpufreq/cpuinfo_max_freq");
                            this.curPath[i2] = w.a("/sys/devices/system/cpu/cpu", i2, "/cpufreq/scaling_cur_freq");
                        }
                        this.lastProcStat = new ProcStat(0L, 0L, 0L);
                        resetStat();
                        this.initialized = true;
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                fileInputStream = fileInputStream;
                fileInputStream.close();
            } catch (Throwable th2) {
                th2.addSuppressed(fileInputStream);
            }
            throw th;
        }
    }

    private synchronized void resetStat() {
        this.userCpuUsage.reset();
        this.systemCpuUsage.reset();
        this.totalCpuUsage.reset();
        this.frequencyScale.reset();
        this.lastStatLogTimeMs = SystemClock.elapsedRealtime();
    }

    private int getBatteryLevel() {
        int intExtra = 0;
        int intExtra2 = this.appContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("scale", 100);
        if (intExtra2 > 0) {
            intExtra = (int) ((r0.getIntExtra("level", 0) * 100.0f) / intExtra2);
        }
        return intExtra;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.autel.webrtc.CpuMonitor$ProcStat, long] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.autel.webrtc.CpuMonitor, double] */
    private synchronized boolean sampleCpuUtilization() {
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        if (!this.initialized) {
            init();
        }
        if (this.cpusPresent == 0) {
            return false;
        }
        this.actualCpusPresent = 0;
        for (int i = 0; i < this.cpusPresent; i++) {
            long j4 = 0;
            this.curFreqScales[i] = 0.0d;
            long[] jArr = this.cpuFreqMax;
            if (jArr[i] == 0) {
                long freqFromFile = readFreqFromFile(this.maxPath[i]);
                if (freqFromFile > 0) {
                    SDKLog.d(TAG, "Core " + i + ". Max frequency: " + freqFromFile);
                    j4 = freqFromFile;
                    this.cpuFreqMax[i] = j4;
                    this.maxPath[i] = null;
                    j = freqFromFile;
                }
            } else {
                j = jArr[i];
            }
            long freqFromFile2 = readFreqFromFile(this.curPath[i]);
            if (freqFromFile2 != 0 || j != 0) {
                if (freqFromFile2 > 0) {
                    this.actualCpusPresent++;
                }
                j2 += freqFromFile2;
                j3 += j;
                if (j > 0) {
                    this.curFreqScales[i] = freqFromFile2 / j;
                }
            }
        }
        if (j2 == 0 || j3 == 0) {
            SDKLog.e(TAG, "Could not read max or current frequency for any CPU");
            return false;
        }
        double current = j2 / j3;
        if (this.frequencyScale.getCurrent() > 0.0d) {
            current = (this.frequencyScale.getCurrent() + current) * 0.5d;
        }
        ProcStat procStat = readProcStat();
        if (procStat == null) {
            return false;
        }
        double d = current;
        long j5 = procStat.userTime;
        ?? r2 = this.lastProcStat;
        long j6 = j5 - r2.userTime;
        long j7 = procStat.systemTime - r2.systemTime;
        long j8 = j6 + j7 + (procStat.idleTime - r2.idleTime);
        if (d == 0.0d || j8 == 0) {
            return false;
        }
        this.frequencyScale.addValue(current);
        ?? r3 = (double) r2;
        double d2 = j8;
        double d3 = r3 / d2;
        this.userCpuUsage.addValue(d3);
        this.systemCpuUsage.addValue(d3);
        this.totalCpuUsage.addValue((d3 + (j7 / d2)) * current);
        r3.lastProcStat = procStat;
        return true;
    }

    private int doubleToPercent(double d) {
        return (int) ((d * 100.0d) + 0.5d);
    }

    private synchronized String getStatString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CPU User: ").append(doubleToPercent(this.userCpuUsage.getCurrent())).append("/").append(doubleToPercent(this.userCpuUsage.getAverage())).append(". System: ").append(doubleToPercent(this.systemCpuUsage.getCurrent())).append("/").append(doubleToPercent(this.systemCpuUsage.getAverage())).append(". Freq: ").append(doubleToPercent(this.frequencyScale.getCurrent())).append("/").append(doubleToPercent(this.frequencyScale.getAverage())).append(". Total usage: ").append(doubleToPercent(this.totalCpuUsage.getCurrent())).append("/").append(doubleToPercent(this.totalCpuUsage.getAverage())).append(". Cores: ").append(this.actualCpusPresent);
        sb.append("( ");
        for (int i = 0; i < this.cpusPresent; i++) {
            sb.append(doubleToPercent(this.curFreqScales[i])).append(" ");
        }
        sb.append("). Battery: ").append(getBatteryLevel());
        if (this.cpuOveruse) {
            sb.append(". Overuse.");
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    private long readFreqFromFile(String str) {
        Throwable fileInputStream;
        long j = 0;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (FileNotFoundException unused) {
        } catch (IOException unused2) {
        }
        try {
            InputStreamReader inputStreamReader = new InputStreamReader((InputStream) fileInputStream, Charset.forName(WebSocket.UTF8_ENCODING));
            try {
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    j = parseLong(bufferedReader.readLine());
                    bufferedReader.close();
                    inputStreamReader.close();
                    fileInputStream.close();
                    return j;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                fileInputStream = fileInputStream;
                fileInputStream.close();
            } catch (Throwable th2) {
                th2.addSuppressed(fileInputStream);
            }
            throw th;
        }
    }

    private static long parseLong(String str) throws NumberFormatException {
        long j = 0;
        try {
            j = Long.parseLong(str);
        } catch (NumberFormatException e) {
            SDKLog.e(TAG, "parseLong error.", e);
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v33, types: [long] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Nullable
    private ProcStat readProcStat() {
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        try {
            ?? fileInputStream = new FileInputStream("/proc/stat");
            try {
                fileInputStream = new InputStreamReader((InputStream) fileInputStream, Charset.forName(WebSocket.UTF8_ENCODING));
                try {
                    fileInputStream = new BufferedReader(fileInputStream);
                    try {
                        String[] strArrSplit = fileInputStream.readLine().split("\\s+");
                        int length = strArrSplit.length;
                        if (length >= 5) {
                            j = parseLong(strArrSplit[1]) + parseLong(strArrSplit[2]);
                            j2 = parseLong(strArrSplit[3]);
                            j3 = parseLong(strArrSplit[4]);
                        }
                        if (length >= 8) {
                            long j4 = j2;
                            j += parseLong(strArrSplit[5]);
                            fileInputStream = j4 + parseLong(strArrSplit[6]) + parseLong(strArrSplit[7]);
                            j2 = fileInputStream;
                        }
                        fileInputStream.close();
                        fileInputStream.close();
                        fileInputStream.close();
                        return new ProcStat(j, j2, j3);
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (FileNotFoundException e) {
            SDKLog.e(TAG, "Cannot open /proc/stat for reading", e);
            return null;
        } catch (Exception e2) {
            SDKLog.e(TAG, "Problems parsing /proc/stat", e2);
            return null;
        }
    }

    public void pause() {
        if (this.executor != null) {
            SDKLog.d(TAG, "pause");
            this.executor.shutdownNow();
            this.executor = null;
        }
    }

    public void resume() {
        SDKLog.d(TAG, "resume");
        resetStat();
        scheduleCpuUtilizationTask();
    }

    public synchronized void reset() {
        if (this.executor != null) {
            SDKLog.d(TAG, "reset");
            resetStat();
            this.cpuOveruse = false;
        }
    }

    public synchronized int getCpuUsageCurrent() {
        return doubleToPercent(this.userCpuUsage.getCurrent() + this.systemCpuUsage.getCurrent());
    }

    public synchronized int getCpuUsageAverage() {
        return doubleToPercent(this.userCpuUsage.getAverage() + this.systemCpuUsage.getAverage());
    }

    public synchronized int getFrequencyScaleAverage() {
        return doubleToPercent(this.frequencyScale.getAverage());
    }
}
