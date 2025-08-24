package com.autel.rtmp.publisher;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.autel.base.proguard.a0;
import com.autel.base.proguard.f;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.log.SDKLog;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: expose-release.aar:classes.jar:com/autel/rtmp/publisher/RtmpPublisher.class */
public class RtmpPublisher implements Handler.Callback {
    private static final String TAG = "RTMPVRPublisher";
    public static final int RTMP_READ_DONE = -1;
    private static final int MSG_WORK_START = 65280;
    private static final int MSG_START_PUBLISH = 65281;
    private static final int MSG_RTMP_CONNECTING = 0;
    private static final int MSG_RTMP_CONNECTED = 1;
    private static final int MSG_RTMP_CONNECTED_FAILED = 2;
    private static final int MSG_RTMP_START_PUBLISH = 3;
    private static final int MSG_RTMP_STOP_PUBLISH = 4;
    private static final int MSG_RTMP_FPS_STATISTIC = 7;
    private static final int MSG_RTMP_RELEASE = 8;
    private static final int MSG_RTMP_DISCONNECT = 9;
    private RtmpConfig mConfig;
    private HandlerThread mWorkThread;
    private Handler mWorkHandler;
    private Handler mCallbackHandler;
    private RtmpJni mRtmpConnection;
    private a0<byte[]> mAudioEncoder;
    private IPublishListener mPublishListener;
    private long mStartTime;
    private int mWriteCount;
    private f.b mAudioEncodeListener;
    private Queue<RtmpFrame> mFrameQueue = new ConcurrentLinkedDeque();
    private AtomicBoolean mThreadWorked = new AtomicBoolean(false);
    private AtomicBoolean mRtmpConnected = new AtomicBoolean(false);
    private boolean mEnableAudio = false;
    private long mLastTimestamp = 0;
    private AtomicBoolean mInvokedPublish = new AtomicBoolean(false);
    private boolean mStopPublishFlag = false;

    private void checkWorkThread() {
        checkWorkThread(-1, null);
    }

    private void checkWorkThread(final int i, final Object obj) {
        if (this.mCallbackHandler == null) {
            this.mCallbackHandler = new Handler(Looper.getMainLooper(), this);
        }
        HandlerThread handlerThread = this.mWorkThread;
        if (handlerThread != null && handlerThread.isAlive() && !this.mWorkThread.isInterrupted()) {
            if (i > 0) {
                this.mWorkHandler.obtainMessage(i, obj).sendToTarget();
            }
        } else {
            SDKLog.d("RtmpVideo", "reset mThreadWorked==");
            this.mThreadWorked.set(false);
            HandlerThread handlerThread2 = new HandlerThread("RTMPPublisher") { // from class: com.autel.rtmp.publisher.RtmpPublisher.1
                @Override // android.os.HandlerThread
                public void onLooperPrepared() {
                    super.onLooperPrepared();
                    RtmpPublisher.this.mWorkHandler = new Handler(getLooper(), RtmpPublisher.this);
                    RtmpPublisher.this.mWorkHandler.obtainMessage(RtmpPublisher.MSG_WORK_START).sendToTarget();
                    if (i > 0) {
                        RtmpPublisher.this.mWorkHandler.obtainMessage(i, obj).sendToTarget();
                    }
                }
            };
            this.mWorkThread = handlerThread2;
            handlerThread2.start();
        }
    }

    private int checkRtmpConnection(RtmpConfig rtmpConfig) {
        if (this.mRtmpConnection == null) {
            SDKLog.d("RtmpVideo", "new mRtmpConnection");
            this.mRtmpConnection = new RtmpJni();
        }
        String publishUrl = rtmpConfig.getPublishUrl();
        if (TextUtils.isEmpty(publishUrl)) {
            SDKLog.d("RtmpVideo", "publish url is null");
            stopPublish();
            return -1;
        }
        SDKLog.d("RtmpVideo", "publishUrl is " + publishUrl + " connec flag =" + this.mRtmpConnected.get());
        if (this.mRtmpConnected.get()) {
            return -1;
        }
        int iOpen = this.mRtmpConnection.open(publishUrl, rtmpConfig.getVideoWidth(), rtmpConfig.getVideoHeight(), this.mConfig.getFrameRate());
        SDKLog.d("RtmpVideo", "mRtmpConnection  conn status : " + iOpen);
        return iOpen;
    }

    private void release() {
        reset();
        Handler handler = this.mWorkHandler;
        if (handler != null) {
            handler.obtainMessage(8).sendToTarget();
        }
    }

    private void reset() {
        SDKLog.d("RtmpVideo", "====reset==");
        this.mStartTime = 0L;
        this.mLastTimestamp = 0L;
        this.mWriteCount = 0;
        this.mThreadWorked.set(false);
        this.mInvokedPublish.set(false);
        Handler handler = this.mWorkHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.mFrameQueue.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Throwable] */
    private void startWrite() {
        if (!isWorked()) {
            SDKLog.d("RtmpVideo", p0.a("rtmp not connected ... mThreadWorked =").append(this.mThreadWorked.get()).append(" mRtmpConnection ").append(this.mRtmpConnection != null).append(" mRtmpConnected:").append(this.mRtmpConnected.get()).toString());
            return;
        }
        while (isWorked()) {
            ?? IsEmpty = this.mFrameQueue.isEmpty();
            if (IsEmpty != 0) {
                try {
                    try {
                        try {
                            IsEmpty = 10;
                            Thread.sleep(10L);
                        } catch (Exception unused) {
                            IsEmpty.printStackTrace();
                        }
                    } catch (InterruptedException unused2) {
                        stopPublish();
                    }
                } catch (Throwable unused3) {
                }
            } else {
                writeSample(this.mFrameQueue.poll());
            }
        }
        SDKLog.d("RtmpVideo", "rtmp not worked");
    }

    public void setAudioEncodeListener(f.b bVar) {
        this.mAudioEncodeListener = bVar;
    }

    public void setPublishListener(IPublishListener iPublishListener) {
        this.mPublishListener = iPublishListener;
    }

    public void setStopPublishFlag(boolean z) {
        this.mStopPublishFlag = true;
    }

    public void startPublish(RtmpConfig rtmpConfig, boolean z) {
        this.mEnableAudio = z;
        this.mConfig = rtmpConfig;
        reset();
        if (this.mEnableAudio && this.mAudioEncoder == null) {
            f fVar = new f(rtmpConfig);
            this.mAudioEncoder = fVar;
            fVar.h = this.mAudioEncodeListener;
        }
        checkWorkThread(MSG_START_PUBLISH, rtmpConfig);
    }

    public void stopPublish() {
        release();
        Handler handler = this.mCallbackHandler;
        if (handler != null) {
            handler.obtainMessage(4).sendToTarget();
        }
    }

    public void addFrame(RtmpFrame rtmpFrame) {
        this.mFrameQueue.add(rtmpFrame);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.autel.base.proguard.f] */
    public void encodeAudio(byte[] bArr) {
        ?? r0;
        if (isWorked() && this.mEnableAudio) {
            a0<byte[]> a0Var = this.mAudioEncoder;
            if (a0Var == null) {
                Log.i(TAG, "mAudioEncoder is null");
                return;
            }
            f fVar = (f) a0Var;
            fVar.getClass();
            if (fVar.c == null || (r0 = fVar.d.get()) == 0) {
                Log.d("AudioEncoder", "AudioCodec not start");
                return;
            }
            try {
                r0 = fVar;
                r0.a(bArr);
            } catch (Exception unused) {
                r0.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v25, types: [com.autel.base.proguard.f] */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v63, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v77, types: [com.autel.rtmp.publisher.RtmpPublisher] */
    /* JADX WARN: Type inference failed for: r0v80, types: [com.autel.base.proguard.a0] */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        a0<byte[]> a0Var;
        ?? r0;
        SDKLog.d("RtmpVideo", p0.a("===========handleMessage============").append(message.what).toString());
        int i = message.what;
        if (i == MSG_WORK_START) {
            this.mThreadWorked.set(true);
            return false;
        }
        if (i == MSG_START_PUBLISH) {
            this.mCallbackHandler.obtainMessage(0).sendToTarget();
            this.mFrameQueue.clear();
            int iCheckRtmpConnection = checkRtmpConnection((RtmpConfig) message.obj);
            SDKLog.d("RtmpVideo", p0.a("thread is ").append(Thread.currentThread()).append(" connect status = ").append(iCheckRtmpConnection).toString());
            boolean z = iCheckRtmpConnection > 0;
            boolean z2 = z;
            this.mRtmpConnected.set(z);
            if (!z2) {
                SDKLog.d("RtmpVideo", "===========checkRtmpConnection not connected============" + iCheckRtmpConnection);
            }
            if (!z) {
                this.mCallbackHandler.obtainMessage(2, Integer.valueOf(iCheckRtmpConnection)).sendToTarget();
                return false;
            }
            this.mThreadWorked.set(true);
            this.mCallbackHandler.obtainMessage(1).sendToTarget();
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.mEnableAudio && (a0Var = this.mAudioEncoder) != null) {
                a0Var.b = jUptimeMillis;
                f fVar = (f) a0Var;
                fVar.a = 0;
                ?? r02 = fVar.c;
                if (r02 == 0) {
                    try {
                        r02 = fVar;
                        r02.c();
                        r02.d();
                    } catch (Exception unused) {
                        r02.printStackTrace();
                    }
                } else {
                    fVar.d();
                }
            }
            startWrite();
            return false;
        }
        switch (i) {
            case 0:
                IPublishListener iPublishListener = this.mPublishListener;
                if (iPublishListener == null) {
                    return false;
                }
                iPublishListener.onConnecting();
                return false;
            case 1:
                IPublishListener iPublishListener2 = this.mPublishListener;
                if (iPublishListener2 == null) {
                    return false;
                }
                iPublishListener2.onConnected();
                return false;
            case 2:
                IPublishListener iPublishListener3 = this.mPublishListener;
                if (iPublishListener3 != null) {
                    iPublishListener3.onConnectedFailed(((Integer) message.obj).intValue());
                }
                stopPublish();
                this.mCallbackHandler.obtainMessage(MSG_START_PUBLISH, this.mConfig);
                this.mCallbackHandler.sendMessageDelayed(message, 500L);
                return false;
            case 3:
                IPublishListener iPublishListener4 = this.mPublishListener;
                if (iPublishListener4 == null) {
                    return false;
                }
                iPublishListener4.onStartPublish();
                return false;
            case 4:
                IPublishListener iPublishListener5 = this.mPublishListener;
                if (iPublishListener5 == null) {
                    return false;
                }
                iPublishListener5.onStopPublish();
                return false;
            default:
                ?? r03 = i;
                switch (r03) {
                    case 7:
                        IPublishListener iPublishListener6 = this.mPublishListener;
                        if (iPublishListener6 == null) {
                            return false;
                        }
                        iPublishListener6.onFpsStatistic(((Integer) message.obj).intValue());
                        return false;
                    case 8:
                        try {
                            a0<byte[]> a0Var2 = this.mAudioEncoder;
                            r0 = a0Var2;
                            if (a0Var2 != null) {
                                r03 = a0Var2;
                                ((f) r03).h = null;
                                r03.a();
                                r0 = r03;
                            }
                        } catch (Exception unused2) {
                            r03.printStackTrace();
                            r0 = r03;
                        }
                        try {
                            if (this.mRtmpConnected.get()) {
                                r0 = this;
                                r0.mRtmpConnection.close();
                                r0.mRtmpConnection = null;
                            }
                        } catch (Exception unused3) {
                            r0.printStackTrace();
                        }
                        try {
                            try {
                                HandlerThread handlerThread = this.mWorkThread;
                                if (handlerThread != null) {
                                    handlerThread.quit();
                                    this.mWorkThread.interrupt();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            return false;
                        } finally {
                            this.mRtmpConnected.set(false);
                            this.mWorkThread = null;
                            this.mWorkHandler = null;
                            this.mAudioEncoder = null;
                        }
                    case 9:
                        IPublishListener iPublishListener7 = this.mPublishListener;
                        if (iPublishListener7 != null) {
                            iPublishListener7.onRtmpDisconnect();
                        }
                        stopPublish();
                        return false;
                    default:
                        return false;
                }
        }
    }

    public boolean isWorked() {
        return this.mThreadWorked.get() && this.mRtmpConnection != null && this.mRtmpConnected.get();
    }

    public void writeSample(RtmpFrame rtmpFrame) {
        if (rtmpFrame == null || !isWorked()) {
            return;
        }
        RtmpJni rtmpJni = this.mRtmpConnection;
        if (rtmpJni != null && !rtmpJni.isConnected()) {
            SDKLog.d("RtmpVideo", "connect is block,reconn");
            this.mCallbackHandler.obtainMessage(4).sendToTarget();
            this.mCallbackHandler.obtainMessage(9).sendToTarget();
            this.mRtmpConnected.set(false);
            if (this.mStopPublishFlag) {
                return;
            }
            this.mCallbackHandler.sendMessageDelayed(this.mCallbackHandler.obtainMessage(MSG_START_PUBLISH, this.mConfig), 200L);
            return;
        }
        byte[] data = rtmpFrame.getData();
        rtmpFrame.getType();
        int dataSize = rtmpFrame.getDataSize();
        long presentationTimeUs = rtmpFrame.getPresentationTimeUs();
        long j = presentationTimeUs;
        long j2 = this.mLastTimestamp;
        if (presentationTimeUs < j2) {
            j = j2;
        }
        if (0 == this.mStartTime) {
            this.mStartTime = System.currentTimeMillis();
        }
        if (!this.mInvokedPublish.get()) {
            this.mCallbackHandler.obtainMessage(3).sendToTarget();
            this.mInvokedPublish.set(true);
        }
        if (rtmpFrame.getType() == 0) {
            this.mWriteCount++;
        }
        if (this.mWriteCount % (this.mConfig.getFrameRate() * 3) == 0 && rtmpFrame.getType() == 0) {
            float frameRate = ((1000 / this.mConfig.getFrameRate()) * this.mWriteCount) / (System.currentTimeMillis() - this.mStartTime);
            SDKLog.d("RtmpVideo", "avgFPS scale == " + frameRate);
            this.mCallbackHandler.obtainMessage(7, Integer.valueOf(Math.round(this.mConfig.getFrameRate() * frameRate))).sendToTarget();
        }
        if (rtmpFrame.getType() == 0) {
            int iWriteVideo = this.mRtmpConnection.writeVideo(data, 0, dataSize, j);
            if (this.mWriteCount % (this.mConfig.getFrameRate() * 3) == 0) {
                SDKLog.d("RtmpVideo", "WriteVideo pts = " + j + " and write_video_size = " + dataSize + "    wirte_success= " + iWriteVideo);
            }
        }
        if (1 == rtmpFrame.getType()) {
            SDKLog.d("RtmpVideo", "=========writeAudio=========" + j);
            this.mRtmpConnection.writeAudio(data, 0, data.length, j);
        }
    }
}
