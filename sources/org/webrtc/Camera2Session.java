package org.webrtc;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.media.MediaCodec;
import android.os.Handler;
import com.autel.base.proguard.p0;
import com.autel.base.proguard.z0;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.module_player.player.AutelPlayerManager;
import java.nio.ByteBuffer;
import org.webrtc.CameraSession;

@TargetApi(21)
/* loaded from: expose-release.aar:classes.jar:org/webrtc/Camera2Session.class */
class Camera2Session implements CameraSession, z0 {
    private static final String TAG = "Camera2Session";
    private static SurfaceViewRenderer mSurfaceViewRenderer;
    private int stride = 1280;
    private int sliceHeight = 960;
    private long lastTime = 0;
    private int frameCount = 0;
    private final Handler cameraThreadHandler;
    private final CameraSession.CreateSessionCallback callback;
    private final CameraSession.Events events;
    private int width;
    private int height;

    public static void setSurfaceRender(SurfaceViewRenderer surfaceViewRenderer) {
        mSurfaceViewRenderer = surfaceViewRenderer;
    }

    public static void create(CameraSession.CreateSessionCallback createSessionCallback, CameraSession.Events events, Context context, CameraManager cameraManager, SurfaceTextureHelper surfaceTextureHelper, String str, int i, int i2, int i3) {
        new Camera2Session(createSessionCallback, events, context, cameraManager, surfaceTextureHelper, str, i, i2, i3);
    }

    public Camera2Session(CameraSession.CreateSessionCallback createSessionCallback, CameraSession.Events events, Context context, CameraManager cameraManager, SurfaceTextureHelper surfaceTextureHelper, String str, int i, int i2, int i3) {
        Logging.d(TAG, "Create new camera2 session on camera " + str);
        Handler handler = new Handler();
        this.cameraThreadHandler = handler;
        this.callback = createSessionCallback;
        this.events = events;
        this.width = i;
        this.height = i2;
        handler.postDelayed(this::start, 1000L);
    }

    private void start() {
        SDKLog.i(TAG, "Camera2Session startDecode  ");
        AutelPlayerManager.getInstance().addCodecListeners(TAG, this);
        this.callback.onDone(this);
    }

    @Override // com.autel.base.proguard.z0
    public void onRenderFrameTimestamp(long j) {
    }

    public void onRenderFrameSizeChanged(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    @Override // com.autel.base.proguard.z0
    public void onFrameStream(byte[] bArr, boolean z, int i, long j) {
    }

    @Override // com.autel.base.proguard.z0
    public void onFrameStream(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z, int i, int i2, int i3) {
        this.stride = i;
        this.sliceHeight = i2;
        if (bufferInfo.size < ((i * i2) * 3) / 2) {
            Logging.e(TAG, p0.a("Insufficient output buffer size: ").append(bufferInfo.size).append(" width:").append(i).append(" height:").append(i2).append(" stride:").append(this.stride).append(" strideHeight:").append(this.sliceHeight).toString());
            return;
        }
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        if (System.currentTimeMillis() - this.lastTime >= 1000) {
            this.lastTime = System.currentTimeMillis();
            SDKLog.d(TAG, p0.a("onFrameStream frameNum:").append(this.frameCount).append(" stride ").append(this.stride).append(" sliceHeight:").append(this.sliceHeight).append(" w:").append(i).append(" h:").append(i2).append(" \n byteBuffer:").append(byteBufferSlice.limit(bufferInfo.offset + bufferInfo.size)).append(" presentationTimeUs:").append(bufferInfo.presentationTimeUs).toString());
            this.frameCount = 0;
        }
        this.frameCount++;
        VideoFrame videoFrame = new VideoFrame(i3 == 19 ? YuvHelper.copyI420Buffer(byteBufferSlice, this.stride, this.sliceHeight, i, i2) : YuvHelper.copyNV12ToI420Buffer(byteBufferSlice, this.stride, this.sliceHeight, i, i2), 0, bufferInfo.presentationTimeUs * 100000);
        this.events.onFrameCaptured(this, videoFrame);
        videoFrame.release();
    }

    @Override // org.webrtc.CameraSession
    public void stop() {
    }
}
