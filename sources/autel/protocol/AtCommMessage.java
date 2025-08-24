package autel.protocol;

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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/AtCommMessage.class */
public final class AtCommMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_AtCommMsg_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_AtCommMsg_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_AtProSigDevMsg_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_AtProSigDevMsg_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_AtMeshNotifyMsg_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_AtMeshNotifyMsg_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0013AtCommMessage.proto\u0012\u000eautel.protocol\"¤\u0001\n\tAtCommMsg\u0012\u0013\n\u000bproductType\u0018\u0001 \u0001(\u0005\u0012\u0010\n\bbandmode\u0018\u0002 \u0001(\u0005\u0012\u0015\n\rhighSpeedMode\u0018\u0003 \u0001(\u0005\u0012\f\n\u0004role\u0018\u0004 \u0001(\u0005\u0012\u000f\n\u0007fccMode\u0018\u0005 \u0001(\u0005\u0012\u0012\n\nelogEnable\u0018\u0006 \u0001(\u0005\u0012\u0015\n\rulMcsCtrlFlag\u0018\u0007 \u0001(\u0005\u0012\u000f\n\u0007resrved\u0018\b \u0001(\u0005\"/\n\u000eAtProSigDevMsg\u0012\r\n\u0005devId\u0018\u0001 \u0001(\t\u0012\u000e\n\u0006nodeId\u0018\u0002 \u0001(\u0005\"|\n\u000fAtMeshNotifyMsg\u0012\r\n\u0005devId\u0018\u0001 \u0001(\t\u0012\u000f\n\u0007devName\u0018\u0002 \u0001(\t\u0012\u0010\n\baccessId\u0018\u0003 \u0001(\u0005\u0012\u000f\n\u0007devType\u0018\u0004 \u0001(\u0005\u0012\u0013\n\u000bnetNodeType\u0018\u0005 \u0001(\u0005\u0012\u0011\n\tcontroled\u0018\u0006 \u0001(\u0005b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AtCommMessage$AtCommMsg.class */
    public static final class AtCommMsg extends GeneratedMessageV3 implements AtCommMsgOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PRODUCTTYPE_FIELD_NUMBER = 1;
        public static final int BANDMODE_FIELD_NUMBER = 2;
        public static final int HIGHSPEEDMODE_FIELD_NUMBER = 3;
        public static final int ROLE_FIELD_NUMBER = 4;
        public static final int FCCMODE_FIELD_NUMBER = 5;
        public static final int ELOGENABLE_FIELD_NUMBER = 6;
        public static final int ULMCSCTRLFLAG_FIELD_NUMBER = 7;
        public static final int RESRVED_FIELD_NUMBER = 8;
        private static final AtCommMsg DEFAULT_INSTANCE = new AtCommMsg();
        private static final Parser<AtCommMsg> PARSER = new AbstractParser<AtCommMsg>() { // from class: autel.protocol.AtCommMessage.AtCommMsg.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public AtCommMsg m636parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new AtCommMsg(codedInputStream, extensionRegistryLite);
            }
        };
        private int productType_;
        private int bandmode_;
        private int highSpeedMode_;
        private int role_;
        private int fccMode_;
        private int elogEnable_;
        private int ulMcsCtrlFlag_;
        private int resrved_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AtCommMessage$AtCommMsg$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AtCommMsgOrBuilder {
            private int productType_;
            private int bandmode_;
            private int highSpeedMode_;
            private int role_;
            private int fccMode_;
            private int elogEnable_;
            private int ulMcsCtrlFlag_;
            private int resrved_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AtCommMessage.internal_static_autel_protocol_AtCommMsg_descriptor;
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
                return AtCommMessage.internal_static_autel_protocol_AtCommMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(AtCommMsg.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m669clear() {
                super.clear();
                this.productType_ = 0;
                this.bandmode_ = 0;
                this.highSpeedMode_ = 0;
                this.role_ = 0;
                this.fccMode_ = 0;
                this.elogEnable_ = 0;
                this.ulMcsCtrlFlag_ = 0;
                this.resrved_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AtCommMessage.internal_static_autel_protocol_AtCommMsg_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AtCommMsg m671getDefaultInstanceForType() {
                return AtCommMsg.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AtCommMsg m668build() throws UninitializedMessageException {
                AtCommMsg atCommMsgM667buildPartial = m667buildPartial();
                if (atCommMsgM667buildPartial.isInitialized()) {
                    return atCommMsgM667buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(atCommMsgM667buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AtCommMsg m667buildPartial() {
                AtCommMsg atCommMsg = new AtCommMsg(this);
                atCommMsg.productType_ = this.productType_;
                atCommMsg.bandmode_ = this.bandmode_;
                atCommMsg.highSpeedMode_ = this.highSpeedMode_;
                atCommMsg.role_ = this.role_;
                atCommMsg.fccMode_ = this.fccMode_;
                atCommMsg.elogEnable_ = this.elogEnable_;
                atCommMsg.ulMcsCtrlFlag_ = this.ulMcsCtrlFlag_;
                atCommMsg.resrved_ = this.resrved_;
                onBuilt();
                return atCommMsg;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m674clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m658setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m657clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m656clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m655setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m654addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m663mergeFrom(Message message) {
                if (message instanceof AtCommMsg) {
                    return mergeFrom((AtCommMsg) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AtCommMsg atCommMsg) {
                if (atCommMsg == AtCommMsg.getDefaultInstance()) {
                    return this;
                }
                if (atCommMsg.getProductType() != 0) {
                    setProductType(atCommMsg.getProductType());
                }
                if (atCommMsg.getBandmode() != 0) {
                    setBandmode(atCommMsg.getBandmode());
                }
                if (atCommMsg.getHighSpeedMode() != 0) {
                    setHighSpeedMode(atCommMsg.getHighSpeedMode());
                }
                if (atCommMsg.getRole() != 0) {
                    setRole(atCommMsg.getRole());
                }
                if (atCommMsg.getFccMode() != 0) {
                    setFccMode(atCommMsg.getFccMode());
                }
                if (atCommMsg.getElogEnable() != 0) {
                    setElogEnable(atCommMsg.getElogEnable());
                }
                if (atCommMsg.getUlMcsCtrlFlag() != 0) {
                    setUlMcsCtrlFlag(atCommMsg.getUlMcsCtrlFlag());
                }
                if (atCommMsg.getResrved() != 0) {
                    setResrved(atCommMsg.getResrved());
                }
                m652mergeUnknownFields(((GeneratedMessageV3) atCommMsg).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m672mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                AtCommMsg atCommMsg = null;
                try {
                    try {
                        atCommMsg = (AtCommMsg) AtCommMsg.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw atCommMsg.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((AtCommMsg) null);
                    }
                }
            }

            @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
            public int getProductType() {
                return this.productType_;
            }

            public Builder setProductType(int i) {
                this.productType_ = i;
                onChanged();
                return this;
            }

            public Builder clearProductType() {
                this.productType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
            public int getBandmode() {
                return this.bandmode_;
            }

            public Builder setBandmode(int i) {
                this.bandmode_ = i;
                onChanged();
                return this;
            }

            public Builder clearBandmode() {
                this.bandmode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
            public int getHighSpeedMode() {
                return this.highSpeedMode_;
            }

            public Builder setHighSpeedMode(int i) {
                this.highSpeedMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearHighSpeedMode() {
                this.highSpeedMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
            public int getRole() {
                return this.role_;
            }

            public Builder setRole(int i) {
                this.role_ = i;
                onChanged();
                return this;
            }

            public Builder clearRole() {
                this.role_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
            public int getFccMode() {
                return this.fccMode_;
            }

            public Builder setFccMode(int i) {
                this.fccMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearFccMode() {
                this.fccMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
            public int getElogEnable() {
                return this.elogEnable_;
            }

            public Builder setElogEnable(int i) {
                this.elogEnable_ = i;
                onChanged();
                return this;
            }

            public Builder clearElogEnable() {
                this.elogEnable_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
            public int getUlMcsCtrlFlag() {
                return this.ulMcsCtrlFlag_;
            }

            public Builder setUlMcsCtrlFlag(int i) {
                this.ulMcsCtrlFlag_ = i;
                onChanged();
                return this;
            }

            public Builder clearUlMcsCtrlFlag() {
                this.ulMcsCtrlFlag_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
            public int getResrved() {
                return this.resrved_;
            }

            public Builder setResrved(int i) {
                this.resrved_ = i;
                onChanged();
                return this;
            }

            public Builder clearResrved() {
                this.resrved_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m653setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m652mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private AtCommMsg(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private AtCommMsg() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private AtCommMsg(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.productType_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.bandmode_ = codedInputStream.readInt32();
                                } else if (tag == 24) {
                                    this.highSpeedMode_ = codedInputStream.readInt32();
                                } else if (tag == 32) {
                                    this.role_ = codedInputStream.readInt32();
                                } else if (tag == 40) {
                                    this.fccMode_ = codedInputStream.readInt32();
                                } else if (tag == 48) {
                                    this.elogEnable_ = codedInputStream.readInt32();
                                } else if (tag == 56) {
                                    this.ulMcsCtrlFlag_ = codedInputStream.readInt32();
                                } else if (tag == 64) {
                                    this.resrved_ = codedInputStream.readInt32();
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
            return AtCommMessage.internal_static_autel_protocol_AtCommMsg_descriptor;
        }

        public static AtCommMsg parseFrom(ByteBuffer byteBuffer) {
            return (AtCommMsg) PARSER.parseFrom(byteBuffer);
        }

        public static AtCommMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (AtCommMsg) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AtCommMsg parseFrom(ByteString byteString) {
            return (AtCommMsg) PARSER.parseFrom(byteString);
        }

        public static AtCommMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (AtCommMsg) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AtCommMsg parseFrom(byte[] bArr) {
            return (AtCommMsg) PARSER.parseFrom(bArr);
        }

        public static AtCommMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (AtCommMsg) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AtCommMsg parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AtCommMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AtCommMsg parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AtCommMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AtCommMsg parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AtCommMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m632toBuilder();
        }

        public static Builder newBuilder(AtCommMsg atCommMsg) {
            return DEFAULT_INSTANCE.m632toBuilder().mergeFrom(atCommMsg);
        }

        public static AtCommMsg getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AtCommMsg> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AtCommMsg();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AtCommMessage.internal_static_autel_protocol_AtCommMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(AtCommMsg.class, Builder.class);
        }

        @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
        public int getProductType() {
            return this.productType_;
        }

        @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
        public int getBandmode() {
            return this.bandmode_;
        }

        @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
        public int getHighSpeedMode() {
            return this.highSpeedMode_;
        }

        @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
        public int getRole() {
            return this.role_;
        }

        @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
        public int getFccMode() {
            return this.fccMode_;
        }

        @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
        public int getElogEnable() {
            return this.elogEnable_;
        }

        @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
        public int getUlMcsCtrlFlag() {
            return this.ulMcsCtrlFlag_;
        }

        @Override // autel.protocol.AtCommMessage.AtCommMsgOrBuilder
        public int getResrved() {
            return this.resrved_;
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
            int i = this.productType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.bandmode_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.highSpeedMode_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            int i4 = this.role_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(4, i4);
            }
            int i5 = this.fccMode_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(5, i5);
            }
            int i6 = this.elogEnable_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(6, i6);
            }
            int i7 = this.ulMcsCtrlFlag_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(7, i7);
            }
            int i8 = this.resrved_;
            if (i8 != 0) {
                codedOutputStream.writeInt32(8, i8);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.productType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.bandmode_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.highSpeedMode_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int i5 = this.role_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i5) + iComputeInt32Size;
            }
            int i6 = this.fccMode_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i6) + iComputeInt32Size;
            }
            int i7 = this.elogEnable_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(6, i7) + iComputeInt32Size;
            }
            int i8 = this.ulMcsCtrlFlag_;
            if (i8 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(7, i8) + iComputeInt32Size;
            }
            int i9 = this.resrved_;
            if (i9 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(8, i9) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AtCommMsg)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            AtCommMsg atCommMsg = (AtCommMsg) obj;
            return getProductType() == atCommMsg.getProductType() && getBandmode() == atCommMsg.getBandmode() && getHighSpeedMode() == atCommMsg.getHighSpeedMode() && getRole() == atCommMsg.getRole() && getFccMode() == atCommMsg.getFccMode() && getElogEnable() == atCommMsg.getElogEnable() && getUlMcsCtrlFlag() == atCommMsg.getUlMcsCtrlFlag() && getResrved() == atCommMsg.getResrved() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) atCommMsg).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getResrved() + ((((getUlMcsCtrlFlag() + ((((getElogEnable() + ((((getFccMode() + ((((getRole() + ((((getHighSpeedMode() + ((((getBandmode() + ((((getProductType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m633newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m632toBuilder() {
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
        public Builder m629newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<AtCommMsg> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public AtCommMsg m635getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AtCommMessage$AtCommMsgOrBuilder.class */
    public interface AtCommMsgOrBuilder extends MessageOrBuilder {
        int getProductType();

        int getBandmode();

        int getHighSpeedMode();

        int getRole();

        int getFccMode();

        int getElogEnable();

        int getUlMcsCtrlFlag();

        int getResrved();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AtCommMessage$AtMeshNotifyMsg.class */
    public static final class AtMeshNotifyMsg extends GeneratedMessageV3 implements AtMeshNotifyMsgOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DEVID_FIELD_NUMBER = 1;
        public static final int DEVNAME_FIELD_NUMBER = 2;
        public static final int ACCESSID_FIELD_NUMBER = 3;
        public static final int DEVTYPE_FIELD_NUMBER = 4;
        public static final int NETNODETYPE_FIELD_NUMBER = 5;
        public static final int CONTROLED_FIELD_NUMBER = 6;
        private static final AtMeshNotifyMsg DEFAULT_INSTANCE = new AtMeshNotifyMsg();
        private static final Parser<AtMeshNotifyMsg> PARSER = new AbstractParser<AtMeshNotifyMsg>() { // from class: autel.protocol.AtCommMessage.AtMeshNotifyMsg.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public AtMeshNotifyMsg m683parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new AtMeshNotifyMsg(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object devId_;
        private volatile Object devName_;
        private int accessId_;
        private int devType_;
        private int netNodeType_;
        private int controled_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AtCommMessage$AtMeshNotifyMsg$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AtMeshNotifyMsgOrBuilder {
            private Object devId_;
            private Object devName_;
            private int accessId_;
            private int devType_;
            private int netNodeType_;
            private int controled_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AtCommMessage.internal_static_autel_protocol_AtMeshNotifyMsg_descriptor;
            }

            private Builder() {
                this.devId_ = "";
                this.devName_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.devId_ = "";
                this.devName_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AtCommMessage.internal_static_autel_protocol_AtMeshNotifyMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(AtMeshNotifyMsg.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m716clear() {
                super.clear();
                this.devId_ = "";
                this.devName_ = "";
                this.accessId_ = 0;
                this.devType_ = 0;
                this.netNodeType_ = 0;
                this.controled_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AtCommMessage.internal_static_autel_protocol_AtMeshNotifyMsg_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AtMeshNotifyMsg m718getDefaultInstanceForType() {
                return AtMeshNotifyMsg.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AtMeshNotifyMsg m715build() throws UninitializedMessageException {
                AtMeshNotifyMsg atMeshNotifyMsgM714buildPartial = m714buildPartial();
                if (atMeshNotifyMsgM714buildPartial.isInitialized()) {
                    return atMeshNotifyMsgM714buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(atMeshNotifyMsgM714buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AtMeshNotifyMsg m714buildPartial() {
                AtMeshNotifyMsg atMeshNotifyMsg = new AtMeshNotifyMsg(this);
                atMeshNotifyMsg.devId_ = this.devId_;
                atMeshNotifyMsg.devName_ = this.devName_;
                atMeshNotifyMsg.accessId_ = this.accessId_;
                atMeshNotifyMsg.devType_ = this.devType_;
                atMeshNotifyMsg.netNodeType_ = this.netNodeType_;
                atMeshNotifyMsg.controled_ = this.controled_;
                onBuilt();
                return atMeshNotifyMsg;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m721clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m705setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m704clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m703clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m702setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m701addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m710mergeFrom(Message message) {
                if (message instanceof AtMeshNotifyMsg) {
                    return mergeFrom((AtMeshNotifyMsg) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AtMeshNotifyMsg atMeshNotifyMsg) {
                if (atMeshNotifyMsg == AtMeshNotifyMsg.getDefaultInstance()) {
                    return this;
                }
                if (!atMeshNotifyMsg.getDevId().isEmpty()) {
                    this.devId_ = atMeshNotifyMsg.devId_;
                    onChanged();
                }
                if (!atMeshNotifyMsg.getDevName().isEmpty()) {
                    this.devName_ = atMeshNotifyMsg.devName_;
                    onChanged();
                }
                if (atMeshNotifyMsg.getAccessId() != 0) {
                    setAccessId(atMeshNotifyMsg.getAccessId());
                }
                if (atMeshNotifyMsg.getDevType() != 0) {
                    setDevType(atMeshNotifyMsg.getDevType());
                }
                if (atMeshNotifyMsg.getNetNodeType() != 0) {
                    setNetNodeType(atMeshNotifyMsg.getNetNodeType());
                }
                if (atMeshNotifyMsg.getControled() != 0) {
                    setControled(atMeshNotifyMsg.getControled());
                }
                m699mergeUnknownFields(((GeneratedMessageV3) atMeshNotifyMsg).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m719mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                AtMeshNotifyMsg atMeshNotifyMsg = null;
                try {
                    try {
                        atMeshNotifyMsg = (AtMeshNotifyMsg) AtMeshNotifyMsg.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw atMeshNotifyMsg.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((AtMeshNotifyMsg) null);
                    }
                }
            }

            @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
            public String getDevId() {
                Object obj = this.devId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.devId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
            public ByteString getDevIdBytes() {
                Object obj = this.devId_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.devId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDevId(String str) {
                str.getClass();
                this.devId_ = str;
                onChanged();
                return this;
            }

            public Builder clearDevId() {
                this.devId_ = AtMeshNotifyMsg.getDefaultInstance().getDevId();
                onChanged();
                return this;
            }

            public Builder setDevIdBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.devId_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
            public String getDevName() {
                Object obj = this.devName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.devName_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
            public ByteString getDevNameBytes() {
                Object obj = this.devName_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.devName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDevName(String str) {
                str.getClass();
                this.devName_ = str;
                onChanged();
                return this;
            }

            public Builder clearDevName() {
                this.devName_ = AtMeshNotifyMsg.getDefaultInstance().getDevName();
                onChanged();
                return this;
            }

            public Builder setDevNameBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.devName_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
            public int getAccessId() {
                return this.accessId_;
            }

            public Builder setAccessId(int i) {
                this.accessId_ = i;
                onChanged();
                return this;
            }

            public Builder clearAccessId() {
                this.accessId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
            public int getDevType() {
                return this.devType_;
            }

            public Builder setDevType(int i) {
                this.devType_ = i;
                onChanged();
                return this;
            }

            public Builder clearDevType() {
                this.devType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
            public int getNetNodeType() {
                return this.netNodeType_;
            }

            public Builder setNetNodeType(int i) {
                this.netNodeType_ = i;
                onChanged();
                return this;
            }

            public Builder clearNetNodeType() {
                this.netNodeType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
            public int getControled() {
                return this.controled_;
            }

            public Builder setControled(int i) {
                this.controled_ = i;
                onChanged();
                return this;
            }

            public Builder clearControled() {
                this.controled_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m700setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m699mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private AtMeshNotifyMsg(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private AtMeshNotifyMsg() {
            this.memoizedIsInitialized = (byte) -1;
            this.devId_ = "";
            this.devName_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private AtMeshNotifyMsg(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    if (tag == 10) {
                                        this.devId_ = codedInputStream.readStringRequireUtf8();
                                    } else if (tag == 18) {
                                        this.devName_ = codedInputStream.readStringRequireUtf8();
                                    } else if (tag == 24) {
                                        this.accessId_ = codedInputStream.readInt32();
                                    } else if (tag == 32) {
                                        this.devType_ = codedInputStream.readInt32();
                                    } else if (tag == 40) {
                                        this.netNodeType_ = codedInputStream.readInt32();
                                    } else if (tag == 48) {
                                        this.controled_ = codedInputStream.readInt32();
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                    }
                                }
                                z = true;
                            } catch (InvalidProtocolBufferException e) {
                                throw tag.setUnfinishedMessage(e);
                            }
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
            return AtCommMessage.internal_static_autel_protocol_AtMeshNotifyMsg_descriptor;
        }

        public static AtMeshNotifyMsg parseFrom(ByteBuffer byteBuffer) {
            return (AtMeshNotifyMsg) PARSER.parseFrom(byteBuffer);
        }

        public static AtMeshNotifyMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (AtMeshNotifyMsg) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AtMeshNotifyMsg parseFrom(ByteString byteString) {
            return (AtMeshNotifyMsg) PARSER.parseFrom(byteString);
        }

        public static AtMeshNotifyMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (AtMeshNotifyMsg) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AtMeshNotifyMsg parseFrom(byte[] bArr) {
            return (AtMeshNotifyMsg) PARSER.parseFrom(bArr);
        }

        public static AtMeshNotifyMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (AtMeshNotifyMsg) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AtMeshNotifyMsg parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AtMeshNotifyMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AtMeshNotifyMsg parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AtMeshNotifyMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AtMeshNotifyMsg parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AtMeshNotifyMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m679toBuilder();
        }

        public static Builder newBuilder(AtMeshNotifyMsg atMeshNotifyMsg) {
            return DEFAULT_INSTANCE.m679toBuilder().mergeFrom(atMeshNotifyMsg);
        }

        public static AtMeshNotifyMsg getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AtMeshNotifyMsg> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AtMeshNotifyMsg();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AtCommMessage.internal_static_autel_protocol_AtMeshNotifyMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(AtMeshNotifyMsg.class, Builder.class);
        }

        @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
        public String getDevId() {
            Object obj = this.devId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.devId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
        public ByteString getDevIdBytes() {
            Object obj = this.devId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.devId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
        public String getDevName() {
            Object obj = this.devName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.devName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
        public ByteString getDevNameBytes() {
            Object obj = this.devName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.devName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
        public int getAccessId() {
            return this.accessId_;
        }

        @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
        public int getDevType() {
            return this.devType_;
        }

        @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
        public int getNetNodeType() {
            return this.netNodeType_;
        }

        @Override // autel.protocol.AtCommMessage.AtMeshNotifyMsgOrBuilder
        public int getControled() {
            return this.controled_;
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
            if (!GeneratedMessageV3.isStringEmpty(this.devId_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.devId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.devName_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.devName_);
            }
            int i = this.accessId_;
            if (i != 0) {
                codedOutputStream.writeInt32(3, i);
            }
            int i2 = this.devType_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(4, i2);
            }
            int i3 = this.netNodeType_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(5, i3);
            }
            int i4 = this.controled_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(6, i4);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.devId_)) {
                iComputeInt32Size = GeneratedMessageV3.computeStringSize(1, this.devId_) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.devName_)) {
                iComputeInt32Size += GeneratedMessageV3.computeStringSize(2, this.devName_);
            }
            int i2 = this.accessId_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i2) + iComputeInt32Size;
            }
            int i3 = this.devType_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i3) + iComputeInt32Size;
            }
            int i4 = this.netNodeType_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i4) + iComputeInt32Size;
            }
            int i5 = this.controled_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(6, i5) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AtMeshNotifyMsg)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            AtMeshNotifyMsg atMeshNotifyMsg = (AtMeshNotifyMsg) obj;
            return getDevId().equals(atMeshNotifyMsg.getDevId()) && getDevName().equals(atMeshNotifyMsg.getDevName()) && getAccessId() == atMeshNotifyMsg.getAccessId() && getDevType() == atMeshNotifyMsg.getDevType() && getNetNodeType() == atMeshNotifyMsg.getNetNodeType() && getControled() == atMeshNotifyMsg.getControled() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) atMeshNotifyMsg).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getControled() + ((((getNetNodeType() + ((((getDevType() + ((((getAccessId() + ((((getDevName().hashCode() + ((((getDevId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m680newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m679toBuilder() {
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
        public Builder m676newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<AtMeshNotifyMsg> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public AtMeshNotifyMsg m682getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AtCommMessage$AtMeshNotifyMsgOrBuilder.class */
    public interface AtMeshNotifyMsgOrBuilder extends MessageOrBuilder {
        String getDevId();

        ByteString getDevIdBytes();

        String getDevName();

        ByteString getDevNameBytes();

        int getAccessId();

        int getDevType();

        int getNetNodeType();

        int getControled();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AtCommMessage$AtProSigDevMsg.class */
    public static final class AtProSigDevMsg extends GeneratedMessageV3 implements AtProSigDevMsgOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int DEVID_FIELD_NUMBER = 1;
        public static final int NODEID_FIELD_NUMBER = 2;
        private static final AtProSigDevMsg DEFAULT_INSTANCE = new AtProSigDevMsg();
        private static final Parser<AtProSigDevMsg> PARSER = new AbstractParser<AtProSigDevMsg>() { // from class: autel.protocol.AtCommMessage.AtProSigDevMsg.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public AtProSigDevMsg m730parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new AtProSigDevMsg(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object devId_;
        private int nodeId_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AtCommMessage$AtProSigDevMsg$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AtProSigDevMsgOrBuilder {
            private Object devId_;
            private int nodeId_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AtCommMessage.internal_static_autel_protocol_AtProSigDevMsg_descriptor;
            }

            private Builder() {
                this.devId_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.devId_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AtCommMessage.internal_static_autel_protocol_AtProSigDevMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(AtProSigDevMsg.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m763clear() {
                super.clear();
                this.devId_ = "";
                this.nodeId_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AtCommMessage.internal_static_autel_protocol_AtProSigDevMsg_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AtProSigDevMsg m765getDefaultInstanceForType() {
                return AtProSigDevMsg.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AtProSigDevMsg m762build() throws UninitializedMessageException {
                AtProSigDevMsg atProSigDevMsgM761buildPartial = m761buildPartial();
                if (atProSigDevMsgM761buildPartial.isInitialized()) {
                    return atProSigDevMsgM761buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(atProSigDevMsgM761buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AtProSigDevMsg m761buildPartial() {
                AtProSigDevMsg atProSigDevMsg = new AtProSigDevMsg(this);
                atProSigDevMsg.devId_ = this.devId_;
                atProSigDevMsg.nodeId_ = this.nodeId_;
                onBuilt();
                return atProSigDevMsg;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m768clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m752setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m751clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m750clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m749setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m748addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m757mergeFrom(Message message) {
                if (message instanceof AtProSigDevMsg) {
                    return mergeFrom((AtProSigDevMsg) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AtProSigDevMsg atProSigDevMsg) {
                if (atProSigDevMsg == AtProSigDevMsg.getDefaultInstance()) {
                    return this;
                }
                if (!atProSigDevMsg.getDevId().isEmpty()) {
                    this.devId_ = atProSigDevMsg.devId_;
                    onChanged();
                }
                if (atProSigDevMsg.getNodeId() != 0) {
                    setNodeId(atProSigDevMsg.getNodeId());
                }
                m746mergeUnknownFields(((GeneratedMessageV3) atProSigDevMsg).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m766mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                AtProSigDevMsg atProSigDevMsg = null;
                try {
                    try {
                        atProSigDevMsg = (AtProSigDevMsg) AtProSigDevMsg.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw atProSigDevMsg.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((AtProSigDevMsg) null);
                    }
                }
            }

            @Override // autel.protocol.AtCommMessage.AtProSigDevMsgOrBuilder
            public String getDevId() {
                Object obj = this.devId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.devId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.AtCommMessage.AtProSigDevMsgOrBuilder
            public ByteString getDevIdBytes() {
                Object obj = this.devId_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.devId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDevId(String str) {
                str.getClass();
                this.devId_ = str;
                onChanged();
                return this;
            }

            public Builder clearDevId() {
                this.devId_ = AtProSigDevMsg.getDefaultInstance().getDevId();
                onChanged();
                return this;
            }

            public Builder setDevIdBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.devId_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AtCommMessage.AtProSigDevMsgOrBuilder
            public int getNodeId() {
                return this.nodeId_;
            }

            public Builder setNodeId(int i) {
                this.nodeId_ = i;
                onChanged();
                return this;
            }

            public Builder clearNodeId() {
                this.nodeId_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m747setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m746mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private AtProSigDevMsg(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private AtProSigDevMsg() {
            this.memoizedIsInitialized = (byte) -1;
            this.devId_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private AtProSigDevMsg(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.devId_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 16) {
                                    this.nodeId_ = codedInputStream.readInt32();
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
            return AtCommMessage.internal_static_autel_protocol_AtProSigDevMsg_descriptor;
        }

        public static AtProSigDevMsg parseFrom(ByteBuffer byteBuffer) {
            return (AtProSigDevMsg) PARSER.parseFrom(byteBuffer);
        }

        public static AtProSigDevMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (AtProSigDevMsg) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AtProSigDevMsg parseFrom(ByteString byteString) {
            return (AtProSigDevMsg) PARSER.parseFrom(byteString);
        }

        public static AtProSigDevMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (AtProSigDevMsg) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AtProSigDevMsg parseFrom(byte[] bArr) {
            return (AtProSigDevMsg) PARSER.parseFrom(bArr);
        }

        public static AtProSigDevMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (AtProSigDevMsg) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AtProSigDevMsg parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AtProSigDevMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AtProSigDevMsg parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AtProSigDevMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AtProSigDevMsg parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AtProSigDevMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m726toBuilder();
        }

        public static Builder newBuilder(AtProSigDevMsg atProSigDevMsg) {
            return DEFAULT_INSTANCE.m726toBuilder().mergeFrom(atProSigDevMsg);
        }

        public static AtProSigDevMsg getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AtProSigDevMsg> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AtProSigDevMsg();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AtCommMessage.internal_static_autel_protocol_AtProSigDevMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(AtProSigDevMsg.class, Builder.class);
        }

        @Override // autel.protocol.AtCommMessage.AtProSigDevMsgOrBuilder
        public String getDevId() {
            Object obj = this.devId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.devId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.AtCommMessage.AtProSigDevMsgOrBuilder
        public ByteString getDevIdBytes() {
            Object obj = this.devId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.devId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.AtCommMessage.AtProSigDevMsgOrBuilder
        public int getNodeId() {
            return this.nodeId_;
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
            if (!GeneratedMessageV3.isStringEmpty(this.devId_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.devId_);
            }
            int i = this.nodeId_;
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
            if (!GeneratedMessageV3.isStringEmpty(this.devId_)) {
                iComputeInt32Size = GeneratedMessageV3.computeStringSize(1, this.devId_) + 0;
            }
            int i2 = this.nodeId_;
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
            if (!(obj instanceof AtProSigDevMsg)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            AtProSigDevMsg atProSigDevMsg = (AtProSigDevMsg) obj;
            return getDevId().equals(atProSigDevMsg.getDevId()) && getNodeId() == atProSigDevMsg.getNodeId() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) atProSigDevMsg).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getNodeId() + ((((getDevId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m727newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m726toBuilder() {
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
        public Builder m723newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<AtProSigDevMsg> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public AtProSigDevMsg m729getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AtCommMessage$AtProSigDevMsgOrBuilder.class */
    public interface AtProSigDevMsgOrBuilder extends MessageOrBuilder {
        String getDevId();

        ByteString getDevIdBytes();

        int getNodeId();
    }

    private AtCommMessage() {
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
        internal_static_autel_protocol_AtCommMsg_descriptor = descriptor2;
        internal_static_autel_protocol_AtCommMsg_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ProductType", "Bandmode", "HighSpeedMode", "Role", "FccMode", "ElogEnable", "UlMcsCtrlFlag", "Resrved"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_AtProSigDevMsg_descriptor = descriptor3;
        internal_static_autel_protocol_AtProSigDevMsg_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"DevId", "NodeId"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_AtMeshNotifyMsg_descriptor = descriptor4;
        internal_static_autel_protocol_AtMeshNotifyMsg_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"DevId", "DevName", "AccessId", "DevType", "NetNodeType", "Controled"});
    }
}
