package autel.protocol;

import com.autel.base.proguard.b;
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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage.class */
public final class VisionMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_VisionRadarInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_VisionRadarInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_VisionRadarNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_VisionRadarNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_VisionBottomLedStatus_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_VisionBottomLedStatus_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_VisionRecodeDataControl_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_VisionRecodeDataControl_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0013VisionMessage.proto\u0012\u000eautel.protocol\u001a\u0012VisionDefine.proto\"I\n\u000fVisionRadarInfo\u0012\u0011\n\ttimeStamp\u0018\u0001 \u0001(\u0004\u0012\u0010\n\bposition\u0018\u0002 \u0001(\u0005\u0012\u0011\n\tdistances\u0018\u0003 \u0003(\u0002\"E\n\u000fVisionRadarNtfy\u00122\n\tradarInfo\u0018\u0001 \u0003(\u000b2\u001f.autel.protocol.VisionRadarInfo\"0\n\u0015VisionBottomLedStatus\u0012\u0017\n\u000fbottomLedStatus\u0018\u0001 \u0001(\u0005\"D\n\u0017VisionRecodeDataControl\u0012\u0011\n\tdirection\u0018\u0001 \u0001(\u0005\u0012\u0016\n\u000earbitraryValue\u0018\u0002 \u0001(\u0005b\u0006proto3"}, new Descriptors.FileDescriptor[]{VisionDefine.getDescriptor()});

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionBottomLedStatus.class */
    public static final class VisionBottomLedStatus extends GeneratedMessageV3 implements VisionBottomLedStatusOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int BOTTOMLEDSTATUS_FIELD_NUMBER = 1;
        private static final VisionBottomLedStatus DEFAULT_INSTANCE = new VisionBottomLedStatus();
        private static final Parser<VisionBottomLedStatus> PARSER = new AbstractParser<VisionBottomLedStatus>() { // from class: autel.protocol.VisionMessage.VisionBottomLedStatus.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public VisionBottomLedStatus m10834parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new VisionBottomLedStatus(codedInputStream, extensionRegistryLite);
            }
        };
        private int bottomLedStatus_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionBottomLedStatus$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements VisionBottomLedStatusOrBuilder {
            private int bottomLedStatus_;

            public static final Descriptors.Descriptor getDescriptor() {
                return VisionMessage.internal_static_autel_protocol_VisionBottomLedStatus_descriptor;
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
                return VisionMessage.internal_static_autel_protocol_VisionBottomLedStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(VisionBottomLedStatus.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10867clear() {
                super.clear();
                this.bottomLedStatus_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return VisionMessage.internal_static_autel_protocol_VisionBottomLedStatus_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionBottomLedStatus m10869getDefaultInstanceForType() {
                return VisionBottomLedStatus.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionBottomLedStatus m10866build() throws UninitializedMessageException {
                VisionBottomLedStatus visionBottomLedStatusM10865buildPartial = m10865buildPartial();
                if (visionBottomLedStatusM10865buildPartial.isInitialized()) {
                    return visionBottomLedStatusM10865buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(visionBottomLedStatusM10865buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionBottomLedStatus m10865buildPartial() {
                VisionBottomLedStatus visionBottomLedStatus = new VisionBottomLedStatus(this);
                visionBottomLedStatus.bottomLedStatus_ = this.bottomLedStatus_;
                onBuilt();
                return visionBottomLedStatus;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10872clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10856setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10855clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10854clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10853setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10852addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10861mergeFrom(Message message) {
                if (message instanceof VisionBottomLedStatus) {
                    return mergeFrom((VisionBottomLedStatus) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(VisionBottomLedStatus visionBottomLedStatus) {
                if (visionBottomLedStatus == VisionBottomLedStatus.getDefaultInstance()) {
                    return this;
                }
                if (visionBottomLedStatus.getBottomLedStatus() != 0) {
                    setBottomLedStatus(visionBottomLedStatus.getBottomLedStatus());
                }
                m10850mergeUnknownFields(((GeneratedMessageV3) visionBottomLedStatus).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10870mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                VisionBottomLedStatus visionBottomLedStatus = null;
                try {
                    try {
                        visionBottomLedStatus = (VisionBottomLedStatus) VisionBottomLedStatus.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw visionBottomLedStatus.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((VisionBottomLedStatus) null);
                    }
                }
            }

            @Override // autel.protocol.VisionMessage.VisionBottomLedStatusOrBuilder
            public int getBottomLedStatus() {
                return this.bottomLedStatus_;
            }

            public Builder setBottomLedStatus(int i) {
                this.bottomLedStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearBottomLedStatus() {
                this.bottomLedStatus_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10851setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10850mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private VisionBottomLedStatus(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private VisionBottomLedStatus() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private VisionBottomLedStatus(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.bottomLedStatus_ = codedInputStream.readInt32();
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
            return VisionMessage.internal_static_autel_protocol_VisionBottomLedStatus_descriptor;
        }

        public static VisionBottomLedStatus parseFrom(ByteBuffer byteBuffer) {
            return (VisionBottomLedStatus) PARSER.parseFrom(byteBuffer);
        }

        public static VisionBottomLedStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionBottomLedStatus) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static VisionBottomLedStatus parseFrom(ByteString byteString) {
            return (VisionBottomLedStatus) PARSER.parseFrom(byteString);
        }

        public static VisionBottomLedStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionBottomLedStatus) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static VisionBottomLedStatus parseFrom(byte[] bArr) {
            return (VisionBottomLedStatus) PARSER.parseFrom(bArr);
        }

        public static VisionBottomLedStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionBottomLedStatus) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static VisionBottomLedStatus parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static VisionBottomLedStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static VisionBottomLedStatus parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static VisionBottomLedStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static VisionBottomLedStatus parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static VisionBottomLedStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10830toBuilder();
        }

        public static Builder newBuilder(VisionBottomLedStatus visionBottomLedStatus) {
            return DEFAULT_INSTANCE.m10830toBuilder().mergeFrom(visionBottomLedStatus);
        }

        public static VisionBottomLedStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<VisionBottomLedStatus> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new VisionBottomLedStatus();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return VisionMessage.internal_static_autel_protocol_VisionBottomLedStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(VisionBottomLedStatus.class, Builder.class);
        }

        @Override // autel.protocol.VisionMessage.VisionBottomLedStatusOrBuilder
        public int getBottomLedStatus() {
            return this.bottomLedStatus_;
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
            int i = this.bottomLedStatus_;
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
            int i2 = this.bottomLedStatus_;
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
            if (!(obj instanceof VisionBottomLedStatus)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            VisionBottomLedStatus visionBottomLedStatus = (VisionBottomLedStatus) obj;
            return getBottomLedStatus() == visionBottomLedStatus.getBottomLedStatus() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) visionBottomLedStatus).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getBottomLedStatus() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10831newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10830toBuilder() {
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
        public Builder m10827newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<VisionBottomLedStatus> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public VisionBottomLedStatus m10833getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionBottomLedStatusOrBuilder.class */
    public interface VisionBottomLedStatusOrBuilder extends MessageOrBuilder {
        int getBottomLedStatus();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionRadarInfo.class */
    public static final class VisionRadarInfo extends GeneratedMessageV3 implements VisionRadarInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        public static final int POSITION_FIELD_NUMBER = 2;
        public static final int DISTANCES_FIELD_NUMBER = 3;
        private static final VisionRadarInfo DEFAULT_INSTANCE = new VisionRadarInfo();
        private static final Parser<VisionRadarInfo> PARSER = new AbstractParser<VisionRadarInfo>() { // from class: autel.protocol.VisionMessage.VisionRadarInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public VisionRadarInfo m10881parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new VisionRadarInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private long timeStamp_;
        private int position_;
        private Internal.FloatList distances_;
        private int distancesMemoizedSerializedSize;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionRadarInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements VisionRadarInfoOrBuilder {
            private int bitField0_;
            private long timeStamp_;
            private int position_;
            private Internal.FloatList distances_;

            public static final Descriptors.Descriptor getDescriptor() {
                return VisionMessage.internal_static_autel_protocol_VisionRadarInfo_descriptor;
            }

            private Builder() {
                this.distances_ = GeneratedMessageV3.emptyFloatList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.distances_ = GeneratedMessageV3.emptyFloatList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private void ensureDistancesIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.distances_ = GeneratedMessageV3.mutableCopy(this.distances_);
                    this.bitField0_ |= 1;
                }
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return VisionMessage.internal_static_autel_protocol_VisionRadarInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(VisionRadarInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10914clear() {
                super.clear();
                this.timeStamp_ = VisionRadarInfo.serialVersionUID;
                this.position_ = 0;
                this.distances_ = GeneratedMessageV3.emptyFloatList();
                this.bitField0_ &= -2;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return VisionMessage.internal_static_autel_protocol_VisionRadarInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionRadarInfo m10916getDefaultInstanceForType() {
                return VisionRadarInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionRadarInfo m10913build() throws UninitializedMessageException {
                VisionRadarInfo visionRadarInfoM10912buildPartial = m10912buildPartial();
                if (visionRadarInfoM10912buildPartial.isInitialized()) {
                    return visionRadarInfoM10912buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(visionRadarInfoM10912buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionRadarInfo m10912buildPartial() {
                VisionRadarInfo visionRadarInfo = new VisionRadarInfo(this);
                int i = this.bitField0_;
                visionRadarInfo.timeStamp_ = this.timeStamp_;
                visionRadarInfo.position_ = this.position_;
                if ((i & 1) != 0) {
                    this.distances_.makeImmutable();
                    this.bitField0_ &= -2;
                }
                visionRadarInfo.distances_ = this.distances_;
                onBuilt();
                return visionRadarInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10919clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10903setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10902clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10901clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10900setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10899addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10908mergeFrom(Message message) {
                if (message instanceof VisionRadarInfo) {
                    return mergeFrom((VisionRadarInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(VisionRadarInfo visionRadarInfo) {
                if (visionRadarInfo == VisionRadarInfo.getDefaultInstance()) {
                    return this;
                }
                if (visionRadarInfo.getTimeStamp() != VisionRadarInfo.serialVersionUID) {
                    setTimeStamp(visionRadarInfo.getTimeStamp());
                }
                if (visionRadarInfo.getPosition() != 0) {
                    setPosition(visionRadarInfo.getPosition());
                }
                if (!visionRadarInfo.distances_.isEmpty()) {
                    if (this.distances_.isEmpty()) {
                        this.distances_ = visionRadarInfo.distances_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureDistancesIsMutable();
                        this.distances_.addAll(visionRadarInfo.distances_);
                    }
                    onChanged();
                }
                m10897mergeUnknownFields(((GeneratedMessageV3) visionRadarInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10917mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                VisionRadarInfo visionRadarInfo = null;
                try {
                    try {
                        visionRadarInfo = (VisionRadarInfo) VisionRadarInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw visionRadarInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((VisionRadarInfo) null);
                    }
                }
            }

            @Override // autel.protocol.VisionMessage.VisionRadarInfoOrBuilder
            public long getTimeStamp() {
                return this.timeStamp_;
            }

            public Builder setTimeStamp(long j) {
                this.timeStamp_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimeStamp() {
                this.timeStamp_ = VisionRadarInfo.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VisionMessage.VisionRadarInfoOrBuilder
            public int getPosition() {
                return this.position_;
            }

            public Builder setPosition(int i) {
                this.position_ = i;
                onChanged();
                return this;
            }

            public Builder clearPosition() {
                this.position_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VisionMessage.VisionRadarInfoOrBuilder
            public List<Float> getDistancesList() {
                return (this.bitField0_ & 1) != 0 ? Collections.unmodifiableList(this.distances_) : this.distances_;
            }

            @Override // autel.protocol.VisionMessage.VisionRadarInfoOrBuilder
            public int getDistancesCount() {
                return this.distances_.size();
            }

            @Override // autel.protocol.VisionMessage.VisionRadarInfoOrBuilder
            public float getDistances(int i) {
                return this.distances_.getFloat(i);
            }

            public Builder setDistances(int i, float f) {
                ensureDistancesIsMutable();
                this.distances_.setFloat(i, f);
                onChanged();
                return this;
            }

            public Builder addDistances(float f) {
                ensureDistancesIsMutable();
                this.distances_.addFloat(f);
                onChanged();
                return this;
            }

            public Builder addAllDistances(Iterable<? extends Float> iterable) {
                ensureDistancesIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.distances_);
                onChanged();
                return this;
            }

            public Builder clearDistances() {
                this.distances_ = GeneratedMessageV3.emptyFloatList();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10898setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10897mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private VisionRadarInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.distancesMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private VisionRadarInfo() {
            this.distancesMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.distances_ = GeneratedMessageV3.emptyFloatList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v24, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private VisionRadarInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.timeStamp_ = codedInputStream.readUInt64();
                            } else if (tag == 16) {
                                this.position_ = codedInputStream.readInt32();
                            } else if (tag == 26) {
                                boolean z3 = z;
                                int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                if (!(z3 & true) && codedInputStream.getBytesUntilLimit() > 0) {
                                    boolean z4 = z;
                                    this.distances_ = GeneratedMessageV3.newFloatList();
                                    z = z4 | true;
                                }
                                while (codedInputStream.getBytesUntilLimit() > 0) {
                                    this.distances_.addFloat(codedInputStream.readFloat());
                                }
                                codedInputStream.popLimit(iPushLimit);
                            } else if (tag == 29) {
                                if (!(z & true)) {
                                    boolean z5 = z;
                                    this.distances_ = GeneratedMessageV3.newFloatList();
                                    z = z5 | true;
                                }
                                this.distances_.addFloat(codedInputStream.readFloat());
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
                        this.distances_.makeImmutable();
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.distances_.makeImmutable();
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return VisionMessage.internal_static_autel_protocol_VisionRadarInfo_descriptor;
        }

        public static VisionRadarInfo parseFrom(ByteBuffer byteBuffer) {
            return (VisionRadarInfo) PARSER.parseFrom(byteBuffer);
        }

        public static VisionRadarInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionRadarInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static VisionRadarInfo parseFrom(ByteString byteString) {
            return (VisionRadarInfo) PARSER.parseFrom(byteString);
        }

        public static VisionRadarInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionRadarInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static VisionRadarInfo parseFrom(byte[] bArr) {
            return (VisionRadarInfo) PARSER.parseFrom(bArr);
        }

        public static VisionRadarInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionRadarInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static VisionRadarInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static VisionRadarInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static VisionRadarInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static VisionRadarInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static VisionRadarInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static VisionRadarInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10877toBuilder();
        }

        public static Builder newBuilder(VisionRadarInfo visionRadarInfo) {
            return DEFAULT_INSTANCE.m10877toBuilder().mergeFrom(visionRadarInfo);
        }

        public static VisionRadarInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<VisionRadarInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new VisionRadarInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return VisionMessage.internal_static_autel_protocol_VisionRadarInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(VisionRadarInfo.class, Builder.class);
        }

        @Override // autel.protocol.VisionMessage.VisionRadarInfoOrBuilder
        public long getTimeStamp() {
            return this.timeStamp_;
        }

        @Override // autel.protocol.VisionMessage.VisionRadarInfoOrBuilder
        public int getPosition() {
            return this.position_;
        }

        @Override // autel.protocol.VisionMessage.VisionRadarInfoOrBuilder
        public List<Float> getDistancesList() {
            return this.distances_;
        }

        @Override // autel.protocol.VisionMessage.VisionRadarInfoOrBuilder
        public int getDistancesCount() {
            return this.distances_.size();
        }

        @Override // autel.protocol.VisionMessage.VisionRadarInfoOrBuilder
        public float getDistances(int i) {
            return this.distances_.getFloat(i);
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
            long j = this.timeStamp_;
            if (j != serialVersionUID) {
                codedOutputStream.writeUInt64(1, j);
            }
            int i = this.position_;
            if (i != 0) {
                codedOutputStream.writeInt32(2, i);
            }
            if (getDistancesList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(26);
                codedOutputStream.writeUInt32NoTag(this.distancesMemoizedSerializedSize);
            }
            for (int i2 = 0; i2 < this.distances_.size(); i2++) {
                codedOutputStream.writeFloatNoTag(this.distances_.getFloat(i2));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            long j = this.timeStamp_;
            if (j != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeUInt64Size(1, j) + 0;
            }
            int i2 = this.position_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i2) + iComputeInt32Size;
            }
            int size = getDistancesList().size() * 4;
            int iComputeInt32SizeNoTag = iComputeInt32Size + size;
            if (!getDistancesList().isEmpty()) {
                iComputeInt32SizeNoTag = CodedOutputStream.computeInt32SizeNoTag(size) + iComputeInt32SizeNoTag + 1;
            }
            this.distancesMemoizedSerializedSize = size;
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32SizeNoTag;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof VisionRadarInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            VisionRadarInfo visionRadarInfo = (VisionRadarInfo) obj;
            return getTimeStamp() == visionRadarInfo.getTimeStamp() && getPosition() == visionRadarInfo.getPosition() && getDistancesList().equals(visionRadarInfo.getDistancesList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) visionRadarInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int position = getPosition() + ((((Internal.hashLong(getTimeStamp()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53);
            if (getDistancesCount() > 0) {
                position = getDistancesList().hashCode() + b.a(position, 37, 3, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (position * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10878newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10877toBuilder() {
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
        public Builder m10874newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<VisionRadarInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public VisionRadarInfo m10880getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionRadarInfoOrBuilder.class */
    public interface VisionRadarInfoOrBuilder extends MessageOrBuilder {
        long getTimeStamp();

        int getPosition();

        List<Float> getDistancesList();

        int getDistancesCount();

        float getDistances(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionRadarNtfy.class */
    public static final class VisionRadarNtfy extends GeneratedMessageV3 implements VisionRadarNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RADARINFO_FIELD_NUMBER = 1;
        private static final VisionRadarNtfy DEFAULT_INSTANCE = new VisionRadarNtfy();
        private static final Parser<VisionRadarNtfy> PARSER = new AbstractParser<VisionRadarNtfy>() { // from class: autel.protocol.VisionMessage.VisionRadarNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public VisionRadarNtfy m10928parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new VisionRadarNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private List<VisionRadarInfo> radarInfo_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionRadarNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements VisionRadarNtfyOrBuilder {
            private int bitField0_;
            private List<VisionRadarInfo> radarInfo_;
            private RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> radarInfoBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return VisionMessage.internal_static_autel_protocol_VisionRadarNtfy_descriptor;
            }

            private Builder() {
                this.radarInfo_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.radarInfo_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getRadarInfoFieldBuilder();
                }
            }

            private void ensureRadarInfoIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.radarInfo_ = new ArrayList(this.radarInfo_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> getRadarInfoFieldBuilder() {
                if (this.radarInfoBuilder_ == null) {
                    this.radarInfoBuilder_ = new RepeatedFieldBuilderV3<>(this.radarInfo_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.radarInfo_ = null;
                }
                return this.radarInfoBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return VisionMessage.internal_static_autel_protocol_VisionRadarNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(VisionRadarNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10961clear() {
                super.clear();
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.radarInfo_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return VisionMessage.internal_static_autel_protocol_VisionRadarNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionRadarNtfy m10963getDefaultInstanceForType() {
                return VisionRadarNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionRadarNtfy m10960build() throws UninitializedMessageException {
                VisionRadarNtfy visionRadarNtfyM10959buildPartial = m10959buildPartial();
                if (visionRadarNtfyM10959buildPartial.isInitialized()) {
                    return visionRadarNtfyM10959buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(visionRadarNtfyM10959buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionRadarNtfy m10959buildPartial() {
                VisionRadarNtfy visionRadarNtfy = new VisionRadarNtfy(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.radarInfo_ = Collections.unmodifiableList(this.radarInfo_);
                        this.bitField0_ &= -2;
                    }
                    visionRadarNtfy.radarInfo_ = this.radarInfo_;
                } else {
                    visionRadarNtfy.radarInfo_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return visionRadarNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10966clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10950setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10949clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10948clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10947setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10946addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10955mergeFrom(Message message) {
                if (message instanceof VisionRadarNtfy) {
                    return mergeFrom((VisionRadarNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(VisionRadarNtfy visionRadarNtfy) {
                if (visionRadarNtfy == VisionRadarNtfy.getDefaultInstance()) {
                    return this;
                }
                if (this.radarInfoBuilder_ == null) {
                    if (!visionRadarNtfy.radarInfo_.isEmpty()) {
                        if (this.radarInfo_.isEmpty()) {
                            this.radarInfo_ = visionRadarNtfy.radarInfo_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureRadarInfoIsMutable();
                            this.radarInfo_.addAll(visionRadarNtfy.radarInfo_);
                        }
                        onChanged();
                    }
                } else if (!visionRadarNtfy.radarInfo_.isEmpty()) {
                    if (this.radarInfoBuilder_.isEmpty()) {
                        this.radarInfoBuilder_.dispose();
                        this.radarInfoBuilder_ = null;
                        this.radarInfo_ = visionRadarNtfy.radarInfo_;
                        this.bitField0_ &= -2;
                        this.radarInfoBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getRadarInfoFieldBuilder() : null;
                    } else {
                        this.radarInfoBuilder_.addAllMessages(visionRadarNtfy.radarInfo_);
                    }
                }
                m10944mergeUnknownFields(((GeneratedMessageV3) visionRadarNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10964mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                VisionRadarNtfy visionRadarNtfy = null;
                try {
                    try {
                        visionRadarNtfy = (VisionRadarNtfy) VisionRadarNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw visionRadarNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((VisionRadarNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.VisionMessage.VisionRadarNtfyOrBuilder
            public List<VisionRadarInfo> getRadarInfoList() {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.radarInfo_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.VisionMessage.VisionRadarNtfyOrBuilder
            public int getRadarInfoCount() {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                return repeatedFieldBuilderV3 == null ? this.radarInfo_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.VisionMessage.VisionRadarNtfyOrBuilder
            public VisionRadarInfo getRadarInfo(int i) {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                return repeatedFieldBuilderV3 == null ? this.radarInfo_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setRadarInfo(int i, VisionRadarInfo visionRadarInfo) {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    visionRadarInfo.getClass();
                    ensureRadarInfoIsMutable();
                    this.radarInfo_.set(i, visionRadarInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, visionRadarInfo);
                }
                return this;
            }

            public Builder setRadarInfo(int i, VisionRadarInfo.Builder builder) {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureRadarInfoIsMutable();
                    this.radarInfo_.set(i, builder.m10913build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m10913build());
                }
                return this;
            }

            public Builder addRadarInfo(VisionRadarInfo visionRadarInfo) {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    visionRadarInfo.getClass();
                    ensureRadarInfoIsMutable();
                    this.radarInfo_.add(visionRadarInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(visionRadarInfo);
                }
                return this;
            }

            public Builder addRadarInfo(int i, VisionRadarInfo visionRadarInfo) {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    visionRadarInfo.getClass();
                    ensureRadarInfoIsMutable();
                    this.radarInfo_.add(i, visionRadarInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, visionRadarInfo);
                }
                return this;
            }

            public Builder addRadarInfo(VisionRadarInfo.Builder builder) {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureRadarInfoIsMutable();
                    this.radarInfo_.add(builder.m10913build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m10913build());
                }
                return this;
            }

            public Builder addRadarInfo(int i, VisionRadarInfo.Builder builder) {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureRadarInfoIsMutable();
                    this.radarInfo_.add(i, builder.m10913build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m10913build());
                }
                return this;
            }

            public Builder addAllRadarInfo(Iterable<? extends VisionRadarInfo> iterable) {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureRadarInfoIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.radarInfo_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearRadarInfo() {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.radarInfo_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeRadarInfo(int i) {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureRadarInfoIsMutable();
                    this.radarInfo_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public VisionRadarInfo.Builder getRadarInfoBuilder(int i) {
                return getRadarInfoFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.VisionMessage.VisionRadarNtfyOrBuilder
            public VisionRadarInfoOrBuilder getRadarInfoOrBuilder(int i) {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                return repeatedFieldBuilderV3 == null ? this.radarInfo_.get(i) : (VisionRadarInfoOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.VisionMessage.VisionRadarNtfyOrBuilder
            public List<? extends VisionRadarInfoOrBuilder> getRadarInfoOrBuilderList() {
                RepeatedFieldBuilderV3<VisionRadarInfo, VisionRadarInfo.Builder, VisionRadarInfoOrBuilder> repeatedFieldBuilderV3 = this.radarInfoBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.radarInfo_);
            }

            public VisionRadarInfo.Builder addRadarInfoBuilder() {
                return getRadarInfoFieldBuilder().addBuilder(VisionRadarInfo.getDefaultInstance());
            }

            public VisionRadarInfo.Builder addRadarInfoBuilder(int i) {
                return getRadarInfoFieldBuilder().addBuilder(i, VisionRadarInfo.getDefaultInstance());
            }

            public List<VisionRadarInfo.Builder> getRadarInfoBuilderList() {
                return getRadarInfoFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10945setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10944mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private VisionRadarNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private VisionRadarNtfy() {
            this.memoizedIsInitialized = (byte) -1;
            this.radarInfo_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private VisionRadarNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                            this.radarInfo_ = new ArrayList();
                                            z = z3 | true;
                                        }
                                        this.radarInfo_.add((VisionRadarInfo) codedInputStream.readMessage(VisionRadarInfo.parser(), extensionRegistryLite));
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
                        this.radarInfo_ = Collections.unmodifiableList(this.radarInfo_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.radarInfo_ = Collections.unmodifiableList(this.radarInfo_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return VisionMessage.internal_static_autel_protocol_VisionRadarNtfy_descriptor;
        }

        public static VisionRadarNtfy parseFrom(ByteBuffer byteBuffer) {
            return (VisionRadarNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static VisionRadarNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionRadarNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static VisionRadarNtfy parseFrom(ByteString byteString) {
            return (VisionRadarNtfy) PARSER.parseFrom(byteString);
        }

        public static VisionRadarNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionRadarNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static VisionRadarNtfy parseFrom(byte[] bArr) {
            return (VisionRadarNtfy) PARSER.parseFrom(bArr);
        }

        public static VisionRadarNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionRadarNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static VisionRadarNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static VisionRadarNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static VisionRadarNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static VisionRadarNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static VisionRadarNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static VisionRadarNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10924toBuilder();
        }

        public static Builder newBuilder(VisionRadarNtfy visionRadarNtfy) {
            return DEFAULT_INSTANCE.m10924toBuilder().mergeFrom(visionRadarNtfy);
        }

        public static VisionRadarNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<VisionRadarNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new VisionRadarNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return VisionMessage.internal_static_autel_protocol_VisionRadarNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(VisionRadarNtfy.class, Builder.class);
        }

        @Override // autel.protocol.VisionMessage.VisionRadarNtfyOrBuilder
        public List<VisionRadarInfo> getRadarInfoList() {
            return this.radarInfo_;
        }

        @Override // autel.protocol.VisionMessage.VisionRadarNtfyOrBuilder
        public List<? extends VisionRadarInfoOrBuilder> getRadarInfoOrBuilderList() {
            return this.radarInfo_;
        }

        @Override // autel.protocol.VisionMessage.VisionRadarNtfyOrBuilder
        public int getRadarInfoCount() {
            return this.radarInfo_.size();
        }

        @Override // autel.protocol.VisionMessage.VisionRadarNtfyOrBuilder
        public VisionRadarInfo getRadarInfo(int i) {
            return this.radarInfo_.get(i);
        }

        @Override // autel.protocol.VisionMessage.VisionRadarNtfyOrBuilder
        public VisionRadarInfoOrBuilder getRadarInfoOrBuilder(int i) {
            return this.radarInfo_.get(i);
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
            for (int i = 0; i < this.radarInfo_.size(); i++) {
                codedOutputStream.writeMessage(1, this.radarInfo_.get(i));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.radarInfo_.size(); i2++) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(1, this.radarInfo_.get(i2)) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof VisionRadarNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            VisionRadarNtfy visionRadarNtfy = (VisionRadarNtfy) obj;
            return getRadarInfoList().equals(visionRadarNtfy.getRadarInfoList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) visionRadarNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getRadarInfoCount() > 0) {
                iHashCode = getRadarInfoList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10925newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10924toBuilder() {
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
        public Builder m10921newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<VisionRadarNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public VisionRadarNtfy m10927getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionRadarNtfyOrBuilder.class */
    public interface VisionRadarNtfyOrBuilder extends MessageOrBuilder {
        List<VisionRadarInfo> getRadarInfoList();

        VisionRadarInfo getRadarInfo(int i);

        int getRadarInfoCount();

        List<? extends VisionRadarInfoOrBuilder> getRadarInfoOrBuilderList();

        VisionRadarInfoOrBuilder getRadarInfoOrBuilder(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionRecodeDataControl.class */
    public static final class VisionRecodeDataControl extends GeneratedMessageV3 implements VisionRecodeDataControlOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DIRECTION_FIELD_NUMBER = 1;
        public static final int ARBITRARYVALUE_FIELD_NUMBER = 2;
        private static final VisionRecodeDataControl DEFAULT_INSTANCE = new VisionRecodeDataControl();
        private static final Parser<VisionRecodeDataControl> PARSER = new AbstractParser<VisionRecodeDataControl>() { // from class: autel.protocol.VisionMessage.VisionRecodeDataControl.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public VisionRecodeDataControl m10975parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new VisionRecodeDataControl(codedInputStream, extensionRegistryLite);
            }
        };
        private int direction_;
        private int arbitraryValue_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionRecodeDataControl$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements VisionRecodeDataControlOrBuilder {
            private int direction_;
            private int arbitraryValue_;

            public static final Descriptors.Descriptor getDescriptor() {
                return VisionMessage.internal_static_autel_protocol_VisionRecodeDataControl_descriptor;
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
                return VisionMessage.internal_static_autel_protocol_VisionRecodeDataControl_fieldAccessorTable.ensureFieldAccessorsInitialized(VisionRecodeDataControl.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11008clear() {
                super.clear();
                this.direction_ = 0;
                this.arbitraryValue_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return VisionMessage.internal_static_autel_protocol_VisionRecodeDataControl_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionRecodeDataControl m11010getDefaultInstanceForType() {
                return VisionRecodeDataControl.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionRecodeDataControl m11007build() throws UninitializedMessageException {
                VisionRecodeDataControl visionRecodeDataControlM11006buildPartial = m11006buildPartial();
                if (visionRecodeDataControlM11006buildPartial.isInitialized()) {
                    return visionRecodeDataControlM11006buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(visionRecodeDataControlM11006buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public VisionRecodeDataControl m11006buildPartial() {
                VisionRecodeDataControl visionRecodeDataControl = new VisionRecodeDataControl(this);
                visionRecodeDataControl.direction_ = this.direction_;
                visionRecodeDataControl.arbitraryValue_ = this.arbitraryValue_;
                onBuilt();
                return visionRecodeDataControl;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11013clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10997setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10996clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10995clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10994setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m10993addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11002mergeFrom(Message message) {
                if (message instanceof VisionRecodeDataControl) {
                    return mergeFrom((VisionRecodeDataControl) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(VisionRecodeDataControl visionRecodeDataControl) {
                if (visionRecodeDataControl == VisionRecodeDataControl.getDefaultInstance()) {
                    return this;
                }
                if (visionRecodeDataControl.getDirection() != 0) {
                    setDirection(visionRecodeDataControl.getDirection());
                }
                if (visionRecodeDataControl.getArbitraryValue() != 0) {
                    setArbitraryValue(visionRecodeDataControl.getArbitraryValue());
                }
                m10991mergeUnknownFields(((GeneratedMessageV3) visionRecodeDataControl).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11011mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                VisionRecodeDataControl visionRecodeDataControl = null;
                try {
                    try {
                        visionRecodeDataControl = (VisionRecodeDataControl) VisionRecodeDataControl.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw visionRecodeDataControl.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((VisionRecodeDataControl) null);
                    }
                }
            }

            @Override // autel.protocol.VisionMessage.VisionRecodeDataControlOrBuilder
            public int getDirection() {
                return this.direction_;
            }

            public Builder setDirection(int i) {
                this.direction_ = i;
                onChanged();
                return this;
            }

            public Builder clearDirection() {
                this.direction_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.VisionMessage.VisionRecodeDataControlOrBuilder
            public int getArbitraryValue() {
                return this.arbitraryValue_;
            }

            public Builder setArbitraryValue(int i) {
                this.arbitraryValue_ = i;
                onChanged();
                return this;
            }

            public Builder clearArbitraryValue() {
                this.arbitraryValue_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10992setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m10991mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private VisionRecodeDataControl(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private VisionRecodeDataControl() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private VisionRecodeDataControl(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.direction_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.arbitraryValue_ = codedInputStream.readInt32();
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
            return VisionMessage.internal_static_autel_protocol_VisionRecodeDataControl_descriptor;
        }

        public static VisionRecodeDataControl parseFrom(ByteBuffer byteBuffer) {
            return (VisionRecodeDataControl) PARSER.parseFrom(byteBuffer);
        }

        public static VisionRecodeDataControl parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionRecodeDataControl) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static VisionRecodeDataControl parseFrom(ByteString byteString) {
            return (VisionRecodeDataControl) PARSER.parseFrom(byteString);
        }

        public static VisionRecodeDataControl parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionRecodeDataControl) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static VisionRecodeDataControl parseFrom(byte[] bArr) {
            return (VisionRecodeDataControl) PARSER.parseFrom(bArr);
        }

        public static VisionRecodeDataControl parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (VisionRecodeDataControl) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static VisionRecodeDataControl parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static VisionRecodeDataControl parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static VisionRecodeDataControl parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static VisionRecodeDataControl parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static VisionRecodeDataControl parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static VisionRecodeDataControl parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m10971toBuilder();
        }

        public static Builder newBuilder(VisionRecodeDataControl visionRecodeDataControl) {
            return DEFAULT_INSTANCE.m10971toBuilder().mergeFrom(visionRecodeDataControl);
        }

        public static VisionRecodeDataControl getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<VisionRecodeDataControl> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new VisionRecodeDataControl();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return VisionMessage.internal_static_autel_protocol_VisionRecodeDataControl_fieldAccessorTable.ensureFieldAccessorsInitialized(VisionRecodeDataControl.class, Builder.class);
        }

        @Override // autel.protocol.VisionMessage.VisionRecodeDataControlOrBuilder
        public int getDirection() {
            return this.direction_;
        }

        @Override // autel.protocol.VisionMessage.VisionRecodeDataControlOrBuilder
        public int getArbitraryValue() {
            return this.arbitraryValue_;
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
            int i = this.direction_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.arbitraryValue_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.direction_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.arbitraryValue_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof VisionRecodeDataControl)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            VisionRecodeDataControl visionRecodeDataControl = (VisionRecodeDataControl) obj;
            return getDirection() == visionRecodeDataControl.getDirection() && getArbitraryValue() == visionRecodeDataControl.getArbitraryValue() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) visionRecodeDataControl).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getArbitraryValue() + ((((getDirection() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10972newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m10971toBuilder() {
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
        public Builder m10968newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<VisionRecodeDataControl> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public VisionRecodeDataControl m10974getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/VisionMessage$VisionRecodeDataControlOrBuilder.class */
    public interface VisionRecodeDataControlOrBuilder extends MessageOrBuilder {
        int getDirection();

        int getArbitraryValue();
    }

    private VisionMessage() {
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
        internal_static_autel_protocol_VisionRadarInfo_descriptor = descriptor2;
        internal_static_autel_protocol_VisionRadarInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"TimeStamp", "Position", "Distances"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_VisionRadarNtfy_descriptor = descriptor3;
        internal_static_autel_protocol_VisionRadarNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"RadarInfo"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_VisionBottomLedStatus_descriptor = descriptor4;
        internal_static_autel_protocol_VisionBottomLedStatus_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"BottomLedStatus"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_VisionRecodeDataControl_descriptor = descriptor5;
        internal_static_autel_protocol_VisionRecodeDataControl_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Direction", "ArbitraryValue"});
        VisionDefine.getDescriptor();
    }
}
