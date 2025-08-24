package com.autel.module_player.player.autelplayer;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.autel.base.proguard.g1;
import com.autel.base.proguard.j;
import com.autel.base.proguard.p0;
import com.autel.base.proguard.s1;
import com.autel.base.proguard.z0;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.module_player.player.IVideoInfoListener;
import com.autel.module_player.player.IVideoStreamListener;
import com.autel.video.VideoSource;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/AutelPlayer.class */
public class AutelPlayer {
    private MediaDataDecodeThread mDataDecodeThread;
    private MediaDataReadThread mDataReadThread;
    private NativeReqHandler mNativeReqHandler;
    private HandlerThread mNativeReqHandlerThread;
    private int mAutelPlayerID;
    private AutelPlayerView mAutelPlayerView;
    private int mDeviceID;
    private int playerViewWidth;
    private int playerViewHeight;
    private IVideoStreamListener mVideoStreamListener;
    private IVideoInfoListener mVideoInfoListener;
    private final String NativeTag = "nativeLog";
    private final int NATIVE_INFO_LOG = 1;
    private final int NATIVE_WARN_LOG = 2;
    private final int NATIVE_ERROR_LOG = 3;
    private final int NATIVE_LOSS_LOG = 4;
    private final int NATIVE_DISORDER_LOG = 5;
    private final int PLAYER_RESTART = -1;
    private final int PLAYER_STOP = 0;
    private final int PLAYER_DESTROY = 1;
    private final int PLAYER_START = 2;
    private final int PLAYER_PAUSE = 3;
    private int PLAYER_STATUS = -1;
    private final int MSG_KEYFRAME_REQUEST = 10;
    private final int MSG_NATIVE_LOGPRINT = 11;
    private final int MSG_KEYFRAME_RECVED = 12;
    private final int MSG_UPDATE_RECV_FPS = 13;
    private final int MSG_UPDATE_DECODE_FPS = 14;
    private final int MSG_UPDATE_RENDER_FPS = 15;
    private final int MSG_UPDATE_BITRATE_RECV = 16;
    private final int MSG_UPDATE_KEYFRAMES_RECV = 17;
    private final int MSG_UPDATE_BIGGAP_TIMES = 18;
    private final int MSD_UPDATE_ALL = 20;
    private final int DECODED_FPS_STATIS_INTERVAL = 1000;
    private long mLastPts = 0;
    private MediaFrameRenderThread mDataRenderThread = null;
    private final ConcurrentHashMap<String, z0> mCodecListeners = new ConcurrentHashMap<>();
    private boolean bRenderThreadStart = false;
    private boolean bDecodeThreadStart = false;
    private boolean bReadThreadStart = false;
    private int frameWidth = 1280;
    private int frameHeight = AutelPlayerConst.FRAME_DEFAULT_HEIGHT;
    private boolean mDroneCenter = false;
    private boolean mPauseVideo = false;
    private int mCurHightestFrameSeq = -1;
    private int mDecodedFps = 0;
    private int mDecodedFrameCount = 0;
    private long mDecodedFpsStatisTime = 0;
    private int mRecvFps = 0;
    private long mDecodedFramesLog = 0;
    private long decodedFramesCount = 0;
    private int mRenderFps = 0;
    private int mBitrateReceived = 0;
    private long mBitrateReceivedCount = 0;
    private long mBitRateRecvdStatsLastTime = 0;
    private long mKeyFrameRecvdStatsLastTime = 0;
    private long mkeyFrameReqStatsLastTime = 0;
    private long mFrameRecvdStatsLastTime = 0;
    private long mPktLossNumStatsLastTime = 0;
    private long mRenderFpsStatsLastTime = 0;
    private long mPktDisorderNumStatsLastTime = 0;
    private long mDecodedFrameBigGapStatsLastTime = 0;
    private long mRecvFrameBigGapStatsLastTime = 0;
    private long mDecodedFrameLastTime = 0;
    private long mRecvFrameLastTime = 0;
    private long mKeyFrameRecvdCount = 0;
    private int mKeyFrameRecvdNum = 0;
    private int mRenderGap1Times = 0;
    private int mRenderGap2Times = 0;
    private long mKeyFrameReqCount = 0;
    private int mKeyFrameReqTimes = 0;
    private int mPktLossNum = 0;
    private long mPktLossCount = 0;
    private int mPktDisorderNum = 0;
    private long mPktDisorderCount = 0;
    private int mVideoWidth = 0;
    private int mVideoHeigh = 0;
    private int mDecodedFrameBigGapTimes = 0;
    private int mDecodedFrameBigGapCount = 0;
    private int mRecvFrameBigGapTimes = 0;
    private int mRecvFrameBigGapCount = 0;
    private MediaDataListenerImpl mMediaDataImpl = new MediaDataListenerImpl();

    /* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/AutelPlayer$MediaDataListenerImpl.class */
    public class MediaDataListenerImpl implements IMediaDataListener {
        public MediaDataListenerImpl() {
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void onStreamFrame(g1 g1Var) {
            if (g1Var != null) {
                Iterator it = AutelPlayer.this.mCodecListeners.values().iterator();
                while (it.hasNext()) {
                    ((z0) it.next()).onFrameStream(g1Var.a, g1Var.f == 1, g1Var.h, g1Var.i);
                }
            }
            if (g1Var == null || AutelPlayer.this.mDataDecodeThread == null || !AutelPlayer.this.mDataDecodeThread.inputStreamDataBuffer(g1Var)) {
                return;
            }
            AutelPlayer autelPlayer = AutelPlayer.this;
            autelPlayer.postKeyFrameReq(autelPlayer.mAutelPlayerID, 6);
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void onNotifyRecvKeyFrame(g1 g1Var) {
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void onRenderFrameSizeChanged(int i, int i2) {
            if (AutelPlayer.this.mDataRenderThread != null) {
                AutelPlayer.this.mDataRenderThread.renderSizeChanged(i, i2, AutelPlayer.this.playerViewWidth, AutelPlayer.this.playerViewHeight);
            }
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void onUpdateFps(int i, int i2) {
            Message message = new Message();
            if (i == 0) {
                message.what = 14;
            } else if (1 == i) {
                message.what = 13;
            }
            message.arg1 = i2;
            if (AutelPlayer.this.mNativeReqHandler != null) {
                AutelPlayer.this.mNativeReqHandler.sendMessage(message);
            }
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void onRequestKeyFrameData(int i, int i2) {
            Message message = new Message();
            message.what = 10;
            message.arg1 = i2;
            message.arg2 = i;
            if (AutelPlayer.this.mNativeReqHandler != null) {
                AutelPlayer.this.mNativeReqHandler.sendMessage(message);
            }
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void onDecodedFrameStream(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i, int i2, int i3) {
            if (AutelPlayer.this.frameWidth != i || AutelPlayer.this.frameHeight != i2) {
                AutelPlayer.this.frameWidth = i;
                AutelPlayer.this.frameHeight = i2;
            }
            if (AutelPlayer.this.mDataReadThread != null) {
                AutelPlayer.this.mDataReadThread.checkFrameSizeChanged(i, i2);
            }
            if (s1.a) {
                if (System.currentTimeMillis() - AutelPlayer.this.mDecodedFrameLastTime >= 40) {
                    AutelPlayer.access$3508(AutelPlayer.this);
                    SDKLog.i("APLAYER", "decoded framegap:" + (System.currentTimeMillis() - AutelPlayer.this.mDecodedFrameLastTime));
                }
                if (System.currentTimeMillis() - AutelPlayer.this.mDecodedFrameBigGapStatsLastTime > 1000) {
                    AutelPlayer autelPlayer = AutelPlayer.this;
                    autelPlayer.mDecodedFrameBigGapTimes = autelPlayer.mDecodedFrameBigGapCount;
                    AutelPlayer.this.mDecodedFrameBigGapCount = 0;
                    AutelPlayer.this.mDecodedFrameBigGapStatsLastTime = System.currentTimeMillis();
                }
                AutelPlayer.this.mDecodedFrameLastTime = System.currentTimeMillis();
            }
            long j = bufferInfo.presentationTimeUs;
            if (j == 3000 || j == AutelPlayer.this.mLastPts + 3000) {
                AutelPlayer.access$3908(AutelPlayer.this);
            }
            AutelPlayer.this.mLastPts = bufferInfo.presentationTimeUs;
            if (System.currentTimeMillis() - AutelPlayer.this.mDecodedFpsStatisTime > 1000) {
                if (AutelPlayer.this.mDecodedFpsStatisTime > 0 && System.currentTimeMillis() - AutelPlayer.this.mDecodedFpsStatisTime < 2000) {
                    onUpdateFps(0, (int) (AutelPlayer.this.mDecodedFrameCount / ((System.currentTimeMillis() - AutelPlayer.this.mDecodedFpsStatisTime) / 1000.0f)));
                }
                AutelPlayer.this.mDecodedFrameCount = 0;
                AutelPlayer.this.mDecodedFpsStatisTime = System.currentTimeMillis();
            }
            Iterator it = AutelPlayer.this.mCodecListeners.values().iterator();
            while (it.hasNext()) {
                ((z0) it.next()).onFrameStream(byteBuffer, bufferInfo, false, i, i2, i3);
            }
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void notifyDecodedLastPts(long j) {
            if (AutelPlayer.this.mDataRenderThread != null) {
                AutelPlayer.this.mDataRenderThread.updateLastRenderPts(j);
            }
            Iterator it = AutelPlayer.this.mCodecListeners.values().iterator();
            while (it.hasNext()) {
                ((z0) it.next()).onRenderFrameTimestamp(j);
            }
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void notifyVideoViewInitlized(SurfaceTexture surfaceTexture, int i, int i2) {
            SurfaceTexture surfaceTexture2;
            SDKLog.w("APLAYER", j.a("AutelPlayer notifyVideoViewInitlized width = ", i, ",height= ", i2, ", mAutelPlayerID:").append(AutelPlayer.this.mAutelPlayerID).append(" player").append(AutelPlayer.this).toString());
            AutelPlayer.this.playerViewWidth = i;
            AutelPlayer.this.playerViewHeight = i2;
            if (AutelPlayer.this.mDataRenderThread != null && !AutelPlayer.this.bRenderThreadStart) {
                AutelPlayer.this.mDataRenderThread.initEgl(true);
                AutelPlayer.this.mDataRenderThread.startRender(surfaceTexture);
                AutelPlayer.this.mDataRenderThread.renderSizeChanged(1280, AutelPlayerConst.FRAME_DEFAULT_HEIGHT, i, i2);
                AutelPlayer.this.bRenderThreadStart = true;
            }
            if (AutelPlayer.this.mDataDecodeThread != null && !AutelPlayer.this.bDecodeThreadStart) {
                SurfaceTexture gLSurfaceTexture = null;
                while (true) {
                    surfaceTexture2 = gLSurfaceTexture;
                    if (surfaceTexture2 != null) {
                        break;
                    } else {
                        gLSurfaceTexture = AutelPlayer.this.mDataRenderThread.getGLSurfaceTexture();
                    }
                }
                AutelPlayer.this.mDataDecodeThread.setMediaFormatTexture(surfaceTexture2);
                AutelPlayer.this.bDecodeThreadStart = true;
            }
            if (AutelPlayer.this.mDataReadThread != null) {
                AutelPlayer.this.mDataReadThread.startMediaOpenStream();
            }
            if (AutelPlayer.this.mPauseVideo) {
                AutelPlayer.this.pauseVideo();
            }
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void notifyVideoViewSizeChanged(int i, int i2) {
            if (AutelPlayer.this.mDataRenderThread == null || AutelPlayer.this.frameWidth == 0 || AutelPlayer.this.frameHeight == 0) {
                return;
            }
            AutelPlayer.this.playerViewWidth = i;
            AutelPlayer.this.playerViewHeight = i2;
            AutelPlayer.this.mDataRenderThread.renderSizeChanged(AutelPlayer.this.frameWidth, AutelPlayer.this.frameHeight, i, i2);
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void onFirstKeyFrameDecodedFin(boolean z) {
            if (AutelPlayer.this.mDataReadThread != null) {
                AutelPlayer.this.mDataReadThread.setKeyFrameDecodedSuccess(z);
            }
        }

        @Override // com.autel.module_player.player.autelplayer.IMediaDataListener
        public void onStreamByteArrive(byte[] bArr) {
            MediaDataReadThread unused = AutelPlayer.this.mDataReadThread;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/AutelPlayer$NativeReqHandler.class */
    public class NativeReqHandler extends Handler {
        private long lastKeyFrameReqTime;
        private int keyFrameReqTimes;

        public NativeReqHandler(Looper looper) {
            super(looper);
            this.lastKeyFrameReqTime = 0L;
            this.keyFrameReqTimes = 0;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 10:
                    SDKLog.w("APLAYER", p0.a("RequestKeyFrame port = ").append(message.arg1).append(" request reason =").append(message.arg2).toString());
                    long jMax = Math.max(500L, Math.min(this.keyFrameReqTimes * 500, 1500));
                    removeMessages(10);
                    if (System.currentTimeMillis() - this.lastKeyFrameReqTime <= jMax) {
                        AutelPlayer.this.KeyFrameReqDelay(message.arg1, (jMax - System.currentTimeMillis()) + this.lastKeyFrameReqTime + 50);
                        break;
                    } else {
                        this.lastKeyFrameReqTime = System.currentTimeMillis();
                        SDKLog.w("APLAYER", p0.a("RequestKeyFrame port = ").append(message.arg1).toString());
                        if (s1.a) {
                            AutelPlayer.access$308(AutelPlayer.this);
                            if (this.lastKeyFrameReqTime - AutelPlayer.this.mkeyFrameReqStatsLastTime > 60000) {
                                AutelPlayer autelPlayer = AutelPlayer.this;
                                autelPlayer.mKeyFrameReqTimes = (int) autelPlayer.mKeyFrameReqCount;
                                AutelPlayer.this.mKeyFrameReqCount = 0L;
                                AutelPlayer.this.mkeyFrameReqStatsLastTime = this.lastKeyFrameReqTime;
                            }
                        }
                        VideoSource.RequestKeyFrame(message.arg1, 0L);
                        this.keyFrameReqTimes++;
                        break;
                    }
                case 11:
                    switch (message.arg2) {
                        case 1:
                            SDKLog.i("nativeLog", p0.a("port:").append(message.arg1).append(", log:").append((String) message.obj).toString());
                            break;
                        case 2:
                            SDKLog.w("nativeLog", p0.a("port:").append(message.arg1).append(", log:").append((String) message.obj).toString());
                            break;
                        case 3:
                            SDKLog.e("nativeLog", p0.a("port:").append(message.arg1).append(", log:").append((String) message.obj).toString());
                            break;
                        case 4:
                            SDKLog.i("nativeLog", p0.a("port:").append(message.arg1).append(", log:").append((String) message.obj).toString());
                            if (s1.a) {
                                SDKLog.e("nativeLog", p0.a("port:").append(message.arg1).append(", mPktLossNum log:").append((String) message.obj).toString());
                                AutelPlayer.access$614(AutelPlayer.this, Integer.parseInt(r1.substring(r1.lastIndexOf("=") + 1)));
                                SDKLog.e("nativeLog", "port:" + message.arg1 + ", mPktLossNum:" + AutelPlayer.this.mPktLossNum);
                                if (System.currentTimeMillis() - AutelPlayer.this.mPktLossNumStatsLastTime > 1000) {
                                    AutelPlayer autelPlayer2 = AutelPlayer.this;
                                    autelPlayer2.mPktLossNum = (int) autelPlayer2.mPktLossCount;
                                    AutelPlayer.this.mPktLossCount = 0L;
                                    AutelPlayer.this.mPktLossNumStatsLastTime = System.currentTimeMillis();
                                    break;
                                }
                            }
                            break;
                        case 5:
                            SDKLog.i("nativeLog", p0.a("port:").append(message.arg1).append(", log:").append((String) message.obj).toString());
                            if (s1.a) {
                                AutelPlayer.access$908(AutelPlayer.this);
                                if (System.currentTimeMillis() - AutelPlayer.this.mPktDisorderNumStatsLastTime > 1000) {
                                    AutelPlayer autelPlayer3 = AutelPlayer.this;
                                    autelPlayer3.mPktDisorderNum = (int) autelPlayer3.mPktDisorderCount;
                                    AutelPlayer.this.mPktDisorderCount = 0L;
                                    AutelPlayer.this.mPktDisorderNumStatsLastTime = System.currentTimeMillis();
                                    break;
                                }
                            }
                            break;
                    }
                case 12:
                    this.keyFrameReqTimes = 0;
                    break;
                case 13:
                    AutelPlayer.this.mRecvFps = message.arg1;
                    break;
                case 14:
                    AutelPlayer.this.mDecodedFps = message.arg1;
                    break;
                case 15:
                    AutelPlayer.this.mRenderFps = message.arg1;
                    AutelPlayer.this.mRenderFpsStatsLastTime = System.currentTimeMillis();
                    break;
                case 16:
                    AutelPlayer.this.mBitrateReceived = (message.arg1 * 8) / 1000;
                    break;
                case 17:
                    AutelPlayer.this.mKeyFrameRecvdNum = message.arg1;
                    break;
                case 18:
                    AutelPlayer.this.mRenderGap1Times = message.arg1;
                    AutelPlayer.this.mRenderGap2Times = message.arg1;
                    break;
                case 20:
                    if (s1.a) {
                        if (System.currentTimeMillis() - AutelPlayer.this.mkeyFrameReqStatsLastTime > 6200) {
                            AutelPlayer autelPlayer4 = AutelPlayer.this;
                            autelPlayer4.mKeyFrameReqTimes = (int) autelPlayer4.mKeyFrameReqCount;
                            AutelPlayer.this.mKeyFrameReqCount = 0L;
                            AutelPlayer.this.mkeyFrameReqStatsLastTime = System.currentTimeMillis();
                        }
                        if (System.currentTimeMillis() - AutelPlayer.this.mKeyFrameRecvdStatsLastTime > 6200) {
                            AutelPlayer autelPlayer5 = AutelPlayer.this;
                            autelPlayer5.mKeyFrameRecvdNum = (int) autelPlayer5.mKeyFrameRecvdCount;
                            AutelPlayer.this.mKeyFrameRecvdCount = 0L;
                            AutelPlayer.this.mKeyFrameRecvdStatsLastTime = System.currentTimeMillis();
                        }
                        if (System.currentTimeMillis() - AutelPlayer.this.mPktLossNumStatsLastTime > 2500) {
                            AutelPlayer autelPlayer6 = AutelPlayer.this;
                            autelPlayer6.mPktLossNum = (int) autelPlayer6.mPktLossCount;
                            AutelPlayer.this.mPktLossCount = 0L;
                            AutelPlayer.this.mPktLossNumStatsLastTime = System.currentTimeMillis();
                        }
                        if (System.currentTimeMillis() - AutelPlayer.this.mDecodedFpsStatisTime > 1500) {
                            AutelPlayer.this.mDecodedFps = 0;
                            AutelPlayer.this.mDecodedFpsStatisTime = System.currentTimeMillis();
                        }
                        if (System.currentTimeMillis() - AutelPlayer.this.mFrameRecvdStatsLastTime > 1500) {
                            AutelPlayer.this.mRecvFps = 0;
                            AutelPlayer.this.mFrameRecvdStatsLastTime = System.currentTimeMillis();
                        }
                        if (System.currentTimeMillis() - AutelPlayer.this.mRenderFpsStatsLastTime > 2200) {
                            AutelPlayer.this.mRenderFps = 0;
                            AutelPlayer.this.mRenderFpsStatsLastTime = System.currentTimeMillis();
                        }
                        if (System.currentTimeMillis() - AutelPlayer.this.mBitRateRecvdStatsLastTime > 1500) {
                            AutelPlayer.this.mBitrateReceived = 0;
                            AutelPlayer.this.mBitRateRecvdStatsLastTime = System.currentTimeMillis();
                        }
                        if (System.currentTimeMillis() - AutelPlayer.this.mPktDisorderNumStatsLastTime > 1500) {
                            AutelPlayer autelPlayer7 = AutelPlayer.this;
                            autelPlayer7.mPktDisorderNum = (int) autelPlayer7.mPktDisorderCount;
                            AutelPlayer.this.mPktDisorderCount = 0L;
                            AutelPlayer.this.mPktDisorderNumStatsLastTime = System.currentTimeMillis();
                        }
                        if (AutelPlayer.this.mNativeReqHandler != null) {
                            AutelPlayer.this.mNativeReqHandler.sendEmptyMessageDelayed(20, 2000L);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public AutelPlayer(int i) {
        this.mAutelPlayerID = 0;
        this.mAutelPlayerID = i;
        setVideoInfoListenerInternal(new IVideoInfoListener() { // from class: com.autel.module_player.player.autelplayer.AutelPlayer.1
            @Override // com.autel.module_player.player.IVideoInfoListener
            public void onVideoInfoCallback(int i2, int i3, int i4, int i5, int i6) {
                if (AutelPlayer.this.mVideoWidth == i5 && AutelPlayer.this.mVideoHeigh == i6) {
                    return;
                }
                AutelPlayer.this.mVideoWidth = i5;
                AutelPlayer.this.mVideoHeigh = i6;
            }

            @Override // com.autel.module_player.player.IVideoInfoListener
            public void onRenderFps(int i2) {
                Message message = new Message();
                message.what = 15;
                message.arg1 = i2;
                if (AutelPlayer.this.mNativeReqHandler != null) {
                    AutelPlayer.this.mNativeReqHandler.sendMessage(message);
                }
            }

            @Override // com.autel.module_player.player.IVideoInfoListener
            public void onRenderGapStats(int i2, int i3) {
                Message message = new Message();
                message.what = 18;
                message.arg1 = i2;
                message.arg2 = i3;
                if (AutelPlayer.this.mNativeReqHandler != null) {
                    AutelPlayer.this.mNativeReqHandler.sendMessage(message);
                }
            }
        });
    }

    private void setVideoInfoListenerInternal(IVideoInfoListener iVideoInfoListener) {
        this.mVideoInfoListener = iVideoInfoListener;
    }

    private void resumeRender() {
        MediaFrameRenderThread mediaFrameRenderThread = this.mDataRenderThread;
        if (mediaFrameRenderThread != null) {
            mediaFrameRenderThread.resumeRender();
        }
    }

    private void pauseRender() {
        MediaFrameRenderThread mediaFrameRenderThread = this.mDataRenderThread;
        if (mediaFrameRenderThread != null) {
            mediaFrameRenderThread.pauseRender();
        }
    }

    private void keyFrameKeyRequest() {
        Message message = new Message();
        message.what = 10;
        message.arg1 = this.mAutelPlayerID;
        message.arg2 = 7;
        NativeReqHandler nativeReqHandler = this.mNativeReqHandler;
        if (nativeReqHandler != null) {
            nativeReqHandler.sendMessage(message);
        }
    }

    public static /* synthetic */ long access$308(AutelPlayer autelPlayer) {
        long j = autelPlayer.mKeyFrameReqCount;
        autelPlayer.mKeyFrameReqCount = j + 1;
        return j;
    }

    public static /* synthetic */ long access$614(AutelPlayer autelPlayer, long j) {
        long j2 = autelPlayer.mPktLossCount + j;
        autelPlayer.mPktLossCount = j2;
        return j2;
    }

    public static /* synthetic */ long access$908(AutelPlayer autelPlayer) {
        long j = autelPlayer.mPktDisorderCount;
        autelPlayer.mPktDisorderCount = j + 1;
        return j;
    }

    public static /* synthetic */ int access$3508(AutelPlayer autelPlayer) {
        int i = autelPlayer.mDecodedFrameBigGapCount;
        autelPlayer.mDecodedFrameBigGapCount = i + 1;
        return i;
    }

    public static /* synthetic */ int access$3908(AutelPlayer autelPlayer) {
        int i = autelPlayer.mDecodedFrameCount;
        autelPlayer.mDecodedFrameCount = i + 1;
        return i;
    }

    public void setBindDeviceID(int i) {
        this.mDeviceID = i;
    }

    public void setStreamType(int i) {
    }

    public void startPlayer() {
        SurfaceTexture surfaceTexture;
        SDKLog.w("APLAYER", p0.a("AutelPlayer startPlay textValue=").append(this.mAutelPlayerView.getSurfaceText()).toString());
        initNativeReqHandlerThread();
        this.mDataRenderThread = new MediaFrameRenderThread(this.mAutelPlayerID);
        if (this.mAutelPlayerView.getSurfaceText() != null) {
            this.mDataRenderThread.initEgl(true);
            this.mDataRenderThread.startRender(this.mAutelPlayerView.getSurfaceText());
            this.mDataRenderThread.renderSizeChanged(1280, AutelPlayerConst.FRAME_DEFAULT_HEIGHT, this.mAutelPlayerView.getmSurfaceWidth(), this.mAutelPlayerView.getmSurfaceHeight());
            this.bRenderThreadStart = true;
        }
        MediaFrameRenderThread mediaFrameRenderThread = this.mDataRenderThread;
        if (mediaFrameRenderThread != null) {
            mediaFrameRenderThread.setVideoStreamListener(this.mVideoStreamListener);
            this.mDataRenderThread.setVideoInfoListener(this.mVideoInfoListener);
        }
        if (this.mDataReadThread == null) {
            MediaDataReadThread mediaDataReadThread = new MediaDataReadThread(this.mMediaDataImpl, this.mAutelPlayerID);
            this.mDataReadThread = mediaDataReadThread;
            mediaDataReadThread.initMediaReadThread();
        }
        this.mDataDecodeThread = new MediaDataDecodeThread(this.mMediaDataImpl, this.mAutelPlayerID, this.mAutelPlayerView.getSurfaceText(), 30, true, this.mDroneCenter);
        if (this.mAutelPlayerView.getSurfaceText() != null) {
            SurfaceTexture gLSurfaceTexture = null;
            while (true) {
                surfaceTexture = gLSurfaceTexture;
                if (surfaceTexture != null) {
                    break;
                } else {
                    gLSurfaceTexture = this.mDataRenderThread.getGLSurfaceTexture();
                }
            }
            this.mDataDecodeThread.setMediaFormatTexture(surfaceTexture);
            this.bDecodeThreadStart = true;
        }
        MediaFrameRenderThread mediaFrameRenderThread2 = this.mDataRenderThread;
        if (mediaFrameRenderThread2 != null) {
            mediaFrameRenderThread2.setDecodedObj(this.mDataDecodeThread);
        }
        if (this.mPauseVideo) {
            pauseVideo();
        }
    }

    public void setVideoInfoListener(IVideoStreamListener iVideoStreamListener) {
        this.mVideoStreamListener = iVideoStreamListener;
    }

    public void resuemeVideo() {
        MediaDataDecodeThread mediaDataDecodeThread = this.mDataDecodeThread;
        if (mediaDataDecodeThread != null) {
            mediaDataDecodeThread.resumeDecode();
        }
    }

    public void pauseVideo() {
        MediaDataDecodeThread mediaDataDecodeThread = this.mDataDecodeThread;
        if (mediaDataDecodeThread != null) {
            mediaDataDecodeThread.pauseDecode();
        }
    }

    public void setPauseVideo() {
        this.mPauseVideo = true;
    }

    public void stopPlayer() {
        MediaFrameRenderThread mediaFrameRenderThread = this.mDataRenderThread;
        this.mDataRenderThread = null;
        MediaDataDecodeThread mediaDataDecodeThread = this.mDataDecodeThread;
        if (mediaDataDecodeThread != null) {
            this.mDataDecodeThread = null;
            mediaDataDecodeThread.stop();
            mediaDataDecodeThread.release();
        }
        if (mediaFrameRenderThread != null) {
            mediaFrameRenderThread.stopRender();
            mediaFrameRenderThread.destroy();
        }
    }

    public void resetPlayer() {
        stopPlayer();
        startPlayer();
    }

    public void releasePlayer() {
        SDKLog.w("APLAYER", p0.a("AutelPlayer releasePlayer ").append(this.mAutelPlayerID).toString());
        MediaDataReadThread mediaDataReadThread = this.mDataReadThread;
        if (mediaDataReadThread != null) {
            mediaDataReadThread.release();
            this.mDataReadThread = null;
        }
        NativeReqHandler nativeReqHandler = this.mNativeReqHandler;
        this.mNativeReqHandler = null;
        MediaFrameRenderThread mediaFrameRenderThread = this.mDataRenderThread;
        this.mDataRenderThread = null;
        MediaDataDecodeThread mediaDataDecodeThread = this.mDataDecodeThread;
        if (mediaDataDecodeThread != null) {
            this.mDataDecodeThread = null;
            mediaDataDecodeThread.stop();
            mediaDataDecodeThread.release();
        }
        if (mediaFrameRenderThread != null) {
            mediaFrameRenderThread.stopRender();
            mediaFrameRenderThread.destroy();
        }
        if (nativeReqHandler != null) {
            nativeReqHandler.removeCallbacksAndMessages(null);
            this.mNativeReqHandlerThread.getLooper().quit();
        }
    }

    public void setOverExpo(boolean z, int i) {
        if (this.mDataRenderThread != null) {
            SDKLog.i("APLAYER", "setOverExpo enable=" + z);
            this.mDataRenderThread.setOverExpo(z, i);
        }
    }

    public void setPlayerViewPos(int i, int i2) {
        MediaFrameRenderThread mediaFrameRenderThread = this.mDataRenderThread;
        if (mediaFrameRenderThread != null) {
            mediaFrameRenderThread.setPlayerViewPos(i, i2);
        }
    }

    public boolean isOverExposureEnabled() {
        return false;
    }

    public void setAutelPlayerID(int i) {
        this.mAutelPlayerID = i;
    }

    public int getAutelPlayerID() {
        return this.mAutelPlayerID;
    }

    public int getVideoFps() {
        return this.mDecodedFps;
    }

    public int getRecvFps() {
        return this.mRecvFps;
    }

    public int getRenderFps() {
        return this.mRenderFps;
    }

    public int getRecvBitrate() {
        return this.mBitrateReceived;
    }

    public int getKeyFrameNum() {
        return this.mKeyFrameRecvdNum;
    }

    public int getKeyFrameReqNum() {
        return this.mKeyFrameReqTimes;
    }

    public int getBigGap1RenderTimes() {
        return this.mRenderGap1Times;
    }

    public int getBigGap2RenderTimes() {
        return this.mRenderGap2Times;
    }

    public long getRenderCatonLevel1() {
        MediaFrameRenderThread mediaFrameRenderThread = this.mDataRenderThread;
        if (mediaFrameRenderThread != null) {
            return mediaFrameRenderThread.mCaton_Level_1;
        }
        return 0L;
    }

    public long getRenderCatonLevel2() {
        MediaFrameRenderThread mediaFrameRenderThread = this.mDataRenderThread;
        if (mediaFrameRenderThread != null) {
            return mediaFrameRenderThread.mCaton_Level_2;
        }
        return 0L;
    }

    public long getRenderCatonLevel3() {
        MediaFrameRenderThread mediaFrameRenderThread = this.mDataRenderThread;
        if (mediaFrameRenderThread != null) {
            return mediaFrameRenderThread.mCaton_Level_3;
        }
        return 0L;
    }

    public int getPktLossNum() {
        return this.mPktLossNum;
    }

    public int getPktDisorderNum() {
        return this.mPktDisorderNum;
    }

    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public int getVideoHeigh() {
        return this.mVideoHeigh;
    }

    public int getDecodeBigGapNum() {
        return this.mDecodedFrameBigGapTimes;
    }

    public int getRecvBigGapNum() {
        return this.mRecvFrameBigGapTimes;
    }

    public void addVideoView(AutelPlayerView autelPlayerView) {
        SDKLog.i("APLAYER", p0.a("AutelPlayer addVideoView, mAutelPlayerID:").append(this.mAutelPlayerID).toString());
        this.mAutelPlayerView = autelPlayerView;
        if (autelPlayerView != null) {
            autelPlayerView.setMediaDataListener(this.mMediaDataImpl);
        }
    }

    public void removeVideoView() {
        SDKLog.i("APLAYER", p0.a("AutelPlayer removeVideoView, mAutelPlayerID:").append(this.mAutelPlayerID).toString());
        AutelPlayerView autelPlayerView = this.mAutelPlayerView;
        if (autelPlayerView != null) {
            autelPlayerView.setMediaDataListener(null);
        }
        this.mAutelPlayerView = null;
    }

    public void addCodecListeners(String str, z0 z0Var) {
        if (str == null || TextUtils.isEmpty(str) || z0Var == null) {
            return;
        }
        this.mCodecListeners.put(str, z0Var);
    }

    public void removeCodecListener(String str) {
        this.mCodecListeners.remove(str);
    }

    public void postStreamDataToReadThread(g1 g1Var) {
        NativeReqHandler nativeReqHandler;
        MediaDataDecodeThread mediaDataDecodeThread;
        if (s1.a) {
            this.mBitrateReceivedCount += g1Var.h;
            if (System.currentTimeMillis() - this.mBitRateRecvdStatsLastTime > 1000) {
                Message message = new Message();
                message.what = 16;
                message.arg1 = (int) this.mBitrateReceivedCount;
                NativeReqHandler nativeReqHandler2 = this.mNativeReqHandler;
                if (nativeReqHandler2 != null) {
                    nativeReqHandler2.sendMessage(message);
                }
                this.mBitrateReceivedCount = 0L;
                this.mBitRateRecvdStatsLastTime = System.currentTimeMillis();
            }
            if (g1Var.f == 1) {
                this.mKeyFrameRecvdCount++;
            }
            if (System.currentTimeMillis() - this.mRecvFrameLastTime >= 70) {
                this.mRecvFrameBigGapCount++;
                SDKLog.i("APLAYER", "framegap:" + (System.currentTimeMillis() - this.mRecvFrameLastTime));
            }
            if (System.currentTimeMillis() - this.mRecvFrameBigGapStatsLastTime > 1000) {
                this.mRecvFrameBigGapTimes = this.mRecvFrameBigGapCount;
                this.mRecvFrameBigGapStatsLastTime = System.currentTimeMillis();
            }
            this.mRecvFrameLastTime = System.currentTimeMillis();
            if (System.currentTimeMillis() - this.mKeyFrameRecvdStatsLastTime > 60000) {
                Message message2 = new Message();
                message2.what = 17;
                message2.arg1 = (int) this.mKeyFrameRecvdCount;
                NativeReqHandler nativeReqHandler3 = this.mNativeReqHandler;
                if (nativeReqHandler3 != null) {
                    nativeReqHandler3.sendMessage(message2);
                }
                this.mKeyFrameRecvdCount = 0L;
                this.mKeyFrameRecvdStatsLastTime = System.currentTimeMillis();
            }
        }
        if (g1Var != null && this.mDataReadThread != null && (mediaDataDecodeThread = this.mDataDecodeThread) != null && mediaDataDecodeThread.isDecodeRunning() && this.mDataDecodeThread.inputStreamDataBuffer(g1Var)) {
            postKeyFrameReq(this.mAutelPlayerID, 10);
        }
        if (1 == g1Var.f && (nativeReqHandler = this.mNativeReqHandler) != null) {
            nativeReqHandler.sendEmptyMessage(12);
        }
        int i = this.mCurHightestFrameSeq;
        if (i >= 0) {
            int i2 = i + 1;
            int i3 = g1Var.j;
            if (i2 < i3) {
                SDKLog.i("APLAYER", p0.a("AutelPlayer port  ").append(this.mAutelPlayerID).append("  loss frames = ").append((i3 - i) - 1).append(" Recv port = ").append(this.mAutelPlayerID).append(" pts =").append(g1Var.i).append(" frameseq =").append(g1Var.j).append("  isKeyFrame =").append(g1Var.f).append(" width=").append(g1Var.d).append(" height=").append(g1Var.e).append("size =").append(g1Var.h).toString());
            }
        }
        this.mCurHightestFrameSeq = g1Var.j;
    }

    public void postKeyFrameReq(int i, int i2) {
        if (i > 0) {
            Message message = new Message();
            message.what = 10;
            message.arg1 = i;
            message.arg2 = i2;
            NativeReqHandler nativeReqHandler = this.mNativeReqHandler;
            if (nativeReqHandler != null) {
                nativeReqHandler.sendMessage(message);
            }
        }
    }

    public void KeyFrameReqDelay(int i, long j) {
        if (i > 0) {
            Message message = new Message();
            message.what = 10;
            message.arg1 = i;
            message.arg2 = 8;
            NativeReqHandler nativeReqHandler = this.mNativeReqHandler;
            if (nativeReqHandler != null) {
                nativeReqHandler.sendMessageDelayed(message, j);
            }
        }
    }

    public void postLogPrint(int i, int i2, String str) {
        if (i > 0) {
            Message message = new Message();
            message.what = 11;
            message.arg1 = i;
            message.arg2 = i2;
            message.obj = str;
            NativeReqHandler nativeReqHandler = this.mNativeReqHandler;
            if (nativeReqHandler != null) {
                nativeReqHandler.sendMessage(message);
            }
        }
    }

    public void postReportRecvFps(int i) {
        Message message = new Message();
        message.what = 13;
        message.arg1 = i;
        NativeReqHandler nativeReqHandler = this.mNativeReqHandler;
        if (nativeReqHandler != null) {
            nativeReqHandler.sendMessage(message);
        }
    }

    public void onStreamDataArrived(g1 g1Var) {
        MediaDataDecodeThread mediaDataDecodeThread;
        if (g1Var == null || (mediaDataDecodeThread = this.mDataDecodeThread) == null || !mediaDataDecodeThread.inputStreamDataBuffer(g1Var)) {
            return;
        }
        postKeyFrameReq(this.mAutelPlayerID, 5);
    }

    public void setDroneCenter(boolean z) {
        this.mDroneCenter = z;
        MediaDataDecodeThread mediaDataDecodeThread = this.mDataDecodeThread;
        if (mediaDataDecodeThread != null) {
            mediaDataDecodeThread.setDroneCenter(z);
        }
    }

    public void initNativeReqHandlerThread() {
        HandlerThread handlerThread = this.mNativeReqHandlerThread;
        if (handlerThread == null || !handlerThread.isAlive()) {
            HandlerThread handlerThread2 = new HandlerThread("CallNative_HandlerThread");
            this.mNativeReqHandlerThread = handlerThread2;
            handlerThread2.start();
            this.mNativeReqHandler = new NativeReqHandler(this.mNativeReqHandlerThread.getLooper());
        }
    }
}
