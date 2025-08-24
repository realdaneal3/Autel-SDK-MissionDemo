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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/AccessoriesProxy.class */
public final class AccessoriesProxy {
    private static final Descriptors.Descriptor internal_static_autel_protocol_JettisionGearControl_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_JettisionGearControl_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_JettisionGearStatusNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_JettisionGearStatusNtfy_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0016AccessoriesProxy.proto\u0012\u000eautel.protocol\"8\n\u0014JettisionGearControl\u0012\u0010\n\bmoduleID\u0018\u0001 \u0001(\u0005\u0012\u000e\n\u0006action\u0018\u0002 \u0003(\u0005\"N\n\u0017JettisionGearStatusNtfy\u0012\u0010\n\bmoduleID\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tvalidFlag\u0018\u0002 \u0003(\u0005\u0012\u000e\n\u0006status\u0018\u0003 \u0003(\u0005b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AccessoriesProxy$JettisionGearControl.class */
    public static final class JettisionGearControl extends GeneratedMessageV3 implements JettisionGearControlOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MODULEID_FIELD_NUMBER = 1;
        public static final int ACTION_FIELD_NUMBER = 2;
        private static final JettisionGearControl DEFAULT_INSTANCE = new JettisionGearControl();
        private static final Parser<JettisionGearControl> PARSER = new AbstractParser<JettisionGearControl>() { // from class: autel.protocol.AccessoriesProxy.JettisionGearControl.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public JettisionGearControl m345parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new JettisionGearControl(codedInputStream, extensionRegistryLite);
            }
        };
        private int moduleID_;
        private Internal.IntList action_;
        private int actionMemoizedSerializedSize;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AccessoriesProxy$JettisionGearControl$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements JettisionGearControlOrBuilder {
            private int bitField0_;
            private int moduleID_;
            private Internal.IntList action_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AccessoriesProxy.internal_static_autel_protocol_JettisionGearControl_descriptor;
            }

            private Builder() {
                this.action_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.action_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private void ensureActionIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.action_ = GeneratedMessageV3.mutableCopy(this.action_);
                    this.bitField0_ |= 1;
                }
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AccessoriesProxy.internal_static_autel_protocol_JettisionGearControl_fieldAccessorTable.ensureFieldAccessorsInitialized(JettisionGearControl.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m378clear() {
                super.clear();
                this.moduleID_ = 0;
                this.action_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AccessoriesProxy.internal_static_autel_protocol_JettisionGearControl_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public JettisionGearControl m380getDefaultInstanceForType() {
                return JettisionGearControl.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public JettisionGearControl m377build() throws UninitializedMessageException {
                JettisionGearControl jettisionGearControlM376buildPartial = m376buildPartial();
                if (jettisionGearControlM376buildPartial.isInitialized()) {
                    return jettisionGearControlM376buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(jettisionGearControlM376buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public JettisionGearControl m376buildPartial() {
                JettisionGearControl jettisionGearControl = new JettisionGearControl(this);
                int i = this.bitField0_;
                jettisionGearControl.moduleID_ = this.moduleID_;
                if ((i & 1) != 0) {
                    this.action_.makeImmutable();
                    this.bitField0_ &= -2;
                }
                jettisionGearControl.action_ = this.action_;
                onBuilt();
                return jettisionGearControl;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m383clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m367setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m366clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m365clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m364setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m363addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m372mergeFrom(Message message) {
                if (message instanceof JettisionGearControl) {
                    return mergeFrom((JettisionGearControl) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(JettisionGearControl jettisionGearControl) {
                if (jettisionGearControl == JettisionGearControl.getDefaultInstance()) {
                    return this;
                }
                if (jettisionGearControl.getModuleID() != 0) {
                    setModuleID(jettisionGearControl.getModuleID());
                }
                if (!jettisionGearControl.action_.isEmpty()) {
                    if (this.action_.isEmpty()) {
                        this.action_ = jettisionGearControl.action_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureActionIsMutable();
                        this.action_.addAll(jettisionGearControl.action_);
                    }
                    onChanged();
                }
                m361mergeUnknownFields(((GeneratedMessageV3) jettisionGearControl).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m381mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                JettisionGearControl jettisionGearControl = null;
                try {
                    try {
                        jettisionGearControl = (JettisionGearControl) JettisionGearControl.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw jettisionGearControl.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((JettisionGearControl) null);
                    }
                }
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearControlOrBuilder
            public int getModuleID() {
                return this.moduleID_;
            }

            public Builder setModuleID(int i) {
                this.moduleID_ = i;
                onChanged();
                return this;
            }

            public Builder clearModuleID() {
                this.moduleID_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearControlOrBuilder
            public List<Integer> getActionList() {
                return (this.bitField0_ & 1) != 0 ? Collections.unmodifiableList(this.action_) : this.action_;
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearControlOrBuilder
            public int getActionCount() {
                return this.action_.size();
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearControlOrBuilder
            public int getAction(int i) {
                return this.action_.getInt(i);
            }

            public Builder setAction(int i, int i2) {
                ensureActionIsMutable();
                this.action_.setInt(i, i2);
                onChanged();
                return this;
            }

            public Builder addAction(int i) {
                ensureActionIsMutable();
                this.action_.addInt(i);
                onChanged();
                return this;
            }

            public Builder addAllAction(Iterable<? extends Integer> iterable) {
                ensureActionIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.action_);
                onChanged();
                return this;
            }

            public Builder clearAction() {
                this.action_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m362setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m361mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private JettisionGearControl(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.actionMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private JettisionGearControl() {
            this.actionMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.action_ = GeneratedMessageV3.emptyIntList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v24, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private JettisionGearControl(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.moduleID_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                if (!(z & true)) {
                                    boolean z3 = z;
                                    this.action_ = GeneratedMessageV3.newIntList();
                                    z = z3 | true;
                                }
                                this.action_.addInt(codedInputStream.readInt32());
                            } else if (tag == 18) {
                                boolean z4 = z;
                                int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                if (!(z4 & true) && codedInputStream.getBytesUntilLimit() > 0) {
                                    boolean z5 = z;
                                    this.action_ = GeneratedMessageV3.newIntList();
                                    z = z5 | true;
                                }
                                while (codedInputStream.getBytesUntilLimit() > 0) {
                                    this.action_.addInt(codedInputStream.readInt32());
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
                        this.action_.makeImmutable();
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.action_.makeImmutable();
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AccessoriesProxy.internal_static_autel_protocol_JettisionGearControl_descriptor;
        }

        public static JettisionGearControl parseFrom(ByteBuffer byteBuffer) {
            return (JettisionGearControl) PARSER.parseFrom(byteBuffer);
        }

        public static JettisionGearControl parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (JettisionGearControl) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static JettisionGearControl parseFrom(ByteString byteString) {
            return (JettisionGearControl) PARSER.parseFrom(byteString);
        }

        public static JettisionGearControl parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (JettisionGearControl) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static JettisionGearControl parseFrom(byte[] bArr) {
            return (JettisionGearControl) PARSER.parseFrom(bArr);
        }

        public static JettisionGearControl parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (JettisionGearControl) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static JettisionGearControl parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static JettisionGearControl parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static JettisionGearControl parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static JettisionGearControl parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static JettisionGearControl parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static JettisionGearControl parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m341toBuilder();
        }

        public static Builder newBuilder(JettisionGearControl jettisionGearControl) {
            return DEFAULT_INSTANCE.m341toBuilder().mergeFrom(jettisionGearControl);
        }

        public static JettisionGearControl getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<JettisionGearControl> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new JettisionGearControl();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AccessoriesProxy.internal_static_autel_protocol_JettisionGearControl_fieldAccessorTable.ensureFieldAccessorsInitialized(JettisionGearControl.class, Builder.class);
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearControlOrBuilder
        public int getModuleID() {
            return this.moduleID_;
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearControlOrBuilder
        public List<Integer> getActionList() {
            return this.action_;
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearControlOrBuilder
        public int getActionCount() {
            return this.action_.size();
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearControlOrBuilder
        public int getAction(int i) {
            return this.action_.getInt(i);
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
            int i = this.moduleID_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (getActionList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(18);
                codedOutputStream.writeUInt32NoTag(this.actionMemoizedSerializedSize);
            }
            for (int i2 = 0; i2 < this.action_.size(); i2++) {
                codedOutputStream.writeInt32NoTag(this.action_.getInt(i2));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.moduleID_;
            int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) + 0 : 0;
            int iComputeInt32SizeNoTag = 0;
            for (int i3 = 0; i3 < this.action_.size(); i3++) {
                iComputeInt32SizeNoTag = CodedOutputStream.computeInt32SizeNoTag(this.action_.getInt(i3)) + iComputeInt32SizeNoTag;
            }
            int iComputeInt32SizeNoTag2 = iComputeInt32Size + iComputeInt32SizeNoTag;
            if (!getActionList().isEmpty()) {
                iComputeInt32SizeNoTag2 = CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag) + iComputeInt32SizeNoTag2 + 1;
            }
            this.actionMemoizedSerializedSize = iComputeInt32SizeNoTag;
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32SizeNoTag2;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof JettisionGearControl)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            JettisionGearControl jettisionGearControl = (JettisionGearControl) obj;
            return getModuleID() == jettisionGearControl.getModuleID() && getActionList().equals(jettisionGearControl.getActionList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) jettisionGearControl).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int moduleID = getModuleID() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
            if (getActionCount() > 0) {
                moduleID = getActionList().hashCode() + b.a(moduleID, 37, 2, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (moduleID * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m342newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m341toBuilder() {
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
        public Builder m338newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<JettisionGearControl> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public JettisionGearControl m344getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AccessoriesProxy$JettisionGearControlOrBuilder.class */
    public interface JettisionGearControlOrBuilder extends MessageOrBuilder {
        int getModuleID();

        List<Integer> getActionList();

        int getActionCount();

        int getAction(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AccessoriesProxy$JettisionGearStatusNtfy.class */
    public static final class JettisionGearStatusNtfy extends GeneratedMessageV3 implements JettisionGearStatusNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MODULEID_FIELD_NUMBER = 1;
        public static final int VALIDFLAG_FIELD_NUMBER = 2;
        public static final int STATUS_FIELD_NUMBER = 3;
        private static final JettisionGearStatusNtfy DEFAULT_INSTANCE = new JettisionGearStatusNtfy();
        private static final Parser<JettisionGearStatusNtfy> PARSER = new AbstractParser<JettisionGearStatusNtfy>() { // from class: autel.protocol.AccessoriesProxy.JettisionGearStatusNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public JettisionGearStatusNtfy m392parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new JettisionGearStatusNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int moduleID_;
        private Internal.IntList validFlag_;
        private int validFlagMemoizedSerializedSize;
        private Internal.IntList status_;
        private int statusMemoizedSerializedSize;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AccessoriesProxy$JettisionGearStatusNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements JettisionGearStatusNtfyOrBuilder {
            private int bitField0_;
            private int moduleID_;
            private Internal.IntList validFlag_;
            private Internal.IntList status_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AccessoriesProxy.internal_static_autel_protocol_JettisionGearStatusNtfy_descriptor;
            }

            private Builder() {
                this.validFlag_ = GeneratedMessageV3.emptyIntList();
                this.status_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.validFlag_ = GeneratedMessageV3.emptyIntList();
                this.status_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private void ensureValidFlagIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.validFlag_ = GeneratedMessageV3.mutableCopy(this.validFlag_);
                    this.bitField0_ |= 1;
                }
            }

            private void ensureStatusIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.status_ = GeneratedMessageV3.mutableCopy(this.status_);
                    this.bitField0_ |= 2;
                }
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AccessoriesProxy.internal_static_autel_protocol_JettisionGearStatusNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(JettisionGearStatusNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m425clear() {
                super.clear();
                this.moduleID_ = 0;
                this.validFlag_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                this.status_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -3;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AccessoriesProxy.internal_static_autel_protocol_JettisionGearStatusNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public JettisionGearStatusNtfy m427getDefaultInstanceForType() {
                return JettisionGearStatusNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public JettisionGearStatusNtfy m424build() throws UninitializedMessageException {
                JettisionGearStatusNtfy jettisionGearStatusNtfyM423buildPartial = m423buildPartial();
                if (jettisionGearStatusNtfyM423buildPartial.isInitialized()) {
                    return jettisionGearStatusNtfyM423buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(jettisionGearStatusNtfyM423buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public JettisionGearStatusNtfy m423buildPartial() {
                JettisionGearStatusNtfy jettisionGearStatusNtfy = new JettisionGearStatusNtfy(this);
                int i = this.bitField0_;
                jettisionGearStatusNtfy.moduleID_ = this.moduleID_;
                if ((i & 1) != 0) {
                    this.validFlag_.makeImmutable();
                    this.bitField0_ &= -2;
                }
                jettisionGearStatusNtfy.validFlag_ = this.validFlag_;
                if ((this.bitField0_ & 2) != 0) {
                    this.status_.makeImmutable();
                    this.bitField0_ &= -3;
                }
                jettisionGearStatusNtfy.status_ = this.status_;
                onBuilt();
                return jettisionGearStatusNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m430clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m414setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m413clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m412clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m411setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m410addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m419mergeFrom(Message message) {
                if (message instanceof JettisionGearStatusNtfy) {
                    return mergeFrom((JettisionGearStatusNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(JettisionGearStatusNtfy jettisionGearStatusNtfy) {
                if (jettisionGearStatusNtfy == JettisionGearStatusNtfy.getDefaultInstance()) {
                    return this;
                }
                if (jettisionGearStatusNtfy.getModuleID() != 0) {
                    setModuleID(jettisionGearStatusNtfy.getModuleID());
                }
                if (!jettisionGearStatusNtfy.validFlag_.isEmpty()) {
                    if (this.validFlag_.isEmpty()) {
                        this.validFlag_ = jettisionGearStatusNtfy.validFlag_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureValidFlagIsMutable();
                        this.validFlag_.addAll(jettisionGearStatusNtfy.validFlag_);
                    }
                    onChanged();
                }
                if (!jettisionGearStatusNtfy.status_.isEmpty()) {
                    if (this.status_.isEmpty()) {
                        this.status_ = jettisionGearStatusNtfy.status_;
                        this.bitField0_ &= -3;
                    } else {
                        ensureStatusIsMutable();
                        this.status_.addAll(jettisionGearStatusNtfy.status_);
                    }
                    onChanged();
                }
                m408mergeUnknownFields(((GeneratedMessageV3) jettisionGearStatusNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m428mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                JettisionGearStatusNtfy jettisionGearStatusNtfy = null;
                try {
                    try {
                        jettisionGearStatusNtfy = (JettisionGearStatusNtfy) JettisionGearStatusNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw jettisionGearStatusNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((JettisionGearStatusNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
            public int getModuleID() {
                return this.moduleID_;
            }

            public Builder setModuleID(int i) {
                this.moduleID_ = i;
                onChanged();
                return this;
            }

            public Builder clearModuleID() {
                this.moduleID_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
            public List<Integer> getValidFlagList() {
                return (this.bitField0_ & 1) != 0 ? Collections.unmodifiableList(this.validFlag_) : this.validFlag_;
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
            public int getValidFlagCount() {
                return this.validFlag_.size();
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
            public int getValidFlag(int i) {
                return this.validFlag_.getInt(i);
            }

            public Builder setValidFlag(int i, int i2) {
                ensureValidFlagIsMutable();
                this.validFlag_.setInt(i, i2);
                onChanged();
                return this;
            }

            public Builder addValidFlag(int i) {
                ensureValidFlagIsMutable();
                this.validFlag_.addInt(i);
                onChanged();
                return this;
            }

            public Builder addAllValidFlag(Iterable<? extends Integer> iterable) {
                ensureValidFlagIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.validFlag_);
                onChanged();
                return this;
            }

            public Builder clearValidFlag() {
                this.validFlag_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
            public List<Integer> getStatusList() {
                return (this.bitField0_ & 2) != 0 ? Collections.unmodifiableList(this.status_) : this.status_;
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
            public int getStatusCount() {
                return this.status_.size();
            }

            @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
            public int getStatus(int i) {
                return this.status_.getInt(i);
            }

            public Builder setStatus(int i, int i2) {
                ensureStatusIsMutable();
                this.status_.setInt(i, i2);
                onChanged();
                return this;
            }

            public Builder addStatus(int i) {
                ensureStatusIsMutable();
                this.status_.addInt(i);
                onChanged();
                return this;
            }

            public Builder addAllStatus(Iterable<? extends Integer> iterable) {
                ensureStatusIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.status_);
                onChanged();
                return this;
            }

            public Builder clearStatus() {
                this.status_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m409setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m408mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private JettisionGearStatusNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.validFlagMemoizedSerializedSize = -1;
            this.statusMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private JettisionGearStatusNtfy() {
            this.validFlagMemoizedSerializedSize = -1;
            this.statusMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.validFlag_ = GeneratedMessageV3.emptyIntList();
            this.status_ = GeneratedMessageV3.emptyIntList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v32, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private JettisionGearStatusNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            Internal.IntList intList;
            int int32;
            int iPushLimit;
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
                            if (tag != 8) {
                                if (tag != 16) {
                                    if (tag == 18) {
                                        boolean z3 = z;
                                        iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                        z = z;
                                        if (!(z3 & true)) {
                                            z = z;
                                            if (codedInputStream.getBytesUntilLimit() > 0) {
                                                boolean z4 = z;
                                                this.validFlag_ = GeneratedMessageV3.newIntList();
                                                z = z4 | true;
                                            }
                                        }
                                        while (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.validFlag_.addInt(codedInputStream.readInt32());
                                        }
                                    } else if (tag == 24) {
                                        int i = (z ? 1 : 0) & 2;
                                        boolean z5 = z;
                                        if (i == 0) {
                                            boolean z6 = z;
                                            this.status_ = GeneratedMessageV3.newIntList();
                                            z5 = ((z6 ? 1 : 0) | 2) == true ? 1 : 0;
                                        }
                                        intList = this.status_;
                                        int32 = codedInputStream.readInt32();
                                        z = z5;
                                    } else if (tag == 26) {
                                        boolean z7 = z;
                                        iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                        z = z;
                                        if (((z7 ? 1 : 0) & 2) == 0) {
                                            z = z;
                                            if (codedInputStream.getBytesUntilLimit() > 0) {
                                                boolean z8 = z;
                                                this.status_ = GeneratedMessageV3.newIntList();
                                                z = ((z8 ? 1 : 0) | 2) == true ? 1 : 0;
                                            }
                                        }
                                        while (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.status_.addInt(codedInputStream.readInt32());
                                        }
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                    }
                                    codedInputStream.popLimit(iPushLimit);
                                } else {
                                    boolean z9 = z & true;
                                    boolean z10 = z;
                                    if (!z9) {
                                        boolean z11 = z;
                                        this.validFlag_ = GeneratedMessageV3.newIntList();
                                        z10 = z11 | true;
                                    }
                                    intList = this.validFlag_;
                                    int32 = codedInputStream.readInt32();
                                    z = z10;
                                }
                                intList.addInt(int32);
                            } else {
                                this.moduleID_ = codedInputStream.readInt32();
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw tag.setUnfinishedMessage(e);
                    } catch (UninitializedMessageException unused) {
                        throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z & true) {
                        this.validFlag_.makeImmutable();
                    }
                    if (((z ? 1 : 0) & 2) != 0) {
                        this.status_.makeImmutable();
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.validFlag_.makeImmutable();
            }
            if (((z ? 1 : 0) & 2) != 0) {
                this.status_.makeImmutable();
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AccessoriesProxy.internal_static_autel_protocol_JettisionGearStatusNtfy_descriptor;
        }

        public static JettisionGearStatusNtfy parseFrom(ByteBuffer byteBuffer) {
            return (JettisionGearStatusNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static JettisionGearStatusNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (JettisionGearStatusNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static JettisionGearStatusNtfy parseFrom(ByteString byteString) {
            return (JettisionGearStatusNtfy) PARSER.parseFrom(byteString);
        }

        public static JettisionGearStatusNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (JettisionGearStatusNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static JettisionGearStatusNtfy parseFrom(byte[] bArr) {
            return (JettisionGearStatusNtfy) PARSER.parseFrom(bArr);
        }

        public static JettisionGearStatusNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (JettisionGearStatusNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static JettisionGearStatusNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static JettisionGearStatusNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static JettisionGearStatusNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static JettisionGearStatusNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static JettisionGearStatusNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static JettisionGearStatusNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m388toBuilder();
        }

        public static Builder newBuilder(JettisionGearStatusNtfy jettisionGearStatusNtfy) {
            return DEFAULT_INSTANCE.m388toBuilder().mergeFrom(jettisionGearStatusNtfy);
        }

        public static JettisionGearStatusNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<JettisionGearStatusNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new JettisionGearStatusNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AccessoriesProxy.internal_static_autel_protocol_JettisionGearStatusNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(JettisionGearStatusNtfy.class, Builder.class);
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
        public int getModuleID() {
            return this.moduleID_;
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
        public List<Integer> getValidFlagList() {
            return this.validFlag_;
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
        public int getValidFlagCount() {
            return this.validFlag_.size();
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
        public int getValidFlag(int i) {
            return this.validFlag_.getInt(i);
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
        public List<Integer> getStatusList() {
            return this.status_;
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
        public int getStatusCount() {
            return this.status_.size();
        }

        @Override // autel.protocol.AccessoriesProxy.JettisionGearStatusNtfyOrBuilder
        public int getStatus(int i) {
            return this.status_.getInt(i);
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
            int i = this.moduleID_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (getValidFlagList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(18);
                codedOutputStream.writeUInt32NoTag(this.validFlagMemoizedSerializedSize);
            }
            for (int i2 = 0; i2 < this.validFlag_.size(); i2++) {
                codedOutputStream.writeInt32NoTag(this.validFlag_.getInt(i2));
            }
            if (getStatusList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(26);
                codedOutputStream.writeUInt32NoTag(this.statusMemoizedSerializedSize);
            }
            for (int i3 = 0; i3 < this.status_.size(); i3++) {
                codedOutputStream.writeInt32NoTag(this.status_.getInt(i3));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.moduleID_;
            int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) + 0 : 0;
            int iComputeInt32SizeNoTag = 0;
            for (int i3 = 0; i3 < this.validFlag_.size(); i3++) {
                iComputeInt32SizeNoTag = CodedOutputStream.computeInt32SizeNoTag(this.validFlag_.getInt(i3)) + iComputeInt32SizeNoTag;
            }
            int iComputeInt32SizeNoTag2 = iComputeInt32Size + iComputeInt32SizeNoTag;
            if (!getValidFlagList().isEmpty()) {
                iComputeInt32SizeNoTag2 = CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag) + iComputeInt32SizeNoTag2 + 1;
            }
            this.validFlagMemoizedSerializedSize = iComputeInt32SizeNoTag;
            int iComputeInt32SizeNoTag3 = 0;
            for (int i4 = 0; i4 < this.status_.size(); i4++) {
                iComputeInt32SizeNoTag3 = CodedOutputStream.computeInt32SizeNoTag(this.status_.getInt(i4)) + iComputeInt32SizeNoTag3;
            }
            int iComputeInt32SizeNoTag4 = iComputeInt32SizeNoTag2 + iComputeInt32SizeNoTag3;
            if (!getStatusList().isEmpty()) {
                iComputeInt32SizeNoTag4 = CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag3) + iComputeInt32SizeNoTag4 + 1;
            }
            this.statusMemoizedSerializedSize = iComputeInt32SizeNoTag3;
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32SizeNoTag4;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof JettisionGearStatusNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            JettisionGearStatusNtfy jettisionGearStatusNtfy = (JettisionGearStatusNtfy) obj;
            return getModuleID() == jettisionGearStatusNtfy.getModuleID() && getValidFlagList().equals(jettisionGearStatusNtfy.getValidFlagList()) && getStatusList().equals(jettisionGearStatusNtfy.getStatusList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) jettisionGearStatusNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int moduleID = getModuleID() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
            if (getValidFlagCount() > 0) {
                moduleID = getValidFlagList().hashCode() + b.a(moduleID, 37, 2, 53);
            }
            if (getStatusCount() > 0) {
                moduleID = getStatusList().hashCode() + b.a(moduleID, 37, 3, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (moduleID * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m389newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m388toBuilder() {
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
        public Builder m385newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<JettisionGearStatusNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public JettisionGearStatusNtfy m391getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AccessoriesProxy$JettisionGearStatusNtfyOrBuilder.class */
    public interface JettisionGearStatusNtfyOrBuilder extends MessageOrBuilder {
        int getModuleID();

        List<Integer> getValidFlagList();

        int getValidFlagCount();

        int getValidFlag(int i);

        List<Integer> getStatusList();

        int getStatusCount();

        int getStatus(int i);
    }

    private AccessoriesProxy() {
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
        internal_static_autel_protocol_JettisionGearControl_descriptor = descriptor2;
        internal_static_autel_protocol_JettisionGearControl_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ModuleID", "Action"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_JettisionGearStatusNtfy_descriptor = descriptor3;
        internal_static_autel_protocol_JettisionGearStatusNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"ModuleID", "ValidFlag", "Status"});
    }
}
