package de.tavendo.autobahn;

import autel.protocol.MessageTypeOuterClass;

/* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/WebSocketOptions.class */
public class WebSocketOptions {
    private int mMaxFramePayloadSize;
    private int mMaxMessagePayloadSize;
    private boolean mReceiveTextMessagesRaw;
    private boolean mTcpNoDelay;
    private int mSocketReceiveTimeout;
    private int mSocketConnectTimeout;
    private boolean mValidateIncomingUtf8;
    private boolean mMaskClientFrames;
    private int mReconnectInterval;

    public WebSocketOptions() {
        this.mMaxFramePayloadSize = MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE;
        this.mMaxMessagePayloadSize = MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE;
        this.mReceiveTextMessagesRaw = false;
        this.mTcpNoDelay = true;
        this.mSocketReceiveTimeout = 200;
        this.mSocketConnectTimeout = 6000;
        this.mValidateIncomingUtf8 = true;
        this.mMaskClientFrames = true;
        this.mReconnectInterval = 0;
    }

    public WebSocketOptions(WebSocketOptions webSocketOptions) {
        this.mMaxFramePayloadSize = webSocketOptions.mMaxFramePayloadSize;
        this.mMaxMessagePayloadSize = webSocketOptions.mMaxMessagePayloadSize;
        this.mReceiveTextMessagesRaw = webSocketOptions.mReceiveTextMessagesRaw;
        this.mTcpNoDelay = webSocketOptions.mTcpNoDelay;
        this.mSocketReceiveTimeout = webSocketOptions.mSocketReceiveTimeout;
        this.mSocketConnectTimeout = webSocketOptions.mSocketConnectTimeout;
        this.mValidateIncomingUtf8 = webSocketOptions.mValidateIncomingUtf8;
        this.mMaskClientFrames = webSocketOptions.mMaskClientFrames;
        this.mReconnectInterval = webSocketOptions.mReconnectInterval;
    }

    public void setReceiveTextMessagesRaw(boolean z) {
        this.mReceiveTextMessagesRaw = z;
    }

    public boolean getReceiveTextMessagesRaw() {
        return this.mReceiveTextMessagesRaw;
    }

    public void setMaxFramePayloadSize(int i) {
        if (i > 0) {
            this.mMaxFramePayloadSize = i;
            if (this.mMaxMessagePayloadSize < i) {
                this.mMaxMessagePayloadSize = i;
            }
        }
    }

    public int getMaxFramePayloadSize() {
        return this.mMaxFramePayloadSize;
    }

    public void setMaxMessagePayloadSize(int i) {
        if (i > 0) {
            this.mMaxMessagePayloadSize = i;
            if (i < this.mMaxFramePayloadSize) {
                this.mMaxFramePayloadSize = i;
            }
        }
    }

    public int getMaxMessagePayloadSize() {
        return this.mMaxMessagePayloadSize;
    }

    public void setTcpNoDelay(boolean z) {
        this.mTcpNoDelay = z;
    }

    public boolean getTcpNoDelay() {
        return this.mTcpNoDelay;
    }

    public void setSocketReceiveTimeout(int i) {
        if (i >= 0) {
            this.mSocketReceiveTimeout = i;
        }
    }

    public int getSocketReceiveTimeout() {
        return this.mSocketReceiveTimeout;
    }

    public void setSocketConnectTimeout(int i) {
        if (i >= 0) {
            this.mSocketConnectTimeout = i;
        }
    }

    public int getSocketConnectTimeout() {
        return this.mSocketConnectTimeout;
    }

    public void setValidateIncomingUtf8(boolean z) {
        this.mValidateIncomingUtf8 = z;
    }

    public boolean getValidateIncomingUtf8() {
        return this.mValidateIncomingUtf8;
    }

    public void setMaskClientFrames(boolean z) {
        this.mMaskClientFrames = z;
    }

    public boolean getMaskClientFrames() {
        return this.mMaskClientFrames;
    }

    public void setReconnectInterval(int i) {
        this.mReconnectInterval = i;
    }

    public int getReconnectInterval() {
        return this.mReconnectInterval;
    }
}
