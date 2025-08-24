package com.autel.webrtc;

import android.content.Context;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import com.autel.base.proguard.e;
import com.autel.base.proguard.j;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelBooleanConvert;
import com.autel.webrtc.janus.JanusConnection2;
import de.tavendo.autobahn.WebSocket;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.Nullable;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.CameraVideoCapturer;
import org.webrtc.DataChannel;
import org.webrtc.DefaultVideoDecoderFactory;
import org.webrtc.DefaultVideoEncoderFactory;
import org.webrtc.EglBase;
import org.webrtc.IceCandidate;
import org.webrtc.Logging;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.SdpObserver;
import org.webrtc.SessionDescription;
import org.webrtc.SoftwareVideoDecoderFactory;
import org.webrtc.SoftwareVideoEncoderFactory;
import org.webrtc.StatsObserver;
import org.webrtc.StatsReport;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;
import org.webrtc.VideoCapturer;
import org.webrtc.VideoDecoderFactory;
import org.webrtc.VideoEncoderFactory;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;
import org.webrtc.audio.AudioDeviceModule;
import org.webrtc.audio.JavaAudioDeviceModule;
import org.webrtc.audio.LegacyAudioDeviceModule;
import org.webrtc.voiceengine.WebRtcAudioManager;
import org.webrtc.voiceengine.WebRtcAudioRecord;
import org.webrtc.voiceengine.WebRtcAudioTrack;
import org.webrtc.voiceengine.WebRtcAudioUtils;

/* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/PeerConnectionClient2.class */
public class PeerConnectionClient2 {
    public static final String VIDEO_TRACK_ID = "ARDAMSv0";
    public static final String AUDIO_TRACK_ID = "ARDAMSa0";
    public static final String VIDEO_TRACK_TYPE = "video";
    private static final String TAG = "PCRTCClient";
    public static final String VIDEO_CODEC_VP8 = "VP8";
    public static final String VIDEO_CODEC_VP9 = "VP9";
    public static final String VIDEO_CODEC_H264 = "H264";
    private static final String VIDEO_CODEC_H264_BASELINE = "H264 Baseline";
    private static final String VIDEO_CODEC_H264_HIGH = "H264 High";
    private static final String AUDIO_CODEC_OPUS = "opus";
    private static final String AUDIO_CODEC_ISAC = "ISAC";
    private static final String VIDEO_CODEC_PARAM_START_BITRATE = "x-google-start-bitrate";
    private static final String VIDEO_FLEXFEC_FIELDTRIAL = "WebRTC-FlexFEC-03-Advertised/Enabled/WebRTC-FlexFEC-03/Enabled/";
    private static final String VIDEO_VP8_INTEL_HW_ENCODER_FIELDTRIAL = "WebRTC-IntelVP8/Enabled/";
    private static final String DISABLE_WEBRTC_AGC_FIELDTRIAL = "WebRTC-Audio-MinimizeResamplingOnMobile/Enabled/";
    private static final String AUDIO_CODEC_PARAM_BITRATE = "maxaveragebitrate";
    private static final String AUDIO_ECHO_CANCELLATION_CONSTRAINT = "googEchoCancellation";
    private static final String AUDIO_AUTO_GAIN_CONTROL_CONSTRAINT = "googAutoGainControl";
    private static final String AUDIO_HIGH_PASS_FILTER_CONSTRAINT = "googHighpassFilter";
    private static final String AUDIO_NOISE_SUPPRESSION_CONSTRAINT = "googNoiseSuppression";
    private static final String DTLS_SRTP_KEY_AGREEMENT_CONSTRAINT = "DtlsSrtpKeyAgreement";
    private static final int HD_VIDEO_WIDTH = 1280;
    private static final int HD_VIDEO_HEIGHT = 720;
    private static final int BPS_IN_KBPS = 1000;
    private static final String RTCEVENTLOG_OUTPUT_DIR_NAME = "rtc_event_log";
    private final EglBase rootEglBase;
    private final Context appContext;
    private final PeerConnectionParameters peerConnectionParameters;
    private final PeerConnectionEvents events;

    @Nullable
    private PeerConnectionFactory factory;

    @Nullable
    private ConcurrentHashMap<BigInteger, JanusConnection2> peerConnectionMap;

    @Nullable
    private ConcurrentHashMap<BigInteger, proxyVideoSinks> videoSinkMap;

    @Nullable
    private AudioSource audioSource;

    @Nullable
    private SurfaceTextureHelper surfaceTextureHelper;

    @Nullable
    private VideoSource videoSource;
    private boolean preferIsac;
    private boolean videoCapturerStopped;
    private boolean isError;

    @Nullable
    private VideoSink localSink;

    @Nullable
    private List<VideoSink> remoteSinks;
    private int videoWidth;
    private int videoHeight;
    private int videoFps;
    private MediaConstraints audioConstraints;
    private MediaConstraints sdpMediaConstraints;

    @Nullable
    private List<IceCandidate> queuedRemoteCandidates;
    private boolean isInitiator;

    @Nullable
    private SessionDescription localSdp;

    @Nullable
    private VideoCapturer videoCapturer;

    @Nullable
    private VideoTrack localVideoTrack;

    @Nullable
    private VideoTrack remoteVideoTrack;

    @Nullable
    private RtpSender localVideoSender;

    @Nullable
    private AudioTrack localAudioTrack;

    @Nullable
    private DataChannel dataChannel;
    private final boolean dataChannelEnabled;

    @Nullable
    private RtcEventLog rtcEventLog;
    public static final /* synthetic */ boolean $assertionsDisabled = !PeerConnectionClient2.class.desiredAssertionStatus();
    private static final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Timer statsTimer = new Timer();
    private boolean renderVideo = true;
    private boolean enableAudio = true;

    @Nullable
    private RecordedAudioToFileController saveRecordedAudioToFile = null;

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/PeerConnectionClient2$PCObserver.class */
    public class PCObserver implements PeerConnection.Observer {
        private JanusConnection2 connection;
        private PeerConnection peerConnection;

        private PCObserver() {
        }

        public void setConnection(JanusConnection2 janusConnection2) {
            this.connection = janusConnection2;
            this.peerConnection = janusConnection2.peerConnection;
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceCandidate(IceCandidate iceCandidate) {
            PeerConnectionClient2.executor.execute(() -> {
                PeerConnectionClient2.this.events.onIceCandidate(this.connection.handleId, iceCandidate);
            });
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceCandidatesRemoved(IceCandidate[] iceCandidateArr) {
            PeerConnectionClient2.executor.execute(() -> {
                PeerConnectionClient2.this.events.onIceCandidatesRemoved(this.connection.handleId, iceCandidateArr);
            });
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onSignalingChange(PeerConnection.SignalingState signalingState) {
            SDKLog.d(PeerConnectionClient2.TAG, "SignalingState: " + signalingState);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState) {
            PeerConnectionClient2.executor.execute(() -> {
                SDKLog.d(PeerConnectionClient2.TAG, "IceConnectionState: " + iceConnectionState);
                if (iceConnectionState == PeerConnection.IceConnectionState.CONNECTED) {
                    PeerConnectionClient2.this.events.onIceConnected(this.connection.handleId);
                    return;
                }
                if (iceConnectionState == PeerConnection.IceConnectionState.DISCONNECTED) {
                    PeerConnectionClient2.this.events.onIceDisconnected(this.connection.handleId);
                } else if (iceConnectionState == PeerConnection.IceConnectionState.FAILED) {
                    PeerConnectionClient2.this.reportError("ICE connection failed.");
                    PeerConnectionClient2.this.events.onPeerConnectionClosed(this.connection.handleId);
                }
            });
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceGatheringChange(PeerConnection.IceGatheringState iceGatheringState) {
            SDKLog.d(PeerConnectionClient2.TAG, "IceGatheringState: " + iceGatheringState);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onIceConnectionReceivingChange(boolean z) {
            SDKLog.d(PeerConnectionClient2.TAG, "IceConnectionReceiving changed to " + z);
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onAddStream(final MediaStream mediaStream) {
            PeerConnectionClient2.executor.execute(new Runnable() { // from class: com.autel.webrtc.PeerConnectionClient2.PCObserver.1
                @Override // java.lang.Runnable
                public void run() {
                    PCObserver pCObserver = PCObserver.this;
                    if (pCObserver.peerConnection == null || PeerConnectionClient2.this.isError) {
                        return;
                    }
                    SDKLog.d(PeerConnectionClient2.TAG, p0.a("==onAddStream tracks size:").append(mediaStream.videoTracks.size()).toString());
                    if (mediaStream.videoTracks.size() == 1) {
                        PeerConnectionClient2.this.remoteVideoTrack = mediaStream.videoTracks.get(0);
                        PeerConnectionClient2.this.remoteVideoTrack.setEnabled(true);
                        PCObserver pCObserver2 = PCObserver.this;
                        JanusConnection2 janusConnection2 = pCObserver2.connection;
                        PeerConnectionClient2 peerConnectionClient2 = PeerConnectionClient2.this;
                        VideoTrack videoTrack = peerConnectionClient2.remoteVideoTrack;
                        janusConnection2.videoTrack = videoTrack;
                        videoTrack.addSink(peerConnectionClient2.videoSinkMap.get(janusConnection2.handleId));
                        PCObserver pCObserver3 = PCObserver.this;
                        PeerConnectionClient2.this.events.onRemoteRender(pCObserver3.connection.handleId);
                    }
                }
            });
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onRemoveStream(MediaStream mediaStream) {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onDataChannel(final DataChannel dataChannel) {
            SDKLog.d(PeerConnectionClient2.TAG, p0.a("New Data channel ").append(dataChannel.label()).toString());
            if (PeerConnectionClient2.this.dataChannelEnabled) {
                dataChannel.registerObserver(new DataChannel.Observer() { // from class: com.autel.webrtc.PeerConnectionClient2.PCObserver.2
                    @Override // org.webrtc.DataChannel.Observer
                    public void onBufferedAmountChange(long j) {
                        SDKLog.d(PeerConnectionClient2.TAG, p0.a("Data channel buffered amount changed: ").append(dataChannel.label()).append(": ").append(dataChannel.state()).toString());
                    }

                    @Override // org.webrtc.DataChannel.Observer
                    public void onStateChange() {
                        SDKLog.d(PeerConnectionClient2.TAG, p0.a("Data channel state changed: ").append(dataChannel.label()).append(": ").append(dataChannel.state()).toString());
                    }

                    @Override // org.webrtc.DataChannel.Observer
                    public void onMessage(DataChannel.Buffer buffer) {
                        if (buffer.binary) {
                            SDKLog.d(PeerConnectionClient2.TAG, p0.a("Received binary msg over ").append(dataChannel).toString());
                            return;
                        }
                        ByteBuffer byteBuffer = buffer.data;
                        byte[] bArr = new byte[byteBuffer.capacity()];
                        byteBuffer.get(bArr);
                        SDKLog.d(PeerConnectionClient2.TAG, "Got msg: " + new String(bArr, Charset.forName(WebSocket.UTF8_ENCODING)) + " over " + dataChannel);
                    }
                });
            }
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onRenegotiationNeeded() {
        }

        @Override // org.webrtc.PeerConnection.Observer
        public void onAddTrack(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr) {
            SDKLog.d(PeerConnectionClient2.TAG, p0.a("==onAddTrack mediaStreams size:").append(mediaStreamArr.length).toString());
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/PeerConnectionClient2$PeerConnectionEvents.class */
    public interface PeerConnectionEvents {
        void onLocalDescription(BigInteger bigInteger, SessionDescription sessionDescription);

        void onIceCandidate(BigInteger bigInteger, IceCandidate iceCandidate);

        void onIceCandidatesRemoved(BigInteger bigInteger, IceCandidate[] iceCandidateArr);

        void onIceConnected(BigInteger bigInteger);

        void onIceDisconnected(BigInteger bigInteger);

        void onPeerConnectionClosed(BigInteger bigInteger);

        void onPeerConnectionStatsReady(BigInteger bigInteger, StatsReport[] statsReportArr);

        void onPeerConnectionError(BigInteger bigInteger, String str);

        void onLocalRender(BigInteger bigInteger);

        void onRemoteRender(BigInteger bigInteger);
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/PeerConnectionClient2$SDPObserver.class */
    public class SDPObserver implements SdpObserver {
        private PeerConnection peerConnection;
        private SDPObserver sdpObserver;
        private BigInteger handleId;
        private SessionDescription localSdp;
        private boolean type;

        public SDPObserver() {
        }

        public void setConnection(JanusConnection2 janusConnection2) {
            this.peerConnection = janusConnection2.peerConnection;
            this.sdpObserver = janusConnection2.sdpObserver;
            this.handleId = janusConnection2.handleId;
            this.type = janusConnection2.type;
        }

        @Override // org.webrtc.SdpObserver
        public void onCreateSuccess(SessionDescription sessionDescription) {
            if (this.localSdp != null) {
                PeerConnectionClient2.this.reportError("Multiple SDP create.");
                return;
            }
            String strPreferCodec = sessionDescription.description;
            if (PeerConnectionClient2.this.preferIsac) {
                strPreferCodec = PeerConnectionClient2.preferCodec(strPreferCodec, PeerConnectionClient2.AUDIO_CODEC_ISAC, true);
            }
            if (PeerConnectionClient2.this.isVideoCallEnabled()) {
                strPreferCodec = PeerConnectionClient2.preferCodec(strPreferCodec, PeerConnectionClient2.getSdpVideoCodecName(PeerConnectionClient2.this.peerConnectionParameters), false);
            }
            SessionDescription sessionDescription2 = new SessionDescription(sessionDescription.type, strPreferCodec);
            this.localSdp = sessionDescription2;
            PeerConnectionClient2.executor.execute(() -> {
                if (this.peerConnection == null || PeerConnectionClient2.this.isError) {
                    return;
                }
                SDKLog.d(PeerConnectionClient2.TAG, p0.a("Set local SDP from ").append(sessionDescription2.type).toString());
                this.peerConnection.setLocalDescription(this.sdpObserver, sessionDescription2);
            });
        }

        @Override // org.webrtc.SdpObserver
        public void onSetSuccess() {
            PeerConnectionClient2.executor.execute(() -> {
                PeerConnection peerConnection = this.peerConnection;
                if (peerConnection == null || PeerConnectionClient2.this.isError) {
                    return;
                }
                if (this.type) {
                    if (peerConnection.getRemoteDescription() == null) {
                        SDKLog.d(PeerConnectionClient2.TAG, "Local SDP set succesfully");
                        PeerConnectionClient2.this.events.onLocalDescription(this.handleId, this.localSdp);
                        return;
                    } else {
                        SDKLog.d(PeerConnectionClient2.TAG, "Remote SDP set succesfully");
                        PeerConnectionClient2.this.drainCandidates(this.handleId);
                        return;
                    }
                }
                if (peerConnection.getLocalDescription() == null) {
                    SDKLog.d(PeerConnectionClient2.TAG, "Remote SDP set succesfully");
                    return;
                }
                SDKLog.d(PeerConnectionClient2.TAG, "Local SDP set succesfully");
                PeerConnectionClient2.this.events.onLocalDescription(this.handleId, this.localSdp);
                PeerConnectionClient2.this.drainCandidates(this.handleId);
            });
        }

        @Override // org.webrtc.SdpObserver
        public void onCreateFailure(String str) {
            PeerConnectionClient2.this.reportError(e.a("createSDP error: ", str));
        }

        @Override // org.webrtc.SdpObserver
        public void onSetFailure(String str) {
            PeerConnectionClient2.this.reportError(e.a("setSDP error: ", str));
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/webrtc/PeerConnectionClient2$proxyVideoSinks.class */
    public static class proxyVideoSinks implements VideoSink {
        private VideoSink target = null;

        @Override // org.webrtc.VideoSink
        public synchronized void onFrame(VideoFrame videoFrame) {
            VideoSink videoSink = this.target;
            if (videoSink == null) {
                return;
            }
            videoSink.onFrame(videoFrame);
        }

        public synchronized void setTarget(VideoSink videoSink) {
            this.target = videoSink;
        }

        public synchronized void reset() {
            this.target = null;
        }
    }

    public PeerConnectionClient2(Context context, EglBase eglBase, PeerConnectionParameters peerConnectionParameters, PeerConnectionEvents peerConnectionEvents, DataChannelParameters dataChannelParameters) {
        this.rootEglBase = eglBase;
        this.appContext = context;
        this.events = peerConnectionEvents;
        this.peerConnectionParameters = peerConnectionParameters;
        this.dataChannelEnabled = dataChannelParameters != null;
        this.peerConnectionMap = new ConcurrentHashMap<>();
        this.videoSinkMap = new ConcurrentHashMap<>();
        SDKLog.d(TAG, p0.a("Preferred video codec: ").append(getSdpVideoCodecName(peerConnectionParameters)).toString());
        String fieldTrials = getFieldTrials(peerConnectionParameters);
        executor.execute(() -> {
            SDKLog.d(TAG, "Initialize WebRTC. Field trials: " + fieldTrials);
            PeerConnectionFactory.initialize(PeerConnectionFactory.InitializationOptions.builder(context).setFieldTrials(fieldTrials).setEnableInternalTracer(true).createInitializationOptions());
        });
    }

    private boolean isVideoCallEnabled() {
        return this.peerConnectionParameters.videoCallEnabled && this.videoCapturer != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.autel.webrtc.PeerConnectionClient2] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v19, types: [org.webrtc.audio.AudioDeviceModule] */
    private void createPeerConnectionFactoryInternal(PeerConnectionFactory.Options options) {
        VideoEncoderFactory softwareVideoEncoderFactory;
        VideoEncoderFactory videoEncoderFactory;
        VideoDecoderFactory softwareVideoDecoderFactory;
        VideoDecoderFactory videoDecoderFactory;
        VideoEncoderFactory defaultVideoEncoderFactory;
        VideoDecoderFactory defaultVideoDecoderFactory;
        this.isError = false;
        if (this.peerConnectionParameters.tracing) {
            PeerConnectionFactory.startInternalTracingCapture(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "webrtc-trace.txt");
        }
        String str = this.peerConnectionParameters.audioCodec;
        this.preferIsac = str != null && str.equals(AUDIO_CODEC_ISAC);
        AudioDeviceModule audioDeviceModuleCreateLegacyAudioDevice = this.peerConnectionParameters.useLegacyAudioDevice ? createLegacyAudioDevice() : createJavaAudioDevice();
        if (options != null) {
            SDKLog.d(TAG, p0.a("Factory networkIgnoreMask option: ").append(options.networkIgnoreMask).toString());
        }
        ?? r0 = this;
        boolean zEquals = VIDEO_CODEC_H264_HIGH.equals(r0.peerConnectionParameters.videoCodec);
        try {
            if (r0.peerConnectionParameters.videoCodecHwAcceleration) {
                videoEncoderFactory = defaultVideoEncoderFactory;
                defaultVideoEncoderFactory = new DefaultVideoEncoderFactory(this.rootEglBase.getEglBaseContext(), true, zEquals);
                videoDecoderFactory = defaultVideoDecoderFactory;
                defaultVideoDecoderFactory = new DefaultVideoDecoderFactory(this.rootEglBase.getEglBaseContext());
            } else {
                videoEncoderFactory = softwareVideoEncoderFactory;
                softwareVideoEncoderFactory = new SoftwareVideoEncoderFactory();
                videoDecoderFactory = softwareVideoDecoderFactory;
                softwareVideoDecoderFactory = new SoftwareVideoDecoderFactory();
            }
            r0 = audioDeviceModuleCreateLegacyAudioDevice;
            this.factory = PeerConnectionFactory.builder().setOptions(options).setAudioDeviceModule(audioDeviceModuleCreateLegacyAudioDevice).setVideoEncoderFactory(videoEncoderFactory).setVideoDecoderFactory(videoDecoderFactory).createPeerConnectionFactory();
            SDKLog.d(TAG, "Peer connection factory created.");
            r0.release();
        } catch (Exception unused) {
            r0.printStackTrace();
        }
    }

    private void createMediaConstraintsInternal() {
        if (isVideoCallEnabled()) {
            PeerConnectionParameters peerConnectionParameters = this.peerConnectionParameters;
            int i = peerConnectionParameters.videoWidth;
            this.videoWidth = i;
            int i2 = peerConnectionParameters.videoHeight;
            this.videoHeight = i2;
            int i3 = peerConnectionParameters.videoFps;
            this.videoFps = i3;
            if (i == 0 || i2 == 0) {
                this.videoWidth = 1280;
                this.videoHeight = 720;
            }
            if (i3 == 0) {
                this.videoFps = 30;
            }
            Logging.d(TAG, p0.a("Capturing format: ").append(this.videoWidth).append("x").append(this.videoHeight).append("@").append(this.videoFps).toString());
        }
        this.audioConstraints = new MediaConstraints();
        if (this.peerConnectionParameters.noAudioProcessing) {
            SDKLog.d(TAG, "Disabling audio processing");
            this.audioConstraints.mandatory.add(new MediaConstraints.KeyValuePair(AUDIO_ECHO_CANCELLATION_CONSTRAINT, "false"));
            this.audioConstraints.mandatory.add(new MediaConstraints.KeyValuePair(AUDIO_AUTO_GAIN_CONTROL_CONSTRAINT, "false"));
            this.audioConstraints.mandatory.add(new MediaConstraints.KeyValuePair(AUDIO_HIGH_PASS_FILTER_CONSTRAINT, "false"));
            this.audioConstraints.mandatory.add(new MediaConstraints.KeyValuePair(AUDIO_NOISE_SUPPRESSION_CONSTRAINT, "false"));
        }
        MediaConstraints mediaConstraints = new MediaConstraints();
        this.sdpMediaConstraints = mediaConstraints;
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("OfferToReceiveAudio", AutelBooleanConvert.CONSTANT_TRUE));
        this.sdpMediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("OfferToReceiveVideo", Boolean.toString(isVideoCallEnabled())));
    }

    private void createPeerConnectionInternal(BigInteger bigInteger) throws FileNotFoundException {
        if (this.factory == null || this.isError) {
            SDKLog.e(TAG, "Peerconnection factory is not created");
            return;
        }
        SDKLog.d(TAG, "Create peer connection.");
        this.queuedRemoteCandidates = new ArrayList();
        SDKLog.d(TAG, "createPeerConnectioning...");
        PeerConnection peerConnectionCreatePeerConnection = createPeerConnection(bigInteger, true);
        DataChannel dataChannelCreateDataChannel = peerConnectionCreatePeerConnection.createDataChannel(TAG, new DataChannel.Init());
        this.dataChannel = dataChannelCreateDataChannel;
        dataChannelCreateDataChannel.registerObserver(new DataChannel.Observer() { // from class: com.autel.webrtc.PeerConnectionClient2.5
            @Override // org.webrtc.DataChannel.Observer
            public void onBufferedAmountChange(long j) {
            }

            @Override // org.webrtc.DataChannel.Observer
            public void onStateChange() {
                Logging.d(PeerConnectionClient2.TAG, "onStateChange-> ");
            }

            @Override // org.webrtc.DataChannel.Observer
            public void onMessage(DataChannel.Buffer buffer) {
                ByteBuffer byteBuffer = buffer.data;
                byte[] bArr = new byte[byteBuffer.capacity()];
                byteBuffer.get(bArr);
                Logging.d(PeerConnectionClient2.TAG, "onMessage-> " + new String(bArr));
            }
        });
        Logging.enableLogToDebugOutput(Logging.Severity.LS_INFO);
        List<String> listSingletonList = Collections.singletonList("ARDAMS");
        if (isVideoCallEnabled()) {
            peerConnectionCreatePeerConnection.addTrack(createVideoTrack(bigInteger, this.videoCapturer), listSingletonList);
            this.events.onLocalRender(bigInteger);
        }
        peerConnectionCreatePeerConnection.addTrack(createAudioTrack(), listSingletonList);
        if (isVideoCallEnabled()) {
            findVideoSender(bigInteger);
        }
        if (this.peerConnectionParameters.aecDump) {
            try {
                this.factory.startAecDump(ParcelFileDescriptor.open(new File(Environment.getExternalStorageDirectory().getPath() + File.separator + "Download/audio.aecdump"), 1006632960).detachFd(), -1);
            } catch (IOException e) {
                SDKLog.e(TAG, "Can not open aecdump file", e);
            }
        }
        RecordedAudioToFileController recordedAudioToFileController = this.saveRecordedAudioToFile;
        if (recordedAudioToFileController != null && recordedAudioToFileController.start()) {
            SDKLog.d(TAG, "Recording input audio to file is activated");
        }
        SDKLog.d(TAG, "Peer connection created.");
    }

    private PeerConnection createPeerConnection(BigInteger bigInteger, boolean z) {
        SDKLog.d(TAG, "Create peer connection.");
        PeerConnection.IceServer iceServer = new PeerConnection.IceServer("stun:eaglesnest.autelrobotics.cn:3478");
        ArrayList arrayList = new ArrayList();
        arrayList.add(iceServer);
        PeerConnection.RTCConfiguration rTCConfiguration = new PeerConnection.RTCConfiguration(arrayList);
        rTCConfiguration.tcpCandidatePolicy = PeerConnection.TcpCandidatePolicy.DISABLED;
        rTCConfiguration.bundlePolicy = PeerConnection.BundlePolicy.MAXBUNDLE;
        rTCConfiguration.rtcpMuxPolicy = PeerConnection.RtcpMuxPolicy.REQUIRE;
        rTCConfiguration.continualGatheringPolicy = PeerConnection.ContinualGatheringPolicy.GATHER_CONTINUALLY;
        rTCConfiguration.keyType = PeerConnection.KeyType.ECDSA;
        rTCConfiguration.enableDtlsSrtp = Boolean.TRUE;
        rTCConfiguration.sdpSemantics = PeerConnection.SdpSemantics.UNIFIED_PLAN;
        PCObserver pCObserver = new PCObserver();
        SDPObserver sDPObserver = new SDPObserver();
        PeerConnection peerConnectionCreatePeerConnection = this.factory.createPeerConnection(rTCConfiguration, pCObserver);
        JanusConnection2 janusConnection2 = new JanusConnection2();
        janusConnection2.handleId = bigInteger;
        janusConnection2.sdpObserver = sDPObserver;
        janusConnection2.peerConnection = peerConnectionCreatePeerConnection;
        janusConnection2.type = z;
        SDKLog.d(TAG, "We are putting handleId=" + bigInteger);
        this.peerConnectionMap.put(bigInteger, janusConnection2);
        this.videoSinkMap.put(bigInteger, new proxyVideoSinks());
        pCObserver.setConnection(janusConnection2);
        sDPObserver.setConnection(janusConnection2);
        SDKLog.d(TAG, "Peer connection created.");
        return peerConnectionCreatePeerConnection;
    }

    private File createRtcEventLogOutputFile() {
        return new File(this.appContext.getDir(RTCEVENTLOG_OUTPUT_DIR_NAME, 0), p0.a("event_log_").append(new SimpleDateFormat("yyyyMMdd_hhmm_ss", Locale.getDefault()).format(new Date())).append(".log").toString());
    }

    private void closeInternal() {
        PeerConnectionFactory peerConnectionFactory = this.factory;
        if (peerConnectionFactory != null && this.peerConnectionParameters.aecDump) {
            peerConnectionFactory.stopAecDump();
        }
        SDKLog.d(TAG, "Closing peer connection.");
        this.statsTimer.cancel();
        ConcurrentHashMap<BigInteger, JanusConnection2> concurrentHashMap = this.peerConnectionMap;
        if (concurrentHashMap != null) {
            for (JanusConnection2 janusConnection2 : concurrentHashMap.values()) {
                PeerConnection peerConnection = janusConnection2.peerConnection;
                if (peerConnection != null) {
                    peerConnection.dispose();
                    janusConnection2.peerConnection = null;
                }
            }
        }
        if (!$assertionsDisabled && this.peerConnectionMap == null) {
            throw new AssertionError();
        }
        this.peerConnectionMap.clear();
        ConcurrentHashMap<BigInteger, proxyVideoSinks> concurrentHashMap2 = this.videoSinkMap;
        if (concurrentHashMap2 != null) {
            for (proxyVideoSinks proxyvideosinks : concurrentHashMap2.values()) {
                if (proxyvideosinks != null) {
                    proxyvideosinks.reset();
                }
            }
        }
        if (!$assertionsDisabled && this.videoSinkMap == null) {
            throw new AssertionError();
        }
        this.videoSinkMap.clear();
        SDKLog.d(TAG, "Closing audio source.");
        AudioSource audioSource = this.audioSource;
        if (audioSource != null) {
            audioSource.dispose();
            this.audioSource = null;
        }
        SDKLog.d(TAG, "Stopping capture.");
        VideoCapturer videoCapturer = this.videoCapturer;
        if (videoCapturer != null) {
            try {
                videoCapturer.stopCapture();
                this.videoCapturerStopped = true;
                this.videoCapturer.dispose();
                this.videoCapturer = null;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        SDKLog.d(TAG, "Closing video source.");
        VideoSource videoSource = this.videoSource;
        if (videoSource != null) {
            videoSource.dispose();
            this.videoSource = null;
        }
        SurfaceTextureHelper surfaceTextureHelper = this.surfaceTextureHelper;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.dispose();
            this.surfaceTextureHelper = null;
        }
        this.localSink = null;
        this.remoteSinks = null;
        SDKLog.d(TAG, "Closing peer connection factory.");
        PeerConnectionFactory peerConnectionFactory2 = this.factory;
        if (peerConnectionFactory2 != null) {
            peerConnectionFactory2.dispose();
            this.factory = null;
        }
        SDKLog.d(TAG, "Closing peer connection done.");
        PeerConnectionFactory.stopInternalTracingCapture();
        PeerConnectionFactory.shutdownInternalTracer();
    }

    private void getStats(final BigInteger bigInteger) {
        PeerConnection peerConnection;
        ConcurrentHashMap<BigInteger, JanusConnection2> concurrentHashMap = this.peerConnectionMap;
        if (concurrentHashMap == null || concurrentHashMap.get(bigInteger) == null || (peerConnection = ((JanusConnection2) Objects.requireNonNull(this.peerConnectionMap.get(bigInteger))).peerConnection) == null || this.isError || peerConnection.getStats(new StatsObserver() { // from class: com.autel.webrtc.PeerConnectionClient2.6
            @Override // org.webrtc.StatsObserver
            public void onComplete(StatsReport[] statsReportArr) {
                PeerConnectionClient2.this.events.onPeerConnectionStatsReady(bigInteger, statsReportArr);
            }
        }, null)) {
            return;
        }
        SDKLog.e(TAG, "getStats() returns false!");
    }

    private void reportError(String str) {
        SDKLog.e(TAG, "Peerconnection error: " + str);
        executor.execute(() -> {
            if (this.isError) {
                return;
            }
            this.isError = true;
        });
    }

    @Nullable
    private AudioTrack createAudioTrack() {
        AudioSource audioSourceCreateAudioSource = ((PeerConnectionFactory) Objects.requireNonNull(this.factory)).createAudioSource(this.audioConstraints);
        this.audioSource = audioSourceCreateAudioSource;
        AudioTrack audioTrackCreateAudioTrack = this.factory.createAudioTrack(AUDIO_TRACK_ID, audioSourceCreateAudioSource);
        this.localAudioTrack = audioTrackCreateAudioTrack;
        audioTrackCreateAudioTrack.setEnabled(this.enableAudio);
        return this.localAudioTrack;
    }

    @Nullable
    private VideoTrack createVideoTrack(BigInteger bigInteger, VideoCapturer videoCapturer) {
        this.surfaceTextureHelper = SurfaceTextureHelper.create("CaptureThread", this.rootEglBase.getEglBaseContext());
        VideoSource videoSourceCreateVideoSource = ((PeerConnectionFactory) Objects.requireNonNull(this.factory)).createVideoSource(videoCapturer.isScreencast());
        this.videoSource = videoSourceCreateVideoSource;
        videoCapturer.initialize(this.surfaceTextureHelper, this.appContext, videoSourceCreateVideoSource.getCapturerObserver());
        videoCapturer.startCapture(this.videoWidth, this.videoHeight, this.videoFps);
        VideoTrack videoTrackCreateVideoTrack = this.factory.createVideoTrack(VIDEO_TRACK_ID, this.videoSource);
        this.localVideoTrack = videoTrackCreateVideoTrack;
        videoTrackCreateVideoTrack.setEnabled(this.renderVideo);
        this.localVideoTrack.addSink((VideoSink) ((ConcurrentHashMap) Objects.requireNonNull(this.videoSinkMap)).get(bigInteger));
        return this.localVideoTrack;
    }

    private void findVideoSender(BigInteger bigInteger) {
        for (RtpSender rtpSender : ((JanusConnection2) Objects.requireNonNull((JanusConnection2) ((ConcurrentHashMap) Objects.requireNonNull(this.peerConnectionMap)).get(bigInteger))).peerConnection.getSenders()) {
            if (rtpSender.track() != null && ((MediaStreamTrack) Objects.requireNonNull(rtpSender.track())).kind().equals("video")) {
                SDKLog.d(TAG, "Found video sender.");
                this.localVideoSender = rtpSender;
            }
        }
    }

    private static String getSdpVideoCodecName(PeerConnectionParameters peerConnectionParameters) {
        String str = peerConnectionParameters.videoCodec;
        str.getClass();
        switch (str) {
            case "H264 High":
            case "H264 Baseline":
                return VIDEO_CODEC_H264;
            case "VP9":
                return VIDEO_CODEC_VP9;
            default:
                return VIDEO_CODEC_VP8;
        }
    }

    private static String getFieldTrials(PeerConnectionParameters peerConnectionParameters) {
        String str = "";
        if (peerConnectionParameters.videoFlexfecEnabled) {
            str = str + VIDEO_FLEXFEC_FIELDTRIAL;
            SDKLog.d(TAG, "Enable FlexFEC field trial.");
        }
        String strA = e.a(str, VIDEO_VP8_INTEL_HW_ENCODER_FIELDTRIAL);
        if (peerConnectionParameters.disableWebRtcAGCAndHPF) {
            strA = strA + DISABLE_WEBRTC_AGC_FIELDTRIAL;
            SDKLog.d(TAG, "Disable WebRTC AGC field trial.");
        }
        return strA;
    }

    private static String setStartBitrate(String str, boolean z, String str2, int i) {
        String[] strArrSplit = str2.split("\r\n");
        int i2 = -1;
        boolean z2 = false;
        String strGroup = null;
        Pattern patternCompile = Pattern.compile("^a=rtpmap:(\\d+) " + str + "(/\\d+)+[\r]?$");
        int i3 = 0;
        while (true) {
            if (i3 >= strArrSplit.length) {
                break;
            }
            Matcher matcher = patternCompile.matcher(strArrSplit[i3]);
            if (matcher.matches()) {
                strGroup = matcher.group(1);
                i2 = i3;
                break;
            }
            i3++;
        }
        if (strGroup == null) {
            SDKLog.w(TAG, "No rtpmap for " + str + " codec");
            return str2;
        }
        SDKLog.d(TAG, "Found " + str + " rtpmap " + strGroup + " at " + strArrSplit[i2]);
        Pattern patternCompile2 = Pattern.compile("^a=fmtp:" + strGroup + " \\w+=\\d+.*[\r]?$");
        int i4 = 0;
        while (true) {
            if (i4 >= strArrSplit.length) {
                break;
            }
            if (patternCompile2.matcher(strArrSplit[i4]).matches()) {
                SDKLog.d(TAG, "Found " + str + " " + strArrSplit[i4]);
                if (z) {
                    strArrSplit[i4] = strArrSplit[i4] + "; x-google-start-bitrate=" + i;
                } else {
                    strArrSplit[i4] = strArrSplit[i4] + "; maxaveragebitrate=" + (i * 1000);
                }
                SDKLog.d(TAG, p0.a("Update remote SDP line: ").append(strArrSplit[i4]).toString());
                z2 = true;
            } else {
                i4++;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < strArrSplit.length; i5++) {
            boolean z3 = z2;
            sb.append(strArrSplit[i5]).append("\r\n");
            if (!z3 && i5 == i2) {
                String str3 = z ? "a=fmtp:" + strGroup + " " + VIDEO_CODEC_PARAM_START_BITRATE + "=" + i : "a=fmtp:" + strGroup + " " + AUDIO_CODEC_PARAM_BITRATE + "=" + (i * 1000);
                SDKLog.d(TAG, "Add remote SDP line: " + str3);
                sb.append(str3).append("\r\n");
            }
        }
        return sb.toString();
    }

    private static int findMediaDescriptionLine(boolean z, String[] strArr) {
        String str = z ? "m=audio " : "m=video ";
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].startsWith(str)) {
                return i;
            }
        }
        return -1;
    }

    private static String joinString(Iterable<? extends CharSequence> iterable, String str, boolean z) {
        Iterator<? extends CharSequence> it = iterable.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(it.next());
        while (it.hasNext()) {
            sb.append(str).append(it.next());
        }
        if (z) {
            sb.append(str);
        }
        return sb.toString();
    }

    @Nullable
    private static String movePayloadTypesToFront(List<String> list, String str) {
        List listAsList = Arrays.asList(str.split(" "));
        if (listAsList.size() <= 3) {
            SDKLog.e(TAG, "Wrong SDP media description format: " + str);
            return null;
        }
        List listSubList = listAsList.subList(0, 3);
        ArrayList arrayList = new ArrayList(listAsList.subList(3, listAsList.size()));
        arrayList.removeAll(list);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(listSubList);
        arrayList2.addAll(list);
        arrayList2.addAll(arrayList);
        return joinString(arrayList2, " ", false);
    }

    private static String preferCodec(String str, String str2, boolean z) {
        String[] strArrSplit = str.split("\r\n");
        int iFindMediaDescriptionLine = findMediaDescriptionLine(z, strArrSplit);
        if (iFindMediaDescriptionLine == -1) {
            SDKLog.w(TAG, "No mediaDescription line, so can't prefer " + str2);
            return str;
        }
        ArrayList arrayList = new ArrayList();
        Pattern patternCompile = Pattern.compile("^a=rtpmap:(\\d+) " + str2 + "(/\\d+)+[\r]?$");
        for (String str3 : strArrSplit) {
            Matcher matcher = patternCompile.matcher(str3);
            if (matcher.matches()) {
                arrayList.add(matcher.group(1));
            }
        }
        if (arrayList.isEmpty()) {
            SDKLog.w(TAG, "No payload types with name " + str2);
            return str;
        }
        String strMovePayloadTypesToFront = movePayloadTypesToFront(arrayList, strArrSplit[iFindMediaDescriptionLine]);
        if (strMovePayloadTypesToFront == null) {
            return str;
        }
        SDKLog.d(TAG, p0.a("Change media description from: ").append(strArrSplit[iFindMediaDescriptionLine]).append(" to ").append(strMovePayloadTypesToFront).toString());
        strArrSplit[iFindMediaDescriptionLine] = strMovePayloadTypesToFront;
        return joinString(Arrays.asList(strArrSplit), "\r\n", true);
    }

    private void drainCandidates(BigInteger bigInteger) {
        ConcurrentHashMap<BigInteger, JanusConnection2> concurrentHashMap = this.peerConnectionMap;
        if (concurrentHashMap == null || concurrentHashMap.get(bigInteger) == null) {
            return;
        }
        PeerConnection peerConnection = ((JanusConnection2) Objects.requireNonNull(this.peerConnectionMap.get(bigInteger))).peerConnection;
        if (this.queuedRemoteCandidates != null) {
            SDKLog.d(TAG, p0.a("Add ").append(this.queuedRemoteCandidates.size()).append(" remote candidates").toString());
            Iterator<IceCandidate> it = this.queuedRemoteCandidates.iterator();
            while (it.hasNext()) {
                peerConnection.addIceCandidate(it.next());
            }
            this.queuedRemoteCandidates = null;
        }
    }

    private void switchCameraInternal() {
        if (!(this.videoCapturer instanceof CameraVideoCapturer)) {
            SDKLog.d(TAG, "Will not switch camera, video caputurer is not a camera");
        } else if (!isVideoCallEnabled() || this.isError) {
            SDKLog.e(TAG, p0.a("Failed to switch camera. Video: ").append(isVideoCallEnabled()).append(". Error : ").append(this.isError).toString());
        } else {
            SDKLog.d(TAG, "Switch camera");
            ((CameraVideoCapturer) this.videoCapturer).switchCamera(null);
        }
    }

    private void changeCaptureFormatInternal(int i, int i2, int i3) {
        if (!isVideoCallEnabled() || this.isError || this.videoCapturer == null) {
            SDKLog.e(TAG, p0.a("Failed to change capture format. Video: ").append(isVideoCallEnabled()).append(". Error : ").append(this.isError).toString());
        } else {
            SDKLog.d(TAG, j.a("changeCaptureFormat: ", i, "x", i2, "@").append(i3).toString());
            this.videoSource.adaptOutputFormat(i, i2, i3);
        }
    }

    public void setRender(SurfaceViewRenderer surfaceViewRenderer) {
        executor.execute(() -> {
            if (this.videoCapturer != null) {
                SDKLog.d(TAG, "set setRender.");
                this.videoCapturer.setSurfaceRender(surfaceViewRenderer);
            }
        });
    }

    public void createPeerConnectionFactory(PeerConnectionFactory.Options options) {
        if (this.factory != null) {
            throw new IllegalStateException("PeerConnectionFactory has already been constructed");
        }
        executor.execute(() -> {
            createPeerConnectionFactoryInternal(options);
        });
    }

    public void createPeerConnection(VideoCapturer videoCapturer, BigInteger bigInteger) {
        if (this.peerConnectionParameters.videoCallEnabled && videoCapturer == null) {
            SDKLog.w(TAG, "Video call enabled but no video capturer provided.");
        }
        if (this.peerConnectionParameters == null) {
            SDKLog.e(TAG, "Creating peer connection without initializing factory.");
        } else {
            this.videoCapturer = videoCapturer;
            executor.execute(() -> {
                try {
                    createMediaConstraintsInternal();
                    createPeerConnectionInternal(bigInteger);
                } catch (Exception e) {
                    reportError(p0.a("Failed to create peer connection: ").append(e.getMessage()).toString());
                    throw e;
                }
            });
        }
    }

    public void close() {
        executor.execute(this::closeInternal);
    }

    public AudioDeviceModule createLegacyAudioDevice() {
        if (this.peerConnectionParameters.useOpenSLES) {
            SDKLog.d(TAG, "Allow OpenSL ES audio if device supports it");
            WebRtcAudioManager.setBlacklistDeviceForOpenSLESUsage(false);
        } else {
            SDKLog.d(TAG, "Disable OpenSL ES audio even if device supports it");
            WebRtcAudioManager.setBlacklistDeviceForOpenSLESUsage(true);
        }
        if (this.peerConnectionParameters.disableBuiltInAEC) {
            SDKLog.d(TAG, "Disable built-in AEC even if device supports it");
            WebRtcAudioUtils.setWebRtcBasedAcousticEchoCanceler(true);
        } else {
            SDKLog.d(TAG, "Enable built-in AEC if device supports it");
            WebRtcAudioUtils.setWebRtcBasedAcousticEchoCanceler(false);
        }
        if (this.peerConnectionParameters.disableBuiltInNS) {
            SDKLog.d(TAG, "Disable built-in NS even if device supports it");
            WebRtcAudioUtils.setWebRtcBasedNoiseSuppressor(true);
        } else {
            SDKLog.d(TAG, "Enable built-in NS if device supports it");
            WebRtcAudioUtils.setWebRtcBasedNoiseSuppressor(false);
        }
        WebRtcAudioRecord.setOnAudioSamplesReady(this.saveRecordedAudioToFile);
        WebRtcAudioRecord.setErrorCallback(new WebRtcAudioRecord.WebRtcAudioRecordErrorCallback() { // from class: com.autel.webrtc.PeerConnectionClient2.1
            @Override // org.webrtc.voiceengine.WebRtcAudioRecord.WebRtcAudioRecordErrorCallback
            public void onWebRtcAudioRecordInitError(String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioRecordInitError: " + str);
                PeerConnectionClient2.this.reportError(str);
            }

            @Override // org.webrtc.voiceengine.WebRtcAudioRecord.WebRtcAudioRecordErrorCallback
            public void onWebRtcAudioRecordStartError(WebRtcAudioRecord.AudioRecordStartErrorCode audioRecordStartErrorCode, String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioRecordStartError: " + audioRecordStartErrorCode + ". " + str);
                PeerConnectionClient2.this.reportError(str);
            }

            @Override // org.webrtc.voiceengine.WebRtcAudioRecord.WebRtcAudioRecordErrorCallback
            public void onWebRtcAudioRecordError(String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioRecordError: " + str);
                PeerConnectionClient2.this.reportError(str);
            }
        });
        WebRtcAudioTrack.setErrorCallback(new WebRtcAudioTrack.ErrorCallback() { // from class: com.autel.webrtc.PeerConnectionClient2.2
            @Override // org.webrtc.voiceengine.WebRtcAudioTrack.ErrorCallback
            public void onWebRtcAudioTrackInitError(String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioTrackInitError: " + str);
                PeerConnectionClient2.this.reportError(str);
            }

            @Override // org.webrtc.voiceengine.WebRtcAudioTrack.ErrorCallback
            public void onWebRtcAudioTrackStartError(WebRtcAudioTrack.AudioTrackStartErrorCode audioTrackStartErrorCode, String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioTrackStartError: " + audioTrackStartErrorCode + ". " + str);
                PeerConnectionClient2.this.reportError(str);
            }

            @Override // org.webrtc.voiceengine.WebRtcAudioTrack.ErrorCallback
            public void onWebRtcAudioTrackError(String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioTrackError: " + str);
                PeerConnectionClient2.this.reportError(str);
            }
        });
        return new LegacyAudioDeviceModule();
    }

    public AudioDeviceModule createJavaAudioDevice() {
        if (!this.peerConnectionParameters.useOpenSLES) {
            SDKLog.w(TAG, "External OpenSLES ADM not implemented yet.");
        }
        return JavaAudioDeviceModule.builder(this.appContext).setSamplesReadyCallback(this.saveRecordedAudioToFile).setUseHardwareAcousticEchoCanceler(!this.peerConnectionParameters.disableBuiltInAEC).setUseHardwareNoiseSuppressor(!this.peerConnectionParameters.disableBuiltInNS).setAudioRecordErrorCallback(new JavaAudioDeviceModule.AudioRecordErrorCallback() { // from class: com.autel.webrtc.PeerConnectionClient2.3
            @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback
            public void onWebRtcAudioRecordInitError(String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioRecordInitError: " + str);
                PeerConnectionClient2.this.reportError(str);
            }

            @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback
            public void onWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode audioRecordStartErrorCode, String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioRecordStartError: " + audioRecordStartErrorCode + ". " + str);
                PeerConnectionClient2.this.reportError(str);
            }

            @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback
            public void onWebRtcAudioRecordError(String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioRecordError: " + str);
                PeerConnectionClient2.this.reportError(str);
            }
        }).setAudioTrackErrorCallback(new JavaAudioDeviceModule.AudioTrackErrorCallback() { // from class: com.autel.webrtc.PeerConnectionClient2.4
            @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioTrackErrorCallback
            public void onWebRtcAudioTrackInitError(String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioTrackInitError: " + str);
                PeerConnectionClient2.this.reportError(str);
            }

            @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioTrackErrorCallback
            public void onWebRtcAudioTrackStartError(JavaAudioDeviceModule.AudioTrackStartErrorCode audioTrackStartErrorCode, String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioTrackStartError: " + audioTrackStartErrorCode + ". " + str);
                PeerConnectionClient2.this.reportError(str);
            }

            @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioTrackErrorCallback
            public void onWebRtcAudioTrackError(String str) {
                SDKLog.e(PeerConnectionClient2.TAG, "onWebRtcAudioTrackError: " + str);
                PeerConnectionClient2.this.reportError(str);
            }
        }).createAudioDeviceModule();
    }

    public void sendDataChannelMessage(String str) {
        if (this.dataChannel != null) {
            DataChannel.Buffer buffer = new DataChannel.Buffer(ByteBuffer.wrap(str.getBytes()), true);
            Logging.d(TAG, "send msg:" + this.dataChannel.send(buffer) + " len:" + buffer.data.limit());
        }
    }

    public boolean isHDVideo() {
        return isVideoCallEnabled() && this.videoWidth * this.videoHeight >= 921600;
    }

    public void enableStatsEvents(boolean z, int i, final BigInteger bigInteger) {
        if (!z) {
            this.statsTimer.cancel();
            return;
        }
        try {
            this.statsTimer.schedule(new TimerTask() { // from class: com.autel.webrtc.PeerConnectionClient2.7
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    ExecutorService executorService = PeerConnectionClient2.executor;
                    BigInteger bigInteger2 = bigInteger;
                    executorService.execute(() -> {
                        PeerConnectionClient2.this.getStats(bigInteger2);
                    });
                }
            }, 0L, i);
        } catch (Exception e) {
            SDKLog.e(TAG, "Can not schedule statistics timer", e);
        }
    }

    public void setAudioEnabled(boolean z) {
        executor.execute(() -> {
            this.enableAudio = z;
            AudioTrack audioTrack = this.localAudioTrack;
            if (audioTrack != null) {
                audioTrack.setEnabled(z);
            }
        });
    }

    public void setVideoEnabled(boolean z) {
        executor.execute(() -> {
            this.renderVideo = z;
            VideoTrack videoTrack = this.localVideoTrack;
            if (videoTrack != null) {
                videoTrack.setEnabled(z);
            }
            VideoTrack videoTrack2 = this.remoteVideoTrack;
            if (videoTrack2 != null) {
                videoTrack2.setEnabled(this.renderVideo);
            }
        });
    }

    public void createOffer(BigInteger bigInteger) {
        executor.execute(() -> {
            PeerConnection peerConnection;
            SDKLog.d(TAG, "peerConnectionMap get handleId=" + bigInteger);
            JanusConnection2 janusConnection2 = (JanusConnection2) ((ConcurrentHashMap) Objects.requireNonNull(this.peerConnectionMap)).get(bigInteger);
            if (janusConnection2 == null || (peerConnection = janusConnection2.peerConnection) == null || this.isError) {
                return;
            }
            SDKLog.d(TAG, "PC Create OFFER");
            peerConnection.createOffer(janusConnection2.sdpObserver, this.sdpMediaConstraints);
        });
    }

    public void subscriberHandleRemoteJsep(BigInteger bigInteger, SessionDescription sessionDescription) {
        executor.execute(() -> {
            PeerConnection peerConnectionCreatePeerConnection = createPeerConnection(bigInteger, false);
            SDPObserver sDPObserver = ((JanusConnection2) Objects.requireNonNull((JanusConnection2) ((ConcurrentHashMap) Objects.requireNonNull(this.peerConnectionMap)).get(bigInteger))).sdpObserver;
            if (peerConnectionCreatePeerConnection == null || this.isError) {
                return;
            }
            SDKLog.d(TAG, "PC create ANSWER");
            JanusConnection2 janusConnection2 = this.peerConnectionMap.get(bigInteger);
            peerConnectionCreatePeerConnection.setRemoteDescription(sDPObserver, sessionDescription);
            peerConnectionCreatePeerConnection.createAnswer(((JanusConnection2) Objects.requireNonNull(janusConnection2)).sdpObserver, this.sdpMediaConstraints);
        });
    }

    public void setRemoteDescription(BigInteger bigInteger, SessionDescription sessionDescription) {
        executor.execute(() -> {
            ConcurrentHashMap<BigInteger, JanusConnection2> concurrentHashMap = this.peerConnectionMap;
            if (concurrentHashMap == null || concurrentHashMap.get(bigInteger) == null) {
                return;
            }
            PeerConnection peerConnection = ((JanusConnection2) Objects.requireNonNull(this.peerConnectionMap.get(bigInteger))).peerConnection;
            SDPObserver sDPObserver = ((JanusConnection2) Objects.requireNonNull(this.peerConnectionMap.get(bigInteger))).sdpObserver;
            if (peerConnection == null || this.isError) {
                return;
            }
            String startBitrate = sessionDescription.description;
            if (this.preferIsac) {
                startBitrate = preferCodec(startBitrate, AUDIO_CODEC_ISAC, true);
            }
            if (isVideoCallEnabled()) {
                startBitrate = preferCodec(startBitrate, getSdpVideoCodecName(this.peerConnectionParameters), false);
            }
            int i = this.peerConnectionParameters.audioStartBitrate;
            if (i > 0) {
                startBitrate = setStartBitrate(AUDIO_CODEC_OPUS, false, startBitrate, i);
            }
            SDKLog.d(TAG, "Set remote SDP.");
            peerConnection.setRemoteDescription(sDPObserver, new SessionDescription(sessionDescription.type, startBitrate));
        });
    }

    public void setVideoRender(BigInteger bigInteger, SurfaceViewRenderer surfaceViewRenderer) {
        executor.execute(() -> {
            this.videoSinkMap.get(bigInteger).setTarget(surfaceViewRenderer);
        });
    }

    public void dispose(BigInteger bigInteger) {
        executor.execute(() -> {
            this.videoSinkMap.remove(bigInteger);
            JanusConnection2 janusConnection2 = this.peerConnectionMap.get(bigInteger);
            PeerConnection peerConnection = janusConnection2.peerConnection;
            if (peerConnection != null) {
                peerConnection.dispose();
                janusConnection2.peerConnection = null;
            }
            this.peerConnectionMap.remove(bigInteger);
        });
    }

    public void stopVideoSource() {
        executor.execute(() -> {
            if (this.videoCapturer == null || this.videoCapturerStopped) {
                return;
            }
            SDKLog.d(TAG, "Stop video source.");
            try {
                this.videoCapturer.stopCapture();
            } catch (InterruptedException unused) {
            }
            this.videoCapturerStopped = true;
        });
    }

    public void startVideoSource() {
        executor.execute(() -> {
            if (this.videoCapturer == null || !this.videoCapturerStopped) {
                return;
            }
            SDKLog.d(TAG, "Restart video source.");
            this.videoCapturer.startCapture(this.videoWidth, this.videoHeight, this.videoFps);
            this.videoCapturerStopped = false;
        });
    }

    public void setVideoMaxBitrate(@Nullable Integer num, BigInteger bigInteger) {
        ConcurrentHashMap<BigInteger, JanusConnection2> concurrentHashMap = this.peerConnectionMap;
        if (concurrentHashMap == null || concurrentHashMap.get(bigInteger) == null) {
            return;
        }
        PeerConnection peerConnection = ((JanusConnection2) Objects.requireNonNull(this.peerConnectionMap.get(bigInteger))).peerConnection;
        executor.execute(() -> {
            if (peerConnection == null || this.localVideoSender == null || this.isError) {
                return;
            }
            SDKLog.d(TAG, "Requested max video bitrate: " + num);
            RtpSender rtpSender = this.localVideoSender;
            if (rtpSender == null) {
                SDKLog.w(TAG, "Sender is not ready.");
                return;
            }
            RtpParameters parameters = rtpSender.getParameters();
            if (parameters.encodings.size() == 0) {
                SDKLog.w(TAG, "RtpParameters are not ready.");
                return;
            }
            Iterator<RtpParameters.Encoding> it = parameters.encodings.iterator();
            while (it.hasNext()) {
                it.next().maxBitrateBps = num == null ? null : Integer.valueOf(num.intValue() * 1000);
            }
            if (!this.localVideoSender.setParameters(parameters)) {
                SDKLog.e(TAG, "RtpSender.setParameters failed.");
            }
            SDKLog.d(TAG, "Configured max video bitrate to: " + num);
        });
    }

    public void setVideoMinBitrate(@Nullable Integer num, BigInteger bigInteger) {
        ConcurrentHashMap<BigInteger, JanusConnection2> concurrentHashMap = this.peerConnectionMap;
        if (concurrentHashMap == null || concurrentHashMap.get(bigInteger) == null) {
            return;
        }
        PeerConnection peerConnection = ((JanusConnection2) Objects.requireNonNull(this.peerConnectionMap.get(bigInteger))).peerConnection;
        executor.execute(() -> {
            if (peerConnection == null || this.localVideoSender == null || this.isError) {
                return;
            }
            SDKLog.d(TAG, "Requested min video bitrate: " + num);
            RtpSender rtpSender = this.localVideoSender;
            if (rtpSender == null) {
                SDKLog.w(TAG, "Sender is not ready.");
                return;
            }
            RtpParameters parameters = rtpSender.getParameters();
            if (parameters.encodings.size() == 0) {
                SDKLog.w(TAG, "RtpParameters are not ready.");
                return;
            }
            Iterator<RtpParameters.Encoding> it = parameters.encodings.iterator();
            while (it.hasNext()) {
                it.next().minBitrateBps = num == null ? null : Integer.valueOf(num.intValue() * 1000);
            }
            if (!this.localVideoSender.setParameters(parameters)) {
                SDKLog.e(TAG, "RtpSender.setParameters failed.");
            }
            SDKLog.d(TAG, "Configured min video bitrate to: " + num);
        });
    }

    public void switchCamera() {
        executor.execute(this::switchCameraInternal);
    }

    public void changeCaptureFormat(int i, int i2, int i3) {
        executor.execute(() -> {
            changeCaptureFormatInternal(i, i2, i3);
        });
    }
}
