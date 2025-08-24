package autel.protocol;

import autel.protocol.GimbalDefine;
import com.autel.base.proguard.i;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateLFNtfyBean;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage.class */
public final class GimbalMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_GimbalAttitude_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_GimbalAttitude_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_GimbalAngleSpeed_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_GimbalAngleSpeed_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneGimbalState_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneGimbalState_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RotateFourAxisParams_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RotateFourAxisParams_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_GimbalWorkModeMsg_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_GimbalWorkModeMsg_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0013GimbalMessage.proto\u0012\u000eautel.protocol\u001a\u0012GimbalDefine.proto\":\n\u000eGimbalAttitude\u0012\r\n\u0005pitch\u0018\u0001 \u0001(\u0002\u0012\f\n\u0004roll\u0018\u0002 \u0001(\u0002\u0012\u000b\n\u0003yaw\u0018\u0003 \u0001(\u0002\"K\n\u0010GimbalAngleSpeed\u0012\u0012\n\npitchSpeed\u0018\u0001 \u0001(\u0002\u0012\u0011\n\trollSpeed\u0018\u0002 \u0001(\u0002\u0012\u0010\n\byawSpeed\u0018\u0003 \u0001(\u0002\"¼\u0003\n\u0010DroneGimbalState\u0012\u0017\n\u000fisAttitudeValid\u0018\u0001 \u0001(\b\u00122\n\bworkMode\u0018\u0002 \u0001(\u000e2 .autel.protocol.GIMBAL_WORK_MODE\u0012\u0015\n\risCalibrating\u0018\u0003 \u0001(\b\u00128\n\u000bmotorStatus\u0018\u0004 \u0001(\u000e2#.autel.protocol.GIMBAL_MOTOR_STATUS\u0012\u0016\n\u000eisRollReachMax\u0018\u0005 \u0001(\b\u0012\u0012\n\nisOverheat\u0018\u0006 \u0001(\b\u0012\u001a\n\u0012isIMUNeedCalibrate\u0018\u0007 \u0001(\b\u0012\u0013\n\u000brotateAngle\u0018\b \u0001(\u0002\u0012\u0018\n\u0010rotateAngleRange\u0018\t \u0001(\u0002\u0012\u0016\n\u000eisHardwareFail\u0018\n \u0001(\b\u0012\u001c\n\u0014isSleepForNoAttitude\u0018\u000b \u0001(\b\u0012\u001e\n\u0016isSleepForRollReachMax\u0018\f \u0001(\b\u0012\u001d\n\u0015gimbalCalibrateStatus\u0018\r \u0001(\u0005\u0012\u001e\n\u0016gimbalCalibratePercent\u0018\u000e \u0001(\u0005\"T\n\u0014RotateFourAxisParams\u0012\u0013\n\u000brotateSpeed\u0018\u0001 \u0001(\u0005\u0012\u0017\n\u000frotateDirection\u0018\u0002 \u0001(\u0005\u0012\u000e\n\u0006rotate\u0018\u0003 \u0001(\u0005\"!\n\u0011GimbalWorkModeMsg\u0012\f\n\u0004mode\u0018\u0001 \u0001(\u0005b\u0006proto3"}, new Descriptors.FileDescriptor[]{GimbalDefine.getDescriptor()});

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$DroneGimbalState.class */
    public static final class DroneGimbalState extends GeneratedMessageV3 implements DroneGimbalStateOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int ISATTITUDEVALID_FIELD_NUMBER = 1;
        public static final int WORKMODE_FIELD_NUMBER = 2;
        public static final int ISCALIBRATING_FIELD_NUMBER = 3;
        public static final int MOTORSTATUS_FIELD_NUMBER = 4;
        public static final int ISROLLREACHMAX_FIELD_NUMBER = 5;
        public static final int ISOVERHEAT_FIELD_NUMBER = 6;
        public static final int ISIMUNEEDCALIBRATE_FIELD_NUMBER = 7;
        public static final int ROTATEANGLE_FIELD_NUMBER = 8;
        public static final int ROTATEANGLERANGE_FIELD_NUMBER = 9;
        public static final int ISHARDWAREFAIL_FIELD_NUMBER = 10;
        public static final int ISSLEEPFORNOATTITUDE_FIELD_NUMBER = 11;
        public static final int ISSLEEPFORROLLREACHMAX_FIELD_NUMBER = 12;
        public static final int GIMBALCALIBRATESTATUS_FIELD_NUMBER = 13;
        public static final int GIMBALCALIBRATEPERCENT_FIELD_NUMBER = 14;
        private static final DroneGimbalState DEFAULT_INSTANCE = new DroneGimbalState();
        private static final Parser<DroneGimbalState> PARSER = new AbstractParser<DroneGimbalState>() { // from class: autel.protocol.GimbalMessage.DroneGimbalState.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneGimbalState m6081parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneGimbalState(codedInputStream, extensionRegistryLite);
            }
        };
        private boolean isAttitudeValid_;
        private int workMode_;
        private boolean isCalibrating_;
        private int motorStatus_;
        private boolean isRollReachMax_;
        private boolean isOverheat_;
        private boolean isIMUNeedCalibrate_;
        private float rotateAngle_;
        private float rotateAngleRange_;
        private boolean isHardwareFail_;
        private boolean isSleepForNoAttitude_;
        private boolean isSleepForRollReachMax_;
        private int gimbalCalibrateStatus_;
        private int gimbalCalibratePercent_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$DroneGimbalState$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneGimbalStateOrBuilder {
            private boolean isAttitudeValid_;
            private int workMode_;
            private boolean isCalibrating_;
            private int motorStatus_;
            private boolean isRollReachMax_;
            private boolean isOverheat_;
            private boolean isIMUNeedCalibrate_;
            private float rotateAngle_;
            private float rotateAngleRange_;
            private boolean isHardwareFail_;
            private boolean isSleepForNoAttitude_;
            private boolean isSleepForRollReachMax_;
            private int gimbalCalibrateStatus_;
            private int gimbalCalibratePercent_;

            public static final Descriptors.Descriptor getDescriptor() {
                return GimbalMessage.internal_static_autel_protocol_DroneGimbalState_descriptor;
            }

            private Builder() {
                this.workMode_ = 0;
                this.motorStatus_ = 0;
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.workMode_ = 0;
                this.motorStatus_ = 0;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return GimbalMessage.internal_static_autel_protocol_DroneGimbalState_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneGimbalState.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6114clear() {
                super.clear();
                this.isAttitudeValid_ = false;
                this.workMode_ = 0;
                this.isCalibrating_ = false;
                this.motorStatus_ = 0;
                this.isRollReachMax_ = false;
                this.isOverheat_ = false;
                this.isIMUNeedCalibrate_ = false;
                this.rotateAngle_ = 0.0f;
                this.rotateAngleRange_ = 0.0f;
                this.isHardwareFail_ = false;
                this.isSleepForNoAttitude_ = false;
                this.isSleepForRollReachMax_ = false;
                this.gimbalCalibrateStatus_ = 0;
                this.gimbalCalibratePercent_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return GimbalMessage.internal_static_autel_protocol_DroneGimbalState_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneGimbalState m6116getDefaultInstanceForType() {
                return DroneGimbalState.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneGimbalState m6113build() throws UninitializedMessageException {
                DroneGimbalState droneGimbalStateM6112buildPartial = m6112buildPartial();
                if (droneGimbalStateM6112buildPartial.isInitialized()) {
                    return droneGimbalStateM6112buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneGimbalStateM6112buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneGimbalState m6112buildPartial() {
                DroneGimbalState droneGimbalState = new DroneGimbalState(this);
                droneGimbalState.isAttitudeValid_ = this.isAttitudeValid_;
                droneGimbalState.workMode_ = this.workMode_;
                droneGimbalState.isCalibrating_ = this.isCalibrating_;
                droneGimbalState.motorStatus_ = this.motorStatus_;
                droneGimbalState.isRollReachMax_ = this.isRollReachMax_;
                droneGimbalState.isOverheat_ = this.isOverheat_;
                droneGimbalState.isIMUNeedCalibrate_ = this.isIMUNeedCalibrate_;
                droneGimbalState.rotateAngle_ = this.rotateAngle_;
                droneGimbalState.rotateAngleRange_ = this.rotateAngleRange_;
                droneGimbalState.isHardwareFail_ = this.isHardwareFail_;
                droneGimbalState.isSleepForNoAttitude_ = this.isSleepForNoAttitude_;
                droneGimbalState.isSleepForRollReachMax_ = this.isSleepForRollReachMax_;
                droneGimbalState.gimbalCalibrateStatus_ = this.gimbalCalibrateStatus_;
                droneGimbalState.gimbalCalibratePercent_ = this.gimbalCalibratePercent_;
                onBuilt();
                return droneGimbalState;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6119clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6103setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6102clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6101clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6100setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6099addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6108mergeFrom(Message message) {
                if (message instanceof DroneGimbalState) {
                    return mergeFrom((DroneGimbalState) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneGimbalState droneGimbalState) {
                if (droneGimbalState == DroneGimbalState.getDefaultInstance()) {
                    return this;
                }
                if (droneGimbalState.getIsAttitudeValid()) {
                    setIsAttitudeValid(droneGimbalState.getIsAttitudeValid());
                }
                if (droneGimbalState.workMode_ != 0) {
                    setWorkModeValue(droneGimbalState.getWorkModeValue());
                }
                if (droneGimbalState.getIsCalibrating()) {
                    setIsCalibrating(droneGimbalState.getIsCalibrating());
                }
                if (droneGimbalState.motorStatus_ != 0) {
                    setMotorStatusValue(droneGimbalState.getMotorStatusValue());
                }
                if (droneGimbalState.getIsRollReachMax()) {
                    setIsRollReachMax(droneGimbalState.getIsRollReachMax());
                }
                if (droneGimbalState.getIsOverheat()) {
                    setIsOverheat(droneGimbalState.getIsOverheat());
                }
                if (droneGimbalState.getIsIMUNeedCalibrate()) {
                    setIsIMUNeedCalibrate(droneGimbalState.getIsIMUNeedCalibrate());
                }
                if (droneGimbalState.getRotateAngle() != 0.0f) {
                    setRotateAngle(droneGimbalState.getRotateAngle());
                }
                if (droneGimbalState.getRotateAngleRange() != 0.0f) {
                    setRotateAngleRange(droneGimbalState.getRotateAngleRange());
                }
                if (droneGimbalState.getIsHardwareFail()) {
                    setIsHardwareFail(droneGimbalState.getIsHardwareFail());
                }
                if (droneGimbalState.getIsSleepForNoAttitude()) {
                    setIsSleepForNoAttitude(droneGimbalState.getIsSleepForNoAttitude());
                }
                if (droneGimbalState.getIsSleepForRollReachMax()) {
                    setIsSleepForRollReachMax(droneGimbalState.getIsSleepForRollReachMax());
                }
                if (droneGimbalState.getGimbalCalibrateStatus() != 0) {
                    setGimbalCalibrateStatus(droneGimbalState.getGimbalCalibrateStatus());
                }
                if (droneGimbalState.getGimbalCalibratePercent() != 0) {
                    setGimbalCalibratePercent(droneGimbalState.getGimbalCalibratePercent());
                }
                m6097mergeUnknownFields(((GeneratedMessageV3) droneGimbalState).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6117mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneGimbalState droneGimbalState = null;
                try {
                    try {
                        droneGimbalState = (DroneGimbalState) DroneGimbalState.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneGimbalState.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneGimbalState) null);
                    }
                }
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public boolean getIsAttitudeValid() {
                return this.isAttitudeValid_;
            }

            public Builder setIsAttitudeValid(boolean z) {
                this.isAttitudeValid_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsAttitudeValid() {
                this.isAttitudeValid_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public int getWorkModeValue() {
                return this.workMode_;
            }

            public Builder setWorkModeValue(int i) {
                this.workMode_ = i;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public GimbalDefine.GIMBAL_WORK_MODE getWorkMode() {
                GimbalDefine.GIMBAL_WORK_MODE gimbal_work_modeValueOf = GimbalDefine.GIMBAL_WORK_MODE.valueOf(this.workMode_);
                GimbalDefine.GIMBAL_WORK_MODE gimbal_work_mode = gimbal_work_modeValueOf;
                if (gimbal_work_modeValueOf == null) {
                    gimbal_work_mode = GimbalDefine.GIMBAL_WORK_MODE.UNRECOGNIZED;
                }
                return gimbal_work_mode;
            }

            public Builder setWorkMode(GimbalDefine.GIMBAL_WORK_MODE gimbal_work_mode) {
                gimbal_work_mode.getClass();
                this.workMode_ = gimbal_work_mode.getNumber();
                onChanged();
                return this;
            }

            public Builder clearWorkMode() {
                this.workMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public boolean getIsCalibrating() {
                return this.isCalibrating_;
            }

            public Builder setIsCalibrating(boolean z) {
                this.isCalibrating_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsCalibrating() {
                this.isCalibrating_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public int getMotorStatusValue() {
                return this.motorStatus_;
            }

            public Builder setMotorStatusValue(int i) {
                this.motorStatus_ = i;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public GimbalDefine.GIMBAL_MOTOR_STATUS getMotorStatus() {
                GimbalDefine.GIMBAL_MOTOR_STATUS gimbal_motor_statusValueOf = GimbalDefine.GIMBAL_MOTOR_STATUS.valueOf(this.motorStatus_);
                GimbalDefine.GIMBAL_MOTOR_STATUS gimbal_motor_status = gimbal_motor_statusValueOf;
                if (gimbal_motor_statusValueOf == null) {
                    gimbal_motor_status = GimbalDefine.GIMBAL_MOTOR_STATUS.UNRECOGNIZED;
                }
                return gimbal_motor_status;
            }

            public Builder setMotorStatus(GimbalDefine.GIMBAL_MOTOR_STATUS gimbal_motor_status) {
                gimbal_motor_status.getClass();
                this.motorStatus_ = gimbal_motor_status.getNumber();
                onChanged();
                return this;
            }

            public Builder clearMotorStatus() {
                this.motorStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public boolean getIsRollReachMax() {
                return this.isRollReachMax_;
            }

            public Builder setIsRollReachMax(boolean z) {
                this.isRollReachMax_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsRollReachMax() {
                this.isRollReachMax_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public boolean getIsOverheat() {
                return this.isOverheat_;
            }

            public Builder setIsOverheat(boolean z) {
                this.isOverheat_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsOverheat() {
                this.isOverheat_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public boolean getIsIMUNeedCalibrate() {
                return this.isIMUNeedCalibrate_;
            }

            public Builder setIsIMUNeedCalibrate(boolean z) {
                this.isIMUNeedCalibrate_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsIMUNeedCalibrate() {
                this.isIMUNeedCalibrate_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public float getRotateAngle() {
                return this.rotateAngle_;
            }

            public Builder setRotateAngle(float f) {
                this.rotateAngle_ = f;
                onChanged();
                return this;
            }

            public Builder clearRotateAngle() {
                this.rotateAngle_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public float getRotateAngleRange() {
                return this.rotateAngleRange_;
            }

            public Builder setRotateAngleRange(float f) {
                this.rotateAngleRange_ = f;
                onChanged();
                return this;
            }

            public Builder clearRotateAngleRange() {
                this.rotateAngleRange_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public boolean getIsHardwareFail() {
                return this.isHardwareFail_;
            }

            public Builder setIsHardwareFail(boolean z) {
                this.isHardwareFail_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsHardwareFail() {
                this.isHardwareFail_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public boolean getIsSleepForNoAttitude() {
                return this.isSleepForNoAttitude_;
            }

            public Builder setIsSleepForNoAttitude(boolean z) {
                this.isSleepForNoAttitude_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsSleepForNoAttitude() {
                this.isSleepForNoAttitude_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public boolean getIsSleepForRollReachMax() {
                return this.isSleepForRollReachMax_;
            }

            public Builder setIsSleepForRollReachMax(boolean z) {
                this.isSleepForRollReachMax_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsSleepForRollReachMax() {
                this.isSleepForRollReachMax_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public int getGimbalCalibrateStatus() {
                return this.gimbalCalibrateStatus_;
            }

            public Builder setGimbalCalibrateStatus(int i) {
                this.gimbalCalibrateStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearGimbalCalibrateStatus() {
                this.gimbalCalibrateStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
            public int getGimbalCalibratePercent() {
                return this.gimbalCalibratePercent_;
            }

            public Builder setGimbalCalibratePercent(int i) {
                this.gimbalCalibratePercent_ = i;
                onChanged();
                return this;
            }

            public Builder clearGimbalCalibratePercent() {
                this.gimbalCalibratePercent_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6098setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6097mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneGimbalState(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneGimbalState() {
            this.memoizedIsInitialized = (byte) -1;
            this.workMode_ = 0;
            this.motorStatus_ = 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private DroneGimbalState(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            try {
                                tag = codedInputStream.readTag();
                                switch (tag) {
                                    case 0:
                                        break;
                                    case 8:
                                        this.isAttitudeValid_ = codedInputStream.readBool();
                                        continue;
                                    case 16:
                                        this.workMode_ = codedInputStream.readEnum();
                                        continue;
                                    case 24:
                                        this.isCalibrating_ = codedInputStream.readBool();
                                        continue;
                                    case 32:
                                        this.motorStatus_ = codedInputStream.readEnum();
                                        continue;
                                    case 40:
                                        this.isRollReachMax_ = codedInputStream.readBool();
                                        continue;
                                    case 48:
                                        this.isOverheat_ = codedInputStream.readBool();
                                        continue;
                                    case INERTIAL_CARRIER_VALUE:
                                        this.isIMUNeedCalibrate_ = codedInputStream.readBool();
                                        continue;
                                    case 69:
                                        this.rotateAngle_ = codedInputStream.readFloat();
                                        continue;
                                    case 77:
                                        this.rotateAngleRange_ = codedInputStream.readFloat();
                                        continue;
                                    case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                        this.isHardwareFail_ = codedInputStream.readBool();
                                        continue;
                                    case 88:
                                        this.isSleepForNoAttitude_ = codedInputStream.readBool();
                                        continue;
                                    case 96:
                                        this.isSleepForRollReachMax_ = codedInputStream.readBool();
                                        continue;
                                    case 104:
                                        this.gimbalCalibrateStatus_ = codedInputStream.readInt32();
                                        continue;
                                    case 112:
                                        this.gimbalCalibratePercent_ = codedInputStream.readInt32();
                                        continue;
                                    default:
                                        if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                            break;
                                        }
                                }
                                z = true;
                            } catch (InvalidProtocolBufferException e) {
                                throw tag.setUnfinishedMessage(e);
                            }
                        } catch (UninitializedMessageException unused) {
                            throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                        }
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return GimbalMessage.internal_static_autel_protocol_DroneGimbalState_descriptor;
        }

        public static DroneGimbalState parseFrom(ByteBuffer byteBuffer) {
            return (DroneGimbalState) PARSER.parseFrom(byteBuffer);
        }

        public static DroneGimbalState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneGimbalState) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneGimbalState parseFrom(ByteString byteString) {
            return (DroneGimbalState) PARSER.parseFrom(byteString);
        }

        public static DroneGimbalState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneGimbalState) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneGimbalState parseFrom(byte[] bArr) {
            return (DroneGimbalState) PARSER.parseFrom(bArr);
        }

        public static DroneGimbalState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneGimbalState) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneGimbalState parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneGimbalState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneGimbalState parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneGimbalState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneGimbalState parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneGimbalState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6077toBuilder();
        }

        public static Builder newBuilder(DroneGimbalState droneGimbalState) {
            return DEFAULT_INSTANCE.m6077toBuilder().mergeFrom(droneGimbalState);
        }

        public static DroneGimbalState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneGimbalState> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneGimbalState();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return GimbalMessage.internal_static_autel_protocol_DroneGimbalState_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneGimbalState.class, Builder.class);
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public boolean getIsAttitudeValid() {
            return this.isAttitudeValid_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public int getWorkModeValue() {
            return this.workMode_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public GimbalDefine.GIMBAL_WORK_MODE getWorkMode() {
            GimbalDefine.GIMBAL_WORK_MODE gimbal_work_modeValueOf = GimbalDefine.GIMBAL_WORK_MODE.valueOf(this.workMode_);
            GimbalDefine.GIMBAL_WORK_MODE gimbal_work_mode = gimbal_work_modeValueOf;
            if (gimbal_work_modeValueOf == null) {
                gimbal_work_mode = GimbalDefine.GIMBAL_WORK_MODE.UNRECOGNIZED;
            }
            return gimbal_work_mode;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public boolean getIsCalibrating() {
            return this.isCalibrating_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public int getMotorStatusValue() {
            return this.motorStatus_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public GimbalDefine.GIMBAL_MOTOR_STATUS getMotorStatus() {
            GimbalDefine.GIMBAL_MOTOR_STATUS gimbal_motor_statusValueOf = GimbalDefine.GIMBAL_MOTOR_STATUS.valueOf(this.motorStatus_);
            GimbalDefine.GIMBAL_MOTOR_STATUS gimbal_motor_status = gimbal_motor_statusValueOf;
            if (gimbal_motor_statusValueOf == null) {
                gimbal_motor_status = GimbalDefine.GIMBAL_MOTOR_STATUS.UNRECOGNIZED;
            }
            return gimbal_motor_status;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public boolean getIsRollReachMax() {
            return this.isRollReachMax_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public boolean getIsOverheat() {
            return this.isOverheat_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public boolean getIsIMUNeedCalibrate() {
            return this.isIMUNeedCalibrate_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public float getRotateAngle() {
            return this.rotateAngle_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public float getRotateAngleRange() {
            return this.rotateAngleRange_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public boolean getIsHardwareFail() {
            return this.isHardwareFail_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public boolean getIsSleepForNoAttitude() {
            return this.isSleepForNoAttitude_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public boolean getIsSleepForRollReachMax() {
            return this.isSleepForRollReachMax_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public int getGimbalCalibrateStatus() {
            return this.gimbalCalibrateStatus_;
        }

        @Override // autel.protocol.GimbalMessage.DroneGimbalStateOrBuilder
        public int getGimbalCalibratePercent() {
            return this.gimbalCalibratePercent_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            boolean z = this.isAttitudeValid_;
            if (z) {
                codedOutputStream.writeBool(1, z);
            }
            if (this.workMode_ != GimbalDefine.GIMBAL_WORK_MODE.GIMBAL_WORK_MODE_UNKNOW.getNumber()) {
                codedOutputStream.writeEnum(2, this.workMode_);
            }
            boolean z2 = this.isCalibrating_;
            if (z2) {
                codedOutputStream.writeBool(3, z2);
            }
            if (this.motorStatus_ != GimbalDefine.GIMBAL_MOTOR_STATUS.GIMBAL_MOTOR_STATUS_NONE.getNumber()) {
                codedOutputStream.writeEnum(4, this.motorStatus_);
            }
            boolean z3 = this.isRollReachMax_;
            if (z3) {
                codedOutputStream.writeBool(5, z3);
            }
            boolean z4 = this.isOverheat_;
            if (z4) {
                codedOutputStream.writeBool(6, z4);
            }
            boolean z5 = this.isIMUNeedCalibrate_;
            if (z5) {
                codedOutputStream.writeBool(7, z5);
            }
            if (Float.floatToRawIntBits(this.rotateAngle_) != 0) {
                codedOutputStream.writeFloat(8, this.rotateAngle_);
            }
            if (Float.floatToRawIntBits(this.rotateAngleRange_) != 0) {
                codedOutputStream.writeFloat(9, this.rotateAngleRange_);
            }
            boolean z6 = this.isHardwareFail_;
            if (z6) {
                codedOutputStream.writeBool(10, z6);
            }
            boolean z7 = this.isSleepForNoAttitude_;
            if (z7) {
                codedOutputStream.writeBool(11, z7);
            }
            boolean z8 = this.isSleepForRollReachMax_;
            if (z8) {
                codedOutputStream.writeBool(12, z8);
            }
            int i = this.gimbalCalibrateStatus_;
            if (i != 0) {
                codedOutputStream.writeInt32(13, i);
            }
            int i2 = this.gimbalCalibratePercent_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(14, i2);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            boolean z = this.isAttitudeValid_;
            if (z) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(1, z) + 0;
            }
            if (this.workMode_ != GimbalDefine.GIMBAL_WORK_MODE.GIMBAL_WORK_MODE_UNKNOW.getNumber()) {
                iComputeInt32Size = CodedOutputStream.computeEnumSize(2, this.workMode_) + iComputeInt32Size;
            }
            boolean z2 = this.isCalibrating_;
            if (z2) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(3, z2) + iComputeInt32Size;
            }
            if (this.motorStatus_ != GimbalDefine.GIMBAL_MOTOR_STATUS.GIMBAL_MOTOR_STATUS_NONE.getNumber()) {
                iComputeInt32Size = CodedOutputStream.computeEnumSize(4, this.motorStatus_) + iComputeInt32Size;
            }
            boolean z3 = this.isRollReachMax_;
            if (z3) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(5, z3) + iComputeInt32Size;
            }
            boolean z4 = this.isOverheat_;
            if (z4) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(6, z4) + iComputeInt32Size;
            }
            boolean z5 = this.isIMUNeedCalibrate_;
            if (z5) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(7, z5) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.rotateAngle_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(8, this.rotateAngle_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.rotateAngleRange_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(9, this.rotateAngleRange_) + iComputeInt32Size;
            }
            boolean z6 = this.isHardwareFail_;
            if (z6) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(10, z6) + iComputeInt32Size;
            }
            boolean z7 = this.isSleepForNoAttitude_;
            if (z7) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(11, z7) + iComputeInt32Size;
            }
            boolean z8 = this.isSleepForRollReachMax_;
            if (z8) {
                iComputeInt32Size = CodedOutputStream.computeBoolSize(12, z8) + iComputeInt32Size;
            }
            int i2 = this.gimbalCalibrateStatus_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(13, i2) + iComputeInt32Size;
            }
            int i3 = this.gimbalCalibratePercent_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(14, i3) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneGimbalState)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneGimbalState droneGimbalState = (DroneGimbalState) obj;
            return getIsAttitudeValid() == droneGimbalState.getIsAttitudeValid() && this.workMode_ == droneGimbalState.workMode_ && getIsCalibrating() == droneGimbalState.getIsCalibrating() && this.motorStatus_ == droneGimbalState.motorStatus_ && getIsRollReachMax() == droneGimbalState.getIsRollReachMax() && getIsOverheat() == droneGimbalState.getIsOverheat() && getIsIMUNeedCalibrate() == droneGimbalState.getIsIMUNeedCalibrate() && Float.floatToIntBits(getRotateAngle()) == Float.floatToIntBits(droneGimbalState.getRotateAngle()) && Float.floatToIntBits(getRotateAngleRange()) == Float.floatToIntBits(droneGimbalState.getRotateAngleRange()) && getIsHardwareFail() == droneGimbalState.getIsHardwareFail() && getIsSleepForNoAttitude() == droneGimbalState.getIsSleepForNoAttitude() && getIsSleepForRollReachMax() == droneGimbalState.getIsSleepForRollReachMax() && getGimbalCalibrateStatus() == droneGimbalState.getGimbalCalibrateStatus() && getGimbalCalibratePercent() == droneGimbalState.getGimbalCalibratePercent() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneGimbalState).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getGimbalCalibratePercent() + ((((getGimbalCalibrateStatus() + ((((Internal.hashBoolean(getIsSleepForRollReachMax()) + ((((Internal.hashBoolean(getIsSleepForNoAttitude()) + ((((Internal.hashBoolean(getIsHardwareFail()) + ((((Float.floatToIntBits(getRotateAngleRange()) + ((((Float.floatToIntBits(getRotateAngle()) + ((((Internal.hashBoolean(getIsIMUNeedCalibrate()) + ((((Internal.hashBoolean(getIsOverheat()) + ((((Internal.hashBoolean(getIsRollReachMax()) + i.a((((Internal.hashBoolean(getIsCalibrating()) + i.a((((Internal.hashBoolean(getIsAttitudeValid()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53, this.workMode_, 37, 3, 53)) * 37) + 4) * 53, this.motorStatus_, 37, 5, 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 13) * 53)) * 37) + 14) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6078newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6077toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6074newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneGimbalState> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneGimbalState m6080getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$DroneGimbalStateOrBuilder.class */
    public interface DroneGimbalStateOrBuilder extends MessageOrBuilder {
        boolean getIsAttitudeValid();

        int getWorkModeValue();

        GimbalDefine.GIMBAL_WORK_MODE getWorkMode();

        boolean getIsCalibrating();

        int getMotorStatusValue();

        GimbalDefine.GIMBAL_MOTOR_STATUS getMotorStatus();

        boolean getIsRollReachMax();

        boolean getIsOverheat();

        boolean getIsIMUNeedCalibrate();

        float getRotateAngle();

        float getRotateAngleRange();

        boolean getIsHardwareFail();

        boolean getIsSleepForNoAttitude();

        boolean getIsSleepForRollReachMax();

        int getGimbalCalibrateStatus();

        int getGimbalCalibratePercent();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$GimbalAngleSpeed.class */
    public static final class GimbalAngleSpeed extends GeneratedMessageV3 implements GimbalAngleSpeedOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PITCHSPEED_FIELD_NUMBER = 1;
        public static final int ROLLSPEED_FIELD_NUMBER = 2;
        public static final int YAWSPEED_FIELD_NUMBER = 3;
        private static final GimbalAngleSpeed DEFAULT_INSTANCE = new GimbalAngleSpeed();
        private static final Parser<GimbalAngleSpeed> PARSER = new AbstractParser<GimbalAngleSpeed>() { // from class: autel.protocol.GimbalMessage.GimbalAngleSpeed.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public GimbalAngleSpeed m6128parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new GimbalAngleSpeed(codedInputStream, extensionRegistryLite);
            }
        };
        private float pitchSpeed_;
        private float rollSpeed_;
        private float yawSpeed_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$GimbalAngleSpeed$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GimbalAngleSpeedOrBuilder {
            private float pitchSpeed_;
            private float rollSpeed_;
            private float yawSpeed_;

            public static final Descriptors.Descriptor getDescriptor() {
                return GimbalMessage.internal_static_autel_protocol_GimbalAngleSpeed_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return GimbalMessage.internal_static_autel_protocol_GimbalAngleSpeed_fieldAccessorTable.ensureFieldAccessorsInitialized(GimbalAngleSpeed.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6161clear() {
                super.clear();
                this.pitchSpeed_ = 0.0f;
                this.rollSpeed_ = 0.0f;
                this.yawSpeed_ = 0.0f;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return GimbalMessage.internal_static_autel_protocol_GimbalAngleSpeed_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GimbalAngleSpeed m6163getDefaultInstanceForType() {
                return GimbalAngleSpeed.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GimbalAngleSpeed m6160build() throws UninitializedMessageException {
                GimbalAngleSpeed gimbalAngleSpeedM6159buildPartial = m6159buildPartial();
                if (gimbalAngleSpeedM6159buildPartial.isInitialized()) {
                    return gimbalAngleSpeedM6159buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(gimbalAngleSpeedM6159buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GimbalAngleSpeed m6159buildPartial() {
                GimbalAngleSpeed gimbalAngleSpeed = new GimbalAngleSpeed(this);
                gimbalAngleSpeed.pitchSpeed_ = this.pitchSpeed_;
                gimbalAngleSpeed.rollSpeed_ = this.rollSpeed_;
                gimbalAngleSpeed.yawSpeed_ = this.yawSpeed_;
                onBuilt();
                return gimbalAngleSpeed;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6166clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6150setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6149clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6148clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6147setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6146addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6155mergeFrom(Message message) {
                if (message instanceof GimbalAngleSpeed) {
                    return mergeFrom((GimbalAngleSpeed) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(GimbalAngleSpeed gimbalAngleSpeed) {
                if (gimbalAngleSpeed == GimbalAngleSpeed.getDefaultInstance()) {
                    return this;
                }
                if (gimbalAngleSpeed.getPitchSpeed() != 0.0f) {
                    setPitchSpeed(gimbalAngleSpeed.getPitchSpeed());
                }
                if (gimbalAngleSpeed.getRollSpeed() != 0.0f) {
                    setRollSpeed(gimbalAngleSpeed.getRollSpeed());
                }
                if (gimbalAngleSpeed.getYawSpeed() != 0.0f) {
                    setYawSpeed(gimbalAngleSpeed.getYawSpeed());
                }
                m6144mergeUnknownFields(((GeneratedMessageV3) gimbalAngleSpeed).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6164mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                GimbalAngleSpeed gimbalAngleSpeed = null;
                try {
                    try {
                        gimbalAngleSpeed = (GimbalAngleSpeed) GimbalAngleSpeed.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw gimbalAngleSpeed.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((GimbalAngleSpeed) null);
                    }
                }
            }

            @Override // autel.protocol.GimbalMessage.GimbalAngleSpeedOrBuilder
            public float getPitchSpeed() {
                return this.pitchSpeed_;
            }

            public Builder setPitchSpeed(float f) {
                this.pitchSpeed_ = f;
                onChanged();
                return this;
            }

            public Builder clearPitchSpeed() {
                this.pitchSpeed_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.GimbalAngleSpeedOrBuilder
            public float getRollSpeed() {
                return this.rollSpeed_;
            }

            public Builder setRollSpeed(float f) {
                this.rollSpeed_ = f;
                onChanged();
                return this;
            }

            public Builder clearRollSpeed() {
                this.rollSpeed_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.GimbalAngleSpeedOrBuilder
            public float getYawSpeed() {
                return this.yawSpeed_;
            }

            public Builder setYawSpeed(float f) {
                this.yawSpeed_ = f;
                onChanged();
                return this;
            }

            public Builder clearYawSpeed() {
                this.yawSpeed_ = 0.0f;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6145setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6144mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private GimbalAngleSpeed(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private GimbalAngleSpeed() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private GimbalAngleSpeed(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 13) {
                                    this.pitchSpeed_ = codedInputStream.readFloat();
                                } else if (tag == 21) {
                                    this.rollSpeed_ = codedInputStream.readFloat();
                                } else if (tag == 29) {
                                    this.yawSpeed_ = codedInputStream.readFloat();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return GimbalMessage.internal_static_autel_protocol_GimbalAngleSpeed_descriptor;
        }

        public static GimbalAngleSpeed parseFrom(ByteBuffer byteBuffer) {
            return (GimbalAngleSpeed) PARSER.parseFrom(byteBuffer);
        }

        public static GimbalAngleSpeed parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (GimbalAngleSpeed) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static GimbalAngleSpeed parseFrom(ByteString byteString) {
            return (GimbalAngleSpeed) PARSER.parseFrom(byteString);
        }

        public static GimbalAngleSpeed parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (GimbalAngleSpeed) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static GimbalAngleSpeed parseFrom(byte[] bArr) {
            return (GimbalAngleSpeed) PARSER.parseFrom(bArr);
        }

        public static GimbalAngleSpeed parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (GimbalAngleSpeed) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static GimbalAngleSpeed parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static GimbalAngleSpeed parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GimbalAngleSpeed parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GimbalAngleSpeed parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GimbalAngleSpeed parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static GimbalAngleSpeed parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6124toBuilder();
        }

        public static Builder newBuilder(GimbalAngleSpeed gimbalAngleSpeed) {
            return DEFAULT_INSTANCE.m6124toBuilder().mergeFrom(gimbalAngleSpeed);
        }

        public static GimbalAngleSpeed getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GimbalAngleSpeed> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new GimbalAngleSpeed();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return GimbalMessage.internal_static_autel_protocol_GimbalAngleSpeed_fieldAccessorTable.ensureFieldAccessorsInitialized(GimbalAngleSpeed.class, Builder.class);
        }

        @Override // autel.protocol.GimbalMessage.GimbalAngleSpeedOrBuilder
        public float getPitchSpeed() {
            return this.pitchSpeed_;
        }

        @Override // autel.protocol.GimbalMessage.GimbalAngleSpeedOrBuilder
        public float getRollSpeed() {
            return this.rollSpeed_;
        }

        @Override // autel.protocol.GimbalMessage.GimbalAngleSpeedOrBuilder
        public float getYawSpeed() {
            return this.yawSpeed_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            if (Float.floatToRawIntBits(this.pitchSpeed_) != 0) {
                codedOutputStream.writeFloat(1, this.pitchSpeed_);
            }
            if (Float.floatToRawIntBits(this.rollSpeed_) != 0) {
                codedOutputStream.writeFloat(2, this.rollSpeed_);
            }
            if (Float.floatToRawIntBits(this.yawSpeed_) != 0) {
                codedOutputStream.writeFloat(3, this.yawSpeed_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeFloatSize = 0;
            if (Float.floatToRawIntBits(this.pitchSpeed_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(1, this.pitchSpeed_) + 0;
            }
            if (Float.floatToRawIntBits(this.rollSpeed_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(2, this.rollSpeed_) + iComputeFloatSize;
            }
            if (Float.floatToRawIntBits(this.yawSpeed_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(3, this.yawSpeed_) + iComputeFloatSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeFloatSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GimbalAngleSpeed)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            GimbalAngleSpeed gimbalAngleSpeed = (GimbalAngleSpeed) obj;
            return Float.floatToIntBits(getPitchSpeed()) == Float.floatToIntBits(gimbalAngleSpeed.getPitchSpeed()) && Float.floatToIntBits(getRollSpeed()) == Float.floatToIntBits(gimbalAngleSpeed.getRollSpeed()) && Float.floatToIntBits(getYawSpeed()) == Float.floatToIntBits(gimbalAngleSpeed.getYawSpeed()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) gimbalAngleSpeed).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Float.floatToIntBits(getYawSpeed()) + ((((Float.floatToIntBits(getRollSpeed()) + ((((Float.floatToIntBits(getPitchSpeed()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6125newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6124toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6121newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<GimbalAngleSpeed> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public GimbalAngleSpeed m6127getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$GimbalAngleSpeedOrBuilder.class */
    public interface GimbalAngleSpeedOrBuilder extends MessageOrBuilder {
        float getPitchSpeed();

        float getRollSpeed();

        float getYawSpeed();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$GimbalAttitude.class */
    public static final class GimbalAttitude extends GeneratedMessageV3 implements GimbalAttitudeOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PITCH_FIELD_NUMBER = 1;
        public static final int ROLL_FIELD_NUMBER = 2;
        public static final int YAW_FIELD_NUMBER = 3;
        private static final GimbalAttitude DEFAULT_INSTANCE = new GimbalAttitude();
        private static final Parser<GimbalAttitude> PARSER = new AbstractParser<GimbalAttitude>() { // from class: autel.protocol.GimbalMessage.GimbalAttitude.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public GimbalAttitude m6175parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new GimbalAttitude(codedInputStream, extensionRegistryLite);
            }
        };
        private float pitch_;
        private float roll_;
        private float yaw_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$GimbalAttitude$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GimbalAttitudeOrBuilder {
            private float pitch_;
            private float roll_;
            private float yaw_;

            public static final Descriptors.Descriptor getDescriptor() {
                return GimbalMessage.internal_static_autel_protocol_GimbalAttitude_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return GimbalMessage.internal_static_autel_protocol_GimbalAttitude_fieldAccessorTable.ensureFieldAccessorsInitialized(GimbalAttitude.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6208clear() {
                super.clear();
                this.pitch_ = 0.0f;
                this.roll_ = 0.0f;
                this.yaw_ = 0.0f;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return GimbalMessage.internal_static_autel_protocol_GimbalAttitude_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GimbalAttitude m6210getDefaultInstanceForType() {
                return GimbalAttitude.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GimbalAttitude m6207build() throws UninitializedMessageException {
                GimbalAttitude gimbalAttitudeM6206buildPartial = m6206buildPartial();
                if (gimbalAttitudeM6206buildPartial.isInitialized()) {
                    return gimbalAttitudeM6206buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(gimbalAttitudeM6206buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GimbalAttitude m6206buildPartial() {
                GimbalAttitude gimbalAttitude = new GimbalAttitude(this);
                gimbalAttitude.pitch_ = this.pitch_;
                gimbalAttitude.roll_ = this.roll_;
                gimbalAttitude.yaw_ = this.yaw_;
                onBuilt();
                return gimbalAttitude;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6213clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6197setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6196clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6195clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6194setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6193addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6202mergeFrom(Message message) {
                if (message instanceof GimbalAttitude) {
                    return mergeFrom((GimbalAttitude) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(GimbalAttitude gimbalAttitude) {
                if (gimbalAttitude == GimbalAttitude.getDefaultInstance()) {
                    return this;
                }
                if (gimbalAttitude.getPitch() != 0.0f) {
                    setPitch(gimbalAttitude.getPitch());
                }
                if (gimbalAttitude.getRoll() != 0.0f) {
                    setRoll(gimbalAttitude.getRoll());
                }
                if (gimbalAttitude.getYaw() != 0.0f) {
                    setYaw(gimbalAttitude.getYaw());
                }
                m6191mergeUnknownFields(((GeneratedMessageV3) gimbalAttitude).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6211mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                GimbalAttitude gimbalAttitude = null;
                try {
                    try {
                        gimbalAttitude = (GimbalAttitude) GimbalAttitude.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw gimbalAttitude.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((GimbalAttitude) null);
                    }
                }
            }

            @Override // autel.protocol.GimbalMessage.GimbalAttitudeOrBuilder
            public float getPitch() {
                return this.pitch_;
            }

            public Builder setPitch(float f) {
                this.pitch_ = f;
                onChanged();
                return this;
            }

            public Builder clearPitch() {
                this.pitch_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.GimbalAttitudeOrBuilder
            public float getRoll() {
                return this.roll_;
            }

            public Builder setRoll(float f) {
                this.roll_ = f;
                onChanged();
                return this;
            }

            public Builder clearRoll() {
                this.roll_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.GimbalAttitudeOrBuilder
            public float getYaw() {
                return this.yaw_;
            }

            public Builder setYaw(float f) {
                this.yaw_ = f;
                onChanged();
                return this;
            }

            public Builder clearYaw() {
                this.yaw_ = 0.0f;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6192setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6191mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private GimbalAttitude(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private GimbalAttitude() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private GimbalAttitude(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 13) {
                                    this.pitch_ = codedInputStream.readFloat();
                                } else if (tag == 21) {
                                    this.roll_ = codedInputStream.readFloat();
                                } else if (tag == 29) {
                                    this.yaw_ = codedInputStream.readFloat();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return GimbalMessage.internal_static_autel_protocol_GimbalAttitude_descriptor;
        }

        public static GimbalAttitude parseFrom(ByteBuffer byteBuffer) {
            return (GimbalAttitude) PARSER.parseFrom(byteBuffer);
        }

        public static GimbalAttitude parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (GimbalAttitude) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static GimbalAttitude parseFrom(ByteString byteString) {
            return (GimbalAttitude) PARSER.parseFrom(byteString);
        }

        public static GimbalAttitude parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (GimbalAttitude) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static GimbalAttitude parseFrom(byte[] bArr) {
            return (GimbalAttitude) PARSER.parseFrom(bArr);
        }

        public static GimbalAttitude parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (GimbalAttitude) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static GimbalAttitude parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static GimbalAttitude parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GimbalAttitude parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GimbalAttitude parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GimbalAttitude parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static GimbalAttitude parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6171toBuilder();
        }

        public static Builder newBuilder(GimbalAttitude gimbalAttitude) {
            return DEFAULT_INSTANCE.m6171toBuilder().mergeFrom(gimbalAttitude);
        }

        public static GimbalAttitude getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GimbalAttitude> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new GimbalAttitude();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return GimbalMessage.internal_static_autel_protocol_GimbalAttitude_fieldAccessorTable.ensureFieldAccessorsInitialized(GimbalAttitude.class, Builder.class);
        }

        @Override // autel.protocol.GimbalMessage.GimbalAttitudeOrBuilder
        public float getPitch() {
            return this.pitch_;
        }

        @Override // autel.protocol.GimbalMessage.GimbalAttitudeOrBuilder
        public float getRoll() {
            return this.roll_;
        }

        @Override // autel.protocol.GimbalMessage.GimbalAttitudeOrBuilder
        public float getYaw() {
            return this.yaw_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            if (Float.floatToRawIntBits(this.pitch_) != 0) {
                codedOutputStream.writeFloat(1, this.pitch_);
            }
            if (Float.floatToRawIntBits(this.roll_) != 0) {
                codedOutputStream.writeFloat(2, this.roll_);
            }
            if (Float.floatToRawIntBits(this.yaw_) != 0) {
                codedOutputStream.writeFloat(3, this.yaw_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeFloatSize = 0;
            if (Float.floatToRawIntBits(this.pitch_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(1, this.pitch_) + 0;
            }
            if (Float.floatToRawIntBits(this.roll_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(2, this.roll_) + iComputeFloatSize;
            }
            if (Float.floatToRawIntBits(this.yaw_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(3, this.yaw_) + iComputeFloatSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeFloatSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GimbalAttitude)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            GimbalAttitude gimbalAttitude = (GimbalAttitude) obj;
            return Float.floatToIntBits(getPitch()) == Float.floatToIntBits(gimbalAttitude.getPitch()) && Float.floatToIntBits(getRoll()) == Float.floatToIntBits(gimbalAttitude.getRoll()) && Float.floatToIntBits(getYaw()) == Float.floatToIntBits(gimbalAttitude.getYaw()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) gimbalAttitude).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Float.floatToIntBits(getYaw()) + ((((Float.floatToIntBits(getRoll()) + ((((Float.floatToIntBits(getPitch()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6172newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6171toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6168newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<GimbalAttitude> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public GimbalAttitude m6174getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$GimbalAttitudeOrBuilder.class */
    public interface GimbalAttitudeOrBuilder extends MessageOrBuilder {
        float getPitch();

        float getRoll();

        float getYaw();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$GimbalWorkModeMsg.class */
    public static final class GimbalWorkModeMsg extends GeneratedMessageV3 implements GimbalWorkModeMsgOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MODE_FIELD_NUMBER = 1;
        private static final GimbalWorkModeMsg DEFAULT_INSTANCE = new GimbalWorkModeMsg();
        private static final Parser<GimbalWorkModeMsg> PARSER = new AbstractParser<GimbalWorkModeMsg>() { // from class: autel.protocol.GimbalMessage.GimbalWorkModeMsg.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public GimbalWorkModeMsg m6222parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new GimbalWorkModeMsg(codedInputStream, extensionRegistryLite);
            }
        };
        private int mode_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$GimbalWorkModeMsg$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GimbalWorkModeMsgOrBuilder {
            private int mode_;

            public static final Descriptors.Descriptor getDescriptor() {
                return GimbalMessage.internal_static_autel_protocol_GimbalWorkModeMsg_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return GimbalMessage.internal_static_autel_protocol_GimbalWorkModeMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(GimbalWorkModeMsg.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6255clear() {
                super.clear();
                this.mode_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return GimbalMessage.internal_static_autel_protocol_GimbalWorkModeMsg_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GimbalWorkModeMsg m6257getDefaultInstanceForType() {
                return GimbalWorkModeMsg.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GimbalWorkModeMsg m6254build() throws UninitializedMessageException {
                GimbalWorkModeMsg gimbalWorkModeMsgM6253buildPartial = m6253buildPartial();
                if (gimbalWorkModeMsgM6253buildPartial.isInitialized()) {
                    return gimbalWorkModeMsgM6253buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(gimbalWorkModeMsgM6253buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GimbalWorkModeMsg m6253buildPartial() {
                GimbalWorkModeMsg gimbalWorkModeMsg = new GimbalWorkModeMsg(this);
                gimbalWorkModeMsg.mode_ = this.mode_;
                onBuilt();
                return gimbalWorkModeMsg;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6260clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6244setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6243clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6242clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6241setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6240addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6249mergeFrom(Message message) {
                if (message instanceof GimbalWorkModeMsg) {
                    return mergeFrom((GimbalWorkModeMsg) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(GimbalWorkModeMsg gimbalWorkModeMsg) {
                if (gimbalWorkModeMsg == GimbalWorkModeMsg.getDefaultInstance()) {
                    return this;
                }
                if (gimbalWorkModeMsg.getMode() != 0) {
                    setMode(gimbalWorkModeMsg.getMode());
                }
                m6238mergeUnknownFields(((GeneratedMessageV3) gimbalWorkModeMsg).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6258mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                GimbalWorkModeMsg gimbalWorkModeMsg = null;
                try {
                    try {
                        gimbalWorkModeMsg = (GimbalWorkModeMsg) GimbalWorkModeMsg.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw gimbalWorkModeMsg.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((GimbalWorkModeMsg) null);
                    }
                }
            }

            @Override // autel.protocol.GimbalMessage.GimbalWorkModeMsgOrBuilder
            public int getMode() {
                return this.mode_;
            }

            public Builder setMode(int i) {
                this.mode_ = i;
                onChanged();
                return this;
            }

            public Builder clearMode() {
                this.mode_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6239setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6238mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private GimbalWorkModeMsg(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private GimbalWorkModeMsg() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private GimbalWorkModeMsg(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.mode_ = codedInputStream.readInt32();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                        } catch (InvalidProtocolBufferException e2) {
                            throw tag.setUnfinishedMessage(e2);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return GimbalMessage.internal_static_autel_protocol_GimbalWorkModeMsg_descriptor;
        }

        public static GimbalWorkModeMsg parseFrom(ByteBuffer byteBuffer) {
            return (GimbalWorkModeMsg) PARSER.parseFrom(byteBuffer);
        }

        public static GimbalWorkModeMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (GimbalWorkModeMsg) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static GimbalWorkModeMsg parseFrom(ByteString byteString) {
            return (GimbalWorkModeMsg) PARSER.parseFrom(byteString);
        }

        public static GimbalWorkModeMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (GimbalWorkModeMsg) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static GimbalWorkModeMsg parseFrom(byte[] bArr) {
            return (GimbalWorkModeMsg) PARSER.parseFrom(bArr);
        }

        public static GimbalWorkModeMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (GimbalWorkModeMsg) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static GimbalWorkModeMsg parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static GimbalWorkModeMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GimbalWorkModeMsg parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GimbalWorkModeMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static GimbalWorkModeMsg parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static GimbalWorkModeMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6218toBuilder();
        }

        public static Builder newBuilder(GimbalWorkModeMsg gimbalWorkModeMsg) {
            return DEFAULT_INSTANCE.m6218toBuilder().mergeFrom(gimbalWorkModeMsg);
        }

        public static GimbalWorkModeMsg getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GimbalWorkModeMsg> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new GimbalWorkModeMsg();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return GimbalMessage.internal_static_autel_protocol_GimbalWorkModeMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(GimbalWorkModeMsg.class, Builder.class);
        }

        @Override // autel.protocol.GimbalMessage.GimbalWorkModeMsgOrBuilder
        public int getMode() {
            return this.mode_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.mode_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.mode_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GimbalWorkModeMsg)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            GimbalWorkModeMsg gimbalWorkModeMsg = (GimbalWorkModeMsg) obj;
            return getMode() == gimbalWorkModeMsg.getMode() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) gimbalWorkModeMsg).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getMode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6219newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6218toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6215newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<GimbalWorkModeMsg> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public GimbalWorkModeMsg m6221getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$GimbalWorkModeMsgOrBuilder.class */
    public interface GimbalWorkModeMsgOrBuilder extends MessageOrBuilder {
        int getMode();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$RotateFourAxisParams.class */
    public static final class RotateFourAxisParams extends GeneratedMessageV3 implements RotateFourAxisParamsOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int ROTATESPEED_FIELD_NUMBER = 1;
        public static final int ROTATEDIRECTION_FIELD_NUMBER = 2;
        public static final int ROTATE_FIELD_NUMBER = 3;
        private static final RotateFourAxisParams DEFAULT_INSTANCE = new RotateFourAxisParams();
        private static final Parser<RotateFourAxisParams> PARSER = new AbstractParser<RotateFourAxisParams>() { // from class: autel.protocol.GimbalMessage.RotateFourAxisParams.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RotateFourAxisParams m6269parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RotateFourAxisParams(codedInputStream, extensionRegistryLite);
            }
        };
        private int rotateSpeed_;
        private int rotateDirection_;
        private int rotate_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$RotateFourAxisParams$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RotateFourAxisParamsOrBuilder {
            private int rotateSpeed_;
            private int rotateDirection_;
            private int rotate_;

            public static final Descriptors.Descriptor getDescriptor() {
                return GimbalMessage.internal_static_autel_protocol_RotateFourAxisParams_descriptor;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return GimbalMessage.internal_static_autel_protocol_RotateFourAxisParams_fieldAccessorTable.ensureFieldAccessorsInitialized(RotateFourAxisParams.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6302clear() {
                super.clear();
                this.rotateSpeed_ = 0;
                this.rotateDirection_ = 0;
                this.rotate_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return GimbalMessage.internal_static_autel_protocol_RotateFourAxisParams_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RotateFourAxisParams m6304getDefaultInstanceForType() {
                return RotateFourAxisParams.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RotateFourAxisParams m6301build() throws UninitializedMessageException {
                RotateFourAxisParams rotateFourAxisParamsM6300buildPartial = m6300buildPartial();
                if (rotateFourAxisParamsM6300buildPartial.isInitialized()) {
                    return rotateFourAxisParamsM6300buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rotateFourAxisParamsM6300buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RotateFourAxisParams m6300buildPartial() {
                RotateFourAxisParams rotateFourAxisParams = new RotateFourAxisParams(this);
                rotateFourAxisParams.rotateSpeed_ = this.rotateSpeed_;
                rotateFourAxisParams.rotateDirection_ = this.rotateDirection_;
                rotateFourAxisParams.rotate_ = this.rotate_;
                onBuilt();
                return rotateFourAxisParams;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6307clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6291setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6290clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6289clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6288setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6287addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6296mergeFrom(Message message) {
                if (message instanceof RotateFourAxisParams) {
                    return mergeFrom((RotateFourAxisParams) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RotateFourAxisParams rotateFourAxisParams) {
                if (rotateFourAxisParams == RotateFourAxisParams.getDefaultInstance()) {
                    return this;
                }
                if (rotateFourAxisParams.getRotateSpeed() != 0) {
                    setRotateSpeed(rotateFourAxisParams.getRotateSpeed());
                }
                if (rotateFourAxisParams.getRotateDirection() != 0) {
                    setRotateDirection(rotateFourAxisParams.getRotateDirection());
                }
                if (rotateFourAxisParams.getRotate() != 0) {
                    setRotate(rotateFourAxisParams.getRotate());
                }
                m6285mergeUnknownFields(((GeneratedMessageV3) rotateFourAxisParams).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6305mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RotateFourAxisParams rotateFourAxisParams = null;
                try {
                    try {
                        rotateFourAxisParams = (RotateFourAxisParams) RotateFourAxisParams.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rotateFourAxisParams.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RotateFourAxisParams) null);
                    }
                }
            }

            @Override // autel.protocol.GimbalMessage.RotateFourAxisParamsOrBuilder
            public int getRotateSpeed() {
                return this.rotateSpeed_;
            }

            public Builder setRotateSpeed(int i) {
                this.rotateSpeed_ = i;
                onChanged();
                return this;
            }

            public Builder clearRotateSpeed() {
                this.rotateSpeed_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.RotateFourAxisParamsOrBuilder
            public int getRotateDirection() {
                return this.rotateDirection_;
            }

            public Builder setRotateDirection(int i) {
                this.rotateDirection_ = i;
                onChanged();
                return this;
            }

            public Builder clearRotateDirection() {
                this.rotateDirection_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.GimbalMessage.RotateFourAxisParamsOrBuilder
            public int getRotate() {
                return this.rotate_;
            }

            public Builder setRotate(int i) {
                this.rotate_ = i;
                onChanged();
                return this;
            }

            public Builder clearRotate() {
                this.rotate_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6286setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6285mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RotateFourAxisParams(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RotateFourAxisParams() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RotateFourAxisParams(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z = false;
            while (true) {
                ?? tag = z;
                if (tag != 0) {
                    return;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.rotateSpeed_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.rotateDirection_ = codedInputStream.readInt32();
                                } else if (tag == 24) {
                                    this.rotate_ = codedInputStream.readInt32();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return GimbalMessage.internal_static_autel_protocol_RotateFourAxisParams_descriptor;
        }

        public static RotateFourAxisParams parseFrom(ByteBuffer byteBuffer) {
            return (RotateFourAxisParams) PARSER.parseFrom(byteBuffer);
        }

        public static RotateFourAxisParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RotateFourAxisParams) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RotateFourAxisParams parseFrom(ByteString byteString) {
            return (RotateFourAxisParams) PARSER.parseFrom(byteString);
        }

        public static RotateFourAxisParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RotateFourAxisParams) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RotateFourAxisParams parseFrom(byte[] bArr) {
            return (RotateFourAxisParams) PARSER.parseFrom(bArr);
        }

        public static RotateFourAxisParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RotateFourAxisParams) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RotateFourAxisParams parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RotateFourAxisParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RotateFourAxisParams parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RotateFourAxisParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RotateFourAxisParams parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RotateFourAxisParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6265toBuilder();
        }

        public static Builder newBuilder(RotateFourAxisParams rotateFourAxisParams) {
            return DEFAULT_INSTANCE.m6265toBuilder().mergeFrom(rotateFourAxisParams);
        }

        public static RotateFourAxisParams getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RotateFourAxisParams> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RotateFourAxisParams();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return GimbalMessage.internal_static_autel_protocol_RotateFourAxisParams_fieldAccessorTable.ensureFieldAccessorsInitialized(RotateFourAxisParams.class, Builder.class);
        }

        @Override // autel.protocol.GimbalMessage.RotateFourAxisParamsOrBuilder
        public int getRotateSpeed() {
            return this.rotateSpeed_;
        }

        @Override // autel.protocol.GimbalMessage.RotateFourAxisParamsOrBuilder
        public int getRotateDirection() {
            return this.rotateDirection_;
        }

        @Override // autel.protocol.GimbalMessage.RotateFourAxisParamsOrBuilder
        public int getRotate() {
            return this.rotate_;
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) {
            int i = this.rotateSpeed_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.rotateDirection_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.rotate_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.rotateSpeed_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.rotateDirection_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.rotate_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RotateFourAxisParams)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RotateFourAxisParams rotateFourAxisParams = (RotateFourAxisParams) obj;
            return getRotateSpeed() == rotateFourAxisParams.getRotateSpeed() && getRotateDirection() == rotateFourAxisParams.getRotateDirection() && getRotate() == rotateFourAxisParams.getRotate() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rotateFourAxisParams).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getRotate() + ((((getRotateDirection() + ((((getRotateSpeed() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6266newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6265toBuilder() {
            Builder builderMergeFrom;
            if (this == DEFAULT_INSTANCE) {
                builderMergeFrom = builder;
                Builder builder = new Builder();
            } else {
                builderMergeFrom = new Builder().mergeFrom(this);
            }
            return builderMergeFrom;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m6262newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RotateFourAxisParams> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RotateFourAxisParams m6268getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/GimbalMessage$RotateFourAxisParamsOrBuilder.class */
    public interface RotateFourAxisParamsOrBuilder extends MessageOrBuilder {
        int getRotateSpeed();

        int getRotateDirection();

        int getRotate();
    }

    private GimbalMessage() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_autel_protocol_GimbalAttitude_descriptor = descriptor2;
        internal_static_autel_protocol_GimbalAttitude_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Pitch", "Roll", "Yaw"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_GimbalAngleSpeed_descriptor = descriptor3;
        internal_static_autel_protocol_GimbalAngleSpeed_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"PitchSpeed", "RollSpeed", "YawSpeed"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_DroneGimbalState_descriptor = descriptor4;
        internal_static_autel_protocol_DroneGimbalState_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"IsAttitudeValid", "WorkMode", "IsCalibrating", "MotorStatus", "IsRollReachMax", "IsOverheat", "IsIMUNeedCalibrate", "RotateAngle", "RotateAngleRange", "IsHardwareFail", "IsSleepForNoAttitude", "IsSleepForRollReachMax", "GimbalCalibrateStatus", "GimbalCalibratePercent"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_RotateFourAxisParams_descriptor = descriptor5;
        internal_static_autel_protocol_RotateFourAxisParams_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"RotateSpeed", "RotateDirection", "Rotate"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_autel_protocol_GimbalWorkModeMsg_descriptor = descriptor6;
        internal_static_autel_protocol_GimbalWorkModeMsg_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Mode"});
        GimbalDefine.getDescriptor();
    }
}
