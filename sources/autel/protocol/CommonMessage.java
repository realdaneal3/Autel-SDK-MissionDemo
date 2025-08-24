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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage.class */
public final class CommonMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_ParameterDouble_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_ParameterDouble_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_ParameterInt64_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_ParameterInt64_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_ParameterInt32_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_ParameterInt32_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_ParameterBool_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_ParameterBool_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_ParameterFloat_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_ParameterFloat_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_ParameterString_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_ParameterString_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_parameterPoint_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_parameterPoint_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_parameterRect_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_parameterRect_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_SystemProfileInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_SystemProfileInfo_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0013CommonMessage.proto\u0012\u000eautel.protocol\" \n\u000fParameterDouble\u0012\r\n\u0005value\u0018\u0001 \u0001(\u0001\"\u001f\n\u000eParameterInt64\u0012\r\n\u0005value\u0018\u0001 \u0001(\u0003\"\u001f\n\u000eParameterInt32\u0012\r\n\u0005value\u0018\u0001 \u0001(\u0005\"\u001e\n\rParameterBool\u0012\r\n\u0005value\u0018\u0001 \u0001(\b\"\u001f\n\u000eParameterFloat\u0012\r\n\u0005value\u0018\u0001 \u0001(\u0002\" \n\u000fParameterString\u0012\r\n\u0005value\u0018\u0001 \u0001(\t\"&\n\u000eparameterPoint\u0012\t\n\u0001x\u0018\u0001 \u0001(\u0005\u0012\t\n\u0001y\u0018\u0002 \u0001(\u0005\";\n\rparameterRect\u0012\t\n\u0001x\u0018\u0001 \u0001(\u0005\u0012\t\n\u0001y\u0018\u0002 \u0001(\u0005\u0012\t\n\u0001w\u0018\u0003 \u0001(\u0005\u0012\t\n\u0001h\u0018\u0004 \u0001(\u0005\"¶\u0003\n\u0011SystemProfileInfo\u0012\u0012\n\ndeviceType\u0018\u0001 \u0001(\u0005\u0012\u000f\n\u0007droneSN\u0018\u0002 \u0001(\t\u0012\u0014\n\fdroneVersion\u0018\u0003 \u0001(\t\u0012\u0012\n\ncameraType\u0018\u0004 \u0001(\u0005\u0012\u000f\n\u0007camerSN\u0018\u0005 \u0001(\t\u0012\u0014\n\fcamerVersion\u0018\u0006 \u0001(\t\u0012\u0011\n\tbatterySN\u0018\u0007 \u0001(\t\u0012\u0016\n\u000ebatteryVersion\u0018\b \u0001(\t\u0012\u0010\n\bgimbalSN\u0018\t \u0001(\t\u0012\u0015\n\rgimbalVersion\u0018\n \u0001(\t\u0012\r\n\u0005dspSN\u0018\u000b \u0001(\t\u0012\u0012\n\ndspVersion\u0018\f \u0001(\t\u0012\u0010\n\bremoteSN\u0018\r \u0001(\t\u0012\u0015\n\rremoteVersion\u0018\u000e \u0001(\t\u0012\u0011\n\tvisualeSN\u0018\u000f \u0001(\t\u0012\u0016\n\u000evisualeVersion\u0018\u0010 \u0001(\t\u0012\u000f\n\u0007sonarSN\u0018\u0011 \u0001(\t\u0012\u0014\n\fsonarVersion\u0018\u0012 \u0001(\t\u0012\r\n\u0005eSCSN\u0018\u0013 \u0001(\t\u0012\u0011\n\teSCVision\u0018\u0014 \u0001(\t\u0012\u0017\n\u000ffirmwareVersion\u0018\u0015 \u0001(\tb\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterBool.class */
    public static final class ParameterBool extends GeneratedMessageV3 implements ParameterBoolOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final ParameterBool DEFAULT_INSTANCE = new ParameterBool();
        private static final Parser<ParameterBool> PARSER = new AbstractParser<ParameterBool>() { // from class: autel.protocol.CommonMessage.ParameterBool.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ParameterBool m3656parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new ParameterBool(codedInputStream, extensionRegistryLite);
            }
        };
        private boolean value_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterBool$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ParameterBoolOrBuilder {
            private boolean value_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonMessage.internal_static_autel_protocol_ParameterBool_descriptor;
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
                return CommonMessage.internal_static_autel_protocol_ParameterBool_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterBool.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3689clear() {
                super.clear();
                this.value_ = false;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CommonMessage.internal_static_autel_protocol_ParameterBool_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterBool m3691getDefaultInstanceForType() {
                return ParameterBool.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterBool m3688build() throws UninitializedMessageException {
                ParameterBool parameterBoolM3687buildPartial = m3687buildPartial();
                if (parameterBoolM3687buildPartial.isInitialized()) {
                    return parameterBoolM3687buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(parameterBoolM3687buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterBool m3687buildPartial() {
                ParameterBool parameterBool = new ParameterBool(this);
                parameterBool.value_ = this.value_;
                onBuilt();
                return parameterBool;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3694clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3678setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3677clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3676clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3675setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3674addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3683mergeFrom(Message message) {
                if (message instanceof ParameterBool) {
                    return mergeFrom((ParameterBool) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ParameterBool parameterBool) {
                if (parameterBool == ParameterBool.getDefaultInstance()) {
                    return this;
                }
                if (parameterBool.getValue()) {
                    setValue(parameterBool.getValue());
                }
                m3672mergeUnknownFields(((GeneratedMessageV3) parameterBool).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3692mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                ParameterBool parameterBool = null;
                try {
                    try {
                        parameterBool = (ParameterBool) ParameterBool.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw parameterBool.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((ParameterBool) null);
                    }
                }
            }

            @Override // autel.protocol.CommonMessage.ParameterBoolOrBuilder
            public boolean getValue() {
                return this.value_;
            }

            public Builder setValue(boolean z) {
                this.value_ = z;
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.value_ = false;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3673setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3672mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private ParameterBool(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ParameterBool() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private ParameterBool(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.value_ = codedInputStream.readBool();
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
            return CommonMessage.internal_static_autel_protocol_ParameterBool_descriptor;
        }

        public static ParameterBool parseFrom(ByteBuffer byteBuffer) {
            return (ParameterBool) PARSER.parseFrom(byteBuffer);
        }

        public static ParameterBool parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterBool) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ParameterBool parseFrom(ByteString byteString) {
            return (ParameterBool) PARSER.parseFrom(byteString);
        }

        public static ParameterBool parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterBool) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ParameterBool parseFrom(byte[] bArr) {
            return (ParameterBool) PARSER.parseFrom(bArr);
        }

        public static ParameterBool parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterBool) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ParameterBool parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ParameterBool parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterBool parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ParameterBool parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterBool parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ParameterBool parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3652toBuilder();
        }

        public static Builder newBuilder(ParameterBool parameterBool) {
            return DEFAULT_INSTANCE.m3652toBuilder().mergeFrom(parameterBool);
        }

        public static ParameterBool getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ParameterBool> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ParameterBool();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonMessage.internal_static_autel_protocol_ParameterBool_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterBool.class, Builder.class);
        }

        @Override // autel.protocol.CommonMessage.ParameterBoolOrBuilder
        public boolean getValue() {
            return this.value_;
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
            boolean z = this.value_;
            if (z) {
                codedOutputStream.writeBool(1, z);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBoolSize = 0;
            boolean z = this.value_;
            if (z) {
                iComputeBoolSize = CodedOutputStream.computeBoolSize(1, z) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeBoolSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ParameterBool)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ParameterBool parameterBool = (ParameterBool) obj;
            return getValue() == parameterBool.getValue() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) parameterBool).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashBoolean(getValue()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3653newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3652toBuilder() {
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
        public Builder m3649newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<ParameterBool> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public ParameterBool m3655getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterBoolOrBuilder.class */
    public interface ParameterBoolOrBuilder extends MessageOrBuilder {
        boolean getValue();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterDouble.class */
    public static final class ParameterDouble extends GeneratedMessageV3 implements ParameterDoubleOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final ParameterDouble DEFAULT_INSTANCE = new ParameterDouble();
        private static final Parser<ParameterDouble> PARSER = new AbstractParser<ParameterDouble>() { // from class: autel.protocol.CommonMessage.ParameterDouble.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ParameterDouble m3703parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new ParameterDouble(codedInputStream, extensionRegistryLite);
            }
        };
        private double value_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterDouble$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ParameterDoubleOrBuilder {
            private double value_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonMessage.internal_static_autel_protocol_ParameterDouble_descriptor;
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
                return CommonMessage.internal_static_autel_protocol_ParameterDouble_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterDouble.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3736clear() {
                super.clear();
                this.value_ = 0.0d;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CommonMessage.internal_static_autel_protocol_ParameterDouble_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterDouble m3738getDefaultInstanceForType() {
                return ParameterDouble.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterDouble m3735build() throws UninitializedMessageException {
                ParameterDouble parameterDoubleM3734buildPartial = m3734buildPartial();
                if (parameterDoubleM3734buildPartial.isInitialized()) {
                    return parameterDoubleM3734buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(parameterDoubleM3734buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterDouble m3734buildPartial() {
                ParameterDouble parameterDouble = new ParameterDouble(this);
                parameterDouble.value_ = this.value_;
                onBuilt();
                return parameterDouble;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3741clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3725setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3724clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3723clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3722setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3721addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3730mergeFrom(Message message) {
                if (message instanceof ParameterDouble) {
                    return mergeFrom((ParameterDouble) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ParameterDouble parameterDouble) {
                if (parameterDouble == ParameterDouble.getDefaultInstance()) {
                    return this;
                }
                if (parameterDouble.getValue() != 0.0d) {
                    setValue(parameterDouble.getValue());
                }
                m3719mergeUnknownFields(((GeneratedMessageV3) parameterDouble).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3739mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                ParameterDouble parameterDouble = null;
                try {
                    try {
                        parameterDouble = (ParameterDouble) ParameterDouble.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw parameterDouble.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((ParameterDouble) null);
                    }
                }
            }

            @Override // autel.protocol.CommonMessage.ParameterDoubleOrBuilder
            public double getValue() {
                return this.value_;
            }

            public Builder setValue(double d) {
                this.value_ = d;
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.value_ = 0.0d;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3720setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3719mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private ParameterDouble(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ParameterDouble() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private ParameterDouble(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                if (tag == 9) {
                                    this.value_ = codedInputStream.readDouble();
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
            return CommonMessage.internal_static_autel_protocol_ParameterDouble_descriptor;
        }

        public static ParameterDouble parseFrom(ByteBuffer byteBuffer) {
            return (ParameterDouble) PARSER.parseFrom(byteBuffer);
        }

        public static ParameterDouble parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterDouble) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ParameterDouble parseFrom(ByteString byteString) {
            return (ParameterDouble) PARSER.parseFrom(byteString);
        }

        public static ParameterDouble parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterDouble) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ParameterDouble parseFrom(byte[] bArr) {
            return (ParameterDouble) PARSER.parseFrom(bArr);
        }

        public static ParameterDouble parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterDouble) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ParameterDouble parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ParameterDouble parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterDouble parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ParameterDouble parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterDouble parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ParameterDouble parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3699toBuilder();
        }

        public static Builder newBuilder(ParameterDouble parameterDouble) {
            return DEFAULT_INSTANCE.m3699toBuilder().mergeFrom(parameterDouble);
        }

        public static ParameterDouble getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ParameterDouble> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ParameterDouble();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonMessage.internal_static_autel_protocol_ParameterDouble_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterDouble.class, Builder.class);
        }

        @Override // autel.protocol.CommonMessage.ParameterDoubleOrBuilder
        public double getValue() {
            return this.value_;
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
            if (Double.doubleToRawLongBits(this.value_) != serialVersionUID) {
                codedOutputStream.writeDouble(1, this.value_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeDoubleSize = 0;
            if (Double.doubleToRawLongBits(this.value_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(1, this.value_) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeDoubleSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ParameterDouble)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ParameterDouble parameterDouble = (ParameterDouble) obj;
            return Double.doubleToLongBits(getValue()) == Double.doubleToLongBits(parameterDouble.getValue()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) parameterDouble).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashLong(Double.doubleToLongBits(getValue())) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3700newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3699toBuilder() {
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
        public Builder m3696newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<ParameterDouble> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public ParameterDouble m3702getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterDoubleOrBuilder.class */
    public interface ParameterDoubleOrBuilder extends MessageOrBuilder {
        double getValue();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterFloat.class */
    public static final class ParameterFloat extends GeneratedMessageV3 implements ParameterFloatOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final ParameterFloat DEFAULT_INSTANCE = new ParameterFloat();
        private static final Parser<ParameterFloat> PARSER = new AbstractParser<ParameterFloat>() { // from class: autel.protocol.CommonMessage.ParameterFloat.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ParameterFloat m3750parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new ParameterFloat(codedInputStream, extensionRegistryLite);
            }
        };
        private float value_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterFloat$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ParameterFloatOrBuilder {
            private float value_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonMessage.internal_static_autel_protocol_ParameterFloat_descriptor;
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
                return CommonMessage.internal_static_autel_protocol_ParameterFloat_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterFloat.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3783clear() {
                super.clear();
                this.value_ = 0.0f;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CommonMessage.internal_static_autel_protocol_ParameterFloat_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterFloat m3785getDefaultInstanceForType() {
                return ParameterFloat.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterFloat m3782build() throws UninitializedMessageException {
                ParameterFloat parameterFloatM3781buildPartial = m3781buildPartial();
                if (parameterFloatM3781buildPartial.isInitialized()) {
                    return parameterFloatM3781buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(parameterFloatM3781buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterFloat m3781buildPartial() {
                ParameterFloat parameterFloat = new ParameterFloat(this);
                parameterFloat.value_ = this.value_;
                onBuilt();
                return parameterFloat;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3788clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3772setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3771clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3770clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3769setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3768addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3777mergeFrom(Message message) {
                if (message instanceof ParameterFloat) {
                    return mergeFrom((ParameterFloat) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ParameterFloat parameterFloat) {
                if (parameterFloat == ParameterFloat.getDefaultInstance()) {
                    return this;
                }
                if (parameterFloat.getValue() != 0.0f) {
                    setValue(parameterFloat.getValue());
                }
                m3766mergeUnknownFields(((GeneratedMessageV3) parameterFloat).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3786mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                ParameterFloat parameterFloat = null;
                try {
                    try {
                        parameterFloat = (ParameterFloat) ParameterFloat.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw parameterFloat.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((ParameterFloat) null);
                    }
                }
            }

            @Override // autel.protocol.CommonMessage.ParameterFloatOrBuilder
            public float getValue() {
                return this.value_;
            }

            public Builder setValue(float f) {
                this.value_ = f;
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.value_ = 0.0f;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3767setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3766mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private ParameterFloat(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ParameterFloat() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private ParameterFloat(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.value_ = codedInputStream.readFloat();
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
            return CommonMessage.internal_static_autel_protocol_ParameterFloat_descriptor;
        }

        public static ParameterFloat parseFrom(ByteBuffer byteBuffer) {
            return (ParameterFloat) PARSER.parseFrom(byteBuffer);
        }

        public static ParameterFloat parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterFloat) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ParameterFloat parseFrom(ByteString byteString) {
            return (ParameterFloat) PARSER.parseFrom(byteString);
        }

        public static ParameterFloat parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterFloat) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ParameterFloat parseFrom(byte[] bArr) {
            return (ParameterFloat) PARSER.parseFrom(bArr);
        }

        public static ParameterFloat parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterFloat) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ParameterFloat parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ParameterFloat parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterFloat parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ParameterFloat parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterFloat parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ParameterFloat parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3746toBuilder();
        }

        public static Builder newBuilder(ParameterFloat parameterFloat) {
            return DEFAULT_INSTANCE.m3746toBuilder().mergeFrom(parameterFloat);
        }

        public static ParameterFloat getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ParameterFloat> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ParameterFloat();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonMessage.internal_static_autel_protocol_ParameterFloat_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterFloat.class, Builder.class);
        }

        @Override // autel.protocol.CommonMessage.ParameterFloatOrBuilder
        public float getValue() {
            return this.value_;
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
            if (Float.floatToRawIntBits(this.value_) != 0) {
                codedOutputStream.writeFloat(1, this.value_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeFloatSize = 0;
            if (Float.floatToRawIntBits(this.value_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(1, this.value_) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeFloatSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ParameterFloat)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ParameterFloat parameterFloat = (ParameterFloat) obj;
            return Float.floatToIntBits(getValue()) == Float.floatToIntBits(parameterFloat.getValue()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) parameterFloat).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Float.floatToIntBits(getValue()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3747newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3746toBuilder() {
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
        public Builder m3743newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<ParameterFloat> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public ParameterFloat m3749getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterFloatOrBuilder.class */
    public interface ParameterFloatOrBuilder extends MessageOrBuilder {
        float getValue();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterInt32.class */
    public static final class ParameterInt32 extends GeneratedMessageV3 implements ParameterInt32OrBuilder {
        private static final long serialVersionUID = 0;
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final ParameterInt32 DEFAULT_INSTANCE = new ParameterInt32();
        private static final Parser<ParameterInt32> PARSER = new AbstractParser<ParameterInt32>() { // from class: autel.protocol.CommonMessage.ParameterInt32.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ParameterInt32 m3797parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new ParameterInt32(codedInputStream, extensionRegistryLite);
            }
        };
        private int value_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterInt32$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ParameterInt32OrBuilder {
            private int value_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonMessage.internal_static_autel_protocol_ParameterInt32_descriptor;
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
                return CommonMessage.internal_static_autel_protocol_ParameterInt32_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterInt32.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3830clear() {
                super.clear();
                this.value_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CommonMessage.internal_static_autel_protocol_ParameterInt32_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterInt32 m3832getDefaultInstanceForType() {
                return ParameterInt32.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterInt32 m3829build() throws UninitializedMessageException {
                ParameterInt32 parameterInt32M3828buildPartial = m3828buildPartial();
                if (parameterInt32M3828buildPartial.isInitialized()) {
                    return parameterInt32M3828buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(parameterInt32M3828buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterInt32 m3828buildPartial() {
                ParameterInt32 parameterInt32 = new ParameterInt32(this);
                parameterInt32.value_ = this.value_;
                onBuilt();
                return parameterInt32;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3835clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3819setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3818clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3817clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3816setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3815addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3824mergeFrom(Message message) {
                if (message instanceof ParameterInt32) {
                    return mergeFrom((ParameterInt32) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ParameterInt32 parameterInt32) {
                if (parameterInt32 == ParameterInt32.getDefaultInstance()) {
                    return this;
                }
                if (parameterInt32.getValue() != 0) {
                    setValue(parameterInt32.getValue());
                }
                m3813mergeUnknownFields(((GeneratedMessageV3) parameterInt32).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3833mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                ParameterInt32 parameterInt32 = null;
                try {
                    try {
                        parameterInt32 = (ParameterInt32) ParameterInt32.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw parameterInt32.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((ParameterInt32) null);
                    }
                }
            }

            @Override // autel.protocol.CommonMessage.ParameterInt32OrBuilder
            public int getValue() {
                return this.value_;
            }

            public Builder setValue(int i) {
                this.value_ = i;
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.value_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3814setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3813mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private ParameterInt32(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ParameterInt32() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private ParameterInt32(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.value_ = codedInputStream.readInt32();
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
            return CommonMessage.internal_static_autel_protocol_ParameterInt32_descriptor;
        }

        public static ParameterInt32 parseFrom(ByteBuffer byteBuffer) {
            return (ParameterInt32) PARSER.parseFrom(byteBuffer);
        }

        public static ParameterInt32 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterInt32) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ParameterInt32 parseFrom(ByteString byteString) {
            return (ParameterInt32) PARSER.parseFrom(byteString);
        }

        public static ParameterInt32 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterInt32) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ParameterInt32 parseFrom(byte[] bArr) {
            return (ParameterInt32) PARSER.parseFrom(bArr);
        }

        public static ParameterInt32 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterInt32) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ParameterInt32 parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ParameterInt32 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterInt32 parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ParameterInt32 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterInt32 parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ParameterInt32 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3793toBuilder();
        }

        public static Builder newBuilder(ParameterInt32 parameterInt32) {
            return DEFAULT_INSTANCE.m3793toBuilder().mergeFrom(parameterInt32);
        }

        public static ParameterInt32 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ParameterInt32> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ParameterInt32();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonMessage.internal_static_autel_protocol_ParameterInt32_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterInt32.class, Builder.class);
        }

        @Override // autel.protocol.CommonMessage.ParameterInt32OrBuilder
        public int getValue() {
            return this.value_;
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
            int i = this.value_;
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
            int i2 = this.value_;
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
            if (!(obj instanceof ParameterInt32)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ParameterInt32 parameterInt32 = (ParameterInt32) obj;
            return getValue() == parameterInt32.getValue() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) parameterInt32).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getValue() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3794newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3793toBuilder() {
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
        public Builder m3790newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<ParameterInt32> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public ParameterInt32 m3796getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterInt32OrBuilder.class */
    public interface ParameterInt32OrBuilder extends MessageOrBuilder {
        int getValue();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterInt64.class */
    public static final class ParameterInt64 extends GeneratedMessageV3 implements ParameterInt64OrBuilder {
        private static final long serialVersionUID = 0;
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final ParameterInt64 DEFAULT_INSTANCE = new ParameterInt64();
        private static final Parser<ParameterInt64> PARSER = new AbstractParser<ParameterInt64>() { // from class: autel.protocol.CommonMessage.ParameterInt64.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ParameterInt64 m3844parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new ParameterInt64(codedInputStream, extensionRegistryLite);
            }
        };
        private long value_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterInt64$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ParameterInt64OrBuilder {
            private long value_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonMessage.internal_static_autel_protocol_ParameterInt64_descriptor;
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
                return CommonMessage.internal_static_autel_protocol_ParameterInt64_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterInt64.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3877clear() {
                super.clear();
                this.value_ = ParameterInt64.serialVersionUID;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CommonMessage.internal_static_autel_protocol_ParameterInt64_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterInt64 m3879getDefaultInstanceForType() {
                return ParameterInt64.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterInt64 m3876build() throws UninitializedMessageException {
                ParameterInt64 parameterInt64M3875buildPartial = m3875buildPartial();
                if (parameterInt64M3875buildPartial.isInitialized()) {
                    return parameterInt64M3875buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(parameterInt64M3875buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterInt64 m3875buildPartial() {
                ParameterInt64 parameterInt64 = new ParameterInt64(this);
                parameterInt64.value_ = this.value_;
                onBuilt();
                return parameterInt64;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3882clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3866setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3865clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3864clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3863setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3862addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3871mergeFrom(Message message) {
                if (message instanceof ParameterInt64) {
                    return mergeFrom((ParameterInt64) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ParameterInt64 parameterInt64) {
                if (parameterInt64 == ParameterInt64.getDefaultInstance()) {
                    return this;
                }
                if (parameterInt64.getValue() != ParameterInt64.serialVersionUID) {
                    setValue(parameterInt64.getValue());
                }
                m3860mergeUnknownFields(((GeneratedMessageV3) parameterInt64).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3880mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                ParameterInt64 parameterInt64 = null;
                try {
                    try {
                        parameterInt64 = (ParameterInt64) ParameterInt64.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw parameterInt64.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((ParameterInt64) null);
                    }
                }
            }

            @Override // autel.protocol.CommonMessage.ParameterInt64OrBuilder
            public long getValue() {
                return this.value_;
            }

            public Builder setValue(long j) {
                this.value_ = j;
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.value_ = ParameterInt64.serialVersionUID;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3861setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3860mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private ParameterInt64(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ParameterInt64() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private ParameterInt64(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
            return CommonMessage.internal_static_autel_protocol_ParameterInt64_descriptor;
        }

        public static ParameterInt64 parseFrom(ByteBuffer byteBuffer) {
            return (ParameterInt64) PARSER.parseFrom(byteBuffer);
        }

        public static ParameterInt64 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterInt64) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ParameterInt64 parseFrom(ByteString byteString) {
            return (ParameterInt64) PARSER.parseFrom(byteString);
        }

        public static ParameterInt64 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterInt64) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ParameterInt64 parseFrom(byte[] bArr) {
            return (ParameterInt64) PARSER.parseFrom(bArr);
        }

        public static ParameterInt64 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterInt64) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ParameterInt64 parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ParameterInt64 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterInt64 parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ParameterInt64 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterInt64 parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ParameterInt64 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3840toBuilder();
        }

        public static Builder newBuilder(ParameterInt64 parameterInt64) {
            return DEFAULT_INSTANCE.m3840toBuilder().mergeFrom(parameterInt64);
        }

        public static ParameterInt64 getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ParameterInt64> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ParameterInt64();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonMessage.internal_static_autel_protocol_ParameterInt64_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterInt64.class, Builder.class);
        }

        @Override // autel.protocol.CommonMessage.ParameterInt64OrBuilder
        public long getValue() {
            return this.value_;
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
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt64Size = 0;
            long j = this.value_;
            if (j != serialVersionUID) {
                iComputeInt64Size = CodedOutputStream.computeInt64Size(1, j) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt64Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ParameterInt64)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ParameterInt64 parameterInt64 = (ParameterInt64) obj;
            return getValue() == parameterInt64.getValue() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) parameterInt64).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashLong(getValue()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3841newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3840toBuilder() {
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
        public Builder m3837newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<ParameterInt64> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public ParameterInt64 m3843getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterInt64OrBuilder.class */
    public interface ParameterInt64OrBuilder extends MessageOrBuilder {
        long getValue();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterString.class */
    public static final class ParameterString extends GeneratedMessageV3 implements ParameterStringOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int VALUE_FIELD_NUMBER = 1;
        private static final ParameterString DEFAULT_INSTANCE = new ParameterString();
        private static final Parser<ParameterString> PARSER = new AbstractParser<ParameterString>() { // from class: autel.protocol.CommonMessage.ParameterString.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ParameterString m3891parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new ParameterString(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object value_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterString$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ParameterStringOrBuilder {
            private Object value_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonMessage.internal_static_autel_protocol_ParameterString_descriptor;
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
                return CommonMessage.internal_static_autel_protocol_ParameterString_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterString.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3924clear() {
                super.clear();
                this.value_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CommonMessage.internal_static_autel_protocol_ParameterString_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterString m3926getDefaultInstanceForType() {
                return ParameterString.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterString m3923build() throws UninitializedMessageException {
                ParameterString parameterStringM3922buildPartial = m3922buildPartial();
                if (parameterStringM3922buildPartial.isInitialized()) {
                    return parameterStringM3922buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(parameterStringM3922buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ParameterString m3922buildPartial() {
                ParameterString parameterString = new ParameterString(this);
                parameterString.value_ = this.value_;
                onBuilt();
                return parameterString;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3929clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3913setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3912clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3911clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3910setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3909addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3918mergeFrom(Message message) {
                if (message instanceof ParameterString) {
                    return mergeFrom((ParameterString) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ParameterString parameterString) {
                if (parameterString == ParameterString.getDefaultInstance()) {
                    return this;
                }
                if (!parameterString.getValue().isEmpty()) {
                    this.value_ = parameterString.value_;
                    onChanged();
                }
                m3907mergeUnknownFields(((GeneratedMessageV3) parameterString).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3927mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                ParameterString parameterString = null;
                try {
                    try {
                        parameterString = (ParameterString) ParameterString.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw parameterString.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((ParameterString) null);
                    }
                }
            }

            @Override // autel.protocol.CommonMessage.ParameterStringOrBuilder
            public String getValue() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.value_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.ParameterStringOrBuilder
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
                this.value_ = ParameterString.getDefaultInstance().getValue();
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

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3908setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3907mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private ParameterString(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ParameterString() {
            this.memoizedIsInitialized = (byte) -1;
            this.value_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private ParameterString(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
            return CommonMessage.internal_static_autel_protocol_ParameterString_descriptor;
        }

        public static ParameterString parseFrom(ByteBuffer byteBuffer) {
            return (ParameterString) PARSER.parseFrom(byteBuffer);
        }

        public static ParameterString parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterString) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ParameterString parseFrom(ByteString byteString) {
            return (ParameterString) PARSER.parseFrom(byteString);
        }

        public static ParameterString parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterString) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ParameterString parseFrom(byte[] bArr) {
            return (ParameterString) PARSER.parseFrom(bArr);
        }

        public static ParameterString parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ParameterString) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ParameterString parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ParameterString parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterString parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ParameterString parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ParameterString parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ParameterString parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3887toBuilder();
        }

        public static Builder newBuilder(ParameterString parameterString) {
            return DEFAULT_INSTANCE.m3887toBuilder().mergeFrom(parameterString);
        }

        public static ParameterString getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ParameterString> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ParameterString();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonMessage.internal_static_autel_protocol_ParameterString_fieldAccessorTable.ensureFieldAccessorsInitialized(ParameterString.class, Builder.class);
        }

        @Override // autel.protocol.CommonMessage.ParameterStringOrBuilder
        public String getValue() {
            Object obj = this.value_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.value_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.ParameterStringOrBuilder
        public ByteString getValueBytes() {
            Object obj = this.value_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.value_ = byteStringCopyFromUtf8;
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
            if (!GeneratedMessageV3.isStringEmpty(this.value_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.value_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.value_)) {
                iComputeStringSize = GeneratedMessageV3.computeStringSize(1, this.value_) + 0;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ParameterString)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ParameterString parameterString = (ParameterString) obj;
            return getValue().equals(parameterString.getValue()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) parameterString).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getValue().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3888newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3887toBuilder() {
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
        public Builder m3884newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<ParameterString> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public ParameterString m3890getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$ParameterStringOrBuilder.class */
    public interface ParameterStringOrBuilder extends MessageOrBuilder {
        String getValue();

        ByteString getValueBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$SystemProfileInfo.class */
    public static final class SystemProfileInfo extends GeneratedMessageV3 implements SystemProfileInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DEVICETYPE_FIELD_NUMBER = 1;
        public static final int DRONESN_FIELD_NUMBER = 2;
        public static final int DRONEVERSION_FIELD_NUMBER = 3;
        public static final int CAMERATYPE_FIELD_NUMBER = 4;
        public static final int CAMERSN_FIELD_NUMBER = 5;
        public static final int CAMERVERSION_FIELD_NUMBER = 6;
        public static final int BATTERYSN_FIELD_NUMBER = 7;
        public static final int BATTERYVERSION_FIELD_NUMBER = 8;
        public static final int GIMBALSN_FIELD_NUMBER = 9;
        public static final int GIMBALVERSION_FIELD_NUMBER = 10;
        public static final int DSPSN_FIELD_NUMBER = 11;
        public static final int DSPVERSION_FIELD_NUMBER = 12;
        public static final int REMOTESN_FIELD_NUMBER = 13;
        public static final int REMOTEVERSION_FIELD_NUMBER = 14;
        public static final int VISUALESN_FIELD_NUMBER = 15;
        public static final int VISUALEVERSION_FIELD_NUMBER = 16;
        public static final int SONARSN_FIELD_NUMBER = 17;
        public static final int SONARVERSION_FIELD_NUMBER = 18;
        public static final int ESCSN_FIELD_NUMBER = 19;
        public static final int ESCVISION_FIELD_NUMBER = 20;
        public static final int FIRMWAREVERSION_FIELD_NUMBER = 21;
        private static final SystemProfileInfo DEFAULT_INSTANCE = new SystemProfileInfo();
        private static final Parser<SystemProfileInfo> PARSER = new AbstractParser<SystemProfileInfo>() { // from class: autel.protocol.CommonMessage.SystemProfileInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public SystemProfileInfo m3938parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new SystemProfileInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private int deviceType_;
        private volatile Object droneSN_;
        private volatile Object droneVersion_;
        private int cameraType_;
        private volatile Object camerSN_;
        private volatile Object camerVersion_;
        private volatile Object batterySN_;
        private volatile Object batteryVersion_;
        private volatile Object gimbalSN_;
        private volatile Object gimbalVersion_;
        private volatile Object dspSN_;
        private volatile Object dspVersion_;
        private volatile Object remoteSN_;
        private volatile Object remoteVersion_;
        private volatile Object visualeSN_;
        private volatile Object visualeVersion_;
        private volatile Object sonarSN_;
        private volatile Object sonarVersion_;
        private volatile Object eSCSN_;
        private volatile Object eSCVision_;
        private volatile Object firmwareVersion_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$SystemProfileInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SystemProfileInfoOrBuilder {
            private int deviceType_;
            private Object droneSN_;
            private Object droneVersion_;
            private int cameraType_;
            private Object camerSN_;
            private Object camerVersion_;
            private Object batterySN_;
            private Object batteryVersion_;
            private Object gimbalSN_;
            private Object gimbalVersion_;
            private Object dspSN_;
            private Object dspVersion_;
            private Object remoteSN_;
            private Object remoteVersion_;
            private Object visualeSN_;
            private Object visualeVersion_;
            private Object sonarSN_;
            private Object sonarVersion_;
            private Object eSCSN_;
            private Object eSCVision_;
            private Object firmwareVersion_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonMessage.internal_static_autel_protocol_SystemProfileInfo_descriptor;
            }

            private Builder() {
                this.droneSN_ = "";
                this.droneVersion_ = "";
                this.camerSN_ = "";
                this.camerVersion_ = "";
                this.batterySN_ = "";
                this.batteryVersion_ = "";
                this.gimbalSN_ = "";
                this.gimbalVersion_ = "";
                this.dspSN_ = "";
                this.dspVersion_ = "";
                this.remoteSN_ = "";
                this.remoteVersion_ = "";
                this.visualeSN_ = "";
                this.visualeVersion_ = "";
                this.sonarSN_ = "";
                this.sonarVersion_ = "";
                this.eSCSN_ = "";
                this.eSCVision_ = "";
                this.firmwareVersion_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.droneSN_ = "";
                this.droneVersion_ = "";
                this.camerSN_ = "";
                this.camerVersion_ = "";
                this.batterySN_ = "";
                this.batteryVersion_ = "";
                this.gimbalSN_ = "";
                this.gimbalVersion_ = "";
                this.dspSN_ = "";
                this.dspVersion_ = "";
                this.remoteSN_ = "";
                this.remoteVersion_ = "";
                this.visualeSN_ = "";
                this.visualeVersion_ = "";
                this.sonarSN_ = "";
                this.sonarVersion_ = "";
                this.eSCSN_ = "";
                this.eSCVision_ = "";
                this.firmwareVersion_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return CommonMessage.internal_static_autel_protocol_SystemProfileInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemProfileInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3971clear() {
                super.clear();
                this.deviceType_ = 0;
                this.droneSN_ = "";
                this.droneVersion_ = "";
                this.cameraType_ = 0;
                this.camerSN_ = "";
                this.camerVersion_ = "";
                this.batterySN_ = "";
                this.batteryVersion_ = "";
                this.gimbalSN_ = "";
                this.gimbalVersion_ = "";
                this.dspSN_ = "";
                this.dspVersion_ = "";
                this.remoteSN_ = "";
                this.remoteVersion_ = "";
                this.visualeSN_ = "";
                this.visualeVersion_ = "";
                this.sonarSN_ = "";
                this.sonarVersion_ = "";
                this.eSCSN_ = "";
                this.eSCVision_ = "";
                this.firmwareVersion_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CommonMessage.internal_static_autel_protocol_SystemProfileInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemProfileInfo m3973getDefaultInstanceForType() {
                return SystemProfileInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemProfileInfo m3970build() throws UninitializedMessageException {
                SystemProfileInfo systemProfileInfoM3969buildPartial = m3969buildPartial();
                if (systemProfileInfoM3969buildPartial.isInitialized()) {
                    return systemProfileInfoM3969buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(systemProfileInfoM3969buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SystemProfileInfo m3969buildPartial() {
                SystemProfileInfo systemProfileInfo = new SystemProfileInfo(this);
                systemProfileInfo.deviceType_ = this.deviceType_;
                systemProfileInfo.droneSN_ = this.droneSN_;
                systemProfileInfo.droneVersion_ = this.droneVersion_;
                systemProfileInfo.cameraType_ = this.cameraType_;
                systemProfileInfo.camerSN_ = this.camerSN_;
                systemProfileInfo.camerVersion_ = this.camerVersion_;
                systemProfileInfo.batterySN_ = this.batterySN_;
                systemProfileInfo.batteryVersion_ = this.batteryVersion_;
                systemProfileInfo.gimbalSN_ = this.gimbalSN_;
                systemProfileInfo.gimbalVersion_ = this.gimbalVersion_;
                systemProfileInfo.dspSN_ = this.dspSN_;
                systemProfileInfo.dspVersion_ = this.dspVersion_;
                systemProfileInfo.remoteSN_ = this.remoteSN_;
                systemProfileInfo.remoteVersion_ = this.remoteVersion_;
                systemProfileInfo.visualeSN_ = this.visualeSN_;
                systemProfileInfo.visualeVersion_ = this.visualeVersion_;
                systemProfileInfo.sonarSN_ = this.sonarSN_;
                systemProfileInfo.sonarVersion_ = this.sonarVersion_;
                systemProfileInfo.eSCSN_ = this.eSCSN_;
                systemProfileInfo.eSCVision_ = this.eSCVision_;
                systemProfileInfo.firmwareVersion_ = this.firmwareVersion_;
                onBuilt();
                return systemProfileInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3976clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3960setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3959clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3958clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3957setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3956addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3965mergeFrom(Message message) {
                if (message instanceof SystemProfileInfo) {
                    return mergeFrom((SystemProfileInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SystemProfileInfo systemProfileInfo) {
                if (systemProfileInfo == SystemProfileInfo.getDefaultInstance()) {
                    return this;
                }
                if (systemProfileInfo.getDeviceType() != 0) {
                    setDeviceType(systemProfileInfo.getDeviceType());
                }
                if (!systemProfileInfo.getDroneSN().isEmpty()) {
                    this.droneSN_ = systemProfileInfo.droneSN_;
                    onChanged();
                }
                if (!systemProfileInfo.getDroneVersion().isEmpty()) {
                    this.droneVersion_ = systemProfileInfo.droneVersion_;
                    onChanged();
                }
                if (systemProfileInfo.getCameraType() != 0) {
                    setCameraType(systemProfileInfo.getCameraType());
                }
                if (!systemProfileInfo.getCamerSN().isEmpty()) {
                    this.camerSN_ = systemProfileInfo.camerSN_;
                    onChanged();
                }
                if (!systemProfileInfo.getCamerVersion().isEmpty()) {
                    this.camerVersion_ = systemProfileInfo.camerVersion_;
                    onChanged();
                }
                if (!systemProfileInfo.getBatterySN().isEmpty()) {
                    this.batterySN_ = systemProfileInfo.batterySN_;
                    onChanged();
                }
                if (!systemProfileInfo.getBatteryVersion().isEmpty()) {
                    this.batteryVersion_ = systemProfileInfo.batteryVersion_;
                    onChanged();
                }
                if (!systemProfileInfo.getGimbalSN().isEmpty()) {
                    this.gimbalSN_ = systemProfileInfo.gimbalSN_;
                    onChanged();
                }
                if (!systemProfileInfo.getGimbalVersion().isEmpty()) {
                    this.gimbalVersion_ = systemProfileInfo.gimbalVersion_;
                    onChanged();
                }
                if (!systemProfileInfo.getDspSN().isEmpty()) {
                    this.dspSN_ = systemProfileInfo.dspSN_;
                    onChanged();
                }
                if (!systemProfileInfo.getDspVersion().isEmpty()) {
                    this.dspVersion_ = systemProfileInfo.dspVersion_;
                    onChanged();
                }
                if (!systemProfileInfo.getRemoteSN().isEmpty()) {
                    this.remoteSN_ = systemProfileInfo.remoteSN_;
                    onChanged();
                }
                if (!systemProfileInfo.getRemoteVersion().isEmpty()) {
                    this.remoteVersion_ = systemProfileInfo.remoteVersion_;
                    onChanged();
                }
                if (!systemProfileInfo.getVisualeSN().isEmpty()) {
                    this.visualeSN_ = systemProfileInfo.visualeSN_;
                    onChanged();
                }
                if (!systemProfileInfo.getVisualeVersion().isEmpty()) {
                    this.visualeVersion_ = systemProfileInfo.visualeVersion_;
                    onChanged();
                }
                if (!systemProfileInfo.getSonarSN().isEmpty()) {
                    this.sonarSN_ = systemProfileInfo.sonarSN_;
                    onChanged();
                }
                if (!systemProfileInfo.getSonarVersion().isEmpty()) {
                    this.sonarVersion_ = systemProfileInfo.sonarVersion_;
                    onChanged();
                }
                if (!systemProfileInfo.getESCSN().isEmpty()) {
                    this.eSCSN_ = systemProfileInfo.eSCSN_;
                    onChanged();
                }
                if (!systemProfileInfo.getESCVision().isEmpty()) {
                    this.eSCVision_ = systemProfileInfo.eSCVision_;
                    onChanged();
                }
                if (!systemProfileInfo.getFirmwareVersion().isEmpty()) {
                    this.firmwareVersion_ = systemProfileInfo.firmwareVersion_;
                    onChanged();
                }
                m3954mergeUnknownFields(((GeneratedMessageV3) systemProfileInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3974mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                SystemProfileInfo systemProfileInfo = null;
                try {
                    try {
                        systemProfileInfo = (SystemProfileInfo) SystemProfileInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw systemProfileInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((SystemProfileInfo) null);
                    }
                }
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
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

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getDroneSN() {
                Object obj = this.droneSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.droneSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getDroneSNBytes() {
                Object obj = this.droneSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.droneSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDroneSN(String str) {
                str.getClass();
                this.droneSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearDroneSN() {
                this.droneSN_ = SystemProfileInfo.getDefaultInstance().getDroneSN();
                onChanged();
                return this;
            }

            public Builder setDroneSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.droneSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getDroneVersion() {
                Object obj = this.droneVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.droneVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getDroneVersionBytes() {
                Object obj = this.droneVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.droneVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDroneVersion(String str) {
                str.getClass();
                this.droneVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearDroneVersion() {
                this.droneVersion_ = SystemProfileInfo.getDefaultInstance().getDroneVersion();
                onChanged();
                return this;
            }

            public Builder setDroneVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.droneVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public int getCameraType() {
                return this.cameraType_;
            }

            public Builder setCameraType(int i) {
                this.cameraType_ = i;
                onChanged();
                return this;
            }

            public Builder clearCameraType() {
                this.cameraType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getCamerSN() {
                Object obj = this.camerSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.camerSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getCamerSNBytes() {
                Object obj = this.camerSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.camerSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setCamerSN(String str) {
                str.getClass();
                this.camerSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearCamerSN() {
                this.camerSN_ = SystemProfileInfo.getDefaultInstance().getCamerSN();
                onChanged();
                return this;
            }

            public Builder setCamerSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.camerSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getCamerVersion() {
                Object obj = this.camerVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.camerVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getCamerVersionBytes() {
                Object obj = this.camerVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.camerVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setCamerVersion(String str) {
                str.getClass();
                this.camerVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearCamerVersion() {
                this.camerVersion_ = SystemProfileInfo.getDefaultInstance().getCamerVersion();
                onChanged();
                return this;
            }

            public Builder setCamerVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.camerVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getBatterySN() {
                Object obj = this.batterySN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.batterySN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getBatterySNBytes() {
                Object obj = this.batterySN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.batterySN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setBatterySN(String str) {
                str.getClass();
                this.batterySN_ = str;
                onChanged();
                return this;
            }

            public Builder clearBatterySN() {
                this.batterySN_ = SystemProfileInfo.getDefaultInstance().getBatterySN();
                onChanged();
                return this;
            }

            public Builder setBatterySNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.batterySN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getBatteryVersion() {
                Object obj = this.batteryVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.batteryVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getBatteryVersionBytes() {
                Object obj = this.batteryVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.batteryVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setBatteryVersion(String str) {
                str.getClass();
                this.batteryVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearBatteryVersion() {
                this.batteryVersion_ = SystemProfileInfo.getDefaultInstance().getBatteryVersion();
                onChanged();
                return this;
            }

            public Builder setBatteryVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.batteryVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getGimbalSN() {
                Object obj = this.gimbalSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.gimbalSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getGimbalSNBytes() {
                Object obj = this.gimbalSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.gimbalSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setGimbalSN(String str) {
                str.getClass();
                this.gimbalSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearGimbalSN() {
                this.gimbalSN_ = SystemProfileInfo.getDefaultInstance().getGimbalSN();
                onChanged();
                return this;
            }

            public Builder setGimbalSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.gimbalSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getGimbalVersion() {
                Object obj = this.gimbalVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.gimbalVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getGimbalVersionBytes() {
                Object obj = this.gimbalVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.gimbalVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setGimbalVersion(String str) {
                str.getClass();
                this.gimbalVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearGimbalVersion() {
                this.gimbalVersion_ = SystemProfileInfo.getDefaultInstance().getGimbalVersion();
                onChanged();
                return this;
            }

            public Builder setGimbalVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.gimbalVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getDspSN() {
                Object obj = this.dspSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.dspSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getDspSNBytes() {
                Object obj = this.dspSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.dspSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDspSN(String str) {
                str.getClass();
                this.dspSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearDspSN() {
                this.dspSN_ = SystemProfileInfo.getDefaultInstance().getDspSN();
                onChanged();
                return this;
            }

            public Builder setDspSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.dspSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getDspVersion() {
                Object obj = this.dspVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.dspVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getDspVersionBytes() {
                Object obj = this.dspVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.dspVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDspVersion(String str) {
                str.getClass();
                this.dspVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearDspVersion() {
                this.dspVersion_ = SystemProfileInfo.getDefaultInstance().getDspVersion();
                onChanged();
                return this;
            }

            public Builder setDspVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.dspVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getRemoteSN() {
                Object obj = this.remoteSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.remoteSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getRemoteSNBytes() {
                Object obj = this.remoteSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.remoteSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setRemoteSN(String str) {
                str.getClass();
                this.remoteSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearRemoteSN() {
                this.remoteSN_ = SystemProfileInfo.getDefaultInstance().getRemoteSN();
                onChanged();
                return this;
            }

            public Builder setRemoteSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.remoteSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getRemoteVersion() {
                Object obj = this.remoteVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.remoteVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getRemoteVersionBytes() {
                Object obj = this.remoteVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.remoteVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setRemoteVersion(String str) {
                str.getClass();
                this.remoteVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearRemoteVersion() {
                this.remoteVersion_ = SystemProfileInfo.getDefaultInstance().getRemoteVersion();
                onChanged();
                return this;
            }

            public Builder setRemoteVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.remoteVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getVisualeSN() {
                Object obj = this.visualeSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.visualeSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getVisualeSNBytes() {
                Object obj = this.visualeSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.visualeSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setVisualeSN(String str) {
                str.getClass();
                this.visualeSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearVisualeSN() {
                this.visualeSN_ = SystemProfileInfo.getDefaultInstance().getVisualeSN();
                onChanged();
                return this;
            }

            public Builder setVisualeSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.visualeSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getVisualeVersion() {
                Object obj = this.visualeVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.visualeVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getVisualeVersionBytes() {
                Object obj = this.visualeVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.visualeVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setVisualeVersion(String str) {
                str.getClass();
                this.visualeVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearVisualeVersion() {
                this.visualeVersion_ = SystemProfileInfo.getDefaultInstance().getVisualeVersion();
                onChanged();
                return this;
            }

            public Builder setVisualeVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.visualeVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getSonarSN() {
                Object obj = this.sonarSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.sonarSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getSonarSNBytes() {
                Object obj = this.sonarSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.sonarSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setSonarSN(String str) {
                str.getClass();
                this.sonarSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearSonarSN() {
                this.sonarSN_ = SystemProfileInfo.getDefaultInstance().getSonarSN();
                onChanged();
                return this;
            }

            public Builder setSonarSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.sonarSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getSonarVersion() {
                Object obj = this.sonarVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.sonarVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getSonarVersionBytes() {
                Object obj = this.sonarVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.sonarVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setSonarVersion(String str) {
                str.getClass();
                this.sonarVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearSonarVersion() {
                this.sonarVersion_ = SystemProfileInfo.getDefaultInstance().getSonarVersion();
                onChanged();
                return this;
            }

            public Builder setSonarVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.sonarVersion_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getESCSN() {
                Object obj = this.eSCSN_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.eSCSN_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getESCSNBytes() {
                Object obj = this.eSCSN_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.eSCSN_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setESCSN(String str) {
                str.getClass();
                this.eSCSN_ = str;
                onChanged();
                return this;
            }

            public Builder clearESCSN() {
                this.eSCSN_ = SystemProfileInfo.getDefaultInstance().getESCSN();
                onChanged();
                return this;
            }

            public Builder setESCSNBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.eSCSN_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getESCVision() {
                Object obj = this.eSCVision_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.eSCVision_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getESCVisionBytes() {
                Object obj = this.eSCVision_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.eSCVision_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setESCVision(String str) {
                str.getClass();
                this.eSCVision_ = str;
                onChanged();
                return this;
            }

            public Builder clearESCVision() {
                this.eSCVision_ = SystemProfileInfo.getDefaultInstance().getESCVision();
                onChanged();
                return this;
            }

            public Builder setESCVisionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.eSCVision_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public String getFirmwareVersion() {
                Object obj = this.firmwareVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.firmwareVersion_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
            public ByteString getFirmwareVersionBytes() {
                Object obj = this.firmwareVersion_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.firmwareVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setFirmwareVersion(String str) {
                str.getClass();
                this.firmwareVersion_ = str;
                onChanged();
                return this;
            }

            public Builder clearFirmwareVersion() {
                this.firmwareVersion_ = SystemProfileInfo.getDefaultInstance().getFirmwareVersion();
                onChanged();
                return this;
            }

            public Builder setFirmwareVersionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.firmwareVersion_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3955setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3954mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private SystemProfileInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private SystemProfileInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.droneSN_ = "";
            this.droneVersion_ = "";
            this.camerSN_ = "";
            this.camerVersion_ = "";
            this.batterySN_ = "";
            this.batteryVersion_ = "";
            this.gimbalSN_ = "";
            this.gimbalVersion_ = "";
            this.dspSN_ = "";
            this.dspVersion_ = "";
            this.remoteSN_ = "";
            this.remoteVersion_ = "";
            this.visualeSN_ = "";
            this.visualeVersion_ = "";
            this.sonarSN_ = "";
            this.sonarVersion_ = "";
            this.eSCSN_ = "";
            this.eSCVision_ = "";
            this.firmwareVersion_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private SystemProfileInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                case 8:
                                    this.deviceType_ = codedInputStream.readInt32();
                                    continue;
                                case 18:
                                    this.droneSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 26:
                                    this.droneVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 32:
                                    this.cameraType_ = codedInputStream.readInt32();
                                    continue;
                                case DRONE_FLIGHT_MODE_SHOTVIDEO_CALCULATING_VALUE:
                                    this.camerSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 50:
                                    this.camerVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 58:
                                    this.batterySN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 66:
                                    this.batteryVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 74:
                                    this.gimbalSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 82:
                                    this.gimbalVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 90:
                                    this.dspSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 98:
                                    this.dspVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 106:
                                    this.remoteSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 114:
                                    this.remoteVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 122:
                                    this.visualeSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 130:
                                    this.visualeVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 138:
                                    this.sonarSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case FCS_RC_LOST_ACTION_MSG_VALUE:
                                    this.sonarVersion_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 154:
                                    this.eSCSN_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case FCS_SMOOTH_GIMBAL_YAW_RATE_VALUE:
                                    this.eSCVision_ = codedInputStream.readStringRequireUtf8();
                                    continue;
                                case 170:
                                    this.firmwareVersion_ = codedInputStream.readStringRequireUtf8();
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
            return CommonMessage.internal_static_autel_protocol_SystemProfileInfo_descriptor;
        }

        public static SystemProfileInfo parseFrom(ByteBuffer byteBuffer) {
            return (SystemProfileInfo) PARSER.parseFrom(byteBuffer);
        }

        public static SystemProfileInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemProfileInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SystemProfileInfo parseFrom(ByteString byteString) {
            return (SystemProfileInfo) PARSER.parseFrom(byteString);
        }

        public static SystemProfileInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemProfileInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SystemProfileInfo parseFrom(byte[] bArr) {
            return (SystemProfileInfo) PARSER.parseFrom(bArr);
        }

        public static SystemProfileInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (SystemProfileInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SystemProfileInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SystemProfileInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemProfileInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemProfileInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SystemProfileInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SystemProfileInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3934toBuilder();
        }

        public static Builder newBuilder(SystemProfileInfo systemProfileInfo) {
            return DEFAULT_INSTANCE.m3934toBuilder().mergeFrom(systemProfileInfo);
        }

        public static SystemProfileInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SystemProfileInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SystemProfileInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonMessage.internal_static_autel_protocol_SystemProfileInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(SystemProfileInfo.class, Builder.class);
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getDroneSN() {
            Object obj = this.droneSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.droneSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getDroneSNBytes() {
            Object obj = this.droneSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.droneSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getDroneVersion() {
            Object obj = this.droneVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.droneVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getDroneVersionBytes() {
            Object obj = this.droneVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.droneVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public int getCameraType() {
            return this.cameraType_;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getCamerSN() {
            Object obj = this.camerSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.camerSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getCamerSNBytes() {
            Object obj = this.camerSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.camerSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getCamerVersion() {
            Object obj = this.camerVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.camerVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getCamerVersionBytes() {
            Object obj = this.camerVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.camerVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getBatterySN() {
            Object obj = this.batterySN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.batterySN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getBatterySNBytes() {
            Object obj = this.batterySN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.batterySN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getBatteryVersion() {
            Object obj = this.batteryVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.batteryVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getBatteryVersionBytes() {
            Object obj = this.batteryVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.batteryVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getGimbalSN() {
            Object obj = this.gimbalSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.gimbalSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getGimbalSNBytes() {
            Object obj = this.gimbalSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.gimbalSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getGimbalVersion() {
            Object obj = this.gimbalVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.gimbalVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getGimbalVersionBytes() {
            Object obj = this.gimbalVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.gimbalVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getDspSN() {
            Object obj = this.dspSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.dspSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getDspSNBytes() {
            Object obj = this.dspSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.dspSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getDspVersion() {
            Object obj = this.dspVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.dspVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getDspVersionBytes() {
            Object obj = this.dspVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.dspVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getRemoteSN() {
            Object obj = this.remoteSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.remoteSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getRemoteSNBytes() {
            Object obj = this.remoteSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.remoteSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getRemoteVersion() {
            Object obj = this.remoteVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.remoteVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getRemoteVersionBytes() {
            Object obj = this.remoteVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.remoteVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getVisualeSN() {
            Object obj = this.visualeSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.visualeSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getVisualeSNBytes() {
            Object obj = this.visualeSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.visualeSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getVisualeVersion() {
            Object obj = this.visualeVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.visualeVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getVisualeVersionBytes() {
            Object obj = this.visualeVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.visualeVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getSonarSN() {
            Object obj = this.sonarSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.sonarSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getSonarSNBytes() {
            Object obj = this.sonarSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.sonarSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getSonarVersion() {
            Object obj = this.sonarVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.sonarVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getSonarVersionBytes() {
            Object obj = this.sonarVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.sonarVersion_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getESCSN() {
            Object obj = this.eSCSN_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.eSCSN_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getESCSNBytes() {
            Object obj = this.eSCSN_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.eSCSN_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getESCVision() {
            Object obj = this.eSCVision_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.eSCVision_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getESCVisionBytes() {
            Object obj = this.eSCVision_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.eSCVision_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public String getFirmwareVersion() {
            Object obj = this.firmwareVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.firmwareVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.CommonMessage.SystemProfileInfoOrBuilder
        public ByteString getFirmwareVersionBytes() {
            Object obj = this.firmwareVersion_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.firmwareVersion_ = byteStringCopyFromUtf8;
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
            int i = this.deviceType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.droneSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.droneVersion_);
            }
            int i2 = this.cameraType_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(4, i2);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.camerSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.camerSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.camerVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 6, this.camerVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.batterySN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 7, this.batterySN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.batteryVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 8, this.batteryVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.gimbalSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 9, this.gimbalSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.gimbalVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 10, this.gimbalVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.dspSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 11, this.dspSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.dspVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 12, this.dspVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.remoteSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 13, this.remoteSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.remoteVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 14, this.remoteVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.visualeSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 15, this.visualeSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.visualeVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 16, this.visualeVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.sonarSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 17, this.sonarSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.sonarVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 18, this.sonarVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.eSCSN_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 19, this.eSCSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.eSCVision_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 20, this.eSCVision_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.firmwareVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 21, this.firmwareVersion_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            int i2 = this.deviceType_;
            if (i2 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.droneSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.droneVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.droneVersion_);
            }
            int i3 = this.cameraType_;
            if (i3 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(4, i3) + iComputeStringSize;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.camerSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(5, this.camerSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.camerVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.camerVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.batterySN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(7, this.batterySN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.batteryVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(8, this.batteryVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.gimbalSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(9, this.gimbalSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.gimbalVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(10, this.gimbalVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.dspSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(11, this.dspSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.dspVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(12, this.dspVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.remoteSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(13, this.remoteSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.remoteVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(14, this.remoteVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.visualeSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(15, this.visualeSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.visualeVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(16, this.visualeVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.sonarSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(17, this.sonarSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.sonarVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(18, this.sonarVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.eSCSN_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(19, this.eSCSN_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.eSCVision_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(20, this.eSCVision_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.firmwareVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(21, this.firmwareVersion_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemProfileInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            SystemProfileInfo systemProfileInfo = (SystemProfileInfo) obj;
            return getDeviceType() == systemProfileInfo.getDeviceType() && getDroneSN().equals(systemProfileInfo.getDroneSN()) && getDroneVersion().equals(systemProfileInfo.getDroneVersion()) && getCameraType() == systemProfileInfo.getCameraType() && getCamerSN().equals(systemProfileInfo.getCamerSN()) && getCamerVersion().equals(systemProfileInfo.getCamerVersion()) && getBatterySN().equals(systemProfileInfo.getBatterySN()) && getBatteryVersion().equals(systemProfileInfo.getBatteryVersion()) && getGimbalSN().equals(systemProfileInfo.getGimbalSN()) && getGimbalVersion().equals(systemProfileInfo.getGimbalVersion()) && getDspSN().equals(systemProfileInfo.getDspSN()) && getDspVersion().equals(systemProfileInfo.getDspVersion()) && getRemoteSN().equals(systemProfileInfo.getRemoteSN()) && getRemoteVersion().equals(systemProfileInfo.getRemoteVersion()) && getVisualeSN().equals(systemProfileInfo.getVisualeSN()) && getVisualeVersion().equals(systemProfileInfo.getVisualeVersion()) && getSonarSN().equals(systemProfileInfo.getSonarSN()) && getSonarVersion().equals(systemProfileInfo.getSonarVersion()) && getESCSN().equals(systemProfileInfo.getESCSN()) && getESCVision().equals(systemProfileInfo.getESCVision()) && getFirmwareVersion().equals(systemProfileInfo.getFirmwareVersion()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) systemProfileInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getFirmwareVersion().hashCode() + ((((getESCVision().hashCode() + ((((getESCSN().hashCode() + ((((getSonarVersion().hashCode() + ((((getSonarSN().hashCode() + ((((getVisualeVersion().hashCode() + ((((getVisualeSN().hashCode() + ((((getRemoteVersion().hashCode() + ((((getRemoteSN().hashCode() + ((((getDspVersion().hashCode() + ((((getDspSN().hashCode() + ((((getGimbalVersion().hashCode() + ((((getGimbalSN().hashCode() + ((((getBatteryVersion().hashCode() + ((((getBatterySN().hashCode() + ((((getCamerVersion().hashCode() + ((((getCamerSN().hashCode() + ((((getCameraType() + ((((getDroneVersion().hashCode() + ((((getDroneSN().hashCode() + ((((getDeviceType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 13) * 53)) * 37) + 14) * 53)) * 37) + 15) * 53)) * 37) + 16) * 53)) * 37) + 17) * 53)) * 37) + 18) * 53)) * 37) + 19) * 53)) * 37) + 20) * 53)) * 37) + 21) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3935newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3934toBuilder() {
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
        public Builder m3931newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<SystemProfileInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SystemProfileInfo m3937getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$SystemProfileInfoOrBuilder.class */
    public interface SystemProfileInfoOrBuilder extends MessageOrBuilder {
        int getDeviceType();

        String getDroneSN();

        ByteString getDroneSNBytes();

        String getDroneVersion();

        ByteString getDroneVersionBytes();

        int getCameraType();

        String getCamerSN();

        ByteString getCamerSNBytes();

        String getCamerVersion();

        ByteString getCamerVersionBytes();

        String getBatterySN();

        ByteString getBatterySNBytes();

        String getBatteryVersion();

        ByteString getBatteryVersionBytes();

        String getGimbalSN();

        ByteString getGimbalSNBytes();

        String getGimbalVersion();

        ByteString getGimbalVersionBytes();

        String getDspSN();

        ByteString getDspSNBytes();

        String getDspVersion();

        ByteString getDspVersionBytes();

        String getRemoteSN();

        ByteString getRemoteSNBytes();

        String getRemoteVersion();

        ByteString getRemoteVersionBytes();

        String getVisualeSN();

        ByteString getVisualeSNBytes();

        String getVisualeVersion();

        ByteString getVisualeVersionBytes();

        String getSonarSN();

        ByteString getSonarSNBytes();

        String getSonarVersion();

        ByteString getSonarVersionBytes();

        String getESCSN();

        ByteString getESCSNBytes();

        String getESCVision();

        ByteString getESCVisionBytes();

        String getFirmwareVersion();

        ByteString getFirmwareVersionBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$parameterPoint.class */
    public static final class parameterPoint extends GeneratedMessageV3 implements parameterPointOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int X_FIELD_NUMBER = 1;
        public static final int Y_FIELD_NUMBER = 2;
        private static final parameterPoint DEFAULT_INSTANCE = new parameterPoint();
        private static final Parser<parameterPoint> PARSER = new AbstractParser<parameterPoint>() { // from class: autel.protocol.CommonMessage.parameterPoint.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public parameterPoint m3985parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new parameterPoint(codedInputStream, extensionRegistryLite);
            }
        };
        private int x_;
        private int y_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$parameterPoint$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements parameterPointOrBuilder {
            private int x_;
            private int y_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonMessage.internal_static_autel_protocol_parameterPoint_descriptor;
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
                return CommonMessage.internal_static_autel_protocol_parameterPoint_fieldAccessorTable.ensureFieldAccessorsInitialized(parameterPoint.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4018clear() {
                super.clear();
                this.x_ = 0;
                this.y_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CommonMessage.internal_static_autel_protocol_parameterPoint_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public parameterPoint m4020getDefaultInstanceForType() {
                return parameterPoint.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public parameterPoint m4017build() throws UninitializedMessageException {
                parameterPoint parameterpointM4016buildPartial = m4016buildPartial();
                if (parameterpointM4016buildPartial.isInitialized()) {
                    return parameterpointM4016buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(parameterpointM4016buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public parameterPoint m4016buildPartial() {
                parameterPoint parameterpoint = new parameterPoint(this);
                parameterpoint.x_ = this.x_;
                parameterpoint.y_ = this.y_;
                onBuilt();
                return parameterpoint;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4023clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4007setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4006clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4005clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4004setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4003addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4012mergeFrom(Message message) {
                if (message instanceof parameterPoint) {
                    return mergeFrom((parameterPoint) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(parameterPoint parameterpoint) {
                if (parameterpoint == parameterPoint.getDefaultInstance()) {
                    return this;
                }
                if (parameterpoint.getX() != 0) {
                    setX(parameterpoint.getX());
                }
                if (parameterpoint.getY() != 0) {
                    setY(parameterpoint.getY());
                }
                m4001mergeUnknownFields(((GeneratedMessageV3) parameterpoint).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4021mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                parameterPoint parameterpoint = null;
                try {
                    try {
                        parameterpoint = (parameterPoint) parameterPoint.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw parameterpoint.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((parameterPoint) null);
                    }
                }
            }

            @Override // autel.protocol.CommonMessage.parameterPointOrBuilder
            public int getX() {
                return this.x_;
            }

            public Builder setX(int i) {
                this.x_ = i;
                onChanged();
                return this;
            }

            public Builder clearX() {
                this.x_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.parameterPointOrBuilder
            public int getY() {
                return this.y_;
            }

            public Builder setY(int i) {
                this.y_ = i;
                onChanged();
                return this;
            }

            public Builder clearY() {
                this.y_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4002setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4001mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private parameterPoint(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private parameterPoint() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private parameterPoint(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.x_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.y_ = codedInputStream.readInt32();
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
            return CommonMessage.internal_static_autel_protocol_parameterPoint_descriptor;
        }

        public static parameterPoint parseFrom(ByteBuffer byteBuffer) {
            return (parameterPoint) PARSER.parseFrom(byteBuffer);
        }

        public static parameterPoint parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (parameterPoint) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static parameterPoint parseFrom(ByteString byteString) {
            return (parameterPoint) PARSER.parseFrom(byteString);
        }

        public static parameterPoint parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (parameterPoint) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static parameterPoint parseFrom(byte[] bArr) {
            return (parameterPoint) PARSER.parseFrom(bArr);
        }

        public static parameterPoint parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (parameterPoint) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static parameterPoint parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static parameterPoint parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static parameterPoint parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static parameterPoint parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static parameterPoint parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static parameterPoint parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3981toBuilder();
        }

        public static Builder newBuilder(parameterPoint parameterpoint) {
            return DEFAULT_INSTANCE.m3981toBuilder().mergeFrom(parameterpoint);
        }

        public static parameterPoint getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<parameterPoint> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new parameterPoint();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonMessage.internal_static_autel_protocol_parameterPoint_fieldAccessorTable.ensureFieldAccessorsInitialized(parameterPoint.class, Builder.class);
        }

        @Override // autel.protocol.CommonMessage.parameterPointOrBuilder
        public int getX() {
            return this.x_;
        }

        @Override // autel.protocol.CommonMessage.parameterPointOrBuilder
        public int getY() {
            return this.y_;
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
            int i = this.x_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.y_;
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
            int i2 = this.x_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.y_;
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
            if (!(obj instanceof parameterPoint)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            parameterPoint parameterpoint = (parameterPoint) obj;
            return getX() == parameterpoint.getX() && getY() == parameterpoint.getY() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) parameterpoint).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getY() + ((((getX() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3982newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3981toBuilder() {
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
        public Builder m3978newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<parameterPoint> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public parameterPoint m3984getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$parameterPointOrBuilder.class */
    public interface parameterPointOrBuilder extends MessageOrBuilder {
        int getX();

        int getY();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$parameterRect.class */
    public static final class parameterRect extends GeneratedMessageV3 implements parameterRectOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int X_FIELD_NUMBER = 1;
        public static final int Y_FIELD_NUMBER = 2;
        public static final int W_FIELD_NUMBER = 3;
        public static final int H_FIELD_NUMBER = 4;
        private static final parameterRect DEFAULT_INSTANCE = new parameterRect();
        private static final Parser<parameterRect> PARSER = new AbstractParser<parameterRect>() { // from class: autel.protocol.CommonMessage.parameterRect.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public parameterRect m4032parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new parameterRect(codedInputStream, extensionRegistryLite);
            }
        };
        private int x_;
        private int y_;
        private int w_;
        private int h_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$parameterRect$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements parameterRectOrBuilder {
            private int x_;
            private int y_;
            private int w_;
            private int h_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CommonMessage.internal_static_autel_protocol_parameterRect_descriptor;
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
                return CommonMessage.internal_static_autel_protocol_parameterRect_fieldAccessorTable.ensureFieldAccessorsInitialized(parameterRect.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4065clear() {
                super.clear();
                this.x_ = 0;
                this.y_ = 0;
                this.w_ = 0;
                this.h_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return CommonMessage.internal_static_autel_protocol_parameterRect_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public parameterRect m4067getDefaultInstanceForType() {
                return parameterRect.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public parameterRect m4064build() throws UninitializedMessageException {
                parameterRect parameterrectM4063buildPartial = m4063buildPartial();
                if (parameterrectM4063buildPartial.isInitialized()) {
                    return parameterrectM4063buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(parameterrectM4063buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public parameterRect m4063buildPartial() {
                parameterRect parameterrect = new parameterRect(this);
                parameterrect.x_ = this.x_;
                parameterrect.y_ = this.y_;
                parameterrect.w_ = this.w_;
                parameterrect.h_ = this.h_;
                onBuilt();
                return parameterrect;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4070clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4054setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4053clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4052clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4051setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4050addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4059mergeFrom(Message message) {
                if (message instanceof parameterRect) {
                    return mergeFrom((parameterRect) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(parameterRect parameterrect) {
                if (parameterrect == parameterRect.getDefaultInstance()) {
                    return this;
                }
                if (parameterrect.getX() != 0) {
                    setX(parameterrect.getX());
                }
                if (parameterrect.getY() != 0) {
                    setY(parameterrect.getY());
                }
                if (parameterrect.getW() != 0) {
                    setW(parameterrect.getW());
                }
                if (parameterrect.getH() != 0) {
                    setH(parameterrect.getH());
                }
                m4048mergeUnknownFields(((GeneratedMessageV3) parameterrect).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4068mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                parameterRect parameterrect = null;
                try {
                    try {
                        parameterrect = (parameterRect) parameterRect.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw parameterrect.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((parameterRect) null);
                    }
                }
            }

            @Override // autel.protocol.CommonMessage.parameterRectOrBuilder
            public int getX() {
                return this.x_;
            }

            public Builder setX(int i) {
                this.x_ = i;
                onChanged();
                return this;
            }

            public Builder clearX() {
                this.x_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.parameterRectOrBuilder
            public int getY() {
                return this.y_;
            }

            public Builder setY(int i) {
                this.y_ = i;
                onChanged();
                return this;
            }

            public Builder clearY() {
                this.y_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.parameterRectOrBuilder
            public int getW() {
                return this.w_;
            }

            public Builder setW(int i) {
                this.w_ = i;
                onChanged();
                return this;
            }

            public Builder clearW() {
                this.w_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.CommonMessage.parameterRectOrBuilder
            public int getH() {
                return this.h_;
            }

            public Builder setH(int i) {
                this.h_ = i;
                onChanged();
                return this;
            }

            public Builder clearH() {
                this.h_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4049setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4048mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private parameterRect(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private parameterRect() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private parameterRect(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.x_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.y_ = codedInputStream.readInt32();
                            } else if (tag == 24) {
                                this.w_ = codedInputStream.readInt32();
                            } else if (tag == 32) {
                                this.h_ = codedInputStream.readInt32();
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
            return CommonMessage.internal_static_autel_protocol_parameterRect_descriptor;
        }

        public static parameterRect parseFrom(ByteBuffer byteBuffer) {
            return (parameterRect) PARSER.parseFrom(byteBuffer);
        }

        public static parameterRect parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (parameterRect) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static parameterRect parseFrom(ByteString byteString) {
            return (parameterRect) PARSER.parseFrom(byteString);
        }

        public static parameterRect parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (parameterRect) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static parameterRect parseFrom(byte[] bArr) {
            return (parameterRect) PARSER.parseFrom(bArr);
        }

        public static parameterRect parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (parameterRect) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static parameterRect parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static parameterRect parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static parameterRect parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static parameterRect parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static parameterRect parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static parameterRect parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4028toBuilder();
        }

        public static Builder newBuilder(parameterRect parameterrect) {
            return DEFAULT_INSTANCE.m4028toBuilder().mergeFrom(parameterrect);
        }

        public static parameterRect getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<parameterRect> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new parameterRect();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CommonMessage.internal_static_autel_protocol_parameterRect_fieldAccessorTable.ensureFieldAccessorsInitialized(parameterRect.class, Builder.class);
        }

        @Override // autel.protocol.CommonMessage.parameterRectOrBuilder
        public int getX() {
            return this.x_;
        }

        @Override // autel.protocol.CommonMessage.parameterRectOrBuilder
        public int getY() {
            return this.y_;
        }

        @Override // autel.protocol.CommonMessage.parameterRectOrBuilder
        public int getW() {
            return this.w_;
        }

        @Override // autel.protocol.CommonMessage.parameterRectOrBuilder
        public int getH() {
            return this.h_;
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
            int i = this.x_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.y_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.w_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            int i4 = this.h_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(4, i4);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.x_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.y_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.w_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int i5 = this.h_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i5) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof parameterRect)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            parameterRect parameterrect = (parameterRect) obj;
            return getX() == parameterrect.getX() && getY() == parameterrect.getY() && getW() == parameterrect.getW() && getH() == parameterrect.getH() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) parameterrect).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getH() + ((((getW() + ((((getY() + ((((getX() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4029newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4028toBuilder() {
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
        public Builder m4025newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<parameterRect> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public parameterRect m4031getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/CommonMessage$parameterRectOrBuilder.class */
    public interface parameterRectOrBuilder extends MessageOrBuilder {
        int getX();

        int getY();

        int getW();

        int getH();
    }

    private CommonMessage() {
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
        internal_static_autel_protocol_ParameterDouble_descriptor = descriptor2;
        internal_static_autel_protocol_ParameterDouble_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Value"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_ParameterInt64_descriptor = descriptor3;
        internal_static_autel_protocol_ParameterInt64_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Value"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_ParameterInt32_descriptor = descriptor4;
        internal_static_autel_protocol_ParameterInt32_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Value"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_ParameterBool_descriptor = descriptor5;
        internal_static_autel_protocol_ParameterBool_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Value"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_autel_protocol_ParameterFloat_descriptor = descriptor6;
        internal_static_autel_protocol_ParameterFloat_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Value"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_autel_protocol_ParameterString_descriptor = descriptor7;
        internal_static_autel_protocol_ParameterString_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Value"});
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_autel_protocol_parameterPoint_descriptor = descriptor8;
        internal_static_autel_protocol_parameterPoint_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"X", "Y"});
        Descriptors.Descriptor descriptor9 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(7);
        internal_static_autel_protocol_parameterRect_descriptor = descriptor9;
        internal_static_autel_protocol_parameterRect_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"X", "Y", "W", "H"});
        Descriptors.Descriptor descriptor10 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(8);
        internal_static_autel_protocol_SystemProfileInfo_descriptor = descriptor10;
        internal_static_autel_protocol_SystemProfileInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"DeviceType", "DroneSN", "DroneVersion", "CameraType", "CamerSN", "CamerVersion", "BatterySN", "BatteryVersion", "GimbalSN", "GimbalVersion", "DspSN", "DspVersion", "RemoteSN", "RemoteVersion", "VisualeSN", "VisualeVersion", "SonarSN", "SonarVersion", "ESCSN", "ESCVision", "FirmwareVersion"});
    }
}
