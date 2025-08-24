package autel.protocol;

import autel.protocol.MessageTypeOuterClass;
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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonHeadOuterClass.class */
public final class CommonHeadOuterClass {
    private static final Descriptors.Descriptor internal_static_autel_protocol_CommonHead_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_CommonHead_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0010CommonHead.proto\u0012\u000eautel.protocol\u001a\u0011MessageType.proto\"³\u0002\n\nCommonHead\u0012\u0011\n\thead_type\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tdevice_id\u0018\u0002 \u0001(\u0005\u0012\u0011\n\tsource_id\u0018\u0003 \u0001(\u0005\u0012/\n\nmessage_id\u0018\u0004 \u0001(\u000e2\u001b.autel.protocol.MessageType\u0012\u0018\n\u0010message_sequence\u0018\u0005 \u0001(\u0005\u0012\u000f\n\u0007version\u0018\u0006 \u0001(\u0005\u0012\u0012\n\ntime_stamp\u0018\u0007 \u0001(\u0003\u0012\r\n\u0005token\u0018\b \u0001(\t\u0012\u0014\n\fcomponent_id\u0018\t \u0001(\u0005\u0012\u0017\n\u000fsubComponent_id\u0018\n \u0001(\u0005\u0012\u0018\n\u0010src_component_id\u0018\u000b \u0001(\u0005\u0012\u0012\n\ntotalPiece\u0018\f \u0001(\u0005\u0012\u0010\n\bcurPiece\u0018\r \u0001(\u0005*\u0091\u0001\n\tHEAD_TYPE\u0012\u0014\n\u0010HEAD_TYPE_UNKNOW\u0010��\u0012\u0015\n\u0011HEAD_TYPE_REQUEST\u0010\u0001\u0012\u0016\n\u0012HEAD_TYPE_RESPONSE\u0010\u0002\u0012$\n HEAD_TYPE_FIXED_FREQUENCY_REPORT\u0010\u0003\u0012\u0019\n\u0015HEAD_TYPE_NEED_REPORT\u0010\u0004*ç\u000f\n\u0012DRONE_COMPONENT_ID\u0012\u0015\n\u0011COMPONENT_ID_NONE\u0010��\u0012 \n\u001bCOMPONENT_ID_UPGRADE_SERVER\u0010è\u0007\u0012 \n\u001bCOMPONENT_ID_UPGRADE_CLIENT\u0010é\u0007\u0012\u001f\n\u001aCOMPONENT_ID_UPGRADE_NODE1\u0010ê\u0007\u0012\u001f\n\u001aCOMPONENT_ID_UPGRADE_NODE2\u0010ë\u0007\u0012\u001f\n\u001aCOMPONENT_ID_UPGRADE_NODE3\u0010ì\u0007\u0012\u001f\n\u001aCOMPONENT_ID_UPGRADE_NODE4\u0010í\u0007\u0012&\n!COMPONENT_ID_SERVICE_MAIN_CONTROL\u0010ý\u0007\u0012%\n COMPONENT_ID_PROTOCOL_GATEWAY_RC\u0010\u0087\b\u0012 \n\u001bCOMPONENT_ID_SYSTEM_PACKAGE\u0010\u0090\b\u0012%\n COMPONENT_ID_SYS_MANAGER_SKYLINK\u0010\u0091\b\u0012$\n\u001fCOMPONENT_ID_SYS_MANAGER_VISION\u0010\u0092\b\u0012(\n#COMPONENT_ID_SYS_MANAGER_SKYLINK_RC\u0010\u0093\b\u0012$\n\u001fCOMPONENT_ID_SYS_MANAGER_660_RC\u0010\u0094\b\u0012'\n\"COMPONENT_TYPE_FCS_GATEWAY_SKYLINK\u0010\u009b\b\u0012&\n!COMPONENT_TYPE_FCS_GATEWAY_VISION\u0010\u009a\b\u0012\u0015\n\u0010COMPONENT_ID_MIF\u0010¤\b\u0012\u0019\n\u0014COMPONENT_ID_PLANNER\u0010®\b\u0012\u0015\n\u0010COMPONENT_ID_SOA\u0010¸\b\u0012\u0014\n\u000fCOMPONENT_ID_AI\u0010Â\b\u0012!\n\u001cCOMPONENT_ID_MISSION_MANAGER\u0010Ì\b\u0012#\n\u001eCOMPONENT_ID_TARGET_ESTIMATION\u0010Ö\b\u0012\u0018\n\u0013COMPONENT_ID_CAMERA\u0010à\b\u0012\u0017\n\u0012COMPONENT_ID_RADAR\u0010\u0080\n\u0012\u001d\n\u0018COMPONENT_ID_RADAR_FRONT\u0010\u0081\n\u0012\u001c\n\u0017COMPONENT_ID_RADAR_BACK\u0010\u0082\n\u0012\u001a\n\u0015COMPONENT_ID_RADAR_UP\u0010\u0083\n\u0012\u001c\n\u0017COMPONENT_ID_RADAR_DOWN\u0010\u0084\n\u0012\u001c\n\u0017COMPONENT_ID_RADAR_LEFT\u0010\u0085\n\u0012\u001d\n\u0018COMPONENT_ID_RADAR_RIGHT\u0010\u0086\n\u0012\u001c\n\u0017COMPONENT_ID_REMOTEL_ID\u0010ô\b\u0012\u0015\n\u0010COMPONENT_ID_FCS\u0010þ\b\u0012\u0019\n\u0014COMPONENT_ID_BATTERY\u0010\u0088\t\u0012\u0018\n\u0013COMPONENT_ID_GIMBAL\u0010\u0092\t\u0012\u0016\n\u0011COMPONENT_ID_ESC1\u0010\u009c\t\u0012\u0016\n\u0011COMPONENT_ID_ESC2\u0010\u009d\t\u0012\u0016\n\u0011COMPONENT_ID_ESC3\u0010\u009e\t\u0012\u0016\n\u0011COMPONENT_ID_ESC4\u0010\u009f\t\u0012!\n\u001cCOMPONENT_ID_PLATFORM_VISION\u0010¦\t\u0012\"\n\u001dCOMPONENT_ID_PLATFORM_SKYLINK\u0010°\t\u0012\u001c\n\u0017COMPONENT_ID_FILL_LIGHT\u0010º\t\u0012\u001e\n\u0019COMPONENT_ID_AUTEL_VISION\u0010Ä\t\u0012%\n COMPONENT_ID_LOG_COLLECT_SKYLINK\u0010Î\t\u0012$\n\u001fCOMPONENT_ID_LOG_COLLECT_VISION\u0010Ï\t\u0012#\n\u001eCOMPONENT_ID_MICRO_FTP_SKYLINK\u0010Ø\t\u0012\"\n\u001dCOMPONENT_ID_MICRO_FTP_VISION\u0010Ù\t\u0012\u001f\n\u001aCOMPONENT_ID_ATSERVICE_AIR\u0010â\t\u0012\u001e\n\u0019COMPONENT_ID_ATSERVICE_RC\u0010ã\t\u0012\u001d\n\u0018COMPONENT_ID_NIGHT_LIGHT\u0010ì\t\u0012#\n\u001eCOMPONENT_ID_TIME_SYNC_SKYLINK\u0010ö\t\u0012\"\n\u001dCOMPONENT_ID_TIME_SYNC_VISION\u0010÷\t\u0012\u0015\n\u0010COMPONENT_ID_APP\u0010\u0094\n\u0012\u001e\n\u0019COMPONENT_ID_SYSTEM_CHECK\u0010\u009e\n\u0012 \n\u001bCOMPONENT_ID_REMOTE_CONTROL\u0010ø\n\u0012\u001d\n\u0018COMPONENT_ID_TRANSMIT_RC\u0010ù\n\u0012\u0018\n\u0013COMPONENT_ID_MCU_RC\u0010ú\n\u0012\u001a\n\u0015COMPONENT_ID_MOTOR_RC\u0010û\n\u0012\u001f\n\u001aCOMPONENT_ID_ALBUM_MANAGER\u0010Ü\u000b\u0012\u001a\n\u0015COMPONENT_ID_ACCPROXY\u0010æ\u000b\u0012\"\n\u001dCOMPONENT_ID_TIME_SYNC_SERVER\u0010ð\u000b\u0012\"\n\u001dCOMPONENT_ID_TIME_SYNC_CLIENT\u0010ñ\u000b\u0012!\n\u001cCOMPONENT_ID_TIME_SYNC_NODE1\u0010ò\u000b\u0012!\n\u001cCOMPONENT_ID_TIME_SYNC_NODE2\u0010ó\u000bb\u0006proto3"}, new Descriptors.FileDescriptor[]{MessageTypeOuterClass.getDescriptor()});

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonHeadOuterClass$CommonHead.class */
    public static final class CommonHead extends GeneratedMessageV3 implements CommonHeadOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int HEAD_TYPE_FIELD_NUMBER = 1;
        public static final int DEVICE_ID_FIELD_NUMBER = 2;
        public static final int SOURCE_ID_FIELD_NUMBER = 3;
        public static final int MESSAGE_ID_FIELD_NUMBER = 4;
        public static final int MESSAGE_SEQUENCE_FIELD_NUMBER = 5;
        public static final int VERSION_FIELD_NUMBER = 6;
        public static final int TIME_STAMP_FIELD_NUMBER = 7;
        public static final int TOKEN_FIELD_NUMBER = 8;
        public static final int COMPONENT_ID_FIELD_NUMBER = 9;
        public static final int SUBCOMPONENT_ID_FIELD_NUMBER = 10;
        public static final int SRC_COMPONENT_ID_FIELD_NUMBER = 11;
        public static final int TOTALPIECE_FIELD_NUMBER = 12;
        public static final int CURPIECE_FIELD_NUMBER = 13;
        private static final CommonHead DEFAULT_INSTANCE = new CommonHead();
        private static final Parser<CommonHead> PARSER = new AbstractParser<CommonHead>() { // from class: autel.protocol.CommonHeadOuterClass.CommonHead.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public CommonHead m3604parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new CommonHead(codedInputStream, extensionRegistryLite);
            }
        };
        private int headType_;
        private int deviceId_;
        private int sourceId_;
        private int messageId_;
        private int messageSequence_;
        private int version_;
        private long timeStamp_;
        private volatile Object token_;
        private int componentId_;
        private int subComponentId_;
        private int srcComponentId_;
        private int totalPiece_;
        private int curPiece_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonHeadOuterClass$CommonHead$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommonHeadOrBuilder {
            private int headType_;
            private int deviceId_;
            private int sourceId_;
            private int messageId_;
            private int messageSequence_;
            private int version_;
            private long timeStamp_;
            private Object token_;
            private int componentId_;
            private int subComponentId_;
            private int srcComponentId_;
            private int totalPiece_;
            private int curPiece_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonHeadOuterClass.internal_static_autel_protocol_CommonHead_descriptor;
            }

            private Builder() {
                this.messageId_ = 0;
                this.token_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.messageId_ = 0;
                this.token_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return CommonHeadOuterClass.internal_static_autel_protocol_CommonHead_fieldAccessorTable.ensureFieldAccessorsInitialized(CommonHead.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3637clear() {
                super.clear();
                this.headType_ = 0;
                this.deviceId_ = 0;
                this.sourceId_ = 0;
                this.messageId_ = 0;
                this.messageSequence_ = 0;
                this.version_ = 0;
                this.timeStamp_ = CommonHead.serialVersionUID;
                this.token_ = "";
                this.componentId_ = 0;
                this.subComponentId_ = 0;
                this.srcComponentId_ = 0;
                this.totalPiece_ = 0;
                this.curPiece_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CommonHeadOuterClass.internal_static_autel_protocol_CommonHead_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CommonHead m3639getDefaultInstanceForType() {
                return CommonHead.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CommonHead m3636build() throws UninitializedMessageException {
                CommonHead commonHeadM3635buildPartial = m3635buildPartial();
                if (commonHeadM3635buildPartial.isInitialized()) {
                    return commonHeadM3635buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(commonHeadM3635buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CommonHead m3635buildPartial() {
                CommonHead commonHead = new CommonHead(this);
                commonHead.headType_ = this.headType_;
                commonHead.deviceId_ = this.deviceId_;
                commonHead.sourceId_ = this.sourceId_;
                commonHead.messageId_ = this.messageId_;
                commonHead.messageSequence_ = this.messageSequence_;
                commonHead.version_ = this.version_;
                commonHead.timeStamp_ = this.timeStamp_;
                commonHead.token_ = this.token_;
                commonHead.componentId_ = this.componentId_;
                commonHead.subComponentId_ = this.subComponentId_;
                commonHead.srcComponentId_ = this.srcComponentId_;
                commonHead.totalPiece_ = this.totalPiece_;
                commonHead.curPiece_ = this.curPiece_;
                onBuilt();
                return commonHead;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3642clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3626setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3625clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3624clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3623setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3622addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3631mergeFrom(Message message) {
                if (message instanceof CommonHead) {
                    return mergeFrom((CommonHead) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(CommonHead commonHead) {
                if (commonHead == CommonHead.getDefaultInstance()) {
                    return this;
                }
                if (commonHead.getHeadType() != 0) {
                    setHeadType(commonHead.getHeadType());
                }
                if (commonHead.getDeviceId() != 0) {
                    setDeviceId(commonHead.getDeviceId());
                }
                if (commonHead.getSourceId() != 0) {
                    setSourceId(commonHead.getSourceId());
                }
                if (commonHead.messageId_ != 0) {
                    setMessageIdValue(commonHead.getMessageIdValue());
                }
                if (commonHead.getMessageSequence() != 0) {
                    setMessageSequence(commonHead.getMessageSequence());
                }
                if (commonHead.getVersion() != 0) {
                    setVersion(commonHead.getVersion());
                }
                if (commonHead.getTimeStamp() != CommonHead.serialVersionUID) {
                    setTimeStamp(commonHead.getTimeStamp());
                }
                if (!commonHead.getToken().isEmpty()) {
                    this.token_ = commonHead.token_;
                    onChanged();
                }
                if (commonHead.getComponentId() != 0) {
                    setComponentId(commonHead.getComponentId());
                }
                if (commonHead.getSubComponentId() != 0) {
                    setSubComponentId(commonHead.getSubComponentId());
                }
                if (commonHead.getSrcComponentId() != 0) {
                    setSrcComponentId(commonHead.getSrcComponentId());
                }
                if (commonHead.getTotalPiece() != 0) {
                    setTotalPiece(commonHead.getTotalPiece());
                }
                if (commonHead.getCurPiece() != 0) {
                    setCurPiece(commonHead.getCurPiece());
                }
                m3620mergeUnknownFields(((GeneratedMessageV3) commonHead).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3640mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                CommonHead commonHead = null;
                try {
                    try {
                        commonHead = (CommonHead) CommonHead.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw commonHead.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((CommonHead) null);
                    }
                }
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getHeadType() {
                return this.headType_;
            }

            public Builder setHeadType(int i) {
                this.headType_ = i;
                onChanged();
                return this;
            }

            public Builder clearHeadType() {
                this.headType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getDeviceId() {
                return this.deviceId_;
            }

            public Builder setDeviceId(int i) {
                this.deviceId_ = i;
                onChanged();
                return this;
            }

            public Builder clearDeviceId() {
                this.deviceId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getSourceId() {
                return this.sourceId_;
            }

            public Builder setSourceId(int i) {
                this.sourceId_ = i;
                onChanged();
                return this;
            }

            public Builder clearSourceId() {
                this.sourceId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getMessageIdValue() {
                return this.messageId_;
            }

            public Builder setMessageIdValue(int i) {
                this.messageId_ = i;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public MessageTypeOuterClass.MessageType getMessageId() {
                MessageTypeOuterClass.MessageType messageTypeValueOf = MessageTypeOuterClass.MessageType.valueOf(this.messageId_);
                MessageTypeOuterClass.MessageType messageType = messageTypeValueOf;
                if (messageTypeValueOf == null) {
                    messageType = MessageTypeOuterClass.MessageType.UNRECOGNIZED;
                }
                return messageType;
            }

            public Builder setMessageId(MessageTypeOuterClass.MessageType messageType) {
                messageType.getClass();
                this.messageId_ = messageType.getNumber();
                onChanged();
                return this;
            }

            public Builder clearMessageId() {
                this.messageId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getMessageSequence() {
                return this.messageSequence_;
            }

            public Builder setMessageSequence(int i) {
                this.messageSequence_ = i;
                onChanged();
                return this;
            }

            public Builder clearMessageSequence() {
                this.messageSequence_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getVersion() {
                return this.version_;
            }

            public Builder setVersion(int i) {
                this.version_ = i;
                onChanged();
                return this;
            }

            public Builder clearVersion() {
                this.version_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public long getTimeStamp() {
                return this.timeStamp_;
            }

            public Builder setTimeStamp(long j) {
                this.timeStamp_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimeStamp() {
                this.timeStamp_ = CommonHead.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public String getToken() {
                Object obj = this.token_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.token_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public ByteString getTokenBytes() {
                Object obj = this.token_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.token_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setToken(String str) {
                str.getClass();
                this.token_ = str;
                onChanged();
                return this;
            }

            public Builder clearToken() {
                this.token_ = CommonHead.getDefaultInstance().getToken();
                onChanged();
                return this;
            }

            public Builder setTokenBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.token_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getComponentId() {
                return this.componentId_;
            }

            public Builder setComponentId(int i) {
                this.componentId_ = i;
                onChanged();
                return this;
            }

            public Builder clearComponentId() {
                this.componentId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getSubComponentId() {
                return this.subComponentId_;
            }

            public Builder setSubComponentId(int i) {
                this.subComponentId_ = i;
                onChanged();
                return this;
            }

            public Builder clearSubComponentId() {
                this.subComponentId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getSrcComponentId() {
                return this.srcComponentId_;
            }

            public Builder setSrcComponentId(int i) {
                this.srcComponentId_ = i;
                onChanged();
                return this;
            }

            public Builder clearSrcComponentId() {
                this.srcComponentId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getTotalPiece() {
                return this.totalPiece_;
            }

            public Builder setTotalPiece(int i) {
                this.totalPiece_ = i;
                onChanged();
                return this;
            }

            public Builder clearTotalPiece() {
                this.totalPiece_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
            public int getCurPiece() {
                return this.curPiece_;
            }

            public Builder setCurPiece(int i) {
                this.curPiece_ = i;
                onChanged();
                return this;
            }

            public Builder clearCurPiece() {
                this.curPiece_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3621setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3620mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private CommonHead(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private CommonHead() {
            this.memoizedIsInitialized = (byte) -1;
            this.messageId_ = 0;
            this.token_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private CommonHead(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        tag = codedInputStream.readTag();
                        switch (tag) {
                            case 0:
                                break;
                            case 8:
                                this.headType_ = codedInputStream.readInt32();
                                continue;
                            case 16:
                                this.deviceId_ = codedInputStream.readInt32();
                                continue;
                            case 24:
                                this.sourceId_ = codedInputStream.readInt32();
                                continue;
                            case 32:
                                this.messageId_ = codedInputStream.readEnum();
                                continue;
                            case 40:
                                this.messageSequence_ = codedInputStream.readInt32();
                                continue;
                            case 48:
                                this.version_ = codedInputStream.readInt32();
                                continue;
                            case INERTIAL_CARRIER_VALUE:
                                this.timeStamp_ = codedInputStream.readInt64();
                                continue;
                            case 66:
                                this.token_ = codedInputStream.readStringRequireUtf8();
                                continue;
                            case 72:
                                this.componentId_ = codedInputStream.readInt32();
                                continue;
                            case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                this.subComponentId_ = codedInputStream.readInt32();
                                continue;
                            case 88:
                                this.srcComponentId_ = codedInputStream.readInt32();
                                continue;
                            case 96:
                                this.totalPiece_ = codedInputStream.readInt32();
                                continue;
                            case 104:
                                this.curPiece_ = codedInputStream.readInt32();
                                continue;
                            default:
                                if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                    break;
                                }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw tag.setUnfinishedMessage(e);
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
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
            return CommonHeadOuterClass.internal_static_autel_protocol_CommonHead_descriptor;
        }

        public static CommonHead parseFrom(ByteBuffer byteBuffer) {
            return (CommonHead) PARSER.parseFrom(byteBuffer);
        }

        public static CommonHead parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (CommonHead) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static CommonHead parseFrom(ByteString byteString) {
            return (CommonHead) PARSER.parseFrom(byteString);
        }

        public static CommonHead parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (CommonHead) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CommonHead parseFrom(byte[] bArr) {
            return (CommonHead) PARSER.parseFrom(bArr);
        }

        public static CommonHead parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (CommonHead) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static CommonHead parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CommonHead parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CommonHead parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CommonHead parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CommonHead parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CommonHead parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3600toBuilder();
        }

        public static Builder newBuilder(CommonHead commonHead) {
            return DEFAULT_INSTANCE.m3600toBuilder().mergeFrom(commonHead);
        }

        public static CommonHead getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CommonHead> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new CommonHead();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonHeadOuterClass.internal_static_autel_protocol_CommonHead_fieldAccessorTable.ensureFieldAccessorsInitialized(CommonHead.class, Builder.class);
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getHeadType() {
            return this.headType_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getSourceId() {
            return this.sourceId_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getMessageIdValue() {
            return this.messageId_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public MessageTypeOuterClass.MessageType getMessageId() {
            MessageTypeOuterClass.MessageType messageTypeValueOf = MessageTypeOuterClass.MessageType.valueOf(this.messageId_);
            MessageTypeOuterClass.MessageType messageType = messageTypeValueOf;
            if (messageTypeValueOf == null) {
                messageType = MessageTypeOuterClass.MessageType.UNRECOGNIZED;
            }
            return messageType;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getMessageSequence() {
            return this.messageSequence_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getVersion() {
            return this.version_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public long getTimeStamp() {
            return this.timeStamp_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public String getToken() {
            Object obj = this.token_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.token_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public ByteString getTokenBytes() {
            Object obj = this.token_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.token_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getComponentId() {
            return this.componentId_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getSubComponentId() {
            return this.subComponentId_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getSrcComponentId() {
            return this.srcComponentId_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getTotalPiece() {
            return this.totalPiece_;
        }

        @Override // autel.protocol.CommonHeadOuterClass.CommonHeadOrBuilder
        public int getCurPiece() {
            return this.curPiece_;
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
            int i;
            int i2 = this.headType_;
            if (i2 != 0) {
                i = i2;
                codedOutputStream.writeInt32(1, i);
            }
            int i3 = this.deviceId_;
            if (i3 != 0) {
                i = i3;
                codedOutputStream.writeInt32(2, i);
            }
            int i4 = this.sourceId_;
            if (i4 != 0) {
                i = i4;
                codedOutputStream.writeInt32(3, i);
            }
            if (this.messageId_ != MessageTypeOuterClass.MessageType.FIRST_MSG.getNumber()) {
                i = this.messageId_;
                codedOutputStream.writeEnum(4, i);
            }
            int i5 = this.messageSequence_;
            if (i5 != 0) {
                i = i5;
                codedOutputStream.writeInt32(5, i);
            }
            int i6 = this.version_;
            if (i6 != 0) {
                i = i6;
                codedOutputStream.writeInt32(6, i);
            }
            long j = this.timeStamp_;
            if (j != serialVersionUID) {
                codedOutputStream.writeInt64(7, j);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.token_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 8, this.token_);
            }
            int i7 = this.componentId_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(9, i7);
            }
            int i8 = this.subComponentId_;
            if (i8 != 0) {
                codedOutputStream.writeInt32(10, i8);
            }
            int i9 = this.srcComponentId_;
            if (i9 != 0) {
                codedOutputStream.writeInt32(11, i9);
            }
            int i10 = this.totalPiece_;
            if (i10 != 0) {
                codedOutputStream.writeInt32(12, i10);
            }
            int i11 = this.curPiece_;
            if (i11 != 0) {
                codedOutputStream.writeInt32(13, i11);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.headType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.deviceId_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.sourceId_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            if (this.messageId_ != MessageTypeOuterClass.MessageType.FIRST_MSG.getNumber()) {
                iComputeInt32Size = CodedOutputStream.computeEnumSize(4, this.messageId_) + iComputeInt32Size;
            }
            int i5 = this.messageSequence_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i5) + iComputeInt32Size;
            }
            int i6 = this.version_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(6, i6) + iComputeInt32Size;
            }
            long j = this.timeStamp_;
            if (j != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeInt64Size(7, j) + iComputeInt32Size;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.token_)) {
                iComputeInt32Size += GeneratedMessageV3.computeStringSize(8, this.token_);
            }
            int i7 = this.componentId_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(9, i7) + iComputeInt32Size;
            }
            int i8 = this.subComponentId_;
            if (i8 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(10, i8) + iComputeInt32Size;
            }
            int i9 = this.srcComponentId_;
            if (i9 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(11, i9) + iComputeInt32Size;
            }
            int i10 = this.totalPiece_;
            if (i10 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(12, i10) + iComputeInt32Size;
            }
            int i11 = this.curPiece_;
            if (i11 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(13, i11) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CommonHead)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            CommonHead commonHead = (CommonHead) obj;
            return getHeadType() == commonHead.getHeadType() && getDeviceId() == commonHead.getDeviceId() && getSourceId() == commonHead.getSourceId() && this.messageId_ == commonHead.messageId_ && getMessageSequence() == commonHead.getMessageSequence() && getVersion() == commonHead.getVersion() && getTimeStamp() == commonHead.getTimeStamp() && getToken().equals(commonHead.getToken()) && getComponentId() == commonHead.getComponentId() && getSubComponentId() == commonHead.getSubComponentId() && getSrcComponentId() == commonHead.getSrcComponentId() && getTotalPiece() == commonHead.getTotalPiece() && getCurPiece() == commonHead.getCurPiece() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) commonHead).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getCurPiece() + ((((getTotalPiece() + ((((getSrcComponentId() + ((((getSubComponentId() + ((((getComponentId() + ((((getToken().hashCode() + ((((Internal.hashLong(getTimeStamp()) + ((((getVersion() + ((((getMessageSequence() + i.a((((getSourceId() + ((((getDeviceId() + ((((getHeadType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53, this.messageId_, 37, 5, 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 13) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3601newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3600toBuilder() {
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
        public Builder m3597newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<CommonHead> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public CommonHead m3603getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonHeadOuterClass$CommonHeadOrBuilder.class */
    public interface CommonHeadOrBuilder extends MessageOrBuilder {
        int getHeadType();

        int getDeviceId();

        int getSourceId();

        int getMessageIdValue();

        MessageTypeOuterClass.MessageType getMessageId();

        int getMessageSequence();

        int getVersion();

        long getTimeStamp();

        String getToken();

        ByteString getTokenBytes();

        int getComponentId();

        int getSubComponentId();

        int getSrcComponentId();

        int getTotalPiece();

        int getCurPiece();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonHeadOuterClass$DRONE_COMPONENT_ID.class */
    public enum DRONE_COMPONENT_ID implements ProtocolMessageEnum {
        COMPONENT_ID_NONE(0),
        COMPONENT_ID_UPGRADE_SERVER(1000),
        COMPONENT_ID_UPGRADE_CLIENT(1001),
        COMPONENT_ID_UPGRADE_NODE1(1002),
        COMPONENT_ID_UPGRADE_NODE2(1003),
        COMPONENT_ID_UPGRADE_NODE3(1004),
        COMPONENT_ID_UPGRADE_NODE4(1005),
        COMPONENT_ID_SERVICE_MAIN_CONTROL(1021),
        COMPONENT_ID_PROTOCOL_GATEWAY_RC(COMPONENT_ID_PROTOCOL_GATEWAY_RC_VALUE),
        COMPONENT_ID_SYSTEM_PACKAGE(COMPONENT_ID_SYSTEM_PACKAGE_VALUE),
        COMPONENT_ID_SYS_MANAGER_SKYLINK(COMPONENT_ID_SYS_MANAGER_SKYLINK_VALUE),
        COMPONENT_ID_SYS_MANAGER_VISION(COMPONENT_ID_SYS_MANAGER_VISION_VALUE),
        COMPONENT_ID_SYS_MANAGER_SKYLINK_RC(COMPONENT_ID_SYS_MANAGER_SKYLINK_RC_VALUE),
        COMPONENT_ID_SYS_MANAGER_660_RC(COMPONENT_ID_SYS_MANAGER_660_RC_VALUE),
        COMPONENT_TYPE_FCS_GATEWAY_SKYLINK(COMPONENT_TYPE_FCS_GATEWAY_SKYLINK_VALUE),
        COMPONENT_TYPE_FCS_GATEWAY_VISION(COMPONENT_TYPE_FCS_GATEWAY_VISION_VALUE),
        COMPONENT_ID_MIF(COMPONENT_ID_MIF_VALUE),
        COMPONENT_ID_PLANNER(COMPONENT_ID_PLANNER_VALUE),
        COMPONENT_ID_SOA(1080),
        COMPONENT_ID_AI(COMPONENT_ID_AI_VALUE),
        COMPONENT_ID_MISSION_MANAGER(1100),
        COMPONENT_ID_TARGET_ESTIMATION(COMPONENT_ID_TARGET_ESTIMATION_VALUE),
        COMPONENT_ID_CAMERA(COMPONENT_ID_CAMERA_VALUE),
        COMPONENT_ID_RADAR(1280),
        COMPONENT_ID_RADAR_FRONT(COMPONENT_ID_RADAR_FRONT_VALUE),
        COMPONENT_ID_RADAR_BACK(COMPONENT_ID_RADAR_BACK_VALUE),
        COMPONENT_ID_RADAR_UP(COMPONENT_ID_RADAR_UP_VALUE),
        COMPONENT_ID_RADAR_DOWN(COMPONENT_ID_RADAR_DOWN_VALUE),
        COMPONENT_ID_RADAR_LEFT(COMPONENT_ID_RADAR_LEFT_VALUE),
        COMPONENT_ID_RADAR_RIGHT(COMPONENT_ID_RADAR_RIGHT_VALUE),
        COMPONENT_ID_REMOTEL_ID(COMPONENT_ID_REMOTEL_ID_VALUE),
        COMPONENT_ID_FCS(COMPONENT_ID_FCS_VALUE),
        COMPONENT_ID_BATTERY(COMPONENT_ID_BATTERY_VALUE),
        COMPONENT_ID_GIMBAL(COMPONENT_ID_GIMBAL_VALUE),
        COMPONENT_ID_ESC1(COMPONENT_ID_ESC1_VALUE),
        COMPONENT_ID_ESC2(COMPONENT_ID_ESC2_VALUE),
        COMPONENT_ID_ESC3(COMPONENT_ID_ESC3_VALUE),
        COMPONENT_ID_ESC4(COMPONENT_ID_ESC4_VALUE),
        COMPONENT_ID_PLATFORM_VISION(COMPONENT_ID_PLATFORM_VISION_VALUE),
        COMPONENT_ID_PLATFORM_SKYLINK(1200),
        COMPONENT_ID_FILL_LIGHT(COMPONENT_ID_FILL_LIGHT_VALUE),
        COMPONENT_ID_AUTEL_VISION(COMPONENT_ID_AUTEL_VISION_VALUE),
        COMPONENT_ID_LOG_COLLECT_SKYLINK(COMPONENT_ID_LOG_COLLECT_SKYLINK_VALUE),
        COMPONENT_ID_LOG_COLLECT_VISION(COMPONENT_ID_LOG_COLLECT_VISION_VALUE),
        COMPONENT_ID_MICRO_FTP_SKYLINK(COMPONENT_ID_MICRO_FTP_SKYLINK_VALUE),
        COMPONENT_ID_MICRO_FTP_VISION(COMPONENT_ID_MICRO_FTP_VISION_VALUE),
        COMPONENT_ID_ATSERVICE_AIR(COMPONENT_ID_ATSERVICE_AIR_VALUE),
        COMPONENT_ID_ATSERVICE_RC(COMPONENT_ID_ATSERVICE_RC_VALUE),
        COMPONENT_ID_NIGHT_LIGHT(COMPONENT_ID_NIGHT_LIGHT_VALUE),
        COMPONENT_ID_TIME_SYNC_SKYLINK(COMPONENT_ID_TIME_SYNC_SKYLINK_VALUE),
        COMPONENT_ID_TIME_SYNC_VISION(COMPONENT_ID_TIME_SYNC_VISION_VALUE),
        COMPONENT_ID_APP(COMPONENT_ID_APP_VALUE),
        COMPONENT_ID_SYSTEM_CHECK(COMPONENT_ID_SYSTEM_CHECK_VALUE),
        COMPONENT_ID_REMOTE_CONTROL(COMPONENT_ID_REMOTE_CONTROL_VALUE),
        COMPONENT_ID_TRANSMIT_RC(COMPONENT_ID_TRANSMIT_RC_VALUE),
        COMPONENT_ID_MCU_RC(COMPONENT_ID_MCU_RC_VALUE),
        COMPONENT_ID_MOTOR_RC(COMPONENT_ID_MOTOR_RC_VALUE),
        COMPONENT_ID_ALBUM_MANAGER(1500),
        COMPONENT_ID_ACCPROXY(COMPONENT_ID_ACCPROXY_VALUE),
        COMPONENT_ID_TIME_SYNC_SERVER(COMPONENT_ID_TIME_SYNC_SERVER_VALUE),
        COMPONENT_ID_TIME_SYNC_CLIENT(COMPONENT_ID_TIME_SYNC_CLIENT_VALUE),
        COMPONENT_ID_TIME_SYNC_NODE1(COMPONENT_ID_TIME_SYNC_NODE1_VALUE),
        COMPONENT_ID_TIME_SYNC_NODE2(COMPONENT_ID_TIME_SYNC_NODE2_VALUE),
        UNRECOGNIZED(-1);

        public static final int COMPONENT_ID_NONE_VALUE = 0;
        public static final int COMPONENT_ID_UPGRADE_SERVER_VALUE = 1000;
        public static final int COMPONENT_ID_UPGRADE_CLIENT_VALUE = 1001;
        public static final int COMPONENT_ID_UPGRADE_NODE1_VALUE = 1002;
        public static final int COMPONENT_ID_UPGRADE_NODE2_VALUE = 1003;
        public static final int COMPONENT_ID_UPGRADE_NODE3_VALUE = 1004;
        public static final int COMPONENT_ID_UPGRADE_NODE4_VALUE = 1005;
        public static final int COMPONENT_ID_SERVICE_MAIN_CONTROL_VALUE = 1021;
        public static final int COMPONENT_ID_PROTOCOL_GATEWAY_RC_VALUE = 1031;
        public static final int COMPONENT_ID_SYSTEM_PACKAGE_VALUE = 1040;
        public static final int COMPONENT_ID_SYS_MANAGER_SKYLINK_VALUE = 1041;
        public static final int COMPONENT_ID_SYS_MANAGER_VISION_VALUE = 1042;
        public static final int COMPONENT_ID_SYS_MANAGER_SKYLINK_RC_VALUE = 1043;
        public static final int COMPONENT_ID_SYS_MANAGER_660_RC_VALUE = 1044;
        public static final int COMPONENT_TYPE_FCS_GATEWAY_SKYLINK_VALUE = 1051;
        public static final int COMPONENT_TYPE_FCS_GATEWAY_VISION_VALUE = 1050;
        public static final int COMPONENT_ID_MIF_VALUE = 1060;
        public static final int COMPONENT_ID_PLANNER_VALUE = 1070;
        public static final int COMPONENT_ID_SOA_VALUE = 1080;
        public static final int COMPONENT_ID_AI_VALUE = 1090;
        public static final int COMPONENT_ID_MISSION_MANAGER_VALUE = 1100;
        public static final int COMPONENT_ID_TARGET_ESTIMATION_VALUE = 1110;
        public static final int COMPONENT_ID_CAMERA_VALUE = 1120;
        public static final int COMPONENT_ID_RADAR_VALUE = 1280;
        public static final int COMPONENT_ID_RADAR_FRONT_VALUE = 1281;
        public static final int COMPONENT_ID_RADAR_BACK_VALUE = 1282;
        public static final int COMPONENT_ID_RADAR_UP_VALUE = 1283;
        public static final int COMPONENT_ID_RADAR_DOWN_VALUE = 1284;
        public static final int COMPONENT_ID_RADAR_LEFT_VALUE = 1285;
        public static final int COMPONENT_ID_RADAR_RIGHT_VALUE = 1286;
        public static final int COMPONENT_ID_REMOTEL_ID_VALUE = 1140;
        public static final int COMPONENT_ID_FCS_VALUE = 1150;
        public static final int COMPONENT_ID_BATTERY_VALUE = 1160;
        public static final int COMPONENT_ID_GIMBAL_VALUE = 1170;
        public static final int COMPONENT_ID_ESC1_VALUE = 1180;
        public static final int COMPONENT_ID_ESC2_VALUE = 1181;
        public static final int COMPONENT_ID_ESC3_VALUE = 1182;
        public static final int COMPONENT_ID_ESC4_VALUE = 1183;
        public static final int COMPONENT_ID_PLATFORM_VISION_VALUE = 1190;
        public static final int COMPONENT_ID_PLATFORM_SKYLINK_VALUE = 1200;
        public static final int COMPONENT_ID_FILL_LIGHT_VALUE = 1210;
        public static final int COMPONENT_ID_AUTEL_VISION_VALUE = 1220;
        public static final int COMPONENT_ID_LOG_COLLECT_SKYLINK_VALUE = 1230;
        public static final int COMPONENT_ID_LOG_COLLECT_VISION_VALUE = 1231;
        public static final int COMPONENT_ID_MICRO_FTP_SKYLINK_VALUE = 1240;
        public static final int COMPONENT_ID_MICRO_FTP_VISION_VALUE = 1241;
        public static final int COMPONENT_ID_ATSERVICE_AIR_VALUE = 1250;
        public static final int COMPONENT_ID_ATSERVICE_RC_VALUE = 1251;
        public static final int COMPONENT_ID_NIGHT_LIGHT_VALUE = 1260;
        public static final int COMPONENT_ID_TIME_SYNC_SKYLINK_VALUE = 1270;
        public static final int COMPONENT_ID_TIME_SYNC_VISION_VALUE = 1271;
        public static final int COMPONENT_ID_APP_VALUE = 1300;
        public static final int COMPONENT_ID_SYSTEM_CHECK_VALUE = 1310;
        public static final int COMPONENT_ID_REMOTE_CONTROL_VALUE = 1400;
        public static final int COMPONENT_ID_TRANSMIT_RC_VALUE = 1401;
        public static final int COMPONENT_ID_MCU_RC_VALUE = 1402;
        public static final int COMPONENT_ID_MOTOR_RC_VALUE = 1403;
        public static final int COMPONENT_ID_ALBUM_MANAGER_VALUE = 1500;
        public static final int COMPONENT_ID_ACCPROXY_VALUE = 1510;
        public static final int COMPONENT_ID_TIME_SYNC_SERVER_VALUE = 1520;
        public static final int COMPONENT_ID_TIME_SYNC_CLIENT_VALUE = 1521;
        public static final int COMPONENT_ID_TIME_SYNC_NODE1_VALUE = 1522;
        public static final int COMPONENT_ID_TIME_SYNC_NODE2_VALUE = 1523;
        private static final Internal.EnumLiteMap<DRONE_COMPONENT_ID> internalValueMap = new Internal.EnumLiteMap<DRONE_COMPONENT_ID>() { // from class: autel.protocol.CommonHeadOuterClass.DRONE_COMPONENT_ID.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_COMPONENT_ID m3644findValueByNumber(int i) {
                return DRONE_COMPONENT_ID.forNumber(i);
            }
        };
        private static final DRONE_COMPONENT_ID[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_COMPONENT_ID valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_COMPONENT_ID forNumber(int i) {
            switch (i) {
                case 0:
                    return COMPONENT_ID_NONE;
                case 1000:
                    return COMPONENT_ID_UPGRADE_SERVER;
                case 1001:
                    return COMPONENT_ID_UPGRADE_CLIENT;
                case 1002:
                    return COMPONENT_ID_UPGRADE_NODE1;
                case 1003:
                    return COMPONENT_ID_UPGRADE_NODE2;
                case 1004:
                    return COMPONENT_ID_UPGRADE_NODE3;
                case 1005:
                    return COMPONENT_ID_UPGRADE_NODE4;
                case 1021:
                    return COMPONENT_ID_SERVICE_MAIN_CONTROL;
                case COMPONENT_ID_PROTOCOL_GATEWAY_RC_VALUE:
                    return COMPONENT_ID_PROTOCOL_GATEWAY_RC;
                case COMPONENT_ID_SYSTEM_PACKAGE_VALUE:
                    return COMPONENT_ID_SYSTEM_PACKAGE;
                case COMPONENT_ID_SYS_MANAGER_SKYLINK_VALUE:
                    return COMPONENT_ID_SYS_MANAGER_SKYLINK;
                case COMPONENT_ID_SYS_MANAGER_VISION_VALUE:
                    return COMPONENT_ID_SYS_MANAGER_VISION;
                case COMPONENT_ID_SYS_MANAGER_SKYLINK_RC_VALUE:
                    return COMPONENT_ID_SYS_MANAGER_SKYLINK_RC;
                case COMPONENT_ID_SYS_MANAGER_660_RC_VALUE:
                    return COMPONENT_ID_SYS_MANAGER_660_RC;
                case COMPONENT_TYPE_FCS_GATEWAY_VISION_VALUE:
                    return COMPONENT_TYPE_FCS_GATEWAY_VISION;
                case COMPONENT_TYPE_FCS_GATEWAY_SKYLINK_VALUE:
                    return COMPONENT_TYPE_FCS_GATEWAY_SKYLINK;
                case COMPONENT_ID_MIF_VALUE:
                    return COMPONENT_ID_MIF;
                case COMPONENT_ID_PLANNER_VALUE:
                    return COMPONENT_ID_PLANNER;
                case 1080:
                    return COMPONENT_ID_SOA;
                case COMPONENT_ID_AI_VALUE:
                    return COMPONENT_ID_AI;
                case 1100:
                    return COMPONENT_ID_MISSION_MANAGER;
                case COMPONENT_ID_TARGET_ESTIMATION_VALUE:
                    return COMPONENT_ID_TARGET_ESTIMATION;
                case COMPONENT_ID_CAMERA_VALUE:
                    return COMPONENT_ID_CAMERA;
                case COMPONENT_ID_REMOTEL_ID_VALUE:
                    return COMPONENT_ID_REMOTEL_ID;
                case COMPONENT_ID_FCS_VALUE:
                    return COMPONENT_ID_FCS;
                case COMPONENT_ID_BATTERY_VALUE:
                    return COMPONENT_ID_BATTERY;
                case COMPONENT_ID_GIMBAL_VALUE:
                    return COMPONENT_ID_GIMBAL;
                case COMPONENT_ID_ESC1_VALUE:
                    return COMPONENT_ID_ESC1;
                case COMPONENT_ID_ESC2_VALUE:
                    return COMPONENT_ID_ESC2;
                case COMPONENT_ID_ESC3_VALUE:
                    return COMPONENT_ID_ESC3;
                case COMPONENT_ID_ESC4_VALUE:
                    return COMPONENT_ID_ESC4;
                case COMPONENT_ID_PLATFORM_VISION_VALUE:
                    return COMPONENT_ID_PLATFORM_VISION;
                case 1200:
                    return COMPONENT_ID_PLATFORM_SKYLINK;
                case COMPONENT_ID_FILL_LIGHT_VALUE:
                    return COMPONENT_ID_FILL_LIGHT;
                case COMPONENT_ID_AUTEL_VISION_VALUE:
                    return COMPONENT_ID_AUTEL_VISION;
                case COMPONENT_ID_LOG_COLLECT_SKYLINK_VALUE:
                    return COMPONENT_ID_LOG_COLLECT_SKYLINK;
                case COMPONENT_ID_LOG_COLLECT_VISION_VALUE:
                    return COMPONENT_ID_LOG_COLLECT_VISION;
                case COMPONENT_ID_MICRO_FTP_SKYLINK_VALUE:
                    return COMPONENT_ID_MICRO_FTP_SKYLINK;
                case COMPONENT_ID_MICRO_FTP_VISION_VALUE:
                    return COMPONENT_ID_MICRO_FTP_VISION;
                case COMPONENT_ID_ATSERVICE_AIR_VALUE:
                    return COMPONENT_ID_ATSERVICE_AIR;
                case COMPONENT_ID_ATSERVICE_RC_VALUE:
                    return COMPONENT_ID_ATSERVICE_RC;
                case COMPONENT_ID_NIGHT_LIGHT_VALUE:
                    return COMPONENT_ID_NIGHT_LIGHT;
                case COMPONENT_ID_TIME_SYNC_SKYLINK_VALUE:
                    return COMPONENT_ID_TIME_SYNC_SKYLINK;
                case COMPONENT_ID_TIME_SYNC_VISION_VALUE:
                    return COMPONENT_ID_TIME_SYNC_VISION;
                case 1280:
                    return COMPONENT_ID_RADAR;
                case COMPONENT_ID_RADAR_FRONT_VALUE:
                    return COMPONENT_ID_RADAR_FRONT;
                case COMPONENT_ID_RADAR_BACK_VALUE:
                    return COMPONENT_ID_RADAR_BACK;
                case COMPONENT_ID_RADAR_UP_VALUE:
                    return COMPONENT_ID_RADAR_UP;
                case COMPONENT_ID_RADAR_DOWN_VALUE:
                    return COMPONENT_ID_RADAR_DOWN;
                case COMPONENT_ID_RADAR_LEFT_VALUE:
                    return COMPONENT_ID_RADAR_LEFT;
                case COMPONENT_ID_RADAR_RIGHT_VALUE:
                    return COMPONENT_ID_RADAR_RIGHT;
                case COMPONENT_ID_APP_VALUE:
                    return COMPONENT_ID_APP;
                case COMPONENT_ID_SYSTEM_CHECK_VALUE:
                    return COMPONENT_ID_SYSTEM_CHECK;
                case COMPONENT_ID_REMOTE_CONTROL_VALUE:
                    return COMPONENT_ID_REMOTE_CONTROL;
                case COMPONENT_ID_TRANSMIT_RC_VALUE:
                    return COMPONENT_ID_TRANSMIT_RC;
                case COMPONENT_ID_MCU_RC_VALUE:
                    return COMPONENT_ID_MCU_RC;
                case COMPONENT_ID_MOTOR_RC_VALUE:
                    return COMPONENT_ID_MOTOR_RC;
                case 1500:
                    return COMPONENT_ID_ALBUM_MANAGER;
                case COMPONENT_ID_ACCPROXY_VALUE:
                    return COMPONENT_ID_ACCPROXY;
                case COMPONENT_ID_TIME_SYNC_SERVER_VALUE:
                    return COMPONENT_ID_TIME_SYNC_SERVER;
                case COMPONENT_ID_TIME_SYNC_CLIENT_VALUE:
                    return COMPONENT_ID_TIME_SYNC_CLIENT;
                case COMPONENT_ID_TIME_SYNC_NODE1_VALUE:
                    return COMPONENT_ID_TIME_SYNC_NODE1;
                case COMPONENT_ID_TIME_SYNC_NODE2_VALUE:
                    return COMPONENT_ID_TIME_SYNC_NODE2;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DRONE_COMPONENT_ID> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) CommonHeadOuterClass.getDescriptor().getEnumTypes().get(1);
        }

        public static DRONE_COMPONENT_ID valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_COMPONENT_ID(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonHeadOuterClass$HEAD_TYPE.class */
    public enum HEAD_TYPE implements ProtocolMessageEnum {
        HEAD_TYPE_UNKNOW(0),
        HEAD_TYPE_REQUEST(1),
        HEAD_TYPE_RESPONSE(2),
        HEAD_TYPE_FIXED_FREQUENCY_REPORT(3),
        HEAD_TYPE_NEED_REPORT(4),
        UNRECOGNIZED(-1);

        public static final int HEAD_TYPE_UNKNOW_VALUE = 0;
        public static final int HEAD_TYPE_REQUEST_VALUE = 1;
        public static final int HEAD_TYPE_RESPONSE_VALUE = 2;
        public static final int HEAD_TYPE_FIXED_FREQUENCY_REPORT_VALUE = 3;
        public static final int HEAD_TYPE_NEED_REPORT_VALUE = 4;
        private static final Internal.EnumLiteMap<HEAD_TYPE> internalValueMap = new Internal.EnumLiteMap<HEAD_TYPE>() { // from class: autel.protocol.CommonHeadOuterClass.HEAD_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public HEAD_TYPE m3646findValueByNumber(int i) {
                return HEAD_TYPE.forNumber(i);
            }
        };
        private static final HEAD_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static HEAD_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static HEAD_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return HEAD_TYPE_UNKNOW;
                case 1:
                    return HEAD_TYPE_REQUEST;
                case 2:
                    return HEAD_TYPE_RESPONSE;
                case 3:
                    return HEAD_TYPE_FIXED_FREQUENCY_REPORT;
                case 4:
                    return HEAD_TYPE_NEED_REPORT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<HEAD_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) CommonHeadOuterClass.getDescriptor().getEnumTypes().get(0);
        }

        public static HEAD_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        HEAD_TYPE(int i) {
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

    private CommonHeadOuterClass() {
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
        internal_static_autel_protocol_CommonHead_descriptor = descriptor2;
        internal_static_autel_protocol_CommonHead_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"HeadType", "DeviceId", "SourceId", "MessageId", "MessageSequence", "Version", "TimeStamp", "Token", "ComponentId", "SubComponentId", "SrcComponentId", "TotalPiece", "CurPiece"});
        MessageTypeOuterClass.getDescriptor();
    }
}
