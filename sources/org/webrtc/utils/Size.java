package org.webrtc.utils;

import autel.protocol.MessageTypeOuterClass;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/utils/Size.class */
public class Size {
    public int width;
    public int height;

    public Size(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public String toString() {
        return this.width + "x" + this.height;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.width == size.width && this.height == size.height;
    }

    public int hashCode() {
        return (this.width * MessageTypeOuterClass.MessageType.FCS_CALIBRATE_COMPASS_MSG_VALUE) + 1 + this.height;
    }
}
