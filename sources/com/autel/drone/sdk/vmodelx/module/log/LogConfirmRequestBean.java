package com.autel.drone.sdk.vmodelx.module.log;

import java.io.Serializable;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/log/LogConfirmRequestBean.class */
public class LogConfirmRequestBean implements Serializable {
    private String msg_id;
    private String log_id;
    private String upload_id;
    private String etags;

    public LogConfirmRequestBean(String str, String str2, String str3, String str4) {
        this.msg_id = str;
        this.log_id = str2;
        this.upload_id = str3;
        this.etags = str4;
    }

    public String getMsg_id() {
        return this.msg_id;
    }

    public void setMsg_id(String str) {
        this.msg_id = str;
    }

    public String getLog_id() {
        return this.log_id;
    }

    public void setLog_id(String str) {
        this.log_id = str;
    }

    public String getUpload_id() {
        return this.upload_id;
    }

    public void setUpload_id(String str) {
        this.upload_id = str;
    }

    public String getEtags() {
        return this.etags;
    }

    public void setEtags(String str) {
        this.etags = str;
    }
}
