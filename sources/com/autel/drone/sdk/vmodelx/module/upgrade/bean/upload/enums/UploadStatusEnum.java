package com.autel.drone.sdk.vmodelx.module.upgrade.bean.upload.enums;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/upload/enums/UploadStatusEnum.class */
enum UploadStatusEnum {
    SUCCESS(2),
    FAILURE(3);

    private int statusType;

    UploadStatusEnum(int i) {
        this.statusType = i;
    }

    public static UploadStatusEnum findEnum(int i) {
        for (UploadStatusEnum uploadStatusEnum : values()) {
            if (uploadStatusEnum.getMsgType() == i) {
                return uploadStatusEnum;
            }
        }
        return null;
    }

    public int getMsgType() {
        return this.statusType;
    }
}
