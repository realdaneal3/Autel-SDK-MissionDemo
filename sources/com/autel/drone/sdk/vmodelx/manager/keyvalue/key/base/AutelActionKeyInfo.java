package com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.google.protobuf.GeneratedMessageV3;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelActionKeyInfo.class */
public class AutelActionKeyInfo<ParamType, ResultType> extends AutelKeyInfo<ParamType> {
    private IAutelConverter<ResultType, ? extends GeneratedMessageV3> resultTypeConverter;

    public AutelActionKeyInfo(int i, String str, IAutelConverter<ParamType, ? extends GeneratedMessageV3> iAutelConverter, IAutelConverter<ResultType, ? extends GeneratedMessageV3> iAutelConverter2) {
        super(i, str, iAutelConverter);
        this.resultTypeConverter = iAutelConverter2;
    }

    public AutelActionKeyInfo(int i, int i2, String str, IAutelConverter<ParamType, ? extends GeneratedMessageV3> iAutelConverter, IAutelConverter<ResultType, ? extends GeneratedMessageV3> iAutelConverter2) {
        super(i, i2, str, iAutelConverter);
        this.resultTypeConverter = iAutelConverter2;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo
    public AutelActionKeyInfo<ParamType, ResultType> canGet(boolean z) {
        this.canGet = z;
        return this;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo
    public AutelActionKeyInfo<ParamType, ResultType> canSet(boolean z) {
        this.canSet = z;
        return this;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo
    public AutelActionKeyInfo<ParamType, ResultType> canListen(boolean z) {
        this.canListen = z;
        return this;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo
    public AutelActionKeyInfo<ParamType, ResultType> canPerformAction(boolean z) {
        this.canPerformAction = z;
        return this;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo
    public AutelActionKeyInfo<ParamType, ResultType> setFrequencyReport(boolean z) {
        this.canReport = z;
        return this;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo
    public AutelActionKeyInfo<ParamType, ResultType> setIsEvent(boolean z) {
        this.mIsEvent = z;
        return this;
    }

    @Override // com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKeyInfo
    public AutelActionKeyInfo<ParamType, ResultType> setInnerIdentifier(String str) {
        this.innerIdentifier = str;
        return this;
    }

    public IAutelConverter<ResultType, ?> getResultTypeConverter() {
        return this.resultTypeConverter;
    }
}
