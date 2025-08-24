package com.autel.drone.sdk.vmodelx.module.upgrade.bean.upload;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/upload/GenPreSignedUploadUrlResBean.class */
public class GenPreSignedUploadUrlResBean {
    private int code;
    private String message;
    private String desc;
    private Data data;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/upload/GenPreSignedUploadUrlResBean$Data.class */
    public static class Data {
        private int id;
        private String pre_signed_upload_url;

        public int getId() {
            return this.id;
        }

        public void setId(int i) {
            this.id = i;
        }

        public String getPre_signed_upload_url() {
            return this.pre_signed_upload_url;
        }

        public void setPre_signed_upload_url(String str) {
            this.pre_signed_upload_url = str;
        }
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public Data getData() {
        return this.data;
    }

    public void setData(Data data) {
        this.data = data;
    }
}
