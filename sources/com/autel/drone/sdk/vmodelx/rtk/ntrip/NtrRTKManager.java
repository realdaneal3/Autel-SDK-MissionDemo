package com.autel.drone.sdk.vmodelx.rtk.ntrip;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.autel.base.proguard.d1;
import com.autel.base.proguard.p0;
import com.autel.base.proguard.u0;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.rtk.ntrip.NtripSocketImpl;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/ntrip/NtrRTKManager.class */
public class NtrRTKManager {
    private static final String TAG = "NtrRTKManager";
    public static final int CONNECT_USER_FAIL = 0;
    public static final int CONNECT_HOST_FAIL = 1;
    private String host;
    private int port;
    private Callback callback;
    private String connectMountCmd;
    private final boolean debug = true;
    private int count = -1;
    private String mountPoint = "AUTO";
    private boolean isStart = false;
    private long lastTime = 0;
    private ArrayList<String> mountList = new ArrayList<>();
    private NtripSocketImpl ntripSocket = new NtripSocketImpl();
    private final ExecutorService singleThreadExecutor = Executors.newCachedThreadPool();

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/ntrip/NtrRTKManager$Callback.class */
    public interface Callback {
        void getMountPointListSuccess(ArrayList<String> arrayList);

        void getMountPointListFail();

        void connectMountPointSuccess();

        void connectMountPointFail(int i);

        void encapsulateDiffData(byte[] bArr);
    }

    public NtrRTKManager() {
        this.ntripSocket.setNtripDataListener(new NtripSocketImpl.NtripDataListener() { // from class: com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.1
            @Override // com.autel.drone.sdk.vmodelx.rtk.ntrip.NtripSocketImpl.NtripDataListener
            public void onData(byte[] bArr) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                NtrRTKManager ntrRTKManager = NtrRTKManager.this;
                if (jCurrentTimeMillis - ntrRTKManager.lastTime < 500) {
                    Log.d(NtrRTKManager.TAG, "time fast");
                    return;
                }
                ntrRTKManager.lastTime = jCurrentTimeMillis;
                ntrRTKManager.callback.encapsulateDiffData(bArr);
                Log.d(NtrRTKManager.TAG, "onDataLength: " + bArr.length);
            }

            @Override // com.autel.drone.sdk.vmodelx.rtk.ntrip.NtripSocketImpl.NtripDataListener
            public void connect() throws IOException {
                NtrRTKManager ntrRTKManager = NtrRTKManager.this;
                ntrRTKManager.requestConnectMountCmd(ntrRTKManager.connectMountCmd);
                Log.d(NtrRTKManager.TAG, "requestMount2");
            }

            @Override // com.autel.drone.sdk.vmodelx.rtk.ntrip.NtripSocketImpl.NtripDataListener
            public void fail() {
                NtrRTKManager.this.connectMountPointFail(1);
                Log.d(NtrRTKManager.TAG, "setNtripDataListener:fail ");
            }
        });
    }

    private void requestConnectMountCmd(String str) throws IOException {
        if (str.isEmpty()) {
            return;
        }
        this.ntripSocket.write(str.getBytes());
        byte[] bArr = this.ntripSocket.read();
        if (bArr.length != 0) {
            String str2 = new String(bArr, StandardCharsets.UTF_8);
            Log.d(TAG, "read:%s " + str2);
            if (str2.contains("200 OK")) {
                this.isStart = true;
                u0.a().a(new d1(SDKManager.get().getSContext()) { // from class: com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.2
                    @Override // com.autel.base.proguard.d1
                    public void task() {
                        Callback callback = NtrRTKManager.this.callback;
                        if (callback != null) {
                            callback.connectMountPointSuccess();
                            Log.d(NtrRTKManager.TAG, "connectMountPointSuccess");
                        }
                    }
                });
                return;
            }
        }
        connectMountPointFail(0);
    }

    private void connectMountPointListFail() {
        Log.d(TAG, "getMountPointList fail");
        if (this.callback != null) {
            u0.a().a(new d1(SDKManager.get().getSContext()) { // from class: com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.3
                @Override // com.autel.base.proguard.d1
                public void task() {
                    NtrRTKManager.this.callback.getMountPointListFail();
                }
            });
        }
    }

    private void connectMountPointFail(final int i) {
        Log.d(TAG, "connectMountPoint fail:" + i);
        if (this.callback != null) {
            u0.a().a(new d1(SDKManager.get().getSContext()) { // from class: com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.5
                @Override // com.autel.base.proguard.d1
                public void task() {
                    NtrRTKManager.this.callback.connectMountPointFail(i);
                }
            });
        }
    }

    private String getConnectMountPointCmd(String str, String str2, String str3) {
        return "GET /" + str3 + " HTTP/1.1\r\nUser-Agent: NTRIP GNSSInternetRadio\r\nAccept: */*\r\nConnection: close\r\nAuthorization: Basic " + Base64.encodeToString((str + ":" + str2).getBytes(), 0) + "\r\n\r\n";
    }

    public void queryMountPointList() {
        if (TextUtils.isEmpty(this.host) || this.port <= 0) {
            Log.d(TAG, "queryMountPointList isEmpty");
        } else {
            this.singleThreadExecutor.execute(() -> {
                disConnect();
                this.ntripSocket.connect(this.host, this.port);
            });
        }
    }

    public void getMountPointList() throws IOException, NumberFormatException {
        this.ntripSocket.write("GET / HTTP/1.1\r\nUser-Agent: NTRIP GNSSInternetRadio\r\nAccept: */*\r\nConnection: close\r\n\r\n".getBytes());
        byte[] bArr = this.ntripSocket.read();
        if (bArr.length != 0) {
            String str = new String(bArr, StandardCharsets.UTF_8);
            Log.d(TAG, str);
            String[] strArrSplit = str.split("STR;");
            String[] strArrSplit2 = strArrSplit;
            String[] strArrSplit3 = strArrSplit[0].split("Content-Length: ");
            if (strArrSplit3 != null && strArrSplit3.length > 1) {
                String[] strArrSplit4 = strArrSplit3[1].split("\n");
                Log.d(TAG, strArrSplit4[0]);
                int i = Integer.parseInt(strArrSplit4[0].trim());
                Log.d(TAG, "Content-Length: " + i);
                byte[] bArr2 = new byte[i];
                int iIndexOf = str.indexOf("STR;");
                System.arraycopy(bArr, iIndexOf, bArr2, 0, bArr.length - iIndexOf);
                int length = bArr.length - iIndexOf;
                int length2 = 0;
                while (true) {
                    int i2 = length + length2;
                    if (i2 >= i) {
                        break;
                    }
                    byte[] bArr3 = this.ntripSocket.read();
                    if (i < i2 + bArr3.length) {
                        System.arraycopy(bArr3, 0, bArr2, i2, i - i2);
                        break;
                    } else {
                        length = i2;
                        System.arraycopy(bArr3, 0, bArr2, i2, bArr3.length);
                        length2 = bArr3.length;
                    }
                }
                String str2 = new String(bArr2, StandardCharsets.UTF_8);
                Log.d(TAG, "reads=" + str2);
                Log.d(TAG, i + " =rev_data=" + str2.length());
                strArrSplit2 = str2.split("STR;");
                Log.d(TAG, p0.a("last: ").append(strArrSplit2[strArrSplit2.length - 1]).toString());
            }
            this.mountList = new ArrayList<>();
            for (int i3 = 1; i3 < strArrSplit2.length; i3++) {
                String[] strArrSplit5 = strArrSplit2[i3].split(";");
                if (strArrSplit5 != null && strArrSplit5.length > 1) {
                    this.mountList.add(strArrSplit5[0]);
                }
            }
            if (this.mountList.size() != 0) {
                Log.d(TAG, p0.a("mountList.size:").append(this.mountList.size()).toString());
                Log.d(TAG, "mountList:" + this.mountList);
                if (this.callback != null) {
                    u0.a().a(new d1(SDKManager.get().getSContext()) { // from class: com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.4
                        @Override // com.autel.base.proguard.d1
                        public void task() {
                            NtrRTKManager ntrRTKManager = NtrRTKManager.this;
                            ntrRTKManager.callback.getMountPointListSuccess(ntrRTKManager.mountList);
                        }
                    });
                    return;
                }
                return;
            }
        }
        connectMountPointListFail();
    }

    public void connectMountPoint(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            Log.d(TAG, "connectMountPoint isEmpty");
        } else {
            this.connectMountCmd = getConnectMountPointCmd(str, str2, str3);
            this.singleThreadExecutor.execute(() -> {
                Log.d(TAG, "connectMountPoint start");
                disConnect();
                this.ntripSocket.connect(this.host, this.port);
            });
        }
    }

    public boolean isConnected() {
        return this.isStart;
    }

    public void disConnect() {
        this.isStart = false;
        NtripSocketImpl ntripSocketImpl = this.ntripSocket;
        if (ntripSocketImpl != null) {
            ntripSocketImpl.disconnect();
        }
    }

    public void initRtkManager(String str, int i, Callback callback) {
        this.callback = callback;
        this.host = str;
        this.port = i;
    }

    public void upLoadGPGGA(final byte[] bArr) {
        if (this.count == 0) {
            Log.d(TAG, p0.a("NtrRTKManagergga:").append(Arrays.toString(bArr)).toString());
        }
        this.ntripSocket.setReceiveData(true);
        this.singleThreadExecutor.execute(new Runnable() { // from class: com.autel.drone.sdk.vmodelx.rtk.ntrip.NtrRTKManager.6
            @Override // java.lang.Runnable
            public void run() throws IOException {
                if (NtrRTKManager.this.ntripSocket.isConnected()) {
                    NtrRTKManager.this.ntripSocket.write((new String(bArr) + "\r\n").getBytes());
                }
            }
        });
    }

    public ArrayList<String> getMountList() {
        return this.mountList;
    }

    public String getMountPoint() {
        return this.mountPoint;
    }
}
