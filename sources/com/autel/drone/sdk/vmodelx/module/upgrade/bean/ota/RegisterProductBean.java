package com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota;

import com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/RegisterProductBean.class */
public class RegisterProductBean {
    private String app_device_id;
    private String app_pkg_release_time;
    private String app_pkg_ver;
    private int latitude;
    private int longitude;
    private String pkg_release_time;
    private String pkg_ver;
    private String product_model;
    private String product_sn;
    private String user_id;
    private int app_pkg_ver_code;
    private String app_os = "Android";
    private String app_type = OTAUpgradeManger.Companion.getInstance().getMAppType();

    public RegisterProductBean(String str, String str2, String str3, String str4, String str5, int i) {
        this.app_device_id = str;
        this.app_pkg_ver = str2;
        this.pkg_ver = str3;
        this.product_model = str4;
        this.product_sn = str5;
        this.app_pkg_ver_code = i;
    }

    public String getApp_device_id() {
        return this.app_device_id;
    }

    public void setApp_device_id(String str) {
        this.app_device_id = str;
    }

    public String getApp_os() {
        return this.app_os;
    }

    public void setApp_os(String str) {
        this.app_os = str;
    }

    public String getApp_pkg_release_time() {
        return this.app_pkg_release_time;
    }

    public void setApp_pkg_release_time(String str) {
        this.app_pkg_release_time = str;
    }

    public String getApp_pkg_ver() {
        return this.app_pkg_ver;
    }

    public void setApp_pkg_ver(String str) {
        this.app_pkg_ver = str;
    }

    public String getApp_type() {
        return this.app_type;
    }

    public void setApp_type(String str) {
        this.app_type = str;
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

    public String getUser_id() {
        return this.user_id;
    }

    public void setUser_id(String str) {
        this.user_id = str;
    }

    public int getApp_pkg_ver_code() {
        return this.app_pkg_ver_code;
    }

    public void setApp_pkg_ver_code(int i) {
        this.app_pkg_ver_code = i;
    }
}
