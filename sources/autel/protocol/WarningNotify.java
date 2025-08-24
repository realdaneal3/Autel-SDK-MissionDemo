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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/WarningNotify.class */
public final class WarningNotify {
    private static final Descriptors.Descriptor internal_static_autel_protocol_WarningAtom_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_WarningAtom_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_WarningInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_WarningInfo_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0013WarningNotify.proto\u0012\u000eautel.protocol\"O\n\u000bWarningAtom\u0012\u0016\n\u000ecomponent_type\u0018\u0001 \u0001(\u0005\u0012\u0014\n\fcomponent_id\u0018\u0002 \u0001(\u0005\u0012\u0012\n\nwarning_id\u0018\u0004 \u0001(\u0005\"@\n\u000bWarningInfo\u00121\n\fwarning_list\u0018\u0001 \u0003(\u000b2\u001b.autel.protocol.WarningAtom*/\n\u0012DRONE_WARNING_ENUM\u0012\u0019\n\u0015DRONE_WARNING_UNKNOWN\u0010��b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/WarningNotify$DRONE_WARNING_ENUM.class */
    public enum DRONE_WARNING_ENUM implements ProtocolMessageEnum {
        DRONE_WARNING_UNKNOWN(0),
        UNRECOGNIZED(-1);

        public static final int DRONE_WARNING_UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<DRONE_WARNING_ENUM> internalValueMap = new Internal.EnumLiteMap<DRONE_WARNING_ENUM>() { // from class: autel.protocol.WarningNotify.DRONE_WARNING_ENUM.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_WARNING_ENUM m11016findValueByNumber(int i) {
                return DRONE_WARNING_ENUM.forNumber(i);
            }
        };
        private static final DRONE_WARNING_ENUM[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_WARNING_ENUM valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_WARNING_ENUM forNumber(int i) {
            if (i != 0) {
                return null;
            }
            return DRONE_WARNING_UNKNOWN;
        }

        public static Internal.EnumLiteMap<DRONE_WARNING_ENUM> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) WarningNotify.getDescriptor().getEnumTypes().get(0);
        }

        public static DRONE_WARNING_ENUM valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_WARNING_ENUM(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/WarningNotify$WarningAtom.class */
    public static final class WarningAtom extends GeneratedMessageV3 implements WarningAtomOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int COMPONENT_TYPE_FIELD_NUMBER = 1;
        public static final int COMPONENT_ID_FIELD_NUMBER = 2;
        public static final int WARNING_ID_FIELD_NUMBER = 4;
        private static final WarningAtom DEFAULT_INSTANCE = new WarningAtom();
        private static final Parser<WarningAtom> PARSER = new AbstractParser<WarningAtom>() { // from class: autel.protocol.WarningNotify.WarningAtom.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public WarningAtom m11025parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new WarningAtom(codedInputStream, extensionRegistryLite);
            }
        };
        private int componentType_;
        private int componentId_;
        private int warningId_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/WarningNotify$WarningAtom$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements WarningAtomOrBuilder {
            private int componentType_;
            private int componentId_;
            private int warningId_;

            public static final Descriptors.Descriptor getDescriptor() {
                return WarningNotify.internal_static_autel_protocol_WarningAtom_descriptor;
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
                return WarningNotify.internal_static_autel_protocol_WarningAtom_fieldAccessorTable.ensureFieldAccessorsInitialized(WarningAtom.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11058clear() {
                super.clear();
                this.componentType_ = 0;
                this.componentId_ = 0;
                this.warningId_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return WarningNotify.internal_static_autel_protocol_WarningAtom_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public WarningAtom m11060getDefaultInstanceForType() {
                return WarningAtom.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public WarningAtom m11057build() throws UninitializedMessageException {
                WarningAtom warningAtomM11056buildPartial = m11056buildPartial();
                if (warningAtomM11056buildPartial.isInitialized()) {
                    return warningAtomM11056buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(warningAtomM11056buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public WarningAtom m11056buildPartial() {
                WarningAtom warningAtom = new WarningAtom(this);
                warningAtom.componentType_ = this.componentType_;
                warningAtom.componentId_ = this.componentId_;
                warningAtom.warningId_ = this.warningId_;
                onBuilt();
                return warningAtom;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11063clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11047setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11046clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11045clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11044setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11043addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11052mergeFrom(Message message) {
                if (message instanceof WarningAtom) {
                    return mergeFrom((WarningAtom) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(WarningAtom warningAtom) {
                if (warningAtom == WarningAtom.getDefaultInstance()) {
                    return this;
                }
                if (warningAtom.getComponentType() != 0) {
                    setComponentType(warningAtom.getComponentType());
                }
                if (warningAtom.getComponentId() != 0) {
                    setComponentId(warningAtom.getComponentId());
                }
                if (warningAtom.getWarningId() != 0) {
                    setWarningId(warningAtom.getWarningId());
                }
                m11041mergeUnknownFields(((GeneratedMessageV3) warningAtom).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11061mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                WarningAtom warningAtom = null;
                try {
                    try {
                        warningAtom = (WarningAtom) WarningAtom.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw warningAtom.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((WarningAtom) null);
                    }
                }
            }

            @Override // autel.protocol.WarningNotify.WarningAtomOrBuilder
            public int getComponentType() {
                return this.componentType_;
            }

            public Builder setComponentType(int i) {
                this.componentType_ = i;
                onChanged();
                return this;
            }

            public Builder clearComponentType() {
                this.componentType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.WarningNotify.WarningAtomOrBuilder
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

            @Override // autel.protocol.WarningNotify.WarningAtomOrBuilder
            public int getWarningId() {
                return this.warningId_;
            }

            public Builder setWarningId(int i) {
                this.warningId_ = i;
                onChanged();
                return this;
            }

            public Builder clearWarningId() {
                this.warningId_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m11042setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m11041mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private WarningAtom(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private WarningAtom() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private WarningAtom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.componentType_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.componentId_ = codedInputStream.readInt32();
                                } else if (tag == 32) {
                                    this.warningId_ = codedInputStream.readInt32();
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
            return WarningNotify.internal_static_autel_protocol_WarningAtom_descriptor;
        }

        public static WarningAtom parseFrom(ByteBuffer byteBuffer) {
            return (WarningAtom) PARSER.parseFrom(byteBuffer);
        }

        public static WarningAtom parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (WarningAtom) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static WarningAtom parseFrom(ByteString byteString) {
            return (WarningAtom) PARSER.parseFrom(byteString);
        }

        public static WarningAtom parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (WarningAtom) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static WarningAtom parseFrom(byte[] bArr) {
            return (WarningAtom) PARSER.parseFrom(bArr);
        }

        public static WarningAtom parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (WarningAtom) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static WarningAtom parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static WarningAtom parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static WarningAtom parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static WarningAtom parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static WarningAtom parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static WarningAtom parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m11021toBuilder();
        }

        public static Builder newBuilder(WarningAtom warningAtom) {
            return DEFAULT_INSTANCE.m11021toBuilder().mergeFrom(warningAtom);
        }

        public static WarningAtom getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<WarningAtom> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new WarningAtom();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return WarningNotify.internal_static_autel_protocol_WarningAtom_fieldAccessorTable.ensureFieldAccessorsInitialized(WarningAtom.class, Builder.class);
        }

        @Override // autel.protocol.WarningNotify.WarningAtomOrBuilder
        public int getComponentType() {
            return this.componentType_;
        }

        @Override // autel.protocol.WarningNotify.WarningAtomOrBuilder
        public int getComponentId() {
            return this.componentId_;
        }

        @Override // autel.protocol.WarningNotify.WarningAtomOrBuilder
        public int getWarningId() {
            return this.warningId_;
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
            int i = this.componentType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.componentId_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.warningId_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(4, i3);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.componentType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.componentId_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.warningId_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i4) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WarningAtom)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            WarningAtom warningAtom = (WarningAtom) obj;
            return getComponentType() == warningAtom.getComponentType() && getComponentId() == warningAtom.getComponentId() && getWarningId() == warningAtom.getWarningId() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) warningAtom).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getWarningId() + ((((getComponentId() + ((((getComponentType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m11022newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m11021toBuilder() {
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
        public Builder m11018newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<WarningAtom> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public WarningAtom m11024getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/WarningNotify$WarningAtomOrBuilder.class */
    public interface WarningAtomOrBuilder extends MessageOrBuilder {
        int getComponentType();

        int getComponentId();

        int getWarningId();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/WarningNotify$WarningInfo.class */
    public static final class WarningInfo extends GeneratedMessageV3 implements WarningInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int WARNING_LIST_FIELD_NUMBER = 1;
        private static final WarningInfo DEFAULT_INSTANCE = new WarningInfo();
        private static final Parser<WarningInfo> PARSER = new AbstractParser<WarningInfo>() { // from class: autel.protocol.WarningNotify.WarningInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public WarningInfo m11072parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new WarningInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private List<WarningAtom> warningList_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/WarningNotify$WarningInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements WarningInfoOrBuilder {
            private int bitField0_;
            private List<WarningAtom> warningList_;
            private RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> warningListBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return WarningNotify.internal_static_autel_protocol_WarningInfo_descriptor;
            }

            private Builder() {
                this.warningList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.warningList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getWarningListFieldBuilder();
                }
            }

            private void ensureWarningListIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.warningList_ = new ArrayList(this.warningList_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> getWarningListFieldBuilder() {
                if (this.warningListBuilder_ == null) {
                    this.warningListBuilder_ = new RepeatedFieldBuilderV3<>(this.warningList_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.warningList_ = null;
                }
                return this.warningListBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return WarningNotify.internal_static_autel_protocol_WarningInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(WarningInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11105clear() {
                super.clear();
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.warningList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return WarningNotify.internal_static_autel_protocol_WarningInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public WarningInfo m11107getDefaultInstanceForType() {
                return WarningInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public WarningInfo m11104build() throws UninitializedMessageException {
                WarningInfo warningInfoM11103buildPartial = m11103buildPartial();
                if (warningInfoM11103buildPartial.isInitialized()) {
                    return warningInfoM11103buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(warningInfoM11103buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public WarningInfo m11103buildPartial() {
                WarningInfo warningInfo = new WarningInfo(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.warningList_ = Collections.unmodifiableList(this.warningList_);
                        this.bitField0_ &= -2;
                    }
                    warningInfo.warningList_ = this.warningList_;
                } else {
                    warningInfo.warningList_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return warningInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11110clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11094setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11093clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11092clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11091setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11090addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11099mergeFrom(Message message) {
                if (message instanceof WarningInfo) {
                    return mergeFrom((WarningInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(WarningInfo warningInfo) {
                if (warningInfo == WarningInfo.getDefaultInstance()) {
                    return this;
                }
                if (this.warningListBuilder_ == null) {
                    if (!warningInfo.warningList_.isEmpty()) {
                        if (this.warningList_.isEmpty()) {
                            this.warningList_ = warningInfo.warningList_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureWarningListIsMutable();
                            this.warningList_.addAll(warningInfo.warningList_);
                        }
                        onChanged();
                    }
                } else if (!warningInfo.warningList_.isEmpty()) {
                    if (this.warningListBuilder_.isEmpty()) {
                        this.warningListBuilder_.dispose();
                        this.warningListBuilder_ = null;
                        this.warningList_ = warningInfo.warningList_;
                        this.bitField0_ &= -2;
                        this.warningListBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getWarningListFieldBuilder() : null;
                    } else {
                        this.warningListBuilder_.addAllMessages(warningInfo.warningList_);
                    }
                }
                m11088mergeUnknownFields(((GeneratedMessageV3) warningInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m11108mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                WarningInfo warningInfo = null;
                try {
                    try {
                        warningInfo = (WarningInfo) WarningInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw warningInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((WarningInfo) null);
                    }
                }
            }

            @Override // autel.protocol.WarningNotify.WarningInfoOrBuilder
            public List<WarningAtom> getWarningListList() {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.warningList_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.WarningNotify.WarningInfoOrBuilder
            public int getWarningListCount() {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.warningList_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.WarningNotify.WarningInfoOrBuilder
            public WarningAtom getWarningList(int i) {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.warningList_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setWarningList(int i, WarningAtom warningAtom) {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    warningAtom.getClass();
                    ensureWarningListIsMutable();
                    this.warningList_.set(i, warningAtom);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, warningAtom);
                }
                return this;
            }

            public Builder setWarningList(int i, WarningAtom.Builder builder) {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureWarningListIsMutable();
                    this.warningList_.set(i, builder.m11057build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m11057build());
                }
                return this;
            }

            public Builder addWarningList(WarningAtom warningAtom) {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    warningAtom.getClass();
                    ensureWarningListIsMutable();
                    this.warningList_.add(warningAtom);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(warningAtom);
                }
                return this;
            }

            public Builder addWarningList(int i, WarningAtom warningAtom) {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    warningAtom.getClass();
                    ensureWarningListIsMutable();
                    this.warningList_.add(i, warningAtom);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, warningAtom);
                }
                return this;
            }

            public Builder addWarningList(WarningAtom.Builder builder) {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureWarningListIsMutable();
                    this.warningList_.add(builder.m11057build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m11057build());
                }
                return this;
            }

            public Builder addWarningList(int i, WarningAtom.Builder builder) {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureWarningListIsMutable();
                    this.warningList_.add(i, builder.m11057build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m11057build());
                }
                return this;
            }

            public Builder addAllWarningList(Iterable<? extends WarningAtom> iterable) {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureWarningListIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.warningList_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearWarningList() {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.warningList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeWarningList(int i) {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureWarningListIsMutable();
                    this.warningList_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public WarningAtom.Builder getWarningListBuilder(int i) {
                return getWarningListFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.WarningNotify.WarningInfoOrBuilder
            public WarningAtomOrBuilder getWarningListOrBuilder(int i) {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.warningList_.get(i) : (WarningAtomOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.WarningNotify.WarningInfoOrBuilder
            public List<? extends WarningAtomOrBuilder> getWarningListOrBuilderList() {
                RepeatedFieldBuilderV3<WarningAtom, WarningAtom.Builder, WarningAtomOrBuilder> repeatedFieldBuilderV3 = this.warningListBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.warningList_);
            }

            public WarningAtom.Builder addWarningListBuilder() {
                return getWarningListFieldBuilder().addBuilder(WarningAtom.getDefaultInstance());
            }

            public WarningAtom.Builder addWarningListBuilder(int i) {
                return getWarningListFieldBuilder().addBuilder(i, WarningAtom.getDefaultInstance());
            }

            public List<WarningAtom.Builder> getWarningListBuilderList() {
                return getWarningListFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m11089setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m11088mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private WarningInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private WarningInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.warningList_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private WarningInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                            this.warningList_ = new ArrayList();
                                            z = z3 | true;
                                        }
                                        this.warningList_.add((WarningAtom) codedInputStream.readMessage(WarningAtom.parser(), extensionRegistryLite));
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
                        this.warningList_ = Collections.unmodifiableList(this.warningList_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.warningList_ = Collections.unmodifiableList(this.warningList_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return WarningNotify.internal_static_autel_protocol_WarningInfo_descriptor;
        }

        public static WarningInfo parseFrom(ByteBuffer byteBuffer) {
            return (WarningInfo) PARSER.parseFrom(byteBuffer);
        }

        public static WarningInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (WarningInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static WarningInfo parseFrom(ByteString byteString) {
            return (WarningInfo) PARSER.parseFrom(byteString);
        }

        public static WarningInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (WarningInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static WarningInfo parseFrom(byte[] bArr) {
            return (WarningInfo) PARSER.parseFrom(bArr);
        }

        public static WarningInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (WarningInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static WarningInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static WarningInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static WarningInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static WarningInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static WarningInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static WarningInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m11068toBuilder();
        }

        public static Builder newBuilder(WarningInfo warningInfo) {
            return DEFAULT_INSTANCE.m11068toBuilder().mergeFrom(warningInfo);
        }

        public static WarningInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<WarningInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new WarningInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return WarningNotify.internal_static_autel_protocol_WarningInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(WarningInfo.class, Builder.class);
        }

        @Override // autel.protocol.WarningNotify.WarningInfoOrBuilder
        public List<WarningAtom> getWarningListList() {
            return this.warningList_;
        }

        @Override // autel.protocol.WarningNotify.WarningInfoOrBuilder
        public List<? extends WarningAtomOrBuilder> getWarningListOrBuilderList() {
            return this.warningList_;
        }

        @Override // autel.protocol.WarningNotify.WarningInfoOrBuilder
        public int getWarningListCount() {
            return this.warningList_.size();
        }

        @Override // autel.protocol.WarningNotify.WarningInfoOrBuilder
        public WarningAtom getWarningList(int i) {
            return this.warningList_.get(i);
        }

        @Override // autel.protocol.WarningNotify.WarningInfoOrBuilder
        public WarningAtomOrBuilder getWarningListOrBuilder(int i) {
            return this.warningList_.get(i);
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
            for (int i = 0; i < this.warningList_.size(); i++) {
                codedOutputStream.writeMessage(1, this.warningList_.get(i));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.warningList_.size(); i2++) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(1, this.warningList_.get(i2)) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof WarningInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            WarningInfo warningInfo = (WarningInfo) obj;
            return getWarningListList().equals(warningInfo.getWarningListList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) warningInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getWarningListCount() > 0) {
                iHashCode = getWarningListList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m11069newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m11068toBuilder() {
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
        public Builder m11065newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<WarningInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public WarningInfo m11071getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/WarningNotify$WarningInfoOrBuilder.class */
    public interface WarningInfoOrBuilder extends MessageOrBuilder {
        List<WarningAtom> getWarningListList();

        WarningAtom getWarningList(int i);

        int getWarningListCount();

        List<? extends WarningAtomOrBuilder> getWarningListOrBuilderList();

        WarningAtomOrBuilder getWarningListOrBuilder(int i);
    }

    private WarningNotify() {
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
        internal_static_autel_protocol_WarningAtom_descriptor = descriptor2;
        internal_static_autel_protocol_WarningAtom_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ComponentType", "ComponentId", "WarningId"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_WarningInfo_descriptor = descriptor3;
        internal_static_autel_protocol_WarningInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"WarningList"});
    }
}
