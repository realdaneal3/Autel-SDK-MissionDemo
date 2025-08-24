package com.autel.base.proguard;

import com.autel.base.proguard.n;
import com.autel.drone.sdk.log.SDKLog;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/e1.class */
public final class e1 extends n {
    public static e1 l;
    public DatagramSocket k;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.autel.base.proguard.c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a() throws SocketException {
        this.i = true;
        DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
        this.k = datagramSocket;
        datagramSocket.setReuseAddress(true);
        this.k.setBroadcast(true);
        this.k.bind(new InetSocketAddress(11030));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        try {
            a();
        } catch (IOException e) {
            SDKLog.i("UdpConnectionManager", p0.a("openConnection -> ").append(e.toString()).toString());
            printStackTrace();
        }
        SDKLog.e("BaseUdpConnection", "connect :---------------");
        n.c cVar = this.e;
        if (cVar != null) {
            cVar.sendEmptyMessage(2001);
        }
    }

    @Override // com.autel.base.proguard.c
    public final int a(byte[] bArr) throws IOException {
        int length;
        DatagramSocket datagramSocket = this.k;
        if (datagramSocket == null || datagramSocket.isClosed()) {
            length = 0;
        } else {
            DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length);
            this.k.receive(datagramPacket);
            length = datagramPacket.getLength();
        }
        return length;
    }
}
