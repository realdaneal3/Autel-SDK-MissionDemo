package com.autel.module_player.player.stream;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.autel.module_player.player.stream.entity.StreamPriority;
import com.autel.module_player.player.stream.entity.VideoChannelState;
import com.autel.module_player.player.stream.entity.VideoChannelType;
import com.autel.module_player.player.stream.entity.VideoStreamFormat;
import com.autel.module_player.player.stream.listener.StreamDataListener;
import com.autel.module_player.player.stream.listener.VideoChannelStateChangeListener;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/IVideoChannel.class */
public interface IVideoChannel {
    void resetVideoChannelState();

    void destroy();

    @NonNull
    VideoChannelType getVideoChannelType();

    @NonNull
    VideoChannelState getVideoChannelStatus();

    StreamSource getStreamSource();

    @NonNull
    VideoStreamFormat getVideoStreamFormat();

    @NonNull
    StreamPriority getStreamPriority();

    void resumeStreamIdFromSp();

    void addStreamDataListener(@Nullable StreamDataListener streamDataListener);

    void removeStreamDataListener(@Nullable StreamDataListener streamDataListener);

    void clearAllStreamDataListener();

    void addVideoChannelStateChangeListener(@Nullable VideoChannelStateChangeListener videoChannelStateChangeListener);

    void removeVideoChannelStateChangeListener(@Nullable VideoChannelStateChangeListener videoChannelStateChangeListener);

    void clearAllVideoChannelStateChangeListeners();
}
