package com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckProductRequestBean.class */
public class CheckProductRequestBean {
    private int latitude;
    private int longitude;
    private String pkg_release_time;
    private String pkg_ver;
    private String product_model;
    private String product_sn;

    public CheckProductRequestBean(String str, String str2, String str3) {
        this.pkg_ver = str;
        this.product_model = str2;
        this.product_sn = str3;
    }

    public int getLatitude() {
        return this.latitude;
    }

    public void setLatitude(int i) {
        this.latitude = i;
    }

    public int getLongitude() {
        return this.longitude;
    }

    public void setLongitude(int i) {
        this.longitude = i;
    }

    public String getPkg_release_time() {
        return this.pkg_release_time;
    }

    public void setPkg_release_time(String str) {
        this.pkg_release_time = str;
    }

    public String getPkg_ver() {
        return this.pkg_ver;
    }

    public void setPkg_ver(String str) {
        this.pkg_ver = str;
    }

    public String getProduct_model() {
        return this.product_model;
    }

    public void setProduct_model(String str) {
        this.product_model = str;
    }

    public String getProduct_sn() {
        return this.product_sn;
    }

    public void setProduct_sn(String str) {
        this.product_sn = str;
    }
}
