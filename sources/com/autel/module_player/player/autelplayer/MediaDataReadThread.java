package com.autel.module_player.player.autelplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.autel.base.proguard.g1;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.module_player.player.autelplayer.AutelPlayer;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/MediaDataReadThread.class */
public class MediaDataReadThread {
    private ReadDataHandler readDataHandler;
    private HandlerThread readThread;
    private boolean isVideoStreamReadStart;
    private AutelPlayer.MediaDataListenerImpl mListener;
    private int mVideoPort;
    private final int MSG_OPEN_STREAM = 0;
    private final int MSG_READ_STREAM = 1;
    private final int MSG_CLOSE_STREAM = 2;
    private final int MSG_REOPEN_STREAM = 3;
    private final int MSG_KEYFRAME_REQUEST = 4;
    private final int MSG_FRAME_SIZE_CHANGED = 5;
    private long iFramReadStamp = 0;
    private boolean iFrameReceive = false;
    private int readStreamTimeoutValue = 15;
    public byte[] frame = new byte[1024000];
    private int read_timeout_cnt = 0;
    private int readGap = 30;
    private int mVideoFps = 0;
    private boolean mKeyFrameDecodedSucc = false;
    private int curFrameWidth = 1280;
    private int curFrameHeight = AutelPlayerConst.FRAME_DEFAULT_HEIGHT;
    private boolean mReadStarted = false;
    private int mLastIFrameSize = 0;

    /* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/MediaDataReadThread$ReadDataHandler.class */
    public class ReadDataHandler extends Handler {
        public ReadDataHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    MediaDataReadThread.this.isVideoStreamReadStart = true;
                    MediaDataReadThread.this.openStreamData();
                    break;
                case 1:
                    MediaDataReadThread.this.readEnCodedStream((g1) message.obj);
                    break;
                case 2:
                    MediaDataReadThread.this.closeStreamData();
                    break;
                case 3:
                    MediaDataReadThread.this.reOpenStream();
                    break;
                case 4:
                    MediaDataReadThread.this.requestKeyFrame(0);
                    break;
                case 5:
                    if (MediaDataReadThread.this.mListener != null) {
                        MediaDataReadThread.this.mListener.onRenderFrameSizeChanged(message.arg1, message.arg2);
                        break;
                    }
                    break;
            }
        }
    }

    public MediaDataReadThread(AutelPlayer.MediaDataListenerImpl mediaDataListenerImpl, int i) {
        this.mListener = mediaDataListenerImpl;
        this.mVideoPort = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean openStreamData() {
        SDKLog.i("APLAYER", p0.a("MediaDataReadThread port:").append(this.mVideoPort).append("  openStreamData ").toString());
        requestKeyFrame(0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeStreamData() {
        SDKLog.i("APLAYER", p0.a("MediaDataReadThread port:").append(this.mVideoPort).append("  CloseStream ").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reOpenStream() {
        SDKLog.i("APLAYER", p0.a("MediaDataReadThread port:").append(this.mVideoPort).append("  reOpenStream ").toString());
        ReadDataHandler readDataHandler = this.readDataHandler;
        if (readDataHandler != null) {
            readDataHandler.removeCallbacksAndMessages(null);
        }
        this.isVideoStreamReadStart = false;
        closeStreamData();
        ReadDataHandler readDataHandler2 = this.readDataHandler;
        if (readDataHandler2 != null) {
            readDataHandler2.sendEmptyMessage(0);
        }
    }

    private void onStreamFrame(g1 g1Var) {
        AutelPlayer.MediaDataListenerImpl mediaDataListenerImpl = this.mListener;
        if (mediaDataListenerImpl != null) {
            mediaDataListenerImpl.onStreamFrame(g1Var);
        }
    }

    private void notifyRecvKeyFrame(g1 g1Var) {
        AutelPlayer.MediaDataListenerImpl mediaDataListenerImpl = this.mListener;
        if (mediaDataListenerImpl != null) {
            mediaDataListenerImpl.onNotifyRecvKeyFrame(g1Var);
        }
    }

    private boolean getKeyFrameDecodedSuccess() {
        return this.mKeyFrameDecodedSucc;
    }

    public void mediaDataReadConfig() {
        int i = this.mVideoFps;
        if (i != 0) {
            this.readGap = 1000 / i;
        }
    }

    public void initMediaReadThread() {
        HandlerThread handlerThread = this.readThread;
        if (handlerThread == null || !handlerThread.isAlive()) {
            HandlerThread handlerThread2 = new HandlerThread("MediaDataReadThread");
            this.readThread = handlerThread2;
            handlerThread2.start();
            this.readDataHandler = new ReadDataHandler(this.readThread.getLooper());
        }
    }

    public void startMediaOpenStream() {
        ReadDataHandler readDataHandler = this.readDataHandler;
        if (readDataHandler == null || this.mReadStarted) {
            return;
        }
        this.mReadStarted = true;
        readDataHandler.sendEmptyMessage(0);
        SDKLog.i("APLAYER", "startMediaOpenStream ...");
    }

    public void pauseReadStream() {
        ReadDataHandler readDataHandler = this.readDataHandler;
        if (readDataHandler == null || !this.mReadStarted) {
            this.mReadStarted = false;
            return;
        }
        this.mReadStarted = false;
        readDataHandler.removeMessages(1);
        SDKLog.i("APLAYER", "pauseReadStream ...port:" + this.mVideoPort);
    }

    public void resumeReadStream() {
        if (this.readDataHandler == null || this.mReadStarted) {
            this.mReadStarted = true;
        } else {
            this.mReadStarted = true;
            SDKLog.i("APLAYER", p0.a("resumeReadStream ... port:").append(this.mVideoPort).toString());
        }
    }

    public void checkFrameSizeChanged(int i, int i2) {
        if (this.readDataHandler == null || i2 <= 0) {
            return;
        }
        if (this.curFrameWidth == i && this.curFrameHeight == i2) {
            return;
        }
        this.curFrameWidth = i;
        this.curFrameHeight = i2;
        SDKLog.w("APLAYER", p0.a("checkFrameSizeChanged port:").append(this.mVideoPort).append(" onRenderFrameSizeChanged width ").append(this.curFrameWidth).append(" height:").append(this.curFrameHeight).toString());
        Message message = new Message();
        message.what = 5;
        message.arg1 = this.curFrameWidth;
        message.arg2 = this.curFrameHeight;
        ReadDataHandler readDataHandler = this.readDataHandler;
        if (readDataHandler != null) {
            readDataHandler.sendMessage(message);
        }
    }

    public void inputBuffer(g1 g1Var) {
        if (this.isVideoStreamReadStart) {
            Message message = new Message();
            message.what = 1;
            message.obj = g1Var;
            this.readDataHandler.sendMessage(message);
        }
    }

    public void readEnCodedStream(g1 g1Var) {
        if (!this.isVideoStreamReadStart || !this.mReadStarted) {
            SDKLog.i("APLAYER", p0.a("readEnCodedStream has not been started, port:").append(this.mVideoPort).toString());
            return;
        }
        if (g1Var.h > 0) {
            try {
                if (g1Var.a()) {
                    notifyRecvKeyFrame(g1Var);
                    this.iFramReadStamp = System.currentTimeMillis();
                    this.iFrameReceive = true;
                }
            } catch (Exception e) {
                SDKLog.e("APLAYER_ERROR", p0.a("MediaDataReadThread port:").append(this.mVideoPort).append("  input Buffer exception ").append(e.getMessage()).toString());
            }
            if (this.iFrameReceive) {
                int length = g1Var.a.length;
                int i = g1Var.e;
                if (i > 0) {
                    int i2 = this.curFrameWidth;
                    int i3 = g1Var.d;
                    if (i2 != i3 || this.curFrameHeight != i) {
                        this.curFrameWidth = i3;
                        this.curFrameHeight = i;
                        SDKLog.i("APLAYER", "MediaDataReadThread port:" + this.mVideoPort + " onRenderFrameSizeChanged width " + this.curFrameWidth + " height:" + this.curFrameHeight);
                        AutelPlayer.MediaDataListenerImpl mediaDataListenerImpl = this.mListener;
                        if (mediaDataListenerImpl != null) {
                            mediaDataListenerImpl.onRenderFrameSizeChanged(this.curFrameWidth, this.curFrameHeight);
                        }
                    }
                }
                this.read_timeout_cnt = 0;
                onStreamFrame(g1Var);
                this.readStreamTimeoutValue = 15;
            }
        }
    }

    public void setKeyFrameDecodedSuccess(boolean z) {
        this.mKeyFrameDecodedSucc = z;
    }

    public void requestKeyFrame(int i) {
        AutelPlayer.MediaDataListenerImpl mediaDataListenerImpl = this.mListener;
        if (mediaDataListenerImpl != null) {
            mediaDataListenerImpl.onRequestKeyFrameData(i, this.mVideoPort);
        }
    }

    public void release() {
        SDKLog.w("APLAYER", p0.a("MediaDataReadThread port:").append(this.mVideoPort).append("  release ").toString());
        this.mReadStarted = false;
        this.readDataHandler.removeCallbacksAndMessages(null);
        closeStreamData();
        this.readThread.getLooper().quit();
    }
}
