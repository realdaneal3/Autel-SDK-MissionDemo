package com.autel.drone.sdk.vmodelx.module.fileservice.kml.listener;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/listener/KmlTransformErrorEnum.class */
public enum KmlTransformErrorEnum {
    FILE_NOT_EXIST(400),
    FILE_CONTENT_IS_NULL(401),
    READ_FILE_EXCEPTION(402),
    INVALID_FILE_DATA(403);

    private int CODE;

    KmlTransformErrorEnum(int i) {
        this.CODE = i;
    }

    public int getCODE() {
        return this.CODE;
    }
}
