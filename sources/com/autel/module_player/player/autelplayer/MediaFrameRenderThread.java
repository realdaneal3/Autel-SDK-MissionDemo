package com.autel.module_player.player.autelplayer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.autel.base.proguard.a1;
import com.autel.base.proguard.c0;
import com.autel.base.proguard.e0;
import com.autel.base.proguard.f0;
import com.autel.base.proguard.p;
import com.autel.base.proguard.p0;
import com.autel.base.proguard.s1;
import com.autel.base.proguard.x0;
import com.autel.base.proguard.z;
import com.autel.drone.sdk.expose.R;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.module_player.player.IVideoInfoListener;
import com.autel.module_player.player.IVideoStreamListener;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/MediaFrameRenderThread.class */
public class MediaFrameRenderThread {
    private z mEglEnvNew;
    private HandlerThread eglRenderThread;
    private e0 mVideoRenderer;
    private e0 lastFrameRenderer;
    private boolean hasInit;
    private int mX;
    private int mY;
    private int mW;
    private int mH;
    private int mTextureID;
    private SurfaceTexture mTexture;
    private Handler mRenderHandler;
    private volatile SurfaceTexture mUISurface;
    private volatile boolean mOverExpoEnable;
    public boolean useOpenGl;
    private IVideoStreamListener mVideoStreamListener;
    private IVideoInfoListener mVideoInfoListener;
    private int mIPlayerID;
    private MediaDataDecodeThread mediaDataDecodeThread;
    private boolean renderInit;
    private final int GAP_1 = 40;
    private final int GAP_2 = 60;
    private boolean beginRender = false;
    private int mImageId = R.drawable.expo1280;
    private int mLastX = 0;
    private int mLastY = 0;
    private int mLastW = 0;
    private int mLastH = 0;
    private int mPosX = 0;
    private int mPosY = 0;
    private int mSurfaceWidth = 0;
    private int mSurfaceHeight = 0;
    private int mFrameWidth = 0;
    private int mFrameHeight = 0;
    private long mPtsBase = -1;
    private long mTimeBase = -1;
    private float[] mSTMatrix = new float[16];
    private long mRenderLastFrameLastTime = 0;
    private long mRenderLastFrameTimes = 0;
    private long mRenderAvTimes = 0;
    private long mRenderAvLastTime = 0;
    private long mStatsRenderLastTime = 0;
    private long mRenderTimes_Gap1 = 0;
    private long mRenderLogLastTime = 0;
    private long mRenderTimes_Gap2 = 0;
    public long mCaton_Level_1 = 0;
    public long mCaton_Level_2 = 0;
    public long mCaton_Level_3 = 0;
    private long mLastFlushTime = 0;
    private boolean hasRenderLast = false;
    public long delay_time = 0;
    private c0 curFilterType = c0.UNKNOWN;
    private final int MSG_INIT_RENDER = 0;
    private final int MSG_DECODE_FRAME = 1;
    private final int MSG_UPDATE_FILTER_RENDER = 2;
    private final int MSG_UPDATE_SIZE_RENDER = 3;
    private final int MSG_STOP_RENDER = 5;
    private final int PLAYER_STOP = 0;
    private final int PLAYER_DESTROY = 1;
    private final int PLAYER_ACTIVE = 2;
    private final int PLAYER_PAUSE = 3;
    private volatile int mPlayStatus = 0;
    private final Object renderLock = new int[0];
    private boolean mTempPause = false;
    private long mPts = -1;

    /* renamed from: com.autel.module_player.player.autelplayer.MediaFrameRenderThread$1, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/MediaFrameRenderThread$1.class */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$autel$module_player$codec$filter$FilterType;

        static {
            int[] iArr = new int[c0.values().length];
            $SwitchMap$com$autel$module_player$codec$filter$FilterType = iArr;
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$autel$module_player$codec$filter$FilterType[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/MediaFrameRenderThread$RenderHandler.class */
    public class RenderHandler extends Handler {
        public RenderHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                MediaFrameRenderThread.this.startRender();
                MediaFrameRenderThread.this.renderInit = true;
                return;
            }
            if (i == 1) {
                while (MediaFrameRenderThread.this.mPlayStatus == 2) {
                    MediaFrameRenderThread.this.onRender();
                }
                return;
            }
            if (i != 2) {
                if (i != 5) {
                    return;
                }
                MediaFrameRenderThread.this.handleStopRender();
            } else {
                if (hasMessages(1) || !MediaFrameRenderThread.this.renderInit) {
                    return;
                }
                MediaFrameRenderThread mediaFrameRenderThread = MediaFrameRenderThread.this;
                int i2 = message.arg1;
                c0 c0Var = c0.Normal;
                if (i2 != 0) {
                    c0Var = c0.OverExposure;
                    if (1 != i2) {
                        c0Var = c0.BlackAndWhite;
                        if (2 != i2) {
                            c0Var = c0.UNKNOWN;
                        }
                    }
                }
                mediaFrameRenderThread.setCurFilterType(c0Var);
            }
        }
    }

    public MediaFrameRenderThread(int i) {
        this.mIPlayerID = 0;
        HandlerThread handlerThread = this.eglRenderThread;
        if (handlerThread == null || !handlerThread.isAlive()) {
            this.mIPlayerID = i;
            HandlerThread handlerThread2 = new HandlerThread("MediaFrameRenderThread");
            this.eglRenderThread = handlerThread2;
            handlerThread2.start();
            this.mRenderHandler = new RenderHandler(this.eglRenderThread.getLooper());
        }
    }

    private void initRender() {
        this.renderInit = false;
        this.mPlayStatus = 2;
        this.mRenderHandler.sendEmptyMessage(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRender() {
        if (this.hasInit) {
            if (this.useOpenGl && !this.beginRender) {
                synchronized (this.renderLock) {
                    this.mEglEnvNew.a(this.mUISurface);
                    this.mTextureID = f0.b(36197);
                    this.mTexture = new SurfaceTexture(this.mTextureID);
                    if (this.mOverExpoEnable) {
                        if (!(this.mVideoRenderer instanceof a1)) {
                            this.mVideoRenderer = new a1(this.mImageId);
                        }
                    } else if (!(this.mVideoRenderer instanceof x0)) {
                        this.mVideoRenderer = new x0();
                    }
                }
                this.beginRender = true;
            }
            if (!this.eglRenderThread.isAlive()) {
                this.eglRenderThread.start();
            }
            SDKLog.i("APLAYER", "startRender allowed");
            if (this.mRenderHandler.hasMessages(0)) {
                return;
            }
            this.mRenderHandler.sendEmptyMessage(1);
            SDKLog.w("APLAYER", "startRender finished, mOverExpoEnable " + this.mOverExpoEnable + " mVideoRenderer " + this.mVideoRenderer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStopRender() {
        if (this.hasInit) {
            synchronized (this.renderLock) {
                f0.a(this.mTextureID);
                this.mTextureID = -1;
                z zVar = this.mEglEnvNew;
                if (zVar != null && zVar.f) {
                    EGLSurface eGLSurface = zVar.e;
                    if (eGLSurface != null) {
                        zVar.a.eglDestroySurface(zVar.b, eGLSurface);
                    }
                    zVar.e = null;
                    zVar.f = false;
                }
                SurfaceTexture surfaceTexture = this.mTexture;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    this.mTexture = null;
                }
            }
            SDKLog.w("APLAYER", "stopRender finished");
            this.beginRender = false;
        }
    }

    private void updateWindowSize(int i, int i2, int i3, int i4) {
        this.mX = i;
        this.mY = i2;
        this.mW = i3;
        this.mH = i4;
        if (this.mLastX == i && this.mLastY == i2 && this.mLastW == i3 && this.mLastH == i4) {
            return;
        }
        this.mLastX = i;
        this.mLastY = i2;
        this.mLastW = i3;
        this.mLastH = i4;
        SDKLog.w("APLAYER", p0.a("updateWindowSize, mX:").append(this.mX).append(",mY:").append(this.mY).append(",renderW:").append(this.mW).append(",renderH:").append(this.mH).append(",surfaceW:").append(this.mSurfaceWidth).append(",surfaceH:").append(this.mSurfaceHeight).append(", frameW:").append(this.mFrameWidth).append(", frameH:").append(this.mFrameHeight).toString());
    }

    private void renderLastFrame() {
        if (!this.beginRender || this.hasRenderLast) {
            return;
        }
        synchronized (this.renderLock) {
            SurfaceTexture surfaceTexture = this.mTexture;
            if (surfaceTexture != null) {
                surfaceTexture.getTransformMatrix(this.mSTMatrix);
            }
            if (this.lastFrameRenderer == null) {
                this.lastFrameRenderer = new p();
            }
            this.lastFrameRenderer.a(this.mX, this.mY, this.mW, this.mH, this.mSTMatrix, this.mTextureID);
            z zVar = this.mEglEnvNew;
            if (zVar != null && zVar.f) {
                zVar.a.eglSwapBuffers(zVar.b, zVar.e);
            }
        }
        this.hasRenderLast = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [javax.microedition.khronos.egl.EGL10] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12, types: [javax.microedition.khronos.egl.EGLSurface] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    private void renderAvailableFrame(long j) {
        if (this.beginRender) {
            Object obj = this.renderLock;
            Object obj2 = obj;
            synchronized (obj) {
                ?? r2 = obj2;
                if (this.mTexture != null) {
                    r2 = obj2;
                    if (this.mVideoRenderer != null) {
                        r2 = obj2;
                        if (this.mEglEnvNew != null) {
                            r2 = 1;
                            this.mRenderAvTimes++;
                        }
                    }
                }
                int i = r2;
                if (System.currentTimeMillis() - this.mRenderAvLastTime > 1000) {
                    this.mRenderAvLastTime = System.currentTimeMillis();
                    ?? r22 = "AutelPlayer renderAvailableFrame port:" + this.mIPlayerID + "      times:" + this.mRenderAvTimes;
                    SDKLog.w("APLAYER_WARN", r22);
                    IVideoInfoListener iVideoInfoListener = this.mVideoInfoListener;
                    if (iVideoInfoListener != null) {
                        iVideoInfoListener.onRenderFps((int) this.mRenderAvTimes);
                    }
                    this.mRenderAvTimes = 0L;
                    i = r22;
                }
                SurfaceTexture surfaceTexture = this.mTexture;
                if (surfaceTexture != null) {
                    surfaceTexture.updateTexImage();
                    this.mTexture.getTransformMatrix(this.mSTMatrix);
                }
                e0 e0Var = this.mVideoRenderer;
                int i2 = i;
                if (e0Var != null) {
                    int i3 = this.mX;
                    int i4 = this.mY;
                    e0Var.a(i3, i4, this.mW, this.mH, this.mSTMatrix, this.mTextureID);
                    i2 = i4;
                }
                z zVar = this.mEglEnvNew;
                if (zVar != null) {
                    int i5 = i2;
                    if (zVar.f) {
                        ?? r0 = zVar.a;
                        EGLDisplay eGLDisplay = zVar.b;
                        ?? r23 = zVar.e;
                        r0.eglSwapBuffers(eGLDisplay, r23);
                        i5 = r23;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j2 = this.mLastFlushTime;
                    int i6 = i5;
                    if (j2 != 0) {
                        long j3 = jCurrentTimeMillis - j2;
                        if (j3 >= 100) {
                            this.mCaton_Level_3++;
                        } else if (i6 >= 60 && j3 < 100) {
                            this.mCaton_Level_2++;
                        } else if (i6 >= 40 && i6 < 60) {
                            this.mCaton_Level_1++;
                        }
                    }
                    this.mLastFlushTime = jCurrentTimeMillis;
                }
            }
        }
        this.hasRenderLast = false;
    }

    private void waitToDisplay(long j) {
        long j2 = this.mPtsBase;
        if (j2 == -1 || j2 > j) {
            this.mPtsBase = j;
            this.mTimeBase = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = (((j - this.mPtsBase) / 90) + this.mTimeBase) - System.currentTimeMillis();
        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis <= 30) {
            SystemClock.sleep(jCurrentTimeMillis);
        } else if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 30) {
            this.mPtsBase = j;
            this.mTimeBase = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurFilterType(c0 c0Var) {
        this.curFilterType = c0Var;
        int iOrdinal = c0Var.ordinal();
        if (iOrdinal == 1) {
            if (this.mVideoRenderer instanceof a1) {
                return;
            }
            this.mVideoRenderer = new a1(this.mImageId);
        } else if (iOrdinal != 2) {
            if (this.mVideoRenderer instanceof x0) {
                return;
            }
            this.mVideoRenderer = new x0();
        } else {
            if (this.mVideoRenderer instanceof p) {
                return;
            }
            this.mVideoRenderer = new p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String, long] */
    public void onRender() {
        ?? string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (s1.a) {
            if (System.currentTimeMillis() - this.mStatsRenderLastTime > 60) {
                this.mRenderTimes_Gap2++;
            } else if (System.currentTimeMillis() - this.mStatsRenderLastTime > 40) {
                this.mRenderTimes_Gap1++;
            }
            this.mStatsRenderLastTime = System.currentTimeMillis();
            if (System.currentTimeMillis() - this.mRenderLogLastTime > 1000) {
                IVideoInfoListener iVideoInfoListener = this.mVideoInfoListener;
                if (iVideoInfoListener != null) {
                    iVideoInfoListener.onRenderGapStats((int) this.mRenderTimes_Gap1, (int) this.mRenderTimes_Gap2);
                }
                this.mRenderTimes_Gap1 = 0L;
                this.mRenderTimes_Gap2 = 0L;
                this.mRenderLogLastTime = System.currentTimeMillis();
            }
        }
        MediaDataDecodeThread mediaDataDecodeThread = this.mediaDataDecodeThread;
        if (mediaDataDecodeThread != null) {
            long jDecodedMediaData = mediaDataDecodeThread.decodedMediaData();
            this.mediaDataDecodeThread.MayReInitMediacodec(jDecodedMediaData);
            if (jDecodedMediaData >= 0 && !this.mTempPause) {
                renderAvailableFrame(jDecodedMediaData);
            }
            this.mediaDataDecodeThread.releaseOutput();
            if (jDecodedMediaData == -2 || this.mTempPause) {
                this.mRenderLastFrameTimes++;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - this.mRenderLastFrameLastTime > 3000) {
                    string = p0.a("renderLastFrame, times:").append(this.mRenderLastFrameTimes).toString();
                    SDKLog.w("APLAYER_WARN", string);
                    this.mRenderLastFrameTimes = 0L;
                    this.mRenderLastFrameLastTime = jCurrentTimeMillis2;
                }
                renderLastFrame();
            }
        }
        long j = 0;
        if (System.currentTimeMillis() - jCurrentTimeMillis < 30) {
            j = 30 - string;
        }
        if (j > 0) {
            try {
                SystemClock.sleep(j);
            } catch (Exception unused) {
                SDKLog.w("APLAYER_WARN", "Thread.sleep exception happened!!");
            }
        }
    }

    private long getLastRenderPts() {
        return this.mPts;
    }

    public void initEgl(boolean z) {
        this.useOpenGl = z;
        if (z && this.mEglEnvNew == null) {
            z zVar = new z();
            this.mEglEnvNew = zVar;
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            zVar.a = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            zVar.b = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay.equals(EGL10.EGL_NO_DISPLAY)) {
                throw new RuntimeException("unable to get EGL10 display");
            }
            if (!zVar.a.eglInitialize(zVar.b, new int[2])) {
                zVar.b = null;
                throw new RuntimeException("unable to initialize EGL10");
            }
            EGL10 egl102 = zVar.a;
            EGLDisplay eGLDisplay = zVar.b;
            int[] iArr = zVar.h;
            EGLConfig[] eGLConfigArr = zVar.c;
            if (!egl102.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, eGLConfigArr.length, zVar.g)) {
                throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
            }
            EGLContext eGLContextEglCreateContext = zVar.a.eglCreateContext(zVar.b, zVar.c[0], EGL10.EGL_NO_CONTEXT, zVar.i);
            zVar.d = eGLContextEglCreateContext;
            if (eGLContextEglCreateContext.equals(EGL10.EGL_NO_CONTEXT)) {
                throw new RuntimeException("unable to create context");
            }
        }
        this.hasInit = true;
    }

    public void setVideoStreamListener(IVideoStreamListener iVideoStreamListener) {
        this.mVideoStreamListener = iVideoStreamListener;
    }

    public void setVideoInfoListener(IVideoInfoListener iVideoInfoListener) {
        this.mVideoInfoListener = iVideoInfoListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startRender(SurfaceTexture surfaceTexture) {
        synchronized (this.renderLock) {
            this.mUISurface = surfaceTexture;
        }
        if (this.mUISurface != null) {
            if (this.mPlayStatus == 3) {
                this.mPlayStatus = 2;
            } else {
                initRender();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void stopRender() {
        if (this.mPlayStatus == 1 || this.mPlayStatus == 0) {
            return;
        }
        this.mPlayStatus = 0;
        synchronized (this.renderLock) {
            this.mUISurface = null;
        }
        this.mRenderHandler.removeCallbacksAndMessages(null);
        this.mRenderHandler.sendEmptyMessage(5);
    }

    public void renderSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        this.mSurfaceWidth = i3;
        this.mSurfaceHeight = i4;
        this.mFrameWidth = i;
        this.mFrameHeight = i2;
        int i10 = i3 * i2;
        int i11 = i * i4;
        if (i10 < i11) {
            if (i2 > 0) {
                int i12 = i11 / i2;
                i9 = i12;
                i8 = 0 - ((i12 - i3) / 2);
            } else {
                i9 = i3;
                i8 = 0;
            }
            i5 = 0;
            int i13 = i9;
            i6 = i4;
            i7 = i13;
        } else if (i10 > i11) {
            if (i > 0) {
                int i14 = i10 / i;
                int i15 = 0 - ((i14 - i4) / 2);
                i4 = i14;
                i5 = i15;
            } else {
                i5 = 0;
            }
            i6 = i4;
            i7 = i3;
            i8 = 0;
        } else {
            i5 = 0;
            i6 = i4;
            i7 = i3;
            i8 = 0;
        }
        int[] iArr = {i8, i5, i7, i6};
        updateWindowSize(iArr[0], iArr[1], iArr[2], iArr[3]);
        IVideoStreamListener iVideoStreamListener = this.mVideoStreamListener;
        if (iVideoStreamListener != null) {
            iVideoStreamListener.onVideoInfoCallback(this.mIPlayerID, iArr[0], iArr[1], i, i2);
        }
        IVideoInfoListener iVideoInfoListener = this.mVideoInfoListener;
        if (iVideoInfoListener != null) {
            iVideoInfoListener.onVideoInfoCallback(this.mIPlayerID, iArr[0], iArr[1], i, i2);
        }
    }

    public void setPlayerViewPos(int i, int i2) {
        this.mPosX = i;
        this.mPosY = i2;
    }

    public void setOverExpo(boolean z, int i) {
        this.mOverExpoEnable = z;
        Message message = new Message();
        message.what = 2;
        message.arg1 = (this.mOverExpoEnable ? c0.OverExposure : c0.Normal).a;
        this.mImageId = i;
        this.mRenderHandler.sendMessage(message);
    }

    public void resumeRender() {
        this.mTempPause = false;
    }

    public void pauseRender() {
        this.mTempPause = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void destroy() {
        this.hasInit = false;
        this.mRenderHandler.removeCallbacksAndMessages(null);
        this.mPlayStatus = 1;
        synchronized (this.renderLock) {
            int i = this.mTextureID;
            if (i != -1) {
                f0.a(i);
                this.mTextureID = -1;
            }
            e0 e0Var = this.mVideoRenderer;
            if (e0Var != null) {
                e0Var.b();
                this.mVideoRenderer = null;
            }
            z zVar = this.mEglEnvNew;
            if (zVar != null) {
                zVar.a();
                this.mEglEnvNew = null;
            }
            SurfaceTexture surfaceTexture = this.mTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.mTexture = null;
            }
        }
        this.eglRenderThread.quit();
    }

    public SurfaceTexture getGLSurfaceTexture() {
        if (this.beginRender) {
            return this.mTexture;
        }
        return null;
    }

    public boolean isOverExposureEnabled() {
        return c0.OverExposure == this.curFilterType;
    }

    public void setDecodedObj(MediaDataDecodeThread mediaDataDecodeThread) {
        this.mediaDataDecodeThread = mediaDataDecodeThread;
    }

    public void updateLastRenderPts(long j) {
        this.mPts = j;
    }
}
