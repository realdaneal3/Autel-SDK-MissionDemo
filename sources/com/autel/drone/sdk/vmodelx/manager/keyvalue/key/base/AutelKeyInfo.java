package com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.google.protobuf.GeneratedMessageV3;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKeyInfo.class */
public class AutelKeyInfo<T> {
    public int componentType;
    public int mSubComponentIndex;
    public String keyName;
    private IAutelConverter<T, ? extends GeneratedMessageV3> converter;
    public boolean canGet;
    public boolean canSet;
    public boolean canListen;
    public boolean canPerformAction;
    public boolean canReport;
    public boolean mIsEvent;
    public String identifier;
    public String innerIdentifier;

    public AutelKeyInfo(int i, String str, IAutelConverter<T, ? extends GeneratedMessageV3> iAutelConverter) {
        this.componentType = i;
        this.keyName = str;
        this.converter = iAutelConverter;
    }

    public AutelKeyInfo(int i, int i2, String str, IAutelConverter<T, ? extends GeneratedMessageV3> iAutelConverter) {
        this.componentType = i;
        this.mSubComponentIndex = i2;
        this.keyName = str;
        this.converter = iAutelConverter;
    }

    public AutelKeyInfo() {
    }

    public AutelKeyInfo<T> canGet(boolean z) {
        this.canGet = z;
        return this;
    }

    public AutelKeyInfo<T> canSet(boolean z) {
        this.canSet = z;
        return this;
    }

    public AutelKeyInfo<T> canListen(boolean z) {
        this.canListen = z;
        return this;
    }

    public AutelKeyInfo<T> setIsEvent(boolean z) {
        this.mIsEvent = z;
        return this;
    }

    public AutelKeyInfo<T> canPerformAction(boolean z) {
        this.canPerformAction = z;
        return this;
    }

    public AutelKeyInfo<T> setFrequencyReport(boolean z) {
        this.canReport = z;
        return this;
    }

    public AutelKeyInfo<T> setInnerIdentifier(String str) {
        this.innerIdentifier = str;
        return this;
    }

    public boolean isCanGet() {
        return this.canGet;
    }

    public boolean isCanSet() {
        return this.canSet;
    }

    public boolean isCanListen() {
        return this.canListen;
    }

    public boolean isCanPerformAction() {
        return this.canPerformAction;
    }

    public boolean isCanReport() {
        return this.canReport;
    }

    public boolean isEvent() {
        return this.mIsEvent;
    }

    public String getIdentifier() {
        String str = this.identifier;
        String str2 = str;
        if (str == null) {
            str2 = "";
        }
        return str2;
    }

    public String getInnerIdentifier() {
        return this.innerIdentifier;
    }

    public int getComponentType() {
        return this.componentType;
    }

    public int getSubComponentIndex() {
        return this.mSubComponentIndex;
    }

    public IAutelConverter<T, ?> getTypeConverter() {
        return this.converter;
    }
}
