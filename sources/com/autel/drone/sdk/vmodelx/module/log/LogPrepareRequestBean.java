package com.autel.drone.sdk.vmodelx.module.log;

import java.io.Serializable;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/log/LogPrepareRequestBean.class */
public class LogPrepareRequestBean implements Serializable {
    private String msg_id;
    private String log_id;
    private int size;
    private int chunk_size;
    private int expire_ts;

    public LogPrepareRequestBean(String str, String str2, int i, int i2, int i3) {
        this.msg_id = str;
        this.log_id = str2;
        this.size = i;
        this.chunk_size = i2;
        this.expire_ts = i3;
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

    public int getSize() {
        return this.size;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public int getChunk_size() {
        return this.chunk_size;
    }

    public void setChunk_size(int i) {
        this.chunk_size = i;
    }

    public int getExpire_ts() {
        return this.expire_ts;
    }

    public void setExpire_ts(int i) {
        this.expire_ts = i;
    }
}
