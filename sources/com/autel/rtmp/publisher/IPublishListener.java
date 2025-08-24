package com.autel.rtmp.publisher;

/* loaded from: expose-release.aar:classes.jar:com/autel/rtmp/publisher/IPublishListener.class */
public interface IPublishListener {
    void onConnecting();

    void onConnected();

    void onConnectedFailed(int i);

    void onStartPublish();

    void onStopPublish();

    void onFpsStatistic(int i);

    void onRtmpDisconnect();
}
