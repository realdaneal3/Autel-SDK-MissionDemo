package com.autel.module_player.player.autelplayer;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import com.autel.module_player.player.autelplayer.AutelPlayer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/autelplayer/AutelPlayerView.class */
public class AutelPlayerView extends TextureView {
    public static AtomicBoolean needStop = new AtomicBoolean(false);
    private SurfaceTexture mSurfaceTexture;
    private int mSurfaceWidth;
    private int mSurfaceHeight;
    private AutelPlayer.MediaDataListenerImpl mListener;
    private boolean mHasNotifyVideoViewInitlized;
    public boolean isStopForPanorama;

    public AutelPlayerView(Context context) {
        super(context);
        this.mSurfaceTexture = null;
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        this.mHasNotifyVideoViewInitlized = false;
        this.isStopForPanorama = false;
    }

    public AutelPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSurfaceTexture = null;
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        this.mHasNotifyVideoViewInitlized = false;
        this.isStopForPanorama = false;
    }

    private void init() {
        setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.autel.module_player.player.autelplayer.AutelPlayerView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                AutelPlayerView.this.mSurfaceTexture = surfaceTexture;
                AutelPlayerView.this.mSurfaceHeight = i2;
                AutelPlayerView.this.mSurfaceWidth = i;
                if (AutelPlayerView.this.mListener == null || AutelPlayerView.this.mHasNotifyVideoViewInitlized) {
                    return;
                }
                AutelPlayerView.this.mListener.notifyVideoViewInitlized(surfaceTexture, i, i2);
                AutelPlayerView.this.mHasNotifyVideoViewInitlized = true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                AutelPlayerView.this.release();
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        });
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        init();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public boolean isStopForPanorama() {
        return this.isStopForPanorama;
    }

    public void setStopForPanorama(boolean z) {
        this.isStopForPanorama = z;
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        AutelPlayer.MediaDataListenerImpl mediaDataListenerImpl = this.mListener;
        if (mediaDataListenerImpl != null) {
            mediaDataListenerImpl.notifyVideoViewSizeChanged(i, i2);
        }
    }

    public void setMediaDataListener(AutelPlayer.MediaDataListenerImpl mediaDataListenerImpl) {
        SurfaceTexture surfaceTexture;
        this.mListener = mediaDataListenerImpl;
        if (mediaDataListenerImpl == null || this.mHasNotifyVideoViewInitlized || (surfaceTexture = this.mSurfaceTexture) == null) {
            return;
        }
        mediaDataListenerImpl.notifyVideoViewInitlized(surfaceTexture, this.mSurfaceWidth, this.mSurfaceHeight);
        this.mHasNotifyVideoViewInitlized = true;
    }

    public SurfaceTexture getSurfaceText() {
        return this.mSurfaceTexture;
    }

    public int getmSurfaceHeight() {
        return this.mSurfaceHeight;
    }

    public int getmSurfaceWidth() {
        return this.mSurfaceWidth;
    }

    public void release() {
        this.mSurfaceTexture.release();
        this.mSurfaceTexture = null;
    }
}
