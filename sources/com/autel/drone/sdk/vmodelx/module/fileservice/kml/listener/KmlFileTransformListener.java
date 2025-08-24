package com.autel.drone.sdk.vmodelx.module.fileservice.kml.listener;

import com.autel.drone.sdk.vmodelx.module.fileservice.kml.models.Kml;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/listener/KmlFileTransformListener.class */
public interface KmlFileTransformListener {
    void onSuccess(Kml kml);

    void onFailed(KmlTransformErrorEnum kmlTransformErrorEnum);
}
