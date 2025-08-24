package com.autel.AutelNet2.core.connection;

import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:com/autel/AutelNet2/core/connection/LiveDeckDataInfo.class */
public class LiveDeckDataInfo {
    private String msg;
    private String rtmp_url;
    private boolean state;
    private String appVer;
    private String command;
    private Object objectParam;
    private String msgType = "LiveDeckDataInfo";
    private String language = "en";

    public Object getObjectParam() {
        return this.objectParam;
    }

    public void setObjectParam(Object obj) {
        this.objectParam = obj;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public String getCommand() {
        return this.command;
    }

    public void setCommand(String str) {
        this.command = str;
    }

    public String getAppVer() {
        return this.appVer;
    }

    public void setAppVer(String str) {
        this.appVer = str;
    }

    public String getRtmp_url() {
        return this.rtmp_url;
    }

    public void setRtmp_url(String str) {
        this.rtmp_url = str;
    }

    public boolean isState() {
        return this.state;
    }

    public void setState(boolean z) {
        this.state = z;
    }

    public String getMsgType() {
        return this.msgType;
    }

    public void setMsgType(String str) {
        this.msgType = str;
    }

    public String getLanguage() {
        return this.language;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public String toString() {
        return p0.a("LiveDeckDataInfo{msgType='").append(this.msgType).append('\'').append(", msg='").append(this.msg).append('\'').append(", rtmp_url='").append(this.rtmp_url).append('\'').append(", state=").append(this.state).append(", language='").append(this.language).append('\'').append(", appVer='").append(this.appVer).append('\'').append(", command='").append(this.command).append('\'').append(", objectParam=").append(this.objectParam).append('}').toString();
    }
}
