package autel.protocol;

import com.autel.base.proguard.b;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateLFNtfyBean;
import com.google.protobuf.AbstractMessageLite;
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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway.class */
public final class DeviceGateway {
    private static final Descriptors.Descriptor internal_static_autel_protocol_DeviceNode_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DeviceNode_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DeviceInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DeviceInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DeviceInfoList_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DeviceInfoList_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DeviceNetworkInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DeviceNetworkInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_CreateDeviceNetworkResult_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_CreateDeviceNetworkResult_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_CreateDeviceNetworkRequest_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_CreateDeviceNetworkRequest_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_JoinDeviceNetworkRequest_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_JoinDeviceNetworkRequest_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DeviceNetworkStatus_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DeviceNetworkStatus_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_SelectedDeviceInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_SelectedDeviceInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_SwitchNetMeshControlMode_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_SwitchNetMeshControlMode_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DeviceReportList_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DeviceReportList_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DeviceReport_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DeviceReport_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DeviceNameRequest_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DeviceNameRequest_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0013DeviceGateway.proto\u0012\u000eautel.protocol\"Ð\u0001\n\nDeviceNode\u0012\u0010\n\bdeviceID\u0018\u0001 \u0001(\t\u0012\u0012\n\ndeviceName\u0018\u0002 \u0001(\t\u0012\u0012\n\ndeviceType\u0018\u0003 \u0001(\u0005\u0012\u000f\n\u0007groupID\u0018\u0004 \u0001(\u0003\u0012\u0017\n\u000fnetworkNodeType\u0018\u0005 \u0001(\u0005\u0012\u0013\n\u000bbizNodeType\u0018\u0006 \u0001(\u0005\u0012\u0010\n\baccessID\u0018\u0007 \u0001(\u0005\u0012\u0014\n\fonlineBitMap\u0018\b \u0001(\u0004\u0012\u000e\n\u0006active\u0018\t \u0001(\u0005\u0012\u0011\n\tisWatched\u0018\n \u0001(\u0005\"Ê\u0001\n\nDeviceInfo\u0012\u0010\n\bdeviceID\u0018\u0001 \u0001(\t\u0012\u0012\n\ndeviceName\u0018\u0002 \u0001(\t\u0012\u0011\n\tipAddress\u0018\u0003 \u0001(\t\u0012\u0012\n\ndeviceType\u0018\u0004 \u0001(\u0005\u0012\u000f\n\u0007groupID\u0018\u0005 \u0001(\u0003\u0012\u0017\n\u000fnetworkNodeType\u0018\u0006 \u0001(\u0005\u0012\u0013\n\u000bbizNodeType\u0018\u0007 \u0001(\u0005\u0012\r\n\u0005local\u0018\b \u0001(\u0005\u0012\u000e\n\u0006active\u0018\t \u0001(\u0005\u0012\u0011\n\tisWatched\u0018\n \u0001(\u0005\"@\n\u000eDeviceInfoList\u0012.\n\ndeviceInfo\u0018\u0001 \u0003(\u000b2\u001a.autel.protocol.DeviceInfo\"7\n\u0011DeviceNetworkInfo\u0012\u000f\n\u0007groupId\u0018\u0001 \u0001(\u0003\u0012\u0011\n\tgroupName\u0018\u0002 \u0001(\t\"\\\n\u0019CreateDeviceNetworkResult\u0012\u000e\n\u0006result\u0018\u0001 \u0001(\u0005\u0012/\n\u0004info\u0018\u0002 \u0001(\u000b2!.autel.protocol.DeviceNetworkInfo\"r\n\u001aCreateDeviceNetworkRequest\u0012\u000f\n\u0007timeout\u0018\u0001 \u0001(\u0005\u0012\u0012\n\nisContinue\u0018\u0002 \u0001(\u0005\u0012/\n\u0004info\u0018\u0003 \u0001(\u000b2!.autel.protocol.DeviceNetworkInfo\"=\n\u0018JoinDeviceNetworkRequest\u0012\r\n\u0005value\u0018\u0001 \u0001(\u0003\u0012\u0012\n\ninviteCode\u0018\u0002 \u0001(\u0005\"x\n\u0013DeviceNetworkStatus\u00125\n\u0006status\u0018\u0001 \u0001(\u000e2%.autel.protocol.DEVICE_NETWORK_STATUS\u0012*\n\u0006device\u0018\u0002 \u0001(\u000b2\u001a.autel.protocol.DeviceInfo\"&\n\u0012SelectedDeviceInfo\u0012\u0010\n\bdeviceID\u0018\u0001 \u0003(\u0005\";\n\u0018SwitchNetMeshControlMode\u0012\r\n\u0005iMode\u0018\u0001 \u0001(\u0005\u0012\u0010\n\bdeviceID\u0018\u0002 \u0003(\u0005\"{\n\u0010DeviceReportList\u0012\u0010\n\btotalCnt\u0018\u0001 \u0001(\u0005\u0012\r\n\u0005index\u0018\u0002 \u0001(\u0005\u0012\u0011\n\tuploadCnt\u0018\u0003 \u0001(\u0005\u00123\n\rdeviceReports\u0018\u0004 \u0003(\u000b2\u001c.autel.protocol.DeviceReport\"a\n\fDeviceReport\u0012\u0010\n\bdeviceID\u0018\u0001 \u0001(\t\u0012\u0012\n\ndeviceName\u0018\u0002 \u0001(\t\u0012\u0012\n\ndeviceType\u0018\u0003 \u0001(\u0005\u0012\u0017\n\u000fnetworkNodeType\u0018\u0004 \u0001(\u0005\"4\n\u0011DeviceNameRequest\u0012\r\n\u0005value\u0018\u0001 \u0001(\t\u0012\u0010\n\bdeviceId\u0018\u0002 \u0001(\u0005*`\n\u0014DEVICE_NET_NODE_TYPE\u0012\u0016\n\u0012NET_WORK_NODE_ROOT\u0010��\u0012\u0018\n\u0014NET_WORK_NODE_CENTER\u0010\u0001\u0012\u0016\n\u0012NET_WORK_NODE_LEAF\u0010\u0002*U\n\u0019DEVICE_AIRCRAFT_NODE_TYPE\u0012\u001d\n\u0019AIRCRAFT_NODE_NOT_CONTROL\u0010��\u0012\u0019\n\u0015AIRCRAFT_NODE_CONTROL\u0010\u0001*e\n\u0013DEVICE_PRODUCT_TYPE\u0012\u001a\n\u0016DEVICE_PRODUCT_INVALID\u0010��\u0012\u001b\n\u0017DEVICE_PRODUCT_AIRCRAFT\u0010\u0001\u0012\u0015\n\u0011DEVICE_PRODUCT_RC\u0010\u0002*ì\u0001\n\u0015DEVICE_NETWORK_STATUS\u0012 \n\u001cDEVICE_NETWORK_STATUS_UNKNOW\u0010��\u0012!\n\u001dDEVICE_NETWORK_STATUS_STARTED\u0010\u0001\u0012#\n\u001fDEVICE_NETWORK_STATUS_SUCCESSED\u0010\u0002\u0012!\n\u001dDEVICE_NETWORK_STATUS_TIMEOUT\u0010\u0003\u0012!\n\u001dDEVICE_NETWORK_STATUS_DISMISS\u0010\u0004\u0012#\n\u001fDEVICE_NETWORK_STATUS_OUT_GROUP\u0010\u0005b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$CreateDeviceNetworkRequest.class */
    public static final class CreateDeviceNetworkRequest extends GeneratedMessageV3 implements CreateDeviceNetworkRequestOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TIMEOUT_FIELD_NUMBER = 1;
        public static final int ISCONTINUE_FIELD_NUMBER = 2;
        public static final int INFO_FIELD_NUMBER = 3;
        private static final CreateDeviceNetworkRequest DEFAULT_INSTANCE = new CreateDeviceNetworkRequest();
        private static final Parser<CreateDeviceNetworkRequest> PARSER = new AbstractParser<CreateDeviceNetworkRequest>() { // from class: autel.protocol.DeviceGateway.CreateDeviceNetworkRequest.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public CreateDeviceNetworkRequest m4080parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new CreateDeviceNetworkRequest(codedInputStream, extensionRegistryLite);
            }
        };
        private int timeout_;
        private int isContinue_;
        private DeviceNetworkInfo info_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$CreateDeviceNetworkRequest$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CreateDeviceNetworkRequestOrBuilder {
            private int timeout_;
            private int isContinue_;
            private DeviceNetworkInfo info_;
            private SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> infoBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_CreateDeviceNetworkRequest_descriptor;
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

            private SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> getInfoFieldBuilder() {
                if (this.infoBuilder_ == null) {
                    this.infoBuilder_ = new SingleFieldBuilderV3<>(getInfo(), getParentForChildren(), isClean());
                    this.info_ = null;
                }
                return this.infoBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_CreateDeviceNetworkRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(CreateDeviceNetworkRequest.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4113clear() {
                super.clear();
                this.timeout_ = 0;
                this.isContinue_ = 0;
                if (this.infoBuilder_ == null) {
                    this.info_ = null;
                } else {
                    this.info_ = null;
                    this.infoBuilder_ = null;
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_CreateDeviceNetworkRequest_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CreateDeviceNetworkRequest m4115getDefaultInstanceForType() {
                return CreateDeviceNetworkRequest.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CreateDeviceNetworkRequest m4112build() throws UninitializedMessageException {
                CreateDeviceNetworkRequest createDeviceNetworkRequestM4111buildPartial = m4111buildPartial();
                if (createDeviceNetworkRequestM4111buildPartial.isInitialized()) {
                    return createDeviceNetworkRequestM4111buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(createDeviceNetworkRequestM4111buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CreateDeviceNetworkRequest m4111buildPartial() {
                CreateDeviceNetworkRequest createDeviceNetworkRequest = new CreateDeviceNetworkRequest(this);
                createDeviceNetworkRequest.timeout_ = this.timeout_;
                createDeviceNetworkRequest.isContinue_ = this.isContinue_;
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 == null) {
                    createDeviceNetworkRequest.info_ = this.info_;
                } else {
                    createDeviceNetworkRequest.info_ = singleFieldBuilderV3.build();
                }
                onBuilt();
                return createDeviceNetworkRequest;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4118clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4102setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4101clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4100clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4099setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4098addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4107mergeFrom(Message message) {
                if (message instanceof CreateDeviceNetworkRequest) {
                    return mergeFrom((CreateDeviceNetworkRequest) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(CreateDeviceNetworkRequest createDeviceNetworkRequest) {
                if (createDeviceNetworkRequest == CreateDeviceNetworkRequest.getDefaultInstance()) {
                    return this;
                }
                if (createDeviceNetworkRequest.getTimeout() != 0) {
                    setTimeout(createDeviceNetworkRequest.getTimeout());
                }
                if (createDeviceNetworkRequest.getIsContinue() != 0) {
                    setIsContinue(createDeviceNetworkRequest.getIsContinue());
                }
                if (createDeviceNetworkRequest.hasInfo()) {
                    mergeInfo(createDeviceNetworkRequest.getInfo());
                }
                m4096mergeUnknownFields(((GeneratedMessageV3) createDeviceNetworkRequest).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4116mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                CreateDeviceNetworkRequest createDeviceNetworkRequest = null;
                try {
                    try {
                        createDeviceNetworkRequest = (CreateDeviceNetworkRequest) CreateDeviceNetworkRequest.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw createDeviceNetworkRequest.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((CreateDeviceNetworkRequest) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkRequestOrBuilder
            public int getTimeout() {
                return this.timeout_;
            }

            public Builder setTimeout(int i) {
                this.timeout_ = i;
                onChanged();
                return this;
            }

            public Builder clearTimeout() {
                this.timeout_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkRequestOrBuilder
            public int getIsContinue() {
                return this.isContinue_;
            }

            public Builder setIsContinue(int i) {
                this.isContinue_ = i;
                onChanged();
                return this;
            }

            public Builder clearIsContinue() {
                this.isContinue_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkRequestOrBuilder
            public boolean hasInfo() {
                return (this.infoBuilder_ == null && this.info_ == null) ? false : true;
            }

            @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkRequestOrBuilder
            public DeviceNetworkInfo getInfo() {
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                DeviceNetworkInfo deviceNetworkInfo = this.info_;
                DeviceNetworkInfo defaultInstance = deviceNetworkInfo;
                if (deviceNetworkInfo == null) {
                    defaultInstance = DeviceNetworkInfo.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setInfo(DeviceNetworkInfo deviceNetworkInfo) {
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceNetworkInfo.getClass();
                    this.info_ = deviceNetworkInfo;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(deviceNetworkInfo);
                }
                return this;
            }

            public Builder setInfo(DeviceNetworkInfo.Builder builder) {
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.info_ = builder.m4355build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m4355build());
                }
                return this;
            }

            public Builder mergeInfo(DeviceNetworkInfo deviceNetworkInfo) {
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 == null) {
                    DeviceNetworkInfo deviceNetworkInfo2 = this.info_;
                    if (deviceNetworkInfo2 != null) {
                        this.info_ = DeviceNetworkInfo.newBuilder(deviceNetworkInfo2).mergeFrom(deviceNetworkInfo).m4354buildPartial();
                    } else {
                        this.info_ = deviceNetworkInfo;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(deviceNetworkInfo);
                }
                return this;
            }

            public Builder clearInfo() {
                if (this.infoBuilder_ == null) {
                    this.info_ = null;
                    onChanged();
                } else {
                    this.info_ = null;
                    this.infoBuilder_ = null;
                }
                return this;
            }

            public DeviceNetworkInfo.Builder getInfoBuilder() {
                onChanged();
                return getInfoFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkRequestOrBuilder
            public DeviceNetworkInfoOrBuilder getInfoOrBuilder() {
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DeviceNetworkInfoOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                DeviceNetworkInfo deviceNetworkInfo = this.info_;
                DeviceNetworkInfo defaultInstance = deviceNetworkInfo;
                if (deviceNetworkInfo == null) {
                    defaultInstance = DeviceNetworkInfo.getDefaultInstance();
                }
                return defaultInstance;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4097setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4096mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private CreateDeviceNetworkRequest(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private CreateDeviceNetworkRequest() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private CreateDeviceNetworkRequest(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        if (tag != 0) {
                            if (tag == 8) {
                                this.timeout_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.isContinue_ = codedInputStream.readInt32();
                            } else if (tag == 26) {
                                DeviceNetworkInfo.Builder builderM4319toBuilder = null;
                                DeviceNetworkInfo deviceNetworkInfo = this.info_;
                                builderM4319toBuilder = deviceNetworkInfo != null ? deviceNetworkInfo.m4319toBuilder() : builderM4319toBuilder;
                                DeviceNetworkInfo.Builder builder = builderM4319toBuilder;
                                DeviceNetworkInfo deviceNetworkInfo2 = (DeviceNetworkInfo) codedInputStream.readMessage(DeviceNetworkInfo.parser(), extensionRegistryLite);
                                this.info_ = deviceNetworkInfo2;
                                if (builder != null) {
                                    DeviceNetworkInfo.Builder builder2 = builderM4319toBuilder;
                                    builder2.mergeFrom(deviceNetworkInfo2);
                                    this.info_ = builder2.m4354buildPartial();
                                }
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    } catch (InvalidProtocolBufferException e2) {
                        throw tag.setUnfinishedMessage(e2);
                    }
                } finally {
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceGateway.internal_static_autel_protocol_CreateDeviceNetworkRequest_descriptor;
        }

        public static CreateDeviceNetworkRequest parseFrom(ByteBuffer byteBuffer) {
            return (CreateDeviceNetworkRequest) PARSER.parseFrom(byteBuffer);
        }

        public static CreateDeviceNetworkRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (CreateDeviceNetworkRequest) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static CreateDeviceNetworkRequest parseFrom(ByteString byteString) {
            return (CreateDeviceNetworkRequest) PARSER.parseFrom(byteString);
        }

        public static CreateDeviceNetworkRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (CreateDeviceNetworkRequest) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CreateDeviceNetworkRequest parseFrom(byte[] bArr) {
            return (CreateDeviceNetworkRequest) PARSER.parseFrom(bArr);
        }

        public static CreateDeviceNetworkRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (CreateDeviceNetworkRequest) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static CreateDeviceNetworkRequest parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CreateDeviceNetworkRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CreateDeviceNetworkRequest parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CreateDeviceNetworkRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CreateDeviceNetworkRequest parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CreateDeviceNetworkRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4076toBuilder();
        }

        public static Builder newBuilder(CreateDeviceNetworkRequest createDeviceNetworkRequest) {
            return DEFAULT_INSTANCE.m4076toBuilder().mergeFrom(createDeviceNetworkRequest);
        }

        public static CreateDeviceNetworkRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CreateDeviceNetworkRequest> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new CreateDeviceNetworkRequest();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_CreateDeviceNetworkRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(CreateDeviceNetworkRequest.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkRequestOrBuilder
        public int getTimeout() {
            return this.timeout_;
        }

        @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkRequestOrBuilder
        public int getIsContinue() {
            return this.isContinue_;
        }

        @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkRequestOrBuilder
        public boolean hasInfo() {
            return this.info_ != null;
        }

        @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkRequestOrBuilder
        public DeviceNetworkInfo getInfo() {
            DeviceNetworkInfo deviceNetworkInfo = this.info_;
            DeviceNetworkInfo defaultInstance = deviceNetworkInfo;
            if (deviceNetworkInfo == null) {
                defaultInstance = DeviceNetworkInfo.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkRequestOrBuilder
        public DeviceNetworkInfoOrBuilder getInfoOrBuilder() {
            return getInfo();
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
            int i = this.timeout_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.isContinue_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            if (this.info_ != null) {
                codedOutputStream.writeMessage(3, getInfo());
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            int i2 = this.timeout_;
            if (i2 != 0) {
                iComputeMessageSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.isContinue_;
            if (i3 != 0) {
                iComputeMessageSize = CodedOutputStream.computeInt32Size(2, i3) + iComputeMessageSize;
            }
            if (this.info_ != null) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(3, getInfo()) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CreateDeviceNetworkRequest)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            CreateDeviceNetworkRequest createDeviceNetworkRequest = (CreateDeviceNetworkRequest) obj;
            if (getTimeout() == createDeviceNetworkRequest.getTimeout() && getIsContinue() == createDeviceNetworkRequest.getIsContinue() && hasInfo() == createDeviceNetworkRequest.hasInfo()) {
                return (!hasInfo() || getInfo().equals(createDeviceNetworkRequest.getInfo())) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) createDeviceNetworkRequest).unknownFields);
            }
            return false;
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int isContinue = getIsContinue() + ((((getTimeout() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53);
            if (hasInfo()) {
                isContinue = getInfo().hashCode() + b.a(isContinue, 37, 3, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (isContinue * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4077newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4076toBuilder() {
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
        public Builder m4073newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<CreateDeviceNetworkRequest> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public CreateDeviceNetworkRequest m4079getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$CreateDeviceNetworkRequestOrBuilder.class */
    public interface CreateDeviceNetworkRequestOrBuilder extends MessageOrBuilder {
        int getTimeout();

        int getIsContinue();

        boolean hasInfo();

        DeviceNetworkInfo getInfo();

        DeviceNetworkInfoOrBuilder getInfoOrBuilder();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$CreateDeviceNetworkResult.class */
    public static final class CreateDeviceNetworkResult extends GeneratedMessageV3 implements CreateDeviceNetworkResultOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RESULT_FIELD_NUMBER = 1;
        public static final int INFO_FIELD_NUMBER = 2;
        private static final CreateDeviceNetworkResult DEFAULT_INSTANCE = new CreateDeviceNetworkResult();
        private static final Parser<CreateDeviceNetworkResult> PARSER = new AbstractParser<CreateDeviceNetworkResult>() { // from class: autel.protocol.DeviceGateway.CreateDeviceNetworkResult.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public CreateDeviceNetworkResult m4127parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new CreateDeviceNetworkResult(codedInputStream, extensionRegistryLite);
            }
        };
        private int result_;
        private DeviceNetworkInfo info_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$CreateDeviceNetworkResult$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CreateDeviceNetworkResultOrBuilder {
            private int result_;
            private DeviceNetworkInfo info_;
            private SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> infoBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_CreateDeviceNetworkResult_descriptor;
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

            private SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> getInfoFieldBuilder() {
                if (this.infoBuilder_ == null) {
                    this.infoBuilder_ = new SingleFieldBuilderV3<>(getInfo(), getParentForChildren(), isClean());
                    this.info_ = null;
                }
                return this.infoBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_CreateDeviceNetworkResult_fieldAccessorTable.ensureFieldAccessorsInitialized(CreateDeviceNetworkResult.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4160clear() {
                super.clear();
                this.result_ = 0;
                if (this.infoBuilder_ == null) {
                    this.info_ = null;
                } else {
                    this.info_ = null;
                    this.infoBuilder_ = null;
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_CreateDeviceNetworkResult_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CreateDeviceNetworkResult m4162getDefaultInstanceForType() {
                return CreateDeviceNetworkResult.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CreateDeviceNetworkResult m4159build() throws UninitializedMessageException {
                CreateDeviceNetworkResult createDeviceNetworkResultM4158buildPartial = m4158buildPartial();
                if (createDeviceNetworkResultM4158buildPartial.isInitialized()) {
                    return createDeviceNetworkResultM4158buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(createDeviceNetworkResultM4158buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CreateDeviceNetworkResult m4158buildPartial() {
                CreateDeviceNetworkResult createDeviceNetworkResult = new CreateDeviceNetworkResult(this);
                createDeviceNetworkResult.result_ = this.result_;
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 == null) {
                    createDeviceNetworkResult.info_ = this.info_;
                } else {
                    createDeviceNetworkResult.info_ = singleFieldBuilderV3.build();
                }
                onBuilt();
                return createDeviceNetworkResult;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4165clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4149setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4148clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4147clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4146setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4145addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4154mergeFrom(Message message) {
                if (message instanceof CreateDeviceNetworkResult) {
                    return mergeFrom((CreateDeviceNetworkResult) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(CreateDeviceNetworkResult createDeviceNetworkResult) {
                if (createDeviceNetworkResult == CreateDeviceNetworkResult.getDefaultInstance()) {
                    return this;
                }
                if (createDeviceNetworkResult.getResult() != 0) {
                    setResult(createDeviceNetworkResult.getResult());
                }
                if (createDeviceNetworkResult.hasInfo()) {
                    mergeInfo(createDeviceNetworkResult.getInfo());
                }
                m4143mergeUnknownFields(((GeneratedMessageV3) createDeviceNetworkResult).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4163mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                CreateDeviceNetworkResult createDeviceNetworkResult = null;
                try {
                    try {
                        createDeviceNetworkResult = (CreateDeviceNetworkResult) CreateDeviceNetworkResult.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw createDeviceNetworkResult.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((CreateDeviceNetworkResult) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkResultOrBuilder
            public int getResult() {
                return this.result_;
            }

            public Builder setResult(int i) {
                this.result_ = i;
                onChanged();
                return this;
            }

            public Builder clearResult() {
                this.result_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkResultOrBuilder
            public boolean hasInfo() {
                return (this.infoBuilder_ == null && this.info_ == null) ? false : true;
            }

            @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkResultOrBuilder
            public DeviceNetworkInfo getInfo() {
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                DeviceNetworkInfo deviceNetworkInfo = this.info_;
                DeviceNetworkInfo defaultInstance = deviceNetworkInfo;
                if (deviceNetworkInfo == null) {
                    defaultInstance = DeviceNetworkInfo.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setInfo(DeviceNetworkInfo deviceNetworkInfo) {
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceNetworkInfo.getClass();
                    this.info_ = deviceNetworkInfo;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(deviceNetworkInfo);
                }
                return this;
            }

            public Builder setInfo(DeviceNetworkInfo.Builder builder) {
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.info_ = builder.m4355build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m4355build());
                }
                return this;
            }

            public Builder mergeInfo(DeviceNetworkInfo deviceNetworkInfo) {
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 == null) {
                    DeviceNetworkInfo deviceNetworkInfo2 = this.info_;
                    if (deviceNetworkInfo2 != null) {
                        this.info_ = DeviceNetworkInfo.newBuilder(deviceNetworkInfo2).mergeFrom(deviceNetworkInfo).m4354buildPartial();
                    } else {
                        this.info_ = deviceNetworkInfo;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(deviceNetworkInfo);
                }
                return this;
            }

            public Builder clearInfo() {
                if (this.infoBuilder_ == null) {
                    this.info_ = null;
                    onChanged();
                } else {
                    this.info_ = null;
                    this.infoBuilder_ = null;
                }
                return this;
            }

            public DeviceNetworkInfo.Builder getInfoBuilder() {
                onChanged();
                return getInfoFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkResultOrBuilder
            public DeviceNetworkInfoOrBuilder getInfoOrBuilder() {
                SingleFieldBuilderV3<DeviceNetworkInfo, DeviceNetworkInfo.Builder, DeviceNetworkInfoOrBuilder> singleFieldBuilderV3 = this.infoBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DeviceNetworkInfoOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                DeviceNetworkInfo deviceNetworkInfo = this.info_;
                DeviceNetworkInfo defaultInstance = deviceNetworkInfo;
                if (deviceNetworkInfo == null) {
                    defaultInstance = DeviceNetworkInfo.getDefaultInstance();
                }
                return defaultInstance;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4144setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4143mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private CreateDeviceNetworkResult(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private CreateDeviceNetworkResult() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private CreateDeviceNetworkResult(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.result_ = codedInputStream.readInt32();
                                } else if (tag == 18) {
                                    DeviceNetworkInfo.Builder builderM4319toBuilder = null;
                                    DeviceNetworkInfo deviceNetworkInfo = this.info_;
                                    builderM4319toBuilder = deviceNetworkInfo != null ? deviceNetworkInfo.m4319toBuilder() : builderM4319toBuilder;
                                    DeviceNetworkInfo.Builder builder = builderM4319toBuilder;
                                    DeviceNetworkInfo deviceNetworkInfo2 = (DeviceNetworkInfo) codedInputStream.readMessage(DeviceNetworkInfo.parser(), extensionRegistryLite);
                                    this.info_ = deviceNetworkInfo2;
                                    if (builder != null) {
                                        DeviceNetworkInfo.Builder builder2 = builderM4319toBuilder;
                                        builder2.mergeFrom(deviceNetworkInfo2);
                                        this.info_ = builder2.m4354buildPartial();
                                    }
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
            return DeviceGateway.internal_static_autel_protocol_CreateDeviceNetworkResult_descriptor;
        }

        public static CreateDeviceNetworkResult parseFrom(ByteBuffer byteBuffer) {
            return (CreateDeviceNetworkResult) PARSER.parseFrom(byteBuffer);
        }

        public static CreateDeviceNetworkResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (CreateDeviceNetworkResult) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static CreateDeviceNetworkResult parseFrom(ByteString byteString) {
            return (CreateDeviceNetworkResult) PARSER.parseFrom(byteString);
        }

        public static CreateDeviceNetworkResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (CreateDeviceNetworkResult) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CreateDeviceNetworkResult parseFrom(byte[] bArr) {
            return (CreateDeviceNetworkResult) PARSER.parseFrom(bArr);
        }

        public static CreateDeviceNetworkResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (CreateDeviceNetworkResult) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static CreateDeviceNetworkResult parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CreateDeviceNetworkResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CreateDeviceNetworkResult parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CreateDeviceNetworkResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CreateDeviceNetworkResult parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CreateDeviceNetworkResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4123toBuilder();
        }

        public static Builder newBuilder(CreateDeviceNetworkResult createDeviceNetworkResult) {
            return DEFAULT_INSTANCE.m4123toBuilder().mergeFrom(createDeviceNetworkResult);
        }

        public static CreateDeviceNetworkResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CreateDeviceNetworkResult> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new CreateDeviceNetworkResult();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_CreateDeviceNetworkResult_fieldAccessorTable.ensureFieldAccessorsInitialized(CreateDeviceNetworkResult.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkResultOrBuilder
        public int getResult() {
            return this.result_;
        }

        @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkResultOrBuilder
        public boolean hasInfo() {
            return this.info_ != null;
        }

        @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkResultOrBuilder
        public DeviceNetworkInfo getInfo() {
            DeviceNetworkInfo deviceNetworkInfo = this.info_;
            DeviceNetworkInfo defaultInstance = deviceNetworkInfo;
            if (deviceNetworkInfo == null) {
                defaultInstance = DeviceNetworkInfo.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.DeviceGateway.CreateDeviceNetworkResultOrBuilder
        public DeviceNetworkInfoOrBuilder getInfoOrBuilder() {
            return getInfo();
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
            int i = this.result_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (this.info_ != null) {
                codedOutputStream.writeMessage(2, getInfo());
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            int i2 = this.result_;
            if (i2 != 0) {
                iComputeMessageSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            if (this.info_ != null) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(2, getInfo()) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CreateDeviceNetworkResult)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            CreateDeviceNetworkResult createDeviceNetworkResult = (CreateDeviceNetworkResult) obj;
            if (getResult() == createDeviceNetworkResult.getResult() && hasInfo() == createDeviceNetworkResult.hasInfo()) {
                return (!hasInfo() || getInfo().equals(createDeviceNetworkResult.getInfo())) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) createDeviceNetworkResult).unknownFields);
            }
            return false;
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int result = getResult() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
            if (hasInfo()) {
                result = getInfo().hashCode() + b.a(result, 37, 2, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (result * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4124newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4123toBuilder() {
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
        public Builder m4120newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<CreateDeviceNetworkResult> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public CreateDeviceNetworkResult m4126getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$CreateDeviceNetworkResultOrBuilder.class */
    public interface CreateDeviceNetworkResultOrBuilder extends MessageOrBuilder {
        int getResult();

        boolean hasInfo();

        DeviceNetworkInfo getInfo();

        DeviceNetworkInfoOrBuilder getInfoOrBuilder();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DEVICE_AIRCRAFT_NODE_TYPE.class */
    public enum DEVICE_AIRCRAFT_NODE_TYPE implements ProtocolMessageEnum {
        AIRCRAFT_NODE_NOT_CONTROL(0),
        AIRCRAFT_NODE_CONTROL(1),
        UNRECOGNIZED(-1);

        public static final int AIRCRAFT_NODE_NOT_CONTROL_VALUE = 0;
        public static final int AIRCRAFT_NODE_CONTROL_VALUE = 1;
        private static final Internal.EnumLiteMap<DEVICE_AIRCRAFT_NODE_TYPE> internalValueMap = new Internal.EnumLiteMap<DEVICE_AIRCRAFT_NODE_TYPE>() { // from class: autel.protocol.DeviceGateway.DEVICE_AIRCRAFT_NODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DEVICE_AIRCRAFT_NODE_TYPE m4167findValueByNumber(int i) {
                return DEVICE_AIRCRAFT_NODE_TYPE.forNumber(i);
            }
        };
        private static final DEVICE_AIRCRAFT_NODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static DEVICE_AIRCRAFT_NODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static DEVICE_AIRCRAFT_NODE_TYPE forNumber(int i) {
            if (i == 0) {
                return AIRCRAFT_NODE_NOT_CONTROL;
            }
            if (i != 1) {
                return null;
            }
            return AIRCRAFT_NODE_CONTROL;
        }

        public static Internal.EnumLiteMap<DEVICE_AIRCRAFT_NODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DeviceGateway.getDescriptor().getEnumTypes().get(1);
        }

        public static DEVICE_AIRCRAFT_NODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DEVICE_AIRCRAFT_NODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DEVICE_NETWORK_STATUS.class */
    public enum DEVICE_NETWORK_STATUS implements ProtocolMessageEnum {
        DEVICE_NETWORK_STATUS_UNKNOW(0),
        DEVICE_NETWORK_STATUS_STARTED(1),
        DEVICE_NETWORK_STATUS_SUCCESSED(2),
        DEVICE_NETWORK_STATUS_TIMEOUT(3),
        DEVICE_NETWORK_STATUS_DISMISS(4),
        DEVICE_NETWORK_STATUS_OUT_GROUP(5),
        UNRECOGNIZED(-1);

        public static final int DEVICE_NETWORK_STATUS_UNKNOW_VALUE = 0;
        public static final int DEVICE_NETWORK_STATUS_STARTED_VALUE = 1;
        public static final int DEVICE_NETWORK_STATUS_SUCCESSED_VALUE = 2;
        public static final int DEVICE_NETWORK_STATUS_TIMEOUT_VALUE = 3;
        public static final int DEVICE_NETWORK_STATUS_DISMISS_VALUE = 4;
        public static final int DEVICE_NETWORK_STATUS_OUT_GROUP_VALUE = 5;
        private static final Internal.EnumLiteMap<DEVICE_NETWORK_STATUS> internalValueMap = new Internal.EnumLiteMap<DEVICE_NETWORK_STATUS>() { // from class: autel.protocol.DeviceGateway.DEVICE_NETWORK_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DEVICE_NETWORK_STATUS m4169findValueByNumber(int i) {
                return DEVICE_NETWORK_STATUS.forNumber(i);
            }
        };
        private static final DEVICE_NETWORK_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static DEVICE_NETWORK_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static DEVICE_NETWORK_STATUS forNumber(int i) {
            switch (i) {
                case 0:
                    return DEVICE_NETWORK_STATUS_UNKNOW;
                case 1:
                    return DEVICE_NETWORK_STATUS_STARTED;
                case 2:
                    return DEVICE_NETWORK_STATUS_SUCCESSED;
                case 3:
                    return DEVICE_NETWORK_STATUS_TIMEOUT;
                case 4:
                    return DEVICE_NETWORK_STATUS_DISMISS;
                case 5:
                    return DEVICE_NETWORK_STATUS_OUT_GROUP;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DEVICE_NETWORK_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DeviceGateway.getDescriptor().getEnumTypes().get(3);
        }

        public static DEVICE_NETWORK_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DEVICE_NETWORK_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DEVICE_NET_NODE_TYPE.class */
    public enum DEVICE_NET_NODE_TYPE implements ProtocolMessageEnum {
        NET_WORK_NODE_ROOT(0),
        NET_WORK_NODE_CENTER(1),
        NET_WORK_NODE_LEAF(2),
        UNRECOGNIZED(-1);

        public static final int NET_WORK_NODE_ROOT_VALUE = 0;
        public static final int NET_WORK_NODE_CENTER_VALUE = 1;
        public static final int NET_WORK_NODE_LEAF_VALUE = 2;
        private static final Internal.EnumLiteMap<DEVICE_NET_NODE_TYPE> internalValueMap = new Internal.EnumLiteMap<DEVICE_NET_NODE_TYPE>() { // from class: autel.protocol.DeviceGateway.DEVICE_NET_NODE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DEVICE_NET_NODE_TYPE m4171findValueByNumber(int i) {
                return DEVICE_NET_NODE_TYPE.forNumber(i);
            }
        };
        private static final DEVICE_NET_NODE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static DEVICE_NET_NODE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static DEVICE_NET_NODE_TYPE forNumber(int i) {
            if (i == 0) {
                return NET_WORK_NODE_ROOT;
            }
            if (i == 1) {
                return NET_WORK_NODE_CENTER;
            }
            if (i != 2) {
                return null;
            }
            return NET_WORK_NODE_LEAF;
        }

        public static Internal.EnumLiteMap<DEVICE_NET_NODE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DeviceGateway.getDescriptor().getEnumTypes().get(0);
        }

        public static DEVICE_NET_NODE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DEVICE_NET_NODE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DEVICE_PRODUCT_TYPE.class */
    public enum DEVICE_PRODUCT_TYPE implements ProtocolMessageEnum {
        DEVICE_PRODUCT_INVALID(0),
        DEVICE_PRODUCT_AIRCRAFT(1),
        DEVICE_PRODUCT_RC(2),
        UNRECOGNIZED(-1);

        public static final int DEVICE_PRODUCT_INVALID_VALUE = 0;
        public static final int DEVICE_PRODUCT_AIRCRAFT_VALUE = 1;
        public static final int DEVICE_PRODUCT_RC_VALUE = 2;
        private static final Internal.EnumLiteMap<DEVICE_PRODUCT_TYPE> internalValueMap = new Internal.EnumLiteMap<DEVICE_PRODUCT_TYPE>() { // from class: autel.protocol.DeviceGateway.DEVICE_PRODUCT_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DEVICE_PRODUCT_TYPE m4173findValueByNumber(int i) {
                return DEVICE_PRODUCT_TYPE.forNumber(i);
            }
        };
        private static final DEVICE_PRODUCT_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static DEVICE_PRODUCT_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static DEVICE_PRODUCT_TYPE forNumber(int i) {
            if (i == 0) {
                return DEVICE_PRODUCT_INVALID;
            }
            if (i == 1) {
                return DEVICE_PRODUCT_AIRCRAFT;
            }
            if (i != 2) {
                return null;
            }
            return DEVICE_PRODUCT_RC;
        }

        public static Internal.EnumLiteMap<DEVICE_PRODUCT_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DeviceGateway.getDescriptor().getEnumTypes().get(2);
        }

        public static DEVICE_PRODUCT_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DEVICE_PRODUCT_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceInfo.class */
    public static final class DeviceInfo extends GeneratedMessageV3 implements DeviceInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DEVICEID_FIELD_NUMBER = 1;
        public static final int DEVICENAME_FIELD_NUMBER = 2;
        public static final int IPADDRESS_FIELD_NUMBER = 3;
        public static final int DEVICETYPE_FIELD_NUMBER = 4;
        public static final int GROUPID_FIELD_NUMBER = 5;
        public static final int NETWORKNODETYPE_FIELD_NUMBER = 6;
        public static final int BIZNODETYPE_FIELD_NUMBER = 7;
        public static final int LOCAL_FIELD_NUMBER = 8;
        public static final int ACTIVE_FIELD_NUMBER = 9;
        public static final int ISWATCHED_FIELD_NUMBER = 10;
        private static final DeviceInfo DEFAULT_INSTANCE = new DeviceInfo();
        private static final Parser<DeviceInfo> PARSER = new AbstractParser<DeviceInfo>() { // from class: autel.protocol.DeviceGateway.DeviceInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceInfo m4182parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object deviceID_;
        private volatile Object deviceName_;
        private volatile Object ipAddress_;
        private int deviceType_;
        private long groupID_;
        private int networkNodeType_;
        private int bizNodeType_;
        private int local_;
        private int active_;
        private int isWatched_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceInfoOrBuilder {
            private Object deviceID_;
            private Object deviceName_;
            private Object ipAddress_;
            private int deviceType_;
            private long groupID_;
            private int networkNodeType_;
            private int bizNodeType_;
            private int local_;
            private int active_;
            private int isWatched_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_DeviceInfo_descriptor;
            }

            private Builder() {
                this.deviceID_ = "";
                this.deviceName_ = "";
                this.ipAddress_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.deviceID_ = "";
                this.deviceName_ = "";
                this.ipAddress_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_DeviceInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4215clear() {
                super.clear();
                this.deviceID_ = "";
                this.deviceName_ = "";
                this.ipAddress_ = "";
                this.deviceType_ = 0;
                this.groupID_ = DeviceInfo.serialVersionUID;
                this.networkNodeType_ = 0;
                this.bizNodeType_ = 0;
                this.local_ = 0;
                this.active_ = 0;
                this.isWatched_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_DeviceInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInfo m4217getDefaultInstanceForType() {
                return DeviceInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInfo m4214build() throws UninitializedMessageException {
                DeviceInfo deviceInfoM4213buildPartial = m4213buildPartial();
                if (deviceInfoM4213buildPartial.isInitialized()) {
                    return deviceInfoM4213buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(deviceInfoM4213buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInfo m4213buildPartial() {
                DeviceInfo deviceInfo = new DeviceInfo(this);
                deviceInfo.deviceID_ = this.deviceID_;
                deviceInfo.deviceName_ = this.deviceName_;
                deviceInfo.ipAddress_ = this.ipAddress_;
                deviceInfo.deviceType_ = this.deviceType_;
                deviceInfo.groupID_ = this.groupID_;
                deviceInfo.networkNodeType_ = this.networkNodeType_;
                deviceInfo.bizNodeType_ = this.bizNodeType_;
                deviceInfo.local_ = this.local_;
                deviceInfo.active_ = this.active_;
                deviceInfo.isWatched_ = this.isWatched_;
                onBuilt();
                return deviceInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4220clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4204setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4203clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4202clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4201setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4200addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4209mergeFrom(Message message) {
                if (message instanceof DeviceInfo) {
                    return mergeFrom((DeviceInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceInfo deviceInfo) {
                if (deviceInfo == DeviceInfo.getDefaultInstance()) {
                    return this;
                }
                if (!deviceInfo.getDeviceID().isEmpty()) {
                    this.deviceID_ = deviceInfo.deviceID_;
                    onChanged();
                }
                if (!deviceInfo.getDeviceName().isEmpty()) {
                    this.deviceName_ = deviceInfo.deviceName_;
                    onChanged();
                }
                if (!deviceInfo.getIpAddress().isEmpty()) {
                    this.ipAddress_ = deviceInfo.ipAddress_;
                    onChanged();
                }
                if (deviceInfo.getDeviceType() != 0) {
                    setDeviceType(deviceInfo.getDeviceType());
                }
                if (deviceInfo.getGroupID() != DeviceInfo.serialVersionUID) {
                    setGroupID(deviceInfo.getGroupID());
                }
                if (deviceInfo.getNetworkNodeType() != 0) {
                    setNetworkNodeType(deviceInfo.getNetworkNodeType());
                }
                if (deviceInfo.getBizNodeType() != 0) {
                    setBizNodeType(deviceInfo.getBizNodeType());
                }
                if (deviceInfo.getLocal() != 0) {
                    setLocal(deviceInfo.getLocal());
                }
                if (deviceInfo.getActive() != 0) {
                    setActive(deviceInfo.getActive());
                }
                if (deviceInfo.getIsWatched() != 0) {
                    setIsWatched(deviceInfo.getIsWatched());
                }
                m4198mergeUnknownFields(((GeneratedMessageV3) deviceInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4218mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DeviceInfo deviceInfo = null;
                try {
                    try {
                        deviceInfo = (DeviceInfo) DeviceInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw deviceInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DeviceInfo) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public String getDeviceID() {
                Object obj = this.deviceID_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.deviceID_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public ByteString getDeviceIDBytes() {
                Object obj = this.deviceID_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceID_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDeviceID(String str) {
                str.getClass();
                this.deviceID_ = str;
                onChanged();
                return this;
            }

            public Builder clearDeviceID() {
                this.deviceID_ = DeviceInfo.getDefaultInstance().getDeviceID();
                onChanged();
                return this;
            }

            public Builder setDeviceIDBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.deviceID_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public String getDeviceName() {
                Object obj = this.deviceName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.deviceName_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public ByteString getDeviceNameBytes() {
                Object obj = this.deviceName_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDeviceName(String str) {
                str.getClass();
                this.deviceName_ = str;
                onChanged();
                return this;
            }

            public Builder clearDeviceName() {
                this.deviceName_ = DeviceInfo.getDefaultInstance().getDeviceName();
                onChanged();
                return this;
            }

            public Builder setDeviceNameBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.deviceName_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public String getIpAddress() {
                Object obj = this.ipAddress_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.ipAddress_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public ByteString getIpAddressBytes() {
                Object obj = this.ipAddress_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.ipAddress_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setIpAddress(String str) {
                str.getClass();
                this.ipAddress_ = str;
                onChanged();
                return this;
            }

            public Builder clearIpAddress() {
                this.ipAddress_ = DeviceInfo.getDefaultInstance().getIpAddress();
                onChanged();
                return this;
            }

            public Builder setIpAddressBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.ipAddress_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public int getDeviceType() {
                return this.deviceType_;
            }

            public Builder setDeviceType(int i) {
                this.deviceType_ = i;
                onChanged();
                return this;
            }

            public Builder clearDeviceType() {
                this.deviceType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public long getGroupID() {
                return this.groupID_;
            }

            public Builder setGroupID(long j) {
                this.groupID_ = j;
                onChanged();
                return this;
            }

            public Builder clearGroupID() {
                this.groupID_ = DeviceInfo.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public int getNetworkNodeType() {
                return this.networkNodeType_;
            }

            public Builder setNetworkNodeType(int i) {
                this.networkNodeType_ = i;
                onChanged();
                return this;
            }

            public Builder clearNetworkNodeType() {
                this.networkNodeType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public int getBizNodeType() {
                return this.bizNodeType_;
            }

            public Builder setBizNodeType(int i) {
                this.bizNodeType_ = i;
                onChanged();
                return this;
            }

            public Builder clearBizNodeType() {
                this.bizNodeType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public int getLocal() {
                return this.local_;
            }

            public Builder setLocal(int i) {
                this.local_ = i;
                onChanged();
                return this;
            }

            public Builder clearLocal() {
                this.local_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public int getActive() {
                return this.active_;
            }

            public Builder setActive(int i) {
                this.active_ = i;
                onChanged();
                return this;
            }

            public Builder clearActive() {
                this.active_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
            public int getIsWatched() {
                return this.isWatched_;
            }

            public Builder setIsWatched(int i) {
                this.isWatched_ = i;
                onChanged();
                return this;
            }

            public Builder clearIsWatched() {
                this.isWatched_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4199setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4198mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DeviceInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.deviceID_ = "";
            this.deviceName_ = "";
            this.ipAddress_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DeviceInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            switch (tag) {
                                case 0:
                                    break;
                                case 10:
                                    this.deviceID_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 18:
                                    this.deviceName_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 26:
                                    this.ipAddress_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 32:
                                    this.deviceType_ = codedInputStream.readInt32();
                                    continue;
                                case 40:
                                    this.groupID_ = codedInputStream.readInt64();
                                    continue;
                                case 48:
                                    this.networkNodeType_ = codedInputStream.readInt32();
                                    continue;
                                case INERTIAL_CARRIER_VALUE:
                                    this.bizNodeType_ = codedInputStream.readInt32();
                                    continue;
                                case 64:
                                    this.local_ = codedInputStream.readInt32();
                                    continue;
                                case 72:
                                    this.active_ = codedInputStream.readInt32();
                                    continue;
                                case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                    this.isWatched_ = codedInputStream.readInt32();
                                    continue;
                                default:
                                    if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                        break;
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
            return DeviceGateway.internal_static_autel_protocol_DeviceInfo_descriptor;
        }

        public static DeviceInfo parseFrom(ByteBuffer byteBuffer) {
            return (DeviceInfo) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(ByteString byteString) {
            return (DeviceInfo) PARSER.parseFrom(byteString);
        }

        public static DeviceInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(byte[] bArr) {
            return (DeviceInfo) PARSER.parseFrom(bArr);
        }

        public static DeviceInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4178toBuilder();
        }

        public static Builder newBuilder(DeviceInfo deviceInfo) {
            return DEFAULT_INSTANCE.m4178toBuilder().mergeFrom(deviceInfo);
        }

        public static DeviceInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_DeviceInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceInfo.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public String getDeviceID() {
            Object obj = this.deviceID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceID_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public ByteString getDeviceIDBytes() {
            Object obj = this.deviceID_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceID_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public String getDeviceName() {
            Object obj = this.deviceName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public ByteString getDeviceNameBytes() {
            Object obj = this.deviceName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public String getIpAddress() {
            Object obj = this.ipAddress_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.ipAddress_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public ByteString getIpAddressBytes() {
            Object obj = this.ipAddress_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.ipAddress_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public long getGroupID() {
            return this.groupID_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public int getNetworkNodeType() {
            return this.networkNodeType_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public int getBizNodeType() {
            return this.bizNodeType_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public int getLocal() {
            return this.local_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public int getActive() {
            return this.active_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoOrBuilder
        public int getIsWatched() {
            return this.isWatched_;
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

        /* JADX WARN: Multi-variable type inference failed */
        public void writeTo(CodedOutputStream codedOutputStream) {
            Object obj;
            if (!GeneratedMessageV3.isStringEmpty(this.deviceID_)) {
                obj = this.deviceID_;
                GeneratedMessageV3.writeString(codedOutputStream, 1, obj);
            }
            int i = obj;
            if (!GeneratedMessageV3.isStringEmpty(this.deviceName_)) {
                Object obj2 = this.deviceName_;
                GeneratedMessageV3.writeString(codedOutputStream, 2, obj2);
                i = obj2;
            }
            int i2 = i;
            if (!GeneratedMessageV3.isStringEmpty(this.ipAddress_)) {
                Object obj3 = this.ipAddress_;
                GeneratedMessageV3.writeString(codedOutputStream, 3, obj3);
                i2 = obj3;
            }
            int i3 = this.deviceType_;
            int i4 = i2;
            if (i3 != 0) {
                int i5 = i3;
                codedOutputStream.writeInt32(4, i5 == true ? 1 : 0);
                i4 = i5;
            }
            long j = this.groupID_;
            if (j != serialVersionUID) {
                codedOutputStream.writeInt64(5, j);
            }
            int i6 = this.networkNodeType_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(6, i6);
            }
            int i7 = this.bizNodeType_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(7, i7);
            }
            int i8 = this.local_;
            if (i8 != 0) {
                codedOutputStream.writeInt32(8, i8);
            }
            int i9 = this.active_;
            if (i9 != 0) {
                codedOutputStream.writeInt32(9, i9);
            }
            int i10 = this.isWatched_;
            if (i10 != 0) {
                codedOutputStream.writeInt32(10, i10);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int getSerializedSize() {
            Object obj;
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.deviceID_)) {
                obj = this.deviceID_;
                iComputeInt32Size = GeneratedMessageV3.computeStringSize(1, obj) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.deviceName_)) {
                obj = this.deviceName_;
                iComputeInt32Size += GeneratedMessageV3.computeStringSize(2, obj);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.ipAddress_)) {
                obj = this.ipAddress_;
                iComputeInt32Size += GeneratedMessageV3.computeStringSize(3, obj);
            }
            int i2 = this.deviceType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i2) + iComputeInt32Size;
            }
            long j = obj;
            if (this.groupID_ != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeInt64Size(5, j) + iComputeInt32Size;
            }
            int i3 = this.networkNodeType_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(6, i3) + iComputeInt32Size;
            }
            int i4 = this.bizNodeType_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(7, i4) + iComputeInt32Size;
            }
            int i5 = this.local_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(8, i5) + iComputeInt32Size;
            }
            int i6 = this.active_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(9, i6) + iComputeInt32Size;
            }
            int i7 = this.isWatched_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(10, i7) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceInfo deviceInfo = (DeviceInfo) obj;
            return getDeviceID().equals(deviceInfo.getDeviceID()) && getDeviceName().equals(deviceInfo.getDeviceName()) && getIpAddress().equals(deviceInfo.getIpAddress()) && getDeviceType() == deviceInfo.getDeviceType() && getGroupID() == deviceInfo.getGroupID() && getNetworkNodeType() == deviceInfo.getNetworkNodeType() && getBizNodeType() == deviceInfo.getBizNodeType() && getLocal() == deviceInfo.getLocal() && getActive() == deviceInfo.getActive() && getIsWatched() == deviceInfo.getIsWatched() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) deviceInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getIsWatched() + ((((getActive() + ((((getLocal() + ((((getBizNodeType() + ((((getNetworkNodeType() + ((((Internal.hashLong(getGroupID()) + ((((getDeviceType() + ((((getIpAddress().hashCode() + ((((getDeviceName().hashCode() + ((((getDeviceID().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4179newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4178toBuilder() {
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
        public Builder m4175newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DeviceInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeviceInfo m4181getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceInfoList.class */
    public static final class DeviceInfoList extends GeneratedMessageV3 implements DeviceInfoListOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DEVICEINFO_FIELD_NUMBER = 1;
        private static final DeviceInfoList DEFAULT_INSTANCE = new DeviceInfoList();
        private static final Parser<DeviceInfoList> PARSER = new AbstractParser<DeviceInfoList>() { // from class: autel.protocol.DeviceGateway.DeviceInfoList.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceInfoList m4229parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceInfoList(codedInputStream, extensionRegistryLite);
            }
        };
        private List<DeviceInfo> deviceInfo_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceInfoList$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceInfoListOrBuilder {
            private int bitField0_;
            private List<DeviceInfo> deviceInfo_;
            private RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> deviceInfoBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_DeviceInfoList_descriptor;
            }

            private Builder() {
                this.deviceInfo_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.deviceInfo_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getDeviceInfoFieldBuilder();
                }
            }

            private void ensureDeviceInfoIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.deviceInfo_ = new ArrayList(this.deviceInfo_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> getDeviceInfoFieldBuilder() {
                if (this.deviceInfoBuilder_ == null) {
                    this.deviceInfoBuilder_ = new RepeatedFieldBuilderV3<>(this.deviceInfo_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.deviceInfo_ = null;
                }
                return this.deviceInfoBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_DeviceInfoList_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceInfoList.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4262clear() {
                super.clear();
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.deviceInfo_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_DeviceInfoList_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInfoList m4264getDefaultInstanceForType() {
                return DeviceInfoList.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInfoList m4261build() throws UninitializedMessageException {
                DeviceInfoList deviceInfoListM4260buildPartial = m4260buildPartial();
                if (deviceInfoListM4260buildPartial.isInitialized()) {
                    return deviceInfoListM4260buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(deviceInfoListM4260buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInfoList m4260buildPartial() {
                DeviceInfoList deviceInfoList = new DeviceInfoList(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.deviceInfo_ = Collections.unmodifiableList(this.deviceInfo_);
                        this.bitField0_ &= -2;
                    }
                    deviceInfoList.deviceInfo_ = this.deviceInfo_;
                } else {
                    deviceInfoList.deviceInfo_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return deviceInfoList;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4267clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4251setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4250clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4249clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4248setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4247addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4256mergeFrom(Message message) {
                if (message instanceof DeviceInfoList) {
                    return mergeFrom((DeviceInfoList) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceInfoList deviceInfoList) {
                if (deviceInfoList == DeviceInfoList.getDefaultInstance()) {
                    return this;
                }
                if (this.deviceInfoBuilder_ == null) {
                    if (!deviceInfoList.deviceInfo_.isEmpty()) {
                        if (this.deviceInfo_.isEmpty()) {
                            this.deviceInfo_ = deviceInfoList.deviceInfo_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureDeviceInfoIsMutable();
                            this.deviceInfo_.addAll(deviceInfoList.deviceInfo_);
                        }
                        onChanged();
                    }
                } else if (!deviceInfoList.deviceInfo_.isEmpty()) {
                    if (this.deviceInfoBuilder_.isEmpty()) {
                        this.deviceInfoBuilder_.dispose();
                        this.deviceInfoBuilder_ = null;
                        this.deviceInfo_ = deviceInfoList.deviceInfo_;
                        this.bitField0_ &= -2;
                        this.deviceInfoBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getDeviceInfoFieldBuilder() : null;
                    } else {
                        this.deviceInfoBuilder_.addAllMessages(deviceInfoList.deviceInfo_);
                    }
                }
                m4245mergeUnknownFields(((GeneratedMessageV3) deviceInfoList).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4265mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DeviceInfoList deviceInfoList = null;
                try {
                    try {
                        deviceInfoList = (DeviceInfoList) DeviceInfoList.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw deviceInfoList.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DeviceInfoList) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoListOrBuilder
            public List<DeviceInfo> getDeviceInfoList() {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.deviceInfo_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoListOrBuilder
            public int getDeviceInfoCount() {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                return repeatedFieldBuilderV3 == null ? this.deviceInfo_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoListOrBuilder
            public DeviceInfo getDeviceInfo(int i) {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                return repeatedFieldBuilderV3 == null ? this.deviceInfo_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setDeviceInfo(int i, DeviceInfo deviceInfo) {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    deviceInfo.getClass();
                    ensureDeviceInfoIsMutable();
                    this.deviceInfo_.set(i, deviceInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, deviceInfo);
                }
                return this;
            }

            public Builder setDeviceInfo(int i, DeviceInfo.Builder builder) {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDeviceInfoIsMutable();
                    this.deviceInfo_.set(i, builder.m4214build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m4214build());
                }
                return this;
            }

            public Builder addDeviceInfo(DeviceInfo deviceInfo) {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    deviceInfo.getClass();
                    ensureDeviceInfoIsMutable();
                    this.deviceInfo_.add(deviceInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(deviceInfo);
                }
                return this;
            }

            public Builder addDeviceInfo(int i, DeviceInfo deviceInfo) {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    deviceInfo.getClass();
                    ensureDeviceInfoIsMutable();
                    this.deviceInfo_.add(i, deviceInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, deviceInfo);
                }
                return this;
            }

            public Builder addDeviceInfo(DeviceInfo.Builder builder) {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDeviceInfoIsMutable();
                    this.deviceInfo_.add(builder.m4214build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m4214build());
                }
                return this;
            }

            public Builder addDeviceInfo(int i, DeviceInfo.Builder builder) {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDeviceInfoIsMutable();
                    this.deviceInfo_.add(i, builder.m4214build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m4214build());
                }
                return this;
            }

            public Builder addAllDeviceInfo(Iterable<? extends DeviceInfo> iterable) {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDeviceInfoIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.deviceInfo_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearDeviceInfo() {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.deviceInfo_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeDeviceInfo(int i) {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDeviceInfoIsMutable();
                    this.deviceInfo_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public DeviceInfo.Builder getDeviceInfoBuilder(int i) {
                return getDeviceInfoFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoListOrBuilder
            public DeviceInfoOrBuilder getDeviceInfoOrBuilder(int i) {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                return repeatedFieldBuilderV3 == null ? this.deviceInfo_.get(i) : (DeviceInfoOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.DeviceGateway.DeviceInfoListOrBuilder
            public List<? extends DeviceInfoOrBuilder> getDeviceInfoOrBuilderList() {
                RepeatedFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> repeatedFieldBuilderV3 = this.deviceInfoBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.deviceInfo_);
            }

            public DeviceInfo.Builder addDeviceInfoBuilder() {
                return getDeviceInfoFieldBuilder().addBuilder(DeviceInfo.getDefaultInstance());
            }

            public DeviceInfo.Builder addDeviceInfoBuilder(int i) {
                return getDeviceInfoFieldBuilder().addBuilder(i, DeviceInfo.getDefaultInstance());
            }

            public List<DeviceInfo.Builder> getDeviceInfoBuilderList() {
                return getDeviceInfoFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4246setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4245mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DeviceInfoList(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceInfoList() {
            this.memoizedIsInitialized = (byte) -1;
            this.deviceInfo_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DeviceInfoList(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            boolean z = false;
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (true) {
                UninitializedMessageException tag = z2;
                if (tag != 0) {
                    break;
                }
                try {
                    try {
                        try {
                            try {
                                tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        if (!(z & true)) {
                                            boolean z3 = z;
                                            this.deviceInfo_ = new ArrayList();
                                            z = z3 | true;
                                        }
                                        this.deviceInfo_.add((DeviceInfo) codedInputStream.readMessage(DeviceInfo.parser(), extensionRegistryLite));
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e) {
                                throw tag.setUnfinishedMessage(e);
                            }
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z & true) {
                        this.deviceInfo_ = Collections.unmodifiableList(this.deviceInfo_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.deviceInfo_ = Collections.unmodifiableList(this.deviceInfo_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceGateway.internal_static_autel_protocol_DeviceInfoList_descriptor;
        }

        public static DeviceInfoList parseFrom(ByteBuffer byteBuffer) {
            return (DeviceInfoList) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceInfoList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceInfoList) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceInfoList parseFrom(ByteString byteString) {
            return (DeviceInfoList) PARSER.parseFrom(byteString);
        }

        public static DeviceInfoList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceInfoList) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceInfoList parseFrom(byte[] bArr) {
            return (DeviceInfoList) PARSER.parseFrom(bArr);
        }

        public static DeviceInfoList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceInfoList) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceInfoList parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceInfoList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceInfoList parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceInfoList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceInfoList parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceInfoList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4225toBuilder();
        }

        public static Builder newBuilder(DeviceInfoList deviceInfoList) {
            return DEFAULT_INSTANCE.m4225toBuilder().mergeFrom(deviceInfoList);
        }

        public static DeviceInfoList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceInfoList> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceInfoList();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_DeviceInfoList_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceInfoList.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoListOrBuilder
        public List<DeviceInfo> getDeviceInfoList() {
            return this.deviceInfo_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoListOrBuilder
        public List<? extends DeviceInfoOrBuilder> getDeviceInfoOrBuilderList() {
            return this.deviceInfo_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoListOrBuilder
        public int getDeviceInfoCount() {
            return this.deviceInfo_.size();
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoListOrBuilder
        public DeviceInfo getDeviceInfo(int i) {
            return this.deviceInfo_.get(i);
        }

        @Override // autel.protocol.DeviceGateway.DeviceInfoListOrBuilder
        public DeviceInfoOrBuilder getDeviceInfoOrBuilder(int i) {
            return this.deviceInfo_.get(i);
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
            for (int i = 0; i < this.deviceInfo_.size(); i++) {
                codedOutputStream.writeMessage(1, this.deviceInfo_.get(i));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.deviceInfo_.size(); i2++) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(1, this.deviceInfo_.get(i2)) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceInfoList)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceInfoList deviceInfoList = (DeviceInfoList) obj;
            return getDeviceInfoList().equals(deviceInfoList.getDeviceInfoList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) deviceInfoList).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getDeviceInfoCount() > 0) {
                iHashCode = getDeviceInfoList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4226newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4225toBuilder() {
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
        public Builder m4222newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DeviceInfoList> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeviceInfoList m4228getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceInfoListOrBuilder.class */
    public interface DeviceInfoListOrBuilder extends MessageOrBuilder {
        List<DeviceInfo> getDeviceInfoList();

        DeviceInfo getDeviceInfo(int i);

        int getDeviceInfoCount();

        List<? extends DeviceInfoOrBuilder> getDeviceInfoOrBuilderList();

        DeviceInfoOrBuilder getDeviceInfoOrBuilder(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceInfoOrBuilder.class */
    public interface DeviceInfoOrBuilder extends MessageOrBuilder {
        String getDeviceID();

        ByteString getDeviceIDBytes();

        String getDeviceName();

        ByteString getDeviceNameBytes();

        String getIpAddress();

        ByteString getIpAddressBytes();

        int getDeviceType();

        long getGroupID();

        int getNetworkNodeType();

        int getBizNodeType();

        int getLocal();

        int getActive();

        int getIsWatched();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNameRequest.class */
    public static final class DeviceNameRequest extends GeneratedMessageV3 implements DeviceNameRequestOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int VALUE_FIELD_NUMBER = 1;
        public static final int DEVICEID_FIELD_NUMBER = 2;
        private static final DeviceNameRequest DEFAULT_INSTANCE = new DeviceNameRequest();
        private static final Parser<DeviceNameRequest> PARSER = new AbstractParser<DeviceNameRequest>() { // from class: autel.protocol.DeviceGateway.DeviceNameRequest.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceNameRequest m4276parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceNameRequest(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object value_;
        private int deviceId_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNameRequest$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceNameRequestOrBuilder {
            private Object value_;
            private int deviceId_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNameRequest_descriptor;
            }

            private Builder() {
                this.value_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.value_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNameRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceNameRequest.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4309clear() {
                super.clear();
                this.value_ = "";
                this.deviceId_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNameRequest_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNameRequest m4311getDefaultInstanceForType() {
                return DeviceNameRequest.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNameRequest m4308build() throws UninitializedMessageException {
                DeviceNameRequest deviceNameRequestM4307buildPartial = m4307buildPartial();
                if (deviceNameRequestM4307buildPartial.isInitialized()) {
                    return deviceNameRequestM4307buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(deviceNameRequestM4307buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNameRequest m4307buildPartial() {
                DeviceNameRequest deviceNameRequest = new DeviceNameRequest(this);
                deviceNameRequest.value_ = this.value_;
                deviceNameRequest.deviceId_ = this.deviceId_;
                onBuilt();
                return deviceNameRequest;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4314clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4298setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4297clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4296clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4295setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4294addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4303mergeFrom(Message message) {
                if (message instanceof DeviceNameRequest) {
                    return mergeFrom((DeviceNameRequest) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceNameRequest deviceNameRequest) {
                if (deviceNameRequest == DeviceNameRequest.getDefaultInstance()) {
                    return this;
                }
                if (!deviceNameRequest.getValue().isEmpty()) {
                    this.value_ = deviceNameRequest.value_;
                    onChanged();
                }
                if (deviceNameRequest.getDeviceId() != 0) {
                    setDeviceId(deviceNameRequest.getDeviceId());
                }
                m4292mergeUnknownFields(((GeneratedMessageV3) deviceNameRequest).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4312mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DeviceNameRequest deviceNameRequest = null;
                try {
                    try {
                        deviceNameRequest = (DeviceNameRequest) DeviceNameRequest.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw deviceNameRequest.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DeviceNameRequest) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.DeviceNameRequestOrBuilder
            public String getValue() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.value_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNameRequestOrBuilder
            public ByteString getValueBytes() {
                Object obj = this.value_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.value_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setValue(String str) {
                str.getClass();
                this.value_ = str;
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.value_ = DeviceNameRequest.getDefaultInstance().getValue();
                onChanged();
                return this;
            }

            public Builder setValueBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.value_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNameRequestOrBuilder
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

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4293setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4292mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DeviceNameRequest(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceNameRequest() {
            this.memoizedIsInitialized = (byte) -1;
            this.value_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DeviceNameRequest(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                if (tag == 10) {
                                    this.value_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 16) {
                                    this.deviceId_ = codedInputStream.readInt32();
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
            return DeviceGateway.internal_static_autel_protocol_DeviceNameRequest_descriptor;
        }

        public static DeviceNameRequest parseFrom(ByteBuffer byteBuffer) {
            return (DeviceNameRequest) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceNameRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNameRequest) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceNameRequest parseFrom(ByteString byteString) {
            return (DeviceNameRequest) PARSER.parseFrom(byteString);
        }

        public static DeviceNameRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNameRequest) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceNameRequest parseFrom(byte[] bArr) {
            return (DeviceNameRequest) PARSER.parseFrom(bArr);
        }

        public static DeviceNameRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNameRequest) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceNameRequest parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceNameRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceNameRequest parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceNameRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceNameRequest parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceNameRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4272toBuilder();
        }

        public static Builder newBuilder(DeviceNameRequest deviceNameRequest) {
            return DEFAULT_INSTANCE.m4272toBuilder().mergeFrom(deviceNameRequest);
        }

        public static DeviceNameRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceNameRequest> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceNameRequest();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_DeviceNameRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceNameRequest.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.DeviceNameRequestOrBuilder
        public String getValue() {
            Object obj = this.value_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.value_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNameRequestOrBuilder
        public ByteString getValueBytes() {
            Object obj = this.value_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.value_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNameRequestOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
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
            if (!GeneratedMessageV3.isStringEmpty(this.value_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.value_);
            }
            int i = this.deviceId_;
            if (i != 0) {
                codedOutputStream.writeInt32(2, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.value_)) {
                iComputeInt32Size = GeneratedMessageV3.computeStringSize(1, this.value_) + 0;
            }
            int i2 = this.deviceId_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i2) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceNameRequest)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceNameRequest deviceNameRequest = (DeviceNameRequest) obj;
            return getValue().equals(deviceNameRequest.getValue()) && getDeviceId() == deviceNameRequest.getDeviceId() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) deviceNameRequest).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getDeviceId() + ((((getValue().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4273newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4272toBuilder() {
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
        public Builder m4269newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DeviceNameRequest> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeviceNameRequest m4275getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNameRequestOrBuilder.class */
    public interface DeviceNameRequestOrBuilder extends MessageOrBuilder {
        String getValue();

        ByteString getValueBytes();

        int getDeviceId();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNetworkInfo.class */
    public static final class DeviceNetworkInfo extends GeneratedMessageV3 implements DeviceNetworkInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int GROUPID_FIELD_NUMBER = 1;
        public static final int GROUPNAME_FIELD_NUMBER = 2;
        private static final DeviceNetworkInfo DEFAULT_INSTANCE = new DeviceNetworkInfo();
        private static final Parser<DeviceNetworkInfo> PARSER = new AbstractParser<DeviceNetworkInfo>() { // from class: autel.protocol.DeviceGateway.DeviceNetworkInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceNetworkInfo m4323parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceNetworkInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private long groupId_;
        private volatile Object groupName_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNetworkInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceNetworkInfoOrBuilder {
            private long groupId_;
            private Object groupName_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNetworkInfo_descriptor;
            }

            private Builder() {
                this.groupName_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.groupName_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNetworkInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceNetworkInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4356clear() {
                super.clear();
                this.groupId_ = DeviceNetworkInfo.serialVersionUID;
                this.groupName_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNetworkInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNetworkInfo m4358getDefaultInstanceForType() {
                return DeviceNetworkInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNetworkInfo m4355build() throws UninitializedMessageException {
                DeviceNetworkInfo deviceNetworkInfoM4354buildPartial = m4354buildPartial();
                if (deviceNetworkInfoM4354buildPartial.isInitialized()) {
                    return deviceNetworkInfoM4354buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(deviceNetworkInfoM4354buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNetworkInfo m4354buildPartial() {
                DeviceNetworkInfo deviceNetworkInfo = new DeviceNetworkInfo(this);
                deviceNetworkInfo.groupId_ = this.groupId_;
                deviceNetworkInfo.groupName_ = this.groupName_;
                onBuilt();
                return deviceNetworkInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4361clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4345setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4344clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4343clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4342setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4341addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4350mergeFrom(Message message) {
                if (message instanceof DeviceNetworkInfo) {
                    return mergeFrom((DeviceNetworkInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceNetworkInfo deviceNetworkInfo) {
                if (deviceNetworkInfo == DeviceNetworkInfo.getDefaultInstance()) {
                    return this;
                }
                if (deviceNetworkInfo.getGroupId() != DeviceNetworkInfo.serialVersionUID) {
                    setGroupId(deviceNetworkInfo.getGroupId());
                }
                if (!deviceNetworkInfo.getGroupName().isEmpty()) {
                    this.groupName_ = deviceNetworkInfo.groupName_;
                    onChanged();
                }
                m4339mergeUnknownFields(((GeneratedMessageV3) deviceNetworkInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4359mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DeviceNetworkInfo deviceNetworkInfo = null;
                try {
                    try {
                        deviceNetworkInfo = (DeviceNetworkInfo) DeviceNetworkInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw deviceNetworkInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DeviceNetworkInfo) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.DeviceNetworkInfoOrBuilder
            public long getGroupId() {
                return this.groupId_;
            }

            public Builder setGroupId(long j) {
                this.groupId_ = j;
                onChanged();
                return this;
            }

            public Builder clearGroupId() {
                this.groupId_ = DeviceNetworkInfo.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNetworkInfoOrBuilder
            public String getGroupName() {
                Object obj = this.groupName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.groupName_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNetworkInfoOrBuilder
            public ByteString getGroupNameBytes() {
                Object obj = this.groupName_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.groupName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setGroupName(String str) {
                str.getClass();
                this.groupName_ = str;
                onChanged();
                return this;
            }

            public Builder clearGroupName() {
                this.groupName_ = DeviceNetworkInfo.getDefaultInstance().getGroupName();
                onChanged();
                return this;
            }

            public Builder setGroupNameBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.groupName_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4340setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4339mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DeviceNetworkInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceNetworkInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.groupName_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DeviceNetworkInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.groupId_ = codedInputStream.readInt64();
                                } else if (tag == 18) {
                                    this.groupName_ = codedInputStream.readStringRequireUtf8();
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
            return DeviceGateway.internal_static_autel_protocol_DeviceNetworkInfo_descriptor;
        }

        public static DeviceNetworkInfo parseFrom(ByteBuffer byteBuffer) {
            return (DeviceNetworkInfo) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceNetworkInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNetworkInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceNetworkInfo parseFrom(ByteString byteString) {
            return (DeviceNetworkInfo) PARSER.parseFrom(byteString);
        }

        public static DeviceNetworkInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNetworkInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceNetworkInfo parseFrom(byte[] bArr) {
            return (DeviceNetworkInfo) PARSER.parseFrom(bArr);
        }

        public static DeviceNetworkInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNetworkInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceNetworkInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceNetworkInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceNetworkInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceNetworkInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceNetworkInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceNetworkInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4319toBuilder();
        }

        public static Builder newBuilder(DeviceNetworkInfo deviceNetworkInfo) {
            return DEFAULT_INSTANCE.m4319toBuilder().mergeFrom(deviceNetworkInfo);
        }

        public static DeviceNetworkInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceNetworkInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceNetworkInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_DeviceNetworkInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceNetworkInfo.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.DeviceNetworkInfoOrBuilder
        public long getGroupId() {
            return this.groupId_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNetworkInfoOrBuilder
        public String getGroupName() {
            Object obj = this.groupName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.groupName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNetworkInfoOrBuilder
        public ByteString getGroupNameBytes() {
            Object obj = this.groupName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.groupName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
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
            long j = this.groupId_;
            if (j != serialVersionUID) {
                codedOutputStream.writeInt64(1, j);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.groupName_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.groupName_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            long j = this.groupId_;
            if (j != serialVersionUID) {
                iComputeStringSize = CodedOutputStream.computeInt64Size(1, j) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.groupName_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.groupName_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceNetworkInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceNetworkInfo deviceNetworkInfo = (DeviceNetworkInfo) obj;
            return getGroupId() == deviceNetworkInfo.getGroupId() && getGroupName().equals(deviceNetworkInfo.getGroupName()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) deviceNetworkInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getGroupName().hashCode() + ((((Internal.hashLong(getGroupId()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4320newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4319toBuilder() {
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
        public Builder m4316newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DeviceNetworkInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeviceNetworkInfo m4322getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNetworkInfoOrBuilder.class */
    public interface DeviceNetworkInfoOrBuilder extends MessageOrBuilder {
        long getGroupId();

        String getGroupName();

        ByteString getGroupNameBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNetworkStatus.class */
    public static final class DeviceNetworkStatus extends GeneratedMessageV3 implements DeviceNetworkStatusOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int STATUS_FIELD_NUMBER = 1;
        public static final int DEVICE_FIELD_NUMBER = 2;
        private static final DeviceNetworkStatus DEFAULT_INSTANCE = new DeviceNetworkStatus();
        private static final Parser<DeviceNetworkStatus> PARSER = new AbstractParser<DeviceNetworkStatus>() { // from class: autel.protocol.DeviceGateway.DeviceNetworkStatus.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceNetworkStatus m4370parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceNetworkStatus(codedInputStream, extensionRegistryLite);
            }
        };
        private int status_;
        private DeviceInfo device_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNetworkStatus$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceNetworkStatusOrBuilder {
            private int status_;
            private DeviceInfo device_;
            private SingleFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> deviceBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNetworkStatus_descriptor;
            }

            private Builder() {
                this.status_ = 0;
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.status_ = 0;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private SingleFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> getDeviceFieldBuilder() {
                if (this.deviceBuilder_ == null) {
                    this.deviceBuilder_ = new SingleFieldBuilderV3<>(getDevice(), getParentForChildren(), isClean());
                    this.device_ = null;
                }
                return this.deviceBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNetworkStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceNetworkStatus.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4403clear() {
                super.clear();
                this.status_ = 0;
                if (this.deviceBuilder_ == null) {
                    this.device_ = null;
                } else {
                    this.device_ = null;
                    this.deviceBuilder_ = null;
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNetworkStatus_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNetworkStatus m4405getDefaultInstanceForType() {
                return DeviceNetworkStatus.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNetworkStatus m4402build() throws UninitializedMessageException {
                DeviceNetworkStatus deviceNetworkStatusM4401buildPartial = m4401buildPartial();
                if (deviceNetworkStatusM4401buildPartial.isInitialized()) {
                    return deviceNetworkStatusM4401buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(deviceNetworkStatusM4401buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNetworkStatus m4401buildPartial() {
                DeviceNetworkStatus deviceNetworkStatus = new DeviceNetworkStatus(this);
                deviceNetworkStatus.status_ = this.status_;
                SingleFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> singleFieldBuilderV3 = this.deviceBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceNetworkStatus.device_ = this.device_;
                } else {
                    deviceNetworkStatus.device_ = singleFieldBuilderV3.build();
                }
                onBuilt();
                return deviceNetworkStatus;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4408clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4392setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4391clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4390clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4389setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4388addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4397mergeFrom(Message message) {
                if (message instanceof DeviceNetworkStatus) {
                    return mergeFrom((DeviceNetworkStatus) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceNetworkStatus deviceNetworkStatus) {
                if (deviceNetworkStatus == DeviceNetworkStatus.getDefaultInstance()) {
                    return this;
                }
                if (deviceNetworkStatus.status_ != 0) {
                    setStatusValue(deviceNetworkStatus.getStatusValue());
                }
                if (deviceNetworkStatus.hasDevice()) {
                    mergeDevice(deviceNetworkStatus.getDevice());
                }
                m4386mergeUnknownFields(((GeneratedMessageV3) deviceNetworkStatus).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4406mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DeviceNetworkStatus deviceNetworkStatus = null;
                try {
                    try {
                        deviceNetworkStatus = (DeviceNetworkStatus) DeviceNetworkStatus.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw deviceNetworkStatus.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DeviceNetworkStatus) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.DeviceNetworkStatusOrBuilder
            public int getStatusValue() {
                return this.status_;
            }

            public Builder setStatusValue(int i) {
                this.status_ = i;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNetworkStatusOrBuilder
            public DEVICE_NETWORK_STATUS getStatus() {
                DEVICE_NETWORK_STATUS device_network_statusValueOf = DEVICE_NETWORK_STATUS.valueOf(this.status_);
                DEVICE_NETWORK_STATUS device_network_status = device_network_statusValueOf;
                if (device_network_statusValueOf == null) {
                    device_network_status = DEVICE_NETWORK_STATUS.UNRECOGNIZED;
                }
                return device_network_status;
            }

            public Builder setStatus(DEVICE_NETWORK_STATUS device_network_status) {
                device_network_status.getClass();
                this.status_ = device_network_status.getNumber();
                onChanged();
                return this;
            }

            public Builder clearStatus() {
                this.status_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNetworkStatusOrBuilder
            public boolean hasDevice() {
                return (this.deviceBuilder_ == null && this.device_ == null) ? false : true;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNetworkStatusOrBuilder
            public DeviceInfo getDevice() {
                SingleFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> singleFieldBuilderV3 = this.deviceBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                DeviceInfo deviceInfo = this.device_;
                DeviceInfo defaultInstance = deviceInfo;
                if (deviceInfo == null) {
                    defaultInstance = DeviceInfo.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setDevice(DeviceInfo deviceInfo) {
                SingleFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> singleFieldBuilderV3 = this.deviceBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deviceInfo.getClass();
                    this.device_ = deviceInfo;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(deviceInfo);
                }
                return this;
            }

            public Builder setDevice(DeviceInfo.Builder builder) {
                SingleFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> singleFieldBuilderV3 = this.deviceBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.device_ = builder.m4214build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m4214build());
                }
                return this;
            }

            public Builder mergeDevice(DeviceInfo deviceInfo) {
                SingleFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> singleFieldBuilderV3 = this.deviceBuilder_;
                if (singleFieldBuilderV3 == null) {
                    DeviceInfo deviceInfo2 = this.device_;
                    if (deviceInfo2 != null) {
                        this.device_ = DeviceInfo.newBuilder(deviceInfo2).mergeFrom(deviceInfo).m4213buildPartial();
                    } else {
                        this.device_ = deviceInfo;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(deviceInfo);
                }
                return this;
            }

            public Builder clearDevice() {
                if (this.deviceBuilder_ == null) {
                    this.device_ = null;
                    onChanged();
                } else {
                    this.device_ = null;
                    this.deviceBuilder_ = null;
                }
                return this;
            }

            public DeviceInfo.Builder getDeviceBuilder() {
                onChanged();
                return getDeviceFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.DeviceGateway.DeviceNetworkStatusOrBuilder
            public DeviceInfoOrBuilder getDeviceOrBuilder() {
                SingleFieldBuilderV3<DeviceInfo, DeviceInfo.Builder, DeviceInfoOrBuilder> singleFieldBuilderV3 = this.deviceBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DeviceInfoOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                DeviceInfo deviceInfo = this.device_;
                DeviceInfo defaultInstance = deviceInfo;
                if (deviceInfo == null) {
                    defaultInstance = DeviceInfo.getDefaultInstance();
                }
                return defaultInstance;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4387setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4386mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DeviceNetworkStatus(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceNetworkStatus() {
            this.memoizedIsInitialized = (byte) -1;
            this.status_ = 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DeviceNetworkStatus(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.status_ = codedInputStream.readEnum();
                                } else if (tag == 18) {
                                    DeviceInfo.Builder builderM4178toBuilder = null;
                                    DeviceInfo deviceInfo = this.device_;
                                    builderM4178toBuilder = deviceInfo != null ? deviceInfo.m4178toBuilder() : builderM4178toBuilder;
                                    DeviceInfo.Builder builder = builderM4178toBuilder;
                                    DeviceInfo deviceInfo2 = (DeviceInfo) codedInputStream.readMessage(DeviceInfo.parser(), extensionRegistryLite);
                                    this.device_ = deviceInfo2;
                                    if (builder != null) {
                                        DeviceInfo.Builder builder2 = builderM4178toBuilder;
                                        builder2.mergeFrom(deviceInfo2);
                                        this.device_ = builder2.m4213buildPartial();
                                    }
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
            return DeviceGateway.internal_static_autel_protocol_DeviceNetworkStatus_descriptor;
        }

        public static DeviceNetworkStatus parseFrom(ByteBuffer byteBuffer) {
            return (DeviceNetworkStatus) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceNetworkStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNetworkStatus) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceNetworkStatus parseFrom(ByteString byteString) {
            return (DeviceNetworkStatus) PARSER.parseFrom(byteString);
        }

        public static DeviceNetworkStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNetworkStatus) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceNetworkStatus parseFrom(byte[] bArr) {
            return (DeviceNetworkStatus) PARSER.parseFrom(bArr);
        }

        public static DeviceNetworkStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNetworkStatus) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceNetworkStatus parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceNetworkStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceNetworkStatus parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceNetworkStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceNetworkStatus parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceNetworkStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4366toBuilder();
        }

        public static Builder newBuilder(DeviceNetworkStatus deviceNetworkStatus) {
            return DEFAULT_INSTANCE.m4366toBuilder().mergeFrom(deviceNetworkStatus);
        }

        public static DeviceNetworkStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceNetworkStatus> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceNetworkStatus();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_DeviceNetworkStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceNetworkStatus.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.DeviceNetworkStatusOrBuilder
        public int getStatusValue() {
            return this.status_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNetworkStatusOrBuilder
        public DEVICE_NETWORK_STATUS getStatus() {
            DEVICE_NETWORK_STATUS device_network_statusValueOf = DEVICE_NETWORK_STATUS.valueOf(this.status_);
            DEVICE_NETWORK_STATUS device_network_status = device_network_statusValueOf;
            if (device_network_statusValueOf == null) {
                device_network_status = DEVICE_NETWORK_STATUS.UNRECOGNIZED;
            }
            return device_network_status;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNetworkStatusOrBuilder
        public boolean hasDevice() {
            return this.device_ != null;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNetworkStatusOrBuilder
        public DeviceInfo getDevice() {
            DeviceInfo deviceInfo = this.device_;
            DeviceInfo defaultInstance = deviceInfo;
            if (deviceInfo == null) {
                defaultInstance = DeviceInfo.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNetworkStatusOrBuilder
        public DeviceInfoOrBuilder getDeviceOrBuilder() {
            return getDevice();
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
            if (this.status_ != DEVICE_NETWORK_STATUS.DEVICE_NETWORK_STATUS_UNKNOW.getNumber()) {
                codedOutputStream.writeEnum(1, this.status_);
            }
            if (this.device_ != null) {
                codedOutputStream.writeMessage(2, getDevice());
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            if (this.status_ != DEVICE_NETWORK_STATUS.DEVICE_NETWORK_STATUS_UNKNOW.getNumber()) {
                iComputeMessageSize = CodedOutputStream.computeEnumSize(1, this.status_) + 0;
            }
            if (this.device_ != null) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(2, getDevice()) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceNetworkStatus)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceNetworkStatus deviceNetworkStatus = (DeviceNetworkStatus) obj;
            if (this.status_ == deviceNetworkStatus.status_ && hasDevice() == deviceNetworkStatus.hasDevice()) {
                return (!hasDevice() || getDevice().equals(deviceNetworkStatus.getDevice())) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) deviceNetworkStatus).unknownFields);
            }
            return false;
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53) + this.status_;
            if (hasDevice()) {
                iHashCode = getDevice().hashCode() + b.a(iHashCode, 37, 2, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4367newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4366toBuilder() {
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
        public Builder m4363newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DeviceNetworkStatus> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeviceNetworkStatus m4369getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNetworkStatusOrBuilder.class */
    public interface DeviceNetworkStatusOrBuilder extends MessageOrBuilder {
        int getStatusValue();

        DEVICE_NETWORK_STATUS getStatus();

        boolean hasDevice();

        DeviceInfo getDevice();

        DeviceInfoOrBuilder getDeviceOrBuilder();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNode.class */
    public static final class DeviceNode extends GeneratedMessageV3 implements DeviceNodeOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DEVICEID_FIELD_NUMBER = 1;
        public static final int DEVICENAME_FIELD_NUMBER = 2;
        public static final int DEVICETYPE_FIELD_NUMBER = 3;
        public static final int GROUPID_FIELD_NUMBER = 4;
        public static final int NETWORKNODETYPE_FIELD_NUMBER = 5;
        public static final int BIZNODETYPE_FIELD_NUMBER = 6;
        public static final int ACCESSID_FIELD_NUMBER = 7;
        public static final int ONLINEBITMAP_FIELD_NUMBER = 8;
        public static final int ACTIVE_FIELD_NUMBER = 9;
        public static final int ISWATCHED_FIELD_NUMBER = 10;
        private static final DeviceNode DEFAULT_INSTANCE = new DeviceNode();
        private static final Parser<DeviceNode> PARSER = new AbstractParser<DeviceNode>() { // from class: autel.protocol.DeviceGateway.DeviceNode.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceNode m4417parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceNode(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object deviceID_;
        private volatile Object deviceName_;
        private int deviceType_;
        private long groupID_;
        private int networkNodeType_;
        private int bizNodeType_;
        private int accessID_;
        private long onlineBitMap_;
        private int active_;
        private int isWatched_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNode$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceNodeOrBuilder {
            private Object deviceID_;
            private Object deviceName_;
            private int deviceType_;
            private long groupID_;
            private int networkNodeType_;
            private int bizNodeType_;
            private int accessID_;
            private long onlineBitMap_;
            private int active_;
            private int isWatched_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNode_descriptor;
            }

            private Builder() {
                this.deviceID_ = "";
                this.deviceName_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.deviceID_ = "";
                this.deviceName_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNode_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceNode.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4450clear() {
                super.clear();
                this.deviceID_ = "";
                this.deviceName_ = "";
                this.deviceType_ = 0;
                this.groupID_ = DeviceNode.serialVersionUID;
                this.networkNodeType_ = 0;
                this.bizNodeType_ = 0;
                this.accessID_ = 0;
                this.onlineBitMap_ = DeviceNode.serialVersionUID;
                this.active_ = 0;
                this.isWatched_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_DeviceNode_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNode m4452getDefaultInstanceForType() {
                return DeviceNode.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNode m4449build() throws UninitializedMessageException {
                DeviceNode deviceNodeM4448buildPartial = m4448buildPartial();
                if (deviceNodeM4448buildPartial.isInitialized()) {
                    return deviceNodeM4448buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(deviceNodeM4448buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceNode m4448buildPartial() {
                DeviceNode deviceNode = new DeviceNode(this);
                deviceNode.deviceID_ = this.deviceID_;
                deviceNode.deviceName_ = this.deviceName_;
                deviceNode.deviceType_ = this.deviceType_;
                deviceNode.groupID_ = this.groupID_;
                deviceNode.networkNodeType_ = this.networkNodeType_;
                deviceNode.bizNodeType_ = this.bizNodeType_;
                deviceNode.accessID_ = this.accessID_;
                deviceNode.onlineBitMap_ = this.onlineBitMap_;
                deviceNode.active_ = this.active_;
                deviceNode.isWatched_ = this.isWatched_;
                onBuilt();
                return deviceNode;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4455clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4439setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4438clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4437clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4436setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4435addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4444mergeFrom(Message message) {
                if (message instanceof DeviceNode) {
                    return mergeFrom((DeviceNode) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceNode deviceNode) {
                if (deviceNode == DeviceNode.getDefaultInstance()) {
                    return this;
                }
                if (!deviceNode.getDeviceID().isEmpty()) {
                    this.deviceID_ = deviceNode.deviceID_;
                    onChanged();
                }
                if (!deviceNode.getDeviceName().isEmpty()) {
                    this.deviceName_ = deviceNode.deviceName_;
                    onChanged();
                }
                if (deviceNode.getDeviceType() != 0) {
                    setDeviceType(deviceNode.getDeviceType());
                }
                if (deviceNode.getGroupID() != DeviceNode.serialVersionUID) {
                    setGroupID(deviceNode.getGroupID());
                }
                if (deviceNode.getNetworkNodeType() != 0) {
                    setNetworkNodeType(deviceNode.getNetworkNodeType());
                }
                if (deviceNode.getBizNodeType() != 0) {
                    setBizNodeType(deviceNode.getBizNodeType());
                }
                if (deviceNode.getAccessID() != 0) {
                    setAccessID(deviceNode.getAccessID());
                }
                if (deviceNode.getOnlineBitMap() != DeviceNode.serialVersionUID) {
                    setOnlineBitMap(deviceNode.getOnlineBitMap());
                }
                if (deviceNode.getActive() != 0) {
                    setActive(deviceNode.getActive());
                }
                if (deviceNode.getIsWatched() != 0) {
                    setIsWatched(deviceNode.getIsWatched());
                }
                m4433mergeUnknownFields(((GeneratedMessageV3) deviceNode).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4453mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DeviceNode deviceNode = null;
                try {
                    try {
                        deviceNode = (DeviceNode) DeviceNode.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw deviceNode.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DeviceNode) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public String getDeviceID() {
                Object obj = this.deviceID_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.deviceID_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public ByteString getDeviceIDBytes() {
                Object obj = this.deviceID_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceID_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDeviceID(String str) {
                str.getClass();
                this.deviceID_ = str;
                onChanged();
                return this;
            }

            public Builder clearDeviceID() {
                this.deviceID_ = DeviceNode.getDefaultInstance().getDeviceID();
                onChanged();
                return this;
            }

            public Builder setDeviceIDBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.deviceID_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public String getDeviceName() {
                Object obj = this.deviceName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.deviceName_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public ByteString getDeviceNameBytes() {
                Object obj = this.deviceName_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDeviceName(String str) {
                str.getClass();
                this.deviceName_ = str;
                onChanged();
                return this;
            }

            public Builder clearDeviceName() {
                this.deviceName_ = DeviceNode.getDefaultInstance().getDeviceName();
                onChanged();
                return this;
            }

            public Builder setDeviceNameBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.deviceName_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public int getDeviceType() {
                return this.deviceType_;
            }

            public Builder setDeviceType(int i) {
                this.deviceType_ = i;
                onChanged();
                return this;
            }

            public Builder clearDeviceType() {
                this.deviceType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public long getGroupID() {
                return this.groupID_;
            }

            public Builder setGroupID(long j) {
                this.groupID_ = j;
                onChanged();
                return this;
            }

            public Builder clearGroupID() {
                this.groupID_ = DeviceNode.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public int getNetworkNodeType() {
                return this.networkNodeType_;
            }

            public Builder setNetworkNodeType(int i) {
                this.networkNodeType_ = i;
                onChanged();
                return this;
            }

            public Builder clearNetworkNodeType() {
                this.networkNodeType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public int getBizNodeType() {
                return this.bizNodeType_;
            }

            public Builder setBizNodeType(int i) {
                this.bizNodeType_ = i;
                onChanged();
                return this;
            }

            public Builder clearBizNodeType() {
                this.bizNodeType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public int getAccessID() {
                return this.accessID_;
            }

            public Builder setAccessID(int i) {
                this.accessID_ = i;
                onChanged();
                return this;
            }

            public Builder clearAccessID() {
                this.accessID_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public long getOnlineBitMap() {
                return this.onlineBitMap_;
            }

            public Builder setOnlineBitMap(long j) {
                this.onlineBitMap_ = j;
                onChanged();
                return this;
            }

            public Builder clearOnlineBitMap() {
                this.onlineBitMap_ = DeviceNode.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public int getActive() {
                return this.active_;
            }

            public Builder setActive(int i) {
                this.active_ = i;
                onChanged();
                return this;
            }

            public Builder clearActive() {
                this.active_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
            public int getIsWatched() {
                return this.isWatched_;
            }

            public Builder setIsWatched(int i) {
                this.isWatched_ = i;
                onChanged();
                return this;
            }

            public Builder clearIsWatched() {
                this.isWatched_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4434setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4433mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DeviceNode(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceNode() {
            this.memoizedIsInitialized = (byte) -1;
            this.deviceID_ = "";
            this.deviceName_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DeviceNode(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            switch (tag) {
                                case 0:
                                    break;
                                case 10:
                                    this.deviceID_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 18:
                                    this.deviceName_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 24:
                                    this.deviceType_ = codedInputStream.readInt32();
                                    continue;
                                case 32:
                                    this.groupID_ = codedInputStream.readInt64();
                                    continue;
                                case 40:
                                    this.networkNodeType_ = codedInputStream.readInt32();
                                    continue;
                                case 48:
                                    this.bizNodeType_ = codedInputStream.readInt32();
                                    continue;
                                case INERTIAL_CARRIER_VALUE:
                                    this.accessID_ = codedInputStream.readInt32();
                                    continue;
                                case 64:
                                    this.onlineBitMap_ = codedInputStream.readUInt64();
                                    continue;
                                case 72:
                                    this.active_ = codedInputStream.readInt32();
                                    continue;
                                case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                    this.isWatched_ = codedInputStream.readInt32();
                                    continue;
                                default:
                                    if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                        break;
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
            return DeviceGateway.internal_static_autel_protocol_DeviceNode_descriptor;
        }

        public static DeviceNode parseFrom(ByteBuffer byteBuffer) {
            return (DeviceNode) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceNode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNode) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceNode parseFrom(ByteString byteString) {
            return (DeviceNode) PARSER.parseFrom(byteString);
        }

        public static DeviceNode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNode) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceNode parseFrom(byte[] bArr) {
            return (DeviceNode) PARSER.parseFrom(bArr);
        }

        public static DeviceNode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceNode) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceNode parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceNode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceNode parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceNode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceNode parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceNode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4413toBuilder();
        }

        public static Builder newBuilder(DeviceNode deviceNode) {
            return DEFAULT_INSTANCE.m4413toBuilder().mergeFrom(deviceNode);
        }

        public static DeviceNode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceNode> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceNode();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_DeviceNode_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceNode.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public String getDeviceID() {
            Object obj = this.deviceID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceID_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public ByteString getDeviceIDBytes() {
            Object obj = this.deviceID_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceID_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public String getDeviceName() {
            Object obj = this.deviceName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public ByteString getDeviceNameBytes() {
            Object obj = this.deviceName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public long getGroupID() {
            return this.groupID_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public int getNetworkNodeType() {
            return this.networkNodeType_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public int getBizNodeType() {
            return this.bizNodeType_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public int getAccessID() {
            return this.accessID_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public long getOnlineBitMap() {
            return this.onlineBitMap_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public int getActive() {
            return this.active_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceNodeOrBuilder
        public int getIsWatched() {
            return this.isWatched_;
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

        /* JADX WARN: Multi-variable type inference failed */
        public void writeTo(CodedOutputStream codedOutputStream) {
            Object obj;
            if (!GeneratedMessageV3.isStringEmpty(this.deviceID_)) {
                obj = this.deviceID_;
                GeneratedMessageV3.writeString(codedOutputStream, 1, obj);
            }
            int i = obj;
            if (!GeneratedMessageV3.isStringEmpty(this.deviceName_)) {
                Object obj2 = this.deviceName_;
                GeneratedMessageV3.writeString(codedOutputStream, 2, obj2);
                i = obj2;
            }
            int i2 = this.deviceType_;
            int i3 = i;
            if (i2 != 0) {
                int i4 = i2;
                codedOutputStream.writeInt32(3, i4 == true ? 1 : 0);
                i3 = i4;
            }
            long j = this.groupID_;
            if (j != serialVersionUID) {
                codedOutputStream.writeInt64(4, j);
            }
            int i5 = this.networkNodeType_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(5, i5);
            }
            int i6 = this.bizNodeType_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(6, i6);
            }
            int i7 = this.accessID_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(7, i7);
            }
            long j2 = this.onlineBitMap_;
            if (j2 != serialVersionUID) {
                codedOutputStream.writeUInt64(8, j2);
            }
            int i8 = this.active_;
            if (i8 != 0) {
                codedOutputStream.writeInt32(9, i8);
            }
            int i9 = this.isWatched_;
            if (i9 != 0) {
                codedOutputStream.writeInt32(10, i9);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int getSerializedSize() {
            Object obj;
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.deviceID_)) {
                obj = this.deviceID_;
                iComputeInt32Size = GeneratedMessageV3.computeStringSize(1, obj) + 0;
            }
            long j = obj;
            if (!GeneratedMessageV3.isStringEmpty(this.deviceName_)) {
                Object obj2 = this.deviceName_;
                iComputeInt32Size += GeneratedMessageV3.computeStringSize(2, obj2);
                j = obj2;
            }
            int i2 = this.deviceType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i2) + iComputeInt32Size;
            }
            long j2 = j;
            if (this.groupID_ != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeInt64Size(4, j2) + iComputeInt32Size;
            }
            int i3 = this.networkNodeType_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i3) + iComputeInt32Size;
            }
            int i4 = this.bizNodeType_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(6, i4) + iComputeInt32Size;
            }
            int i5 = this.accessID_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(7, i5) + iComputeInt32Size;
            }
            long j3 = j;
            if (this.onlineBitMap_ != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeUInt64Size(8, j3) + iComputeInt32Size;
            }
            int i6 = this.active_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(9, i6) + iComputeInt32Size;
            }
            int i7 = this.isWatched_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(10, i7) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceNode)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceNode deviceNode = (DeviceNode) obj;
            return getDeviceID().equals(deviceNode.getDeviceID()) && getDeviceName().equals(deviceNode.getDeviceName()) && getDeviceType() == deviceNode.getDeviceType() && getGroupID() == deviceNode.getGroupID() && getNetworkNodeType() == deviceNode.getNetworkNodeType() && getBizNodeType() == deviceNode.getBizNodeType() && getAccessID() == deviceNode.getAccessID() && getOnlineBitMap() == deviceNode.getOnlineBitMap() && getActive() == deviceNode.getActive() && getIsWatched() == deviceNode.getIsWatched() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) deviceNode).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getIsWatched() + ((((getActive() + ((((Internal.hashLong(getOnlineBitMap()) + ((((getAccessID() + ((((getBizNodeType() + ((((getNetworkNodeType() + ((((Internal.hashLong(getGroupID()) + ((((getDeviceType() + ((((getDeviceName().hashCode() + ((((getDeviceID().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4414newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4413toBuilder() {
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
        public Builder m4410newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DeviceNode> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeviceNode m4416getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceNodeOrBuilder.class */
    public interface DeviceNodeOrBuilder extends MessageOrBuilder {
        String getDeviceID();

        ByteString getDeviceIDBytes();

        String getDeviceName();

        ByteString getDeviceNameBytes();

        int getDeviceType();

        long getGroupID();

        int getNetworkNodeType();

        int getBizNodeType();

        int getAccessID();

        long getOnlineBitMap();

        int getActive();

        int getIsWatched();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceReport.class */
    public static final class DeviceReport extends GeneratedMessageV3 implements DeviceReportOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DEVICEID_FIELD_NUMBER = 1;
        public static final int DEVICENAME_FIELD_NUMBER = 2;
        public static final int DEVICETYPE_FIELD_NUMBER = 3;
        public static final int NETWORKNODETYPE_FIELD_NUMBER = 4;
        private static final DeviceReport DEFAULT_INSTANCE = new DeviceReport();
        private static final Parser<DeviceReport> PARSER = new AbstractParser<DeviceReport>() { // from class: autel.protocol.DeviceGateway.DeviceReport.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceReport m4464parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceReport(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object deviceID_;
        private volatile Object deviceName_;
        private int deviceType_;
        private int networkNodeType_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceReport$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceReportOrBuilder {
            private Object deviceID_;
            private Object deviceName_;
            private int deviceType_;
            private int networkNodeType_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_DeviceReport_descriptor;
            }

            private Builder() {
                this.deviceID_ = "";
                this.deviceName_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.deviceID_ = "";
                this.deviceName_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_DeviceReport_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceReport.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4497clear() {
                super.clear();
                this.deviceID_ = "";
                this.deviceName_ = "";
                this.deviceType_ = 0;
                this.networkNodeType_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_DeviceReport_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceReport m4499getDefaultInstanceForType() {
                return DeviceReport.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceReport m4496build() throws UninitializedMessageException {
                DeviceReport deviceReportM4495buildPartial = m4495buildPartial();
                if (deviceReportM4495buildPartial.isInitialized()) {
                    return deviceReportM4495buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(deviceReportM4495buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceReport m4495buildPartial() {
                DeviceReport deviceReport = new DeviceReport(this);
                deviceReport.deviceID_ = this.deviceID_;
                deviceReport.deviceName_ = this.deviceName_;
                deviceReport.deviceType_ = this.deviceType_;
                deviceReport.networkNodeType_ = this.networkNodeType_;
                onBuilt();
                return deviceReport;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4502clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4486setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4485clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4484clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4483setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4482addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4491mergeFrom(Message message) {
                if (message instanceof DeviceReport) {
                    return mergeFrom((DeviceReport) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceReport deviceReport) {
                if (deviceReport == DeviceReport.getDefaultInstance()) {
                    return this;
                }
                if (!deviceReport.getDeviceID().isEmpty()) {
                    this.deviceID_ = deviceReport.deviceID_;
                    onChanged();
                }
                if (!deviceReport.getDeviceName().isEmpty()) {
                    this.deviceName_ = deviceReport.deviceName_;
                    onChanged();
                }
                if (deviceReport.getDeviceType() != 0) {
                    setDeviceType(deviceReport.getDeviceType());
                }
                if (deviceReport.getNetworkNodeType() != 0) {
                    setNetworkNodeType(deviceReport.getNetworkNodeType());
                }
                m4480mergeUnknownFields(((GeneratedMessageV3) deviceReport).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4500mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DeviceReport deviceReport = null;
                try {
                    try {
                        deviceReport = (DeviceReport) DeviceReport.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw deviceReport.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DeviceReport) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
            public String getDeviceID() {
                Object obj = this.deviceID_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.deviceID_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
            public ByteString getDeviceIDBytes() {
                Object obj = this.deviceID_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceID_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDeviceID(String str) {
                str.getClass();
                this.deviceID_ = str;
                onChanged();
                return this;
            }

            public Builder clearDeviceID() {
                this.deviceID_ = DeviceReport.getDefaultInstance().getDeviceID();
                onChanged();
                return this;
            }

            public Builder setDeviceIDBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.deviceID_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
            public String getDeviceName() {
                Object obj = this.deviceName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.deviceName_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
            public ByteString getDeviceNameBytes() {
                Object obj = this.deviceName_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDeviceName(String str) {
                str.getClass();
                this.deviceName_ = str;
                onChanged();
                return this;
            }

            public Builder clearDeviceName() {
                this.deviceName_ = DeviceReport.getDefaultInstance().getDeviceName();
                onChanged();
                return this;
            }

            public Builder setDeviceNameBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.deviceName_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
            public int getDeviceType() {
                return this.deviceType_;
            }

            public Builder setDeviceType(int i) {
                this.deviceType_ = i;
                onChanged();
                return this;
            }

            public Builder clearDeviceType() {
                this.deviceType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
            public int getNetworkNodeType() {
                return this.networkNodeType_;
            }

            public Builder setNetworkNodeType(int i) {
                this.networkNodeType_ = i;
                onChanged();
                return this;
            }

            public Builder clearNetworkNodeType() {
                this.networkNodeType_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4481setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4480mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DeviceReport(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceReport() {
            this.memoizedIsInitialized = (byte) -1;
            this.deviceID_ = "";
            this.deviceName_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DeviceReport(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        if (tag != 0) {
                            if (tag == 10) {
                                this.deviceID_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                this.deviceName_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 24) {
                                this.deviceType_ = codedInputStream.readInt32();
                            } else if (tag == 32) {
                                this.networkNodeType_ = codedInputStream.readInt32();
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    } catch (InvalidProtocolBufferException e2) {
                        throw tag.setUnfinishedMessage(e2);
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
            return DeviceGateway.internal_static_autel_protocol_DeviceReport_descriptor;
        }

        public static DeviceReport parseFrom(ByteBuffer byteBuffer) {
            return (DeviceReport) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceReport parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceReport) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceReport parseFrom(ByteString byteString) {
            return (DeviceReport) PARSER.parseFrom(byteString);
        }

        public static DeviceReport parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceReport) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceReport parseFrom(byte[] bArr) {
            return (DeviceReport) PARSER.parseFrom(bArr);
        }

        public static DeviceReport parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceReport) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceReport parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceReport parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceReport parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceReport parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceReport parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceReport parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4460toBuilder();
        }

        public static Builder newBuilder(DeviceReport deviceReport) {
            return DEFAULT_INSTANCE.m4460toBuilder().mergeFrom(deviceReport);
        }

        public static DeviceReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceReport> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceReport();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_DeviceReport_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceReport.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
        public String getDeviceID() {
            Object obj = this.deviceID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceID_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
        public ByteString getDeviceIDBytes() {
            Object obj = this.deviceID_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceID_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
        public String getDeviceName() {
            Object obj = this.deviceName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
        public ByteString getDeviceNameBytes() {
            Object obj = this.deviceName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportOrBuilder
        public int getNetworkNodeType() {
            return this.networkNodeType_;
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
            if (!GeneratedMessageV3.isStringEmpty(this.deviceID_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.deviceID_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.deviceName_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.deviceName_);
            }
            int i = this.deviceType_;
            if (i != 0) {
                codedOutputStream.writeInt32(3, i);
            }
            int i2 = this.networkNodeType_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(4, i2);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.deviceID_)) {
                iComputeInt32Size = GeneratedMessageV3.computeStringSize(1, this.deviceID_) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.deviceName_)) {
                iComputeInt32Size += GeneratedMessageV3.computeStringSize(2, this.deviceName_);
            }
            int i2 = this.deviceType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i2) + iComputeInt32Size;
            }
            int i3 = this.networkNodeType_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i3) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceReport)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceReport deviceReport = (DeviceReport) obj;
            return getDeviceID().equals(deviceReport.getDeviceID()) && getDeviceName().equals(deviceReport.getDeviceName()) && getDeviceType() == deviceReport.getDeviceType() && getNetworkNodeType() == deviceReport.getNetworkNodeType() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) deviceReport).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getNetworkNodeType() + ((((getDeviceType() + ((((getDeviceName().hashCode() + ((((getDeviceID().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4461newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4460toBuilder() {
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
        public Builder m4457newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DeviceReport> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeviceReport m4463getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceReportList.class */
    public static final class DeviceReportList extends GeneratedMessageV3 implements DeviceReportListOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TOTALCNT_FIELD_NUMBER = 1;
        public static final int INDEX_FIELD_NUMBER = 2;
        public static final int UPLOADCNT_FIELD_NUMBER = 3;
        public static final int DEVICEREPORTS_FIELD_NUMBER = 4;
        private static final DeviceReportList DEFAULT_INSTANCE = new DeviceReportList();
        private static final Parser<DeviceReportList> PARSER = new AbstractParser<DeviceReportList>() { // from class: autel.protocol.DeviceGateway.DeviceReportList.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DeviceReportList m4511parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DeviceReportList(codedInputStream, extensionRegistryLite);
            }
        };
        private int totalCnt_;
        private int index_;
        private int uploadCnt_;
        private List<DeviceReport> deviceReports_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceReportList$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceReportListOrBuilder {
            private int bitField0_;
            private int totalCnt_;
            private int index_;
            private int uploadCnt_;
            private List<DeviceReport> deviceReports_;
            private RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> deviceReportsBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_DeviceReportList_descriptor;
            }

            private Builder() {
                this.deviceReports_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.deviceReports_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getDeviceReportsFieldBuilder();
                }
            }

            private void ensureDeviceReportsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.deviceReports_ = new ArrayList(this.deviceReports_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> getDeviceReportsFieldBuilder() {
                if (this.deviceReportsBuilder_ == null) {
                    this.deviceReportsBuilder_ = new RepeatedFieldBuilderV3<>(this.deviceReports_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.deviceReports_ = null;
                }
                return this.deviceReportsBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_DeviceReportList_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceReportList.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4544clear() {
                super.clear();
                this.totalCnt_ = 0;
                this.index_ = 0;
                this.uploadCnt_ = 0;
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.deviceReports_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_DeviceReportList_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceReportList m4546getDefaultInstanceForType() {
                return DeviceReportList.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceReportList m4543build() throws UninitializedMessageException {
                DeviceReportList deviceReportListM4542buildPartial = m4542buildPartial();
                if (deviceReportListM4542buildPartial.isInitialized()) {
                    return deviceReportListM4542buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(deviceReportListM4542buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceReportList m4542buildPartial() {
                DeviceReportList deviceReportList = new DeviceReportList(this);
                int i = this.bitField0_;
                deviceReportList.totalCnt_ = this.totalCnt_;
                deviceReportList.index_ = this.index_;
                deviceReportList.uploadCnt_ = this.uploadCnt_;
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.deviceReports_ = Collections.unmodifiableList(this.deviceReports_);
                        this.bitField0_ &= -2;
                    }
                    deviceReportList.deviceReports_ = this.deviceReports_;
                } else {
                    deviceReportList.deviceReports_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return deviceReportList;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4549clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4533setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4532clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4531clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4530setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4529addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4538mergeFrom(Message message) {
                if (message instanceof DeviceReportList) {
                    return mergeFrom((DeviceReportList) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeviceReportList deviceReportList) {
                if (deviceReportList == DeviceReportList.getDefaultInstance()) {
                    return this;
                }
                if (deviceReportList.getTotalCnt() != 0) {
                    setTotalCnt(deviceReportList.getTotalCnt());
                }
                if (deviceReportList.getIndex() != 0) {
                    setIndex(deviceReportList.getIndex());
                }
                if (deviceReportList.getUploadCnt() != 0) {
                    setUploadCnt(deviceReportList.getUploadCnt());
                }
                if (this.deviceReportsBuilder_ == null) {
                    if (!deviceReportList.deviceReports_.isEmpty()) {
                        if (this.deviceReports_.isEmpty()) {
                            this.deviceReports_ = deviceReportList.deviceReports_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureDeviceReportsIsMutable();
                            this.deviceReports_.addAll(deviceReportList.deviceReports_);
                        }
                        onChanged();
                    }
                } else if (!deviceReportList.deviceReports_.isEmpty()) {
                    if (this.deviceReportsBuilder_.isEmpty()) {
                        this.deviceReportsBuilder_.dispose();
                        this.deviceReportsBuilder_ = null;
                        this.deviceReports_ = deviceReportList.deviceReports_;
                        this.bitField0_ &= -2;
                        this.deviceReportsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getDeviceReportsFieldBuilder() : null;
                    } else {
                        this.deviceReportsBuilder_.addAllMessages(deviceReportList.deviceReports_);
                    }
                }
                m4527mergeUnknownFields(((GeneratedMessageV3) deviceReportList).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4547mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DeviceReportList deviceReportList = null;
                try {
                    try {
                        deviceReportList = (DeviceReportList) DeviceReportList.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw deviceReportList.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DeviceReportList) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
            public int getTotalCnt() {
                return this.totalCnt_;
            }

            public Builder setTotalCnt(int i) {
                this.totalCnt_ = i;
                onChanged();
                return this;
            }

            public Builder clearTotalCnt() {
                this.totalCnt_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
            public int getIndex() {
                return this.index_;
            }

            public Builder setIndex(int i) {
                this.index_ = i;
                onChanged();
                return this;
            }

            public Builder clearIndex() {
                this.index_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
            public int getUploadCnt() {
                return this.uploadCnt_;
            }

            public Builder setUploadCnt(int i) {
                this.uploadCnt_ = i;
                onChanged();
                return this;
            }

            public Builder clearUploadCnt() {
                this.uploadCnt_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
            public List<DeviceReport> getDeviceReportsList() {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.deviceReports_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
            public int getDeviceReportsCount() {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                return repeatedFieldBuilderV3 == null ? this.deviceReports_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
            public DeviceReport getDeviceReports(int i) {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                return repeatedFieldBuilderV3 == null ? this.deviceReports_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setDeviceReports(int i, DeviceReport deviceReport) {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    deviceReport.getClass();
                    ensureDeviceReportsIsMutable();
                    this.deviceReports_.set(i, deviceReport);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, deviceReport);
                }
                return this;
            }

            public Builder setDeviceReports(int i, DeviceReport.Builder builder) {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDeviceReportsIsMutable();
                    this.deviceReports_.set(i, builder.m4496build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m4496build());
                }
                return this;
            }

            public Builder addDeviceReports(DeviceReport deviceReport) {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    deviceReport.getClass();
                    ensureDeviceReportsIsMutable();
                    this.deviceReports_.add(deviceReport);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(deviceReport);
                }
                return this;
            }

            public Builder addDeviceReports(int i, DeviceReport deviceReport) {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    deviceReport.getClass();
                    ensureDeviceReportsIsMutable();
                    this.deviceReports_.add(i, deviceReport);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, deviceReport);
                }
                return this;
            }

            public Builder addDeviceReports(DeviceReport.Builder builder) {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDeviceReportsIsMutable();
                    this.deviceReports_.add(builder.m4496build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m4496build());
                }
                return this;
            }

            public Builder addDeviceReports(int i, DeviceReport.Builder builder) {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDeviceReportsIsMutable();
                    this.deviceReports_.add(i, builder.m4496build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m4496build());
                }
                return this;
            }

            public Builder addAllDeviceReports(Iterable<? extends DeviceReport> iterable) {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDeviceReportsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.deviceReports_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearDeviceReports() {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.deviceReports_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeDeviceReports(int i) {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDeviceReportsIsMutable();
                    this.deviceReports_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public DeviceReport.Builder getDeviceReportsBuilder(int i) {
                return getDeviceReportsFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
            public DeviceReportOrBuilder getDeviceReportsOrBuilder(int i) {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                return repeatedFieldBuilderV3 == null ? this.deviceReports_.get(i) : (DeviceReportOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
            public List<? extends DeviceReportOrBuilder> getDeviceReportsOrBuilderList() {
                RepeatedFieldBuilderV3<DeviceReport, DeviceReport.Builder, DeviceReportOrBuilder> repeatedFieldBuilderV3 = this.deviceReportsBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.deviceReports_);
            }

            public DeviceReport.Builder addDeviceReportsBuilder() {
                return getDeviceReportsFieldBuilder().addBuilder(DeviceReport.getDefaultInstance());
            }

            public DeviceReport.Builder addDeviceReportsBuilder(int i) {
                return getDeviceReportsFieldBuilder().addBuilder(i, DeviceReport.getDefaultInstance());
            }

            public List<DeviceReport.Builder> getDeviceReportsBuilderList() {
                return getDeviceReportsFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4528setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4527mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DeviceReportList(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeviceReportList() {
            this.memoizedIsInitialized = (byte) -1;
            this.deviceReports_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DeviceReportList(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            boolean z = false;
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (true) {
                UninitializedMessageException tag = z2;
                if (tag != 0) {
                    break;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.totalCnt_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.index_ = codedInputStream.readInt32();
                                } else if (tag == 24) {
                                    this.uploadCnt_ = codedInputStream.readInt32();
                                } else if (tag == 34) {
                                    if (!(z & true)) {
                                        boolean z3 = z;
                                        this.deviceReports_ = new ArrayList();
                                        z = z3 | true;
                                    }
                                    this.deviceReports_.add((DeviceReport) codedInputStream.readMessage(DeviceReport.parser(), extensionRegistryLite));
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z2 = true;
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                        } catch (InvalidProtocolBufferException e2) {
                            throw tag.setUnfinishedMessage(e2);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z & true) {
                        this.deviceReports_ = Collections.unmodifiableList(this.deviceReports_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.deviceReports_ = Collections.unmodifiableList(this.deviceReports_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceGateway.internal_static_autel_protocol_DeviceReportList_descriptor;
        }

        public static DeviceReportList parseFrom(ByteBuffer byteBuffer) {
            return (DeviceReportList) PARSER.parseFrom(byteBuffer);
        }

        public static DeviceReportList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceReportList) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeviceReportList parseFrom(ByteString byteString) {
            return (DeviceReportList) PARSER.parseFrom(byteString);
        }

        public static DeviceReportList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceReportList) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeviceReportList parseFrom(byte[] bArr) {
            return (DeviceReportList) PARSER.parseFrom(bArr);
        }

        public static DeviceReportList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DeviceReportList) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeviceReportList parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeviceReportList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceReportList parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeviceReportList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeviceReportList parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeviceReportList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4507toBuilder();
        }

        public static Builder newBuilder(DeviceReportList deviceReportList) {
            return DEFAULT_INSTANCE.m4507toBuilder().mergeFrom(deviceReportList);
        }

        public static DeviceReportList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeviceReportList> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeviceReportList();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_DeviceReportList_fieldAccessorTable.ensureFieldAccessorsInitialized(DeviceReportList.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
        public int getTotalCnt() {
            return this.totalCnt_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
        public int getIndex() {
            return this.index_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
        public int getUploadCnt() {
            return this.uploadCnt_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
        public List<DeviceReport> getDeviceReportsList() {
            return this.deviceReports_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
        public List<? extends DeviceReportOrBuilder> getDeviceReportsOrBuilderList() {
            return this.deviceReports_;
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
        public int getDeviceReportsCount() {
            return this.deviceReports_.size();
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
        public DeviceReport getDeviceReports(int i) {
            return this.deviceReports_.get(i);
        }

        @Override // autel.protocol.DeviceGateway.DeviceReportListOrBuilder
        public DeviceReportOrBuilder getDeviceReportsOrBuilder(int i) {
            return this.deviceReports_.get(i);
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
            int i = this.totalCnt_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.index_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.uploadCnt_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            for (int i4 = 0; i4 < this.deviceReports_.size(); i4++) {
                codedOutputStream.writeMessage(4, this.deviceReports_.get(i4));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.totalCnt_;
            int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) + 0 : 0;
            int i3 = this.index_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.uploadCnt_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            for (int i5 = 0; i5 < this.deviceReports_.size(); i5++) {
                iComputeInt32Size = CodedOutputStream.computeMessageSize(4, this.deviceReports_.get(i5)) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceReportList)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DeviceReportList deviceReportList = (DeviceReportList) obj;
            return getTotalCnt() == deviceReportList.getTotalCnt() && getIndex() == deviceReportList.getIndex() && getUploadCnt() == deviceReportList.getUploadCnt() && getDeviceReportsList().equals(deviceReportList.getDeviceReportsList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) deviceReportList).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int uploadCnt = getUploadCnt() + ((((getIndex() + ((((getTotalCnt() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53);
            if (getDeviceReportsCount() > 0) {
                uploadCnt = getDeviceReportsList().hashCode() + b.a(uploadCnt, 37, 4, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (uploadCnt * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4508newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4507toBuilder() {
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
        public Builder m4504newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DeviceReportList> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeviceReportList m4510getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceReportListOrBuilder.class */
    public interface DeviceReportListOrBuilder extends MessageOrBuilder {
        int getTotalCnt();

        int getIndex();

        int getUploadCnt();

        List<DeviceReport> getDeviceReportsList();

        DeviceReport getDeviceReports(int i);

        int getDeviceReportsCount();

        List<? extends DeviceReportOrBuilder> getDeviceReportsOrBuilderList();

        DeviceReportOrBuilder getDeviceReportsOrBuilder(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$DeviceReportOrBuilder.class */
    public interface DeviceReportOrBuilder extends MessageOrBuilder {
        String getDeviceID();

        ByteString getDeviceIDBytes();

        String getDeviceName();

        ByteString getDeviceNameBytes();

        int getDeviceType();

        int getNetworkNodeType();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$JoinDeviceNetworkRequest.class */
    public static final class JoinDeviceNetworkRequest extends GeneratedMessageV3 implements JoinDeviceNetworkRequestOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int VALUE_FIELD_NUMBER = 1;
        public static final int INVITECODE_FIELD_NUMBER = 2;
        private static final JoinDeviceNetworkRequest DEFAULT_INSTANCE = new JoinDeviceNetworkRequest();
        private static final Parser<JoinDeviceNetworkRequest> PARSER = new AbstractParser<JoinDeviceNetworkRequest>() { // from class: autel.protocol.DeviceGateway.JoinDeviceNetworkRequest.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public JoinDeviceNetworkRequest m4558parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new JoinDeviceNetworkRequest(codedInputStream, extensionRegistryLite);
            }
        };
        private long value_;
        private int inviteCode_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$JoinDeviceNetworkRequest$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements JoinDeviceNetworkRequestOrBuilder {
            private long value_;
            private int inviteCode_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_JoinDeviceNetworkRequest_descriptor;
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
                return DeviceGateway.internal_static_autel_protocol_JoinDeviceNetworkRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(JoinDeviceNetworkRequest.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4591clear() {
                super.clear();
                this.value_ = JoinDeviceNetworkRequest.serialVersionUID;
                this.inviteCode_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_JoinDeviceNetworkRequest_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public JoinDeviceNetworkRequest m4593getDefaultInstanceForType() {
                return JoinDeviceNetworkRequest.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public JoinDeviceNetworkRequest m4590build() throws UninitializedMessageException {
                JoinDeviceNetworkRequest joinDeviceNetworkRequestM4589buildPartial = m4589buildPartial();
                if (joinDeviceNetworkRequestM4589buildPartial.isInitialized()) {
                    return joinDeviceNetworkRequestM4589buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(joinDeviceNetworkRequestM4589buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public JoinDeviceNetworkRequest m4589buildPartial() {
                JoinDeviceNetworkRequest joinDeviceNetworkRequest = new JoinDeviceNetworkRequest(this);
                joinDeviceNetworkRequest.value_ = this.value_;
                joinDeviceNetworkRequest.inviteCode_ = this.inviteCode_;
                onBuilt();
                return joinDeviceNetworkRequest;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4596clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4580setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4579clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4578clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4577setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4576addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4585mergeFrom(Message message) {
                if (message instanceof JoinDeviceNetworkRequest) {
                    return mergeFrom((JoinDeviceNetworkRequest) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(JoinDeviceNetworkRequest joinDeviceNetworkRequest) {
                if (joinDeviceNetworkRequest == JoinDeviceNetworkRequest.getDefaultInstance()) {
                    return this;
                }
                if (joinDeviceNetworkRequest.getValue() != JoinDeviceNetworkRequest.serialVersionUID) {
                    setValue(joinDeviceNetworkRequest.getValue());
                }
                if (joinDeviceNetworkRequest.getInviteCode() != 0) {
                    setInviteCode(joinDeviceNetworkRequest.getInviteCode());
                }
                m4574mergeUnknownFields(((GeneratedMessageV3) joinDeviceNetworkRequest).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4594mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                JoinDeviceNetworkRequest joinDeviceNetworkRequest = null;
                try {
                    try {
                        joinDeviceNetworkRequest = (JoinDeviceNetworkRequest) JoinDeviceNetworkRequest.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw joinDeviceNetworkRequest.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((JoinDeviceNetworkRequest) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.JoinDeviceNetworkRequestOrBuilder
            public long getValue() {
                return this.value_;
            }

            public Builder setValue(long j) {
                this.value_ = j;
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.value_ = JoinDeviceNetworkRequest.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.JoinDeviceNetworkRequestOrBuilder
            public int getInviteCode() {
                return this.inviteCode_;
            }

            public Builder setInviteCode(int i) {
                this.inviteCode_ = i;
                onChanged();
                return this;
            }

            public Builder clearInviteCode() {
                this.inviteCode_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4575setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4574mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private JoinDeviceNetworkRequest(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private JoinDeviceNetworkRequest() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private JoinDeviceNetworkRequest(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.value_ = codedInputStream.readInt64();
                                } else if (tag == 16) {
                                    this.inviteCode_ = codedInputStream.readInt32();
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
            return DeviceGateway.internal_static_autel_protocol_JoinDeviceNetworkRequest_descriptor;
        }

        public static JoinDeviceNetworkRequest parseFrom(ByteBuffer byteBuffer) {
            return (JoinDeviceNetworkRequest) PARSER.parseFrom(byteBuffer);
        }

        public static JoinDeviceNetworkRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (JoinDeviceNetworkRequest) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static JoinDeviceNetworkRequest parseFrom(ByteString byteString) {
            return (JoinDeviceNetworkRequest) PARSER.parseFrom(byteString);
        }

        public static JoinDeviceNetworkRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (JoinDeviceNetworkRequest) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static JoinDeviceNetworkRequest parseFrom(byte[] bArr) {
            return (JoinDeviceNetworkRequest) PARSER.parseFrom(bArr);
        }

        public static JoinDeviceNetworkRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (JoinDeviceNetworkRequest) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static JoinDeviceNetworkRequest parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static JoinDeviceNetworkRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static JoinDeviceNetworkRequest parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static JoinDeviceNetworkRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static JoinDeviceNetworkRequest parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static JoinDeviceNetworkRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4554toBuilder();
        }

        public static Builder newBuilder(JoinDeviceNetworkRequest joinDeviceNetworkRequest) {
            return DEFAULT_INSTANCE.m4554toBuilder().mergeFrom(joinDeviceNetworkRequest);
        }

        public static JoinDeviceNetworkRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<JoinDeviceNetworkRequest> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new JoinDeviceNetworkRequest();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_JoinDeviceNetworkRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(JoinDeviceNetworkRequest.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.JoinDeviceNetworkRequestOrBuilder
        public long getValue() {
            return this.value_;
        }

        @Override // autel.protocol.DeviceGateway.JoinDeviceNetworkRequestOrBuilder
        public int getInviteCode() {
            return this.inviteCode_;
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
            long j = this.value_;
            if (j != serialVersionUID) {
                codedOutputStream.writeInt64(1, j);
            }
            int i = this.inviteCode_;
            if (i != 0) {
                codedOutputStream.writeInt32(2, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            long j = this.value_;
            if (j != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeInt64Size(1, j) + 0;
            }
            int i2 = this.inviteCode_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i2) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof JoinDeviceNetworkRequest)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            JoinDeviceNetworkRequest joinDeviceNetworkRequest = (JoinDeviceNetworkRequest) obj;
            return getValue() == joinDeviceNetworkRequest.getValue() && getInviteCode() == joinDeviceNetworkRequest.getInviteCode() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) joinDeviceNetworkRequest).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getInviteCode() + ((((Internal.hashLong(getValue()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4555newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4554toBuilder() {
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
        public Builder m4551newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<JoinDeviceNetworkRequest> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public JoinDeviceNetworkRequest m4557getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$JoinDeviceNetworkRequestOrBuilder.class */
    public interface JoinDeviceNetworkRequestOrBuilder extends MessageOrBuilder {
        long getValue();

        int getInviteCode();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$SelectedDeviceInfo.class */
    public static final class SelectedDeviceInfo extends GeneratedMessageV3 implements SelectedDeviceInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DEVICEID_FIELD_NUMBER = 1;
        private static final SelectedDeviceInfo DEFAULT_INSTANCE = new SelectedDeviceInfo();
        private static final Parser<SelectedDeviceInfo> PARSER = new AbstractParser<SelectedDeviceInfo>() { // from class: autel.protocol.DeviceGateway.SelectedDeviceInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SelectedDeviceInfo m4605parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new SelectedDeviceInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private Internal.IntList deviceID_;
        private int deviceIDMemoizedSerializedSize;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$SelectedDeviceInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SelectedDeviceInfoOrBuilder {
            private int bitField0_;
            private Internal.IntList deviceID_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_SelectedDeviceInfo_descriptor;
            }

            private Builder() {
                this.deviceID_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.deviceID_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private void ensureDeviceIDIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.deviceID_ = GeneratedMessageV3.mutableCopy(this.deviceID_);
                    this.bitField0_ |= 1;
                }
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_SelectedDeviceInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(SelectedDeviceInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4638clear() {
                super.clear();
                this.deviceID_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_SelectedDeviceInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SelectedDeviceInfo m4640getDefaultInstanceForType() {
                return SelectedDeviceInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SelectedDeviceInfo m4637build() throws UninitializedMessageException {
                SelectedDeviceInfo selectedDeviceInfoM4636buildPartial = m4636buildPartial();
                if (selectedDeviceInfoM4636buildPartial.isInitialized()) {
                    return selectedDeviceInfoM4636buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(selectedDeviceInfoM4636buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SelectedDeviceInfo m4636buildPartial() {
                SelectedDeviceInfo selectedDeviceInfo = new SelectedDeviceInfo(this);
                if ((this.bitField0_ & 1) != 0) {
                    this.deviceID_.makeImmutable();
                    this.bitField0_ &= -2;
                }
                selectedDeviceInfo.deviceID_ = this.deviceID_;
                onBuilt();
                return selectedDeviceInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4643clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4627setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4626clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4625clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4624setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4623addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4632mergeFrom(Message message) {
                if (message instanceof SelectedDeviceInfo) {
                    return mergeFrom((SelectedDeviceInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SelectedDeviceInfo selectedDeviceInfo) {
                if (selectedDeviceInfo == SelectedDeviceInfo.getDefaultInstance()) {
                    return this;
                }
                if (!selectedDeviceInfo.deviceID_.isEmpty()) {
                    if (this.deviceID_.isEmpty()) {
                        this.deviceID_ = selectedDeviceInfo.deviceID_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureDeviceIDIsMutable();
                        this.deviceID_.addAll(selectedDeviceInfo.deviceID_);
                    }
                    onChanged();
                }
                m4621mergeUnknownFields(((GeneratedMessageV3) selectedDeviceInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4641mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                SelectedDeviceInfo selectedDeviceInfo = null;
                try {
                    try {
                        selectedDeviceInfo = (SelectedDeviceInfo) SelectedDeviceInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw selectedDeviceInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((SelectedDeviceInfo) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.SelectedDeviceInfoOrBuilder
            public List<Integer> getDeviceIDList() {
                return (this.bitField0_ & 1) != 0 ? Collections.unmodifiableList(this.deviceID_) : this.deviceID_;
            }

            @Override // autel.protocol.DeviceGateway.SelectedDeviceInfoOrBuilder
            public int getDeviceIDCount() {
                return this.deviceID_.size();
            }

            @Override // autel.protocol.DeviceGateway.SelectedDeviceInfoOrBuilder
            public int getDeviceID(int i) {
                return this.deviceID_.getInt(i);
            }

            public Builder setDeviceID(int i, int i2) {
                ensureDeviceIDIsMutable();
                this.deviceID_.setInt(i, i2);
                onChanged();
                return this;
            }

            public Builder addDeviceID(int i) {
                ensureDeviceIDIsMutable();
                this.deviceID_.addInt(i);
                onChanged();
                return this;
            }

            public Builder addAllDeviceID(Iterable<? extends Integer> iterable) {
                ensureDeviceIDIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.deviceID_);
                onChanged();
                return this;
            }

            public Builder clearDeviceID() {
                this.deviceID_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4622setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4621mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private SelectedDeviceInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.deviceIDMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private SelectedDeviceInfo() {
            this.deviceIDMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.deviceID_ = GeneratedMessageV3.emptyIntList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v24, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private SelectedDeviceInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            boolean z = false;
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (true) {
                UninitializedMessageException tag = z2;
                if (tag != 0) {
                    break;
                }
                try {
                    try {
                        try {
                            tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    if (!(z & true)) {
                                        boolean z3 = z;
                                        this.deviceID_ = GeneratedMessageV3.newIntList();
                                        z = z3 | true;
                                    }
                                    this.deviceID_.addInt(codedInputStream.readInt32());
                                } else if (tag == 10) {
                                    boolean z4 = z;
                                    int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    if (!(z4 & true) && codedInputStream.getBytesUntilLimit() > 0) {
                                        boolean z5 = z;
                                        this.deviceID_ = GeneratedMessageV3.newIntList();
                                        z = z5 | true;
                                    }
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        this.deviceID_.addInt(codedInputStream.readInt32());
                                    }
                                    codedInputStream.popLimit(iPushLimit);
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw tag.setUnfinishedMessage(e);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z & true) {
                        this.deviceID_.makeImmutable();
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.deviceID_.makeImmutable();
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceGateway.internal_static_autel_protocol_SelectedDeviceInfo_descriptor;
        }

        public static SelectedDeviceInfo parseFrom(ByteBuffer byteBuffer) {
            return (SelectedDeviceInfo) PARSER.parseFrom(byteBuffer);
        }

        public static SelectedDeviceInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SelectedDeviceInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SelectedDeviceInfo parseFrom(ByteString byteString) {
            return (SelectedDeviceInfo) PARSER.parseFrom(byteString);
        }

        public static SelectedDeviceInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SelectedDeviceInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SelectedDeviceInfo parseFrom(byte[] bArr) {
            return (SelectedDeviceInfo) PARSER.parseFrom(bArr);
        }

        public static SelectedDeviceInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SelectedDeviceInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SelectedDeviceInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SelectedDeviceInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SelectedDeviceInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SelectedDeviceInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SelectedDeviceInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SelectedDeviceInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4601toBuilder();
        }

        public static Builder newBuilder(SelectedDeviceInfo selectedDeviceInfo) {
            return DEFAULT_INSTANCE.m4601toBuilder().mergeFrom(selectedDeviceInfo);
        }

        public static SelectedDeviceInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SelectedDeviceInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SelectedDeviceInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_SelectedDeviceInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(SelectedDeviceInfo.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.SelectedDeviceInfoOrBuilder
        public List<Integer> getDeviceIDList() {
            return this.deviceID_;
        }

        @Override // autel.protocol.DeviceGateway.SelectedDeviceInfoOrBuilder
        public int getDeviceIDCount() {
            return this.deviceID_.size();
        }

        @Override // autel.protocol.DeviceGateway.SelectedDeviceInfoOrBuilder
        public int getDeviceID(int i) {
            return this.deviceID_.getInt(i);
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
            getSerializedSize();
            if (getDeviceIDList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(10);
                codedOutputStream.writeUInt32NoTag(this.deviceIDMemoizedSerializedSize);
            }
            for (int i = 0; i < this.deviceID_.size(); i++) {
                codedOutputStream.writeInt32NoTag(this.deviceID_.getInt(i));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32SizeNoTag = 0;
            for (int i2 = 0; i2 < this.deviceID_.size(); i2++) {
                iComputeInt32SizeNoTag = CodedOutputStream.computeInt32SizeNoTag(this.deviceID_.getInt(i2)) + iComputeInt32SizeNoTag;
            }
            int iComputeInt32SizeNoTag2 = 0 + iComputeInt32SizeNoTag;
            if (!getDeviceIDList().isEmpty()) {
                iComputeInt32SizeNoTag2 = CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag) + iComputeInt32SizeNoTag2 + 1;
            }
            this.deviceIDMemoizedSerializedSize = iComputeInt32SizeNoTag;
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32SizeNoTag2;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SelectedDeviceInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SelectedDeviceInfo selectedDeviceInfo = (SelectedDeviceInfo) obj;
            return getDeviceIDList().equals(selectedDeviceInfo.getDeviceIDList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) selectedDeviceInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getDeviceIDCount() > 0) {
                iHashCode = getDeviceIDList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4602newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4601toBuilder() {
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
        public Builder m4598newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<SelectedDeviceInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SelectedDeviceInfo m4604getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$SelectedDeviceInfoOrBuilder.class */
    public interface SelectedDeviceInfoOrBuilder extends MessageOrBuilder {
        List<Integer> getDeviceIDList();

        int getDeviceIDCount();

        int getDeviceID(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$SwitchNetMeshControlMode.class */
    public static final class SwitchNetMeshControlMode extends GeneratedMessageV3 implements SwitchNetMeshControlModeOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int IMODE_FIELD_NUMBER = 1;
        public static final int DEVICEID_FIELD_NUMBER = 2;
        private static final SwitchNetMeshControlMode DEFAULT_INSTANCE = new SwitchNetMeshControlMode();
        private static final Parser<SwitchNetMeshControlMode> PARSER = new AbstractParser<SwitchNetMeshControlMode>() { // from class: autel.protocol.DeviceGateway.SwitchNetMeshControlMode.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SwitchNetMeshControlMode m4652parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new SwitchNetMeshControlMode(codedInputStream, extensionRegistryLite);
            }
        };
        private int iMode_;
        private Internal.IntList deviceID_;
        private int deviceIDMemoizedSerializedSize;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$SwitchNetMeshControlMode$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SwitchNetMeshControlModeOrBuilder {
            private int bitField0_;
            private int iMode_;
            private Internal.IntList deviceID_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DeviceGateway.internal_static_autel_protocol_SwitchNetMeshControlMode_descriptor;
            }

            private Builder() {
                this.deviceID_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.deviceID_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private void ensureDeviceIDIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.deviceID_ = GeneratedMessageV3.mutableCopy(this.deviceID_);
                    this.bitField0_ |= 1;
                }
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return DeviceGateway.internal_static_autel_protocol_SwitchNetMeshControlMode_fieldAccessorTable.ensureFieldAccessorsInitialized(SwitchNetMeshControlMode.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4685clear() {
                super.clear();
                this.iMode_ = 0;
                this.deviceID_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DeviceGateway.internal_static_autel_protocol_SwitchNetMeshControlMode_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchNetMeshControlMode m4687getDefaultInstanceForType() {
                return SwitchNetMeshControlMode.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchNetMeshControlMode m4684build() throws UninitializedMessageException {
                SwitchNetMeshControlMode switchNetMeshControlModeM4683buildPartial = m4683buildPartial();
                if (switchNetMeshControlModeM4683buildPartial.isInitialized()) {
                    return switchNetMeshControlModeM4683buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(switchNetMeshControlModeM4683buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchNetMeshControlMode m4683buildPartial() {
                SwitchNetMeshControlMode switchNetMeshControlMode = new SwitchNetMeshControlMode(this);
                int i = this.bitField0_;
                switchNetMeshControlMode.iMode_ = this.iMode_;
                if ((i & 1) != 0) {
                    this.deviceID_.makeImmutable();
                    this.bitField0_ &= -2;
                }
                switchNetMeshControlMode.deviceID_ = this.deviceID_;
                onBuilt();
                return switchNetMeshControlMode;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4690clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4674setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4673clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4672clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4671setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4670addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4679mergeFrom(Message message) {
                if (message instanceof SwitchNetMeshControlMode) {
                    return mergeFrom((SwitchNetMeshControlMode) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SwitchNetMeshControlMode switchNetMeshControlMode) {
                if (switchNetMeshControlMode == SwitchNetMeshControlMode.getDefaultInstance()) {
                    return this;
                }
                if (switchNetMeshControlMode.getIMode() != 0) {
                    setIMode(switchNetMeshControlMode.getIMode());
                }
                if (!switchNetMeshControlMode.deviceID_.isEmpty()) {
                    if (this.deviceID_.isEmpty()) {
                        this.deviceID_ = switchNetMeshControlMode.deviceID_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureDeviceIDIsMutable();
                        this.deviceID_.addAll(switchNetMeshControlMode.deviceID_);
                    }
                    onChanged();
                }
                m4668mergeUnknownFields(((GeneratedMessageV3) switchNetMeshControlMode).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4688mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                SwitchNetMeshControlMode switchNetMeshControlMode = null;
                try {
                    try {
                        switchNetMeshControlMode = (SwitchNetMeshControlMode) SwitchNetMeshControlMode.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw switchNetMeshControlMode.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((SwitchNetMeshControlMode) null);
                    }
                }
            }

            @Override // autel.protocol.DeviceGateway.SwitchNetMeshControlModeOrBuilder
            public int getIMode() {
                return this.iMode_;
            }

            public Builder setIMode(int i) {
                this.iMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearIMode() {
                this.iMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DeviceGateway.SwitchNetMeshControlModeOrBuilder
            public List<Integer> getDeviceIDList() {
                return (this.bitField0_ & 1) != 0 ? Collections.unmodifiableList(this.deviceID_) : this.deviceID_;
            }

            @Override // autel.protocol.DeviceGateway.SwitchNetMeshControlModeOrBuilder
            public int getDeviceIDCount() {
                return this.deviceID_.size();
            }

            @Override // autel.protocol.DeviceGateway.SwitchNetMeshControlModeOrBuilder
            public int getDeviceID(int i) {
                return this.deviceID_.getInt(i);
            }

            public Builder setDeviceID(int i, int i2) {
                ensureDeviceIDIsMutable();
                this.deviceID_.setInt(i, i2);
                onChanged();
                return this;
            }

            public Builder addDeviceID(int i) {
                ensureDeviceIDIsMutable();
                this.deviceID_.addInt(i);
                onChanged();
                return this;
            }

            public Builder addAllDeviceID(Iterable<? extends Integer> iterable) {
                ensureDeviceIDIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.deviceID_);
                onChanged();
                return this;
            }

            public Builder clearDeviceID() {
                this.deviceID_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4669setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4668mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private SwitchNetMeshControlMode(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.deviceIDMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private SwitchNetMeshControlMode() {
            this.deviceIDMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.deviceID_ = GeneratedMessageV3.emptyIntList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v24, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private SwitchNetMeshControlMode(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            boolean z = false;
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (true) {
                InvalidProtocolBufferException tag = z2;
                if (tag != 0) {
                    break;
                }
                try {
                    try {
                        tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.iMode_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                if (!(z & true)) {
                                    boolean z3 = z;
                                    this.deviceID_ = GeneratedMessageV3.newIntList();
                                    z = z3 | true;
                                }
                                this.deviceID_.addInt(codedInputStream.readInt32());
                            } else if (tag == 18) {
                                boolean z4 = z;
                                int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                if (!(z4 & true) && codedInputStream.getBytesUntilLimit() > 0) {
                                    boolean z5 = z;
                                    this.deviceID_ = GeneratedMessageV3.newIntList();
                                    z = z5 | true;
                                }
                                while (codedInputStream.getBytesUntilLimit() > 0) {
                                    this.deviceID_.addInt(codedInputStream.readInt32());
                                }
                                codedInputStream.popLimit(iPushLimit);
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                            }
                        }
                        z2 = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    } catch (InvalidProtocolBufferException e2) {
                        throw tag.setUnfinishedMessage(e2);
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z & true) {
                        this.deviceID_.makeImmutable();
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.deviceID_.makeImmutable();
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return DeviceGateway.internal_static_autel_protocol_SwitchNetMeshControlMode_descriptor;
        }

        public static SwitchNetMeshControlMode parseFrom(ByteBuffer byteBuffer) {
            return (SwitchNetMeshControlMode) PARSER.parseFrom(byteBuffer);
        }

        public static SwitchNetMeshControlMode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SwitchNetMeshControlMode) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SwitchNetMeshControlMode parseFrom(ByteString byteString) {
            return (SwitchNetMeshControlMode) PARSER.parseFrom(byteString);
        }

        public static SwitchNetMeshControlMode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SwitchNetMeshControlMode) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SwitchNetMeshControlMode parseFrom(byte[] bArr) {
            return (SwitchNetMeshControlMode) PARSER.parseFrom(bArr);
        }

        public static SwitchNetMeshControlMode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SwitchNetMeshControlMode) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SwitchNetMeshControlMode parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SwitchNetMeshControlMode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SwitchNetMeshControlMode parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SwitchNetMeshControlMode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SwitchNetMeshControlMode parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SwitchNetMeshControlMode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4648toBuilder();
        }

        public static Builder newBuilder(SwitchNetMeshControlMode switchNetMeshControlMode) {
            return DEFAULT_INSTANCE.m4648toBuilder().mergeFrom(switchNetMeshControlMode);
        }

        public static SwitchNetMeshControlMode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SwitchNetMeshControlMode> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SwitchNetMeshControlMode();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DeviceGateway.internal_static_autel_protocol_SwitchNetMeshControlMode_fieldAccessorTable.ensureFieldAccessorsInitialized(SwitchNetMeshControlMode.class, Builder.class);
        }

        @Override // autel.protocol.DeviceGateway.SwitchNetMeshControlModeOrBuilder
        public int getIMode() {
            return this.iMode_;
        }

        @Override // autel.protocol.DeviceGateway.SwitchNetMeshControlModeOrBuilder
        public List<Integer> getDeviceIDList() {
            return this.deviceID_;
        }

        @Override // autel.protocol.DeviceGateway.SwitchNetMeshControlModeOrBuilder
        public int getDeviceIDCount() {
            return this.deviceID_.size();
        }

        @Override // autel.protocol.DeviceGateway.SwitchNetMeshControlModeOrBuilder
        public int getDeviceID(int i) {
            return this.deviceID_.getInt(i);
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
            getSerializedSize();
            int i = this.iMode_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (getDeviceIDList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(18);
                codedOutputStream.writeUInt32NoTag(this.deviceIDMemoizedSerializedSize);
            }
            for (int i2 = 0; i2 < this.deviceID_.size(); i2++) {
                codedOutputStream.writeInt32NoTag(this.deviceID_.getInt(i2));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.iMode_;
            int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) + 0 : 0;
            int iComputeInt32SizeNoTag = 0;
            for (int i3 = 0; i3 < this.deviceID_.size(); i3++) {
                iComputeInt32SizeNoTag = CodedOutputStream.computeInt32SizeNoTag(this.deviceID_.getInt(i3)) + iComputeInt32SizeNoTag;
            }
            int iComputeInt32SizeNoTag2 = iComputeInt32Size + iComputeInt32SizeNoTag;
            if (!getDeviceIDList().isEmpty()) {
                iComputeInt32SizeNoTag2 = CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag) + iComputeInt32SizeNoTag2 + 1;
            }
            this.deviceIDMemoizedSerializedSize = iComputeInt32SizeNoTag;
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32SizeNoTag2;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SwitchNetMeshControlMode)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SwitchNetMeshControlMode switchNetMeshControlMode = (SwitchNetMeshControlMode) obj;
            return getIMode() == switchNetMeshControlMode.getIMode() && getDeviceIDList().equals(switchNetMeshControlMode.getDeviceIDList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) switchNetMeshControlMode).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iMode = getIMode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
            if (getDeviceIDCount() > 0) {
                iMode = getDeviceIDList().hashCode() + b.a(iMode, 37, 2, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iMode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4649newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4648toBuilder() {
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
        public Builder m4645newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<SwitchNetMeshControlMode> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SwitchNetMeshControlMode m4651getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DeviceGateway$SwitchNetMeshControlModeOrBuilder.class */
    public interface SwitchNetMeshControlModeOrBuilder extends MessageOrBuilder {
        int getIMode();

        List<Integer> getDeviceIDList();

        int getDeviceIDCount();

        int getDeviceID(int i);
    }

    private DeviceGateway() {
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
        internal_static_autel_protocol_DeviceNode_descriptor = descriptor2;
        internal_static_autel_protocol_DeviceNode_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"DeviceID", "DeviceName", "DeviceType", "GroupID", "NetworkNodeType", "BizNodeType", "AccessID", "OnlineBitMap", "Active", "IsWatched"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_DeviceInfo_descriptor = descriptor3;
        internal_static_autel_protocol_DeviceInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"DeviceID", "DeviceName", "IpAddress", "DeviceType", "GroupID", "NetworkNodeType", "BizNodeType", "Local", "Active", "IsWatched"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_DeviceInfoList_descriptor = descriptor4;
        internal_static_autel_protocol_DeviceInfoList_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"DeviceInfo"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_DeviceNetworkInfo_descriptor = descriptor5;
        internal_static_autel_protocol_DeviceNetworkInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"GroupId", "GroupName"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_autel_protocol_CreateDeviceNetworkResult_descriptor = descriptor6;
        internal_static_autel_protocol_CreateDeviceNetworkResult_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Result", "Info"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_autel_protocol_CreateDeviceNetworkRequest_descriptor = descriptor7;
        internal_static_autel_protocol_CreateDeviceNetworkRequest_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Timeout", "IsContinue", "Info"});
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_autel_protocol_JoinDeviceNetworkRequest_descriptor = descriptor8;
        internal_static_autel_protocol_JoinDeviceNetworkRequest_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"Value", "InviteCode"});
        Descriptors.Descriptor descriptor9 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(7);
        internal_static_autel_protocol_DeviceNetworkStatus_descriptor = descriptor9;
        internal_static_autel_protocol_DeviceNetworkStatus_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"Status", "Device"});
        Descriptors.Descriptor descriptor10 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(8);
        internal_static_autel_protocol_SelectedDeviceInfo_descriptor = descriptor10;
        internal_static_autel_protocol_SelectedDeviceInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"DeviceID"});
        Descriptors.Descriptor descriptor11 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(9);
        internal_static_autel_protocol_SwitchNetMeshControlMode_descriptor = descriptor11;
        internal_static_autel_protocol_SwitchNetMeshControlMode_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[]{"IMode", "DeviceID"});
        Descriptors.Descriptor descriptor12 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(10);
        internal_static_autel_protocol_DeviceReportList_descriptor = descriptor12;
        internal_static_autel_protocol_DeviceReportList_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor12, new String[]{"TotalCnt", "Index", "UploadCnt", "DeviceReports"});
        Descriptors.Descriptor descriptor13 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(11);
        internal_static_autel_protocol_DeviceReport_descriptor = descriptor13;
        internal_static_autel_protocol_DeviceReport_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor13, new String[]{"DeviceID", "DeviceName", "DeviceType", "NetworkNodeType"});
        Descriptors.Descriptor descriptor14 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(12);
        internal_static_autel_protocol_DeviceNameRequest_descriptor = descriptor14;
        internal_static_autel_protocol_DeviceNameRequest_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor14, new String[]{"Value", "DeviceId"});
    }
}
