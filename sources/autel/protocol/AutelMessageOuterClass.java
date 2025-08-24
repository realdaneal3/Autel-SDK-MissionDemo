package autel.protocol;

import autel.protocol.CommonHeadOuterClass;
import com.autel.base.proguard.b;
import com.autel.base.proguard.i;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.Any;
import com.google.protobuf.AnyOrBuilder;
import com.google.protobuf.AnyProto;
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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/AutelMessageOuterClass.class */
public final class AutelMessageOuterClass {
    private static final Descriptors.Descriptor internal_static_autel_protocol_AutelMessage_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_AutelMessage_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RspMessage_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RspMessage_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0012AutelMessage.proto\u0012\u000eautel.protocol\u001a\u0010CommonHead.proto\u001a\u0019google/protobuf/any.proto\"a\n\fAutelMessage\u0012-\n\thead_data\u0018\u0001 \u0001(\u000b2\u001a.autel.protocol.CommonHead\u0012\"\n\u0004data\u0018\u0002 \u0001(\u000b2\u0014.google.protobuf.Any\"²\u0001\n\nRspMessage\u0012/\n\u000bstatus_code\u0018\u0001 \u0001(\u000e2\u001a.autel.protocol.StatusCode\u0012\u0011\n\tmodule_id\u0018\u0002 \u0001(\u0005\u0012\u0012\n\nfeature_id\u0018\u0003 \u0001(\u0005\u0012\u0013\n\u000bresult_code\u0018\u0004 \u0001(\u0005\u0012\"\n\u0004data\u0018\u0005 \u0001(\u000b2\u0014.google.protobuf.Any\u0012\u0013\n\u000bdescription\u0018\u0006 \u0001(\t*Ô\u0001\n\nStatusCode\u0012\u000b\n\u0007UNKNOWN\u0010��\u0012\u000b\n\u0007SUCCESS\u0010\u0001\u0012\t\n\u0005ERROR\u0010\u0002\u0012\u000b\n\u0007TIMEOUT\u0010\u0003\u0012\u001c\n\u0018ROS_INTERFACE_CALL_ERROR\u0010\u0004\u0012\u001a\n\u0016GATEWAY_UNREALIZED_MSG\u0010\u0005\u0012\u001a\n\u0016GATEWAY_REPORT_TIMEOUT\u0010\u0006\u0012\u0014\n\u0010UNREGISTERED_MSG\u0010\u0007\u0012\u000f\n\u000bUNLEGAL_MSG\u0010\b\u0012\u0017\n\u0013DATA_LENGTH_UNLEGAL\u0010\tb\u0006proto3"}, new Descriptors.FileDescriptor[]{CommonHeadOuterClass.getDescriptor(), AnyProto.getDescriptor()});

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AutelMessageOuterClass$AutelMessage.class */
    public static final class AutelMessage extends GeneratedMessageV3 implements AutelMessageOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int HEAD_DATA_FIELD_NUMBER = 1;
        public static final int DATA_FIELD_NUMBER = 2;
        private static final AutelMessage DEFAULT_INSTANCE = new AutelMessage();
        private static final Parser<AutelMessage> PARSER = new AbstractParser<AutelMessage>() { // from class: autel.protocol.AutelMessageOuterClass.AutelMessage.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public AutelMessage m778parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new AutelMessage(codedInputStream, extensionRegistryLite);
            }
        };
        private CommonHeadOuterClass.CommonHead headData_;
        private Any data_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AutelMessageOuterClass$AutelMessage$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AutelMessageOrBuilder {
            private CommonHeadOuterClass.CommonHead headData_;
            private SingleFieldBuilderV3<CommonHeadOuterClass.CommonHead, CommonHeadOuterClass.CommonHead.Builder, CommonHeadOuterClass.CommonHeadOrBuilder> headDataBuilder_;
            private Any data_;
            private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> dataBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AutelMessageOuterClass.internal_static_autel_protocol_AutelMessage_descriptor;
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

            private SingleFieldBuilderV3<CommonHeadOuterClass.CommonHead, CommonHeadOuterClass.CommonHead.Builder, CommonHeadOuterClass.CommonHeadOrBuilder> getHeadDataFieldBuilder() {
                if (this.headDataBuilder_ == null) {
                    this.headDataBuilder_ = new SingleFieldBuilderV3<>(getHeadData(), getParentForChildren(), isClean());
                    this.headData_ = null;
                }
                return this.headDataBuilder_;
            }

            private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> getDataFieldBuilder() {
                if (this.dataBuilder_ == null) {
                    this.dataBuilder_ = new SingleFieldBuilderV3<>(getData(), getParentForChildren(), isClean());
                    this.data_ = null;
                }
                return this.dataBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AutelMessageOuterClass.internal_static_autel_protocol_AutelMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(AutelMessage.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m811clear() {
                super.clear();
                if (this.headDataBuilder_ == null) {
                    this.headData_ = null;
                } else {
                    this.headData_ = null;
                    this.headDataBuilder_ = null;
                }
                if (this.dataBuilder_ == null) {
                    this.data_ = null;
                } else {
                    this.data_ = null;
                    this.dataBuilder_ = null;
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AutelMessageOuterClass.internal_static_autel_protocol_AutelMessage_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AutelMessage m813getDefaultInstanceForType() {
                return AutelMessage.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AutelMessage m810build() throws UninitializedMessageException {
                AutelMessage autelMessageM809buildPartial = m809buildPartial();
                if (autelMessageM809buildPartial.isInitialized()) {
                    return autelMessageM809buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(autelMessageM809buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AutelMessage m809buildPartial() {
                AutelMessage autelMessage = new AutelMessage(this);
                SingleFieldBuilderV3<CommonHeadOuterClass.CommonHead, CommonHeadOuterClass.CommonHead.Builder, CommonHeadOuterClass.CommonHeadOrBuilder> singleFieldBuilderV3 = this.headDataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    autelMessage.headData_ = this.headData_;
                } else {
                    autelMessage.headData_ = singleFieldBuilderV3.build();
                }
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV32 = this.dataBuilder_;
                if (singleFieldBuilderV32 == null) {
                    autelMessage.data_ = this.data_;
                } else {
                    autelMessage.data_ = singleFieldBuilderV32.build();
                }
                onBuilt();
                return autelMessage;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m816clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m800setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m799clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m798clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m797setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m796addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m805mergeFrom(Message message) {
                if (message instanceof AutelMessage) {
                    return mergeFrom((AutelMessage) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AutelMessage autelMessage) {
                if (autelMessage == AutelMessage.getDefaultInstance()) {
                    return this;
                }
                if (autelMessage.hasHeadData()) {
                    mergeHeadData(autelMessage.getHeadData());
                }
                if (autelMessage.hasData()) {
                    mergeData(autelMessage.getData());
                }
                m794mergeUnknownFields(((GeneratedMessageV3) autelMessage).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m814mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                AutelMessage autelMessage = null;
                try {
                    try {
                        autelMessage = (AutelMessage) AutelMessage.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw autelMessage.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((AutelMessage) null);
                    }
                }
            }

            @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
            public boolean hasHeadData() {
                return (this.headDataBuilder_ == null && this.headData_ == null) ? false : true;
            }

            @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
            public CommonHeadOuterClass.CommonHead getHeadData() {
                SingleFieldBuilderV3<CommonHeadOuterClass.CommonHead, CommonHeadOuterClass.CommonHead.Builder, CommonHeadOuterClass.CommonHeadOrBuilder> singleFieldBuilderV3 = this.headDataBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                CommonHeadOuterClass.CommonHead commonHead = this.headData_;
                CommonHeadOuterClass.CommonHead defaultInstance = commonHead;
                if (commonHead == null) {
                    defaultInstance = CommonHeadOuterClass.CommonHead.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setHeadData(CommonHeadOuterClass.CommonHead commonHead) {
                SingleFieldBuilderV3<CommonHeadOuterClass.CommonHead, CommonHeadOuterClass.CommonHead.Builder, CommonHeadOuterClass.CommonHeadOrBuilder> singleFieldBuilderV3 = this.headDataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    commonHead.getClass();
                    this.headData_ = commonHead;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(commonHead);
                }
                return this;
            }

            public Builder setHeadData(CommonHeadOuterClass.CommonHead.Builder builder) {
                SingleFieldBuilderV3<CommonHeadOuterClass.CommonHead, CommonHeadOuterClass.CommonHead.Builder, CommonHeadOuterClass.CommonHeadOrBuilder> singleFieldBuilderV3 = this.headDataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.headData_ = builder.m3636build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m3636build());
                }
                return this;
            }

            public Builder mergeHeadData(CommonHeadOuterClass.CommonHead commonHead) {
                SingleFieldBuilderV3<CommonHeadOuterClass.CommonHead, CommonHeadOuterClass.CommonHead.Builder, CommonHeadOuterClass.CommonHeadOrBuilder> singleFieldBuilderV3 = this.headDataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    CommonHeadOuterClass.CommonHead commonHead2 = this.headData_;
                    if (commonHead2 != null) {
                        this.headData_ = CommonHeadOuterClass.CommonHead.newBuilder(commonHead2).mergeFrom(commonHead).m3635buildPartial();
                    } else {
                        this.headData_ = commonHead;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(commonHead);
                }
                return this;
            }

            public Builder clearHeadData() {
                if (this.headDataBuilder_ == null) {
                    this.headData_ = null;
                    onChanged();
                } else {
                    this.headData_ = null;
                    this.headDataBuilder_ = null;
                }
                return this;
            }

            public CommonHeadOuterClass.CommonHead.Builder getHeadDataBuilder() {
                onChanged();
                return getHeadDataFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
            public CommonHeadOuterClass.CommonHeadOrBuilder getHeadDataOrBuilder() {
                SingleFieldBuilderV3<CommonHeadOuterClass.CommonHead, CommonHeadOuterClass.CommonHead.Builder, CommonHeadOuterClass.CommonHeadOrBuilder> singleFieldBuilderV3 = this.headDataBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (CommonHeadOuterClass.CommonHeadOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                CommonHeadOuterClass.CommonHead commonHead = this.headData_;
                CommonHeadOuterClass.CommonHead defaultInstance = commonHead;
                if (commonHead == null) {
                    defaultInstance = CommonHeadOuterClass.CommonHead.getDefaultInstance();
                }
                return defaultInstance;
            }

            @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
            public boolean hasData() {
                return (this.dataBuilder_ == null && this.data_ == null) ? false : true;
            }

            @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
            public Any getData() {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                Any any = this.data_;
                Any defaultInstance = any;
                if (any == null) {
                    defaultInstance = Any.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setData(Any any) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    any.getClass();
                    this.data_ = any;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(any);
                }
                return this;
            }

            public Builder setData(Any.Builder builder) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.data_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                return this;
            }

            public Builder mergeData(Any any) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Any any2 = this.data_;
                    if (any2 != null) {
                        this.data_ = Any.newBuilder(any2).mergeFrom(any).buildPartial();
                    } else {
                        this.data_ = any;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(any);
                }
                return this;
            }

            public Builder clearData() {
                if (this.dataBuilder_ == null) {
                    this.data_ = null;
                    onChanged();
                } else {
                    this.data_ = null;
                    this.dataBuilder_ = null;
                }
                return this;
            }

            public Any.Builder getDataBuilder() {
                onChanged();
                return getDataFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
            public AnyOrBuilder getDataOrBuilder() {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessageOrBuilder();
                }
                Any any = this.data_;
                Any defaultInstance = any;
                if (any == null) {
                    defaultInstance = Any.getDefaultInstance();
                }
                return defaultInstance;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m795setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m794mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private AutelMessage(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private AutelMessage() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private AutelMessage(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                CommonHeadOuterClass.CommonHead.Builder builderM3600toBuilder = null;
                                CommonHeadOuterClass.CommonHead commonHead = this.headData_;
                                builderM3600toBuilder = commonHead != null ? commonHead.m3600toBuilder() : builderM3600toBuilder;
                                CommonHeadOuterClass.CommonHead.Builder builder = builderM3600toBuilder;
                                CommonHeadOuterClass.CommonHead commonHead2 = (CommonHeadOuterClass.CommonHead) codedInputStream.readMessage(CommonHeadOuterClass.CommonHead.parser(), extensionRegistryLite);
                                this.headData_ = commonHead2;
                                if (builder != null) {
                                    CommonHeadOuterClass.CommonHead.Builder builder2 = builderM3600toBuilder;
                                    builder2.mergeFrom(commonHead2);
                                    this.headData_ = builder2.m3635buildPartial();
                                }
                            } else if (tag == 18) {
                                Any.Builder builder3 = null;
                                Any any = this.data_;
                                builder3 = any != null ? any.toBuilder() : builder3;
                                Any.Builder builder4 = builder3;
                                Any message = codedInputStream.readMessage(Any.parser(), extensionRegistryLite);
                                this.data_ = message;
                                if (builder4 != null) {
                                    Any.Builder builder5 = builder3;
                                    builder5.mergeFrom(message);
                                    this.data_ = builder5.buildPartial();
                                }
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
            return AutelMessageOuterClass.internal_static_autel_protocol_AutelMessage_descriptor;
        }

        public static AutelMessage parseFrom(ByteBuffer byteBuffer) {
            return (AutelMessage) PARSER.parseFrom(byteBuffer);
        }

        public static AutelMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (AutelMessage) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AutelMessage parseFrom(ByteString byteString) {
            return (AutelMessage) PARSER.parseFrom(byteString);
        }

        public static AutelMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (AutelMessage) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AutelMessage parseFrom(byte[] bArr) {
            return (AutelMessage) PARSER.parseFrom(bArr);
        }

        public static AutelMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (AutelMessage) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AutelMessage parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AutelMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AutelMessage parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AutelMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AutelMessage parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AutelMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m774toBuilder();
        }

        public static Builder newBuilder(AutelMessage autelMessage) {
            return DEFAULT_INSTANCE.m774toBuilder().mergeFrom(autelMessage);
        }

        public static AutelMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AutelMessage> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AutelMessage();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AutelMessageOuterClass.internal_static_autel_protocol_AutelMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(AutelMessage.class, Builder.class);
        }

        @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
        public boolean hasHeadData() {
            return this.headData_ != null;
        }

        @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
        public CommonHeadOuterClass.CommonHead getHeadData() {
            CommonHeadOuterClass.CommonHead commonHead = this.headData_;
            CommonHeadOuterClass.CommonHead defaultInstance = commonHead;
            if (commonHead == null) {
                defaultInstance = CommonHeadOuterClass.CommonHead.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
        public CommonHeadOuterClass.CommonHeadOrBuilder getHeadDataOrBuilder() {
            return getHeadData();
        }

        @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
        public boolean hasData() {
            return this.data_ != null;
        }

        @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
        public Any getData() {
            Any any = this.data_;
            Any defaultInstance = any;
            if (any == null) {
                defaultInstance = Any.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.AutelMessageOuterClass.AutelMessageOrBuilder
        public AnyOrBuilder getDataOrBuilder() {
            return getData();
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
            if (this.headData_ != null) {
                codedOutputStream.writeMessage(1, getHeadData());
            }
            if (this.data_ != null) {
                codedOutputStream.writeMessage(2, getData());
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            if (this.headData_ != null) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(1, getHeadData()) + 0;
            }
            if (this.data_ != null) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(2, getData()) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AutelMessage)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            AutelMessage autelMessage = (AutelMessage) obj;
            if (hasHeadData() != autelMessage.hasHeadData()) {
                return false;
            }
            if ((!hasHeadData() || getHeadData().equals(autelMessage.getHeadData())) && hasData() == autelMessage.hasData()) {
                return (!hasData() || getData().equals(autelMessage.getData())) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) autelMessage).unknownFields);
            }
            return false;
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasHeadData()) {
                iHashCode = getHeadData().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            if (hasData()) {
                iHashCode = getData().hashCode() + b.a(iHashCode, 37, 2, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m775newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m774toBuilder() {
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
        public Builder m771newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<AutelMessage> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public AutelMessage m777getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AutelMessageOuterClass$AutelMessageOrBuilder.class */
    public interface AutelMessageOrBuilder extends MessageOrBuilder {
        boolean hasHeadData();

        CommonHeadOuterClass.CommonHead getHeadData();

        CommonHeadOuterClass.CommonHeadOrBuilder getHeadDataOrBuilder();

        boolean hasData();

        Any getData();

        AnyOrBuilder getDataOrBuilder();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AutelMessageOuterClass$RspMessage.class */
    public static final class RspMessage extends GeneratedMessageV3 implements RspMessageOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int STATUS_CODE_FIELD_NUMBER = 1;
        public static final int MODULE_ID_FIELD_NUMBER = 2;
        public static final int FEATURE_ID_FIELD_NUMBER = 3;
        public static final int RESULT_CODE_FIELD_NUMBER = 4;
        public static final int DATA_FIELD_NUMBER = 5;
        public static final int DESCRIPTION_FIELD_NUMBER = 6;
        private static final RspMessage DEFAULT_INSTANCE = new RspMessage();
        private static final Parser<RspMessage> PARSER = new AbstractParser<RspMessage>() { // from class: autel.protocol.AutelMessageOuterClass.RspMessage.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RspMessage m825parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RspMessage(codedInputStream, extensionRegistryLite);
            }
        };
        private int statusCode_;
        private int moduleId_;
        private int featureId_;
        private int resultCode_;
        private Any data_;
        private volatile Object description_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AutelMessageOuterClass$RspMessage$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RspMessageOrBuilder {
            private int statusCode_;
            private int moduleId_;
            private int featureId_;
            private int resultCode_;
            private Any data_;
            private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> dataBuilder_;
            private Object description_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AutelMessageOuterClass.internal_static_autel_protocol_RspMessage_descriptor;
            }

            private Builder() {
                this.statusCode_ = 0;
                this.description_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.statusCode_ = 0;
                this.description_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> getDataFieldBuilder() {
                if (this.dataBuilder_ == null) {
                    this.dataBuilder_ = new SingleFieldBuilderV3<>(getData(), getParentForChildren(), isClean());
                    this.data_ = null;
                }
                return this.dataBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AutelMessageOuterClass.internal_static_autel_protocol_RspMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RspMessage.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m858clear() {
                super.clear();
                this.statusCode_ = 0;
                this.moduleId_ = 0;
                this.featureId_ = 0;
                this.resultCode_ = 0;
                if (this.dataBuilder_ == null) {
                    this.data_ = null;
                } else {
                    this.data_ = null;
                    this.dataBuilder_ = null;
                }
                this.description_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AutelMessageOuterClass.internal_static_autel_protocol_RspMessage_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RspMessage m860getDefaultInstanceForType() {
                return RspMessage.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RspMessage m857build() throws UninitializedMessageException {
                RspMessage rspMessageM856buildPartial = m856buildPartial();
                if (rspMessageM856buildPartial.isInitialized()) {
                    return rspMessageM856buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rspMessageM856buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RspMessage m856buildPartial() {
                RspMessage rspMessage = new RspMessage(this);
                rspMessage.statusCode_ = this.statusCode_;
                rspMessage.moduleId_ = this.moduleId_;
                rspMessage.featureId_ = this.featureId_;
                rspMessage.resultCode_ = this.resultCode_;
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    rspMessage.data_ = this.data_;
                } else {
                    rspMessage.data_ = singleFieldBuilderV3.build();
                }
                rspMessage.description_ = this.description_;
                onBuilt();
                return rspMessage;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m863clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m847setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m846clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m845clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m844setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m843addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m852mergeFrom(Message message) {
                if (message instanceof RspMessage) {
                    return mergeFrom((RspMessage) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RspMessage rspMessage) {
                if (rspMessage == RspMessage.getDefaultInstance()) {
                    return this;
                }
                if (rspMessage.statusCode_ != 0) {
                    setStatusCodeValue(rspMessage.getStatusCodeValue());
                }
                if (rspMessage.getModuleId() != 0) {
                    setModuleId(rspMessage.getModuleId());
                }
                if (rspMessage.getFeatureId() != 0) {
                    setFeatureId(rspMessage.getFeatureId());
                }
                if (rspMessage.getResultCode() != 0) {
                    setResultCode(rspMessage.getResultCode());
                }
                if (rspMessage.hasData()) {
                    mergeData(rspMessage.getData());
                }
                if (!rspMessage.getDescription().isEmpty()) {
                    this.description_ = rspMessage.description_;
                    onChanged();
                }
                m841mergeUnknownFields(((GeneratedMessageV3) rspMessage).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m861mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RspMessage rspMessage = null;
                try {
                    try {
                        rspMessage = (RspMessage) RspMessage.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rspMessage.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RspMessage) null);
                    }
                }
            }

            @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
            public int getStatusCodeValue() {
                return this.statusCode_;
            }

            public Builder setStatusCodeValue(int i) {
                this.statusCode_ = i;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
            public StatusCode getStatusCode() {
                StatusCode statusCodeValueOf = StatusCode.valueOf(this.statusCode_);
                StatusCode statusCode = statusCodeValueOf;
                if (statusCodeValueOf == null) {
                    statusCode = StatusCode.UNRECOGNIZED;
                }
                return statusCode;
            }

            public Builder setStatusCode(StatusCode statusCode) {
                statusCode.getClass();
                this.statusCode_ = statusCode.getNumber();
                onChanged();
                return this;
            }

            public Builder clearStatusCode() {
                this.statusCode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
            public int getModuleId() {
                return this.moduleId_;
            }

            public Builder setModuleId(int i) {
                this.moduleId_ = i;
                onChanged();
                return this;
            }

            public Builder clearModuleId() {
                this.moduleId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
            public int getFeatureId() {
                return this.featureId_;
            }

            public Builder setFeatureId(int i) {
                this.featureId_ = i;
                onChanged();
                return this;
            }

            public Builder clearFeatureId() {
                this.featureId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
            public int getResultCode() {
                return this.resultCode_;
            }

            public Builder setResultCode(int i) {
                this.resultCode_ = i;
                onChanged();
                return this;
            }

            public Builder clearResultCode() {
                this.resultCode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
            public boolean hasData() {
                return (this.dataBuilder_ == null && this.data_ == null) ? false : true;
            }

            @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
            public Any getData() {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                Any any = this.data_;
                Any defaultInstance = any;
                if (any == null) {
                    defaultInstance = Any.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setData(Any any) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    any.getClass();
                    this.data_ = any;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(any);
                }
                return this;
            }

            public Builder setData(Any.Builder builder) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.data_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                return this;
            }

            public Builder mergeData(Any any) {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Any any2 = this.data_;
                    if (any2 != null) {
                        this.data_ = Any.newBuilder(any2).mergeFrom(any).buildPartial();
                    } else {
                        this.data_ = any;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(any);
                }
                return this;
            }

            public Builder clearData() {
                if (this.dataBuilder_ == null) {
                    this.data_ = null;
                    onChanged();
                } else {
                    this.data_ = null;
                    this.dataBuilder_ = null;
                }
                return this;
            }

            public Any.Builder getDataBuilder() {
                onChanged();
                return getDataFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
            public AnyOrBuilder getDataOrBuilder() {
                SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> singleFieldBuilderV3 = this.dataBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessageOrBuilder();
                }
                Any any = this.data_;
                Any defaultInstance = any;
                if (any == null) {
                    defaultInstance = Any.getDefaultInstance();
                }
                return defaultInstance;
            }

            @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
            public String getDescription() {
                Object obj = this.description_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.description_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
            public ByteString getDescriptionBytes() {
                Object obj = this.description_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.description_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDescription(String str) {
                str.getClass();
                this.description_ = str;
                onChanged();
                return this;
            }

            public Builder clearDescription() {
                this.description_ = RspMessage.getDefaultInstance().getDescription();
                onChanged();
                return this;
            }

            public Builder setDescriptionBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.description_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m842setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m841mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RspMessage(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RspMessage() {
            this.memoizedIsInitialized = (byte) -1;
            this.statusCode_ = 0;
            this.description_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private RspMessage(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                if (tag != 0) {
                                    if (tag == 8) {
                                        this.statusCode_ = codedInputStream.readEnum();
                                    } else if (tag == 16) {
                                        this.moduleId_ = codedInputStream.readInt32();
                                    } else if (tag == 24) {
                                        this.featureId_ = codedInputStream.readInt32();
                                    } else if (tag == 32) {
                                        this.resultCode_ = codedInputStream.readInt32();
                                    } else if (tag == 42) {
                                        Any.Builder builder = null;
                                        Any any = this.data_;
                                        builder = any != null ? any.toBuilder() : builder;
                                        Any.Builder builder2 = builder;
                                        Any message = codedInputStream.readMessage(Any.parser(), extensionRegistryLite);
                                        this.data_ = message;
                                        if (builder2 != null) {
                                            Any.Builder builder3 = builder;
                                            builder3.mergeFrom(message);
                                            this.data_ = builder3.buildPartial();
                                        }
                                    } else if (tag == 50) {
                                        this.description_ = codedInputStream.readStringRequireUtf8();
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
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
            return AutelMessageOuterClass.internal_static_autel_protocol_RspMessage_descriptor;
        }

        public static RspMessage parseFrom(ByteBuffer byteBuffer) {
            return (RspMessage) PARSER.parseFrom(byteBuffer);
        }

        public static RspMessage parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RspMessage) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RspMessage parseFrom(ByteString byteString) {
            return (RspMessage) PARSER.parseFrom(byteString);
        }

        public static RspMessage parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RspMessage) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RspMessage parseFrom(byte[] bArr) {
            return (RspMessage) PARSER.parseFrom(bArr);
        }

        public static RspMessage parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RspMessage) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RspMessage parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RspMessage parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RspMessage parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RspMessage parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RspMessage parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RspMessage parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m821toBuilder();
        }

        public static Builder newBuilder(RspMessage rspMessage) {
            return DEFAULT_INSTANCE.m821toBuilder().mergeFrom(rspMessage);
        }

        public static RspMessage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RspMessage> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RspMessage();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AutelMessageOuterClass.internal_static_autel_protocol_RspMessage_fieldAccessorTable.ensureFieldAccessorsInitialized(RspMessage.class, Builder.class);
        }

        @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
        public int getStatusCodeValue() {
            return this.statusCode_;
        }

        @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
        public StatusCode getStatusCode() {
            StatusCode statusCodeValueOf = StatusCode.valueOf(this.statusCode_);
            StatusCode statusCode = statusCodeValueOf;
            if (statusCodeValueOf == null) {
                statusCode = StatusCode.UNRECOGNIZED;
            }
            return statusCode;
        }

        @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
        public int getModuleId() {
            return this.moduleId_;
        }

        @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
        public int getFeatureId() {
            return this.featureId_;
        }

        @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
        public int getResultCode() {
            return this.resultCode_;
        }

        @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
        public boolean hasData() {
            return this.data_ != null;
        }

        @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
        public Any getData() {
            Any any = this.data_;
            Any defaultInstance = any;
            if (any == null) {
                defaultInstance = Any.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
        public AnyOrBuilder getDataOrBuilder() {
            return getData();
        }

        @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
        public String getDescription() {
            Object obj = this.description_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.description_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.AutelMessageOuterClass.RspMessageOrBuilder
        public ByteString getDescriptionBytes() {
            Object obj = this.description_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.description_ = byteStringCopyFromUtf8;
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
            if (this.statusCode_ != StatusCode.UNKNOWN.getNumber()) {
                codedOutputStream.writeEnum(1, this.statusCode_);
            }
            int i = this.moduleId_;
            if (i != 0) {
                codedOutputStream.writeInt32(2, i);
            }
            int i2 = this.featureId_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(3, i2);
            }
            int i3 = this.resultCode_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(4, i3);
            }
            if (this.data_ != null) {
                codedOutputStream.writeMessage(5, getData());
            }
            if (!GeneratedMessageV3.isStringEmpty(this.description_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 6, this.description_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (this.statusCode_ != StatusCode.UNKNOWN.getNumber()) {
                iComputeStringSize = CodedOutputStream.computeEnumSize(1, this.statusCode_) + 0;
            }
            int i2 = this.moduleId_;
            if (i2 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(2, i2) + iComputeStringSize;
            }
            int i3 = this.featureId_;
            if (i3 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(3, i3) + iComputeStringSize;
            }
            int i4 = this.resultCode_;
            if (i4 != 0) {
                iComputeStringSize = CodedOutputStream.computeInt32Size(4, i4) + iComputeStringSize;
            }
            if (this.data_ != null) {
                iComputeStringSize = CodedOutputStream.computeMessageSize(5, getData()) + iComputeStringSize;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.description_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.description_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RspMessage)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RspMessage rspMessage = (RspMessage) obj;
            if (this.statusCode_ == rspMessage.statusCode_ && getModuleId() == rspMessage.getModuleId() && getFeatureId() == rspMessage.getFeatureId() && getResultCode() == rspMessage.getResultCode() && hasData() == rspMessage.hasData()) {
                return (!hasData() || getData().equals(rspMessage.getData())) && getDescription().equals(rspMessage.getDescription()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rspMessage).unknownFields);
            }
            return false;
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int resultCode = getResultCode() + ((((getFeatureId() + ((((getModuleId() + i.a((((getDescriptor().hashCode() + 779) * 37) + 1) * 53, this.statusCode_, 37, 2, 53)) * 37) + 3) * 53)) * 37) + 4) * 53);
            if (hasData()) {
                resultCode = getData().hashCode() + b.a(resultCode, 37, 5, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getDescription().hashCode() + b.a(resultCode, 37, 6, 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m822newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m821toBuilder() {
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
        public Builder m818newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RspMessage> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RspMessage m824getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AutelMessageOuterClass$RspMessageOrBuilder.class */
    public interface RspMessageOrBuilder extends MessageOrBuilder {
        int getStatusCodeValue();

        StatusCode getStatusCode();

        int getModuleId();

        int getFeatureId();

        int getResultCode();

        boolean hasData();

        Any getData();

        AnyOrBuilder getDataOrBuilder();

        String getDescription();

        ByteString getDescriptionBytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AutelMessageOuterClass$StatusCode.class */
    public enum StatusCode implements ProtocolMessageEnum {
        UNKNOWN(0),
        SUCCESS(1),
        ERROR(2),
        TIMEOUT(3),
        ROS_INTERFACE_CALL_ERROR(4),
        GATEWAY_UNREALIZED_MSG(5),
        GATEWAY_REPORT_TIMEOUT(6),
        UNREGISTERED_MSG(7),
        UNLEGAL_MSG(8),
        DATA_LENGTH_UNLEGAL(9),
        UNRECOGNIZED(-1);

        public static final int UNKNOWN_VALUE = 0;
        public static final int SUCCESS_VALUE = 1;
        public static final int ERROR_VALUE = 2;
        public static final int TIMEOUT_VALUE = 3;
        public static final int ROS_INTERFACE_CALL_ERROR_VALUE = 4;
        public static final int GATEWAY_UNREALIZED_MSG_VALUE = 5;
        public static final int GATEWAY_REPORT_TIMEOUT_VALUE = 6;
        public static final int UNREGISTERED_MSG_VALUE = 7;
        public static final int UNLEGAL_MSG_VALUE = 8;
        public static final int DATA_LENGTH_UNLEGAL_VALUE = 9;
        private static final Internal.EnumLiteMap<StatusCode> internalValueMap = new Internal.EnumLiteMap<StatusCode>() { // from class: autel.protocol.AutelMessageOuterClass.StatusCode.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public StatusCode m865findValueByNumber(int i) {
                return StatusCode.forNumber(i);
            }
        };
        private static final StatusCode[] VALUES = values();
        private final int value;

        @Deprecated
        public static StatusCode valueOf(int i) {
            return forNumber(i);
        }

        public static StatusCode forNumber(int i) {
            switch (i) {
                case 0:
                    return UNKNOWN;
                case 1:
                    return SUCCESS;
                case 2:
                    return ERROR;
                case 3:
                    return TIMEOUT;
                case 4:
                    return ROS_INTERFACE_CALL_ERROR;
                case 5:
                    return GATEWAY_UNREALIZED_MSG;
                case 6:
                    return GATEWAY_REPORT_TIMEOUT;
                case 7:
                    return UNREGISTERED_MSG;
                case 8:
                    return UNLEGAL_MSG;
                case 9:
                    return DATA_LENGTH_UNLEGAL;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<StatusCode> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) AutelMessageOuterClass.getDescriptor().getEnumTypes().get(0);
        }

        public static StatusCode valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        StatusCode(int i) {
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

    private AutelMessageOuterClass() {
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
        internal_static_autel_protocol_AutelMessage_descriptor = descriptor2;
        internal_static_autel_protocol_AutelMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"HeadData", "Data"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_RspMessage_descriptor = descriptor3;
        internal_static_autel_protocol_RspMessage_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"StatusCode", "ModuleId", "FeatureId", "ResultCode", "Data", "Description"});
        CommonHeadOuterClass.getDescriptor();
        AnyProto.getDescriptor();
    }
}
