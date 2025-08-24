package com.autel.base.proguard;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.autel.rtmp.publisher.Const;
import com.autel.rtmp.publisher.RtmpConfig;
import com.autel.rtmp.publisher.RtmpFrame;
import java.nio.ByteBuffer;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi(api = 21)
/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/f.class */
public final class f extends a0<byte[]> implements Handler.Callback {
    public MediaCodec c;
    public AtomicBoolean d = new AtomicBoolean(false);
    public Queue<Integer> e = new ConcurrentLinkedDeque();
    public a f;
    public Handler g;
    public b h;

    /* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/f$a.class */
    public class a extends HandlerThread {
        public a() {
            super("AudioEncoder");
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            super.onLooperPrepared();
            f.this.g = new Handler(getLooper(), f.this);
            f.this.g.obtainMessage(0).sendToTarget();
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/f$b.class */
    public interface b {
        void onAudioEncoded(RtmpFrame rtmpFrame);
    }

    @RequiresApi(api = 21)
    public f(RtmpConfig rtmpConfig) {
        b();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.media.MediaCodec, java.lang.Throwable] */
    public final void c() {
        ?? r0;
        try {
            this.c = MediaCodec.createEncoderByType("audio/mp4a-latm");
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", Const.AUDIO_SAMPLE_RATE, 2);
            mediaFormatCreateAudioFormat.setInteger("bitrate", Const.AUDIO_BITRATE);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", 8192);
            this.c.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            r0 = this.c;
            r0.setCallback(this);
        } catch (Exception unused) {
            r0.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.autel.base.proguard.a0, com.autel.base.proguard.f] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.media.MediaCodec] */
    @Override // com.autel.base.proguard.a0
    public final void a() {
        ?? r0 = this;
        r0.a = 0;
        ((ConcurrentLinkedDeque) r0.e).clear();
        try {
            MediaCodec mediaCodec = r0.c;
            if (mediaCodec != null) {
                r0 = mediaCodec;
                r0.stop();
            }
        } catch (Exception unused) {
            r0.printStackTrace();
        }
        this.c = null;
        this.d.set(false);
        this.b = 0L;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        ((ConcurrentLinkedDeque) this.e).add(Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        try {
            a(mediaCodec, i, bufferInfo);
        } catch (Exception unused) {
            printStackTrace();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        Log.d("AudioEncoder", p0.a("AudioEncoder onError....").append(codecException.toString()).toString());
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        Log.d("AudioEncoder", p0.a("AudioEncoder onOutputFormatChanged=======").append(mediaFormat.toString()).toString());
        mediaFormat.getByteBuffer(Const.CSD_0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.autel.base.proguard.f] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        ?? r0 = message.what;
        if (r0 != 0) {
            return false;
        }
        try {
            r0 = this;
            r0.c();
            return false;
        } catch (Exception unused) {
            r0.printStackTrace();
            return false;
        }
    }

    public final void b() {
        a aVar = this.f;
        if (aVar == null || !aVar.isAlive() || this.f.isInterrupted()) {
            a aVar2 = new a();
            this.f = aVar2;
            aVar2.start();
        }
    }

    public final void a(byte[] bArr) throws MediaCodec.CryptoException {
        Integer num = (Integer) ((ConcurrentLinkedDeque) this.e).poll();
        if (num == null) {
            return;
        }
        ByteBuffer inputBuffer = this.c.getInputBuffer(num.intValue());
        inputBuffer.clear();
        if (bArr != null) {
            inputBuffer.put(bArr);
            int length = bArr.length;
            this.a++;
            this.c.queueInputBuffer(num.intValue(), 0, length, (SystemClock.uptimeMillis() * 1000) - this.b, 0);
        }
    }

    public final void d() {
        if (this.c == null || this.d.get()) {
            return;
        }
        this.c.start();
        this.d.set(true);
        Log.d("AudioEncoder", "mAsyncAudioCodec.start...");
    }

    public final void a(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i);
        if (outputBuffer != null && bufferInfo.size > 0) {
            byte[] bArr = new byte[outputBuffer.remaining()];
            outputBuffer.get(bArr);
            RtmpFrame rtmpFrame = new RtmpFrame();
            rtmpFrame.setType(1);
            rtmpFrame.setData(bArr);
            rtmpFrame.setPresentationTimeUs(SystemClock.uptimeMillis() - this.b);
            rtmpFrame.setBufferInfo(bufferInfo);
            b bVar = this.h;
            if (bVar != null) {
                bVar.onAudioEncoded(rtmpFrame);
            }
        }
        mediaCodec.releaseOutputBuffer(i, true);
    }
}
