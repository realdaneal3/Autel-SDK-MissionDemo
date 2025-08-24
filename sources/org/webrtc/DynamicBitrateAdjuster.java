package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/DynamicBitrateAdjuster.class */
class DynamicBitrateAdjuster extends BaseBitrateAdjuster {
    private static final double BITRATE_ADJUSTMENT_SEC = 3.0d;
    private static final double BITRATE_ADJUSTMENT_MAX_SCALE = 4.0d;
    private static final int BITRATE_ADJUSTMENT_STEPS = 20;
    private static final double BITS_PER_BYTE = 8.0d;
    private double deviationBytes;
    private double timeSinceLastAdjustmentMs;
    private int bitrateAdjustmentScaleExp;

    private double getBitrateAdjustmentScale() {
        return Math.pow(BITRATE_ADJUSTMENT_MAX_SCALE, this.bitrateAdjustmentScaleExp / 20.0d);
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public void setTargets(int i, int i2) {
        int i3 = this.targetBitrateBps;
        if (i3 > 0 && i < i3) {
            this.deviationBytes = (this.deviationBytes * i) / i3;
        }
        super.setTargets(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public void reportEncodedFrame(int i) {
        int i2 = this.targetFps;
        if (i2 == 0) {
            return;
        }
        int i3 = this.targetBitrateBps;
        double d = (i - ((i3 / BITS_PER_BYTE) / i2)) + this.deviationBytes;
        this.deviationBytes = this;
        this.timeSinceLastAdjustmentMs = (1000.0d / i2) + this.timeSinceLastAdjustmentMs;
        double dMin = Math.min(d, (i3 / BITS_PER_BYTE) * BITRATE_ADJUSTMENT_SEC);
        this.deviationBytes = this;
        this.deviationBytes = Math.max(dMin, -this);
        if (this.timeSinceLastAdjustmentMs <= 3000.0d) {
            return;
        }
        if (this > this) {
            int i4 = this.bitrateAdjustmentScaleExp - ((int) ((this / this) + 0.5d));
            this.bitrateAdjustmentScaleExp = i4;
            this.bitrateAdjustmentScaleExp = Math.max(i4, -20);
            this.deviationBytes = this;
        } else {
            double d2 = -this;
            if (this < d2) {
                int i5 = this.bitrateAdjustmentScaleExp + ((int) (((-this) / this) + 0.5d));
                this.bitrateAdjustmentScaleExp = i5;
                this.bitrateAdjustmentScaleExp = Math.min(i5, 20);
                this.deviationBytes = d2;
            }
        }
        this.timeSinceLastAdjustmentMs = 0.0d;
    }

    @Override // org.webrtc.BaseBitrateAdjuster, org.webrtc.BitrateAdjuster
    public int getAdjustedBitrateBps() {
        return (int) (this.targetBitrateBps * getBitrateAdjustmentScale());
    }
}
