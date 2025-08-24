package com.autel.rtmp.publisher;

import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:com/autel/rtmp/publisher/RtmpConfig.class */
public class RtmpConfig {
    private int mBitRate;
    private int mFrameRate;
    private int mIFrameInterval;
    private int mVideoWidth;
    private int mVideoHeight;
    private String mPublishUrl;
    private boolean mRecordVideo;
    private String mRecordVideoPath;

    /* loaded from: expose-release.aar:classes.jar:com/autel/rtmp/publisher/RtmpConfig$ConfigBuilder.class */
    public static final class ConfigBuilder {
        private int mBitRate = Const.RTMP_DEFAULT_BITRATE;
        private int mFrameRate = 30;
        private int mIFrameInterval = 1;
        private int mVideoWidth = Const.RTMP_DEFAULT_VIDEO_WIDTH;
        private int mVideoHeight = 1080;
        private String mPublishUrl = "";
        private boolean mRecordVideo = false;
        private String mRecordVideoPath;

        public ConfigBuilder withBitRate(int i) {
            this.mBitRate = i;
            return this;
        }

        public ConfigBuilder withFrameRate(int i) {
            this.mFrameRate = i;
            return this;
        }

        public ConfigBuilder withIFrameInterval(int i) {
            this.mIFrameInterval = i;
            return this;
        }

        public ConfigBuilder withVideoWidth(int i) {
            this.mVideoWidth = i;
            return this;
        }

        public ConfigBuilder withVideoHeight(int i) {
            this.mVideoHeight = i;
            return this;
        }

        public ConfigBuilder withPublishUrl(String str) {
            this.mPublishUrl = str;
            return this;
        }

        public ConfigBuilder withRecordVideo(boolean z) {
            this.mRecordVideo = z;
            return this;
        }

        public ConfigBuilder withRecordVideoPath(String str) {
            this.mRecordVideoPath = str;
            return this;
        }

        public RtmpConfig build() {
            RtmpConfig rtmpConfig = new RtmpConfig();
            rtmpConfig.mIFrameInterval = this.mIFrameInterval;
            rtmpConfig.mFrameRate = this.mFrameRate;
            rtmpConfig.mVideoWidth = this.mVideoWidth;
            rtmpConfig.mVideoHeight = this.mVideoHeight;
            rtmpConfig.mPublishUrl = this.mPublishUrl;
            rtmpConfig.mBitRate = this.mBitRate;
            rtmpConfig.mRecordVideo = this.mRecordVideo;
            rtmpConfig.mRecordVideoPath = this.mRecordVideoPath;
            return rtmpConfig;
        }
    }

    private RtmpConfig() {
        this.mBitRate = Const.RTMP_DEFAULT_BITRATE;
        this.mFrameRate = 30;
        this.mIFrameInterval = 1;
        this.mVideoWidth = Const.RTMP_DEFAULT_VIDEO_WIDTH;
        this.mVideoHeight = 1080;
        this.mPublishUrl = "";
        this.mRecordVideo = false;
    }

    public int getBitRate() {
        return this.mBitRate;
    }

    public int getFrameRate() {
        return this.mFrameRate;
    }

    public int getIFrameInterval() {
        return this.mIFrameInterval;
    }

    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    public String getPublishUrl() {
        return this.mPublishUrl;
    }

    public boolean isRecordVideo() {
        return this.mRecordVideo;
    }

    public String getRecordVideoPath() {
        return this.mRecordVideoPath;
    }

    public String toString() {
        return p0.a("Config{mBitRate=").append(this.mBitRate).append(", mFrameRate=").append(this.mFrameRate).append(", mIFrameInterval=").append(this.mIFrameInterval).append(", mVideoWidth=").append(this.mVideoWidth).append(", mVideoHeight=").append(this.mVideoHeight).append(", mPublishUrl='").append(this.mPublishUrl).append('\'').append(", mRecordVideo=").append(this.mRecordVideo).append(", mRecordVideoPath='").append(this.mRecordVideoPath).append('\'').append('}').toString();
    }
}
