package org.webrtc;

import androidx.annotation.Nullable;
import com.autel.base.proguard.p0;
import org.webrtc.EncodedImage;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder.class */
public interface VideoEncoder {

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$BitrateAllocation.class */
    public static class BitrateAllocation {
        public final int[][] bitratesBbs;

        @CalledByNative("BitrateAllocation")
        public BitrateAllocation(int[][] iArr) {
            this.bitratesBbs = iArr;
        }

        public int getSum() {
            int i = 0;
            for (int[] iArr : this.bitratesBbs) {
                for (int i2 : iArr) {
                    i += i2;
                }
            }
            return i;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$Callback.class */
    public interface Callback {
        void onEncodedFrame(EncodedImage encodedImage, CodecSpecificInfo codecSpecificInfo);
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$Capabilities.class */
    public static class Capabilities {
        public final boolean lossNotification;

        @CalledByNative("Capabilities")
        public Capabilities(boolean z) {
            this.lossNotification = z;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$CodecSpecificInfo.class */
    public static class CodecSpecificInfo {
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$CodecSpecificInfoH264.class */
    public static class CodecSpecificInfoH264 extends CodecSpecificInfo {
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$CodecSpecificInfoVP8.class */
    public static class CodecSpecificInfoVP8 extends CodecSpecificInfo {
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$CodecSpecificInfoVP9.class */
    public static class CodecSpecificInfoVP9 extends CodecSpecificInfo {
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$EncodeInfo.class */
    public static class EncodeInfo {
        public final EncodedImage.FrameType[] frameTypes;

        @CalledByNative("EncodeInfo")
        public EncodeInfo(EncodedImage.FrameType[] frameTypeArr) {
            this.frameTypes = frameTypeArr;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$ResolutionBitrateLimits.class */
    public static class ResolutionBitrateLimits {
        public final int frameSizePixels;
        public final int minStartBitrateBps;
        public final int minBitrateBps;
        public final int maxBitrateBps;

        public ResolutionBitrateLimits(int i, int i2, int i3, int i4) {
            this.frameSizePixels = i;
            this.minStartBitrateBps = i2;
            this.minBitrateBps = i3;
            this.maxBitrateBps = i4;
        }

        @CalledByNative("ResolutionBitrateLimits")
        public int getFrameSizePixels() {
            return this.frameSizePixels;
        }

        @CalledByNative("ResolutionBitrateLimits")
        public int getMinStartBitrateBps() {
            return this.minStartBitrateBps;
        }

        @CalledByNative("ResolutionBitrateLimits")
        public int getMinBitrateBps() {
            return this.minBitrateBps;
        }

        @CalledByNative("ResolutionBitrateLimits")
        public int getMaxBitrateBps() {
            return this.maxBitrateBps;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$ScalingSettings.class */
    public static class ScalingSettings {
        public static final ScalingSettings OFF = new ScalingSettings();
        public final boolean on;

        @Nullable
        public final Integer low;

        @Nullable
        public final Integer high;

        public ScalingSettings(int i, int i2) {
            this.on = true;
            this.low = Integer.valueOf(i);
            this.high = Integer.valueOf(i2);
        }

        private ScalingSettings() {
            this.on = false;
            this.low = null;
            this.high = null;
        }

        @Deprecated
        public ScalingSettings(boolean z) {
            this.on = z;
            this.low = null;
            this.high = null;
        }

        @Deprecated
        public ScalingSettings(boolean z, int i, int i2) {
            this.on = z;
            this.low = Integer.valueOf(i);
            this.high = Integer.valueOf(i2);
        }

        public String toString() {
            return this.on ? p0.a("[ ").append(this.low).append(", ").append(this.high).append(" ]").toString() : "OFF";
        }
    }

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/VideoEncoder$Settings.class */
    public static class Settings {
        public final int numberOfCores;
        public final int width;
        public final int height;
        public final int startBitrate;
        public final int maxFramerate;
        public final int numberOfSimulcastStreams;
        public final boolean automaticResizeOn;
        public final Capabilities capabilities;

        @Deprecated
        public Settings(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
            this(i, i2, i3, i4, i5, i6, z, new Capabilities(false));
        }

        @CalledByNative("Settings")
        public Settings(int i, int i2, int i3, int i4, int i5, int i6, boolean z, Capabilities capabilities) {
            this.numberOfCores = i;
            this.width = i2;
            this.height = i3;
            this.startBitrate = i4;
            this.maxFramerate = i5;
            this.numberOfSimulcastStreams = i6;
            this.automaticResizeOn = z;
            this.capabilities = capabilities;
        }
    }

    @CalledByNative
    default long createNativeVideoEncoder() {
        return 0L;
    }

    @CalledByNative
    default boolean isHardwareEncoder() {
        return true;
    }

    @CalledByNative
    VideoCodecStatus initEncode(Settings settings, Callback callback);

    @CalledByNative
    VideoCodecStatus release();

    @CalledByNative
    VideoCodecStatus encode(VideoFrame videoFrame, EncodeInfo encodeInfo);

    @CalledByNative
    VideoCodecStatus setRateAllocation(BitrateAllocation bitrateAllocation, int i);

    @CalledByNative
    ScalingSettings getScalingSettings();

    @CalledByNative
    default ResolutionBitrateLimits[] getResolutionBitrateLimits() {
        return new ResolutionBitrateLimits[0];
    }

    @CalledByNative
    String getImplementationName();
}
