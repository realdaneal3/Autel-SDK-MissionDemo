package com.autel.drone.sdk.pbprotocol;

import autel.protocol.AutelMessageOuterClass;
import com.autel.drone.sdk.http.Headers;
import com.autel.drone.sdk.log.SDKLog;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��4\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018�� \u00152\u00020\u0001:\u0001\u0015B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\n\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n��¨\u0006\u0016"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/ProtoSocketService;", "", "address", "", "port", "", "sendPort", "byteBufferLen", "(Ljava/lang/String;III)V", "mReceiveBuffer", "", "mSocket", "Ljava/net/DatagramSocket;", Headers.HEAD_VALUE_CONNECTION_CLOSE, "", "open", "readPacket", "receiveMsg", "Lautel/protocol/AutelMessageOuterClass$AutelMessage;", "sendMsg", "msg", "Companion", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/ProtoSocketService.class */
public final class ProtoSocketService {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String CLASS_NAME = "[ProtoSocketService]";

    @NotNull
    private static final String ERROR_TAG = "MSDK_PROTO_ERROR";

    @NotNull
    private String address;
    private final int port;
    private final int sendPort;

    @Nullable
    private DatagramSocket mSocket;

    @NotNull
    private byte[] mReceiveBuffer;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��¨\u0006\u0006"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/ProtoSocketService$Companion;", "", "()V", "CLASS_NAME", "", "ERROR_TAG", "protocol_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/ProtoSocketService$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ProtoSocketService(@NotNull String str, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(str, "address");
        this.address = str;
        this.port = i;
        this.sendPort = i2;
        this.mReceiveBuffer = new byte[i3];
    }

    private final byte[] readPacket() throws IOException {
        byte[] bArr;
        byte[] bArr2 = this.mReceiveBuffer;
        DatagramPacket datagramPacket = new DatagramPacket(bArr2, bArr2.length);
        try {
            DatagramSocket datagramSocket = this.mSocket;
            if (datagramSocket != null) {
                datagramSocket.receive(datagramPacket);
            }
            int length = datagramPacket.getLength();
            if (length > 0) {
                bArr = new byte[length];
                System.arraycopy(datagramPacket.getData(), 0, bArr, 0, length);
            } else {
                bArr = null;
            }
            return bArr;
        } catch (IOException e) {
            SDKLog.e("MSDK_PROTO_ERROR", "[ProtoSocketService][readPacket] address=" + this.address + ",port=" + this.port + ",sendPort=" + this.sendPort + ",error: " + e.getMessage());
            return null;
        }
    }

    public final void open() throws SocketException {
        try {
            DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
            this.mSocket = datagramSocket;
            datagramSocket.setBroadcast(true);
            DatagramSocket datagramSocket2 = this.mSocket;
            if (datagramSocket2 != null) {
                datagramSocket2.setReuseAddress(true);
            }
            DatagramSocket datagramSocket3 = this.mSocket;
            if (datagramSocket3 == null) {
                return;
            }
            datagramSocket3.bind(new InetSocketAddress(this.port));
        } catch (SocketException e) {
            SDKLog.e("MSDK_PROTO_ERROR", "[ProtoSocketService][open] address=" + this.address + ",port=" + this.port + ",sendPort=" + this.sendPort + ",error: " + e.getMessage());
        }
    }

    public final void close() {
        DatagramSocket datagramSocket = this.mSocket;
        if (datagramSocket != null) {
            datagramSocket.close();
        }
        this.mSocket = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v8, types: [autel.protocol.AutelMessageOuterClass$AutelMessage] */
    @Nullable
    public final AutelMessageOuterClass.AutelMessage receiveMsg() throws IOException {
        AutelMessageOuterClass.AutelMessage autelMessage;
        Throwable packet = readPacket();
        if (packet != 0) {
            try {
                packet = AutelMessageOuterClass.AutelMessage.parseFrom((byte[]) packet);
                autelMessage = packet;
            } catch (InvalidProtocolBufferException e) {
                SDKLog.e("MSDK_PROTO_ERROR", "[ProtoSocketService][receiveMsg] address=" + e.address + ",port=" + this.port + ",sendPort=" + this.sendPort + ",readBytes=" + Arrays.toString((byte[]) packet) + ",error: " + packet.getMessage());
                autelMessage = null;
            }
        } else {
            autelMessage = null;
        }
        return autelMessage;
    }

    public final void sendMsg(@NotNull AutelMessageOuterClass.AutelMessage autelMessage) throws IOException {
        Intrinsics.checkNotNullParameter(autelMessage, "msg");
        DatagramPacket datagramPacket = new DatagramPacket(autelMessage.toByteArray(), autelMessage.toByteArray().length, InetAddress.getByName(this.address), this.sendPort);
        try {
            DatagramSocket datagramSocket = this.mSocket;
            Intrinsics.checkNotNull(datagramSocket);
            datagramSocket.send(datagramPacket);
        } catch (IOException e) {
            SDKLog.e("MSDK_PROTO_ERROR", "[ProtoSocketService][sendMsg] address=" + this.address + ",port=" + this.port + ",sendPort=" + this.sendPort + ",msg=" + autelMessage.getHeadData() + ",error: " + e.getMessage());
        }
    }
}
