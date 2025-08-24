package com.autel.rtmp;

import android.media.MediaCodec;
import com.autel.base.proguard.z0;
import com.autel.module_player.player.AutelPlayerManager;
import com.autel.rtmp.publisher.IPublishListener;
import com.autel.rtmp.publisher.PublisherImpl;
import com.autel.rtmp.publisher.RtmpConfig;
import com.autel.rtmp.publisher.RtmpFrame;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:com/autel/rtmp/RtmpServiceManager.class */
public class RtmpServiceManager implements z0 {
    private static volatile RtmpServiceManager mInstance;
    private RtmpConfig mRtmpConfig;
    private PublisherImpl mPublisherImpl;
    private String TAG = "RtmpServiceManager";
    private long mStartPulishTime = 0;
    private IPublishListener streamPublishListener = new IPublishListener() { // from class: com.autel.rtmp.RtmpServiceManager.1
        @Override // com.autel.rtmp.publisher.IPublishListener
        public void onConnecting() {
        }

        @Override // com.autel.rtmp.publisher.IPublishListener
        public void onConnected() {
        }

        @Override // com.autel.rtmp.publisher.IPublishListener
        public void onConnectedFailed(int i) {
        }

        @Override // com.autel.rtmp.publisher.IPublishListener
        public void onStartPublish() {
        }

        @Override // com.autel.rtmp.publisher.IPublishListener
        public void onStopPublish() {
        }

        @Override // com.autel.rtmp.publisher.IPublishListener
        public void onFpsStatistic(int i) {
        }

        @Override // com.autel.rtmp.publisher.IPublishListener
        public void onRtmpDisconnect() {
        }
    };

    private RtmpServiceManager() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Class<com.autel.rtmp.RtmpServiceManager>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static RtmpServiceManager getInstance() {
        if (mInstance == null) {
            ?? r0 = RtmpServiceManager.class;
            synchronized (r0) {
                if (mInstance == null) {
                    mInstance = new RtmpServiceManager();
                }
                r0 = r0;
            }
        }
        return mInstance;
    }

    public void initRtmpConfig(String str, boolean z) {
        this.mRtmpConfig = new RtmpConfig.ConfigBuilder().withBitRate(3000000).withPublishUrl(str).withFrameRate(30).withVideoWidth(1280).withVideoHeight(960).withRecordVideo(false).build();
        AutelPlayerManager.getInstance().addCodecListeners(this.TAG, this);
        if (this.mPublisherImpl == null) {
            this.mPublisherImpl = new PublisherImpl(this.mRtmpConfig, z);
        }
    }

    public void setRtmpPublishListener(IPublishListener iPublishListener) {
        PublisherImpl publisherImpl = this.mPublisherImpl;
        if (publisherImpl != null) {
            publisherImpl.setPublishListener(iPublishListener);
        }
    }

    public void startPublishStream() {
        PublisherImpl publisherImpl = this.mPublisherImpl;
        if (publisherImpl != null || this.mRtmpConfig == null) {
            publisherImpl.startPublish();
        }
    }

    public void stopPublishStream() throws IllegalStateException {
        PublisherImpl publisherImpl = this.mPublisherImpl;
        if (publisherImpl != null) {
            publisherImpl.setStopPublishFlag(true);
            this.mPublisherImpl.stopPublish();
        }
    }

    public void releasePublishStream() {
        PublisherImpl publisherImpl = this.mPublisherImpl;
        if (publisherImpl != null) {
            publisherImpl.release();
            this.mPublisherImpl = null;
        }
    }

    @Override // com.autel.base.proguard.z0
    public void onRenderFrameTimestamp(long j) {
    }

    public void onRenderFrameSizeChanged(int i, int i2) {
    }

    @Override // com.autel.base.proguard.z0
    public void onFrameStream(byte[] bArr, boolean z, int i, long j) {
        RtmpFrame rtmpFrame = new RtmpFrame();
        rtmpFrame.setData(bArr);
        rtmpFrame.setDataSize(i);
        rtmpFrame.setPresentationTimeUs(j);
        rtmpFrame.setType(0);
        PublisherImpl publisherImpl = this.mPublisherImpl;
        if (publisherImpl != null) {
            publisherImpl.setPulishData(rtmpFrame);
        }
    }

    @Override // com.autel.base.proguard.z0
    public void onFrameStream(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z, int i, int i2, int i3) {
    }
}
