package com.autel.drone.sdk.vmodelx.module.fileservice.kml;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.autel.drone.sdk.vmodelx.module.fileservice.kml.listener.KmlFileTransformListener;
import com.autel.drone.sdk.vmodelx.module.fileservice.kml.listener.KmlTransformErrorEnum;
import com.autel.drone.sdk.vmodelx.module.fileservice.kml.listener.SaveKmlErrorEnum;
import com.autel.drone.sdk.vmodelx.module.fileservice.kml.listener.SaveKmlListener;
import com.autel.drone.sdk.vmodelx.module.fileservice.kml.models.Kml;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import com.thoughtworks.xstream.security.AnyTypePermission;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/KmlFileProccessor.class */
public class KmlFileProccessor {
    private XStream XSTREAM;
    private String PACKET;
    public KmlFileTransformListener listener;
    public SaveKmlListener saveKmlListener;
    private Kml kmlModel;
    private String savePath;
    private String filePath;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/KmlFileProccessor$KmlFileTransformThread.class */
    public class KmlFileTransformThread extends Thread {
        private KmlFileTransformThread() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v8, types: [byte[], java.lang.Throwable] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            KmlFileTransformListener kmlFileTransformListener;
            KmlFileTransformListener kmlFileTransformListener2;
            KmlFileTransformListener kmlFileTransformListener3;
            if (KmlFileProccessor.this.filePath != null) {
                File file = new File(KmlFileProccessor.this.filePath);
                if (!file.exists() && (kmlFileTransformListener3 = KmlFileProccessor.this.listener) != null) {
                    kmlFileTransformListener3.onFailed(KmlTransformErrorEnum.FILE_NOT_EXIST);
                    return;
                }
                ?? r0 = new byte[(int) file.length()];
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.read(r0);
                    fileInputStream.close();
                    String str = new String((byte[]) r0);
                    if (TextUtils.isEmpty(str)) {
                        KmlFileProccessor.this.listener.onFailed(KmlTransformErrorEnum.FILE_CONTENT_IS_NULL);
                        return;
                    }
                    if (!str.contains("kml") && (kmlFileTransformListener2 = KmlFileProccessor.this.listener) != null) {
                        kmlFileTransformListener2.onFailed(KmlTransformErrorEnum.INVALID_FILE_DATA);
                        return;
                    }
                    KmlFileProccessor.this.XSTREAM.processAnnotations(Kml.class);
                    Kml kml = (Kml) KmlFileProccessor.this.XSTREAM.fromXML(str);
                    if (kml == null || (kmlFileTransformListener = KmlFileProccessor.this.listener) == null) {
                        return;
                    }
                    kmlFileTransformListener.onSuccess(kml);
                } catch (Exception unused) {
                    Log.e("readfile", r0.getMessage());
                    KmlFileProccessor.this.listener.onFailed(KmlTransformErrorEnum.READ_FILE_EXCEPTION);
                }
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/KmlFileProccessor$SaveKmlModelThread.class */
    public class SaveKmlModelThread extends Thread {
        private SaveKmlModelThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            KmlFileProccessor kmlFileProccessor = KmlFileProccessor.this;
            Kml kml = kmlFileProccessor.kmlModel;
            if (kml == null) {
                SaveKmlListener saveKmlListener = kmlFileProccessor.saveKmlListener;
                if (saveKmlListener != null) {
                    saveKmlListener.onFailed(SaveKmlErrorEnum.KML_MODE_NULL);
                    return;
                }
                return;
            }
            kmlFileProccessor.XSTREAM.processAnnotations(kml.getClass());
            KmlFileProccessor kmlFileProccessor2 = KmlFileProccessor.this;
            String str = kmlFileProccessor2.PACKET;
            if (str != null) {
                kmlFileProccessor2.XSTREAM.allowTypesByWildcard(new String[]{str});
            }
            try {
                StringBuilder sbAppend = new StringBuilder().append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
                KmlFileProccessor kmlFileProccessor3 = KmlFileProccessor.this;
                String string = sbAppend.append(kmlFileProccessor3.XSTREAM.toXML(kmlFileProccessor3.kmlModel)).toString();
                try {
                    FileWriter fileWriter = new FileWriter(KmlFileProccessor.this.savePath, false);
                    fileWriter.write(string);
                    fileWriter.flush();
                    fileWriter.close();
                } catch (IOException e) {
                    SaveKmlListener saveKmlListener2 = KmlFileProccessor.this.saveKmlListener;
                    if (saveKmlListener2 != null) {
                        saveKmlListener2.onFailed(SaveKmlErrorEnum.WRITE_EXCEPTION);
                    }
                    System.out.println("写入文件发生了异常");
                    e.printStackTrace();
                }
                SaveKmlListener saveKmlListener3 = KmlFileProccessor.this.saveKmlListener;
                if (saveKmlListener3 != null) {
                    saveKmlListener3.onSuccess();
                }
            } catch (Exception e2) {
                SaveKmlListener saveKmlListener4 = KmlFileProccessor.this.saveKmlListener;
                if (saveKmlListener4 != null) {
                    saveKmlListener4.onFailed(SaveKmlErrorEnum.MODE_TRANSTORM_FAILED);
                }
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KmlFileProccessor(Context context) {
        try {
            this.PACKET = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (PackageManager.NameNotFoundException unused) {
            printStackTrace();
        }
        XStream xStream = new XStream(new DomDriver());
        this.XSTREAM = xStream;
        xStream.ignoreUnknownElements();
        this.XSTREAM.addPermission(AnyTypePermission.ANY);
        String str = this.PACKET;
        if (str != null) {
            this.XSTREAM.allowTypesByWildcard(new String[]{str});
        }
    }

    public void transformKmlFileToModel(String str, KmlFileTransformListener kmlFileTransformListener) {
        this.listener = kmlFileTransformListener;
        this.filePath = str;
        new KmlFileTransformThread().start();
    }

    public void saveKmlModelAsFile(Kml kml, String str, SaveKmlListener saveKmlListener) {
        this.saveKmlListener = saveKmlListener;
        this.savePath = str;
        this.kmlModel = kml;
        new SaveKmlModelThread().start();
    }
}
