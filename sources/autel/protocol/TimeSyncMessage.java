package autel.protocol;

import com.autel.base.proguard.b;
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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage.class */
public final class TimeSyncMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_TimeSyncRequest_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_TimeSyncRequest_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_BasetimeSyncResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_BasetimeSyncResponse_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RealtimeSyncResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RealtimeSyncResponse_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_TimeSyncResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_TimeSyncResponse_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0015TimeSyncMessage.proto\u0012\u000eautel.protocol\"#\n\u000fTimeSyncRequest\u0012\u0010\n\bsyncType\u0018\u0001 \u0001(\u0005\"q\n\u0014BasetimeSyncResponse\u0012\u000e\n\u0006result\u0018\u0001 \u0001(\u0005\u0012\u0018\n\u0010time_of_recv_req\u0018\u0002 \u0001(\u0003\u0012\u0017\n\u000ftime_of_rsp_ack\u0018\u0003 \u0001(\u0003\u0012\u0016\n\u000etime_of_offset\u0018\u0004 \u0001(\u0003\"=\n\u0014RealtimeSyncResponse\u0012\u000e\n\u0006result\u0018\u0001 \u0001(\u0005\u0012\u0015\n\rrealTimeStamp\u0018\u0002 \u0001(\u0003\"\u009c\u0001\n\u0010TimeSyncResponse\u0012\u0010\n\bsyncType\u0018\u0001 \u0001(\u0005\u0012:\n\fBasetimeSync\u0018\u0002 \u0001(\u000b2$.autel.protocol.BasetimeSyncResponse\u0012:\n\fRealtimeSync\u0018\u0003 \u0001(\u000b2$.autel.protocol.RealtimeSyncResponse*I\n\u000fTIMESYNC_TYPE_E\u0012\u0019\n\u0015TIMESYNC_TYPE_CP_BASE\u0010��\u0012\u001b\n\u0017TIMESYNC_TYPE_REAL_TIME\u0010\u0001*]\n\u0016TIMESYNC_RESULT_TYPE_E\u0012\u0015\n\u0011TIME_SYNC_SUCCESS\u0010��\u0012\u0015\n\u0011TIME_SYNC_FAILURE\u0010\u0001\u0012\u0015\n\u0011TIME_SYNC_UNKNOWN\u0010\u0002b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$BasetimeSyncResponse.class */
    public static final class BasetimeSyncResponse extends GeneratedMessageV3 implements BasetimeSyncResponseOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RESULT_FIELD_NUMBER = 1;
        public static final int TIME_OF_RECV_REQ_FIELD_NUMBER = 2;
        public static final int TIME_OF_RSP_ACK_FIELD_NUMBER = 3;
        public static final int TIME_OF_OFFSET_FIELD_NUMBER = 4;
        private static final BasetimeSyncResponse DEFAULT_INSTANCE = new BasetimeSyncResponse();
        private static final Parser<BasetimeSyncResponse> PARSER = new AbstractParser<BasetimeSyncResponse>() { // from class: autel.protocol.TimeSyncMessage.BasetimeSyncResponse.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public BasetimeSyncResponse m9721parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new BasetimeSyncResponse(codedInputStream, extensionRegistryLite);
            }
        };
        private int result_;
        private long timeOfRecvReq_;
        private long timeOfRspAck_;
        private long timeOfOffset_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$BasetimeSyncResponse$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BasetimeSyncResponseOrBuilder {
            private int result_;
            private long timeOfRecvReq_;
            private long timeOfRspAck_;
            private long timeOfOffset_;

            public static final Descriptors.Descriptor getDescriptor() {
                return TimeSyncMessage.internal_static_autel_protocol_BasetimeSyncResponse_descriptor;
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
                return TimeSyncMessage.internal_static_autel_protocol_BasetimeSyncResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(BasetimeSyncResponse.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9754clear() {
                super.clear();
                this.result_ = 0;
                this.timeOfRecvReq_ = BasetimeSyncResponse.serialVersionUID;
                this.timeOfRspAck_ = BasetimeSyncResponse.serialVersionUID;
                this.timeOfOffset_ = BasetimeSyncResponse.serialVersionUID;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return TimeSyncMessage.internal_static_autel_protocol_BasetimeSyncResponse_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BasetimeSyncResponse m9756getDefaultInstanceForType() {
                return BasetimeSyncResponse.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BasetimeSyncResponse m9753build() throws UninitializedMessageException {
                BasetimeSyncResponse basetimeSyncResponseM9752buildPartial = m9752buildPartial();
                if (basetimeSyncResponseM9752buildPartial.isInitialized()) {
                    return basetimeSyncResponseM9752buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(basetimeSyncResponseM9752buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BasetimeSyncResponse m9752buildPartial() {
                BasetimeSyncResponse basetimeSyncResponse = new BasetimeSyncResponse(this);
                basetimeSyncResponse.result_ = this.result_;
                basetimeSyncResponse.timeOfRecvReq_ = this.timeOfRecvReq_;
                basetimeSyncResponse.timeOfRspAck_ = this.timeOfRspAck_;
                basetimeSyncResponse.timeOfOffset_ = this.timeOfOffset_;
                onBuilt();
                return basetimeSyncResponse;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9759clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9743setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9742clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9741clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9740setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9739addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9748mergeFrom(Message message) {
                if (message instanceof BasetimeSyncResponse) {
                    return mergeFrom((BasetimeSyncResponse) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(BasetimeSyncResponse basetimeSyncResponse) {
                if (basetimeSyncResponse == BasetimeSyncResponse.getDefaultInstance()) {
                    return this;
                }
                if (basetimeSyncResponse.getResult() != 0) {
                    setResult(basetimeSyncResponse.getResult());
                }
                if (basetimeSyncResponse.getTimeOfRecvReq() != BasetimeSyncResponse.serialVersionUID) {
                    setTimeOfRecvReq(basetimeSyncResponse.getTimeOfRecvReq());
                }
                if (basetimeSyncResponse.getTimeOfRspAck() != BasetimeSyncResponse.serialVersionUID) {
                    setTimeOfRspAck(basetimeSyncResponse.getTimeOfRspAck());
                }
                if (basetimeSyncResponse.getTimeOfOffset() != BasetimeSyncResponse.serialVersionUID) {
                    setTimeOfOffset(basetimeSyncResponse.getTimeOfOffset());
                }
                m9737mergeUnknownFields(((GeneratedMessageV3) basetimeSyncResponse).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9757mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                BasetimeSyncResponse basetimeSyncResponse = null;
                try {
                    try {
                        basetimeSyncResponse = (BasetimeSyncResponse) BasetimeSyncResponse.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw basetimeSyncResponse.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((BasetimeSyncResponse) null);
                    }
                }
            }

            @Override // autel.protocol.TimeSyncMessage.BasetimeSyncResponseOrBuilder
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

            @Override // autel.protocol.TimeSyncMessage.BasetimeSyncResponseOrBuilder
            public long getTimeOfRecvReq() {
                return this.timeOfRecvReq_;
            }

            public Builder setTimeOfRecvReq(long j) {
                this.timeOfRecvReq_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimeOfRecvReq() {
                this.timeOfRecvReq_ = BasetimeSyncResponse.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.TimeSyncMessage.BasetimeSyncResponseOrBuilder
            public long getTimeOfRspAck() {
                return this.timeOfRspAck_;
            }

            public Builder setTimeOfRspAck(long j) {
                this.timeOfRspAck_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimeOfRspAck() {
                this.timeOfRspAck_ = BasetimeSyncResponse.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.TimeSyncMessage.BasetimeSyncResponseOrBuilder
            public long getTimeOfOffset() {
                return this.timeOfOffset_;
            }

            public Builder setTimeOfOffset(long j) {
                this.timeOfOffset_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimeOfOffset() {
                this.timeOfOffset_ = BasetimeSyncResponse.serialVersionUID;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9738setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9737mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private BasetimeSyncResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private BasetimeSyncResponse() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private BasetimeSyncResponse(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.result_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.timeOfRecvReq_ = codedInputStream.readInt64();
                            } else if (tag == 24) {
                                this.timeOfRspAck_ = codedInputStream.readInt64();
                            } else if (tag == 32) {
                                this.timeOfOffset_ = codedInputStream.readInt64();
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
            return TimeSyncMessage.internal_static_autel_protocol_BasetimeSyncResponse_descriptor;
        }

        public static BasetimeSyncResponse parseFrom(ByteBuffer byteBuffer) {
            return (BasetimeSyncResponse) PARSER.parseFrom(byteBuffer);
        }

        public static BasetimeSyncResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (BasetimeSyncResponse) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static BasetimeSyncResponse parseFrom(ByteString byteString) {
            return (BasetimeSyncResponse) PARSER.parseFrom(byteString);
        }

        public static BasetimeSyncResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (BasetimeSyncResponse) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static BasetimeSyncResponse parseFrom(byte[] bArr) {
            return (BasetimeSyncResponse) PARSER.parseFrom(bArr);
        }

        public static BasetimeSyncResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (BasetimeSyncResponse) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static BasetimeSyncResponse parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static BasetimeSyncResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BasetimeSyncResponse parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static BasetimeSyncResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BasetimeSyncResponse parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static BasetimeSyncResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9717toBuilder();
        }

        public static Builder newBuilder(BasetimeSyncResponse basetimeSyncResponse) {
            return DEFAULT_INSTANCE.m9717toBuilder().mergeFrom(basetimeSyncResponse);
        }

        public static BasetimeSyncResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<BasetimeSyncResponse> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new BasetimeSyncResponse();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return TimeSyncMessage.internal_static_autel_protocol_BasetimeSyncResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(BasetimeSyncResponse.class, Builder.class);
        }

        @Override // autel.protocol.TimeSyncMessage.BasetimeSyncResponseOrBuilder
        public int getResult() {
            return this.result_;
        }

        @Override // autel.protocol.TimeSyncMessage.BasetimeSyncResponseOrBuilder
        public long getTimeOfRecvReq() {
            return this.timeOfRecvReq_;
        }

        @Override // autel.protocol.TimeSyncMessage.BasetimeSyncResponseOrBuilder
        public long getTimeOfRspAck() {
            return this.timeOfRspAck_;
        }

        @Override // autel.protocol.TimeSyncMessage.BasetimeSyncResponseOrBuilder
        public long getTimeOfOffset() {
            return this.timeOfOffset_;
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
            long j = this.timeOfRecvReq_;
            if (j != serialVersionUID) {
                codedOutputStream.writeInt64(2, j);
            }
            long j2 = this.timeOfRspAck_;
            if (j2 != serialVersionUID) {
                codedOutputStream.writeInt64(3, j2);
            }
            long j3 = this.timeOfOffset_;
            if (j3 != serialVersionUID) {
                codedOutputStream.writeInt64(4, j3);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt64Size = 0;
            int i2 = this.result_;
            if (i2 != 0) {
                iComputeInt64Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            long j = this.timeOfRecvReq_;
            if (j != serialVersionUID) {
                iComputeInt64Size = CodedOutputStream.computeInt64Size(2, j) + iComputeInt64Size;
            }
            long j2 = this.timeOfRspAck_;
            if (j2 != serialVersionUID) {
                iComputeInt64Size = CodedOutputStream.computeInt64Size(3, j2) + iComputeInt64Size;
            }
            long j3 = this.timeOfOffset_;
            if (j3 != serialVersionUID) {
                iComputeInt64Size = CodedOutputStream.computeInt64Size(4, j3) + iComputeInt64Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt64Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BasetimeSyncResponse)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            BasetimeSyncResponse basetimeSyncResponse = (BasetimeSyncResponse) obj;
            return getResult() == basetimeSyncResponse.getResult() && getTimeOfRecvReq() == basetimeSyncResponse.getTimeOfRecvReq() && getTimeOfRspAck() == basetimeSyncResponse.getTimeOfRspAck() && getTimeOfOffset() == basetimeSyncResponse.getTimeOfOffset() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) basetimeSyncResponse).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashLong(getTimeOfOffset()) + ((((Internal.hashLong(getTimeOfRspAck()) + ((((Internal.hashLong(getTimeOfRecvReq()) + ((((getResult() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9718newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9717toBuilder() {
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
        public Builder m9714newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<BasetimeSyncResponse> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BasetimeSyncResponse m9720getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$BasetimeSyncResponseOrBuilder.class */
    public interface BasetimeSyncResponseOrBuilder extends MessageOrBuilder {
        int getResult();

        long getTimeOfRecvReq();

        long getTimeOfRspAck();

        long getTimeOfOffset();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$RealtimeSyncResponse.class */
    public static final class RealtimeSyncResponse extends GeneratedMessageV3 implements RealtimeSyncResponseOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RESULT_FIELD_NUMBER = 1;
        public static final int REALTIMESTAMP_FIELD_NUMBER = 2;
        private static final RealtimeSyncResponse DEFAULT_INSTANCE = new RealtimeSyncResponse();
        private static final Parser<RealtimeSyncResponse> PARSER = new AbstractParser<RealtimeSyncResponse>() { // from class: autel.protocol.TimeSyncMessage.RealtimeSyncResponse.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RealtimeSyncResponse m9768parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RealtimeSyncResponse(codedInputStream, extensionRegistryLite);
            }
        };
        private int result_;
        private long realTimeStamp_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$RealtimeSyncResponse$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RealtimeSyncResponseOrBuilder {
            private int result_;
            private long realTimeStamp_;

            public static final Descriptors.Descriptor getDescriptor() {
                return TimeSyncMessage.internal_static_autel_protocol_RealtimeSyncResponse_descriptor;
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
                return TimeSyncMessage.internal_static_autel_protocol_RealtimeSyncResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(RealtimeSyncResponse.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9801clear() {
                super.clear();
                this.result_ = 0;
                this.realTimeStamp_ = RealtimeSyncResponse.serialVersionUID;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return TimeSyncMessage.internal_static_autel_protocol_RealtimeSyncResponse_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RealtimeSyncResponse m9803getDefaultInstanceForType() {
                return RealtimeSyncResponse.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RealtimeSyncResponse m9800build() throws UninitializedMessageException {
                RealtimeSyncResponse realtimeSyncResponseM9799buildPartial = m9799buildPartial();
                if (realtimeSyncResponseM9799buildPartial.isInitialized()) {
                    return realtimeSyncResponseM9799buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(realtimeSyncResponseM9799buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RealtimeSyncResponse m9799buildPartial() {
                RealtimeSyncResponse realtimeSyncResponse = new RealtimeSyncResponse(this);
                realtimeSyncResponse.result_ = this.result_;
                realtimeSyncResponse.realTimeStamp_ = this.realTimeStamp_;
                onBuilt();
                return realtimeSyncResponse;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9806clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9790setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9789clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9788clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9787setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9786addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9795mergeFrom(Message message) {
                if (message instanceof RealtimeSyncResponse) {
                    return mergeFrom((RealtimeSyncResponse) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RealtimeSyncResponse realtimeSyncResponse) {
                if (realtimeSyncResponse == RealtimeSyncResponse.getDefaultInstance()) {
                    return this;
                }
                if (realtimeSyncResponse.getResult() != 0) {
                    setResult(realtimeSyncResponse.getResult());
                }
                if (realtimeSyncResponse.getRealTimeStamp() != RealtimeSyncResponse.serialVersionUID) {
                    setRealTimeStamp(realtimeSyncResponse.getRealTimeStamp());
                }
                m9784mergeUnknownFields(((GeneratedMessageV3) realtimeSyncResponse).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9804mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RealtimeSyncResponse realtimeSyncResponse = null;
                try {
                    try {
                        realtimeSyncResponse = (RealtimeSyncResponse) RealtimeSyncResponse.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw realtimeSyncResponse.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RealtimeSyncResponse) null);
                    }
                }
            }

            @Override // autel.protocol.TimeSyncMessage.RealtimeSyncResponseOrBuilder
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

            @Override // autel.protocol.TimeSyncMessage.RealtimeSyncResponseOrBuilder
            public long getRealTimeStamp() {
                return this.realTimeStamp_;
            }

            public Builder setRealTimeStamp(long j) {
                this.realTimeStamp_ = j;
                onChanged();
                return this;
            }

            public Builder clearRealTimeStamp() {
                this.realTimeStamp_ = RealtimeSyncResponse.serialVersionUID;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9785setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9784mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RealtimeSyncResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RealtimeSyncResponse() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RealtimeSyncResponse(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                } else if (tag == 16) {
                                    this.realTimeStamp_ = codedInputStream.readInt64();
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
            return TimeSyncMessage.internal_static_autel_protocol_RealtimeSyncResponse_descriptor;
        }

        public static RealtimeSyncResponse parseFrom(ByteBuffer byteBuffer) {
            return (RealtimeSyncResponse) PARSER.parseFrom(byteBuffer);
        }

        public static RealtimeSyncResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RealtimeSyncResponse) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RealtimeSyncResponse parseFrom(ByteString byteString) {
            return (RealtimeSyncResponse) PARSER.parseFrom(byteString);
        }

        public static RealtimeSyncResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RealtimeSyncResponse) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RealtimeSyncResponse parseFrom(byte[] bArr) {
            return (RealtimeSyncResponse) PARSER.parseFrom(bArr);
        }

        public static RealtimeSyncResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RealtimeSyncResponse) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RealtimeSyncResponse parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RealtimeSyncResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RealtimeSyncResponse parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RealtimeSyncResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RealtimeSyncResponse parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RealtimeSyncResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9764toBuilder();
        }

        public static Builder newBuilder(RealtimeSyncResponse realtimeSyncResponse) {
            return DEFAULT_INSTANCE.m9764toBuilder().mergeFrom(realtimeSyncResponse);
        }

        public static RealtimeSyncResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RealtimeSyncResponse> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RealtimeSyncResponse();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return TimeSyncMessage.internal_static_autel_protocol_RealtimeSyncResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(RealtimeSyncResponse.class, Builder.class);
        }

        @Override // autel.protocol.TimeSyncMessage.RealtimeSyncResponseOrBuilder
        public int getResult() {
            return this.result_;
        }

        @Override // autel.protocol.TimeSyncMessage.RealtimeSyncResponseOrBuilder
        public long getRealTimeStamp() {
            return this.realTimeStamp_;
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
            long j = this.realTimeStamp_;
            if (j != serialVersionUID) {
                codedOutputStream.writeInt64(2, j);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt64Size = 0;
            int i2 = this.result_;
            if (i2 != 0) {
                iComputeInt64Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            long j = this.realTimeStamp_;
            if (j != serialVersionUID) {
                iComputeInt64Size = CodedOutputStream.computeInt64Size(2, j) + iComputeInt64Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt64Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RealtimeSyncResponse)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RealtimeSyncResponse realtimeSyncResponse = (RealtimeSyncResponse) obj;
            return getResult() == realtimeSyncResponse.getResult() && getRealTimeStamp() == realtimeSyncResponse.getRealTimeStamp() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) realtimeSyncResponse).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashLong(getRealTimeStamp()) + ((((getResult() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9765newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9764toBuilder() {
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
        public Builder m9761newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RealtimeSyncResponse> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RealtimeSyncResponse m9767getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$RealtimeSyncResponseOrBuilder.class */
    public interface RealtimeSyncResponseOrBuilder extends MessageOrBuilder {
        int getResult();

        long getRealTimeStamp();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$TIMESYNC_RESULT_TYPE_E.class */
    public enum TIMESYNC_RESULT_TYPE_E implements ProtocolMessageEnum {
        TIME_SYNC_SUCCESS(0),
        TIME_SYNC_FAILURE(1),
        TIME_SYNC_UNKNOWN(2),
        UNRECOGNIZED(-1);

        public static final int TIME_SYNC_SUCCESS_VALUE = 0;
        public static final int TIME_SYNC_FAILURE_VALUE = 1;
        public static final int TIME_SYNC_UNKNOWN_VALUE = 2;
        private static final Internal.EnumLiteMap<TIMESYNC_RESULT_TYPE_E> internalValueMap = new Internal.EnumLiteMap<TIMESYNC_RESULT_TYPE_E>() { // from class: autel.protocol.TimeSyncMessage.TIMESYNC_RESULT_TYPE_E.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public TIMESYNC_RESULT_TYPE_E m9808findValueByNumber(int i) {
                return TIMESYNC_RESULT_TYPE_E.forNumber(i);
            }
        };
        private static final TIMESYNC_RESULT_TYPE_E[] VALUES = values();
        private final int value;

        @Deprecated
        public static TIMESYNC_RESULT_TYPE_E valueOf(int i) {
            return forNumber(i);
        }

        public static TIMESYNC_RESULT_TYPE_E forNumber(int i) {
            if (i == 0) {
                return TIME_SYNC_SUCCESS;
            }
            if (i == 1) {
                return TIME_SYNC_FAILURE;
            }
            if (i != 2) {
                return null;
            }
            return TIME_SYNC_UNKNOWN;
        }

        public static Internal.EnumLiteMap<TIMESYNC_RESULT_TYPE_E> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) TimeSyncMessage.getDescriptor().getEnumTypes().get(1);
        }

        public static TIMESYNC_RESULT_TYPE_E valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        TIMESYNC_RESULT_TYPE_E(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$TIMESYNC_TYPE_E.class */
    public enum TIMESYNC_TYPE_E implements ProtocolMessageEnum {
        TIMESYNC_TYPE_CP_BASE(0),
        TIMESYNC_TYPE_REAL_TIME(1),
        UNRECOGNIZED(-1);

        public static final int TIMESYNC_TYPE_CP_BASE_VALUE = 0;
        public static final int TIMESYNC_TYPE_REAL_TIME_VALUE = 1;
        private static final Internal.EnumLiteMap<TIMESYNC_TYPE_E> internalValueMap = new Internal.EnumLiteMap<TIMESYNC_TYPE_E>() { // from class: autel.protocol.TimeSyncMessage.TIMESYNC_TYPE_E.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public TIMESYNC_TYPE_E m9810findValueByNumber(int i) {
                return TIMESYNC_TYPE_E.forNumber(i);
            }
        };
        private static final TIMESYNC_TYPE_E[] VALUES = values();
        private final int value;

        @Deprecated
        public static TIMESYNC_TYPE_E valueOf(int i) {
            return forNumber(i);
        }

        public static TIMESYNC_TYPE_E forNumber(int i) {
            if (i == 0) {
                return TIMESYNC_TYPE_CP_BASE;
            }
            if (i != 1) {
                return null;
            }
            return TIMESYNC_TYPE_REAL_TIME;
        }

        public static Internal.EnumLiteMap<TIMESYNC_TYPE_E> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) TimeSyncMessage.getDescriptor().getEnumTypes().get(0);
        }

        public static TIMESYNC_TYPE_E valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        TIMESYNC_TYPE_E(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$TimeSyncRequest.class */
    public static final class TimeSyncRequest extends GeneratedMessageV3 implements TimeSyncRequestOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int SYNCTYPE_FIELD_NUMBER = 1;
        private static final TimeSyncRequest DEFAULT_INSTANCE = new TimeSyncRequest();
        private static final Parser<TimeSyncRequest> PARSER = new AbstractParser<TimeSyncRequest>() { // from class: autel.protocol.TimeSyncMessage.TimeSyncRequest.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public TimeSyncRequest m9819parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TimeSyncRequest(codedInputStream, extensionRegistryLite);
            }
        };
        private int syncType_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$TimeSyncRequest$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements TimeSyncRequestOrBuilder {
            private int syncType_;

            public static final Descriptors.Descriptor getDescriptor() {
                return TimeSyncMessage.internal_static_autel_protocol_TimeSyncRequest_descriptor;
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
                return TimeSyncMessage.internal_static_autel_protocol_TimeSyncRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(TimeSyncRequest.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9852clear() {
                super.clear();
                this.syncType_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return TimeSyncMessage.internal_static_autel_protocol_TimeSyncRequest_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TimeSyncRequest m9854getDefaultInstanceForType() {
                return TimeSyncRequest.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TimeSyncRequest m9851build() throws UninitializedMessageException {
                TimeSyncRequest timeSyncRequestM9850buildPartial = m9850buildPartial();
                if (timeSyncRequestM9850buildPartial.isInitialized()) {
                    return timeSyncRequestM9850buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(timeSyncRequestM9850buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TimeSyncRequest m9850buildPartial() {
                TimeSyncRequest timeSyncRequest = new TimeSyncRequest(this);
                timeSyncRequest.syncType_ = this.syncType_;
                onBuilt();
                return timeSyncRequest;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9857clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9841setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9840clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9839clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9838setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9837addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9846mergeFrom(Message message) {
                if (message instanceof TimeSyncRequest) {
                    return mergeFrom((TimeSyncRequest) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(TimeSyncRequest timeSyncRequest) {
                if (timeSyncRequest == TimeSyncRequest.getDefaultInstance()) {
                    return this;
                }
                if (timeSyncRequest.getSyncType() != 0) {
                    setSyncType(timeSyncRequest.getSyncType());
                }
                m9835mergeUnknownFields(((GeneratedMessageV3) timeSyncRequest).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9855mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                TimeSyncRequest timeSyncRequest = null;
                try {
                    try {
                        timeSyncRequest = (TimeSyncRequest) TimeSyncRequest.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw timeSyncRequest.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((TimeSyncRequest) null);
                    }
                }
            }

            @Override // autel.protocol.TimeSyncMessage.TimeSyncRequestOrBuilder
            public int getSyncType() {
                return this.syncType_;
            }

            public Builder setSyncType(int i) {
                this.syncType_ = i;
                onChanged();
                return this;
            }

            public Builder clearSyncType() {
                this.syncType_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9836setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9835mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private TimeSyncRequest(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private TimeSyncRequest() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private TimeSyncRequest(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.syncType_ = codedInputStream.readInt32();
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
            return TimeSyncMessage.internal_static_autel_protocol_TimeSyncRequest_descriptor;
        }

        public static TimeSyncRequest parseFrom(ByteBuffer byteBuffer) {
            return (TimeSyncRequest) PARSER.parseFrom(byteBuffer);
        }

        public static TimeSyncRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (TimeSyncRequest) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static TimeSyncRequest parseFrom(ByteString byteString) {
            return (TimeSyncRequest) PARSER.parseFrom(byteString);
        }

        public static TimeSyncRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (TimeSyncRequest) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static TimeSyncRequest parseFrom(byte[] bArr) {
            return (TimeSyncRequest) PARSER.parseFrom(bArr);
        }

        public static TimeSyncRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (TimeSyncRequest) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static TimeSyncRequest parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static TimeSyncRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TimeSyncRequest parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static TimeSyncRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TimeSyncRequest parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static TimeSyncRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9815toBuilder();
        }

        public static Builder newBuilder(TimeSyncRequest timeSyncRequest) {
            return DEFAULT_INSTANCE.m9815toBuilder().mergeFrom(timeSyncRequest);
        }

        public static TimeSyncRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<TimeSyncRequest> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new TimeSyncRequest();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return TimeSyncMessage.internal_static_autel_protocol_TimeSyncRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(TimeSyncRequest.class, Builder.class);
        }

        @Override // autel.protocol.TimeSyncMessage.TimeSyncRequestOrBuilder
        public int getSyncType() {
            return this.syncType_;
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
            int i = this.syncType_;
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
            int i2 = this.syncType_;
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
            if (!(obj instanceof TimeSyncRequest)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            TimeSyncRequest timeSyncRequest = (TimeSyncRequest) obj;
            return getSyncType() == timeSyncRequest.getSyncType() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) timeSyncRequest).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getSyncType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9816newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9815toBuilder() {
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
        public Builder m9812newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<TimeSyncRequest> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public TimeSyncRequest m9818getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$TimeSyncRequestOrBuilder.class */
    public interface TimeSyncRequestOrBuilder extends MessageOrBuilder {
        int getSyncType();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$TimeSyncResponse.class */
    public static final class TimeSyncResponse extends GeneratedMessageV3 implements TimeSyncResponseOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int SYNCTYPE_FIELD_NUMBER = 1;
        public static final int BASETIMESYNC_FIELD_NUMBER = 2;
        public static final int REALTIMESYNC_FIELD_NUMBER = 3;
        private static final TimeSyncResponse DEFAULT_INSTANCE = new TimeSyncResponse();
        private static final Parser<TimeSyncResponse> PARSER = new AbstractParser<TimeSyncResponse>() { // from class: autel.protocol.TimeSyncMessage.TimeSyncResponse.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public TimeSyncResponse m9866parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TimeSyncResponse(codedInputStream, extensionRegistryLite);
            }
        };
        private int syncType_;
        private BasetimeSyncResponse basetimeSync_;
        private RealtimeSyncResponse realtimeSync_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$TimeSyncResponse$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements TimeSyncResponseOrBuilder {
            private int syncType_;
            private BasetimeSyncResponse basetimeSync_;
            private SingleFieldBuilderV3<BasetimeSyncResponse, BasetimeSyncResponse.Builder, BasetimeSyncResponseOrBuilder> basetimeSyncBuilder_;
            private RealtimeSyncResponse realtimeSync_;
            private SingleFieldBuilderV3<RealtimeSyncResponse, RealtimeSyncResponse.Builder, RealtimeSyncResponseOrBuilder> realtimeSyncBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return TimeSyncMessage.internal_static_autel_protocol_TimeSyncResponse_descriptor;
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

            private SingleFieldBuilderV3<BasetimeSyncResponse, BasetimeSyncResponse.Builder, BasetimeSyncResponseOrBuilder> getBasetimeSyncFieldBuilder() {
                if (this.basetimeSyncBuilder_ == null) {
                    this.basetimeSyncBuilder_ = new SingleFieldBuilderV3<>(getBasetimeSync(), getParentForChildren(), isClean());
                    this.basetimeSync_ = null;
                }
                return this.basetimeSyncBuilder_;
            }

            private SingleFieldBuilderV3<RealtimeSyncResponse, RealtimeSyncResponse.Builder, RealtimeSyncResponseOrBuilder> getRealtimeSyncFieldBuilder() {
                if (this.realtimeSyncBuilder_ == null) {
                    this.realtimeSyncBuilder_ = new SingleFieldBuilderV3<>(getRealtimeSync(), getParentForChildren(), isClean());
                    this.realtimeSync_ = null;
                }
                return this.realtimeSyncBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return TimeSyncMessage.internal_static_autel_protocol_TimeSyncResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(TimeSyncResponse.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9899clear() {
                super.clear();
                this.syncType_ = 0;
                if (this.basetimeSyncBuilder_ == null) {
                    this.basetimeSync_ = null;
                } else {
                    this.basetimeSync_ = null;
                    this.basetimeSyncBuilder_ = null;
                }
                if (this.realtimeSyncBuilder_ == null) {
                    this.realtimeSync_ = null;
                } else {
                    this.realtimeSync_ = null;
                    this.realtimeSyncBuilder_ = null;
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return TimeSyncMessage.internal_static_autel_protocol_TimeSyncResponse_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TimeSyncResponse m9901getDefaultInstanceForType() {
                return TimeSyncResponse.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TimeSyncResponse m9898build() throws UninitializedMessageException {
                TimeSyncResponse timeSyncResponseM9897buildPartial = m9897buildPartial();
                if (timeSyncResponseM9897buildPartial.isInitialized()) {
                    return timeSyncResponseM9897buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(timeSyncResponseM9897buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TimeSyncResponse m9897buildPartial() {
                TimeSyncResponse timeSyncResponse = new TimeSyncResponse(this);
                timeSyncResponse.syncType_ = this.syncType_;
                SingleFieldBuilderV3<BasetimeSyncResponse, BasetimeSyncResponse.Builder, BasetimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.basetimeSyncBuilder_;
                if (singleFieldBuilderV3 == null) {
                    timeSyncResponse.basetimeSync_ = this.basetimeSync_;
                } else {
                    timeSyncResponse.basetimeSync_ = singleFieldBuilderV3.build();
                }
                SingleFieldBuilderV3<RealtimeSyncResponse, RealtimeSyncResponse.Builder, RealtimeSyncResponseOrBuilder> singleFieldBuilderV32 = this.realtimeSyncBuilder_;
                if (singleFieldBuilderV32 == null) {
                    timeSyncResponse.realtimeSync_ = this.realtimeSync_;
                } else {
                    timeSyncResponse.realtimeSync_ = singleFieldBuilderV32.build();
                }
                onBuilt();
                return timeSyncResponse;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9904clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9888setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9887clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9886clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9885setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9884addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9893mergeFrom(Message message) {
                if (message instanceof TimeSyncResponse) {
                    return mergeFrom((TimeSyncResponse) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(TimeSyncResponse timeSyncResponse) {
                if (timeSyncResponse == TimeSyncResponse.getDefaultInstance()) {
                    return this;
                }
                if (timeSyncResponse.getSyncType() != 0) {
                    setSyncType(timeSyncResponse.getSyncType());
                }
                if (timeSyncResponse.hasBasetimeSync()) {
                    mergeBasetimeSync(timeSyncResponse.getBasetimeSync());
                }
                if (timeSyncResponse.hasRealtimeSync()) {
                    mergeRealtimeSync(timeSyncResponse.getRealtimeSync());
                }
                m9882mergeUnknownFields(((GeneratedMessageV3) timeSyncResponse).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9902mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                TimeSyncResponse timeSyncResponse = null;
                try {
                    try {
                        timeSyncResponse = (TimeSyncResponse) TimeSyncResponse.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw timeSyncResponse.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((TimeSyncResponse) null);
                    }
                }
            }

            @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
            public int getSyncType() {
                return this.syncType_;
            }

            public Builder setSyncType(int i) {
                this.syncType_ = i;
                onChanged();
                return this;
            }

            public Builder clearSyncType() {
                this.syncType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
            public boolean hasBasetimeSync() {
                return (this.basetimeSyncBuilder_ == null && this.basetimeSync_ == null) ? false : true;
            }

            @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
            public BasetimeSyncResponse getBasetimeSync() {
                SingleFieldBuilderV3<BasetimeSyncResponse, BasetimeSyncResponse.Builder, BasetimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.basetimeSyncBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                BasetimeSyncResponse basetimeSyncResponse = this.basetimeSync_;
                BasetimeSyncResponse defaultInstance = basetimeSyncResponse;
                if (basetimeSyncResponse == null) {
                    defaultInstance = BasetimeSyncResponse.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setBasetimeSync(BasetimeSyncResponse basetimeSyncResponse) {
                SingleFieldBuilderV3<BasetimeSyncResponse, BasetimeSyncResponse.Builder, BasetimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.basetimeSyncBuilder_;
                if (singleFieldBuilderV3 == null) {
                    basetimeSyncResponse.getClass();
                    this.basetimeSync_ = basetimeSyncResponse;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(basetimeSyncResponse);
                }
                return this;
            }

            public Builder setBasetimeSync(BasetimeSyncResponse.Builder builder) {
                SingleFieldBuilderV3<BasetimeSyncResponse, BasetimeSyncResponse.Builder, BasetimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.basetimeSyncBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.basetimeSync_ = builder.m9753build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m9753build());
                }
                return this;
            }

            public Builder mergeBasetimeSync(BasetimeSyncResponse basetimeSyncResponse) {
                SingleFieldBuilderV3<BasetimeSyncResponse, BasetimeSyncResponse.Builder, BasetimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.basetimeSyncBuilder_;
                if (singleFieldBuilderV3 == null) {
                    BasetimeSyncResponse basetimeSyncResponse2 = this.basetimeSync_;
                    if (basetimeSyncResponse2 != null) {
                        this.basetimeSync_ = BasetimeSyncResponse.newBuilder(basetimeSyncResponse2).mergeFrom(basetimeSyncResponse).m9752buildPartial();
                    } else {
                        this.basetimeSync_ = basetimeSyncResponse;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(basetimeSyncResponse);
                }
                return this;
            }

            public Builder clearBasetimeSync() {
                if (this.basetimeSyncBuilder_ == null) {
                    this.basetimeSync_ = null;
                    onChanged();
                } else {
                    this.basetimeSync_ = null;
                    this.basetimeSyncBuilder_ = null;
                }
                return this;
            }

            public BasetimeSyncResponse.Builder getBasetimeSyncBuilder() {
                onChanged();
                return getBasetimeSyncFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
            public BasetimeSyncResponseOrBuilder getBasetimeSyncOrBuilder() {
                SingleFieldBuilderV3<BasetimeSyncResponse, BasetimeSyncResponse.Builder, BasetimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.basetimeSyncBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (BasetimeSyncResponseOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                BasetimeSyncResponse basetimeSyncResponse = this.basetimeSync_;
                BasetimeSyncResponse defaultInstance = basetimeSyncResponse;
                if (basetimeSyncResponse == null) {
                    defaultInstance = BasetimeSyncResponse.getDefaultInstance();
                }
                return defaultInstance;
            }

            @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
            public boolean hasRealtimeSync() {
                return (this.realtimeSyncBuilder_ == null && this.realtimeSync_ == null) ? false : true;
            }

            @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
            public RealtimeSyncResponse getRealtimeSync() {
                SingleFieldBuilderV3<RealtimeSyncResponse, RealtimeSyncResponse.Builder, RealtimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.realtimeSyncBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return singleFieldBuilderV3.getMessage();
                }
                RealtimeSyncResponse realtimeSyncResponse = this.realtimeSync_;
                RealtimeSyncResponse defaultInstance = realtimeSyncResponse;
                if (realtimeSyncResponse == null) {
                    defaultInstance = RealtimeSyncResponse.getDefaultInstance();
                }
                return defaultInstance;
            }

            public Builder setRealtimeSync(RealtimeSyncResponse realtimeSyncResponse) {
                SingleFieldBuilderV3<RealtimeSyncResponse, RealtimeSyncResponse.Builder, RealtimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.realtimeSyncBuilder_;
                if (singleFieldBuilderV3 == null) {
                    realtimeSyncResponse.getClass();
                    this.realtimeSync_ = realtimeSyncResponse;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(realtimeSyncResponse);
                }
                return this;
            }

            public Builder setRealtimeSync(RealtimeSyncResponse.Builder builder) {
                SingleFieldBuilderV3<RealtimeSyncResponse, RealtimeSyncResponse.Builder, RealtimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.realtimeSyncBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.realtimeSync_ = builder.m9800build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.m9800build());
                }
                return this;
            }

            public Builder mergeRealtimeSync(RealtimeSyncResponse realtimeSyncResponse) {
                SingleFieldBuilderV3<RealtimeSyncResponse, RealtimeSyncResponse.Builder, RealtimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.realtimeSyncBuilder_;
                if (singleFieldBuilderV3 == null) {
                    RealtimeSyncResponse realtimeSyncResponse2 = this.realtimeSync_;
                    if (realtimeSyncResponse2 != null) {
                        this.realtimeSync_ = RealtimeSyncResponse.newBuilder(realtimeSyncResponse2).mergeFrom(realtimeSyncResponse).m9799buildPartial();
                    } else {
                        this.realtimeSync_ = realtimeSyncResponse;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(realtimeSyncResponse);
                }
                return this;
            }

            public Builder clearRealtimeSync() {
                if (this.realtimeSyncBuilder_ == null) {
                    this.realtimeSync_ = null;
                    onChanged();
                } else {
                    this.realtimeSync_ = null;
                    this.realtimeSyncBuilder_ = null;
                }
                return this;
            }

            public RealtimeSyncResponse.Builder getRealtimeSyncBuilder() {
                onChanged();
                return getRealtimeSyncFieldBuilder().getBuilder();
            }

            @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
            public RealtimeSyncResponseOrBuilder getRealtimeSyncOrBuilder() {
                SingleFieldBuilderV3<RealtimeSyncResponse, RealtimeSyncResponse.Builder, RealtimeSyncResponseOrBuilder> singleFieldBuilderV3 = this.realtimeSyncBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (RealtimeSyncResponseOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                RealtimeSyncResponse realtimeSyncResponse = this.realtimeSync_;
                RealtimeSyncResponse defaultInstance = realtimeSyncResponse;
                if (realtimeSyncResponse == null) {
                    defaultInstance = RealtimeSyncResponse.getDefaultInstance();
                }
                return defaultInstance;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9883setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9882mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private TimeSyncResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private TimeSyncResponse() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private TimeSyncResponse(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                        this.syncType_ = codedInputStream.readInt32();
                                    } else if (tag == 18) {
                                        BasetimeSyncResponse.Builder builderM9717toBuilder = null;
                                        BasetimeSyncResponse basetimeSyncResponse = this.basetimeSync_;
                                        builderM9717toBuilder = basetimeSyncResponse != null ? basetimeSyncResponse.m9717toBuilder() : builderM9717toBuilder;
                                        BasetimeSyncResponse.Builder builder = builderM9717toBuilder;
                                        BasetimeSyncResponse basetimeSyncResponse2 = (BasetimeSyncResponse) codedInputStream.readMessage(BasetimeSyncResponse.parser(), extensionRegistryLite);
                                        this.basetimeSync_ = basetimeSyncResponse2;
                                        if (builder != null) {
                                            BasetimeSyncResponse.Builder builder2 = builderM9717toBuilder;
                                            builder2.mergeFrom(basetimeSyncResponse2);
                                            this.basetimeSync_ = builder2.m9752buildPartial();
                                        }
                                    } else if (tag == 26) {
                                        RealtimeSyncResponse.Builder builderM9764toBuilder = null;
                                        RealtimeSyncResponse realtimeSyncResponse = this.realtimeSync_;
                                        builderM9764toBuilder = realtimeSyncResponse != null ? realtimeSyncResponse.m9764toBuilder() : builderM9764toBuilder;
                                        RealtimeSyncResponse.Builder builder3 = builderM9764toBuilder;
                                        RealtimeSyncResponse realtimeSyncResponse2 = (RealtimeSyncResponse) codedInputStream.readMessage(RealtimeSyncResponse.parser(), extensionRegistryLite);
                                        this.realtimeSync_ = realtimeSyncResponse2;
                                        if (builder3 != null) {
                                            RealtimeSyncResponse.Builder builder4 = builderM9764toBuilder;
                                            builder4.mergeFrom(realtimeSyncResponse2);
                                            this.realtimeSync_ = builder4.m9799buildPartial();
                                        }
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
            return TimeSyncMessage.internal_static_autel_protocol_TimeSyncResponse_descriptor;
        }

        public static TimeSyncResponse parseFrom(ByteBuffer byteBuffer) {
            return (TimeSyncResponse) PARSER.parseFrom(byteBuffer);
        }

        public static TimeSyncResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (TimeSyncResponse) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static TimeSyncResponse parseFrom(ByteString byteString) {
            return (TimeSyncResponse) PARSER.parseFrom(byteString);
        }

        public static TimeSyncResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (TimeSyncResponse) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static TimeSyncResponse parseFrom(byte[] bArr) {
            return (TimeSyncResponse) PARSER.parseFrom(bArr);
        }

        public static TimeSyncResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (TimeSyncResponse) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static TimeSyncResponse parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static TimeSyncResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TimeSyncResponse parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static TimeSyncResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TimeSyncResponse parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static TimeSyncResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9862toBuilder();
        }

        public static Builder newBuilder(TimeSyncResponse timeSyncResponse) {
            return DEFAULT_INSTANCE.m9862toBuilder().mergeFrom(timeSyncResponse);
        }

        public static TimeSyncResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<TimeSyncResponse> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new TimeSyncResponse();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return TimeSyncMessage.internal_static_autel_protocol_TimeSyncResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(TimeSyncResponse.class, Builder.class);
        }

        @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
        public int getSyncType() {
            return this.syncType_;
        }

        @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
        public boolean hasBasetimeSync() {
            return this.basetimeSync_ != null;
        }

        @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
        public BasetimeSyncResponse getBasetimeSync() {
            BasetimeSyncResponse basetimeSyncResponse = this.basetimeSync_;
            BasetimeSyncResponse defaultInstance = basetimeSyncResponse;
            if (basetimeSyncResponse == null) {
                defaultInstance = BasetimeSyncResponse.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
        public BasetimeSyncResponseOrBuilder getBasetimeSyncOrBuilder() {
            return getBasetimeSync();
        }

        @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
        public boolean hasRealtimeSync() {
            return this.realtimeSync_ != null;
        }

        @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
        public RealtimeSyncResponse getRealtimeSync() {
            RealtimeSyncResponse realtimeSyncResponse = this.realtimeSync_;
            RealtimeSyncResponse defaultInstance = realtimeSyncResponse;
            if (realtimeSyncResponse == null) {
                defaultInstance = RealtimeSyncResponse.getDefaultInstance();
            }
            return defaultInstance;
        }

        @Override // autel.protocol.TimeSyncMessage.TimeSyncResponseOrBuilder
        public RealtimeSyncResponseOrBuilder getRealtimeSyncOrBuilder() {
            return getRealtimeSync();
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
            int i = this.syncType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            if (this.basetimeSync_ != null) {
                codedOutputStream.writeMessage(2, getBasetimeSync());
            }
            if (this.realtimeSync_ != null) {
                codedOutputStream.writeMessage(3, getRealtimeSync());
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            int i2 = this.syncType_;
            if (i2 != 0) {
                iComputeMessageSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            if (this.basetimeSync_ != null) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(2, getBasetimeSync()) + iComputeMessageSize;
            }
            if (this.realtimeSync_ != null) {
                iComputeMessageSize = CodedOutputStream.computeMessageSize(3, getRealtimeSync()) + iComputeMessageSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeMessageSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TimeSyncResponse)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            TimeSyncResponse timeSyncResponse = (TimeSyncResponse) obj;
            if (getSyncType() != timeSyncResponse.getSyncType() || hasBasetimeSync() != timeSyncResponse.hasBasetimeSync()) {
                return false;
            }
            if ((!hasBasetimeSync() || getBasetimeSync().equals(timeSyncResponse.getBasetimeSync())) && hasRealtimeSync() == timeSyncResponse.hasRealtimeSync()) {
                return (!hasRealtimeSync() || getRealtimeSync().equals(timeSyncResponse.getRealtimeSync())) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) timeSyncResponse).unknownFields);
            }
            return false;
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int syncType = getSyncType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
            if (hasBasetimeSync()) {
                syncType = getBasetimeSync().hashCode() + b.a(syncType, 37, 2, 53);
            }
            if (hasRealtimeSync()) {
                syncType = getRealtimeSync().hashCode() + b.a(syncType, 37, 3, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (syncType * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9863newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9862toBuilder() {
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
        public Builder m9859newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<TimeSyncResponse> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public TimeSyncResponse m9865getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/TimeSyncMessage$TimeSyncResponseOrBuilder.class */
    public interface TimeSyncResponseOrBuilder extends MessageOrBuilder {
        int getSyncType();

        boolean hasBasetimeSync();

        BasetimeSyncResponse getBasetimeSync();

        BasetimeSyncResponseOrBuilder getBasetimeSyncOrBuilder();

        boolean hasRealtimeSync();

        RealtimeSyncResponse getRealtimeSync();

        RealtimeSyncResponseOrBuilder getRealtimeSyncOrBuilder();
    }

    private TimeSyncMessage() {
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
        internal_static_autel_protocol_TimeSyncRequest_descriptor = descriptor2;
        internal_static_autel_protocol_TimeSyncRequest_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"SyncType"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_BasetimeSyncResponse_descriptor = descriptor3;
        internal_static_autel_protocol_BasetimeSyncResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Result", "TimeOfRecvReq", "TimeOfRspAck", "TimeOfOffset"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_RealtimeSyncResponse_descriptor = descriptor4;
        internal_static_autel_protocol_RealtimeSyncResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Result", "RealTimeStamp"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_TimeSyncResponse_descriptor = descriptor5;
        internal_static_autel_protocol_TimeSyncResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"SyncType", "BasetimeSync", "RealtimeSync"});
    }
}
