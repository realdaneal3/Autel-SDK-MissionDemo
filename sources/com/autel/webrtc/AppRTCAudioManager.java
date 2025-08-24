package com.autel.webrtc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.preference.PreferenceManager;
import androidx.annotation.Nullable;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.expose.R;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.webrtc.AppRTCBluetoothManager;
import com.autel.webrtc.util.AppRTCUtils;
import io.netty.channel.SelectStrategy;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.webrtc.MediaStreamTrack;
import org.webrtc.utils.ThreadUtils;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/AppRTCAudioManager.class */
public class AppRTCAudioManager {
    private static final String TAG = "AppRTCAudioManager";
    private static final String SPEAKERPHONE_AUTO = "auto";
    private static final String SPEAKERPHONE_TRUE = "true";
    private static final String SPEAKERPHONE_FALSE = "false";
    private final Context apprtcContext;

    @Nullable
    private AudioManager audioManager;

    @Nullable
    private AudioManagerEvents audioManagerEvents;
    private AudioManagerState amState;
    private AudioDevice defaultAudioDevice;
    private AudioDevice selectedAudioDevice;
    private AudioDevice userSelectedAudioDevice;
    private final String useSpeakerphone;

    @Nullable
    private AppRTCProximitySensor proximitySensor;
    private final AppRTCBluetoothManager bluetoothManager;
    private BroadcastReceiver wiredHeadsetReceiver;

    @Nullable
    private AudioManager.OnAudioFocusChangeListener audioFocusChangeListener;
    private int savedAudioMode = -2;
    private boolean savedIsSpeakerPhoneOn = false;
    private boolean savedIsMicrophoneMute = false;
    private boolean hasWiredHeadset = false;
    private Set<AudioDevice> audioDevices = new HashSet();

    /* renamed from: com.autel.webrtc.AppRTCAudioManager$2, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/AppRTCAudioManager$2.class */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$autel$webrtc$AppRTCAudioManager$AudioDevice;

        static {
            int[] iArr = new int[AudioDevice.values().length];
            $SwitchMap$com$autel$webrtc$AppRTCAudioManager$AudioDevice = iArr;
            try {
                iArr[AudioDevice.SPEAKER_PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$autel$webrtc$AppRTCAudioManager$AudioDevice[AudioDevice.EARPIECE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$autel$webrtc$AppRTCAudioManager$AudioDevice[AudioDevice.WIRED_HEADSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$autel$webrtc$AppRTCAudioManager$AudioDevice[AudioDevice.BLUETOOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/AppRTCAudioManager$AudioDevice.class */
    public enum AudioDevice {
        SPEAKER_PHONE,
        WIRED_HEADSET,
        EARPIECE,
        BLUETOOTH,
        NONE
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/AppRTCAudioManager$AudioManagerEvents.class */
    public interface AudioManagerEvents {
        void onAudioDeviceChanged(AudioDevice audioDevice, Set<AudioDevice> set);
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/AppRTCAudioManager$AudioManagerState.class */
    public enum AudioManagerState {
        UNINITIALIZED,
        PREINITIALIZED,
        RUNNING
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/AppRTCAudioManager$WiredHeadsetReceiver.class */
    public class WiredHeadsetReceiver extends BroadcastReceiver {
        private static final int STATE_UNPLUGGED = 0;
        private static final int STATE_PLUGGED = 1;
        private static final int HAS_NO_MIC = 0;
        private static final int HAS_MIC = 1;

        private WiredHeadsetReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("state", 0);
            SDKLog.d(AppRTCAudioManager.TAG, p0.a("WiredHeadsetReceiver.onReceive").append(AppRTCUtils.getThreadInfo()).append(": a=").append(intent.getAction()).append(", s=").append(intExtra == 0 ? "unplugged" : "plugged").append(", m=").append(intent.getIntExtra("microphone", 0) == 1 ? "mic" : "no mic").append(", n=").append(intent.getStringExtra("name")).append(", sb=").append(isInitialStickyBroadcast()).toString());
            AppRTCAudioManager appRTCAudioManager = AppRTCAudioManager.this;
            appRTCAudioManager.hasWiredHeadset = intExtra == 1;
            appRTCAudioManager.updateAudioDeviceState();
        }
    }

    private void onProximitySensorChangedState() {
        if (this.useSpeakerphone.equals(SPEAKERPHONE_AUTO) && this.audioDevices.size() == 2) {
            Set<AudioDevice> set = this.audioDevices;
            AudioDevice audioDevice = AudioDevice.EARPIECE;
            if (set.contains(audioDevice)) {
                Set<AudioDevice> set2 = this.audioDevices;
                AudioDevice audioDevice2 = AudioDevice.SPEAKER_PHONE;
                if (set2.contains(audioDevice2)) {
                    if (this.proximitySensor.sensorReportsNearState()) {
                        setAudioDeviceInternal(audioDevice);
                    } else {
                        setAudioDeviceInternal(audioDevice2);
                    }
                }
            }
        }
    }

    public static AppRTCAudioManager create(Context context) {
        return new AppRTCAudioManager(context);
    }

    private AppRTCAudioManager(Context context) {
        this.proximitySensor = null;
        SDKLog.d(TAG, "ctor");
        ThreadUtils.checkIsOnMainThread();
        this.apprtcContext = context;
        this.audioManager = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        this.bluetoothManager = AppRTCBluetoothManager.create(context, this);
        this.wiredHeadsetReceiver = new WiredHeadsetReceiver();
        this.amState = AudioManagerState.UNINITIALIZED;
        String string = PreferenceManager.getDefaultSharedPreferences(context).getString(context.getString(R.string.pref_speakerphone_key), context.getString(R.string.pref_speakerphone_default));
        this.useSpeakerphone = string;
        SDKLog.d(TAG, "useSpeakerphone: " + string);
        if (string.equals(SPEAKERPHONE_FALSE)) {
            this.defaultAudioDevice = AudioDevice.EARPIECE;
        } else {
            this.defaultAudioDevice = AudioDevice.SPEAKER_PHONE;
        }
        this.proximitySensor = AppRTCProximitySensor.create(context, this::onProximitySensorChangedState);
        SDKLog.d(TAG, p0.a("defaultAudioDevice: ").append(this.defaultAudioDevice).toString());
        AppRTCUtils.logDeviceInfo(TAG);
    }

    private void setAudioDeviceInternal(AudioDevice audioDevice) {
        SDKLog.d(TAG, "setAudioDeviceInternal(device=" + audioDevice + ")");
        AppRTCUtils.assertIsTrue(this.audioDevices.contains(audioDevice));
        switch (AnonymousClass2.$SwitchMap$com$autel$webrtc$AppRTCAudioManager$AudioDevice[audioDevice.ordinal()]) {
            case 1:
                setSpeakerphoneOn(true);
                break;
            case 2:
            case 3:
            case 4:
                setSpeakerphoneOn(false);
                break;
            default:
                SDKLog.e(TAG, "Invalid audio device selection");
                break;
        }
        this.selectedAudioDevice = audioDevice;
    }

    private void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.apprtcContext.registerReceiver(broadcastReceiver, intentFilter);
    }

    private void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        this.apprtcContext.unregisterReceiver(broadcastReceiver);
    }

    private void setSpeakerphoneOn(boolean z) {
        if (this.audioManager.isSpeakerphoneOn() == z) {
            return;
        }
        this.audioManager.setSpeakerphoneOn(z);
    }

    private void setMicrophoneMute(boolean z) {
        if (this.audioManager.isMicrophoneMute() == z) {
            return;
        }
        this.audioManager.setMicrophoneMute(z);
    }

    private boolean hasEarpiece() {
        return this.apprtcContext.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    @Deprecated
    private boolean hasWiredHeadset() {
        if (Build.VERSION.SDK_INT < 23) {
            return this.audioManager.isWiredHeadsetOn();
        }
        for (AudioDeviceInfo audioDeviceInfo : this.audioManager.getDevices(3)) {
            int type = audioDeviceInfo.getType();
            if (type == 3) {
                SDKLog.d(TAG, "hasWiredHeadset: found wired headset");
                return true;
            }
            if (type == 11) {
                SDKLog.d(TAG, "hasWiredHeadset: found USB audio device");
                return true;
            }
        }
        return false;
    }

    public void start(AudioManagerEvents audioManagerEvents) {
        SDKLog.d(TAG, "start");
        ThreadUtils.checkIsOnMainThread();
        AudioManagerState audioManagerState = this.amState;
        AudioManagerState audioManagerState2 = AudioManagerState.RUNNING;
        if (audioManagerState == audioManagerState2) {
            SDKLog.e(TAG, "AudioManager is already active");
            return;
        }
        SDKLog.d(TAG, "AudioManager starts...");
        this.audioManagerEvents = audioManagerEvents;
        this.amState = audioManagerState2;
        this.savedAudioMode = this.audioManager.getMode();
        this.savedIsSpeakerPhoneOn = this.audioManager.isSpeakerphoneOn();
        this.savedIsMicrophoneMute = this.audioManager.isMicrophoneMute();
        this.hasWiredHeadset = hasWiredHeadset();
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.autel.webrtc.AppRTCAudioManager.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i) {
                String str;
                switch (i) {
                    case SelectStrategy.BUSY_WAIT /* -3 */:
                        str = "AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK";
                        break;
                    case -2:
                        str = "AUDIOFOCUS_LOSS_TRANSIENT";
                        break;
                    case -1:
                        str = "AUDIOFOCUS_LOSS";
                        break;
                    case 0:
                    default:
                        str = "AUDIOFOCUS_INVALID";
                        break;
                    case 1:
                        str = "AUDIOFOCUS_GAIN";
                        break;
                    case 2:
                        str = "AUDIOFOCUS_GAIN_TRANSIENT";
                        break;
                    case 3:
                        str = "AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK";
                        break;
                    case 4:
                        str = "AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE";
                        break;
                }
                SDKLog.d(AppRTCAudioManager.TAG, "onAudioFocusChange: " + str);
            }
        };
        this.audioFocusChangeListener = onAudioFocusChangeListener;
        if (this.audioManager.requestAudioFocus(onAudioFocusChangeListener, 0, 2) == 1) {
            SDKLog.d(TAG, "Audio focus request granted for VOICE_CALL streams");
        } else {
            SDKLog.e(TAG, "Audio focus request failed");
        }
        this.audioManager.setMode(3);
        setMicrophoneMute(false);
        AudioDevice audioDevice = AudioDevice.NONE;
        this.userSelectedAudioDevice = audioDevice;
        this.selectedAudioDevice = audioDevice;
        this.audioDevices.clear();
        this.bluetoothManager.start();
        updateAudioDeviceState();
        registerReceiver(this.wiredHeadsetReceiver, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        SDKLog.d(TAG, "AudioManager started");
    }

    public void stop() {
        SDKLog.d(TAG, "stop");
        ThreadUtils.checkIsOnMainThread();
        if (this.amState != AudioManagerState.RUNNING) {
            SDKLog.e(TAG, p0.a("Trying to stop AudioManager in incorrect state: ").append(this.amState).toString());
            return;
        }
        this.amState = AudioManagerState.UNINITIALIZED;
        unregisterReceiver(this.wiredHeadsetReceiver);
        this.bluetoothManager.stop();
        setSpeakerphoneOn(this.savedIsSpeakerPhoneOn);
        setMicrophoneMute(this.savedIsMicrophoneMute);
        this.audioManager.setMode(this.savedAudioMode);
        this.audioManager.abandonAudioFocus(this.audioFocusChangeListener);
        this.audioFocusChangeListener = null;
        SDKLog.d(TAG, "Abandoned audio focus for VOICE_CALL streams");
        AppRTCProximitySensor appRTCProximitySensor = this.proximitySensor;
        if (appRTCProximitySensor != null) {
            appRTCProximitySensor.stop();
            this.proximitySensor = null;
        }
        this.audioManagerEvents = null;
        SDKLog.d(TAG, "AudioManager stopped");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setDefaultAudioDevice(com.autel.webrtc.AppRTCAudioManager.AudioDevice r5) {
        /*
            r4 = this;
            org.webrtc.utils.ThreadUtils.checkIsOnMainThread()
            int[] r0 = com.autel.webrtc.AppRTCAudioManager.AnonymousClass2.$SwitchMap$com$autel$webrtc$AppRTCAudioManager$AudioDevice
            r1 = r5
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = r0
            r6 = r1
            r1 = 1
            if (r0 == r1) goto L35
            r0 = r6
            r1 = 2
            if (r0 == r1) goto L21
            java.lang.String r0 = "AppRTCAudioManager"
            java.lang.String r1 = "Invalid default audio device selection"
            com.autel.drone.sdk.log.SDKLog.e(r0, r1)
            goto L3a
        L21:
            r0 = r4
            boolean r0 = r0.hasEarpiece()
            if (r0 == 0) goto L2b
            goto L35
        L2b:
            r0 = r4
            com.autel.webrtc.AppRTCAudioManager$AudioDevice r1 = com.autel.webrtc.AppRTCAudioManager.AudioDevice.SPEAKER_PHONE
            r0.defaultAudioDevice = r1
            goto L3a
        L35:
            r0 = r4
            r1 = r5
            r0.defaultAudioDevice = r1
        L3a:
            r0 = r4
            java.lang.String r1 = "setDefaultAudioDevice(device="
            java.lang.StringBuilder r1 = com.autel.base.proguard.p0.a(r1)
            r2 = r4
            com.autel.webrtc.AppRTCAudioManager$AudioDevice r2 = r2.defaultAudioDevice
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ")"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "AppRTCAudioManager"
            r3 = r1; r1 = r2; r2 = r3; 
            com.autel.drone.sdk.log.SDKLog.d(r1, r2)
            r0.updateAudioDeviceState()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.webrtc.AppRTCAudioManager.setDefaultAudioDevice(com.autel.webrtc.AppRTCAudioManager$AudioDevice):void");
    }

    public void selectAudioDevice(AudioDevice audioDevice) {
        ThreadUtils.checkIsOnMainThread();
        if (!this.audioDevices.contains(audioDevice)) {
            SDKLog.e(TAG, "Can not select " + audioDevice + " from available " + this.audioDevices);
        }
        this.userSelectedAudioDevice = audioDevice;
        updateAudioDeviceState();
    }

    public Set<AudioDevice> getAudioDevices() {
        ThreadUtils.checkIsOnMainThread();
        return Collections.unmodifiableSet(new HashSet(this.audioDevices));
    }

    public AudioDevice getSelectedAudioDevice() {
        ThreadUtils.checkIsOnMainThread();
        return this.selectedAudioDevice;
    }

    public void updateAudioDeviceState() {
        AudioDevice audioDevice;
        AudioDevice audioDevice2;
        ThreadUtils.checkIsOnMainThread();
        SDKLog.d(TAG, "--- updateAudioDeviceState: wired headset=" + this.hasWiredHeadset + ", BT state=" + this.bluetoothManager.getState());
        SDKLog.d(TAG, "Device status: available=" + this.audioDevices + ", selected=" + this.selectedAudioDevice + ", user selected=" + this.userSelectedAudioDevice);
        AppRTCBluetoothManager.State state = this.bluetoothManager.getState();
        AppRTCBluetoothManager.State state2 = AppRTCBluetoothManager.State.HEADSET_AVAILABLE;
        if (state == state2 || this.bluetoothManager.getState() == AppRTCBluetoothManager.State.HEADSET_UNAVAILABLE || this.bluetoothManager.getState() == AppRTCBluetoothManager.State.SCO_DISCONNECTING) {
            this.bluetoothManager.updateDevice();
        }
        HashSet hashSet = new HashSet();
        AppRTCBluetoothManager.State state3 = this.bluetoothManager.getState();
        AppRTCBluetoothManager.State state4 = AppRTCBluetoothManager.State.SCO_CONNECTED;
        if (state3 == state4 || this.bluetoothManager.getState() == AppRTCBluetoothManager.State.SCO_CONNECTING || this.bluetoothManager.getState() == state2) {
            hashSet.add(AudioDevice.BLUETOOTH);
        }
        if (this.hasWiredHeadset) {
            hashSet.add(AudioDevice.WIRED_HEADSET);
        } else {
            hashSet.add(AudioDevice.SPEAKER_PHONE);
            if (hasEarpiece()) {
                hashSet.add(AudioDevice.EARPIECE);
            }
        }
        boolean z = !this.audioDevices.equals(hashSet);
        this.audioDevices = hashSet;
        if (this.bluetoothManager.getState() == AppRTCBluetoothManager.State.HEADSET_UNAVAILABLE && this.userSelectedAudioDevice == AudioDevice.BLUETOOTH) {
            this.userSelectedAudioDevice = AudioDevice.NONE;
        }
        boolean z2 = this.hasWiredHeadset;
        if (z2 && this.userSelectedAudioDevice == AudioDevice.SPEAKER_PHONE) {
            this.userSelectedAudioDevice = AudioDevice.WIRED_HEADSET;
        }
        if (!z2 && this.userSelectedAudioDevice == AudioDevice.WIRED_HEADSET) {
            this.userSelectedAudioDevice = AudioDevice.SPEAKER_PHONE;
        }
        boolean z3 = this.bluetoothManager.getState() == state2 && ((audioDevice2 = this.userSelectedAudioDevice) == AudioDevice.NONE || audioDevice2 == AudioDevice.BLUETOOTH);
        boolean z4 = ((this.bluetoothManager.getState() != state4 && this.bluetoothManager.getState() != AppRTCBluetoothManager.State.SCO_CONNECTING) || (audioDevice = this.userSelectedAudioDevice) == AudioDevice.NONE || audioDevice == AudioDevice.BLUETOOTH) ? false : true;
        if (this.bluetoothManager.getState() == state2 || this.bluetoothManager.getState() == AppRTCBluetoothManager.State.SCO_CONNECTING || this.bluetoothManager.getState() == state4) {
            SDKLog.d(TAG, "Need BT audio: start=" + z3 + ", stop=" + z4 + ", BT state=" + this.bluetoothManager.getState());
        }
        if (z4) {
            this.bluetoothManager.stopScoAudio();
            this.bluetoothManager.updateDevice();
        }
        if (z3 && !z4 && !this.bluetoothManager.startScoAudio()) {
            this.audioDevices.remove(AudioDevice.BLUETOOTH);
            z = true;
        }
        AudioDevice audioDevice3 = this.bluetoothManager.getState() == state4 ? AudioDevice.BLUETOOTH : this.hasWiredHeadset ? AudioDevice.WIRED_HEADSET : this.defaultAudioDevice;
        if (audioDevice3 != this.selectedAudioDevice || z) {
            setAudioDeviceInternal(audioDevice3);
            SDKLog.d(TAG, p0.a("New device status: available=").append(this.audioDevices).append(", selected=").append(audioDevice3).toString());
            AudioManagerEvents audioManagerEvents = this.audioManagerEvents;
            if (audioManagerEvents != null) {
                audioManagerEvents.onAudioDeviceChanged(this.selectedAudioDevice, this.audioDevices);
            }
        }
        SDKLog.d(TAG, "--- updateAudioDeviceState done");
    }
}
