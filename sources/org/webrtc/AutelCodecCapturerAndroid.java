package org.webrtc;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.util.Log;
import android.view.Surface;
import com.autel.base.proguard.p0;
import java.nio.ByteBuffer;
import org.jetbrains.annotations.Nullable;
import org.webrtc.VideoFrame;
import org.webrtc.utils.ThreadUtils;

@TargetApi(21)
/* loaded from: expose-release.aar:classes.jar:org/webrtc/AutelCodecCapturerAndroid.class */
public class AutelCodecCapturerAndroid implements VideoCapturer, VideoSink {
    private static final int DISPLAY_FLAGS = 3;
    private static final int VIRTUAL_DISPLAY_DPI = 400;
    private static final String TAG = "AutelCodecCapturerAndroid";
    private final Intent mediaProjectionPermissionResultData;
    private final MediaProjection.Callback mediaProjectionCallback;
    private int width;
    private int height;

    @Nullable
    private VirtualDisplay virtualDisplay;

    @Nullable
    private SurfaceTextureHelper surfaceTextureHelper;

    @Nullable
    private CapturerObserver capturerObserver;

    @Nullable
    private MediaProjection mediaProjection;

    @Nullable
    private MediaProjectionManager mediaProjectionManager;
    private long numCapturedFrames = 0;
    private boolean isDisposed = false;
    public int stride = 1280;
    private final int sliceHeight = 1080;

    public AutelCodecCapturerAndroid(Intent intent, MediaProjection.Callback callback) {
        this.mediaProjectionPermissionResultData = intent;
        this.mediaProjectionCallback = callback;
    }

    private void checkNotDisposed() {
        if (this.isDisposed) {
            throw new RuntimeException("capturer is disposed.");
        }
    }

    private VideoFrame.Buffer copyNV12ToI420Buffer(ByteBuffer byteBuffer, int i, int i2, int i3, int i4) {
        return new NV12Buffer(i3, i4, i, i2, byteBuffer, null).toI420();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createVirtualDisplay() {
        this.surfaceTextureHelper.setTextureSize(this.width, this.height);
        this.virtualDisplay = this.mediaProjection.createVirtualDisplay("WebRTC_ScreenCapture", this.width, this.height, VIRTUAL_DISPLAY_DPI, 3, new Surface(this.surfaceTextureHelper.getSurfaceTexture()), null, null);
    }

    @Override // org.webrtc.VideoCapturer
    public synchronized void initialize(SurfaceTextureHelper surfaceTextureHelper, Context context, CapturerObserver capturerObserver) {
        checkNotDisposed();
        if (capturerObserver == null) {
            throw new RuntimeException("capturerObserver not set.");
        }
        this.capturerObserver = capturerObserver;
        if (surfaceTextureHelper == null) {
            throw new RuntimeException("surfaceTextureHelper not set.");
        }
        this.surfaceTextureHelper = surfaceTextureHelper;
        this.mediaProjectionManager = (MediaProjectionManager) context.getSystemService("media_projection");
    }

    @Override // org.webrtc.VideoCapturer
    public synchronized void startCapture(int i, int i2, int i3) {
        checkNotDisposed();
        this.width = i;
        this.height = i2;
        MediaProjection mediaProjection = this.mediaProjectionManager.getMediaProjection(-1, this.mediaProjectionPermissionResultData);
        this.mediaProjection = mediaProjection;
        mediaProjection.registerCallback(this.mediaProjectionCallback, this.surfaceTextureHelper.getHandler());
        createVirtualDisplay();
        this.capturerObserver.onCapturerStarted(true);
    }

    @Override // org.webrtc.VideoCapturer
    public void setSurfaceRender(SurfaceViewRenderer surfaceViewRenderer) {
    }

    @Override // org.webrtc.VideoCapturer
    public synchronized void stopCapture() {
        checkNotDisposed();
        ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new Runnable() { // from class: org.webrtc.AutelCodecCapturerAndroid.1
            @Override // java.lang.Runnable
            public void run() {
                AutelCodecCapturerAndroid.this.surfaceTextureHelper.stopListening();
                AutelCodecCapturerAndroid.this.capturerObserver.onCapturerStopped();
                if (AutelCodecCapturerAndroid.this.virtualDisplay != null) {
                    AutelCodecCapturerAndroid.this.virtualDisplay.release();
                    AutelCodecCapturerAndroid.this.virtualDisplay = null;
                }
                if (AutelCodecCapturerAndroid.this.mediaProjection != null) {
                    AutelCodecCapturerAndroid.this.mediaProjection.unregisterCallback(AutelCodecCapturerAndroid.this.mediaProjectionCallback);
                    AutelCodecCapturerAndroid.this.mediaProjection.stop();
                    AutelCodecCapturerAndroid.this.mediaProjection = null;
                }
            }
        });
    }

    @Override // org.webrtc.VideoCapturer
    public synchronized void dispose() {
        this.isDisposed = true;
    }

    @Override // org.webrtc.VideoCapturer
    public synchronized void changeCaptureFormat(int i, int i2, int i3) {
        checkNotDisposed();
        this.width = i;
        this.height = i2;
        if (this.virtualDisplay == null) {
            return;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new Runnable() { // from class: org.webrtc.AutelCodecCapturerAndroid.2
            @Override // java.lang.Runnable
            public void run() {
                AutelCodecCapturerAndroid.this.virtualDisplay.release();
                AutelCodecCapturerAndroid.this.createVirtualDisplay();
            }
        });
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        this.numCapturedFrames++;
        Log.d("onFrame", p0.a(" ").append(videoFrame.getBuffer().getWidth()).append(" height-> ").append(videoFrame.getBuffer().getHeight()).toString());
        this.capturerObserver.onFrameCaptured(videoFrame);
    }

    @Override // org.webrtc.VideoCapturer
    public boolean isScreencast() {
        return true;
    }

    public long getNumCapturedFrames() {
        return this.numCapturedFrames;
    }
}
