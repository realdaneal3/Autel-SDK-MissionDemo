package org.webrtc;

import android.content.Context;
import android.graphics.Matrix;
import android.view.WindowManager;
import org.webrtc.VideoFrame;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/CameraSession.class */
interface CameraSession {

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/CameraSession$CreateSessionCallback.class */
    public interface CreateSessionCallback {
        void onDone(CameraSession cameraSession);

        void onFailure(FailureType failureType, String str);
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/CameraSession$Events.class */
    public interface Events {
        void onCameraOpening();

        void onCameraError(CameraSession cameraSession, String str);

        void onCameraDisconnected(CameraSession cameraSession);

        void onCameraClosed(CameraSession cameraSession);

        void onFrameCaptured(CameraSession cameraSession, VideoFrame videoFrame);
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/CameraSession$FailureType.class */
    public enum FailureType {
        ERROR,
        DISCONNECTED
    }

    static int getDeviceOrientation(Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    static VideoFrame.TextureBuffer createTextureBufferWithModifiedTransformMatrix(TextureBufferImpl textureBufferImpl, boolean z, int i) {
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        if (z) {
            matrix.preScale(-1.0f, 1.0f);
        }
        matrix.preRotate(i);
        matrix.preTranslate(-0.5f, -0.5f);
        return textureBufferImpl.applyTransformMatrix(matrix, textureBufferImpl.getWidth(), textureBufferImpl.getHeight());
    }

    void stop();
}
