package com.autel.module_player.player.stream;

import androidx.annotation.NonNull;
import com.autel.module_player.player.stream.entity.DecoderOutputMode;
import com.autel.module_player.player.stream.entity.DecoderState;
import com.autel.module_player.player.stream.entity.VideoChannelType;
import com.autel.module_player.player.stream.listener.DecoderStateChangeListener;
import com.autel.module_player.player.stream.listener.YuvDataListener;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/stream/IVideoDecoder.class */
public interface IVideoDecoder {
    void destroy();

    void onPause();

    void onResume();

    VideoChannelType getVideoChannelType();

    void setVideoChannelType(VideoChannelType videoChannelType);

    @NonNull
    DecoderOutputMode getDecoderOutputMode();

    @NonNull
    DecoderState getDecoderStatus();

    void queueInFrame(@NonNull IVideoFrame iVideoFrame);

    byte[] getSps();

    byte[] getPps();

    int getVideoWidth();

    int getVideoHeight();

    void addYuvDataListener(@NonNull YuvDataListener yuvDataListener);

    void removeYuvDataListener(@NonNull YuvDataListener yuvDataListener);

    void clearAllYuvDataListeners();

    void addDecoderStateChangeListener(@NonNull DecoderStateChangeListener decoderStateChangeListener);

    void removeDecoderStateChangeListener(@NonNull DecoderStateChangeListener decoderStateChangeListener);

    void clearAllDecoderStateChangeListeners();

    void initDecoderConfig(String str);

    void setFrameErrorStatus(boolean z);
}
