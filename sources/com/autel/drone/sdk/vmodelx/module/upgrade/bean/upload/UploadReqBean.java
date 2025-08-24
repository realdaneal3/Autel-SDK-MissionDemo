package com.autel.drone.sdk.vmodelx.module.upgrade.bean.upload;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/upload/UploadReqBean.class */
public class UploadReqBean {
    private String client_type;
    private String imei;
    private String product_name;
    private String sn;
    private int id;
    private int status;

    public UploadReqBean(String str, int i, int i2) {
        this.client_type = str;
        this.id = i;
        this.status = i2;
    }

    public String getClient_type() {
        return this.client_type;
    }

    public void setClient_type(String str) {
        this.client_type = str;
    }

    public String getImei() {
        return this.imei;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public String getProduct_name() {
        return this.product_name;
    }

    public void setProduct_name(String str) {
        this.product_name = str;
    }

    public String getSn() {
        return this.sn;
    }

    public void setSn(String str) {
        this.sn = str;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
