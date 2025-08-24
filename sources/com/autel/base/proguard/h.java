package com.autel.base.proguard;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import com.autel.module_player.player.AutelPlayerManager;
import com.autel.rtmp.publisher.Const;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/h.class */
public final class h implements Handler.Callback {
    public a a;
    public AudioRecord b;
    public g c;
    public Handler d;
    public byte[] e;
    public AtomicBoolean f = new AtomicBoolean(false);

    /* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/h$a.class */
    public interface a {
        void onAudioRecord(byte[] bArr);
    }

    public h(byte[] bArr) {
        this.e = bArr;
        a();
    }

    public final void a(a aVar) {
        this.a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.media.AudioRecord] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.media.AudioRecord] */
    public final void c() throws IllegalStateException {
        this.f.set(false);
        ?? r0 = this.b;
        if (r0 != 0) {
            try {
                r0 = r0;
                r0.stop();
            } catch (Exception unused) {
                r0.printStackTrace();
            }
        }
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.d = null;
        }
        g gVar = this.c;
        if (gVar != null) {
            try {
                try {
                    gVar.quit();
                    this.c.interrupt();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                this.c = null;
            }
        }
    }

    public final void b() {
        AudioRecord audioRecord = this.b;
        if (audioRecord != null) {
            audioRecord.release();
            this.b = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.autel.base.proguard.h] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean] */
    @Override // android.os.Handler.Callback
    @RequiresApi(api = 21)
    public final boolean handleMessage(Message message) throws IllegalStateException, InterruptedException {
        if (message.what != 65297) {
            return false;
        }
        ?? r0 = this;
        r0.a();
        try {
            r0.b.startRecording();
            r0.f.set(true);
            while (true) {
                r0 = this.f.get();
                if (r0 == 0) {
                    return false;
                }
                AudioRecord audioRecord = this.b;
                byte[] bArr = this.e;
                if (audioRecord.read(bArr, 0, bArr.length) <= 0) {
                    Thread.sleep(10L);
                } else {
                    a aVar = this.a;
                    if (aVar != null) {
                        aVar.onAudioRecord(this.e);
                    }
                }
            }
        } catch (Exception unused) {
            r0.printStackTrace();
            return false;
        }
    }

    public final void a() {
        if (this.b == null) {
            int minBufferSize = AudioRecord.getMinBufferSize(Const.AUDIO_SAMPLE_RATE, 12, 2);
            if (ActivityCompat.checkSelfPermission(AutelPlayerManager.getInstance().getContext(), "android.permission.RECORD_AUDIO") != 0) {
                return;
            }
            this.b = new AudioRecord(1, Const.AUDIO_SAMPLE_RATE, 12, 2, Math.max(minBufferSize, this.e.length));
        }
    }
}
