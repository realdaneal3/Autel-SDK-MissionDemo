package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamImplicit;
import java.util.List;

@XStreamAlias("wpml:actionGroup")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/ActionGroup.class */
public class ActionGroup {

    @XStreamAlias("wpml:actionGroupId")
    private Integer actionGroupId;

    @XStreamAlias("wpml:actionGroupStartIndex")
    private Integer actionGroupStartIndex;

    @XStreamAlias("wpml:actionGroupEndIndex")
    private Integer actionGroupEndIndex;

    @XStreamAlias("wpml:actionGroupMode")
    private String actionGroupMode;

    @XStreamAlias("wpml:actionTrigger")
    private ActionTrigger actionTrigger;

    @XStreamImplicit(itemFieldName = "wpml:action")
    private List<Action> actions;

    public Integer getActionGroupId() {
        return this.actionGroupId;
    }

    public void setActionGroupId(Integer num) {
        this.actionGroupId = num;
    }

    public Integer getActionGroupStartIndex() {
        return this.actionGroupStartIndex;
    }

    public void setActionGroupStartIndex(Integer num) {
        this.actionGroupStartIndex = num;
    }

    public Integer getActionGroupEndIndex() {
        return this.actionGroupEndIndex;
    }

    public void setActionGroupEndIndex(Integer num) {
        this.actionGroupEndIndex = num;
    }

    public String getActionGroupMode() {
        return this.actionGroupMode;
    }

    public void setActionGroupMode(String str) {
        this.actionGroupMode = str;
    }

    public ActionTrigger getActionTrigger() {
        return this.actionTrigger;
    }

    public void setActionTrigger(ActionTrigger actionTrigger) {
        this.actionTrigger = actionTrigger;
    }

    public List<Action> getActions() {
        return this.actions;
    }

    public void setActions(List<Action> list) {
        this.actions = list;
    }
}
