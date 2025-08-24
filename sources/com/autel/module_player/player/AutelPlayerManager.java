package com.autel.module_player.player;

import android.content.Context;
import android.os.Environment;
import com.autel.base.proguard.g1;
import com.autel.base.proguard.k0;
import com.autel.base.proguard.l0;
import com.autel.base.proguard.m0;
import com.autel.base.proguard.p0;
import com.autel.base.proguard.s1;
import com.autel.base.proguard.t1;
import com.autel.base.proguard.u1;
import com.autel.base.proguard.z0;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.constants.SDKConstants;
import com.autel.module_player.player.autelplayer.AutelPlayer;
import com.autel.module_player.player.autelplayer.AutelPlayerChannel;
import com.autel.video.VideoSource;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/AutelPlayerManager.class */
public class AutelPlayerManager {
    private static AutelPlayerManager mInstance;
    private Context mContext;
    private String mVideoCachePath;
    private boolean mDroneCenter;
    private final long LogPrintIntervalMs = 3000;
    private List<AutelPlayer> mAutelPlayerList = new CopyOnWriteArrayList();
    private List<AutelPlayerChannel> mAutelPlayerChannelList = new CopyOnWriteArrayList();
    private List<k0> mVideoCacheManagerList = new CopyOnWriteArrayList();
    private long mLogPrintLastTime_16110 = 0;
    private long mLogPrintLastTime_16115 = 0;
    private int mFrameCount_16110 = 0;
    private int mFrameCount_16115 = 0;
    private boolean pauseAllVideo = false;
    private VideoSource.a videoDataListener = new VideoSource.a() { // from class: com.autel.module_player.player.AutelPlayerManager.1
        @Override // com.autel.video.VideoSource.a
        public void onDataRecv(byte[] bArr, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            if (1 == i4) {
                SDKLog.w("APLAYER", "Recv port =" + i2 + " pts =" + j + " frameNum =" + i3 + " isKeyFrame =" + i4 + " width=" + i5 + " height=" + i6 + " size =" + i);
            }
            g1 g1Var = new g1();
            g1Var.f = i4;
            g1Var.h = i;
            byte[] bArr2 = new byte[i];
            g1Var.a = bArr2;
            g1Var.i = j;
            System.arraycopy(bArr, 0, bArr2, 0, i);
            g1Var.d = i5;
            g1Var.e = i6;
            g1Var.j = i3;
            g1Var.g = i7;
            AutelPlayerManager.this.DispatchStreamData(i2, g1Var);
            if (i2 == 16110) {
                if (System.currentTimeMillis() - AutelPlayerManager.this.mLogPrintLastTime_16110 >= 3000) {
                    AutelPlayerManager.this.mLogPrintLastTime_16110 = System.currentTimeMillis();
                    SDKLog.w("APLAYER", "AutelPlayer port 16110 receivces " + AutelPlayerManager.this.mFrameCount_16110 + " frames ");
                    AutelPlayerManager.this.mFrameCount_16110 = 0;
                }
                AutelPlayerManager.access$208(AutelPlayerManager.this);
                return;
            }
            if (i2 == 16115) {
                if (System.currentTimeMillis() - AutelPlayerManager.this.mLogPrintLastTime_16115 >= 3000) {
                    AutelPlayerManager.this.mLogPrintLastTime_16115 = System.currentTimeMillis();
                    SDKLog.w("APLAYER", "AutelPlayer port 16115 receivces " + AutelPlayerManager.this.mFrameCount_16115 + " frames ");
                    AutelPlayerManager.this.mFrameCount_16115 = 0;
                }
                AutelPlayerManager.access$408(AutelPlayerManager.this);
            }
        }

        @Override // com.autel.video.VideoSource.a
        public void onKeyFramRequest(int i) {
            AutelPlayerManager.this.DispatchKeyFrameReq(i);
        }

        @Override // com.autel.video.VideoSource.a
        public void onLogPrint(int i, int i2, String str) {
            AutelPlayerManager.this.DispatchLogPrint(i, i2, str);
        }

        @Override // com.autel.video.VideoSource.a
        public void onReportRecvFps(int i, int i2) {
            AutelPlayerManager.this.DispatchReportRecvFps(i, i2);
        }
    };

    /* renamed from: com.autel.module_player.player.AutelPlayerManager$2, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:com/autel/module_player/player/AutelPlayerManager$2.class */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$autel$module_player$VideoType;

        static {
            int[] iArr = new int[u1.values().length];
            $SwitchMap$com$autel$module_player$VideoType = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$autel$module_player$VideoType[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static synchronized AutelPlayerManager getInstance() {
        if (mInstance == null) {
            mInstance = new AutelPlayerManager();
        }
        return mInstance;
    }

    private int getChannelPort(u1 u1Var) {
        int i = AnonymousClass2.$SwitchMap$com$autel$module_player$VideoType[u1Var.ordinal()];
        if (i == 1) {
            return SDKConstants.STREAM_CHANNEL_16110;
        }
        if (i != 2) {
            return 0;
        }
        return SDKConstants.STREAM_CHANNEL_16115;
    }

    private void openCacheVideo(int i, long j) {
        boolean z = false;
        Iterator<k0> it = this.mVideoCacheManagerList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            k0 next = it.next();
            if (next.d() == i) {
                z = true;
                next.a(j);
                postKeyFrameReqForPlayer(i);
                break;
            }
        }
        if (z) {
            return;
        }
        t1 t1Var = new t1(i);
        String str = this.mVideoCachePath;
        String absolutePath = str;
        if (str == null) {
            absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        t1Var.r = absolutePath;
        t1Var.a(j);
        this.mVideoCacheManagerList.add(t1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void DispatchStreamData(int i, g1 g1Var) {
        postStreamDataForPlayer(i, g1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void DispatchKeyFrameReq(int i) {
        postKeyFrameReqForPlayer(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void DispatchLogPrint(int i, int i2, String str) {
        postLogPrint(i, i2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void DispatchReportRecvFps(int i, int i2) {
        postReportRecvFps(i, i2);
    }

    public static /* synthetic */ int access$208(AutelPlayerManager autelPlayerManager) {
        int i = autelPlayerManager.mFrameCount_16110;
        autelPlayerManager.mFrameCount_16110 = i + 1;
        return i;
    }

    public static /* synthetic */ int access$408(AutelPlayerManager autelPlayerManager) {
        int i = autelPlayerManager.mFrameCount_16115;
        autelPlayerManager.mFrameCount_16115 = i + 1;
        return i;
    }

    public void init(Context context, boolean z) {
        SDKLog.i("AutelPlayerManager", " init.cxt = " + context + " bDroneCenter =" + z);
        this.mContext = context.getApplicationContext();
        this.mDroneCenter = z;
        this.mAutelPlayerList.clear();
    }

    public Context getContext() {
        return this.mContext;
    }

    public void release() {
        SDKLog.i("AutelPlayerManager", " release ..  ");
        this.mAutelPlayerList.clear();
    }

    public void openVideoInfoShow(boolean z) {
        SDKLog.i("AutelPlayerManager", " openVideoInfoShow bOpen =  " + z);
        s1.a = z;
    }

    public void registStremDataListener() {
        SDKLog.i("AutelPlayerManager", p0.a(" registStremDataListener .listener = ").append(this.videoDataListener).toString());
        VideoSource.setDataListener(this.videoDataListener);
    }

    public void unregistStreamDataListener() {
        SDKLog.i("AutelPlayerManager", " unregistStreamDataListener ...");
        VideoSource.setDataListener(null);
    }

    public void addCodecListeners(String str, z0 z0Var) {
        SDKLog.i("AutelPlayerManager", " addCodecListener ...");
        List<AutelPlayer> list = this.mAutelPlayerList;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.mAutelPlayerList.get(0).addCodecListeners(str, z0Var);
    }

    public void startStreamChannel(int i) {
        SDKLog.i("AutelPlayerManager", m0.a(" startStreamChannel port =", i, " listSize =").append(this.mAutelPlayerChannelList.size()).toString());
        this.mAutelPlayerChannelList.add(new AutelPlayerChannel(i));
    }

    public void endStreamChannel(int i) {
        SDKLog.i("AutelPlayerManager", m0.a("endStreamChannel port =", i, " listSize =").append(this.mAutelPlayerChannelList.size()).toString());
        for (AutelPlayerChannel autelPlayerChannel : this.mAutelPlayerChannelList) {
            if (autelPlayerChannel.mChannelPort == i) {
                autelPlayerChannel.stopAutelPlayerChannel(i);
                this.mAutelPlayerChannelList.remove(autelPlayerChannel);
                return;
            }
        }
    }

    public void destory() {
        SDKLog.i("AutelPlayerManager", "destory...");
    }

    public void getAutelPlayerDeviceID(int i) {
    }

    public List<AutelPlayer> getAutelPlayerList() {
        return this.mAutelPlayerList;
    }

    public void addAutelPlayer(AutelPlayer autelPlayer) {
        SDKLog.i("AutelPlayerManager", p0.a("addAutelPlayer info ").append(autelPlayer.getAutelPlayerID()).append(" ,").append(autelPlayer).toString());
        autelPlayer.setDroneCenter(this.mDroneCenter);
        this.mAutelPlayerList.add(autelPlayer);
        if (this.pauseAllVideo) {
            autelPlayer.setPauseVideo();
        }
    }

    public void setAutelPlayerViewPos(int i, int i2, int i3) {
        for (AutelPlayer autelPlayer : this.mAutelPlayerList) {
            if (autelPlayer.getAutelPlayerID() == i) {
                autelPlayer.setPlayerViewPos(i2, i3);
                return;
            }
        }
    }

    public boolean openVideoCache(u1 u1Var, long j) {
        int channelPort = getChannelPort(u1Var);
        if (channelPort == 0) {
            return false;
        }
        openCacheVideo(channelPort, j);
        return true;
    }

    public boolean closeVideoCache(u1 u1Var) {
        int channelPort = getChannelPort(u1Var);
        if (channelPort == 0) {
            return false;
        }
        for (k0 k0Var : this.mVideoCacheManagerList) {
            if (k0Var.d() == channelPort) {
                k0Var.a();
                return true;
            }
        }
        return true;
    }

    public void setCachePath(String str) {
        this.mVideoCachePath = str;
        Iterator<k0> it = this.mVideoCacheManagerList.iterator();
        while (it.hasNext()) {
            it.next().b(str);
        }
    }

    public boolean isOpenVideoCache(u1 u1Var) {
        int channelPort = getChannelPort(u1Var);
        if (channelPort == 0) {
            return false;
        }
        for (k0 k0Var : this.mVideoCacheManagerList) {
            if (k0Var.d() == channelPort) {
                return k0Var.b();
            }
        }
        return false;
    }

    public void setPreRecordVideoPath(String str) {
        Iterator<k0> it = this.mVideoCacheManagerList.iterator();
        while (it.hasNext()) {
            it.next().a(str);
        }
    }

    public boolean startPreRecordVideo(u1 u1Var, l0 l0Var) {
        int channelPort = getChannelPort(u1Var);
        if (channelPort == 0) {
            return false;
        }
        for (k0 k0Var : this.mVideoCacheManagerList) {
            if (k0Var.d() == channelPort) {
                return k0Var.a(l0Var);
            }
        }
        return false;
    }

    public boolean stopPreRecordVideo(u1 u1Var) {
        int channelPort = getChannelPort(u1Var);
        if (channelPort == 0) {
            return false;
        }
        for (k0 k0Var : this.mVideoCacheManagerList) {
            if (k0Var.d() == channelPort) {
                return k0Var.c();
            }
        }
        return false;
    }

    public void pauseAllVideo() {
    }

    public void resumeAllVideo() {
    }

    public void resumeVideo(u1 u1Var) {
        for (AutelPlayer autelPlayer : this.mAutelPlayerList) {
            if (autelPlayer.getAutelPlayerID() == getChannelPort(u1Var)) {
                autelPlayer.resuemeVideo();
                return;
            }
        }
    }

    public void pauseVideo(u1 u1Var) {
        for (AutelPlayer autelPlayer : this.mAutelPlayerList) {
            if (autelPlayer.getAutelPlayerID() == getChannelPort(u1Var)) {
                autelPlayer.pauseVideo();
                return;
            }
        }
    }

    public void removeAutelPlayer(AutelPlayer autelPlayer) {
        SDKLog.i("AutelPlayerManager", p0.a("removeAutelPlayer info ").append(autelPlayer.getAutelPlayerID()).append(" ,").append(autelPlayer).toString());
        for (AutelPlayer autelPlayer2 : this.mAutelPlayerList) {
            if (autelPlayer2.getAutelPlayerID() == autelPlayer.getAutelPlayerID()) {
                this.mAutelPlayerList.remove(autelPlayer2);
                return;
            }
        }
    }

    public void postStreamDataForPlayer(int i, g1 g1Var) {
        Iterator<k0> it = this.mVideoCacheManagerList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            k0 next = it.next();
            if (next.d() == i) {
                if (next.b()) {
                    next.a(g1Var);
                }
            }
        }
        for (AutelPlayer autelPlayer : this.mAutelPlayerList) {
            if (autelPlayer.getAutelPlayerID() == i) {
                autelPlayer.postStreamDataToReadThread(g1Var);
                return;
            }
        }
    }

    public void postKeyFrameReqForPlayer(int i) {
        for (AutelPlayer autelPlayer : this.mAutelPlayerList) {
            if (autelPlayer.getAutelPlayerID() == i) {
                autelPlayer.postKeyFrameReq(i, 4);
                return;
            }
        }
    }

    public void postLogPrint(int i, int i2, String str) {
        for (AutelPlayer autelPlayer : this.mAutelPlayerList) {
            if (autelPlayer.getAutelPlayerID() == i) {
                autelPlayer.postLogPrint(i, i2, str);
                return;
            }
        }
    }

    public void postReportRecvFps(int i, int i2) {
        for (AutelPlayer autelPlayer : this.mAutelPlayerList) {
            if (autelPlayer.getAutelPlayerID() == i) {
                autelPlayer.postReportRecvFps(i2);
                return;
            }
        }
    }
}
