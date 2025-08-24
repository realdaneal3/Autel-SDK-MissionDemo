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

/* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage.class */
public final class AirLinkMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_AirLinkSignalStrengthNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_AirLinkSignalStrengthNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_AirLinkMatchCostTime_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_AirLinkMatchCostTime_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DisplayCameraInfoItem_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DisplayCameraInfoItem_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DisplayCameraInfoList_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DisplayCameraInfoList_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0014AirLinkMessage.proto\u0012\u000eautel.protocol\u001a\u0013AirLinkDefine.proto\"[\n\u0019AirLinkSignalStrengthNtfy\u0012\"\n\u001ainterferenceSignalStrength\u0018\u0001 \u0001(\u0005\u0012\u001a\n\u0012realSignalStrength\u0018\u0002 \u0001(\u0005\"<\n\u0014AirLinkMatchCostTime\u0012\u0012\n\ndeviceType\u0018\u0001 \u0001(\u0005\u0012\u0010\n\bcostTime\u0018\u0002 \u0001(\u0005\"8\n\u0015DisplayCameraInfoItem\u0012\r\n\u0005label\u0018\u0001 \u0001(\t\u0012\u0010\n\bcaremaID\u0018\u0002 \u0001(\u0005\"]\n\u0015DisplayCameraInfoList\u0012D\n\u0015displayCameraInfoList\u0018\u0001 \u0003(\u000b2%.autel.protocol.DisplayCameraInfoItemb\u0006proto3"}, new Descriptors.FileDescriptor[]{AirLinkDefine.getDescriptor()});

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$AirLinkMatchCostTime.class */
    public static final class AirLinkMatchCostTime extends GeneratedMessageV3 implements AirLinkMatchCostTimeOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DEVICETYPE_FIELD_NUMBER = 1;
        public static final int COSTTIME_FIELD_NUMBER = 2;
        private static final AirLinkMatchCostTime DEFAULT_INSTANCE = new AirLinkMatchCostTime();
        private static final Parser<AirLinkMatchCostTime> PARSER = new AbstractParser<AirLinkMatchCostTime>() { // from class: autel.protocol.AirLinkMessage.AirLinkMatchCostTime.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public AirLinkMatchCostTime m447parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new AirLinkMatchCostTime(codedInputStream, extensionRegistryLite);
            }
        };
        private int deviceType_;
        private int costTime_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$AirLinkMatchCostTime$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AirLinkMatchCostTimeOrBuilder {
            private int deviceType_;
            private int costTime_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AirLinkMessage.internal_static_autel_protocol_AirLinkMatchCostTime_descriptor;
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
                return AirLinkMessage.internal_static_autel_protocol_AirLinkMatchCostTime_fieldAccessorTable.ensureFieldAccessorsInitialized(AirLinkMatchCostTime.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m480clear() {
                super.clear();
                this.deviceType_ = 0;
                this.costTime_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AirLinkMessage.internal_static_autel_protocol_AirLinkMatchCostTime_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AirLinkMatchCostTime m482getDefaultInstanceForType() {
                return AirLinkMatchCostTime.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AirLinkMatchCostTime m479build() throws UninitializedMessageException {
                AirLinkMatchCostTime airLinkMatchCostTimeM478buildPartial = m478buildPartial();
                if (airLinkMatchCostTimeM478buildPartial.isInitialized()) {
                    return airLinkMatchCostTimeM478buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(airLinkMatchCostTimeM478buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AirLinkMatchCostTime m478buildPartial() {
                AirLinkMatchCostTime airLinkMatchCostTime = new AirLinkMatchCostTime(this);
                airLinkMatchCostTime.deviceType_ = this.deviceType_;
                airLinkMatchCostTime.costTime_ = this.costTime_;
                onBuilt();
                return airLinkMatchCostTime;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m485clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m469setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m468clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m467clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m466setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m465addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m474mergeFrom(Message message) {
                if (message instanceof AirLinkMatchCostTime) {
                    return mergeFrom((AirLinkMatchCostTime) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AirLinkMatchCostTime airLinkMatchCostTime) {
                if (airLinkMatchCostTime == AirLinkMatchCostTime.getDefaultInstance()) {
                    return this;
                }
                if (airLinkMatchCostTime.getDeviceType() != 0) {
                    setDeviceType(airLinkMatchCostTime.getDeviceType());
                }
                if (airLinkMatchCostTime.getCostTime() != 0) {
                    setCostTime(airLinkMatchCostTime.getCostTime());
                }
                m463mergeUnknownFields(((GeneratedMessageV3) airLinkMatchCostTime).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m483mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                AirLinkMatchCostTime airLinkMatchCostTime = null;
                try {
                    try {
                        airLinkMatchCostTime = (AirLinkMatchCostTime) AirLinkMatchCostTime.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw airLinkMatchCostTime.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((AirLinkMatchCostTime) null);
                    }
                }
            }

            @Override // autel.protocol.AirLinkMessage.AirLinkMatchCostTimeOrBuilder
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

            @Override // autel.protocol.AirLinkMessage.AirLinkMatchCostTimeOrBuilder
            public int getCostTime() {
                return this.costTime_;
            }

            public Builder setCostTime(int i) {
                this.costTime_ = i;
                onChanged();
                return this;
            }

            public Builder clearCostTime() {
                this.costTime_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m464setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m463mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private AirLinkMatchCostTime(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private AirLinkMatchCostTime() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private AirLinkMatchCostTime(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.deviceType_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.costTime_ = codedInputStream.readInt32();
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
            return AirLinkMessage.internal_static_autel_protocol_AirLinkMatchCostTime_descriptor;
        }

        public static AirLinkMatchCostTime parseFrom(ByteBuffer byteBuffer) {
            return (AirLinkMatchCostTime) PARSER.parseFrom(byteBuffer);
        }

        public static AirLinkMatchCostTime parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (AirLinkMatchCostTime) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AirLinkMatchCostTime parseFrom(ByteString byteString) {
            return (AirLinkMatchCostTime) PARSER.parseFrom(byteString);
        }

        public static AirLinkMatchCostTime parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (AirLinkMatchCostTime) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AirLinkMatchCostTime parseFrom(byte[] bArr) {
            return (AirLinkMatchCostTime) PARSER.parseFrom(bArr);
        }

        public static AirLinkMatchCostTime parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (AirLinkMatchCostTime) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AirLinkMatchCostTime parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AirLinkMatchCostTime parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AirLinkMatchCostTime parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AirLinkMatchCostTime parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AirLinkMatchCostTime parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AirLinkMatchCostTime parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m443toBuilder();
        }

        public static Builder newBuilder(AirLinkMatchCostTime airLinkMatchCostTime) {
            return DEFAULT_INSTANCE.m443toBuilder().mergeFrom(airLinkMatchCostTime);
        }

        public static AirLinkMatchCostTime getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AirLinkMatchCostTime> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AirLinkMatchCostTime();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AirLinkMessage.internal_static_autel_protocol_AirLinkMatchCostTime_fieldAccessorTable.ensureFieldAccessorsInitialized(AirLinkMatchCostTime.class, Builder.class);
        }

        @Override // autel.protocol.AirLinkMessage.AirLinkMatchCostTimeOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // autel.protocol.AirLinkMessage.AirLinkMatchCostTimeOrBuilder
        public int getCostTime() {
            return this.costTime_;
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
            int i = this.deviceType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.costTime_;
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
            int i2 = this.deviceType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.costTime_;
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
            if (!(obj instanceof AirLinkMatchCostTime)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            AirLinkMatchCostTime airLinkMatchCostTime = (AirLinkMatchCostTime) obj;
            return getDeviceType() == airLinkMatchCostTime.getDeviceType() && getCostTime() == airLinkMatchCostTime.getCostTime() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) airLinkMatchCostTime).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getCostTime() + ((((getDeviceType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m444newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m443toBuilder() {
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
        public Builder m440newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<AirLinkMatchCostTime> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public AirLinkMatchCostTime m446getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$AirLinkMatchCostTimeOrBuilder.class */
    public interface AirLinkMatchCostTimeOrBuilder extends MessageOrBuilder {
        int getDeviceType();

        int getCostTime();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$AirLinkSignalStrengthNtfy.class */
    public static final class AirLinkSignalStrengthNtfy extends GeneratedMessageV3 implements AirLinkSignalStrengthNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int INTERFERENCESIGNALSTRENGTH_FIELD_NUMBER = 1;
        public static final int REALSIGNALSTRENGTH_FIELD_NUMBER = 2;
        private static final AirLinkSignalStrengthNtfy DEFAULT_INSTANCE = new AirLinkSignalStrengthNtfy();
        private static final Parser<AirLinkSignalStrengthNtfy> PARSER = new AbstractParser<AirLinkSignalStrengthNtfy>() { // from class: autel.protocol.AirLinkMessage.AirLinkSignalStrengthNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public AirLinkSignalStrengthNtfy m494parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new AirLinkSignalStrengthNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int interferenceSignalStrength_;
        private int realSignalStrength_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$AirLinkSignalStrengthNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AirLinkSignalStrengthNtfyOrBuilder {
            private int interferenceSignalStrength_;
            private int realSignalStrength_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AirLinkMessage.internal_static_autel_protocol_AirLinkSignalStrengthNtfy_descriptor;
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
                return AirLinkMessage.internal_static_autel_protocol_AirLinkSignalStrengthNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(AirLinkSignalStrengthNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m527clear() {
                super.clear();
                this.interferenceSignalStrength_ = 0;
                this.realSignalStrength_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AirLinkMessage.internal_static_autel_protocol_AirLinkSignalStrengthNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AirLinkSignalStrengthNtfy m529getDefaultInstanceForType() {
                return AirLinkSignalStrengthNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AirLinkSignalStrengthNtfy m526build() throws UninitializedMessageException {
                AirLinkSignalStrengthNtfy airLinkSignalStrengthNtfyM525buildPartial = m525buildPartial();
                if (airLinkSignalStrengthNtfyM525buildPartial.isInitialized()) {
                    return airLinkSignalStrengthNtfyM525buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(airLinkSignalStrengthNtfyM525buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AirLinkSignalStrengthNtfy m525buildPartial() {
                AirLinkSignalStrengthNtfy airLinkSignalStrengthNtfy = new AirLinkSignalStrengthNtfy(this);
                airLinkSignalStrengthNtfy.interferenceSignalStrength_ = this.interferenceSignalStrength_;
                airLinkSignalStrengthNtfy.realSignalStrength_ = this.realSignalStrength_;
                onBuilt();
                return airLinkSignalStrengthNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m532clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m516setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m515clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m514clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m513setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m512addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m521mergeFrom(Message message) {
                if (message instanceof AirLinkSignalStrengthNtfy) {
                    return mergeFrom((AirLinkSignalStrengthNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AirLinkSignalStrengthNtfy airLinkSignalStrengthNtfy) {
                if (airLinkSignalStrengthNtfy == AirLinkSignalStrengthNtfy.getDefaultInstance()) {
                    return this;
                }
                if (airLinkSignalStrengthNtfy.getInterferenceSignalStrength() != 0) {
                    setInterferenceSignalStrength(airLinkSignalStrengthNtfy.getInterferenceSignalStrength());
                }
                if (airLinkSignalStrengthNtfy.getRealSignalStrength() != 0) {
                    setRealSignalStrength(airLinkSignalStrengthNtfy.getRealSignalStrength());
                }
                m510mergeUnknownFields(((GeneratedMessageV3) airLinkSignalStrengthNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m530mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                AirLinkSignalStrengthNtfy airLinkSignalStrengthNtfy = null;
                try {
                    try {
                        airLinkSignalStrengthNtfy = (AirLinkSignalStrengthNtfy) AirLinkSignalStrengthNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw airLinkSignalStrengthNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((AirLinkSignalStrengthNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.AirLinkMessage.AirLinkSignalStrengthNtfyOrBuilder
            public int getInterferenceSignalStrength() {
                return this.interferenceSignalStrength_;
            }

            public Builder setInterferenceSignalStrength(int i) {
                this.interferenceSignalStrength_ = i;
                onChanged();
                return this;
            }

            public Builder clearInterferenceSignalStrength() {
                this.interferenceSignalStrength_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AirLinkMessage.AirLinkSignalStrengthNtfyOrBuilder
            public int getRealSignalStrength() {
                return this.realSignalStrength_;
            }

            public Builder setRealSignalStrength(int i) {
                this.realSignalStrength_ = i;
                onChanged();
                return this;
            }

            public Builder clearRealSignalStrength() {
                this.realSignalStrength_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m511setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m510mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private AirLinkSignalStrengthNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private AirLinkSignalStrengthNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private AirLinkSignalStrengthNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.interferenceSignalStrength_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.realSignalStrength_ = codedInputStream.readInt32();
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
            return AirLinkMessage.internal_static_autel_protocol_AirLinkSignalStrengthNtfy_descriptor;
        }

        public static AirLinkSignalStrengthNtfy parseFrom(ByteBuffer byteBuffer) {
            return (AirLinkSignalStrengthNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static AirLinkSignalStrengthNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (AirLinkSignalStrengthNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AirLinkSignalStrengthNtfy parseFrom(ByteString byteString) {
            return (AirLinkSignalStrengthNtfy) PARSER.parseFrom(byteString);
        }

        public static AirLinkSignalStrengthNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (AirLinkSignalStrengthNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AirLinkSignalStrengthNtfy parseFrom(byte[] bArr) {
            return (AirLinkSignalStrengthNtfy) PARSER.parseFrom(bArr);
        }

        public static AirLinkSignalStrengthNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (AirLinkSignalStrengthNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AirLinkSignalStrengthNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AirLinkSignalStrengthNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AirLinkSignalStrengthNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AirLinkSignalStrengthNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AirLinkSignalStrengthNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AirLinkSignalStrengthNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m490toBuilder();
        }

        public static Builder newBuilder(AirLinkSignalStrengthNtfy airLinkSignalStrengthNtfy) {
            return DEFAULT_INSTANCE.m490toBuilder().mergeFrom(airLinkSignalStrengthNtfy);
        }

        public static AirLinkSignalStrengthNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AirLinkSignalStrengthNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AirLinkSignalStrengthNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AirLinkMessage.internal_static_autel_protocol_AirLinkSignalStrengthNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(AirLinkSignalStrengthNtfy.class, Builder.class);
        }

        @Override // autel.protocol.AirLinkMessage.AirLinkSignalStrengthNtfyOrBuilder
        public int getInterferenceSignalStrength() {
            return this.interferenceSignalStrength_;
        }

        @Override // autel.protocol.AirLinkMessage.AirLinkSignalStrengthNtfyOrBuilder
        public int getRealSignalStrength() {
            return this.realSignalStrength_;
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
            int i = this.interferenceSignalStrength_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.realSignalStrength_;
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
            int i2 = this.interferenceSignalStrength_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.realSignalStrength_;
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
            if (!(obj instanceof AirLinkSignalStrengthNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            AirLinkSignalStrengthNtfy airLinkSignalStrengthNtfy = (AirLinkSignalStrengthNtfy) obj;
            return getInterferenceSignalStrength() == airLinkSignalStrengthNtfy.getInterferenceSignalStrength() && getRealSignalStrength() == airLinkSignalStrengthNtfy.getRealSignalStrength() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) airLinkSignalStrengthNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getRealSignalStrength() + ((((getInterferenceSignalStrength() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m491newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m490toBuilder() {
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
        public Builder m487newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<AirLinkSignalStrengthNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public AirLinkSignalStrengthNtfy m493getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$AirLinkSignalStrengthNtfyOrBuilder.class */
    public interface AirLinkSignalStrengthNtfyOrBuilder extends MessageOrBuilder {
        int getInterferenceSignalStrength();

        int getRealSignalStrength();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$DisplayCameraInfoItem.class */
    public static final class DisplayCameraInfoItem extends GeneratedMessageV3 implements DisplayCameraInfoItemOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int LABEL_FIELD_NUMBER = 1;
        public static final int CAREMAID_FIELD_NUMBER = 2;
        private static final DisplayCameraInfoItem DEFAULT_INSTANCE = new DisplayCameraInfoItem();
        private static final Parser<DisplayCameraInfoItem> PARSER = new AbstractParser<DisplayCameraInfoItem>() { // from class: autel.protocol.AirLinkMessage.DisplayCameraInfoItem.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DisplayCameraInfoItem m541parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DisplayCameraInfoItem(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object label_;
        private int caremaID_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$DisplayCameraInfoItem$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DisplayCameraInfoItemOrBuilder {
            private Object label_;
            private int caremaID_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AirLinkMessage.internal_static_autel_protocol_DisplayCameraInfoItem_descriptor;
            }

            private Builder() {
                this.label_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.label_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AirLinkMessage.internal_static_autel_protocol_DisplayCameraInfoItem_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayCameraInfoItem.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m574clear() {
                super.clear();
                this.label_ = "";
                this.caremaID_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AirLinkMessage.internal_static_autel_protocol_DisplayCameraInfoItem_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DisplayCameraInfoItem m576getDefaultInstanceForType() {
                return DisplayCameraInfoItem.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DisplayCameraInfoItem m573build() throws UninitializedMessageException {
                DisplayCameraInfoItem displayCameraInfoItemM572buildPartial = m572buildPartial();
                if (displayCameraInfoItemM572buildPartial.isInitialized()) {
                    return displayCameraInfoItemM572buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(displayCameraInfoItemM572buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DisplayCameraInfoItem m572buildPartial() {
                DisplayCameraInfoItem displayCameraInfoItem = new DisplayCameraInfoItem(this);
                displayCameraInfoItem.label_ = this.label_;
                displayCameraInfoItem.caremaID_ = this.caremaID_;
                onBuilt();
                return displayCameraInfoItem;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m579clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m563setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m562clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m561clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m560setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m559addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m568mergeFrom(Message message) {
                if (message instanceof DisplayCameraInfoItem) {
                    return mergeFrom((DisplayCameraInfoItem) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DisplayCameraInfoItem displayCameraInfoItem) {
                if (displayCameraInfoItem == DisplayCameraInfoItem.getDefaultInstance()) {
                    return this;
                }
                if (!displayCameraInfoItem.getLabel().isEmpty()) {
                    this.label_ = displayCameraInfoItem.label_;
                    onChanged();
                }
                if (displayCameraInfoItem.getCaremaID() != 0) {
                    setCaremaID(displayCameraInfoItem.getCaremaID());
                }
                m557mergeUnknownFields(((GeneratedMessageV3) displayCameraInfoItem).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m577mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DisplayCameraInfoItem displayCameraInfoItem = null;
                try {
                    try {
                        displayCameraInfoItem = (DisplayCameraInfoItem) DisplayCameraInfoItem.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw displayCameraInfoItem.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DisplayCameraInfoItem) null);
                    }
                }
            }

            @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoItemOrBuilder
            public String getLabel() {
                Object obj = this.label_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.label_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoItemOrBuilder
            public ByteString getLabelBytes() {
                Object obj = this.label_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.label_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setLabel(String str) {
                str.getClass();
                this.label_ = str;
                onChanged();
                return this;
            }

            public Builder clearLabel() {
                this.label_ = DisplayCameraInfoItem.getDefaultInstance().getLabel();
                onChanged();
                return this;
            }

            public Builder setLabelBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.label_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoItemOrBuilder
            public int getCaremaID() {
                return this.caremaID_;
            }

            public Builder setCaremaID(int i) {
                this.caremaID_ = i;
                onChanged();
                return this;
            }

            public Builder clearCaremaID() {
                this.caremaID_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m558setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m557mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DisplayCameraInfoItem(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DisplayCameraInfoItem() {
            this.memoizedIsInitialized = (byte) -1;
            this.label_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DisplayCameraInfoItem(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.label_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 16) {
                                    this.caremaID_ = codedInputStream.readInt32();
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
            return AirLinkMessage.internal_static_autel_protocol_DisplayCameraInfoItem_descriptor;
        }

        public static DisplayCameraInfoItem parseFrom(ByteBuffer byteBuffer) {
            return (DisplayCameraInfoItem) PARSER.parseFrom(byteBuffer);
        }

        public static DisplayCameraInfoItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DisplayCameraInfoItem) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DisplayCameraInfoItem parseFrom(ByteString byteString) {
            return (DisplayCameraInfoItem) PARSER.parseFrom(byteString);
        }

        public static DisplayCameraInfoItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DisplayCameraInfoItem) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DisplayCameraInfoItem parseFrom(byte[] bArr) {
            return (DisplayCameraInfoItem) PARSER.parseFrom(bArr);
        }

        public static DisplayCameraInfoItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DisplayCameraInfoItem) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DisplayCameraInfoItem parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DisplayCameraInfoItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DisplayCameraInfoItem parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DisplayCameraInfoItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DisplayCameraInfoItem parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DisplayCameraInfoItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m537toBuilder();
        }

        public static Builder newBuilder(DisplayCameraInfoItem displayCameraInfoItem) {
            return DEFAULT_INSTANCE.m537toBuilder().mergeFrom(displayCameraInfoItem);
        }

        public static DisplayCameraInfoItem getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DisplayCameraInfoItem> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DisplayCameraInfoItem();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AirLinkMessage.internal_static_autel_protocol_DisplayCameraInfoItem_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayCameraInfoItem.class, Builder.class);
        }

        @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoItemOrBuilder
        public String getLabel() {
            Object obj = this.label_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.label_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoItemOrBuilder
        public ByteString getLabelBytes() {
            Object obj = this.label_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.label_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoItemOrBuilder
        public int getCaremaID() {
            return this.caremaID_;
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
            if (!GeneratedMessageV3.isStringEmpty(this.label_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.label_);
            }
            int i = this.caremaID_;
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
            if (!GeneratedMessageV3.isStringEmpty(this.label_)) {
                iComputeInt32Size = GeneratedMessageV3.computeStringSize(1, this.label_) + 0;
            }
            int i2 = this.caremaID_;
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
            if (!(obj instanceof DisplayCameraInfoItem)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DisplayCameraInfoItem displayCameraInfoItem = (DisplayCameraInfoItem) obj;
            return getLabel().equals(displayCameraInfoItem.getLabel()) && getCaremaID() == displayCameraInfoItem.getCaremaID() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) displayCameraInfoItem).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getCaremaID() + ((((getLabel().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m538newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m537toBuilder() {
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
        public Builder m534newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DisplayCameraInfoItem> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DisplayCameraInfoItem m540getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$DisplayCameraInfoItemOrBuilder.class */
    public interface DisplayCameraInfoItemOrBuilder extends MessageOrBuilder {
        String getLabel();

        ByteString getLabelBytes();

        int getCaremaID();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$DisplayCameraInfoList.class */
    public static final class DisplayCameraInfoList extends GeneratedMessageV3 implements DisplayCameraInfoListOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DISPLAYCAMERAINFOLIST_FIELD_NUMBER = 1;
        private static final DisplayCameraInfoList DEFAULT_INSTANCE = new DisplayCameraInfoList();
        private static final Parser<DisplayCameraInfoList> PARSER = new AbstractParser<DisplayCameraInfoList>() { // from class: autel.protocol.AirLinkMessage.DisplayCameraInfoList.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DisplayCameraInfoList m588parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DisplayCameraInfoList(codedInputStream, extensionRegistryLite);
            }
        };
        private List<DisplayCameraInfoItem> displayCameraInfoList_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$DisplayCameraInfoList$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DisplayCameraInfoListOrBuilder {
            private int bitField0_;
            private List<DisplayCameraInfoItem> displayCameraInfoList_;
            private RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> displayCameraInfoListBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AirLinkMessage.internal_static_autel_protocol_DisplayCameraInfoList_descriptor;
            }

            private Builder() {
                this.displayCameraInfoList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.displayCameraInfoList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getDisplayCameraInfoListFieldBuilder();
                }
            }

            private void ensureDisplayCameraInfoListIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.displayCameraInfoList_ = new ArrayList(this.displayCameraInfoList_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> getDisplayCameraInfoListFieldBuilder() {
                if (this.displayCameraInfoListBuilder_ == null) {
                    this.displayCameraInfoListBuilder_ = new RepeatedFieldBuilderV3<>(this.displayCameraInfoList_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.displayCameraInfoList_ = null;
                }
                return this.displayCameraInfoListBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AirLinkMessage.internal_static_autel_protocol_DisplayCameraInfoList_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayCameraInfoList.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m621clear() {
                super.clear();
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.displayCameraInfoList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AirLinkMessage.internal_static_autel_protocol_DisplayCameraInfoList_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DisplayCameraInfoList m623getDefaultInstanceForType() {
                return DisplayCameraInfoList.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DisplayCameraInfoList m620build() throws UninitializedMessageException {
                DisplayCameraInfoList displayCameraInfoListM619buildPartial = m619buildPartial();
                if (displayCameraInfoListM619buildPartial.isInitialized()) {
                    return displayCameraInfoListM619buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(displayCameraInfoListM619buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DisplayCameraInfoList m619buildPartial() {
                DisplayCameraInfoList displayCameraInfoList = new DisplayCameraInfoList(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.displayCameraInfoList_ = Collections.unmodifiableList(this.displayCameraInfoList_);
                        this.bitField0_ &= -2;
                    }
                    displayCameraInfoList.displayCameraInfoList_ = this.displayCameraInfoList_;
                } else {
                    displayCameraInfoList.displayCameraInfoList_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return displayCameraInfoList;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m626clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m610setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m609clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m608clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m607setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m606addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m615mergeFrom(Message message) {
                if (message instanceof DisplayCameraInfoList) {
                    return mergeFrom((DisplayCameraInfoList) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DisplayCameraInfoList displayCameraInfoList) {
                if (displayCameraInfoList == DisplayCameraInfoList.getDefaultInstance()) {
                    return this;
                }
                if (this.displayCameraInfoListBuilder_ == null) {
                    if (!displayCameraInfoList.displayCameraInfoList_.isEmpty()) {
                        if (this.displayCameraInfoList_.isEmpty()) {
                            this.displayCameraInfoList_ = displayCameraInfoList.displayCameraInfoList_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureDisplayCameraInfoListIsMutable();
                            this.displayCameraInfoList_.addAll(displayCameraInfoList.displayCameraInfoList_);
                        }
                        onChanged();
                    }
                } else if (!displayCameraInfoList.displayCameraInfoList_.isEmpty()) {
                    if (this.displayCameraInfoListBuilder_.isEmpty()) {
                        this.displayCameraInfoListBuilder_.dispose();
                        this.displayCameraInfoListBuilder_ = null;
                        this.displayCameraInfoList_ = displayCameraInfoList.displayCameraInfoList_;
                        this.bitField0_ &= -2;
                        this.displayCameraInfoListBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getDisplayCameraInfoListFieldBuilder() : null;
                    } else {
                        this.displayCameraInfoListBuilder_.addAllMessages(displayCameraInfoList.displayCameraInfoList_);
                    }
                }
                m604mergeUnknownFields(((GeneratedMessageV3) displayCameraInfoList).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m624mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DisplayCameraInfoList displayCameraInfoList = null;
                try {
                    try {
                        displayCameraInfoList = (DisplayCameraInfoList) DisplayCameraInfoList.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw displayCameraInfoList.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DisplayCameraInfoList) null);
                    }
                }
            }

            @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoListOrBuilder
            public List<DisplayCameraInfoItem> getDisplayCameraInfoListList() {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.displayCameraInfoList_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoListOrBuilder
            public int getDisplayCameraInfoListCount() {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.displayCameraInfoList_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoListOrBuilder
            public DisplayCameraInfoItem getDisplayCameraInfoList(int i) {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.displayCameraInfoList_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setDisplayCameraInfoList(int i, DisplayCameraInfoItem displayCameraInfoItem) {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    displayCameraInfoItem.getClass();
                    ensureDisplayCameraInfoListIsMutable();
                    this.displayCameraInfoList_.set(i, displayCameraInfoItem);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, displayCameraInfoItem);
                }
                return this;
            }

            public Builder setDisplayCameraInfoList(int i, DisplayCameraInfoItem.Builder builder) {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDisplayCameraInfoListIsMutable();
                    this.displayCameraInfoList_.set(i, builder.m573build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m573build());
                }
                return this;
            }

            public Builder addDisplayCameraInfoList(DisplayCameraInfoItem displayCameraInfoItem) {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    displayCameraInfoItem.getClass();
                    ensureDisplayCameraInfoListIsMutable();
                    this.displayCameraInfoList_.add(displayCameraInfoItem);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(displayCameraInfoItem);
                }
                return this;
            }

            public Builder addDisplayCameraInfoList(int i, DisplayCameraInfoItem displayCameraInfoItem) {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    displayCameraInfoItem.getClass();
                    ensureDisplayCameraInfoListIsMutable();
                    this.displayCameraInfoList_.add(i, displayCameraInfoItem);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, displayCameraInfoItem);
                }
                return this;
            }

            public Builder addDisplayCameraInfoList(DisplayCameraInfoItem.Builder builder) {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDisplayCameraInfoListIsMutable();
                    this.displayCameraInfoList_.add(builder.m573build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m573build());
                }
                return this;
            }

            public Builder addDisplayCameraInfoList(int i, DisplayCameraInfoItem.Builder builder) {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDisplayCameraInfoListIsMutable();
                    this.displayCameraInfoList_.add(i, builder.m573build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m573build());
                }
                return this;
            }

            public Builder addAllDisplayCameraInfoList(Iterable<? extends DisplayCameraInfoItem> iterable) {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDisplayCameraInfoListIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.displayCameraInfoList_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearDisplayCameraInfoList() {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.displayCameraInfoList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeDisplayCameraInfoList(int i) {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureDisplayCameraInfoListIsMutable();
                    this.displayCameraInfoList_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public DisplayCameraInfoItem.Builder getDisplayCameraInfoListBuilder(int i) {
                return getDisplayCameraInfoListFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoListOrBuilder
            public DisplayCameraInfoItemOrBuilder getDisplayCameraInfoListOrBuilder(int i) {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.displayCameraInfoList_.get(i) : (DisplayCameraInfoItemOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoListOrBuilder
            public List<? extends DisplayCameraInfoItemOrBuilder> getDisplayCameraInfoListOrBuilderList() {
                RepeatedFieldBuilderV3<DisplayCameraInfoItem, DisplayCameraInfoItem.Builder, DisplayCameraInfoItemOrBuilder> repeatedFieldBuilderV3 = this.displayCameraInfoListBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.displayCameraInfoList_);
            }

            public DisplayCameraInfoItem.Builder addDisplayCameraInfoListBuilder() {
                return getDisplayCameraInfoListFieldBuilder().addBuilder(DisplayCameraInfoItem.getDefaultInstance());
            }

            public DisplayCameraInfoItem.Builder addDisplayCameraInfoListBuilder(int i) {
                return getDisplayCameraInfoListFieldBuilder().addBuilder(i, DisplayCameraInfoItem.getDefaultInstance());
            }

            public List<DisplayCameraInfoItem.Builder> getDisplayCameraInfoListBuilderList() {
                return getDisplayCameraInfoListFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m605setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m604mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DisplayCameraInfoList(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DisplayCameraInfoList() {
            this.memoizedIsInitialized = (byte) -1;
            this.displayCameraInfoList_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DisplayCameraInfoList(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                            this.displayCameraInfoList_ = new ArrayList();
                                            z = z3 | true;
                                        }
                                        this.displayCameraInfoList_.add((DisplayCameraInfoItem) codedInputStream.readMessage(DisplayCameraInfoItem.parser(), extensionRegistryLite));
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
                        this.displayCameraInfoList_ = Collections.unmodifiableList(this.displayCameraInfoList_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.displayCameraInfoList_ = Collections.unmodifiableList(this.displayCameraInfoList_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AirLinkMessage.internal_static_autel_protocol_DisplayCameraInfoList_descriptor;
        }

        public static DisplayCameraInfoList parseFrom(ByteBuffer byteBuffer) {
            return (DisplayCameraInfoList) PARSER.parseFrom(byteBuffer);
        }

        public static DisplayCameraInfoList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DisplayCameraInfoList) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DisplayCameraInfoList parseFrom(ByteString byteString) {
            return (DisplayCameraInfoList) PARSER.parseFrom(byteString);
        }

        public static DisplayCameraInfoList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DisplayCameraInfoList) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DisplayCameraInfoList parseFrom(byte[] bArr) {
            return (DisplayCameraInfoList) PARSER.parseFrom(bArr);
        }

        public static DisplayCameraInfoList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DisplayCameraInfoList) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DisplayCameraInfoList parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DisplayCameraInfoList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DisplayCameraInfoList parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DisplayCameraInfoList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DisplayCameraInfoList parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DisplayCameraInfoList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m584toBuilder();
        }

        public static Builder newBuilder(DisplayCameraInfoList displayCameraInfoList) {
            return DEFAULT_INSTANCE.m584toBuilder().mergeFrom(displayCameraInfoList);
        }

        public static DisplayCameraInfoList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DisplayCameraInfoList> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DisplayCameraInfoList();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AirLinkMessage.internal_static_autel_protocol_DisplayCameraInfoList_fieldAccessorTable.ensureFieldAccessorsInitialized(DisplayCameraInfoList.class, Builder.class);
        }

        @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoListOrBuilder
        public List<DisplayCameraInfoItem> getDisplayCameraInfoListList() {
            return this.displayCameraInfoList_;
        }

        @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoListOrBuilder
        public List<? extends DisplayCameraInfoItemOrBuilder> getDisplayCameraInfoListOrBuilderList() {
            return this.displayCameraInfoList_;
        }

        @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoListOrBuilder
        public int getDisplayCameraInfoListCount() {
            return this.displayCameraInfoList_.size();
        }

        @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoListOrBuilder
        public DisplayCameraInfoItem getDisplayCameraInfoList(int i) {
            return this.displayCameraInfoList_.get(i);
        }

        @Override // autel.protocol.AirLinkMessage.DisplayCameraInfoListOrBuilder
        public DisplayCameraInfoItemOrBuilder getDisplayCameraInfoListOrBuilder(int i) {
            return this.displayCameraInfoList_.get(i);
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
            for (int i = 0; i < this.displayCameraInfoList_.size(); i++) {
                codedOutputStream.writeMessage(1, this.displayCameraInfoList_.get(i));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.displayCameraInfoList_.size(); i2++) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(1, this.displayCameraInfoList_.get(i2)) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DisplayCameraInfoList)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DisplayCameraInfoList displayCameraInfoList = (DisplayCameraInfoList) obj;
            return getDisplayCameraInfoListList().equals(displayCameraInfoList.getDisplayCameraInfoListList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) displayCameraInfoList).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getDisplayCameraInfoListCount() > 0) {
                iHashCode = getDisplayCameraInfoListList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m585newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m584toBuilder() {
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
        public Builder m581newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DisplayCameraInfoList> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DisplayCameraInfoList m587getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AirLinkMessage$DisplayCameraInfoListOrBuilder.class */
    public interface DisplayCameraInfoListOrBuilder extends MessageOrBuilder {
        List<DisplayCameraInfoItem> getDisplayCameraInfoListList();

        DisplayCameraInfoItem getDisplayCameraInfoList(int i);

        int getDisplayCameraInfoListCount();

        List<? extends DisplayCameraInfoItemOrBuilder> getDisplayCameraInfoListOrBuilderList();

        DisplayCameraInfoItemOrBuilder getDisplayCameraInfoListOrBuilder(int i);
    }

    private AirLinkMessage() {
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
        internal_static_autel_protocol_AirLinkSignalStrengthNtfy_descriptor = descriptor2;
        internal_static_autel_protocol_AirLinkSignalStrengthNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"InterferenceSignalStrength", "RealSignalStrength"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_AirLinkMatchCostTime_descriptor = descriptor3;
        internal_static_autel_protocol_AirLinkMatchCostTime_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"DeviceType", "CostTime"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_DisplayCameraInfoItem_descriptor = descriptor4;
        internal_static_autel_protocol_DisplayCameraInfoItem_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Label", "CaremaID"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_DisplayCameraInfoList_descriptor = descriptor5;
        internal_static_autel_protocol_DisplayCameraInfoList_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"DisplayCameraInfoList"});
        AirLinkDefine.getDescriptor();
    }
}
