package autel.protocol;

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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass.class */
public final class CalibrationCommandOuterClass {
    private static final Descriptors.Descriptor internal_static_autel_protocol_CalibrationCommand_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_CalibrationCommand_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_CalibrationEventNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_CalibrationEventNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_CalibrationScheduleNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_CalibrationScheduleNtfy_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0018CalibrationCommand.proto\u0012\u000eautel.protocol\"/\n\u0012CalibrationCommand\u0012\f\n\u0004type\u0018\u0001 \u0001(\r\u0012\u000b\n\u0003cmd\u0018\u0002 \u0001(\r\"K\n\u0014CalibrationEventNtfy\u0012\u0018\n\u0010calibration_type\u0018\u0001 \u0001(\r\u0012\u0019\n\u0011calibration_event\u0018\u0002 \u0001(\r\"j\n\u0017CalibrationScheduleNtfy\u0012\u0018\n\u0010calibration_step\u0018\u0001 \u0001(\r\u0012\u001b\n\u0013calibration_percent\u0018\u0002 \u0001(\r\u0012\u0018\n\u0010calibration_type\u0018\u0003 \u0001(\r*ù\u0001\n\u0018COMPASS_CALIBRATION_STEP\u0012\u001d\n\u0019COMPASS_CALIBRATION_STEP0\u0010��\u0012\u001d\n\u0019COMPASS_CALIBRATION_STEP1\u0010\u0001\u0012\u001f\n\u001bCOMPASS_CALIBRATION_ROTATE1\u0010\u0002\u0012\u001d\n\u0019COMPASS_CALIBRATION_STEP2\u0010\u0003\u0012\u001f\n\u001bCOMPASS_CALIBRATION_ROTATE2\u0010\u0004\u0012\u001d\n\u0019COMPASS_CALIBRATION_STEP3\u0010\u0005\u0012\u001f\n\u001bCOMPASS_CALIBRATION_ROTATE3\u0010\u0006*Û\u0001\n\u0015IMU_CALIBRATOION_STEP\u0012\u001a\n\u0016IMU_CALIBRATOION_STEP0\u0010��\u0012\u001a\n\u0016IMU_CALIBRATOION_STEP1\u0010\u0001\u0012\u001a\n\u0016IMU_CALIBRATOION_STEP2\u0010\u0002\u0012\u001a\n\u0016IMU_CALIBRATOION_STEP3\u0010\u0003\u0012\u001a\n\u0016IMU_CALIBRATOION_STEP4\u0010\u0004\u0012\u001a\n\u0016IMU_CALIBRATOION_STEP5\u0010\u0005\u0012\u001a\n\u0016IMU_CALIBRATOION_STEP6\u0010\u0006*\u0096\u0001\n\u0010CALIBRATION_TYPE\u0012\u001e\n\u001aCALIBRATION_WARNING_UNKNOW\u0010��\u0012\u001b\n\u0017CALIBRATION_WARNING_IMU\u0010\u0001\u0012\u001f\n\u001bCALIBRATION_WARNING_COMPASS\u0010\u0002\u0012$\n CALIBRATION_WARNING_GIMBAL_ANGLE\u0010\u0003*\u0084\u0004\n\u0011CALIBRATION_EVENT\u0012\u001c\n\u0018CALIBRATION_EVENT_UNKNOW\u0010��\u0012\u001b\n\u0017CALIBRATION_EVENT_START\u0010\u0001\u0012\u001d\n\u0019CALIBRATION_EVENT_SUCCESS\u0010\u0002\u0012&\n\"CALIBRATION_EVENT_SAVE_DATA_FAILED\u0010\u0003\u0012#\n\u001fCALIBRATION_EVENT_INVALID_LEANS\u0010\u0004\u0012#\n\u001fCALIBRATION_EVENT_INVALID_SHAKE\u0010\u0005\u0012+\n'CALIBRATION_EVENT_INVALID_MOTOR_WORKING\u0010\u0006\u0012\u001d\n\u0019CALIBRATION_EVENT_TIMEOUT\u0010\u0007\u0012\u001b\n\u0017CALIBRATION_EVENT_NOGPS\u0010\b\u0012%\n!CALIBRATION_EVENT_WRONG_DIRECTION\u0010\t\u0012\u001a\n\u0016CALIBRATION_EVENT_FAIL\u0010\n\u0012\"\n\u001eCALIBRATION_EVENT_CALCULATEING\u0010\u000b\u0012*\n&CALIBRATION_EVENT_RESERVE_COMPASS_FAIL\u0010\f\u0012'\n#CALIBRATION_EVENT_MAIN_COMPASS_FAIL\u0010\rb\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CALIBRATION_EVENT.class */
    public enum CALIBRATION_EVENT implements ProtocolMessageEnum {
        CALIBRATION_EVENT_UNKNOW(0),
        CALIBRATION_EVENT_START(1),
        CALIBRATION_EVENT_SUCCESS(2),
        CALIBRATION_EVENT_SAVE_DATA_FAILED(3),
        CALIBRATION_EVENT_INVALID_LEANS(4),
        CALIBRATION_EVENT_INVALID_SHAKE(5),
        CALIBRATION_EVENT_INVALID_MOTOR_WORKING(6),
        CALIBRATION_EVENT_TIMEOUT(7),
        CALIBRATION_EVENT_NOGPS(8),
        CALIBRATION_EVENT_WRONG_DIRECTION(9),
        CALIBRATION_EVENT_FAIL(10),
        CALIBRATION_EVENT_CALCULATEING(11),
        CALIBRATION_EVENT_RESERVE_COMPASS_FAIL(12),
        CALIBRATION_EVENT_MAIN_COMPASS_FAIL(13),
        UNRECOGNIZED(-1);

        public static final int CALIBRATION_EVENT_UNKNOW_VALUE = 0;
        public static final int CALIBRATION_EVENT_START_VALUE = 1;
        public static final int CALIBRATION_EVENT_SUCCESS_VALUE = 2;
        public static final int CALIBRATION_EVENT_SAVE_DATA_FAILED_VALUE = 3;
        public static final int CALIBRATION_EVENT_INVALID_LEANS_VALUE = 4;
        public static final int CALIBRATION_EVENT_INVALID_SHAKE_VALUE = 5;
        public static final int CALIBRATION_EVENT_INVALID_MOTOR_WORKING_VALUE = 6;
        public static final int CALIBRATION_EVENT_TIMEOUT_VALUE = 7;
        public static final int CALIBRATION_EVENT_NOGPS_VALUE = 8;
        public static final int CALIBRATION_EVENT_WRONG_DIRECTION_VALUE = 9;
        public static final int CALIBRATION_EVENT_FAIL_VALUE = 10;
        public static final int CALIBRATION_EVENT_CALCULATEING_VALUE = 11;
        public static final int CALIBRATION_EVENT_RESERVE_COMPASS_FAIL_VALUE = 12;
        public static final int CALIBRATION_EVENT_MAIN_COMPASS_FAIL_VALUE = 13;
        private static final Internal.EnumLiteMap<CALIBRATION_EVENT> internalValueMap = new Internal.EnumLiteMap<CALIBRATION_EVENT>() { // from class: autel.protocol.CalibrationCommandOuterClass.CALIBRATION_EVENT.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CALIBRATION_EVENT m1016findValueByNumber(int i) {
                return CALIBRATION_EVENT.forNumber(i);
            }
        };
        private static final CALIBRATION_EVENT[] VALUES = values();
        private final int value;

        @Deprecated
        public static CALIBRATION_EVENT valueOf(int i) {
            return forNumber(i);
        }

        public static CALIBRATION_EVENT forNumber(int i) {
            switch (i) {
                case 0:
                    return CALIBRATION_EVENT_UNKNOW;
                case 1:
                    return CALIBRATION_EVENT_START;
                case 2:
                    return CALIBRATION_EVENT_SUCCESS;
                case 3:
                    return CALIBRATION_EVENT_SAVE_DATA_FAILED;
                case 4:
                    return CALIBRATION_EVENT_INVALID_LEANS;
                case 5:
                    return CALIBRATION_EVENT_INVALID_SHAKE;
                case 6:
                    return CALIBRATION_EVENT_INVALID_MOTOR_WORKING;
                case 7:
                    return CALIBRATION_EVENT_TIMEOUT;
                case 8:
                    return CALIBRATION_EVENT_NOGPS;
                case 9:
                    return CALIBRATION_EVENT_WRONG_DIRECTION;
                case 10:
                    return CALIBRATION_EVENT_FAIL;
                case 11:
                    return CALIBRATION_EVENT_CALCULATEING;
                case 12:
                    return CALIBRATION_EVENT_RESERVE_COMPASS_FAIL;
                case 13:
                    return CALIBRATION_EVENT_MAIN_COMPASS_FAIL;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CALIBRATION_EVENT> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) CalibrationCommandOuterClass.getDescriptor().getEnumTypes().get(3);
        }

        public static CALIBRATION_EVENT valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CALIBRATION_EVENT(int i) {
            this.value = i;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CALIBRATION_TYPE.class */
    public enum CALIBRATION_TYPE implements ProtocolMessageEnum {
        CALIBRATION_WARNING_UNKNOW(0),
        CALIBRATION_WARNING_IMU(1),
        CALIBRATION_WARNING_COMPASS(2),
        CALIBRATION_WARNING_GIMBAL_ANGLE(3),
        UNRECOGNIZED(-1);

        public static final int CALIBRATION_WARNING_UNKNOW_VALUE = 0;
        public static final int CALIBRATION_WARNING_IMU_VALUE = 1;
        public static final int CALIBRATION_WARNING_COMPASS_VALUE = 2;
        public static final int CALIBRATION_WARNING_GIMBAL_ANGLE_VALUE = 3;
        private static final Internal.EnumLiteMap<CALIBRATION_TYPE> internalValueMap = new Internal.EnumLiteMap<CALIBRATION_TYPE>() { // from class: autel.protocol.CalibrationCommandOuterClass.CALIBRATION_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CALIBRATION_TYPE m1018findValueByNumber(int i) {
                return CALIBRATION_TYPE.forNumber(i);
            }
        };
        private static final CALIBRATION_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static CALIBRATION_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static CALIBRATION_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return CALIBRATION_WARNING_UNKNOW;
                case 1:
                    return CALIBRATION_WARNING_IMU;
                case 2:
                    return CALIBRATION_WARNING_COMPASS;
                case 3:
                    return CALIBRATION_WARNING_GIMBAL_ANGLE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<CALIBRATION_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) CalibrationCommandOuterClass.getDescriptor().getEnumTypes().get(2);
        }

        public static CALIBRATION_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        CALIBRATION_TYPE(int i) {
            this.value = i;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$COMPASS_CALIBRATION_STEP.class */
    public enum COMPASS_CALIBRATION_STEP implements ProtocolMessageEnum {
        COMPASS_CALIBRATION_STEP0(0),
        COMPASS_CALIBRATION_STEP1(1),
        COMPASS_CALIBRATION_ROTATE1(2),
        COMPASS_CALIBRATION_STEP2(3),
        COMPASS_CALIBRATION_ROTATE2(4),
        COMPASS_CALIBRATION_STEP3(5),
        COMPASS_CALIBRATION_ROTATE3(6),
        UNRECOGNIZED(-1);

        public static final int COMPASS_CALIBRATION_STEP0_VALUE = 0;
        public static final int COMPASS_CALIBRATION_STEP1_VALUE = 1;
        public static final int COMPASS_CALIBRATION_ROTATE1_VALUE = 2;
        public static final int COMPASS_CALIBRATION_STEP2_VALUE = 3;
        public static final int COMPASS_CALIBRATION_ROTATE2_VALUE = 4;
        public static final int COMPASS_CALIBRATION_STEP3_VALUE = 5;
        public static final int COMPASS_CALIBRATION_ROTATE3_VALUE = 6;
        private static final Internal.EnumLiteMap<COMPASS_CALIBRATION_STEP> internalValueMap = new Internal.EnumLiteMap<COMPASS_CALIBRATION_STEP>() { // from class: autel.protocol.CalibrationCommandOuterClass.COMPASS_CALIBRATION_STEP.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public COMPASS_CALIBRATION_STEP m1020findValueByNumber(int i) {
                return COMPASS_CALIBRATION_STEP.forNumber(i);
            }
        };
        private static final COMPASS_CALIBRATION_STEP[] VALUES = values();
        private final int value;

        @Deprecated
        public static COMPASS_CALIBRATION_STEP valueOf(int i) {
            return forNumber(i);
        }

        public static COMPASS_CALIBRATION_STEP forNumber(int i) {
            switch (i) {
                case 0:
                    return COMPASS_CALIBRATION_STEP0;
                case 1:
                    return COMPASS_CALIBRATION_STEP1;
                case 2:
                    return COMPASS_CALIBRATION_ROTATE1;
                case 3:
                    return COMPASS_CALIBRATION_STEP2;
                case 4:
                    return COMPASS_CALIBRATION_ROTATE2;
                case 5:
                    return COMPASS_CALIBRATION_STEP3;
                case 6:
                    return COMPASS_CALIBRATION_ROTATE3;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<COMPASS_CALIBRATION_STEP> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) CalibrationCommandOuterClass.getDescriptor().getEnumTypes().get(0);
        }

        public static COMPASS_CALIBRATION_STEP valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        COMPASS_CALIBRATION_STEP(int i) {
            this.value = i;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CalibrationCommand.class */
    public static final class CalibrationCommand extends GeneratedMessageV3 implements CalibrationCommandOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int CMD_FIELD_NUMBER = 2;
        private static final CalibrationCommand DEFAULT_INSTANCE = new CalibrationCommand();
        private static final Parser<CalibrationCommand> PARSER = new AbstractParser<CalibrationCommand>() { // from class: autel.protocol.CalibrationCommandOuterClass.CalibrationCommand.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public CalibrationCommand m1029parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new CalibrationCommand(codedInputStream, extensionRegistryLite);
            }
        };
        private int type_;
        private int cmd_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CalibrationCommand$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CalibrationCommandOrBuilder {
            private int type_;
            private int cmd_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationCommand_descriptor;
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
                return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationCommand_fieldAccessorTable.ensureFieldAccessorsInitialized(CalibrationCommand.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1062clear() {
                super.clear();
                this.type_ = 0;
                this.cmd_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationCommand_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CalibrationCommand m1064getDefaultInstanceForType() {
                return CalibrationCommand.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CalibrationCommand m1061build() throws UninitializedMessageException {
                CalibrationCommand calibrationCommandM1060buildPartial = m1060buildPartial();
                if (calibrationCommandM1060buildPartial.isInitialized()) {
                    return calibrationCommandM1060buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(calibrationCommandM1060buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CalibrationCommand m1060buildPartial() {
                CalibrationCommand calibrationCommand = new CalibrationCommand(this);
                calibrationCommand.type_ = this.type_;
                calibrationCommand.cmd_ = this.cmd_;
                onBuilt();
                return calibrationCommand;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1067clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1051setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1050clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1049clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1048setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1047addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1056mergeFrom(Message message) {
                if (message instanceof CalibrationCommand) {
                    return mergeFrom((CalibrationCommand) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(CalibrationCommand calibrationCommand) {
                if (calibrationCommand == CalibrationCommand.getDefaultInstance()) {
                    return this;
                }
                if (calibrationCommand.getType() != 0) {
                    setType(calibrationCommand.getType());
                }
                if (calibrationCommand.getCmd() != 0) {
                    setCmd(calibrationCommand.getCmd());
                }
                m1045mergeUnknownFields(((GeneratedMessageV3) calibrationCommand).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1065mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                CalibrationCommand calibrationCommand = null;
                try {
                    try {
                        calibrationCommand = (CalibrationCommand) CalibrationCommand.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw calibrationCommand.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((CalibrationCommand) null);
                    }
                }
            }

            @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationCommandOrBuilder
            public int getType() {
                return this.type_;
            }

            public Builder setType(int i) {
                this.type_ = i;
                onChanged();
                return this;
            }

            public Builder clearType() {
                this.type_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationCommandOrBuilder
            public int getCmd() {
                return this.cmd_;
            }

            public Builder setCmd(int i) {
                this.cmd_ = i;
                onChanged();
                return this;
            }

            public Builder clearCmd() {
                this.cmd_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m1046setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m1045mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private CalibrationCommand(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private CalibrationCommand() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private CalibrationCommand(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.type_ = codedInputStream.readUInt32();
                                } else if (tag == 16) {
                                    this.cmd_ = codedInputStream.readUInt32();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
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
            return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationCommand_descriptor;
        }

        public static CalibrationCommand parseFrom(ByteBuffer byteBuffer) {
            return (CalibrationCommand) PARSER.parseFrom(byteBuffer);
        }

        public static CalibrationCommand parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (CalibrationCommand) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static CalibrationCommand parseFrom(ByteString byteString) {
            return (CalibrationCommand) PARSER.parseFrom(byteString);
        }

        public static CalibrationCommand parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (CalibrationCommand) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CalibrationCommand parseFrom(byte[] bArr) {
            return (CalibrationCommand) PARSER.parseFrom(bArr);
        }

        public static CalibrationCommand parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (CalibrationCommand) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static CalibrationCommand parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CalibrationCommand parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CalibrationCommand parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CalibrationCommand parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CalibrationCommand parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CalibrationCommand parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m1025toBuilder();
        }

        public static Builder newBuilder(CalibrationCommand calibrationCommand) {
            return DEFAULT_INSTANCE.m1025toBuilder().mergeFrom(calibrationCommand);
        }

        public static CalibrationCommand getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CalibrationCommand> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new CalibrationCommand();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationCommand_fieldAccessorTable.ensureFieldAccessorsInitialized(CalibrationCommand.class, Builder.class);
        }

        @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationCommandOrBuilder
        public int getType() {
            return this.type_;
        }

        @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationCommandOrBuilder
        public int getCmd() {
            return this.cmd_;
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
            int i = this.type_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.cmd_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            int i2 = this.type_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.cmd_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i3) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CalibrationCommand)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            CalibrationCommand calibrationCommand = (CalibrationCommand) obj;
            return getType() == calibrationCommand.getType() && getCmd() == calibrationCommand.getCmd() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) calibrationCommand).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getCmd() + ((((getType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m1026newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m1025toBuilder() {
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
        public Builder m1022newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<CalibrationCommand> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public CalibrationCommand m1028getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CalibrationCommandOrBuilder.class */
    public interface CalibrationCommandOrBuilder extends MessageOrBuilder {
        int getType();

        int getCmd();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CalibrationEventNtfy.class */
    public static final class CalibrationEventNtfy extends GeneratedMessageV3 implements CalibrationEventNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int CALIBRATION_TYPE_FIELD_NUMBER = 1;
        public static final int CALIBRATION_EVENT_FIELD_NUMBER = 2;
        private static final CalibrationEventNtfy DEFAULT_INSTANCE = new CalibrationEventNtfy();
        private static final Parser<CalibrationEventNtfy> PARSER = new AbstractParser<CalibrationEventNtfy>() { // from class: autel.protocol.CalibrationCommandOuterClass.CalibrationEventNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public CalibrationEventNtfy m1076parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new CalibrationEventNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int calibrationType_;
        private int calibrationEvent_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CalibrationEventNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CalibrationEventNtfyOrBuilder {
            private int calibrationType_;
            private int calibrationEvent_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationEventNtfy_descriptor;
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
                return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationEventNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(CalibrationEventNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1109clear() {
                super.clear();
                this.calibrationType_ = 0;
                this.calibrationEvent_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationEventNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CalibrationEventNtfy m1111getDefaultInstanceForType() {
                return CalibrationEventNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CalibrationEventNtfy m1108build() throws UninitializedMessageException {
                CalibrationEventNtfy calibrationEventNtfyM1107buildPartial = m1107buildPartial();
                if (calibrationEventNtfyM1107buildPartial.isInitialized()) {
                    return calibrationEventNtfyM1107buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(calibrationEventNtfyM1107buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CalibrationEventNtfy m1107buildPartial() {
                CalibrationEventNtfy calibrationEventNtfy = new CalibrationEventNtfy(this);
                calibrationEventNtfy.calibrationType_ = this.calibrationType_;
                calibrationEventNtfy.calibrationEvent_ = this.calibrationEvent_;
                onBuilt();
                return calibrationEventNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1114clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1098setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1097clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1096clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1095setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1094addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1103mergeFrom(Message message) {
                if (message instanceof CalibrationEventNtfy) {
                    return mergeFrom((CalibrationEventNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(CalibrationEventNtfy calibrationEventNtfy) {
                if (calibrationEventNtfy == CalibrationEventNtfy.getDefaultInstance()) {
                    return this;
                }
                if (calibrationEventNtfy.getCalibrationType() != 0) {
                    setCalibrationType(calibrationEventNtfy.getCalibrationType());
                }
                if (calibrationEventNtfy.getCalibrationEvent() != 0) {
                    setCalibrationEvent(calibrationEventNtfy.getCalibrationEvent());
                }
                m1092mergeUnknownFields(((GeneratedMessageV3) calibrationEventNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1112mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                CalibrationEventNtfy calibrationEventNtfy = null;
                try {
                    try {
                        calibrationEventNtfy = (CalibrationEventNtfy) CalibrationEventNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw calibrationEventNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((CalibrationEventNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationEventNtfyOrBuilder
            public int getCalibrationType() {
                return this.calibrationType_;
            }

            public Builder setCalibrationType(int i) {
                this.calibrationType_ = i;
                onChanged();
                return this;
            }

            public Builder clearCalibrationType() {
                this.calibrationType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationEventNtfyOrBuilder
            public int getCalibrationEvent() {
                return this.calibrationEvent_;
            }

            public Builder setCalibrationEvent(int i) {
                this.calibrationEvent_ = i;
                onChanged();
                return this;
            }

            public Builder clearCalibrationEvent() {
                this.calibrationEvent_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m1093setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m1092mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private CalibrationEventNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private CalibrationEventNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private CalibrationEventNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.calibrationType_ = codedInputStream.readUInt32();
                                } else if (tag == 16) {
                                    this.calibrationEvent_ = codedInputStream.readUInt32();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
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
            return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationEventNtfy_descriptor;
        }

        public static CalibrationEventNtfy parseFrom(ByteBuffer byteBuffer) {
            return (CalibrationEventNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static CalibrationEventNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (CalibrationEventNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static CalibrationEventNtfy parseFrom(ByteString byteString) {
            return (CalibrationEventNtfy) PARSER.parseFrom(byteString);
        }

        public static CalibrationEventNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (CalibrationEventNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CalibrationEventNtfy parseFrom(byte[] bArr) {
            return (CalibrationEventNtfy) PARSER.parseFrom(bArr);
        }

        public static CalibrationEventNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (CalibrationEventNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static CalibrationEventNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CalibrationEventNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CalibrationEventNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CalibrationEventNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CalibrationEventNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CalibrationEventNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m1072toBuilder();
        }

        public static Builder newBuilder(CalibrationEventNtfy calibrationEventNtfy) {
            return DEFAULT_INSTANCE.m1072toBuilder().mergeFrom(calibrationEventNtfy);
        }

        public static CalibrationEventNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CalibrationEventNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new CalibrationEventNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationEventNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(CalibrationEventNtfy.class, Builder.class);
        }

        @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationEventNtfyOrBuilder
        public int getCalibrationType() {
            return this.calibrationType_;
        }

        @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationEventNtfyOrBuilder
        public int getCalibrationEvent() {
            return this.calibrationEvent_;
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
            int i = this.calibrationType_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.calibrationEvent_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            int i2 = this.calibrationType_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.calibrationEvent_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i3) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CalibrationEventNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            CalibrationEventNtfy calibrationEventNtfy = (CalibrationEventNtfy) obj;
            return getCalibrationType() == calibrationEventNtfy.getCalibrationType() && getCalibrationEvent() == calibrationEventNtfy.getCalibrationEvent() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) calibrationEventNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getCalibrationEvent() + ((((getCalibrationType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m1073newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m1072toBuilder() {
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
        public Builder m1069newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<CalibrationEventNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public CalibrationEventNtfy m1075getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CalibrationEventNtfyOrBuilder.class */
    public interface CalibrationEventNtfyOrBuilder extends MessageOrBuilder {
        int getCalibrationType();

        int getCalibrationEvent();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CalibrationScheduleNtfy.class */
    public static final class CalibrationScheduleNtfy extends GeneratedMessageV3 implements CalibrationScheduleNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int CALIBRATION_STEP_FIELD_NUMBER = 1;
        public static final int CALIBRATION_PERCENT_FIELD_NUMBER = 2;
        public static final int CALIBRATION_TYPE_FIELD_NUMBER = 3;
        private static final CalibrationScheduleNtfy DEFAULT_INSTANCE = new CalibrationScheduleNtfy();
        private static final Parser<CalibrationScheduleNtfy> PARSER = new AbstractParser<CalibrationScheduleNtfy>() { // from class: autel.protocol.CalibrationCommandOuterClass.CalibrationScheduleNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public CalibrationScheduleNtfy m1123parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new CalibrationScheduleNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int calibrationStep_;
        private int calibrationPercent_;
        private int calibrationType_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CalibrationScheduleNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CalibrationScheduleNtfyOrBuilder {
            private int calibrationStep_;
            private int calibrationPercent_;
            private int calibrationType_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationScheduleNtfy_descriptor;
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
                return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationScheduleNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(CalibrationScheduleNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1156clear() {
                super.clear();
                this.calibrationStep_ = 0;
                this.calibrationPercent_ = 0;
                this.calibrationType_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationScheduleNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CalibrationScheduleNtfy m1158getDefaultInstanceForType() {
                return CalibrationScheduleNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CalibrationScheduleNtfy m1155build() throws UninitializedMessageException {
                CalibrationScheduleNtfy calibrationScheduleNtfyM1154buildPartial = m1154buildPartial();
                if (calibrationScheduleNtfyM1154buildPartial.isInitialized()) {
                    return calibrationScheduleNtfyM1154buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(calibrationScheduleNtfyM1154buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CalibrationScheduleNtfy m1154buildPartial() {
                CalibrationScheduleNtfy calibrationScheduleNtfy = new CalibrationScheduleNtfy(this);
                calibrationScheduleNtfy.calibrationStep_ = this.calibrationStep_;
                calibrationScheduleNtfy.calibrationPercent_ = this.calibrationPercent_;
                calibrationScheduleNtfy.calibrationType_ = this.calibrationType_;
                onBuilt();
                return calibrationScheduleNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1161clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1145setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1144clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1143clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1142setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1141addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1150mergeFrom(Message message) {
                if (message instanceof CalibrationScheduleNtfy) {
                    return mergeFrom((CalibrationScheduleNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(CalibrationScheduleNtfy calibrationScheduleNtfy) {
                if (calibrationScheduleNtfy == CalibrationScheduleNtfy.getDefaultInstance()) {
                    return this;
                }
                if (calibrationScheduleNtfy.getCalibrationStep() != 0) {
                    setCalibrationStep(calibrationScheduleNtfy.getCalibrationStep());
                }
                if (calibrationScheduleNtfy.getCalibrationPercent() != 0) {
                    setCalibrationPercent(calibrationScheduleNtfy.getCalibrationPercent());
                }
                if (calibrationScheduleNtfy.getCalibrationType() != 0) {
                    setCalibrationType(calibrationScheduleNtfy.getCalibrationType());
                }
                m1139mergeUnknownFields(((GeneratedMessageV3) calibrationScheduleNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1159mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                CalibrationScheduleNtfy calibrationScheduleNtfy = null;
                try {
                    try {
                        calibrationScheduleNtfy = (CalibrationScheduleNtfy) CalibrationScheduleNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw calibrationScheduleNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((CalibrationScheduleNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationScheduleNtfyOrBuilder
            public int getCalibrationStep() {
                return this.calibrationStep_;
            }

            public Builder setCalibrationStep(int i) {
                this.calibrationStep_ = i;
                onChanged();
                return this;
            }

            public Builder clearCalibrationStep() {
                this.calibrationStep_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationScheduleNtfyOrBuilder
            public int getCalibrationPercent() {
                return this.calibrationPercent_;
            }

            public Builder setCalibrationPercent(int i) {
                this.calibrationPercent_ = i;
                onChanged();
                return this;
            }

            public Builder clearCalibrationPercent() {
                this.calibrationPercent_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationScheduleNtfyOrBuilder
            public int getCalibrationType() {
                return this.calibrationType_;
            }

            public Builder setCalibrationType(int i) {
                this.calibrationType_ = i;
                onChanged();
                return this;
            }

            public Builder clearCalibrationType() {
                this.calibrationType_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m1140setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m1139mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private CalibrationScheduleNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private CalibrationScheduleNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private CalibrationScheduleNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.calibrationStep_ = codedInputStream.readUInt32();
                                } else if (tag == 16) {
                                    this.calibrationPercent_ = codedInputStream.readUInt32();
                                } else if (tag == 24) {
                                    this.calibrationType_ = codedInputStream.readUInt32();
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
            return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationScheduleNtfy_descriptor;
        }

        public static CalibrationScheduleNtfy parseFrom(ByteBuffer byteBuffer) {
            return (CalibrationScheduleNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static CalibrationScheduleNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (CalibrationScheduleNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static CalibrationScheduleNtfy parseFrom(ByteString byteString) {
            return (CalibrationScheduleNtfy) PARSER.parseFrom(byteString);
        }

        public static CalibrationScheduleNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (CalibrationScheduleNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CalibrationScheduleNtfy parseFrom(byte[] bArr) {
            return (CalibrationScheduleNtfy) PARSER.parseFrom(bArr);
        }

        public static CalibrationScheduleNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (CalibrationScheduleNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static CalibrationScheduleNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CalibrationScheduleNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CalibrationScheduleNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CalibrationScheduleNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CalibrationScheduleNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CalibrationScheduleNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m1119toBuilder();
        }

        public static Builder newBuilder(CalibrationScheduleNtfy calibrationScheduleNtfy) {
            return DEFAULT_INSTANCE.m1119toBuilder().mergeFrom(calibrationScheduleNtfy);
        }

        public static CalibrationScheduleNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CalibrationScheduleNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new CalibrationScheduleNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CalibrationCommandOuterClass.internal_static_autel_protocol_CalibrationScheduleNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(CalibrationScheduleNtfy.class, Builder.class);
        }

        @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationScheduleNtfyOrBuilder
        public int getCalibrationStep() {
            return this.calibrationStep_;
        }

        @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationScheduleNtfyOrBuilder
        public int getCalibrationPercent() {
            return this.calibrationPercent_;
        }

        @Override // autel.protocol.CalibrationCommandOuterClass.CalibrationScheduleNtfyOrBuilder
        public int getCalibrationType() {
            return this.calibrationType_;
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
            int i = this.calibrationStep_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.calibrationPercent_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            int i3 = this.calibrationType_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(3, i3);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            int i2 = this.calibrationStep_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.calibrationPercent_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i3) + iComputeUInt32Size;
            }
            int i4 = this.calibrationType_;
            if (i4 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(3, i4) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CalibrationScheduleNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            CalibrationScheduleNtfy calibrationScheduleNtfy = (CalibrationScheduleNtfy) obj;
            return getCalibrationStep() == calibrationScheduleNtfy.getCalibrationStep() && getCalibrationPercent() == calibrationScheduleNtfy.getCalibrationPercent() && getCalibrationType() == calibrationScheduleNtfy.getCalibrationType() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) calibrationScheduleNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getCalibrationType() + ((((getCalibrationPercent() + ((((getCalibrationStep() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m1120newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m1119toBuilder() {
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
        public Builder m1116newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<CalibrationScheduleNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public CalibrationScheduleNtfy m1122getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$CalibrationScheduleNtfyOrBuilder.class */
    public interface CalibrationScheduleNtfyOrBuilder extends MessageOrBuilder {
        int getCalibrationStep();

        int getCalibrationPercent();

        int getCalibrationType();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CalibrationCommandOuterClass$IMU_CALIBRATOION_STEP.class */
    public enum IMU_CALIBRATOION_STEP implements ProtocolMessageEnum {
        IMU_CALIBRATOION_STEP0(0),
        IMU_CALIBRATOION_STEP1(1),
        IMU_CALIBRATOION_STEP2(2),
        IMU_CALIBRATOION_STEP3(3),
        IMU_CALIBRATOION_STEP4(4),
        IMU_CALIBRATOION_STEP5(5),
        IMU_CALIBRATOION_STEP6(6),
        UNRECOGNIZED(-1);

        public static final int IMU_CALIBRATOION_STEP0_VALUE = 0;
        public static final int IMU_CALIBRATOION_STEP1_VALUE = 1;
        public static final int IMU_CALIBRATOION_STEP2_VALUE = 2;
        public static final int IMU_CALIBRATOION_STEP3_VALUE = 3;
        public static final int IMU_CALIBRATOION_STEP4_VALUE = 4;
        public static final int IMU_CALIBRATOION_STEP5_VALUE = 5;
        public static final int IMU_CALIBRATOION_STEP6_VALUE = 6;
        private static final Internal.EnumLiteMap<IMU_CALIBRATOION_STEP> internalValueMap = new Internal.EnumLiteMap<IMU_CALIBRATOION_STEP>() { // from class: autel.protocol.CalibrationCommandOuterClass.IMU_CALIBRATOION_STEP.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public IMU_CALIBRATOION_STEP m1163findValueByNumber(int i) {
                return IMU_CALIBRATOION_STEP.forNumber(i);
            }
        };
        private static final IMU_CALIBRATOION_STEP[] VALUES = values();
        private final int value;

        @Deprecated
        public static IMU_CALIBRATOION_STEP valueOf(int i) {
            return forNumber(i);
        }

        public static IMU_CALIBRATOION_STEP forNumber(int i) {
            switch (i) {
                case 0:
                    return IMU_CALIBRATOION_STEP0;
                case 1:
                    return IMU_CALIBRATOION_STEP1;
                case 2:
                    return IMU_CALIBRATOION_STEP2;
                case 3:
                    return IMU_CALIBRATOION_STEP3;
                case 4:
                    return IMU_CALIBRATOION_STEP4;
                case 5:
                    return IMU_CALIBRATOION_STEP5;
                case 6:
                    return IMU_CALIBRATOION_STEP6;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<IMU_CALIBRATOION_STEP> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) CalibrationCommandOuterClass.getDescriptor().getEnumTypes().get(1);
        }

        public static IMU_CALIBRATOION_STEP valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        IMU_CALIBRATOION_STEP(int i) {
            this.value = i;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }
    }

    private CalibrationCommandOuterClass() {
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
        internal_static_autel_protocol_CalibrationCommand_descriptor = descriptor2;
        internal_static_autel_protocol_CalibrationCommand_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Type", "Cmd"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_CalibrationEventNtfy_descriptor = descriptor3;
        internal_static_autel_protocol_CalibrationEventNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"CalibrationType", "CalibrationEvent"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_CalibrationScheduleNtfy_descriptor = descriptor4;
        internal_static_autel_protocol_CalibrationScheduleNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"CalibrationStep", "CalibrationPercent", "CalibrationType"});
    }
}
