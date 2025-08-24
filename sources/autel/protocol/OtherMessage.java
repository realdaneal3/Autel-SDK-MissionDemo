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

/* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage.class */
public final class OtherMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneIdInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneIdInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_OperatorIdInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_OperatorIdInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RIDSetSelfID_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RIDSetSelfID_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0012OtherMessage.proto\u0012\u000eautel.protocol\">\n\u000bDroneIdInfo\u0012\u000e\n\u0006market\u0018\u0001 \u0001(\u0005\u0012\u000e\n\u0006region\u0018\u0002 \u0001(\u0005\u0012\u000f\n\u0007droneId\u0018\u0003 \u0001(\t\"<\n\u000eOperatorIdInfo\u0012\u0016\n\u000eoperatorIdType\u0018\u0001 \u0001(\u0005\u0012\u0012\n\noperatorId\u0018\u0002 \u0001(\t\"8\n\fRIDSetSelfID\u0012\u0015\n\rselfIDMsgType\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tselfIDMsg\u0018\u0002 \u0001(\t*\u008e\u0002\n\rRIDSELFIDTYPE\u0012\u001d\n\u0019SELF_ID_MSG_TYPE_TXT_DESC\u0010��\u0012#\n\u001fSELF_ID_MSG_TYPE_EMERGENCY_DESC\u0010\u0001\u0012$\n SELF_ID_MSG_TYPE_EXT_STATUS_DESC\u0010\u0002\u0012!\n\u001dSELF_ID_MSG_TYPE_RESERVED_MIN\u0010\u0003\u0012\"\n\u001dSELF_ID_MSG_TYPE_RESERVED_MAX\u0010È\u0001\u0012%\n SELF_ID_MSG_TYPE_PRIVATE_USE_MIN\u0010É\u0001\u0012%\n SELF_ID_MSG_TYPE_PRIVATE_USE_MAX\u0010ÿ\u0001b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage$DroneIdInfo.class */
    public static final class DroneIdInfo extends GeneratedMessageV3 implements DroneIdInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MARKET_FIELD_NUMBER = 1;
        public static final int REGION_FIELD_NUMBER = 2;
        public static final int DRONEID_FIELD_NUMBER = 3;
        private static final DroneIdInfo DEFAULT_INSTANCE = new DroneIdInfo();
        private static final Parser<DroneIdInfo> PARSER = new AbstractParser<DroneIdInfo>() { // from class: autel.protocol.OtherMessage.DroneIdInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneIdInfo m8755parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneIdInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private int market_;
        private int region_;
        private volatile Object droneId_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage$DroneIdInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneIdInfoOrBuilder {
            private int market_;
            private int region_;
            private Object droneId_;

            public static final Descriptors.Descriptor getDescriptor() {
                return OtherMessage.internal_static_autel_protocol_DroneIdInfo_descriptor;
            }

            private Builder() {
                this.droneId_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.droneId_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return OtherMessage.internal_static_autel_protocol_DroneIdInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneIdInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8788clear() {
                super.clear();
                this.market_ = 0;
                this.region_ = 0;
                this.droneId_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return OtherMessage.internal_static_autel_protocol_DroneIdInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneIdInfo m8790getDefaultInstanceForType() {
                return DroneIdInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneIdInfo m8787build() throws UninitializedMessageException {
                DroneIdInfo droneIdInfoM8786buildPartial = m8786buildPartial();
                if (droneIdInfoM8786buildPartial.isInitialized()) {
                    return droneIdInfoM8786buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneIdInfoM8786buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneIdInfo m8786buildPartial() {
                DroneIdInfo droneIdInfo = new DroneIdInfo(this);
                droneIdInfo.market_ = this.market_;
                droneIdInfo.region_ = this.region_;
                droneIdInfo.droneId_ = this.droneId_;
                onBuilt();
                return droneIdInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8793clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8777setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8776clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8775clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8774setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8773addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8782mergeFrom(Message message) {
                if (message instanceof DroneIdInfo) {
                    return mergeFrom((DroneIdInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneIdInfo droneIdInfo) {
                if (droneIdInfo == DroneIdInfo.getDefaultInstance()) {
                    return this;
                }
                if (droneIdInfo.getMarket() != 0) {
                    setMarket(droneIdInfo.getMarket());
                }
                if (droneIdInfo.getRegion() != 0) {
                    setRegion(droneIdInfo.getRegion());
                }
                if (!droneIdInfo.getDroneId().isEmpty()) {
                    this.droneId_ = droneIdInfo.droneId_;
                    onChanged();
                }
                m8771mergeUnknownFields(((GeneratedMessageV3) droneIdInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8791mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneIdInfo droneIdInfo = null;
                try {
                    try {
                        droneIdInfo = (DroneIdInfo) DroneIdInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneIdInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneIdInfo) null);
                    }
                }
            }

            @Override // autel.protocol.OtherMessage.DroneIdInfoOrBuilder
            public int getMarket() {
                return this.market_;
            }

            public Builder setMarket(int i) {
                this.market_ = i;
                onChanged();
                return this;
            }

            public Builder clearMarket() {
                this.market_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.OtherMessage.DroneIdInfoOrBuilder
            public int getRegion() {
                return this.region_;
            }

            public Builder setRegion(int i) {
                this.region_ = i;
                onChanged();
                return this;
            }

            public Builder clearRegion() {
                this.region_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.OtherMessage.DroneIdInfoOrBuilder
            public String getDroneId() {
                Object obj = this.droneId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.droneId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.OtherMessage.DroneIdInfoOrBuilder
            public ByteString getDroneIdBytes() {
                Object obj = this.droneId_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.droneId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDroneId(String str) {
                str.getClass();
                this.droneId_ = str;
                onChanged();
                return this;
            }

            public Builder clearDroneId() {
                this.droneId_ = DroneIdInfo.getDefaultInstance().getDroneId();
                onChanged();
                return this;
            }

            public Builder setDroneIdBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.droneId_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8772setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8771mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneIdInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneIdInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.droneId_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneIdInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.market_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.region_ = codedInputStream.readInt32();
                                } else if (tag == 26) {
                                    this.droneId_ = codedInputStream.readStringRequireUtf8();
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
            return OtherMessage.internal_static_autel_protocol_DroneIdInfo_descriptor;
        }

        public static DroneIdInfo parseFrom(ByteBuffer byteBuffer) {
            return (DroneIdInfo) PARSER.parseFrom(byteBuffer);
        }

        public static DroneIdInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneIdInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneIdInfo parseFrom(ByteString byteString) {
            return (DroneIdInfo) PARSER.parseFrom(byteString);
        }

        public static DroneIdInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneIdInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneIdInfo parseFrom(byte[] bArr) {
            return (DroneIdInfo) PARSER.parseFrom(bArr);
        }

        public static DroneIdInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneIdInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneIdInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneIdInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneIdInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneIdInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneIdInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneIdInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8751toBuilder();
        }

        public static Builder newBuilder(DroneIdInfo droneIdInfo) {
            return DEFAULT_INSTANCE.m8751toBuilder().mergeFrom(droneIdInfo);
        }

        public static DroneIdInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneIdInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneIdInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return OtherMessage.internal_static_autel_protocol_DroneIdInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneIdInfo.class, Builder.class);
        }

        @Override // autel.protocol.OtherMessage.DroneIdInfoOrBuilder
        public int getMarket() {
            return this.market_;
        }

        @Override // autel.protocol.OtherMessage.DroneIdInfoOrBuilder
        public int getRegion() {
            return this.region_;
        }

        @Override // autel.protocol.OtherMessage.DroneIdInfoOrBuilder
        public String getDroneId() {
            Object obj = this.droneId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.droneId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.OtherMessage.DroneIdInfoOrBuilder
        public ByteString getDroneIdBytes() {
            Object obj = this.droneId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.droneId_ = byteStringCopyFromUtf8;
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
            int i = this.market_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.region_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneId_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.droneId_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            int i2 = this.market_;
            if (i2 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.region_;
            if (i3 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(2, i3) + iComputeStringSize;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneId_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.droneId_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneIdInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneIdInfo droneIdInfo = (DroneIdInfo) obj;
            return getMarket() == droneIdInfo.getMarket() && getRegion() == droneIdInfo.getRegion() && getDroneId().equals(droneIdInfo.getDroneId()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneIdInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getDroneId().hashCode() + ((((getRegion() + ((((getMarket() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8752newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8751toBuilder() {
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
        public Builder m8748newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneIdInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneIdInfo m8754getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage$DroneIdInfoOrBuilder.class */
    public interface DroneIdInfoOrBuilder extends MessageOrBuilder {
        int getMarket();

        int getRegion();

        String getDroneId();

        ByteString getDroneIdBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage$OperatorIdInfo.class */
    public static final class OperatorIdInfo extends GeneratedMessageV3 implements OperatorIdInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int OPERATORIDTYPE_FIELD_NUMBER = 1;
        public static final int OPERATORID_FIELD_NUMBER = 2;
        private static final OperatorIdInfo DEFAULT_INSTANCE = new OperatorIdInfo();
        private static final Parser<OperatorIdInfo> PARSER = new AbstractParser<OperatorIdInfo>() { // from class: autel.protocol.OtherMessage.OperatorIdInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public OperatorIdInfo m8802parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new OperatorIdInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private int operatorIdType_;
        private volatile Object operatorId_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage$OperatorIdInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements OperatorIdInfoOrBuilder {
            private int operatorIdType_;
            private Object operatorId_;

            public static final Descriptors.Descriptor getDescriptor() {
                return OtherMessage.internal_static_autel_protocol_OperatorIdInfo_descriptor;
            }

            private Builder() {
                this.operatorId_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.operatorId_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return OtherMessage.internal_static_autel_protocol_OperatorIdInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(OperatorIdInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8835clear() {
                super.clear();
                this.operatorIdType_ = 0;
                this.operatorId_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return OtherMessage.internal_static_autel_protocol_OperatorIdInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public OperatorIdInfo m8837getDefaultInstanceForType() {
                return OperatorIdInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public OperatorIdInfo m8834build() throws UninitializedMessageException {
                OperatorIdInfo operatorIdInfoM8833buildPartial = m8833buildPartial();
                if (operatorIdInfoM8833buildPartial.isInitialized()) {
                    return operatorIdInfoM8833buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(operatorIdInfoM8833buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public OperatorIdInfo m8833buildPartial() {
                OperatorIdInfo operatorIdInfo = new OperatorIdInfo(this);
                operatorIdInfo.operatorIdType_ = this.operatorIdType_;
                operatorIdInfo.operatorId_ = this.operatorId_;
                onBuilt();
                return operatorIdInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8840clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8824setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8823clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8822clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8821setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8820addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8829mergeFrom(Message message) {
                if (message instanceof OperatorIdInfo) {
                    return mergeFrom((OperatorIdInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(OperatorIdInfo operatorIdInfo) {
                if (operatorIdInfo == OperatorIdInfo.getDefaultInstance()) {
                    return this;
                }
                if (operatorIdInfo.getOperatorIdType() != 0) {
                    setOperatorIdType(operatorIdInfo.getOperatorIdType());
                }
                if (!operatorIdInfo.getOperatorId().isEmpty()) {
                    this.operatorId_ = operatorIdInfo.operatorId_;
                    onChanged();
                }
                m8818mergeUnknownFields(((GeneratedMessageV3) operatorIdInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8838mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                OperatorIdInfo operatorIdInfo = null;
                try {
                    try {
                        operatorIdInfo = (OperatorIdInfo) OperatorIdInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw operatorIdInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((OperatorIdInfo) null);
                    }
                }
            }

            @Override // autel.protocol.OtherMessage.OperatorIdInfoOrBuilder
            public int getOperatorIdType() {
                return this.operatorIdType_;
            }

            public Builder setOperatorIdType(int i) {
                this.operatorIdType_ = i;
                onChanged();
                return this;
            }

            public Builder clearOperatorIdType() {
                this.operatorIdType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.OtherMessage.OperatorIdInfoOrBuilder
            public String getOperatorId() {
                Object obj = this.operatorId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.operatorId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.OtherMessage.OperatorIdInfoOrBuilder
            public ByteString getOperatorIdBytes() {
                Object obj = this.operatorId_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.operatorId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setOperatorId(String str) {
                str.getClass();
                this.operatorId_ = str;
                onChanged();
                return this;
            }

            public Builder clearOperatorId() {
                this.operatorId_ = OperatorIdInfo.getDefaultInstance().getOperatorId();
                onChanged();
                return this;
            }

            public Builder setOperatorIdBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.operatorId_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8819setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8818mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private OperatorIdInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private OperatorIdInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.operatorId_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private OperatorIdInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.operatorIdType_ = codedInputStream.readInt32();
                                } else if (tag == 18) {
                                    this.operatorId_ = codedInputStream.readStringRequireUtf8();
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
            return OtherMessage.internal_static_autel_protocol_OperatorIdInfo_descriptor;
        }

        public static OperatorIdInfo parseFrom(ByteBuffer byteBuffer) {
            return (OperatorIdInfo) PARSER.parseFrom(byteBuffer);
        }

        public static OperatorIdInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (OperatorIdInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static OperatorIdInfo parseFrom(ByteString byteString) {
            return (OperatorIdInfo) PARSER.parseFrom(byteString);
        }

        public static OperatorIdInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (OperatorIdInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static OperatorIdInfo parseFrom(byte[] bArr) {
            return (OperatorIdInfo) PARSER.parseFrom(bArr);
        }

        public static OperatorIdInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (OperatorIdInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static OperatorIdInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static OperatorIdInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static OperatorIdInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static OperatorIdInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static OperatorIdInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static OperatorIdInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8798toBuilder();
        }

        public static Builder newBuilder(OperatorIdInfo operatorIdInfo) {
            return DEFAULT_INSTANCE.m8798toBuilder().mergeFrom(operatorIdInfo);
        }

        public static OperatorIdInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<OperatorIdInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new OperatorIdInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return OtherMessage.internal_static_autel_protocol_OperatorIdInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(OperatorIdInfo.class, Builder.class);
        }

        @Override // autel.protocol.OtherMessage.OperatorIdInfoOrBuilder
        public int getOperatorIdType() {
            return this.operatorIdType_;
        }

        @Override // autel.protocol.OtherMessage.OperatorIdInfoOrBuilder
        public String getOperatorId() {
            Object obj = this.operatorId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.operatorId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.OtherMessage.OperatorIdInfoOrBuilder
        public ByteString getOperatorIdBytes() {
            Object obj = this.operatorId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.operatorId_ = byteStringCopyFromUtf8;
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
            int i = this.operatorIdType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.operatorId_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.operatorId_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            int i2 = this.operatorIdType_;
            if (i2 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.operatorId_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.operatorId_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OperatorIdInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            OperatorIdInfo operatorIdInfo = (OperatorIdInfo) obj;
            return getOperatorIdType() == operatorIdInfo.getOperatorIdType() && getOperatorId().equals(operatorIdInfo.getOperatorId()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) operatorIdInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getOperatorId().hashCode() + ((((getOperatorIdType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8799newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8798toBuilder() {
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
        public Builder m8795newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<OperatorIdInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public OperatorIdInfo m8801getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage$OperatorIdInfoOrBuilder.class */
    public interface OperatorIdInfoOrBuilder extends MessageOrBuilder {
        int getOperatorIdType();

        String getOperatorId();

        ByteString getOperatorIdBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage$RIDSELFIDTYPE.class */
    public enum RIDSELFIDTYPE implements ProtocolMessageEnum {
        SELF_ID_MSG_TYPE_TXT_DESC(0),
        SELF_ID_MSG_TYPE_EMERGENCY_DESC(1),
        SELF_ID_MSG_TYPE_EXT_STATUS_DESC(2),
        SELF_ID_MSG_TYPE_RESERVED_MIN(3),
        SELF_ID_MSG_TYPE_RESERVED_MAX(200),
        SELF_ID_MSG_TYPE_PRIVATE_USE_MIN(201),
        SELF_ID_MSG_TYPE_PRIVATE_USE_MAX(255),
        UNRECOGNIZED(-1);

        public static final int SELF_ID_MSG_TYPE_TXT_DESC_VALUE = 0;
        public static final int SELF_ID_MSG_TYPE_EMERGENCY_DESC_VALUE = 1;
        public static final int SELF_ID_MSG_TYPE_EXT_STATUS_DESC_VALUE = 2;
        public static final int SELF_ID_MSG_TYPE_RESERVED_MIN_VALUE = 3;
        public static final int SELF_ID_MSG_TYPE_RESERVED_MAX_VALUE = 200;
        public static final int SELF_ID_MSG_TYPE_PRIVATE_USE_MIN_VALUE = 201;
        public static final int SELF_ID_MSG_TYPE_PRIVATE_USE_MAX_VALUE = 255;
        private static final Internal.EnumLiteMap<RIDSELFIDTYPE> internalValueMap = new Internal.EnumLiteMap<RIDSELFIDTYPE>() { // from class: autel.protocol.OtherMessage.RIDSELFIDTYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public RIDSELFIDTYPE m8842findValueByNumber(int i) {
                return RIDSELFIDTYPE.forNumber(i);
            }
        };
        private static final RIDSELFIDTYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static RIDSELFIDTYPE valueOf(int i) {
            return forNumber(i);
        }

        public static RIDSELFIDTYPE forNumber(int i) {
            if (i == 200) {
                return SELF_ID_MSG_TYPE_RESERVED_MAX;
            }
            if (i == 201) {
                return SELF_ID_MSG_TYPE_PRIVATE_USE_MIN;
            }
            if (i == 255) {
                return SELF_ID_MSG_TYPE_PRIVATE_USE_MAX;
            }
            switch (i) {
                case 0:
                    return SELF_ID_MSG_TYPE_TXT_DESC;
                case 1:
                    return SELF_ID_MSG_TYPE_EMERGENCY_DESC;
                case 2:
                    return SELF_ID_MSG_TYPE_EXT_STATUS_DESC;
                case 3:
                    return SELF_ID_MSG_TYPE_RESERVED_MIN;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<RIDSELFIDTYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) OtherMessage.getDescriptor().getEnumTypes().get(0);
        }

        public static RIDSELFIDTYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        RIDSELFIDTYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage$RIDSetSelfID.class */
    public static final class RIDSetSelfID extends GeneratedMessageV3 implements RIDSetSelfIDOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int SELFIDMSGTYPE_FIELD_NUMBER = 1;
        public static final int SELFIDMSG_FIELD_NUMBER = 2;
        private static final RIDSetSelfID DEFAULT_INSTANCE = new RIDSetSelfID();
        private static final Parser<RIDSetSelfID> PARSER = new AbstractParser<RIDSetSelfID>() { // from class: autel.protocol.OtherMessage.RIDSetSelfID.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RIDSetSelfID m8851parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RIDSetSelfID(codedInputStream, extensionRegistryLite);
            }
        };
        private int selfIDMsgType_;
        private volatile Object selfIDMsg_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage$RIDSetSelfID$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RIDSetSelfIDOrBuilder {
            private int selfIDMsgType_;
            private Object selfIDMsg_;

            public static final Descriptors.Descriptor getDescriptor() {
                return OtherMessage.internal_static_autel_protocol_RIDSetSelfID_descriptor;
            }

            private Builder() {
                this.selfIDMsg_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.selfIDMsg_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return OtherMessage.internal_static_autel_protocol_RIDSetSelfID_fieldAccessorTable.ensureFieldAccessorsInitialized(RIDSetSelfID.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8884clear() {
                super.clear();
                this.selfIDMsgType_ = 0;
                this.selfIDMsg_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return OtherMessage.internal_static_autel_protocol_RIDSetSelfID_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RIDSetSelfID m8886getDefaultInstanceForType() {
                return RIDSetSelfID.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RIDSetSelfID m8883build() throws UninitializedMessageException {
                RIDSetSelfID rIDSetSelfIDM8882buildPartial = m8882buildPartial();
                if (rIDSetSelfIDM8882buildPartial.isInitialized()) {
                    return rIDSetSelfIDM8882buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rIDSetSelfIDM8882buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RIDSetSelfID m8882buildPartial() {
                RIDSetSelfID rIDSetSelfID = new RIDSetSelfID(this);
                rIDSetSelfID.selfIDMsgType_ = this.selfIDMsgType_;
                rIDSetSelfID.selfIDMsg_ = this.selfIDMsg_;
                onBuilt();
                return rIDSetSelfID;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8889clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8873setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8872clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8871clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8870setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8869addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8878mergeFrom(Message message) {
                if (message instanceof RIDSetSelfID) {
                    return mergeFrom((RIDSetSelfID) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RIDSetSelfID rIDSetSelfID) {
                if (rIDSetSelfID == RIDSetSelfID.getDefaultInstance()) {
                    return this;
                }
                if (rIDSetSelfID.getSelfIDMsgType() != 0) {
                    setSelfIDMsgType(rIDSetSelfID.getSelfIDMsgType());
                }
                if (!rIDSetSelfID.getSelfIDMsg().isEmpty()) {
                    this.selfIDMsg_ = rIDSetSelfID.selfIDMsg_;
                    onChanged();
                }
                m8867mergeUnknownFields(((GeneratedMessageV3) rIDSetSelfID).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8887mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RIDSetSelfID rIDSetSelfID = null;
                try {
                    try {
                        rIDSetSelfID = (RIDSetSelfID) RIDSetSelfID.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rIDSetSelfID.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RIDSetSelfID) null);
                    }
                }
            }

            @Override // autel.protocol.OtherMessage.RIDSetSelfIDOrBuilder
            public int getSelfIDMsgType() {
                return this.selfIDMsgType_;
            }

            public Builder setSelfIDMsgType(int i) {
                this.selfIDMsgType_ = i;
                onChanged();
                return this;
            }

            public Builder clearSelfIDMsgType() {
                this.selfIDMsgType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.OtherMessage.RIDSetSelfIDOrBuilder
            public String getSelfIDMsg() {
                Object obj = this.selfIDMsg_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.selfIDMsg_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.OtherMessage.RIDSetSelfIDOrBuilder
            public ByteString getSelfIDMsgBytes() {
                Object obj = this.selfIDMsg_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.selfIDMsg_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setSelfIDMsg(String str) {
                str.getClass();
                this.selfIDMsg_ = str;
                onChanged();
                return this;
            }

            public Builder clearSelfIDMsg() {
                this.selfIDMsg_ = RIDSetSelfID.getDefaultInstance().getSelfIDMsg();
                onChanged();
                return this;
            }

            public Builder setSelfIDMsgBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.selfIDMsg_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8868setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8867mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RIDSetSelfID(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RIDSetSelfID() {
            this.memoizedIsInitialized = (byte) -1;
            this.selfIDMsg_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RIDSetSelfID(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.selfIDMsgType_ = codedInputStream.readInt32();
                                } else if (tag == 18) {
                                    this.selfIDMsg_ = codedInputStream.readStringRequireUtf8();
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
            return OtherMessage.internal_static_autel_protocol_RIDSetSelfID_descriptor;
        }

        public static RIDSetSelfID parseFrom(ByteBuffer byteBuffer) {
            return (RIDSetSelfID) PARSER.parseFrom(byteBuffer);
        }

        public static RIDSetSelfID parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RIDSetSelfID) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RIDSetSelfID parseFrom(ByteString byteString) {
            return (RIDSetSelfID) PARSER.parseFrom(byteString);
        }

        public static RIDSetSelfID parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RIDSetSelfID) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RIDSetSelfID parseFrom(byte[] bArr) {
            return (RIDSetSelfID) PARSER.parseFrom(bArr);
        }

        public static RIDSetSelfID parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RIDSetSelfID) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RIDSetSelfID parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RIDSetSelfID parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RIDSetSelfID parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RIDSetSelfID parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RIDSetSelfID parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RIDSetSelfID parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8847toBuilder();
        }

        public static Builder newBuilder(RIDSetSelfID rIDSetSelfID) {
            return DEFAULT_INSTANCE.m8847toBuilder().mergeFrom(rIDSetSelfID);
        }

        public static RIDSetSelfID getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RIDSetSelfID> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RIDSetSelfID();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return OtherMessage.internal_static_autel_protocol_RIDSetSelfID_fieldAccessorTable.ensureFieldAccessorsInitialized(RIDSetSelfID.class, Builder.class);
        }

        @Override // autel.protocol.OtherMessage.RIDSetSelfIDOrBuilder
        public int getSelfIDMsgType() {
            return this.selfIDMsgType_;
        }

        @Override // autel.protocol.OtherMessage.RIDSetSelfIDOrBuilder
        public String getSelfIDMsg() {
            Object obj = this.selfIDMsg_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.selfIDMsg_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.OtherMessage.RIDSetSelfIDOrBuilder
        public ByteString getSelfIDMsgBytes() {
            Object obj = this.selfIDMsg_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.selfIDMsg_ = byteStringCopyFromUtf8;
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
            int i = this.selfIDMsgType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.selfIDMsg_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.selfIDMsg_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            int i2 = this.selfIDMsgType_;
            if (i2 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.selfIDMsg_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.selfIDMsg_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RIDSetSelfID)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RIDSetSelfID rIDSetSelfID = (RIDSetSelfID) obj;
            return getSelfIDMsgType() == rIDSetSelfID.getSelfIDMsgType() && getSelfIDMsg().equals(rIDSetSelfID.getSelfIDMsg()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rIDSetSelfID).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getSelfIDMsg().hashCode() + ((((getSelfIDMsgType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8848newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8847toBuilder() {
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
        public Builder m8844newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RIDSetSelfID> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RIDSetSelfID m8850getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/OtherMessage$RIDSetSelfIDOrBuilder.class */
    public interface RIDSetSelfIDOrBuilder extends MessageOrBuilder {
        int getSelfIDMsgType();

        String getSelfIDMsg();

        ByteString getSelfIDMsgBytes();
    }

    private OtherMessage() {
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
        internal_static_autel_protocol_DroneIdInfo_descriptor = descriptor2;
        internal_static_autel_protocol_DroneIdInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Market", "Region", "DroneId"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_OperatorIdInfo_descriptor = descriptor3;
        internal_static_autel_protocol_OperatorIdInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"OperatorIdType", "OperatorId"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_RIDSetSelfID_descriptor = descriptor4;
        internal_static_autel_protocol_RIDSetSelfID_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"SelfIDMsgType", "SelfIDMsg"});
    }
}
