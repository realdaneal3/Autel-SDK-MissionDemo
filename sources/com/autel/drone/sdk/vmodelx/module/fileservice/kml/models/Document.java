package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamImplicit;
import java.util.List;

@XStreamAlias("Document")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/Document.class */
public class Document {

    @XStreamAlias("wpml:author")
    private String author;

    @XStreamAlias("wpml:createTime")
    private Long createTime;

    @XStreamAlias("wpml:updateTime")
    private Long updateTime;

    @XStreamAlias("wpml:version")
    private String version;

    @XStreamAlias("wpml:missionConfig")
    private MissionConfig missionConfig;

    @XStreamImplicit(itemFieldName = "Folder")
    private List<Folder> folders;

    public String getAuthor() {
        return this.author;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public Long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(Long l) {
        this.createTime = l;
    }

    public Long getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(Long l) {
        this.updateTime = l;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public MissionConfig getMissionConfig() {
        return this.missionConfig;
    }

    public void setMissionConfig(MissionConfig missionConfig) {
        this.missionConfig = missionConfig;
    }

    public List<Folder> getFolders() {
        return this.folders;
    }

    public void setFolders(List<Folder> list) {
        this.folders = list;
    }
}
