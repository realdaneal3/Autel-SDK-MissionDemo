package com.autel.base.proguard;

import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.arthenica.ffmpegkit.ReturnCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.HeartbeatProcessor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/t1.class */
public final class t1 implements k0 {
    public String c;
    public String d;
    public String e;
    public String g;
    public String h;
    public int m;
    public String r;
    public String s;
    public String t;
    public q x;
    public final LinkedBlockingQueue<a> a = new LinkedBlockingQueue<>();
    public final ExecutorService b = Executors.newSingleThreadExecutor();
    public String f = ".mp4";
    public long i = 0;
    public long j = 0;
    public long k = 0;
    public int l = 2000;
    public long n = 30000;
    public long o = 0;
    public boolean p = false;
    public boolean q = false;
    public int u = 0;
    public l0 v = null;
    public boolean w = false;
    public int y = 0;
    public boolean z = false;
    public long A = 0;
    public final Thread B = new Thread(this::g);
    public final Thread C = new Thread(this::h);

    /* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/t1$a.class */
    public static final class a {
        public final boolean a;
        public final int b;
        public final byte[] c;

        public a(boolean z, int i, byte[] bArr) {
            this.a = z;
            this.b = i;
            this.c = bArr;
        }
    }

    public t1(int i) {
        this.c = "video.mp4";
        this.d = "record";
        this.e = "record_video";
        this.m = 0;
        this.m = i;
        if (i == 16110) {
            this.c = "vl_video.mp4";
            this.d = "VL_tmp_pr";
            this.e = "vl_video";
        } else if (i == 16115) {
            this.c = "nv_video.mp4";
            this.d = "nv_tmp_pr";
            this.e = "NV_record_video";
        }
        this.x = new q();
    }

    private void h() throws IOException {
        StringBuilder sbAppend;
        String str;
        while (this.p) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (System.currentTimeMillis() - this.A > HeartbeatProcessor.TIMEOUT_DRONE) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                long availableBlocksLong = (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1048576;
                SDKLog.i("APLAYER", "availableSpare = " + availableBlocksLong);
                long j = 0;
                try {
                    String str2 = this.s;
                    if (1 == this.y) {
                        sbAppend = new StringBuilder().append(this.d);
                        str = ".h265";
                    } else {
                        sbAppend = new StringBuilder().append(this.d);
                        str = ".h264";
                    }
                    File file = new File(str2, sbAppend.append(str).toString());
                    long jAvailable = 0;
                    if (file.exists()) {
                        jAvailable = r0.available() / 1048576;
                        new FileInputStream(file).close();
                    }
                    SDKLog.i("APLAYER", "getFileSize:" + jAvailable);
                    j = jAvailable;
                } catch (Exception unused) {
                    SDKLog.e("APLAYER_ERROR", "Failed to check file size");
                }
                if (availableBlocksLong < j + 500) {
                    a(3);
                }
                this.A = System.currentTimeMillis();
            }
            if (this.w) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                SDKLog.d("APLAYER", "mFinishCurrentPreRecord begin");
                c(true);
                SDKLog.d("APLAYER", "mFinishCurrentPreRecord ut: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
                this.w = false;
            }
            boolean z = true;
            try {
                a aVarPoll = this.a.poll();
                if (aVarPoll != null) {
                    boolean z2 = aVarPoll.a;
                    byte[] bArr = aVarPoll.c;
                    if (aVarPoll.b != this.y) {
                        if (this.q) {
                            a(false);
                        }
                        f();
                        c(false);
                        if (2 == this.u) {
                            a(4);
                            this.z = true;
                        }
                        this.y = aVarPoll.b;
                    }
                    if (z2) {
                        SDKLog.d("APLAYER", "is frame is i frame  : " + z2);
                    }
                    if (this.q && System.currentTimeMillis() - this.k > this.n && z2) {
                        SDKLog.d("APLAYER", " next cache video  mCacheDuration: " + this.n);
                        a(true);
                    }
                    e();
                    if (z2) {
                        SDKLog.d("APLAYER", "is start record ? " + this.q);
                    }
                    if (!this.q && z2 && this.p) {
                        i();
                    }
                    if (this.z && z2) {
                        if (2 == this.u) {
                            c(this.t);
                        }
                        this.z = false;
                    }
                    a(bArr);
                    this.o = System.currentTimeMillis();
                } else {
                    if (this.q && System.currentTimeMillis() - this.o > 6000) {
                        SDKLog.d("APLAYER", "get data timeout, finish cache video");
                        a(false);
                        if (2 == this.u) {
                            a(2);
                        }
                        c(true);
                    }
                    z = false;
                }
            } catch (Exception e) {
                if (System.currentTimeMillis() - this.j > this.l) {
                    SDKLog.e("APLAYER_ERROR", p0.a("read frame Interrupted!!! error:").append(e.getMessage()).toString());
                    this.j = System.currentTimeMillis();
                }
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (9 > jCurrentTimeMillis3 && !z) {
                SystemClock.sleep(Math.min(10L, 9 - jCurrentTimeMillis3));
            }
        }
        SDKLog.d("APLAYER", "read frame thread stop !");
    }

    private void g() throws IOException {
        boolean z = false;
        if (System.currentTimeMillis() - this.k > 30000) {
            z = true;
        }
        b(z);
    }

    @Override // com.autel.base.proguard.k0
    public final boolean b() {
        return this.p;
    }

    @Override // com.autel.base.proguard.k0
    public final void a() {
        SDKLog.d("APLAYER", "close video cache ");
        if (this.p) {
            this.p = false;
            if (this.q) {
                this.b.execute(this.B);
                this.q = false;
            }
            this.a.clear();
            this.C.interrupt();
        }
    }

    @Override // com.autel.base.proguard.k0
    public final void b(String str) {
        if (str == null) {
            str = Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        this.r = str;
    }

    @Override // com.autel.base.proguard.k0
    public final void a(String str) {
        if (str == null) {
            str = Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        this.s = str;
        this.t = str;
    }

    @Override // com.autel.base.proguard.k0
    public final boolean a(l0 l0Var) {
        SDKLog.d("APLAYER", "startPreRecordVideo 00000");
        if (this.u != 0) {
            return false;
        }
        SDKLog.d("APLAYER", "startPreRecordVideo ");
        this.u = 1;
        this.v = l0Var;
        return true;
    }

    @Override // com.autel.base.proguard.k0
    public final boolean c() {
        if (2 != this.u) {
            return false;
        }
        SDKLog.d("APLAYER", "stopPreRecordVideo ");
        this.w = true;
        return true;
    }

    @Override // com.autel.base.proguard.k0
    public final int d() {
        return this.m;
    }

    public final void i() {
        String str;
        SDKLog.d("APLAYER", "start cache video");
        this.q = true;
        this.g = this.h;
        q qVar = this.x;
        String str2 = this.r;
        int i = this.y;
        qVar.getClass();
        if (TextUtils.isEmpty(str2)) {
            str = null;
        } else {
            File file = new File(str2);
            if (!file.exists() || !file.isDirectory()) {
                file.mkdirs();
            }
            String str3 = 1 == i ? ".h265" : ".h264";
            String str4 = qVar.d;
            if (str4 == null || !str4.equals("vl_tmp_a" + str3)) {
                qVar.d = e.a("vl_tmp_a", str3);
                qVar.e = e.a("vl_tmp_b", str3);
            } else {
                qVar.d = e.a("vl_tmp_b", str3);
                qVar.e = e.a("vl_tmp_a", str3);
            }
            File file2 = new File(str2, qVar.d);
            if (file2.exists()) {
                file2.delete();
            }
            try {
                if (file2.createNewFile()) {
                    qVar.a = new FileOutputStream(file2);
                } else {
                    SDKLog.e("APLAYER_ERROR", "create cache file error");
                }
                if (qVar.e != null) {
                    File file3 = new File(str2, qVar.e);
                    if (qVar.f) {
                        qVar.f = false;
                        if (file3.exists()) {
                            file3.delete();
                        }
                    } else if (file3.exists()) {
                        try {
                            qVar.b = new FileOutputStream(file3, true);
                        } catch (IOException e) {
                            SDKLog.e("APLAYER_ERROR", p0.a("open output stream exception happened!!! e:").append(e.getMessage()).toString());
                        }
                    }
                }
                str = qVar.d;
            } catch (IOException e2) {
                SDKLog.e("APLAYER_ERROR", p0.a("create file exception happened!!! error:").append(e2.getMessage()).toString());
                str = null;
            }
        }
        this.h = str;
        this.k = System.currentTimeMillis();
    }

    public final void e() throws IOException {
        boolean zA;
        if (1 == this.u) {
            SDKLog.d("APLAYER", "copyToPreRecordBuff !!!");
            String str = this.r;
            String str2 = this.g;
            String str3 = str2;
            if (str2 == null) {
                str3 = this.h;
            }
            File file = new File(str, str3);
            String str4 = 1 == this.y ? ".h265" : ".h264";
            File file2 = new File(this.s, this.d + str4);
            try {
                this.x.getClass();
                FileInputStream fileInputStream = new FileInputStream(file);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                byte[] bArr = new byte[8388608];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i);
                    }
                }
                fileOutputStream.close();
                fileInputStream.close();
                zA = this.x.a(this.s, this.d + str4);
            } catch (Exception unused) {
                SDKLog.e("APLAYER", "copyToPreRecordBuff failed!!!");
                a(5);
                zA = false;
            }
            if (zA) {
                this.u = 2;
            } else {
                file2.delete();
                this.u = 0;
            }
        }
    }

    public final void a(int i) {
        l0 l0Var;
        switch (i) {
            case 0:
                l0 l0Var2 = this.v;
                l0Var = l0Var2;
                if (l0Var2 == null) {
                    return;
                }
                break;
            case 1:
                l0 l0Var3 = this.v;
                l0Var = l0Var3;
                if (l0Var3 == null) {
                    return;
                }
                break;
            case 2:
                l0 l0Var4 = this.v;
                l0Var = l0Var4;
                if (l0Var4 == null) {
                    return;
                }
                break;
            case 3:
                l0 l0Var5 = this.v;
                l0Var = l0Var5;
                if (l0Var5 == null) {
                    return;
                }
                break;
            case 4:
                l0 l0Var6 = this.v;
                l0Var = l0Var6;
                if (l0Var6 == null) {
                    return;
                }
                break;
            case 5:
                l0 l0Var7 = this.v;
                l0Var = l0Var7;
                if (l0Var7 == null) {
                    return;
                }
                break;
            default:
                return;
        }
        l0Var.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r6) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.base.proguard.t1.b(boolean):void");
    }

    public final void a(boolean z) throws IOException {
        if (this.q) {
            this.q = false;
            if (!z && System.currentTimeMillis() - this.k > 30000) {
                z = true;
            }
            b(z);
            SDKLog.d("APLAYER", "reset start record : " + this.q);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0082 -> B:26:0x0098). Please report as a decompilation issue!!! */
    public final void c(String str) {
        q qVar = this.x;
        int i = this.y;
        qVar.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        File file2 = new File(str, e.a("VL_tmp_pr", 1 == i ? ".h265" : ".h264"));
        if (file2.exists()) {
            file2.delete();
        }
        try {
            if (file2.createNewFile()) {
                qVar.c = new FileOutputStream(file2);
            } else {
                SDKLog.e("APLAYER_ERROR", "create pre record file error");
            }
        } catch (IOException e) {
            SDKLog.e("APLAYER_ERROR", p0.a("create pre record file exception happened!!! error:").append(e.getMessage()).toString());
        }
    }

    public final void f() {
        if (this.g != null) {
            File file = new File(this.r, this.g);
            if (file.exists()) {
                file.delete();
            }
            this.g = null;
        }
        if (this.h != null) {
            File file2 = new File(this.r, this.h);
            if (file2.exists()) {
                file2.delete();
            }
            this.h = null;
        }
    }

    @Override // com.autel.base.proguard.k0
    public final void a(long j) {
        SDKLog.d("APLAYER", "open video cache ");
        if (j > 0) {
            this.n = j;
        }
        if (j >= 29000 && j <= 31000) {
            this.n = 29000L;
        }
        this.p = true;
        this.a.clear();
        this.b.execute(this.C);
    }

    @Override // com.autel.base.proguard.k0
    public final void a(g1 g1Var) {
        if (this.p) {
            if (this.a.offer(new a(g1Var.a(), g1Var.g, g1Var.a)) || System.currentTimeMillis() - this.i <= this.l) {
                return;
            }
            SDKLog.e("APLAYER_ERROR", p0.a("push frame data error ").append(this.a.size()).toString());
            this.i = System.currentTimeMillis();
        }
    }

    public final boolean a(File file, String str, String str2) {
        File file2 = new File(str);
        if (!file2.exists() || !file2.isDirectory()) {
            file2.mkdirs();
        }
        File file3 = new File(str, str2);
        if (file3.exists()) {
            file3.delete();
        }
        String string = p0.a("-r 30 -i ").append(file.getAbsolutePath()).append(" -pix_fmt yuv420p -vcodec copy -f mp4 ").append(file3.getAbsolutePath()).toString();
        SDKLog.d("APLAYER", "ffmpeg common : " + string);
        SDKLog.d("APLAYER", "origin file size : " + file.length());
        FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(string);
        if (ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
            SDKLog.d("APLAYER", p0.a("to mp4 file success!!").append(file3.getAbsolutePath()).toString());
            return true;
        }
        SDKLog.w("APLAYER_WARN", p0.a("ffmpeg mp4 error : ").append(fFmpegSessionExecute.getOutput()).toString());
        file3.delete();
        return false;
    }

    public final void c(boolean z) throws IOException {
        if (2 != this.u) {
            return;
        }
        String str = this.e + new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date()) + this.f;
        String str2 = this.t;
        q qVar = this.x;
        FileOutputStream fileOutputStream = qVar.c;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.flush();
                qVar.c.close();
                qVar.c = null;
            } catch (IOException e) {
                SDKLog.w("APLAYER_WARN", p0.a("finishVideoPreRecord 1111111 close output stream error , ").append(e.getMessage()).toString());
            }
        }
        String str3 = 1 == this.y ? ".h265" : ".h264";
        File file = new File(str2, this.d + str3);
        if (file.exists() && file.length() > 0) {
            SDKLog.d("APLAYER", "finishVideoPreRecord, fileName:" + str);
            if (a(file, str2, str)) {
                file.delete();
                a(0);
            } else {
                file.renameTo(new File(str2 + "/" + str.replace(".mp4", str3)));
                a(1);
            }
        }
        if (z) {
            this.u = 0;
        }
    }

    public final void a(byte[] bArr) throws IOException {
        q qVar = this.x;
        FileOutputStream fileOutputStream = qVar.b;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.write(bArr);
                qVar.b.flush();
            } catch (IOException e) {
                if (System.currentTimeMillis() - qVar.g > 2000) {
                    SDKLog.e("APLAYER_ERROR", p0.a("write frame data to prebuffer error : ").append(e.getMessage()).toString());
                    qVar.g = System.currentTimeMillis();
                }
            }
        }
        FileOutputStream fileOutputStream2 = qVar.a;
        if (fileOutputStream2 != null) {
            try {
                fileOutputStream2.write(bArr);
                qVar.a.flush();
            } catch (IOException e2) {
                if (System.currentTimeMillis() - qVar.h > 2000) {
                    SDKLog.e("APLAYER_ERROR", p0.a("write frame data to current buffer error : ").append(e2.getMessage()).toString());
                    qVar.h = System.currentTimeMillis();
                }
            }
        }
        FileOutputStream fileOutputStream3 = qVar.c;
        if (fileOutputStream3 != null) {
            try {
                fileOutputStream3.write(bArr);
                qVar.c.flush();
                SDKLog.d("APLAYER", "write frame data");
            } catch (IOException e3) {
                if (System.currentTimeMillis() - qVar.i > 2000) {
                    SDKLog.e("APLAYER_ERROR", p0.a("failed to write to pre record buf error : ").append(e3.getMessage()).toString());
                    qVar.i = System.currentTimeMillis();
                }
            }
        }
    }
}
