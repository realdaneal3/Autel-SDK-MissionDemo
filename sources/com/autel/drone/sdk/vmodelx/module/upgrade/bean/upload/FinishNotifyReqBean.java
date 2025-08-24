package com.autel.drone.sdk.vmodelx.module.upgrade.bean.upload;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/upload/FinishNotifyReqBean.class */
public class FinishNotifyReqBean {
    private String client_type;
    private String imei;
    private String product_name;
    private String sn;
    private int id;

    public FinishNotifyReqBean(String str, int i) {
        this.client_type = str;
        this.id = i;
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
}
