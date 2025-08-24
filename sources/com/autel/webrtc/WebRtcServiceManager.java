package com.autel.webrtc;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.media.MediaCodec;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.text.TextUtils;
import com.autel.base.proguard.d1;
import com.autel.base.proguard.p0;
import com.autel.base.proguard.q0;
import com.autel.base.proguard.u0;
import com.autel.base.proguard.z0;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.module_player.player.AutelPlayerManager;
import com.autel.webrtc.PeerConnectionClient2;
import com.autel.webrtc.janus.JanusCommon;
import com.autel.webrtc.janus.JanusRTCEvents2;
import com.autel.webrtc.janus.JanusUtils;
import com.autel.webrtc.util.Constant;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.webrtc.AutelCodecCapturerAndroid;
import org.webrtc.Camera2Enumerator;
import org.webrtc.CameraEnumerator;
import org.webrtc.CameraVideoCapturer;
import org.webrtc.EglBase;
import org.webrtc.IceCandidate;
import org.webrtc.Logging;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SessionDescription;
import org.webrtc.StatsReport;
import org.webrtc.SurfaceViewRenderer;
import org.webrtc.VideoCapturer;
import org.webrtc.VideoFrame;
import org.webrtc.YuvHelper;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/WebRtcServiceManager.class */
public class WebRtcServiceManager implements PeerConnectionClient2.PeerConnectionEvents, JanusRTCEvents2, z0 {
    private static final String TAG = "WebRtcServiceManager";
    private static WebRtcServiceManager s_instance;
    private static Intent mediaProjectionPermissionResultData;
    private static int mediaProjectionPermissionResultCode;
    private Activity mContext;
    private boolean screencaptureEnabled;
    private boolean commandLineRun;
    private boolean iceConnected;
    private boolean isError;
    private long callStartedTimeMs = 0;
    private BigInteger localHandleId = BigInteger.ZERO;
    private long lastTime = 0;
    private int frameCount = 0;
    private String roomUrl = "eaglesnest.autelrobotics.cn";
    private String pwd = "123456";
    private long roomId = 0;
    private String userDisplay;

    @Nullable
    private PeerConnectionParameters peerConnectionParameters;

    @Nullable
    private PeerConnectionClient2 peerConnectionClient2;

    @Nullable
    private VideoLiveClient videoLiveClient;
    private DataChannelParameters dataChannelParameters;
    private final Vector<BigInteger> positionVector;
    private SurfaceViewRenderer mSurfaceViewRenderer;
    private int stride;
    private int sliceHeight;
    private CallbackListener callbackListener;

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/WebRtcServiceManager$CallbackListener.class */
    public interface CallbackListener {
        void onInit();
    }

    private WebRtcServiceManager() {
        q0.a().getClass();
        this.userDisplay = null;
        this.peerConnectionParameters = null;
        this.peerConnectionClient2 = null;
        this.videoLiveClient = null;
        this.dataChannelParameters = null;
        this.positionVector = new Vector<>();
        this.stride = 1280;
        this.sliceHeight = 960;
    }

    public static WebRtcServiceManager instance() {
        if (s_instance == null) {
            s_instance = new WebRtcServiceManager();
        }
        return s_instance;
    }

    @TargetApi(21)
    private void startScreenCapture() {
        this.mContext.startActivityForResult(((MediaProjectionManager) this.mContext.getSystemService("media_projection")).createScreenCaptureIntent(), 1);
    }

    private void setRendererMirror(int i) {
        this.mSurfaceViewRenderer.setMirror(true);
    }

    @Nullable
    private VideoCapturer createCameraCapturer(CameraEnumerator cameraEnumerator) {
        String[] deviceNames = cameraEnumerator.getDeviceNames();
        SDKLog.i(TAG, p0.a("Looking for other cameras.").append(deviceNames.length).toString());
        for (String str : deviceNames) {
            if (!cameraEnumerator.isFrontFacing(str)) {
                SDKLog.i(TAG, "Creating other camera capturer." + str);
                CameraVideoCapturer cameraVideoCapturerCreateCapturer = cameraEnumerator.createCapturer(str, null);
                if (cameraVideoCapturerCreateCapturer != null) {
                    return cameraVideoCapturerCreateCapturer;
                }
            }
        }
        SDKLog.i(TAG, "Looking for other cameras Camera 0, Facing back, Orientation 90 ");
        return cameraEnumerator.createCapturer("Camera 0, Facing back, Orientation 90", null);
    }

    @TargetApi(21)
    @Nullable
    private VideoCapturer createScreenCapturer() {
        if (mediaProjectionPermissionResultCode == -1) {
            return new AutelCodecCapturerAndroid(mediaProjectionPermissionResultData, new MediaProjection.Callback() { // from class: com.autel.webrtc.WebRtcServiceManager.7
                @Override // android.media.projection.MediaProjection.Callback
                public void onStop() {
                    WebRtcServiceManager.this.reportError("User revoked permission to capture the screen.");
                }
            });
        }
        reportError("User didn't give permission to capture the screen.");
        return null;
    }

    private void removeRendererMirror(int i) {
        this.mSurfaceViewRenderer.setMirror(false);
    }

    private void callConnected(BigInteger bigInteger) {
        SDKLog.i(TAG, "Call connected: delay=" + (System.currentTimeMillis() - this.callStartedTimeMs) + "ms");
        PeerConnectionClient2 peerConnectionClient2 = this.peerConnectionClient2;
        if (peerConnectionClient2 == null || this.isError) {
            SDKLog.w(TAG, "Call is connected in closed or error state");
        } else {
            peerConnectionClient2.setRender(this.mSurfaceViewRenderer);
            this.peerConnectionClient2.enableStatsEvents(true, 1000, bigInteger);
        }
    }

    private void disconnectWithErrorMessage(String str) {
        if (this.commandLineRun) {
            SDKLog.e(TAG, "Critical error: " + str);
            disconnect();
        }
    }

    private void logAndToast(String str) {
        SDKLog.d(TAG, str);
    }

    private void reportError(String str) {
        runOnUiThread(() -> {
            if (this.isError) {
                return;
            }
            this.isError = true;
            disconnectWithErrorMessage(str);
        });
    }

    private void runOnUiThread(final Runnable runnable) {
        u0.a().a(new d1(this.mContext) { // from class: com.autel.webrtc.WebRtcServiceManager.8
            @Override // com.autel.base.proguard.d1
            public void task() {
                runnable.run();
            }
        });
    }

    private boolean useCamera2() {
        return Camera2Enumerator.isSupported(this.mContext) && this.mContext.getIntent().getBooleanExtra(Constant.EXTRA_CAMERA2, true);
    }

    private boolean captureToTexture() {
        return this.mContext.getIntent().getBooleanExtra(Constant.EXTRA_CAPTURETOTEXTURE_ENABLED, false);
    }

    @Nullable
    private VideoCapturer createVideoCapturer() {
        return createCameraCapturer(new Camera2Enumerator(this.mContext));
    }

    private Map<String, String> getReportMap(StatsReport statsReport) {
        HashMap map = new HashMap();
        for (StatsReport.Value value : statsReport.values) {
            map.put(value.name, value.value);
        }
        return map;
    }

    public void setContext(Activity activity) {
        this.mContext = activity;
    }

    public VideoLiveClient getVideoLiveClient() {
        return this.videoLiveClient;
    }

    public boolean isWebRtcConnected() {
        return this.iceConnected;
    }

    public void setSurfaceViewRenderer(SurfaceViewRenderer surfaceViewRenderer) {
        this.mSurfaceViewRenderer = surfaceViewRenderer;
        PeerConnectionClient2 peerConnectionClient2 = this.peerConnectionClient2;
        if (peerConnectionClient2 != null) {
            peerConnectionClient2.setRender(surfaceViewRenderer);
        }
    }

    public synchronized void initConfig(EglBase eglBase, boolean z) {
        SDKLog.d(TAG, "initConfig");
        Intent intent = this.mContext.getIntent();
        if (!TextUtils.isEmpty(this.roomUrl)) {
            this.roomUrl = this.roomUrl.trim();
        }
        boolean booleanExtra = intent.getBooleanExtra(Constant.EXTRA_LOOPBACK, false);
        boolean booleanExtra2 = intent.getBooleanExtra(Constant.EXTRA_TRACING, false);
        int intExtra = intent.getIntExtra(Constant.EXTRA_VIDEO_WIDTH, 0);
        int intExtra2 = intent.getIntExtra(Constant.EXTRA_VIDEO_HEIGHT, 0);
        this.screencaptureEnabled = false;
        if (this.dataChannelParameters != null) {
            this.dataChannelParameters = null;
        }
        if (intent.getBooleanExtra(Constant.EXTRA_DATA_CHANNEL_ENABLED, false)) {
            DataChannelParameters dataChannelParameters = new DataChannelParameters();
            this.dataChannelParameters = dataChannelParameters;
            dataChannelParameters.setDataChannelParameters(true, -1, -1, "", false, -1);
        }
        if (this.peerConnectionParameters != null) {
            this.peerConnectionParameters = null;
        }
        PeerConnectionParameters peerConnectionParameters = new PeerConnectionParameters();
        this.peerConnectionParameters = peerConnectionParameters;
        peerConnectionParameters.setPeerConnectionParameters(true, booleanExtra, booleanExtra2, intExtra, intExtra2, 20, 200000, 4000, 100, PeerConnectionClient2.VIDEO_CODEC_VP8, true, false, 0, "OPUS", false, false, false, false, false, false, false, false, false, false, this.dataChannelParameters);
        this.commandLineRun = intent.getBooleanExtra(Constant.EXTRA_CMDLINE, false);
        int intExtra3 = intent.getIntExtra(Constant.EXTRA_RUNTIME, 0);
        if (this.videoLiveClient != null) {
            SDKLog.d(TAG, "initConfig videoLiveClient.disconnectFromServer");
            this.videoLiveClient.disconnectFromServer();
            this.videoLiveClient = null;
        }
        SDKLog.d(TAG, "initConfig VideoLiveClient");
        this.videoLiveClient = new VideoLiveClient(this);
        if (this.commandLineRun && intExtra3 > 0) {
            new Handler().postDelayed(() -> {
                disconnect();
            }, intExtra3);
        }
        PeerConnectionClient2 peerConnectionClient2 = this.peerConnectionClient2;
        if (peerConnectionClient2 != null) {
            peerConnectionClient2.close();
            this.peerConnectionClient2 = null;
        }
        this.peerConnectionClient2 = new PeerConnectionClient2(this.mContext, eglBase, this.peerConnectionParameters, this, this.dataChannelParameters);
        this.peerConnectionClient2.createPeerConnectionFactory(new PeerConnectionFactory.Options());
        if (z) {
            AutelPlayerManager.getInstance().addCodecListeners(TAG, this);
        }
    }

    @Override // com.autel.base.proguard.z0
    public void onRenderFrameTimestamp(long j) {
    }

    public void onRenderFrameSizeChanged(int i, int i2) {
        this.stride = i;
        this.sliceHeight = i2;
    }

    @Override // com.autel.base.proguard.z0
    public void onFrameStream(byte[] bArr, boolean z, int i, long j) {
    }

    @Override // com.autel.base.proguard.z0
    public void onFrameStream(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z, int i, int i2, int i3) {
        this.stride = i;
        this.sliceHeight = i2;
        if (bufferInfo.size < ((i * i2) * 3) / 2) {
            Logging.e(TAG, p0.a("Insufficient output buffer size: ").append(bufferInfo.size).toString());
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
        int i4 = this.stride;
        int i5 = this.sliceHeight;
        VideoFrame videoFrame = new VideoFrame(YuvHelper.copyI420Buffer(byteBufferSlice, i4, i5, i4, i5), 0, bufferInfo.presentationTimeUs * 100000);
        SurfaceViewRenderer surfaceViewRenderer = this.mSurfaceViewRenderer;
        if (surfaceViewRenderer != null) {
            surfaceViewRenderer.onFrame(videoFrame);
        }
        videoFrame.release();
    }

    public void startVideoSource() {
        PeerConnectionClient2 peerConnectionClient2 = this.peerConnectionClient2;
        if (peerConnectionClient2 == null || this.screencaptureEnabled) {
            return;
        }
        peerConnectionClient2.startVideoSource();
    }

    @Override // com.autel.webrtc.PeerConnectionClient2.PeerConnectionEvents
    public void onIceCandidate(final BigInteger bigInteger, final IceCandidate iceCandidate) {
        SDKLog.d(TAG, "========onIceCandidate=======");
        u0.a().a(new d1(this.mContext) { // from class: com.autel.webrtc.WebRtcServiceManager.1
            @Override // com.autel.base.proguard.d1
            public void task() {
                CallbackListener callbackListener = WebRtcServiceManager.this.callbackListener;
                if (callbackListener != null) {
                    callbackListener.onInit();
                }
                VideoLiveClient videoLiveClient = WebRtcServiceManager.this.videoLiveClient;
                if (videoLiveClient != null) {
                    IceCandidate iceCandidate2 = iceCandidate;
                    if (iceCandidate2 != null) {
                        videoLiveClient.trickleCandidate(bigInteger, iceCandidate2);
                    } else {
                        videoLiveClient.trickleCandidateComplete(bigInteger);
                    }
                }
            }
        });
    }

    @Override // com.autel.webrtc.PeerConnectionClient2.PeerConnectionEvents
    public void onIceCandidatesRemoved(BigInteger bigInteger, IceCandidate[] iceCandidateArr) {
        SDKLog.d(TAG, "========onIceCandidatesRemoved=======");
        runOnUiThread(new Runnable() { // from class: com.autel.webrtc.WebRtcServiceManager.2
            @Override // java.lang.Runnable
            public void run() {
                VideoLiveClient videoLiveClient = WebRtcServiceManager.this.videoLiveClient;
            }
        });
    }

    @Override // com.autel.webrtc.PeerConnectionClient2.PeerConnectionEvents
    public void onIceConnected(BigInteger bigInteger) {
        SDKLog.d(TAG, "========onIceConnected=======");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.callStartedTimeMs;
        runOnUiThread(() -> {
            logAndToast("ICE connected, delay=" + jCurrentTimeMillis + "ms");
            this.iceConnected = true;
            callConnected(bigInteger);
        });
    }

    @Override // com.autel.webrtc.PeerConnectionClient2.PeerConnectionEvents
    public void onIceDisconnected(BigInteger bigInteger) {
        SDKLog.d(TAG, "========onIceDisconnected=======");
    }

    @Override // com.autel.webrtc.PeerConnectionClient2.PeerConnectionEvents
    public void onPeerConnectionClosed(BigInteger bigInteger) {
        runOnUiThread(() -> {
            this.iceConnected = false;
            logAndToast("ICE onPeerConnectionClosed " + bigInteger);
        });
    }

    @Override // com.autel.webrtc.PeerConnectionClient2.PeerConnectionEvents
    public void onPeerConnectionStatsReady(BigInteger bigInteger, final StatsReport[] statsReportArr) {
        runOnUiThread(new Runnable() { // from class: com.autel.webrtc.WebRtcServiceManager.3
            @Override // java.lang.Runnable
            public void run() {
                WebRtcServiceManager.this.updateEncoderStatistics(statsReportArr);
            }
        });
    }

    @Override // com.autel.webrtc.PeerConnectionClient2.PeerConnectionEvents
    public void onPeerConnectionError(BigInteger bigInteger, String str) {
        reportError(str);
    }

    @Override // com.autel.webrtc.janus.JanusRTCEvents2
    public void onPublisherJoined(final BigInteger bigInteger) {
        runOnUiThread(new Runnable() { // from class: com.autel.webrtc.WebRtcServiceManager.4
            @Override // java.lang.Runnable
            public void run() {
                WebRtcServiceManager.this.onPublisherJoinedInternal(bigInteger);
            }
        });
    }

    @Override // com.autel.webrtc.janus.JanusRTCEvents2
    public void onRemoteJsep(final BigInteger bigInteger, final JSONObject jSONObject) {
        runOnUiThread(new Runnable() { // from class: com.autel.webrtc.WebRtcServiceManager.5
            @Override // java.lang.Runnable
            public void run() {
                WebRtcServiceManager.this.onRemoteJsepInternal(bigInteger, jSONObject);
            }
        });
    }

    public void onPublisherJoinedInternal(BigInteger bigInteger) {
        logAndToast("Creating peer connection, delay=" + (System.currentTimeMillis() - this.callStartedTimeMs) + "ms");
        VideoCapturer videoCapturerCreateVideoCapturer = null;
        if (this.peerConnectionParameters.videoCallEnabled) {
            videoCapturerCreateVideoCapturer = createVideoCapturer();
        }
        PeerConnectionClient2 peerConnectionClient2 = this.peerConnectionClient2;
        if (peerConnectionClient2 != null) {
            peerConnectionClient2.createPeerConnection(videoCapturerCreateVideoCapturer, bigInteger);
            logAndToast("Creating OFFER...");
            this.peerConnectionClient2.createOffer(bigInteger);
        }
    }

    public void onRemoteJsepInternal(BigInteger bigInteger, JSONObject jSONObject) {
        logAndToast("onPublisherRemoteJsepInternal, delay=" + (System.currentTimeMillis() - this.callStartedTimeMs) + "ms");
        if (this.peerConnectionClient2 == null) {
            SDKLog.e(TAG, "Received remote SDP for non-initilized peer connection.");
            return;
        }
        SessionDescription sessionDescriptionConvertJsonToSdp = JanusUtils.convertJsonToSdp(jSONObject);
        SessionDescription.Type type = sessionDescriptionConvertJsonToSdp.type;
        if (type == SessionDescription.Type.ANSWER) {
            this.peerConnectionClient2.setRemoteDescription(bigInteger, sessionDescriptionConvertJsonToSdp);
            logAndToast("Creating ANSWER...");
        } else if (type == SessionDescription.Type.OFFER) {
            this.peerConnectionClient2.subscriberHandleRemoteJsep(bigInteger, sessionDescriptionConvertJsonToSdp);
        }
    }

    @Override // com.autel.webrtc.janus.JanusRTCEvents2
    public void onLeft(final BigInteger bigInteger) {
        runOnUiThread(new Runnable() { // from class: com.autel.webrtc.WebRtcServiceManager.6
            @Override // java.lang.Runnable
            public void run() {
                WebRtcServiceManager.this.onLeftInternal(bigInteger);
            }
        });
    }

    public void onLeftInternal(BigInteger bigInteger) {
        if (bigInteger == this.localHandleId) {
            disconnect();
            return;
        }
        int i = 0;
        while (i < 5) {
            if (this.positionVector.get(i) == bigInteger) {
                while (i < 4) {
                    int i2 = i + ((i == 0 && this.positionVector.get(i + 1) == this.localHandleId) ? 2 : 1);
                    if (this.positionVector.get(i2) == BigInteger.ZERO) {
                        break;
                    }
                    this.peerConnectionClient2.setVideoRender(this.positionVector.get(i2), this.mSurfaceViewRenderer);
                    if (this.positionVector.get(i2) == this.localHandleId) {
                        removeRendererMirror(i2);
                        setRendererMirror(i);
                    }
                    Vector<BigInteger> vector = this.positionVector;
                    vector.set(i, vector.get(i2));
                    i = i2;
                }
                this.peerConnectionClient2.setVideoRender(bigInteger, null);
                this.peerConnectionClient2.dispose(bigInteger);
                this.positionVector.set(i, BigInteger.ZERO);
                return;
            }
            i++;
        }
    }

    @Override // com.autel.webrtc.janus.JanusRTCEvents2
    public void onNotification(String str) {
    }

    @Override // com.autel.webrtc.janus.JanusRTCEvents2
    public void onChannelClose() {
    }

    @Override // com.autel.webrtc.janus.JanusRTCEvents2
    public void onChannelError(String str) {
    }

    public void startCall(String str, long j, String str2) {
        SDKLog.e(TAG, p0.a("startCall AppRTC client  call.").append(this.roomUrl).toString());
        this.callStartedTimeMs = System.currentTimeMillis();
        String strTrim = str.trim();
        this.roomUrl = strTrim;
        this.pwd = str2;
        this.roomId = j;
        JanusCommon.JanusConnectionParameters janusConnectionParameters = new JanusCommon.JanusConnectionParameters(strTrim, str2, j, this.userDisplay, 5);
        VideoLiveClient videoLiveClient = this.videoLiveClient;
        if (videoLiveClient == null) {
            SDKLog.d(TAG, "webrtc startCall onFailed");
        } else {
            videoLiveClient.connectToServer(janusConnectionParameters);
            SDKLog.d(TAG, "webrtc startCall...");
        }
    }

    public void disconnect() {
        VideoLiveClient videoLiveClient = this.videoLiveClient;
        if (videoLiveClient != null) {
            videoLiveClient.disconnectFromServer();
            this.videoLiveClient = null;
        }
        this.iceConnected = false;
        PeerConnectionClient2 peerConnectionClient2 = this.peerConnectionClient2;
        if (peerConnectionClient2 != null) {
            peerConnectionClient2.close();
            this.peerConnectionClient2 = null;
        }
    }

    @Override // com.autel.webrtc.PeerConnectionClient2.PeerConnectionEvents
    public void onLocalDescription(final BigInteger bigInteger, final SessionDescription sessionDescription) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.callStartedTimeMs;
        runOnUiThread(new Runnable() { // from class: com.autel.webrtc.WebRtcServiceManager.9
            @Override // java.lang.Runnable
            public void run() {
                WebRtcServiceManager webRtcServiceManager = WebRtcServiceManager.this;
                if (webRtcServiceManager.videoLiveClient != null) {
                    webRtcServiceManager.logAndToast(p0.a("Sending ").append(sessionDescription.type).append(", delay=").append(jCurrentTimeMillis).append("ms").toString());
                    if (sessionDescription.type.equals(SessionDescription.Type.OFFER)) {
                        WebRtcServiceManager.this.videoLiveClient.publisherCreateOffer(bigInteger, sessionDescription);
                    } else {
                        WebRtcServiceManager.this.videoLiveClient.subscriberCreateAnswer(bigInteger, sessionDescription);
                    }
                    WebRtcServiceManager webRtcServiceManager2 = WebRtcServiceManager.this;
                    if (webRtcServiceManager2.peerConnectionClient2 == null) {
                        return;
                    }
                    if (webRtcServiceManager2.peerConnectionParameters.videoMaxBitrate > 0) {
                        SDKLog.d(WebRtcServiceManager.TAG, p0.a("Set video maximum bitrate: ").append(WebRtcServiceManager.this.peerConnectionParameters.videoMaxBitrate).toString());
                        WebRtcServiceManager webRtcServiceManager3 = WebRtcServiceManager.this;
                        webRtcServiceManager3.peerConnectionClient2.setVideoMaxBitrate(Integer.valueOf(webRtcServiceManager3.peerConnectionParameters.videoMaxBitrate), bigInteger);
                    }
                    if (WebRtcServiceManager.this.peerConnectionParameters.videoMinBitrate > 0) {
                        SDKLog.d(WebRtcServiceManager.TAG, p0.a("Set video minimum bitrate: ").append(WebRtcServiceManager.this.peerConnectionParameters.videoMinBitrate).toString());
                        WebRtcServiceManager webRtcServiceManager4 = WebRtcServiceManager.this;
                        webRtcServiceManager4.peerConnectionClient2.setVideoMinBitrate(Integer.valueOf(webRtcServiceManager4.peerConnectionParameters.videoMinBitrate), bigInteger);
                    }
                }
            }
        });
    }

    @Override // com.autel.webrtc.PeerConnectionClient2.PeerConnectionEvents
    public void onRemoteRender(BigInteger bigInteger) {
    }

    @Override // com.autel.webrtc.PeerConnectionClient2.PeerConnectionEvents
    public void onLocalRender(BigInteger bigInteger) {
    }

    public void sendMessageToWebRtc(String str) {
        VideoLiveClient videoLiveClient = this.videoLiveClient;
        if (videoLiveClient != null) {
            videoLiveClient.sendMessageToWebRtc(str);
        }
    }

    public void sendDataChannelMessage(String str) {
        PeerConnectionClient2 peerConnectionClient2 = this.peerConnectionClient2;
        if (peerConnectionClient2 != null) {
            peerConnectionClient2.sendDataChannelMessage(str);
        }
    }

    public void setCallbackListener(CallbackListener callbackListener) {
        this.callbackListener = callbackListener;
    }

    public void updateEncoderStatistics(StatsReport[] statsReportArr) {
        StringBuilder sb = new StringBuilder(128);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        String str = null;
        for (StatsReport statsReport : statsReportArr) {
            if (statsReport.type.equals("ssrc") && statsReport.id.contains("ssrc") && statsReport.id.contains("send")) {
                Map<String, String> reportMap = getReportMap(statsReport);
                String str2 = reportMap.get("googTrackId");
                if (str2 != null && str2.contains(PeerConnectionClient2.VIDEO_TRACK_ID)) {
                    str = reportMap.get("googFrameRateSent");
                    sb3.append(statsReport.id).append("\n");
                    for (StatsReport.Value value : statsReport.values) {
                        String strReplace = value.name.replace("goog", "send");
                        if (strReplace.equalsIgnoreCase("sendBandwidthLimitedResolution") || strReplace.equalsIgnoreCase("sendFrameWidthInput")) {
                            sb3.append(strReplace).append("=").append(value.value);
                            sb3.append("\n");
                        } else {
                            sb3.append(strReplace).append("=").append(value.value).append(" ");
                        }
                    }
                }
            } else if (statsReport.id.equals("bweforvideo")) {
                getReportMap(statsReport);
                sb2.append(statsReport.id).append("\n");
                for (StatsReport.Value value2 : statsReport.values) {
                    sb2.append(value2.name).append("=").append(value2.value).append("    ");
                }
            }
        }
        String str3 = str;
        SDKLog.d(TAG, p0.a(" bwestat info:").append(sb2.toString()).toString());
        SDKLog.d(TAG, " videoSendStat info   :" + sb3.toString());
        if (str3 != null) {
            sb.append("Fps:  ").append(str).append("\n");
        }
        SDKLog.d(TAG, p0.a(" encoderStat info     :").append(sb.toString()).toString());
    }
}
