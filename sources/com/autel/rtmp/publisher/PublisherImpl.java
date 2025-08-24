package com.autel.rtmp.publisher;

import android.util.Log;
import com.autel.base.proguard.f;
import com.autel.base.proguard.g;
import com.autel.base.proguard.h;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.log.SDKLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: expose-release.aar:classes.jar:com/autel/rtmp/publisher/PublisherImpl.class */
public class PublisherImpl implements h.a, f.b {
    private static final String TAG = "PublisherImpl";
    private RtmpConfig mConfig;
    private RtmpPublisher rtmpPublisher;
    private h mAudioRecorder;
    private boolean mEnableAudio;
    private byte[] mBuff = new byte[2048];
    private AtomicBoolean mPublishing = new AtomicBoolean(false);

    /* loaded from: expose-release.aar:classes.jar:com/autel/rtmp/publisher/PublisherImpl$StreamDataListener.class */
    public interface StreamDataListener {
        void onStreamListener(byte[] bArr, int i);
    }

    public PublisherImpl(RtmpConfig rtmpConfig, boolean z) {
        this.mEnableAudio = false;
        this.mConfig = rtmpConfig;
        RtmpPublisher rtmpPublisher = new RtmpPublisher();
        this.rtmpPublisher = rtmpPublisher;
        this.mEnableAudio = z;
        if (z) {
            rtmpPublisher.setAudioEncodeListener(this);
            h hVar = new h(this.mBuff);
            this.mAudioRecorder = hVar;
            hVar.a(this);
        }
    }

    public void setPublishListener(IPublishListener iPublishListener) {
        RtmpPublisher rtmpPublisher = this.rtmpPublisher;
        if (rtmpPublisher != null) {
            rtmpPublisher.setPublishListener(iPublishListener);
        }
    }

    public void startPublish() {
        h hVar;
        if (this.mPublishing.get()) {
            Log.d(TAG, "is publishing no handle startPublish");
            return;
        }
        if (this.mEnableAudio && (hVar = this.mAudioRecorder) != null) {
            g gVar = hVar.c;
            if (gVar == null || !gVar.isAlive() || hVar.c.isInterrupted()) {
                g gVar2 = new g(hVar);
                hVar.c = gVar2;
                gVar2.start();
            } else {
                hVar.d.obtainMessage(65297).sendToTarget();
            }
        }
        RtmpPublisher rtmpPublisher = this.rtmpPublisher;
        if (rtmpPublisher != null) {
            rtmpPublisher.startPublish(this.mConfig, this.mEnableAudio);
        }
        this.mPublishing.set(true);
    }

    public void stopPublish() throws IllegalStateException {
        h hVar;
        if (!this.mPublishing.get()) {
            Log.d(TAG, "not  publishing no handle stopPublish");
            return;
        }
        if (this.mEnableAudio && (hVar = this.mAudioRecorder) != null) {
            hVar.c();
        }
        RtmpPublisher rtmpPublisher = this.rtmpPublisher;
        if (rtmpPublisher != null) {
            rtmpPublisher.stopPublish();
        }
        this.mPublishing.set(false);
        setStopPublishFlag(true);
    }

    public void setStopPublishFlag(boolean z) {
        RtmpPublisher rtmpPublisher = this.rtmpPublisher;
        if (rtmpPublisher != null) {
            rtmpPublisher.setStopPublishFlag(z);
        }
    }

    public void release() {
        h hVar;
        if (this.mEnableAudio && (hVar = this.mAudioRecorder) != null) {
            hVar.a = null;
            hVar.b();
        }
        RtmpPublisher rtmpPublisher = this.rtmpPublisher;
        if (rtmpPublisher != null) {
            rtmpPublisher.setAudioEncodeListener(null);
            this.rtmpPublisher.setPublishListener(null);
        }
    }

    public void setPulishData(RtmpFrame rtmpFrame) {
        RtmpPublisher rtmpPublisher = this.rtmpPublisher;
        if (rtmpPublisher != null) {
            rtmpPublisher.addFrame(rtmpFrame);
        }
    }

    @Override // com.autel.base.proguard.h.a
    public void onAudioRecord(byte[] bArr) {
        if (!this.rtmpPublisher.isWorked()) {
            SDKLog.d(TAG, "rtmp not  worked  no handle onAudioRecord");
        } else {
            SDKLog.d(TAG, p0.a("onAudioRecord pcm size =  ").append(bArr.length).toString());
            this.rtmpPublisher.encodeAudio(bArr);
        }
    }

    public void onAudioRecordError(String str) {
        SDKLog.d(TAG, "onAudioRecordError message is " + str);
    }

    @Override // com.autel.base.proguard.f.b
    public void onAudioEncoded(RtmpFrame rtmpFrame) {
        if (this.rtmpPublisher.isWorked()) {
            this.rtmpPublisher.addFrame(rtmpFrame);
        } else {
            SDKLog.d(TAG, "rtmp not  worked  no handle onAudioEncoded .........");
        }
    }

    public void onAudioEncodedError(String str) {
        SDKLog.d(TAG, "onAudioEncodedError      message is " + str);
    }
}
