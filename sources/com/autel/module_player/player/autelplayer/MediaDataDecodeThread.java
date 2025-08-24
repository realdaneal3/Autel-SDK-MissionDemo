package com.autel.module_player.player.autelplayer;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.SystemClock;
import android.view.Surface;
import com.autel.base.proguard.g1;
import com.autel.base.proguard.p0;
import com.autel.base.proguard.x;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.HeartbeatProcessor;
import com.autel.module_player.player.autelplayer.AutelPlayer;
import com.autel.rtmp.publisher.Const;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/MediaDataDecodeThread.class */
public class MediaDataDecodeThread {
    private static final int INIT_REASON = 1;
    private static final int INPUT_REASON = 2;
    private static final int OUTPUT_REASON = 3;
    private static final int DECODETYPE_REASON = 4;
    private static final int KEY_FRAME_TIMEOUT = 32000;
    private static final int KEY_FRAME_REQ_INTERVAL = 1000;
    private static final int NO_MEDIADATA_TIMEOUT = 2000;
    public static final /* synthetic */ boolean $assertionsDisabled = !MediaDataDecodeThread.class.desiredAssertionStatus();
    public int outIndex;
    private int mVideoFps;
    private IMediaDataListener mListener;
    private ByteBuffer mInputBuffer;
    private MediaCodec mMediaCodec;
    private ByteBuffer[] mInputDecodeBuffers;
    private boolean mUseOpenGl;
    private g1 mLastKeyFrame;
    private Surface mSurface;
    private int iPlayerPort;
    private boolean mDroneCenter;
    private int mCurrentDecodeType = 0;
    private final MediaFrame videoFrame = new MediaFrame();
    private int decodeGap = 30;
    private final long dequeueTimeout = 30000;
    private volatile boolean mMediaCodecInit = false;
    private volatile boolean mMediaCodecFinish = false;
    private long try_again_start_time = 0;
    private boolean isRenderLastFramed = false;
    private boolean hasVideoStreamComeIn = false;
    private volatile boolean mStreamDataDecodeStart = false;
    private ArrayBlockingQueue<g1> mRecvBuffer = new ArrayBlockingQueue<>(30);
    private MediaInOutputDecodeThread mInOutputDecodeThread = null;
    private final Object decodeLock = new int[0];
    private long mDecodeErrorTimes = 0;
    private boolean mHasDecodePaused = false;
    private boolean mHasFrameDroped = false;
    private boolean mFirstFrameRecved = false;
    private boolean mHasGetDataFailed = false;
    private boolean mHasDecodeFailed = false;
    private long mGetMediaDataLogLastTime = 0;
    private long mNoMediaDataLogLastTime = 0;
    private long mOutputTimeoutLogLastTime = 0;
    private long mOutputErrorLogLastTime = 0;
    private long mInputTimeoutLogLastTime = 0;
    private long mGetMediaCodecLogLastTime = 0;
    private long mInputRecvBuffLogLastTime = 0;
    private long mGetDataFailedLastTime = 0;
    private long mDecodeFailedLastTime = 0;
    private long mFindDecoderChangedTime = 0;
    private boolean mWaitKeyFrameForNewDecoder = false;
    private boolean mReadFirstKeyFrame = false;
    private boolean mWaitKeyFrameForTimeOut = false;
    private long mMayRequestKeyFrameTime = 0;
    private long mReadKeyFrameLastTime = 0;
    private long mReadMediaDataLastTime = 0;
    private int mDecodeCountValue = 0;
    private long mDecodeLastTime = 0;
    private int mDecodeSuccCountValue = 0;
    private long mDecodeSuccLastTime = 0;

    /* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/MediaDataDecodeThread$MediaInOutputDecodeThread.class */
    public class MediaInOutputDecodeThread extends Thread {
        private long getDataFailedTimes;
        private long getDataSuccessTimes;

        public MediaInOutputDecodeThread() {
            super("MediaDataInputThread");
            this.getDataFailedTimes = 0L;
            this.getDataSuccessTimes = 0L;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v24, types: [long] */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v18 */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws MediaCodec.CryptoException {
            g1 g1Var;
            while (MediaDataDecodeThread.this.mStreamDataDecodeStart) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ?? r3 = 33;
                g1 streamDataFromBufferToDecode = MediaDataDecodeThread.this.getStreamDataFromBufferToDecode(new int[]{33});
                if (streamDataFromBufferToDecode != null) {
                    if (streamDataFromBufferToDecode.a()) {
                        MediaDataDecodeThread.this.checkCodecTypeAndChangeDecoder(streamDataFromBufferToDecode);
                        MediaDataDecodeThread.this.mLastKeyFrame = streamDataFromBufferToDecode;
                    }
                    MediaDataDecodeThread.this.checkCodecTypeAndKeyFrameReq(streamDataFromBufferToDecode);
                    if (!MediaDataDecodeThread.this.mMediaCodecInit && streamDataFromBufferToDecode.a()) {
                        MediaDataDecodeThread.this.initlizeMediaDataDecoder(streamDataFromBufferToDecode, "HW");
                    }
                    g1 g1Var2 = streamDataFromBufferToDecode;
                    MediaDataDecodeThread.this.putIntoMediaCodec(g1Var2);
                    this.getDataSuccessTimes++;
                    g1 g1Var3 = g1Var2;
                    if (System.currentTimeMillis() - MediaDataDecodeThread.this.mGetMediaDataLogLastTime > HeartbeatProcessor.TIMEOUT_DRONE) {
                        ?? string = p0.a("success to get h264 mediadata from recv buffer, times:").append(this.getDataSuccessTimes).toString();
                        SDKLog.w("APLAYER_WARN", string);
                        this.getDataSuccessTimes = 0L;
                        MediaDataDecodeThread.this.mGetMediaDataLogLastTime = System.currentTimeMillis();
                        g1Var3 = string;
                    }
                    MediaDataDecodeThread.this.mHasGetDataFailed = false;
                    g1Var = g1Var3;
                } else {
                    this.getDataFailedTimes++;
                    if (System.currentTimeMillis() - MediaDataDecodeThread.this.mNoMediaDataLogLastTime > 3000) {
                        String string2 = p0.a("failed to get h264 mediadata from recv buffer, times:").append(this.getDataFailedTimes).toString();
                        SDKLog.w("APLAYER_WARN", string2);
                        this.getDataFailedTimes = 0L;
                        MediaDataDecodeThread.this.mNoMediaDataLogLastTime = System.currentTimeMillis();
                        r3 = string2;
                    }
                    if (!MediaDataDecodeThread.this.mHasGetDataFailed) {
                        MediaDataDecodeThread.this.mGetDataFailedLastTime = System.currentTimeMillis();
                    }
                    MediaDataDecodeThread.this.mHasGetDataFailed = true;
                    g1Var = r3;
                    if (System.currentTimeMillis() - MediaDataDecodeThread.this.mGetDataFailedLastTime > 1000) {
                        if (MediaDataDecodeThread.this.mListener != null) {
                            MediaDataDecodeThread.this.mListener.onUpdateFps(1, 0);
                        }
                        MediaDataDecodeThread.this.mGetDataFailedLastTime = System.currentTimeMillis();
                        g1Var = r3;
                    }
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                ?? r1 = g1Var;
                if (jCurrentTimeMillis2 < r1[0] - 2) {
                    try {
                        SystemClock.sleep((r1[0] - r1) - 2);
                    } catch (Exception unused) {
                        SDKLog.w("APLAYER_WARN", "Thread.sleep exception happened!!");
                    }
                }
            }
        }
    }

    public MediaDataDecodeThread(AutelPlayer.MediaDataListenerImpl mediaDataListenerImpl, int i, SurfaceTexture surfaceTexture, int i2, boolean z, boolean z2) {
        this.mVideoFps = 30;
        this.mUseOpenGl = true;
        this.mListener = mediaDataListenerImpl;
        this.mVideoFps = i2;
        this.mUseOpenGl = z;
        this.iPlayerPort = i;
        this.mDroneCenter = z2;
        initCodec();
        mediaDataCodecConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkCodecTypeAndChangeDecoder(g1 g1Var) {
        int i = this.mCurrentDecodeType;
        int i2 = g1Var.g;
        if (i != i2) {
            this.mCurrentDecodeType = i2;
            this.mWaitKeyFrameForNewDecoder = false;
            reInitMediaCodec(i2, g1Var, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkCodecTypeAndKeyFrameReq(g1 g1Var) {
        if (!this.mWaitKeyFrameForNewDecoder && this.mCurrentDecodeType != g1Var.g) {
            this.mWaitKeyFrameForNewDecoder = true;
        }
        if (this.mReadFirstKeyFrame && this.mWaitKeyFrameForNewDecoder) {
            this.mReadFirstKeyFrame = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putIntoMediaCodec(g1 g1Var) throws MediaCodec.CryptoException {
        MediaCodec mediaCodec;
        if (!this.mMediaCodecInit || (mediaCodec = this.mMediaCodec) == null) {
            return;
        }
        try {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(30000L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer byteBuffer = this.mInputDecodeBuffers[iDequeueInputBuffer];
                this.mInputBuffer = byteBuffer;
                byteBuffer.clear();
                this.mInputBuffer.put(g1Var.a);
                this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, g1Var.h, g1Var.i, g1Var.f);
                return;
            }
            if (System.currentTimeMillis() - this.mInputTimeoutLogLastTime > 3000) {
                SDKLog.w("APLAYER_WARN", "MediaDataDecodeThread MediaCodec sendTo Decoded failed,reset MediaCodec and request keyFrame...");
                this.mInputTimeoutLogLastTime = System.currentTimeMillis();
            }
            SDKLog.w("APLAYER_WARN", "MediaDataDecodeThread port " + this.iPlayerPort + " inputerr :" + g1Var.toString());
            reInitMediaCodec(this.mCurrentDecodeType, this.mLastKeyFrame, 2);
            IMediaDataListener iMediaDataListener = this.mListener;
            if (iMediaDataListener != null) {
                iMediaDataListener.onRequestKeyFrameData(1, this.iPlayerPort);
            }
        } catch (Exception e) {
            reInitMediaCodec(this.mCurrentDecodeType, this.mLastKeyFrame, 2);
            IMediaDataListener iMediaDataListener2 = this.mListener;
            if (iMediaDataListener2 != null) {
                iMediaDataListener2.onRequestKeyFrameData(1, this.iPlayerPort);
            }
            SDKLog.e("APLAYER_ERROR", p0.a("MediaDataDecodeThread inputData exception ").append(e.getMessage()).append(",port:").append(this.iPlayerPort).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.autel.module_player.player.autelplayer.MediaDataDecodeThread] */
    /* JADX WARN: Type inference failed for: r0v8 */
    private MediaCodec getMediaCodec() throws IOException {
        MediaCodec mediaCodecCreateDecoderByType;
        ?? r0 = this.mMediaCodec;
        if (r0 == 0) {
            try {
                int i = this.mCurrentDecodeType;
                if (i == 0) {
                    r0 = this;
                    mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType("video/avc");
                } else if (1 == i) {
                    r0 = this;
                    mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType("video/hevc");
                }
                r0.mMediaCodec = mediaCodecCreateDecoderByType;
            } catch (IOException unused) {
                r0.printStackTrace();
            }
        }
        return this.mMediaCodec;
    }

    private void configureMediaCodec(MediaFormat mediaFormat) {
        SDKLog.i("APLAYER", p0.a("MediaDataDecodeThread getSurfaceTexture before useOpenGL ").append(this.mUseOpenGl).append(" mDroneCenter ").append(this.mDroneCenter).toString());
        try {
            if (this.mDroneCenter) {
                this.mMediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
            } else {
                this.mMediaCodec.configure(mediaFormat, this.mSurface, (MediaCrypto) null, 0);
            }
        } catch (Exception e) {
            SDKLog.e("APLAYER_ERROR", p0.a("MediaDataDecodeThread  config err :").append(e.getMessage()).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Throwable] */
    private void stopCodecInternal() {
        this.mMediaCodecInit = false;
        this.mMediaCodecFinish = false;
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec != null) {
            try {
                mediaCodec = mediaCodec;
                mediaCodec.stop();
            } catch (Exception unused) {
                SDKLog.e("APLAYER_ERROR", p0.a("MediaDataDecodeThread port:").append(this.iPlayerPort).append("   stopCodecInternal error,msg:").append(mediaCodec.getMessage()).toString());
            }
        }
        SDKLog.i("APLAYER_ERROR", p0.a("AutelPlay port ").append(this.iPlayerPort).append(" stopCodecInternal  ... ").toString());
    }

    private void releaseCodecInternal() {
        this.mMediaCodecInit = false;
        this.mMediaCodecFinish = false;
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.mMediaCodec.release();
            } catch (Exception e) {
                SDKLog.e("APLAYER_ERROR", p0.a("MediaDataDecodeThread port:").append(this.iPlayerPort).append("  releaseCodecInternal error,msg:").append(e.getMessage()).toString());
            }
        }
        SDKLog.i("APLAYER_ERROR", p0.a("AutelPlay port ").append(this.iPlayerPort).append(" releaseCodecInternal  ... ").toString());
    }

    private long handleDequeueTimeOut() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.try_again_start_time;
        if (j == 0) {
            this.try_again_start_time = jCurrentTimeMillis;
            return -1L;
        }
        long j2 = jCurrentTimeMillis - j;
        if (j2 > 5300 && j2 < 5700) {
            return !this.isRenderLastFramed ? -2L : -1L;
        }
        if (j2 > 5700 && j2 < 6000) {
            this.isRenderLastFramed = true;
            return -1L;
        }
        if (j2 < 8000) {
            return -1L;
        }
        this.try_again_start_time = 0L;
        return this.hasVideoStreamComeIn ? -3L : -1L;
    }

    private void writeRecvBuffSuccessLog() {
        if (System.currentTimeMillis() - this.mInputRecvBuffLogLastTime > 3000) {
            SDKLog.w("APLAYER", p0.a("write recv buffer success, port:").append(this.iPlayerPort).toString());
            this.mInputRecvBuffLogLastTime = System.currentTimeMillis();
        }
    }

    private boolean getFirstKeyFrame(g1 g1Var) {
        if (g1Var == null) {
            if (this.mReadFirstKeyFrame) {
                return false;
            }
            retryRequestKeyFrame(1000);
            return false;
        }
        if (1 == g1Var.f) {
            this.mReadKeyFrameLastTime = System.currentTimeMillis();
            if (!this.mReadFirstKeyFrame) {
                this.mReadFirstKeyFrame = true;
            }
            if (this.mWaitKeyFrameForTimeOut) {
                this.mWaitKeyFrameForTimeOut = false;
            }
        } else if (!this.mReadFirstKeyFrame) {
            retryRequestKeyFrame(1000);
        }
        return this.mReadFirstKeyFrame;
    }

    private void checkKeyFrameTimeout(int i) {
        IMediaDataListener iMediaDataListener;
        if (!this.mWaitKeyFrameForTimeOut && System.currentTimeMillis() - this.mReadKeyFrameLastTime > i && (iMediaDataListener = this.mListener) != null) {
            iMediaDataListener.onRequestKeyFrameData(15, this.iPlayerPort);
            this.mWaitKeyFrameForTimeOut = true;
            this.mMayRequestKeyFrameTime = System.currentTimeMillis();
        }
        if (this.mWaitKeyFrameForTimeOut) {
            retryRequestKeyFrame(1000);
        }
    }

    private void retryRequestKeyFrame(int i) {
        IMediaDataListener iMediaDataListener;
        if (System.currentTimeMillis() - this.mMayRequestKeyFrameTime <= i || (iMediaDataListener = this.mListener) == null) {
            return;
        }
        iMediaDataListener.onRequestKeyFrameData(16, this.iPlayerPort);
        this.mMayRequestKeyFrameTime = System.currentTimeMillis();
    }

    private void checkNoMediaDataTimeout(int i) {
        if (!this.mReadFirstKeyFrame || System.currentTimeMillis() - this.mReadMediaDataLastTime <= i) {
            return;
        }
        this.mReadFirstKeyFrame = false;
    }

    public void mediaDataCodecConfig() {
        int i = this.mVideoFps;
        if (i != 0) {
            this.decodeGap = 1000 / i;
        }
    }

    public void setMediaFormatTexture(SurfaceTexture surfaceTexture) {
        SDKLog.i("APLAYER", p0.a("MediaDataDecodeThread  port:").append(this.iPlayerPort).append(" setMediaFormatTexture ").append(surfaceTexture).toString());
        if (surfaceTexture != null) {
            this.mSurface = new Surface(surfaceTexture);
            if (this.mStreamDataDecodeStart || this.mInOutputDecodeThread == null) {
                return;
            }
            SDKLog.w("APLAYER", p0.a("MediaDataDecodeThread port:").append(this.iPlayerPort).append(" start.... ").toString());
            this.mStreamDataDecodeStart = true;
        }
    }

    public boolean isDecodeRunning() {
        return this.mStreamDataDecodeStart;
    }

    public void initCodec() {
        this.mInOutputDecodeThread = new MediaInOutputDecodeThread();
    }

    public void setDroneCenter(boolean z) {
        this.mDroneCenter = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v52, types: [com.autel.module_player.player.autelplayer.IMediaDataListener] */
    /* JADX WARN: Type inference failed for: r3v16, types: [int] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.String] */
    public long decodedMediaData() {
        Object obj;
        if (!this.mMediaCodecInit) {
            return -1L;
        }
        while (this.mMediaCodec == null) {
            this.mMediaCodec = getMediaCodec();
        }
        MediaCodec.BufferInfo bufferInfo = bufferInfo;
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        ByteBuffer byteBufferSlice = null;
        int integer = 0;
        int integer2 = 0;
        int integer3 = 0;
        boolean z = false;
        try {
            synchronized (this.decodeLock) {
                MediaCodec mediaCodec = this.mMediaCodec;
                if (mediaCodec == null) {
                    return -3L;
                }
                int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 30000L);
                this.outIndex = iDequeueOutputBuffer;
                Object obj2 = bufferInfo;
                if (iDequeueOutputBuffer >= 0) {
                    obj2 = bufferInfo;
                    if (Build.VERSION.SDK_INT >= 21) {
                        ByteBuffer outputBuffer = this.mMediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                        if (!$assertionsDisabled && outputBuffer == null) {
                            throw new AssertionError();
                        }
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        byteBufferSlice = outputBuffer.slice();
                        MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
                        integer = outputFormat.getInteger("width");
                        integer2 = outputFormat.getInteger("height");
                        Object obj3 = "color-format";
                        integer3 = outputFormat.getInteger("color-format");
                        this.videoFrame.setBuffer(byteBufferSlice);
                        this.videoFrame.setMediaInfo(bufferInfo);
                        z = true;
                        obj2 = obj3;
                    }
                }
                boolean z2 = z;
                if (z2) {
                    this.mDecodeSuccCountValue++;
                    Object obj4 = obj2;
                    if (System.currentTimeMillis() - this.mDecodeSuccLastTime > 1000) {
                        this.mDecodeSuccLastTime = System.currentTimeMillis();
                        ?? string = p0.a("AutelPlayer decodedMediaData port:").append(this.iPlayerPort).append(" success times:").append(this.mDecodeSuccCountValue).toString();
                        SDKLog.w("APLAYER_WARN", string);
                        this.mDecodeSuccCountValue = 0;
                        obj4 = string;
                    }
                    ?? r0 = this.mListener;
                    Object obj5 = obj4;
                    if (r0 != 0) {
                        ?? r3 = integer;
                        r0.onDecodedFrameStream(byteBufferSlice, bufferInfo, r3, integer2, integer3);
                        obj5 = r3;
                    }
                    this.mHasDecodeFailed = false;
                    obj = obj5;
                } else {
                    if (!this.mHasDecodeFailed) {
                        this.mDecodeFailedLastTime = System.currentTimeMillis();
                    }
                    if (System.currentTimeMillis() - this.mDecodeFailedLastTime > 1000) {
                        IMediaDataListener iMediaDataListener = this.mListener;
                        if (iMediaDataListener != null) {
                            iMediaDataListener.onUpdateFps(0, 0);
                        }
                        this.mDecodeFailedLastTime = System.currentTimeMillis();
                    }
                    this.mHasDecodeFailed = true;
                    obj = obj2;
                }
                long j = bufferInfo.presentationTimeUs;
                if (j >= 0) {
                    this.mDecodeCountValue++;
                    if (System.currentTimeMillis() - this.mDecodeLastTime > 1000) {
                        this.mDecodeLastTime = System.currentTimeMillis();
                        SDKLog.w("APLAYER_WARN", p0.a("AutelPlayer decodedMediaData port:").append(this.iPlayerPort).append("      times:").append(this.mDecodeCountValue).toString());
                        this.mDecodeCountValue = 0;
                    }
                }
                if (this.outIndex != -1) {
                    this.try_again_start_time = System.currentTimeMillis();
                    this.isRenderLastFramed = false;
                    return j;
                }
                long jHandleDequeueTimeOut = handleDequeueTimeOut();
                this.mDecodeErrorTimes++;
                if (System.currentTimeMillis() - this.mOutputTimeoutLogLastTime > 3000) {
                    SDKLog.w("APLAYER_WARN", p0.a("MediaDataDecodeThread port:").append(this.iPlayerPort).append("  handleDequeueTimeOut ").append(jHandleDequeueTimeOut).append("error times:").append(this.mDecodeErrorTimes).toString());
                    this.mDecodeErrorTimes = 0L;
                    this.mOutputTimeoutLogLastTime = System.currentTimeMillis();
                }
                return jHandleDequeueTimeOut;
            }
        } catch (Exception e) {
            SDKLog.e("APLAYER_ERROR", p0.a("MediaDataDecodeThread port:").append(this.iPlayerPort).append("  decode, Exception ").append(e.getMessage()).toString());
            return -3L;
        }
    }

    public void MayReInitMediacodec(long j) {
        if (j != -3) {
            IMediaDataListener iMediaDataListener = this.mListener;
            if (iMediaDataListener != null) {
                iMediaDataListener.notifyDecodedLastPts(j);
                return;
            }
            return;
        }
        if (System.currentTimeMillis() - this.mOutputErrorLogLastTime > 3000) {
            SDKLog.w("APLAYER_WARN", "decode exception happened!!");
            this.mOutputErrorLogLastTime = System.currentTimeMillis();
        }
        reInitMediaCodec(this.mCurrentDecodeType, this.mLastKeyFrame, 3);
        IMediaDataListener iMediaDataListener2 = this.mListener;
        if (iMediaDataListener2 != null) {
            iMediaDataListener2.onRequestKeyFrameData(2, this.iPlayerPort);
        }
    }

    public void releaseOutput() {
        if (this.outIndex < 0 || !this.mMediaCodecInit) {
            return;
        }
        try {
            MediaCodec mediaCodec = this.mMediaCodec;
            if (mediaCodec != null) {
                mediaCodec.releaseOutputBuffer(this.outIndex, true);
            }
        } catch (Exception e) {
            SDKLog.e("APLAYER_ERROR", p0.a("MediaDataDecodeThread releaseOutput exception ").append(e.getMessage()).toString());
        }
    }

    public void reInitMediaCodec(int i, g1 g1Var, int i2) {
        SDKLog.i("APLAYER", p0.a("MediaDataDecodeThread port:").append(this.iPlayerPort).append("   reInitMediaCodec reason ").append(i2).toString());
        if (g1Var == null) {
            SDKLog.i("APLAYER", p0.a("MediaDataDecodeThread port:").append(this.iPlayerPort).append("   reInitMediaCodec abort, because of mediaData == null").toString());
            return;
        }
        synchronized (this.decodeLock) {
            stopCodecInternal();
            while (this.mMediaCodec == null) {
                this.mMediaCodec = getMediaCodec();
                if (System.currentTimeMillis() - this.mGetMediaCodecLogLastTime > 3000) {
                    SDKLog.w("APLAYER_WARN", "MediaDataDecodeThread port:" + this.iPlayerPort + " reInitMediaCodec getMediaCodec, mMediaCodec:" + this.mMediaCodec);
                    this.mGetMediaCodecLogLastTime = System.currentTimeMillis();
                }
            }
            MediaFormat mediaFormatCreateVideoFormat = null;
            try {
                if (i == 0) {
                    MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/avc", g1Var.d, g1Var.e);
                    mediaFormatCreateVideoFormat = mediaFormatCreateVideoFormat2;
                    mediaFormatCreateVideoFormat2.setByteBuffer(Const.CSD_0, ByteBuffer.wrap(g1Var.b, 0, 0));
                    mediaFormatCreateVideoFormat2.setByteBuffer(Const.CSD_1, ByteBuffer.wrap(g1Var.c, 0, 0));
                    SDKLog.i("APLAYER", "MediaDataDecodeThread port:" + this.iPlayerPort + "   reInitMediaCodec frameInfo :" + g1Var.toString());
                } else if (1 == i) {
                    byte[] bArrA = x.a(g1Var.a, Math.min(g1Var.h, 800));
                    mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/hevc", g1Var.d, g1Var.e);
                    if (bArrA == null) {
                        SDKLog.e("APLAYER_ERROR", "MediaDataDecodeThread port:" + this.iPlayerPort + " parse vps sps pps error...");
                    } else {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrA.length);
                        byteBufferAllocate.put(bArrA);
                        mediaFormatCreateVideoFormat.setByteBuffer(Const.CSD_0, byteBufferAllocate);
                    }
                }
                if (mediaFormatCreateVideoFormat != null) {
                    MediaFormat mediaFormat = mediaFormatCreateVideoFormat;
                    mediaFormat.setInteger("frame-rate", 30);
                    configureMediaCodec(mediaFormat);
                    try {
                        this.mMediaCodec.start();
                        this.mInputDecodeBuffers = this.mMediaCodec.getInputBuffers();
                        this.mMediaCodecInit = true;
                        SDKLog.w("APLAYER", "MediaDataDecodeThread port:" + this.iPlayerPort + "   reInitMediaCodec finished");
                    } catch (Exception e) {
                        this.mMediaCodec.release();
                        this.mMediaCodec = null;
                        SDKLog.e("APLAYER_ERROR", "mediacodec start failed!!  port:" + this.iPlayerPort + " error,msg:" + e.getMessage());
                        return;
                    }
                } else {
                    this.mMediaCodec.start();
                    this.mInputDecodeBuffers = this.mMediaCodec.getInputBuffers();
                    this.mMediaCodecInit = true;
                    SDKLog.w("APLAYER", "MediaDataDecodeThread port:" + this.iPlayerPort + "   reInitMediaCodec finished");
                }
            } catch (Exception e2) {
                SDKLog.e("APLAYER_ERROR", "MediaFormat create failed!!， msg:" + e2.getMessage());
                return;
            }
        }
    }

    public void initlizeMediaDataDecoder(g1 g1Var, String str) {
        if (this.mMediaCodecInit) {
            return;
        }
        if (str.equalsIgnoreCase("HW")) {
            reInitMediaCodec(this.mCurrentDecodeType, g1Var, 1);
        }
        SDKLog.i("APLAYER", p0.a("MediaDataDecodeThread port:").append(this.iPlayerPort).append("   initlizeMediaDataDecoder success").toString());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.Throwable] */
    public void release() {
        synchronized (this.decodeLock) {
            SDKLog.w("APLAYER", "MediaDataDecodeThread port:" + this.iPlayerPort + "   release");
            releaseCodecInternal();
            SDKLog.i("APLAYER", "MediaDataDecodeThread port:" + this.iPlayerPort + "   release success");
        }
    }

    public boolean getMediaInitFinStatus() {
        return this.mMediaCodecFinish;
    }

    public void pauseDecode() {
        this.mHasDecodePaused = true;
        this.mRecvBuffer.clear();
    }

    public void resumeDecode() {
        this.mHasDecodePaused = false;
        this.mReadFirstKeyFrame = false;
    }

    public boolean inputStreamDataBuffer(g1 g1Var) {
        if (this.mHasDecodePaused) {
            return false;
        }
        boolean z = false;
        if (!this.mHasFrameDroped) {
            if (this.mRecvBuffer.offer(g1Var)) {
                if (!this.mFirstFrameRecved) {
                    if (1 != g1Var.f) {
                        z = true;
                    }
                    this.mFirstFrameRecved = true;
                    this.mInOutputDecodeThread.start();
                }
                writeRecvBuffSuccessLog();
            }
            this.mHasFrameDroped = true;
            z = true;
        } else if (1 == g1Var.f) {
            this.mHasFrameDroped = false;
            if (this.mRecvBuffer.offer(g1Var)) {
                writeRecvBuffSuccessLog();
            } else {
                this.mHasFrameDroped = true;
                z = true;
            }
        }
        return z;
    }

    public void clearRecvBuffer() {
        SDKLog.w("APLAYER", p0.a("clearRecvBuffer() port:").append(this.iPlayerPort).toString());
        this.mRecvBuffer.clear();
    }

    public g1 getStreamDataFromBufferToDecode(int[] iArr) {
        if (this.mHasDecodePaused) {
            return null;
        }
        g1 g1VarPoll = null;
        if (this.mRecvBuffer.size() > 0) {
            g1VarPoll = this.mRecvBuffer.poll();
            this.mReadMediaDataLastTime = System.currentTimeMillis();
        } else {
            iArr[0] = 4;
        }
        checkKeyFrameTimeout(KEY_FRAME_TIMEOUT);
        checkNoMediaDataTimeout(NO_MEDIADATA_TIMEOUT);
        if (getFirstKeyFrame(g1VarPoll)) {
            return g1VarPoll;
        }
        iArr[0] = 4;
        return null;
    }

    public void stop() {
        SDKLog.w("APLAYER", p0.a("MediaDataDecodeThread port:").append(this.iPlayerPort).append("   stop").toString());
        this.mStreamDataDecodeStart = false;
        synchronized (this.decodeLock) {
            this.mLastKeyFrame = null;
        }
    }
}
