package com.autel.webrtc;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import androidx.annotation.Nullable;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.webrtc.util.AppRTCUtils;
import org.webrtc.utils.ThreadUtils;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/AppRTCProximitySensor.class */
public class AppRTCProximitySensor implements SensorEventListener {
    private static final String TAG = "AppRTCProximitySensor";
    private final Runnable onSensorStateListener;
    private final SensorManager sensorManager;
    private final ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();

    @Nullable
    private Sensor proximitySensor = null;
    private boolean lastStateReportIsNear = false;

    public static AppRTCProximitySensor create(Context context, Runnable runnable) {
        return new AppRTCProximitySensor(context, runnable);
    }

    private AppRTCProximitySensor(Context context, Runnable runnable) {
        SDKLog.d(TAG, p0.a(TAG).append(AppRTCUtils.getThreadInfo()).toString());
        this.onSensorStateListener = runnable;
        this.sensorManager = (SensorManager) context.getSystemService("sensor");
    }

    private boolean initDefaultSensor() {
        if (this.proximitySensor != null) {
            return true;
        }
        Sensor defaultSensor = this.sensorManager.getDefaultSensor(8);
        this.proximitySensor = defaultSensor;
        if (defaultSensor == null) {
            return false;
        }
        logProximitySensorInfo();
        return true;
    }

    private void logProximitySensorInfo() {
        if (this.proximitySensor == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("Proximity sensor: ");
        sb.append("name=").append(this.proximitySensor.getName());
        sb.append(", vendor: ").append(this.proximitySensor.getVendor());
        sb.append(", power: ").append(this.proximitySensor.getPower());
        sb.append(", resolution: ").append(this.proximitySensor.getResolution());
        sb.append(", max range: ").append(this.proximitySensor.getMaximumRange());
        sb.append(", min delay: ").append(this.proximitySensor.getMinDelay());
        int i = Build.VERSION.SDK_INT;
        if (i >= 20) {
            sb.append(", type: ").append(this.proximitySensor.getStringType());
        }
        if (i >= 21) {
            sb.append(", max delay: ").append(this.proximitySensor.getMaxDelay());
            sb.append(", reporting mode: ").append(this.proximitySensor.getReportingMode());
            sb.append(", isWakeUpSensor: ").append(this.proximitySensor.isWakeUpSensor());
        }
        SDKLog.d(TAG, sb.toString());
    }

    public boolean start() {
        this.threadChecker.checkIsOnValidThread();
        SDKLog.d(TAG, "start" + AppRTCUtils.getThreadInfo());
        if (!initDefaultSensor()) {
            return false;
        }
        this.sensorManager.registerListener(this, this.proximitySensor, 3);
        return true;
    }

    public void stop() {
        this.threadChecker.checkIsOnValidThread();
        SDKLog.d(TAG, "stop" + AppRTCUtils.getThreadInfo());
        Sensor sensor = this.proximitySensor;
        if (sensor == null) {
            return;
        }
        this.sensorManager.unregisterListener(this, sensor);
    }

    public boolean sensorReportsNearState() {
        this.threadChecker.checkIsOnValidThread();
        return this.lastStateReportIsNear;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        this.threadChecker.checkIsOnValidThread();
        AppRTCUtils.assertIsTrue(sensor.getType() == 8);
        if (i == 0) {
            SDKLog.e(TAG, "The values returned by this sensor cannot be trusted");
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        this.threadChecker.checkIsOnValidThread();
        AppRTCUtils.assertIsTrue(sensorEvent.sensor.getType() == 8);
        if (sensorEvent.values[0] < this.proximitySensor.getMaximumRange()) {
            SDKLog.d(TAG, "Proximity sensor => NEAR state");
            this.lastStateReportIsNear = true;
        } else {
            SDKLog.d(TAG, "Proximity sensor => FAR state");
            this.lastStateReportIsNear = false;
        }
        Runnable runnable = this.onSensorStateListener;
        if (runnable != null) {
            runnable.run();
        }
        SDKLog.d(TAG, p0.a("onSensorChanged").append(AppRTCUtils.getThreadInfo()).append(": accuracy=").append(sensorEvent.accuracy).append(", timestamp=").append(sensorEvent.timestamp).append(", distance=").append(sensorEvent.values[0]).toString());
    }
}
