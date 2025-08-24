package com.autel.drone.sdk.vmodelx.module.fileservice.kml.listener;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/listener/SaveKmlErrorEnum.class */
public enum SaveKmlErrorEnum {
    KML_MODE_NULL(0),
    MODE_TRANSTORM_FAILED(1),
    WRITE_EXCEPTION(2);

    private int CODE;

    SaveKmlErrorEnum(int i) {
        this.CODE = i;
    }

    public int getCODE() {
        return this.CODE;
    }
}
