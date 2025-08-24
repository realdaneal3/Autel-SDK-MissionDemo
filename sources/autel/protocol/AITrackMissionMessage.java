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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage.class */
public final class AITrackMissionMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_ObjectInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_ObjectInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DetectObjectInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DetectObjectInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DetectAreaInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DetectAreaInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_TrackAreaInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_TrackAreaInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DetectTargetTypeSet_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DetectTargetTypeSet_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_TrackSelectTargetMsg_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_TrackSelectTargetMsg_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_AIDetectConfig_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_AIDetectConfig_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001bAITrackMissionMessage.proto\u0012\u000eautel.protocol\"ó\u0001\n\nObjectInfo\u0012\u000f\n\u0007start_x\u0018\u0001 \u0001(\u0002\u0012\u000f\n\u0007start_y\u0018\u0002 \u0001(\u0002\u0012\r\n\u0005width\u0018\u0003 \u0001(\u0002\u0012\u000e\n\u0006height\u0018\u0004 \u0001(\u0002\u0012\f\n\u0004type\u0018\u0005 \u0001(\r\u0012\u0012\n\nconfidence\u0018\u0006 \u0001(\u0002\u0012\u0011\n\tobject_id\u0018\u0007 \u0001(\r\u0012\u000e\n\u0006status\u0018\b \u0001(\r\u0012\u0012\n\ntruncation\u0018\t \u0001(\r\u0012\u0011\n\tocclusion\u0018\n \u0001(\r\u0012\f\n\u0004pose\u0018\u000b \u0001(\r\u0012\u000b\n\u0003age\u0018\f \u0001(\r\u0012\u000f\n\u0007gesture\u0018\r \u0001(\r\u0012\f\n\u0004info\u0018\u000e \u0001(\f\"q\n\u0010DetectObjectInfo\u0012\u000f\n\u0007start_x\u0018\u0001 \u0001(\r\u0012\u000f\n\u0007start_y\u0018\u0002 \u0001(\r\u0012\r\n\u0005width\u0018\u0003 \u0001(\r\u0012\u000e\n\u0006height\u0018\u0004 \u0001(\r\u0012\f\n\u0004type\u0018\u0005 \u0001(\r\u0012\u000e\n\u0006status\u0018\u0006 \u0001(\r\"°\u0001\n\u000eDetectAreaInfo\u0012\u0011\n\ttimestamp\u0018\u0001 \u0001(\u0004\u0012\u0010\n\bframe_id\u0018\u0002 \u0001(\r\u0012\u0018\n\u0010resolution_width\u0018\u0003 \u0001(\r\u0012\u0019\n\u0011resolution_height\u0018\u0004 \u0001(\r\u0012\u000f\n\u0007obj_num\u0018\u0005 \u0001(\r\u00123\n\tinfo_list\u0018\u0006 \u0003(\u000b2 .autel.protocol.DetectObjectInfo\"©\u0001\n\rTrackAreaInfo\u0012\u0011\n\ttimestamp\u0018\u0001 \u0001(\u0004\u0012\u0010\n\bframe_id\u0018\u0002 \u0001(\r\u0012\u0018\n\u0010resolution_width\u0018\u0003 \u0001(\r\u0012\u0019\n\u0011resolution_height\u0018\u0004 \u0001(\r\u0012\u000f\n\u0007obj_num\u0018\u0005 \u0001(\r\u0012-\n\tinfo_list\u0018\u0006 \u0003(\u000b2\u001a.autel.protocol.ObjectInfo\"-\n\u0013DetectTargetTypeSet\u0012\u0016\n\u000etargetTypeList\u0018\u0001 \u0003(\r\"W\n\u0014TrackSelectTargetMsg\u0012\u000f\n\u0007start_x\u0018\u0001 \u0001(\u0002\u0012\u000f\n\u0007start_y\u0018\u0002 \u0001(\u0002\u0012\r\n\u0005width\u0018\u0003 \u0001(\u0002\u0012\u000e\n\u0006height\u0018\u0004 \u0001(\u0002\"M\n\u000eAIDetectConfig\u0012\u0016\n\u000etargetTypeList\u0018\u0001 \u0003(\r\u0012\u0011\n\tsceneType\u0018\u0002 \u0001(\u0005\u0012\u0010\n\blensType\u0018\u0003 \u0001(\u0005*¾\u0002\n\u000bTARGET_TYPE\u0012\u0017\n\u0013TARGET_TYPE_UNKNOWN\u0010��\u0012\u0014\n\u0010TARGET_TYPE_BOAT\u0010\u0002\u0012\u0013\n\u000fTARGET_TYPE_CAR\u0010\u0003\u0012\u0016\n\u0012TARGET_TYPE_PERSON\u0010\u0004\u0012\u0017\n\u0013TARGET_TYPE_VEHICLE\u0010\u0006\u0012\u0018\n\u0014TARGET_TYPE_CIVILIAN\u0010\u001e\u0012\u0017\n\u0013TARGET_TYPE_SOLDIER\u0010\u001f\u0012\u001f\n\u001bTARGET_TYPE_ARMORED_VEHICLE\u0010 \u0012\u0019\n\u0015TARGET_TYPE_EQUIPMENT\u0010!\u0012\u001e\n\u001aTARGET_TYPE_AERIAL_VEHICLE\u0010\"\u0012\u0015\n\u0011TARGET_TYPE_SMOKE\u0010#\u0012\u0014\n\u0010TARGET_TYPE_FIRE\u0010$*^\n\u0014AI_DETECT_SCENE_TYPE\u0012\u0018\n\u0014SCENE_TYPE_UNIVERSAL\u0010��\u0012\u0017\n\u0013SCENE_TYPE_SECURITY\u0010\u0001\u0012\u0013\n\u000fSCENE_TYPE_GRID\u0010\u0002*\\\n\u0013AI_DETECT_LENS_TYPE\u0012\u0016\n\u0012LENCS_TYPE_VISIBLE\u0010��\u0012\u0017\n\u0013LENCS_TYPE_INFRARED\u0010\u0001\u0012\u0014\n\u0010LENCS_TYPE_NIGHT\u0010\u0002b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$AIDetectConfig.class */
    public static final class AIDetectConfig extends GeneratedMessageV3 implements AIDetectConfigOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TARGETTYPELIST_FIELD_NUMBER = 1;
        public static final int SCENETYPE_FIELD_NUMBER = 2;
        public static final int LENSTYPE_FIELD_NUMBER = 3;
        private static final AIDetectConfig DEFAULT_INSTANCE = new AIDetectConfig();
        private static final Parser<AIDetectConfig> PARSER = new AbstractParser<AIDetectConfig>() { // from class: autel.protocol.AITrackMissionMessage.AIDetectConfig.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public AIDetectConfig m9parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new AIDetectConfig(codedInputStream, extensionRegistryLite);
            }
        };
        private Internal.IntList targetTypeList_;
        private int targetTypeListMemoizedSerializedSize;
        private int sceneType_;
        private int lensType_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$AIDetectConfig$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AIDetectConfigOrBuilder {
            private int bitField0_;
            private Internal.IntList targetTypeList_;
            private int sceneType_;
            private int lensType_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AITrackMissionMessage.internal_static_autel_protocol_AIDetectConfig_descriptor;
            }

            private Builder() {
                this.targetTypeList_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.targetTypeList_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private void ensureTargetTypeListIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.targetTypeList_ = GeneratedMessageV3.mutableCopy(this.targetTypeList_);
                    this.bitField0_ |= 1;
                }
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AITrackMissionMessage.internal_static_autel_protocol_AIDetectConfig_fieldAccessorTable.ensureFieldAccessorsInitialized(AIDetectConfig.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m42clear() {
                super.clear();
                this.targetTypeList_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                this.sceneType_ = 0;
                this.lensType_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AITrackMissionMessage.internal_static_autel_protocol_AIDetectConfig_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AIDetectConfig m44getDefaultInstanceForType() {
                return AIDetectConfig.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AIDetectConfig m41build() throws UninitializedMessageException {
                AIDetectConfig aIDetectConfigM40buildPartial = m40buildPartial();
                if (aIDetectConfigM40buildPartial.isInitialized()) {
                    return aIDetectConfigM40buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(aIDetectConfigM40buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AIDetectConfig m40buildPartial() {
                AIDetectConfig aIDetectConfig = new AIDetectConfig(this);
                if ((this.bitField0_ & 1) != 0) {
                    this.targetTypeList_.makeImmutable();
                    this.bitField0_ &= -2;
                }
                aIDetectConfig.targetTypeList_ = this.targetTypeList_;
                aIDetectConfig.sceneType_ = this.sceneType_;
                aIDetectConfig.lensType_ = this.lensType_;
                onBuilt();
                return aIDetectConfig;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m47clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m31setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m30clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m29clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m28setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m27addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m36mergeFrom(Message message) {
                if (message instanceof AIDetectConfig) {
                    return mergeFrom((AIDetectConfig) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AIDetectConfig aIDetectConfig) {
                if (aIDetectConfig == AIDetectConfig.getDefaultInstance()) {
                    return this;
                }
                if (!aIDetectConfig.targetTypeList_.isEmpty()) {
                    if (this.targetTypeList_.isEmpty()) {
                        this.targetTypeList_ = aIDetectConfig.targetTypeList_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureTargetTypeListIsMutable();
                        this.targetTypeList_.addAll(aIDetectConfig.targetTypeList_);
                    }
                    onChanged();
                }
                if (aIDetectConfig.getSceneType() != 0) {
                    setSceneType(aIDetectConfig.getSceneType());
                }
                if (aIDetectConfig.getLensType() != 0) {
                    setLensType(aIDetectConfig.getLensType());
                }
                m25mergeUnknownFields(((GeneratedMessageV3) aIDetectConfig).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m45mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                AIDetectConfig aIDetectConfig = null;
                try {
                    try {
                        aIDetectConfig = (AIDetectConfig) AIDetectConfig.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw aIDetectConfig.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((AIDetectConfig) null);
                    }
                }
            }

            @Override // autel.protocol.AITrackMissionMessage.AIDetectConfigOrBuilder
            public List<Integer> getTargetTypeListList() {
                return (this.bitField0_ & 1) != 0 ? Collections.unmodifiableList(this.targetTypeList_) : this.targetTypeList_;
            }

            @Override // autel.protocol.AITrackMissionMessage.AIDetectConfigOrBuilder
            public int getTargetTypeListCount() {
                return this.targetTypeList_.size();
            }

            @Override // autel.protocol.AITrackMissionMessage.AIDetectConfigOrBuilder
            public int getTargetTypeList(int i) {
                return this.targetTypeList_.getInt(i);
            }

            public Builder setTargetTypeList(int i, int i2) {
                ensureTargetTypeListIsMutable();
                this.targetTypeList_.setInt(i, i2);
                onChanged();
                return this;
            }

            public Builder addTargetTypeList(int i) {
                ensureTargetTypeListIsMutable();
                this.targetTypeList_.addInt(i);
                onChanged();
                return this;
            }

            public Builder addAllTargetTypeList(Iterable<? extends Integer> iterable) {
                ensureTargetTypeListIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.targetTypeList_);
                onChanged();
                return this;
            }

            public Builder clearTargetTypeList() {
                this.targetTypeList_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.AIDetectConfigOrBuilder
            public int getSceneType() {
                return this.sceneType_;
            }

            public Builder setSceneType(int i) {
                this.sceneType_ = i;
                onChanged();
                return this;
            }

            public Builder clearSceneType() {
                this.sceneType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.AIDetectConfigOrBuilder
            public int getLensType() {
                return this.lensType_;
            }

            public Builder setLensType(int i) {
                this.lensType_ = i;
                onChanged();
                return this;
            }

            public Builder clearLensType() {
                this.lensType_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m26setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m25mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private AIDetectConfig(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.targetTypeListMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private AIDetectConfig() {
            this.targetTypeListMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.targetTypeList_ = GeneratedMessageV3.emptyIntList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v24, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private AIDetectConfig(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                if (!(z & true)) {
                                    boolean z3 = z;
                                    this.targetTypeList_ = GeneratedMessageV3.newIntList();
                                    z = z3 | true;
                                }
                                this.targetTypeList_.addInt(codedInputStream.readUInt32());
                            } else if (tag == 10) {
                                boolean z4 = z;
                                int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                if (!(z4 & true) && codedInputStream.getBytesUntilLimit() > 0) {
                                    boolean z5 = z;
                                    this.targetTypeList_ = GeneratedMessageV3.newIntList();
                                    z = z5 | true;
                                }
                                while (codedInputStream.getBytesUntilLimit() > 0) {
                                    this.targetTypeList_.addInt(codedInputStream.readUInt32());
                                }
                                codedInputStream.popLimit(iPushLimit);
                            } else if (tag == 16) {
                                this.sceneType_ = codedInputStream.readInt32();
                            } else if (tag == 24) {
                                this.lensType_ = codedInputStream.readInt32();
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
                        this.targetTypeList_.makeImmutable();
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.targetTypeList_.makeImmutable();
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AITrackMissionMessage.internal_static_autel_protocol_AIDetectConfig_descriptor;
        }

        public static AIDetectConfig parseFrom(ByteBuffer byteBuffer) {
            return (AIDetectConfig) PARSER.parseFrom(byteBuffer);
        }

        public static AIDetectConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (AIDetectConfig) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AIDetectConfig parseFrom(ByteString byteString) {
            return (AIDetectConfig) PARSER.parseFrom(byteString);
        }

        public static AIDetectConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (AIDetectConfig) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AIDetectConfig parseFrom(byte[] bArr) {
            return (AIDetectConfig) PARSER.parseFrom(bArr);
        }

        public static AIDetectConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (AIDetectConfig) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AIDetectConfig parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AIDetectConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AIDetectConfig parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AIDetectConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AIDetectConfig parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AIDetectConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5toBuilder();
        }

        public static Builder newBuilder(AIDetectConfig aIDetectConfig) {
            return DEFAULT_INSTANCE.m5toBuilder().mergeFrom(aIDetectConfig);
        }

        public static AIDetectConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AIDetectConfig> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AIDetectConfig();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AITrackMissionMessage.internal_static_autel_protocol_AIDetectConfig_fieldAccessorTable.ensureFieldAccessorsInitialized(AIDetectConfig.class, Builder.class);
        }

        @Override // autel.protocol.AITrackMissionMessage.AIDetectConfigOrBuilder
        public List<Integer> getTargetTypeListList() {
            return this.targetTypeList_;
        }

        @Override // autel.protocol.AITrackMissionMessage.AIDetectConfigOrBuilder
        public int getTargetTypeListCount() {
            return this.targetTypeList_.size();
        }

        @Override // autel.protocol.AITrackMissionMessage.AIDetectConfigOrBuilder
        public int getTargetTypeList(int i) {
            return this.targetTypeList_.getInt(i);
        }

        @Override // autel.protocol.AITrackMissionMessage.AIDetectConfigOrBuilder
        public int getSceneType() {
            return this.sceneType_;
        }

        @Override // autel.protocol.AITrackMissionMessage.AIDetectConfigOrBuilder
        public int getLensType() {
            return this.lensType_;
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
            if (getTargetTypeListList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(10);
                codedOutputStream.writeUInt32NoTag(this.targetTypeListMemoizedSerializedSize);
            }
            for (int i = 0; i < this.targetTypeList_.size(); i++) {
                codedOutputStream.writeUInt32NoTag(this.targetTypeList_.getInt(i));
            }
            int i2 = this.sceneType_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.lensType_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32SizeNoTag = 0;
            for (int i2 = 0; i2 < this.targetTypeList_.size(); i2++) {
                iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(this.targetTypeList_.getInt(i2)) + iComputeUInt32SizeNoTag;
            }
            int iComputeInt32Size = 0 + iComputeUInt32SizeNoTag;
            if (!getTargetTypeListList().isEmpty()) {
                iComputeInt32Size = CodedOutputStream.computeInt32SizeNoTag(iComputeUInt32SizeNoTag) + iComputeInt32Size + 1;
            }
            this.targetTypeListMemoizedSerializedSize = iComputeUInt32SizeNoTag;
            int i3 = this.sceneType_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.lensType_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AIDetectConfig)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            AIDetectConfig aIDetectConfig = (AIDetectConfig) obj;
            return getTargetTypeListList().equals(aIDetectConfig.getTargetTypeListList()) && getSceneType() == aIDetectConfig.getSceneType() && getLensType() == aIDetectConfig.getLensType() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) aIDetectConfig).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getTargetTypeListCount() > 0) {
                iHashCode = getTargetTypeListList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getLensType() + ((((getSceneType() + b.a(iHashCode, 37, 2, 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5toBuilder() {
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
        public Builder m2newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<AIDetectConfig> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public AIDetectConfig m8getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$AIDetectConfigOrBuilder.class */
    public interface AIDetectConfigOrBuilder extends MessageOrBuilder {
        List<Integer> getTargetTypeListList();

        int getTargetTypeListCount();

        int getTargetTypeList(int i);

        int getSceneType();

        int getLensType();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$AI_DETECT_LENS_TYPE.class */
    public enum AI_DETECT_LENS_TYPE implements ProtocolMessageEnum {
        LENCS_TYPE_VISIBLE(0),
        LENCS_TYPE_INFRARED(1),
        LENCS_TYPE_NIGHT(2),
        UNRECOGNIZED(-1);

        public static final int LENCS_TYPE_VISIBLE_VALUE = 0;
        public static final int LENCS_TYPE_INFRARED_VALUE = 1;
        public static final int LENCS_TYPE_NIGHT_VALUE = 2;
        private static final Internal.EnumLiteMap<AI_DETECT_LENS_TYPE> internalValueMap = new Internal.EnumLiteMap<AI_DETECT_LENS_TYPE>() { // from class: autel.protocol.AITrackMissionMessage.AI_DETECT_LENS_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AI_DETECT_LENS_TYPE m49findValueByNumber(int i) {
                return AI_DETECT_LENS_TYPE.forNumber(i);
            }
        };
        private static final AI_DETECT_LENS_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static AI_DETECT_LENS_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static AI_DETECT_LENS_TYPE forNumber(int i) {
            if (i == 0) {
                return LENCS_TYPE_VISIBLE;
            }
            if (i == 1) {
                return LENCS_TYPE_INFRARED;
            }
            if (i != 2) {
                return null;
            }
            return LENCS_TYPE_NIGHT;
        }

        public static Internal.EnumLiteMap<AI_DETECT_LENS_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) AITrackMissionMessage.getDescriptor().getEnumTypes().get(2);
        }

        public static AI_DETECT_LENS_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        AI_DETECT_LENS_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$AI_DETECT_SCENE_TYPE.class */
    public enum AI_DETECT_SCENE_TYPE implements ProtocolMessageEnum {
        SCENE_TYPE_UNIVERSAL(0),
        SCENE_TYPE_SECURITY(1),
        SCENE_TYPE_GRID(2),
        UNRECOGNIZED(-1);

        public static final int SCENE_TYPE_UNIVERSAL_VALUE = 0;
        public static final int SCENE_TYPE_SECURITY_VALUE = 1;
        public static final int SCENE_TYPE_GRID_VALUE = 2;
        private static final Internal.EnumLiteMap<AI_DETECT_SCENE_TYPE> internalValueMap = new Internal.EnumLiteMap<AI_DETECT_SCENE_TYPE>() { // from class: autel.protocol.AITrackMissionMessage.AI_DETECT_SCENE_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AI_DETECT_SCENE_TYPE m51findValueByNumber(int i) {
                return AI_DETECT_SCENE_TYPE.forNumber(i);
            }
        };
        private static final AI_DETECT_SCENE_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static AI_DETECT_SCENE_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static AI_DETECT_SCENE_TYPE forNumber(int i) {
            if (i == 0) {
                return SCENE_TYPE_UNIVERSAL;
            }
            if (i == 1) {
                return SCENE_TYPE_SECURITY;
            }
            if (i != 2) {
                return null;
            }
            return SCENE_TYPE_GRID;
        }

        public static Internal.EnumLiteMap<AI_DETECT_SCENE_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) AITrackMissionMessage.getDescriptor().getEnumTypes().get(1);
        }

        public static AI_DETECT_SCENE_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        AI_DETECT_SCENE_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$DetectAreaInfo.class */
    public static final class DetectAreaInfo extends GeneratedMessageV3 implements DetectAreaInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        public static final int FRAME_ID_FIELD_NUMBER = 2;
        public static final int RESOLUTION_WIDTH_FIELD_NUMBER = 3;
        public static final int RESOLUTION_HEIGHT_FIELD_NUMBER = 4;
        public static final int OBJ_NUM_FIELD_NUMBER = 5;
        public static final int INFO_LIST_FIELD_NUMBER = 6;
        private static final DetectAreaInfo DEFAULT_INSTANCE = new DetectAreaInfo();
        private static final Parser<DetectAreaInfo> PARSER = new AbstractParser<DetectAreaInfo>() { // from class: autel.protocol.AITrackMissionMessage.DetectAreaInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DetectAreaInfo m60parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DetectAreaInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private long timestamp_;
        private int frameId_;
        private int resolutionWidth_;
        private int resolutionHeight_;
        private int objNum_;
        private List<DetectObjectInfo> infoList_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$DetectAreaInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DetectAreaInfoOrBuilder {
            private int bitField0_;
            private long timestamp_;
            private int frameId_;
            private int resolutionWidth_;
            private int resolutionHeight_;
            private int objNum_;
            private List<DetectObjectInfo> infoList_;
            private RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> infoListBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AITrackMissionMessage.internal_static_autel_protocol_DetectAreaInfo_descriptor;
            }

            private Builder() {
                this.infoList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.infoList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getInfoListFieldBuilder();
                }
            }

            private void ensureInfoListIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.infoList_ = new ArrayList(this.infoList_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> getInfoListFieldBuilder() {
                if (this.infoListBuilder_ == null) {
                    this.infoListBuilder_ = new RepeatedFieldBuilderV3<>(this.infoList_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.infoList_ = null;
                }
                return this.infoListBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AITrackMissionMessage.internal_static_autel_protocol_DetectAreaInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DetectAreaInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m93clear() {
                super.clear();
                this.timestamp_ = DetectAreaInfo.serialVersionUID;
                this.frameId_ = 0;
                this.resolutionWidth_ = 0;
                this.resolutionHeight_ = 0;
                this.objNum_ = 0;
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.infoList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AITrackMissionMessage.internal_static_autel_protocol_DetectAreaInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectAreaInfo m95getDefaultInstanceForType() {
                return DetectAreaInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectAreaInfo m92build() throws UninitializedMessageException {
                DetectAreaInfo detectAreaInfoM91buildPartial = m91buildPartial();
                if (detectAreaInfoM91buildPartial.isInitialized()) {
                    return detectAreaInfoM91buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(detectAreaInfoM91buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectAreaInfo m91buildPartial() {
                DetectAreaInfo detectAreaInfo = new DetectAreaInfo(this);
                int i = this.bitField0_;
                detectAreaInfo.timestamp_ = this.timestamp_;
                detectAreaInfo.frameId_ = this.frameId_;
                detectAreaInfo.resolutionWidth_ = this.resolutionWidth_;
                detectAreaInfo.resolutionHeight_ = this.resolutionHeight_;
                detectAreaInfo.objNum_ = this.objNum_;
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.infoList_ = Collections.unmodifiableList(this.infoList_);
                        this.bitField0_ &= -2;
                    }
                    detectAreaInfo.infoList_ = this.infoList_;
                } else {
                    detectAreaInfo.infoList_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return detectAreaInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m98clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m82setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m81clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m80clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m79setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m78addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m87mergeFrom(Message message) {
                if (message instanceof DetectAreaInfo) {
                    return mergeFrom((DetectAreaInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DetectAreaInfo detectAreaInfo) {
                if (detectAreaInfo == DetectAreaInfo.getDefaultInstance()) {
                    return this;
                }
                if (detectAreaInfo.getTimestamp() != DetectAreaInfo.serialVersionUID) {
                    setTimestamp(detectAreaInfo.getTimestamp());
                }
                if (detectAreaInfo.getFrameId() != 0) {
                    setFrameId(detectAreaInfo.getFrameId());
                }
                if (detectAreaInfo.getResolutionWidth() != 0) {
                    setResolutionWidth(detectAreaInfo.getResolutionWidth());
                }
                if (detectAreaInfo.getResolutionHeight() != 0) {
                    setResolutionHeight(detectAreaInfo.getResolutionHeight());
                }
                if (detectAreaInfo.getObjNum() != 0) {
                    setObjNum(detectAreaInfo.getObjNum());
                }
                if (this.infoListBuilder_ == null) {
                    if (!detectAreaInfo.infoList_.isEmpty()) {
                        if (this.infoList_.isEmpty()) {
                            this.infoList_ = detectAreaInfo.infoList_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureInfoListIsMutable();
                            this.infoList_.addAll(detectAreaInfo.infoList_);
                        }
                        onChanged();
                    }
                } else if (!detectAreaInfo.infoList_.isEmpty()) {
                    if (this.infoListBuilder_.isEmpty()) {
                        this.infoListBuilder_.dispose();
                        this.infoListBuilder_ = null;
                        this.infoList_ = detectAreaInfo.infoList_;
                        this.bitField0_ &= -2;
                        this.infoListBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getInfoListFieldBuilder() : null;
                    } else {
                        this.infoListBuilder_.addAllMessages(detectAreaInfo.infoList_);
                    }
                }
                m76mergeUnknownFields(((GeneratedMessageV3) detectAreaInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m96mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DetectAreaInfo detectAreaInfo = null;
                try {
                    try {
                        detectAreaInfo = (DetectAreaInfo) DetectAreaInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw detectAreaInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DetectAreaInfo) null);
                    }
                }
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
            public long getTimestamp() {
                return this.timestamp_;
            }

            public Builder setTimestamp(long j) {
                this.timestamp_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimestamp() {
                this.timestamp_ = DetectAreaInfo.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
            public int getFrameId() {
                return this.frameId_;
            }

            public Builder setFrameId(int i) {
                this.frameId_ = i;
                onChanged();
                return this;
            }

            public Builder clearFrameId() {
                this.frameId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
            public int getResolutionWidth() {
                return this.resolutionWidth_;
            }

            public Builder setResolutionWidth(int i) {
                this.resolutionWidth_ = i;
                onChanged();
                return this;
            }

            public Builder clearResolutionWidth() {
                this.resolutionWidth_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
            public int getResolutionHeight() {
                return this.resolutionHeight_;
            }

            public Builder setResolutionHeight(int i) {
                this.resolutionHeight_ = i;
                onChanged();
                return this;
            }

            public Builder clearResolutionHeight() {
                this.resolutionHeight_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
            public int getObjNum() {
                return this.objNum_;
            }

            public Builder setObjNum(int i) {
                this.objNum_ = i;
                onChanged();
                return this;
            }

            public Builder clearObjNum() {
                this.objNum_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
            public List<DetectObjectInfo> getInfoListList() {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.infoList_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
            public int getInfoListCount() {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.infoList_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
            public DetectObjectInfo getInfoList(int i) {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.infoList_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setInfoList(int i, DetectObjectInfo detectObjectInfo) {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    detectObjectInfo.getClass();
                    ensureInfoListIsMutable();
                    this.infoList_.set(i, detectObjectInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, detectObjectInfo);
                }
                return this;
            }

            public Builder setInfoList(int i, DetectObjectInfo.Builder builder) {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureInfoListIsMutable();
                    this.infoList_.set(i, builder.m139build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m139build());
                }
                return this;
            }

            public Builder addInfoList(DetectObjectInfo detectObjectInfo) {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    detectObjectInfo.getClass();
                    ensureInfoListIsMutable();
                    this.infoList_.add(detectObjectInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(detectObjectInfo);
                }
                return this;
            }

            public Builder addInfoList(int i, DetectObjectInfo detectObjectInfo) {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    detectObjectInfo.getClass();
                    ensureInfoListIsMutable();
                    this.infoList_.add(i, detectObjectInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, detectObjectInfo);
                }
                return this;
            }

            public Builder addInfoList(DetectObjectInfo.Builder builder) {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureInfoListIsMutable();
                    this.infoList_.add(builder.m139build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m139build());
                }
                return this;
            }

            public Builder addInfoList(int i, DetectObjectInfo.Builder builder) {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureInfoListIsMutable();
                    this.infoList_.add(i, builder.m139build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m139build());
                }
                return this;
            }

            public Builder addAllInfoList(Iterable<? extends DetectObjectInfo> iterable) {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureInfoListIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.infoList_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearInfoList() {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.infoList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeInfoList(int i) {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureInfoListIsMutable();
                    this.infoList_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public DetectObjectInfo.Builder getInfoListBuilder(int i) {
                return getInfoListFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
            public DetectObjectInfoOrBuilder getInfoListOrBuilder(int i) {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.infoList_.get(i) : (DetectObjectInfoOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
            public List<? extends DetectObjectInfoOrBuilder> getInfoListOrBuilderList() {
                RepeatedFieldBuilderV3<DetectObjectInfo, DetectObjectInfo.Builder, DetectObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.infoList_);
            }

            public DetectObjectInfo.Builder addInfoListBuilder() {
                return getInfoListFieldBuilder().addBuilder(DetectObjectInfo.getDefaultInstance());
            }

            public DetectObjectInfo.Builder addInfoListBuilder(int i) {
                return getInfoListFieldBuilder().addBuilder(i, DetectObjectInfo.getDefaultInstance());
            }

            public List<DetectObjectInfo.Builder> getInfoListBuilderList() {
                return getInfoListFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m77setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m76mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DetectAreaInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DetectAreaInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.infoList_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DetectAreaInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.timestamp_ = codedInputStream.readUInt64();
                                } else if (tag == 16) {
                                    this.frameId_ = codedInputStream.readUInt32();
                                } else if (tag == 24) {
                                    this.resolutionWidth_ = codedInputStream.readUInt32();
                                } else if (tag == 32) {
                                    this.resolutionHeight_ = codedInputStream.readUInt32();
                                } else if (tag == 40) {
                                    this.objNum_ = codedInputStream.readUInt32();
                                } else if (tag == 50) {
                                    if (!(z & true)) {
                                        boolean z3 = z;
                                        this.infoList_ = new ArrayList();
                                        z = z3 | true;
                                    }
                                    this.infoList_.add((DetectObjectInfo) codedInputStream.readMessage(DetectObjectInfo.parser(), extensionRegistryLite));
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
                        this.infoList_ = Collections.unmodifiableList(this.infoList_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.infoList_ = Collections.unmodifiableList(this.infoList_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AITrackMissionMessage.internal_static_autel_protocol_DetectAreaInfo_descriptor;
        }

        public static DetectAreaInfo parseFrom(ByteBuffer byteBuffer) {
            return (DetectAreaInfo) PARSER.parseFrom(byteBuffer);
        }

        public static DetectAreaInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DetectAreaInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DetectAreaInfo parseFrom(ByteString byteString) {
            return (DetectAreaInfo) PARSER.parseFrom(byteString);
        }

        public static DetectAreaInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DetectAreaInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DetectAreaInfo parseFrom(byte[] bArr) {
            return (DetectAreaInfo) PARSER.parseFrom(bArr);
        }

        public static DetectAreaInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DetectAreaInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DetectAreaInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DetectAreaInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DetectAreaInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DetectAreaInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DetectAreaInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DetectAreaInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m56toBuilder();
        }

        public static Builder newBuilder(DetectAreaInfo detectAreaInfo) {
            return DEFAULT_INSTANCE.m56toBuilder().mergeFrom(detectAreaInfo);
        }

        public static DetectAreaInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DetectAreaInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DetectAreaInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AITrackMissionMessage.internal_static_autel_protocol_DetectAreaInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DetectAreaInfo.class, Builder.class);
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
        public long getTimestamp() {
            return this.timestamp_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
        public int getFrameId() {
            return this.frameId_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
        public int getResolutionWidth() {
            return this.resolutionWidth_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
        public int getResolutionHeight() {
            return this.resolutionHeight_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
        public int getObjNum() {
            return this.objNum_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
        public List<DetectObjectInfo> getInfoListList() {
            return this.infoList_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
        public List<? extends DetectObjectInfoOrBuilder> getInfoListOrBuilderList() {
            return this.infoList_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
        public int getInfoListCount() {
            return this.infoList_.size();
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
        public DetectObjectInfo getInfoList(int i) {
            return this.infoList_.get(i);
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectAreaInfoOrBuilder
        public DetectObjectInfoOrBuilder getInfoListOrBuilder(int i) {
            return this.infoList_.get(i);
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
            long j = this.timestamp_;
            if (j != serialVersionUID) {
                codedOutputStream.writeUInt64(1, j);
            }
            int i = this.frameId_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            int i2 = this.resolutionWidth_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(3, i2);
            }
            int i3 = this.resolutionHeight_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(4, i3);
            }
            int i4 = this.objNum_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(5, i4);
            }
            for (int i5 = 0; i5 < this.infoList_.size(); i5++) {
                codedOutputStream.writeMessage(6, this.infoList_.get(i5));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            long j = this.timestamp_;
            int iComputeUInt64Size = j != serialVersionUID ? CodedOutputStream.computeUInt64Size(1, j) + 0 : 0;
            int i2 = this.frameId_;
            if (i2 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeUInt32Size(2, i2) + iComputeUInt64Size;
            }
            int i3 = this.resolutionWidth_;
            if (i3 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeUInt32Size(3, i3) + iComputeUInt64Size;
            }
            int i4 = this.resolutionHeight_;
            if (i4 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeUInt32Size(4, i4) + iComputeUInt64Size;
            }
            int i5 = this.objNum_;
            if (i5 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeUInt32Size(5, i5) + iComputeUInt64Size;
            }
            for (int i6 = 0; i6 < this.infoList_.size(); i6++) {
                iComputeUInt64Size = CodedOutputStream.computeMessageSize(6, this.infoList_.get(i6)) + iComputeUInt64Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt64Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DetectAreaInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DetectAreaInfo detectAreaInfo = (DetectAreaInfo) obj;
            return getTimestamp() == detectAreaInfo.getTimestamp() && getFrameId() == detectAreaInfo.getFrameId() && getResolutionWidth() == detectAreaInfo.getResolutionWidth() && getResolutionHeight() == detectAreaInfo.getResolutionHeight() && getObjNum() == detectAreaInfo.getObjNum() && getInfoListList().equals(detectAreaInfo.getInfoListList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) detectAreaInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int objNum = getObjNum() + ((((getResolutionHeight() + ((((getResolutionWidth() + ((((getFrameId() + ((((Internal.hashLong(getTimestamp()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53);
            if (getInfoListCount() > 0) {
                objNum = getInfoListList().hashCode() + b.a(objNum, 37, 6, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (objNum * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m57newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m56toBuilder() {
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
        public Builder m53newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DetectAreaInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DetectAreaInfo m59getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$DetectAreaInfoOrBuilder.class */
    public interface DetectAreaInfoOrBuilder extends MessageOrBuilder {
        long getTimestamp();

        int getFrameId();

        int getResolutionWidth();

        int getResolutionHeight();

        int getObjNum();

        List<DetectObjectInfo> getInfoListList();

        DetectObjectInfo getInfoList(int i);

        int getInfoListCount();

        List<? extends DetectObjectInfoOrBuilder> getInfoListOrBuilderList();

        DetectObjectInfoOrBuilder getInfoListOrBuilder(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$DetectObjectInfo.class */
    public static final class DetectObjectInfo extends GeneratedMessageV3 implements DetectObjectInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int START_X_FIELD_NUMBER = 1;
        public static final int START_Y_FIELD_NUMBER = 2;
        public static final int WIDTH_FIELD_NUMBER = 3;
        public static final int HEIGHT_FIELD_NUMBER = 4;
        public static final int TYPE_FIELD_NUMBER = 5;
        public static final int STATUS_FIELD_NUMBER = 6;
        private static final DetectObjectInfo DEFAULT_INSTANCE = new DetectObjectInfo();
        private static final Parser<DetectObjectInfo> PARSER = new AbstractParser<DetectObjectInfo>() { // from class: autel.protocol.AITrackMissionMessage.DetectObjectInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DetectObjectInfo m107parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DetectObjectInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private int startX_;
        private int startY_;
        private int width_;
        private int height_;
        private int type_;
        private int status_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$DetectObjectInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DetectObjectInfoOrBuilder {
            private int startX_;
            private int startY_;
            private int width_;
            private int height_;
            private int type_;
            private int status_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AITrackMissionMessage.internal_static_autel_protocol_DetectObjectInfo_descriptor;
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
                return AITrackMissionMessage.internal_static_autel_protocol_DetectObjectInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DetectObjectInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m140clear() {
                super.clear();
                this.startX_ = 0;
                this.startY_ = 0;
                this.width_ = 0;
                this.height_ = 0;
                this.type_ = 0;
                this.status_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AITrackMissionMessage.internal_static_autel_protocol_DetectObjectInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectObjectInfo m142getDefaultInstanceForType() {
                return DetectObjectInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectObjectInfo m139build() throws UninitializedMessageException {
                DetectObjectInfo detectObjectInfoM138buildPartial = m138buildPartial();
                if (detectObjectInfoM138buildPartial.isInitialized()) {
                    return detectObjectInfoM138buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(detectObjectInfoM138buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectObjectInfo m138buildPartial() {
                DetectObjectInfo detectObjectInfo = new DetectObjectInfo(this);
                detectObjectInfo.startX_ = this.startX_;
                detectObjectInfo.startY_ = this.startY_;
                detectObjectInfo.width_ = this.width_;
                detectObjectInfo.height_ = this.height_;
                detectObjectInfo.type_ = this.type_;
                detectObjectInfo.status_ = this.status_;
                onBuilt();
                return detectObjectInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m145clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m129setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m128clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m127clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m126setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m125addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m134mergeFrom(Message message) {
                if (message instanceof DetectObjectInfo) {
                    return mergeFrom((DetectObjectInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DetectObjectInfo detectObjectInfo) {
                if (detectObjectInfo == DetectObjectInfo.getDefaultInstance()) {
                    return this;
                }
                if (detectObjectInfo.getStartX() != 0) {
                    setStartX(detectObjectInfo.getStartX());
                }
                if (detectObjectInfo.getStartY() != 0) {
                    setStartY(detectObjectInfo.getStartY());
                }
                if (detectObjectInfo.getWidth() != 0) {
                    setWidth(detectObjectInfo.getWidth());
                }
                if (detectObjectInfo.getHeight() != 0) {
                    setHeight(detectObjectInfo.getHeight());
                }
                if (detectObjectInfo.getType() != 0) {
                    setType(detectObjectInfo.getType());
                }
                if (detectObjectInfo.getStatus() != 0) {
                    setStatus(detectObjectInfo.getStatus());
                }
                m123mergeUnknownFields(((GeneratedMessageV3) detectObjectInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m143mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DetectObjectInfo detectObjectInfo = null;
                try {
                    try {
                        detectObjectInfo = (DetectObjectInfo) DetectObjectInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw detectObjectInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DetectObjectInfo) null);
                    }
                }
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
            public int getStartX() {
                return this.startX_;
            }

            public Builder setStartX(int i) {
                this.startX_ = i;
                onChanged();
                return this;
            }

            public Builder clearStartX() {
                this.startX_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
            public int getStartY() {
                return this.startY_;
            }

            public Builder setStartY(int i) {
                this.startY_ = i;
                onChanged();
                return this;
            }

            public Builder clearStartY() {
                this.startY_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
            public int getWidth() {
                return this.width_;
            }

            public Builder setWidth(int i) {
                this.width_ = i;
                onChanged();
                return this;
            }

            public Builder clearWidth() {
                this.width_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
            public int getHeight() {
                return this.height_;
            }

            public Builder setHeight(int i) {
                this.height_ = i;
                onChanged();
                return this;
            }

            public Builder clearHeight() {
                this.height_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
            public int getType() {
                return this.type_;
            }

            public Builder setType(int i) {
                this.type_ = i;
                onChanged();
                return this;
            }

            public Builder clearType() {
                this.type_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
            public int getStatus() {
                return this.status_;
            }

            public Builder setStatus(int i) {
                this.status_ = i;
                onChanged();
                return this;
            }

            public Builder clearStatus() {
                this.status_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m124setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m123mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DetectObjectInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DetectObjectInfo() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DetectObjectInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                        this.startX_ = codedInputStream.readUInt32();
                                    } else if (tag == 16) {
                                        this.startY_ = codedInputStream.readUInt32();
                                    } else if (tag == 24) {
                                        this.width_ = codedInputStream.readUInt32();
                                    } else if (tag == 32) {
                                        this.height_ = codedInputStream.readUInt32();
                                    } else if (tag == 40) {
                                        this.type_ = codedInputStream.readUInt32();
                                    } else if (tag == 48) {
                                        this.status_ = codedInputStream.readUInt32();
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
            return AITrackMissionMessage.internal_static_autel_protocol_DetectObjectInfo_descriptor;
        }

        public static DetectObjectInfo parseFrom(ByteBuffer byteBuffer) {
            return (DetectObjectInfo) PARSER.parseFrom(byteBuffer);
        }

        public static DetectObjectInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DetectObjectInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DetectObjectInfo parseFrom(ByteString byteString) {
            return (DetectObjectInfo) PARSER.parseFrom(byteString);
        }

        public static DetectObjectInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DetectObjectInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DetectObjectInfo parseFrom(byte[] bArr) {
            return (DetectObjectInfo) PARSER.parseFrom(bArr);
        }

        public static DetectObjectInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DetectObjectInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DetectObjectInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DetectObjectInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DetectObjectInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DetectObjectInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DetectObjectInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DetectObjectInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m103toBuilder();
        }

        public static Builder newBuilder(DetectObjectInfo detectObjectInfo) {
            return DEFAULT_INSTANCE.m103toBuilder().mergeFrom(detectObjectInfo);
        }

        public static DetectObjectInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DetectObjectInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DetectObjectInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AITrackMissionMessage.internal_static_autel_protocol_DetectObjectInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(DetectObjectInfo.class, Builder.class);
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
        public int getStartX() {
            return this.startX_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
        public int getStartY() {
            return this.startY_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
        public int getWidth() {
            return this.width_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
        public int getHeight() {
            return this.height_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
        public int getType() {
            return this.type_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectObjectInfoOrBuilder
        public int getStatus() {
            return this.status_;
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
            int i = this.startX_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.startY_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            int i3 = this.width_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(3, i3);
            }
            int i4 = this.height_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(4, i4);
            }
            int i5 = this.type_;
            if (i5 != 0) {
                codedOutputStream.writeUInt32(5, i5);
            }
            int i6 = this.status_;
            if (i6 != 0) {
                codedOutputStream.writeUInt32(6, i6);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            int i2 = this.startX_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.startY_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i3) + iComputeUInt32Size;
            }
            int i4 = this.width_;
            if (i4 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(3, i4) + iComputeUInt32Size;
            }
            int i5 = this.height_;
            if (i5 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(4, i5) + iComputeUInt32Size;
            }
            int i6 = this.type_;
            if (i6 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(5, i6) + iComputeUInt32Size;
            }
            int i7 = this.status_;
            if (i7 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(6, i7) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DetectObjectInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DetectObjectInfo detectObjectInfo = (DetectObjectInfo) obj;
            return getStartX() == detectObjectInfo.getStartX() && getStartY() == detectObjectInfo.getStartY() && getWidth() == detectObjectInfo.getWidth() && getHeight() == detectObjectInfo.getHeight() && getType() == detectObjectInfo.getType() && getStatus() == detectObjectInfo.getStatus() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) detectObjectInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getStatus() + ((((getType() + ((((getHeight() + ((((getWidth() + ((((getStartY() + ((((getStartX() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m104newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m103toBuilder() {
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
        public Builder m100newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DetectObjectInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DetectObjectInfo m106getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$DetectObjectInfoOrBuilder.class */
    public interface DetectObjectInfoOrBuilder extends MessageOrBuilder {
        int getStartX();

        int getStartY();

        int getWidth();

        int getHeight();

        int getType();

        int getStatus();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$DetectTargetTypeSet.class */
    public static final class DetectTargetTypeSet extends GeneratedMessageV3 implements DetectTargetTypeSetOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TARGETTYPELIST_FIELD_NUMBER = 1;
        private static final DetectTargetTypeSet DEFAULT_INSTANCE = new DetectTargetTypeSet();
        private static final Parser<DetectTargetTypeSet> PARSER = new AbstractParser<DetectTargetTypeSet>() { // from class: autel.protocol.AITrackMissionMessage.DetectTargetTypeSet.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DetectTargetTypeSet m154parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DetectTargetTypeSet(codedInputStream, extensionRegistryLite);
            }
        };
        private Internal.IntList targetTypeList_;
        private int targetTypeListMemoizedSerializedSize;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$DetectTargetTypeSet$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DetectTargetTypeSetOrBuilder {
            private int bitField0_;
            private Internal.IntList targetTypeList_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AITrackMissionMessage.internal_static_autel_protocol_DetectTargetTypeSet_descriptor;
            }

            private Builder() {
                this.targetTypeList_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.targetTypeList_ = GeneratedMessageV3.emptyIntList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            private void ensureTargetTypeListIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.targetTypeList_ = GeneratedMessageV3.mutableCopy(this.targetTypeList_);
                    this.bitField0_ |= 1;
                }
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AITrackMissionMessage.internal_static_autel_protocol_DetectTargetTypeSet_fieldAccessorTable.ensureFieldAccessorsInitialized(DetectTargetTypeSet.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m187clear() {
                super.clear();
                this.targetTypeList_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AITrackMissionMessage.internal_static_autel_protocol_DetectTargetTypeSet_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectTargetTypeSet m189getDefaultInstanceForType() {
                return DetectTargetTypeSet.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectTargetTypeSet m186build() throws UninitializedMessageException {
                DetectTargetTypeSet detectTargetTypeSetM185buildPartial = m185buildPartial();
                if (detectTargetTypeSetM185buildPartial.isInitialized()) {
                    return detectTargetTypeSetM185buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(detectTargetTypeSetM185buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DetectTargetTypeSet m185buildPartial() {
                DetectTargetTypeSet detectTargetTypeSet = new DetectTargetTypeSet(this);
                if ((this.bitField0_ & 1) != 0) {
                    this.targetTypeList_.makeImmutable();
                    this.bitField0_ &= -2;
                }
                detectTargetTypeSet.targetTypeList_ = this.targetTypeList_;
                onBuilt();
                return detectTargetTypeSet;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m192clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m176setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m175clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m174clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m173setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m172addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m181mergeFrom(Message message) {
                if (message instanceof DetectTargetTypeSet) {
                    return mergeFrom((DetectTargetTypeSet) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DetectTargetTypeSet detectTargetTypeSet) {
                if (detectTargetTypeSet == DetectTargetTypeSet.getDefaultInstance()) {
                    return this;
                }
                if (!detectTargetTypeSet.targetTypeList_.isEmpty()) {
                    if (this.targetTypeList_.isEmpty()) {
                        this.targetTypeList_ = detectTargetTypeSet.targetTypeList_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureTargetTypeListIsMutable();
                        this.targetTypeList_.addAll(detectTargetTypeSet.targetTypeList_);
                    }
                    onChanged();
                }
                m170mergeUnknownFields(((GeneratedMessageV3) detectTargetTypeSet).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m190mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DetectTargetTypeSet detectTargetTypeSet = null;
                try {
                    try {
                        detectTargetTypeSet = (DetectTargetTypeSet) DetectTargetTypeSet.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw detectTargetTypeSet.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DetectTargetTypeSet) null);
                    }
                }
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectTargetTypeSetOrBuilder
            public List<Integer> getTargetTypeListList() {
                return (this.bitField0_ & 1) != 0 ? Collections.unmodifiableList(this.targetTypeList_) : this.targetTypeList_;
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectTargetTypeSetOrBuilder
            public int getTargetTypeListCount() {
                return this.targetTypeList_.size();
            }

            @Override // autel.protocol.AITrackMissionMessage.DetectTargetTypeSetOrBuilder
            public int getTargetTypeList(int i) {
                return this.targetTypeList_.getInt(i);
            }

            public Builder setTargetTypeList(int i, int i2) {
                ensureTargetTypeListIsMutable();
                this.targetTypeList_.setInt(i, i2);
                onChanged();
                return this;
            }

            public Builder addTargetTypeList(int i) {
                ensureTargetTypeListIsMutable();
                this.targetTypeList_.addInt(i);
                onChanged();
                return this;
            }

            public Builder addAllTargetTypeList(Iterable<? extends Integer> iterable) {
                ensureTargetTypeListIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.targetTypeList_);
                onChanged();
                return this;
            }

            public Builder clearTargetTypeList() {
                this.targetTypeList_ = GeneratedMessageV3.emptyIntList();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m171setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m170mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DetectTargetTypeSet(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.targetTypeListMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private DetectTargetTypeSet() {
            this.targetTypeListMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.targetTypeList_ = GeneratedMessageV3.emptyIntList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v24, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DetectTargetTypeSet(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                        this.targetTypeList_ = GeneratedMessageV3.newIntList();
                                        z = z3 | true;
                                    }
                                    this.targetTypeList_.addInt(codedInputStream.readUInt32());
                                } else if (tag == 10) {
                                    boolean z4 = z;
                                    int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    if (!(z4 & true) && codedInputStream.getBytesUntilLimit() > 0) {
                                        boolean z5 = z;
                                        this.targetTypeList_ = GeneratedMessageV3.newIntList();
                                        z = z5 | true;
                                    }
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        this.targetTypeList_.addInt(codedInputStream.readUInt32());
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
                        this.targetTypeList_.makeImmutable();
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.targetTypeList_.makeImmutable();
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AITrackMissionMessage.internal_static_autel_protocol_DetectTargetTypeSet_descriptor;
        }

        public static DetectTargetTypeSet parseFrom(ByteBuffer byteBuffer) {
            return (DetectTargetTypeSet) PARSER.parseFrom(byteBuffer);
        }

        public static DetectTargetTypeSet parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DetectTargetTypeSet) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DetectTargetTypeSet parseFrom(ByteString byteString) {
            return (DetectTargetTypeSet) PARSER.parseFrom(byteString);
        }

        public static DetectTargetTypeSet parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DetectTargetTypeSet) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DetectTargetTypeSet parseFrom(byte[] bArr) {
            return (DetectTargetTypeSet) PARSER.parseFrom(bArr);
        }

        public static DetectTargetTypeSet parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DetectTargetTypeSet) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DetectTargetTypeSet parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DetectTargetTypeSet parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DetectTargetTypeSet parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DetectTargetTypeSet parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DetectTargetTypeSet parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DetectTargetTypeSet parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m150toBuilder();
        }

        public static Builder newBuilder(DetectTargetTypeSet detectTargetTypeSet) {
            return DEFAULT_INSTANCE.m150toBuilder().mergeFrom(detectTargetTypeSet);
        }

        public static DetectTargetTypeSet getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DetectTargetTypeSet> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DetectTargetTypeSet();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AITrackMissionMessage.internal_static_autel_protocol_DetectTargetTypeSet_fieldAccessorTable.ensureFieldAccessorsInitialized(DetectTargetTypeSet.class, Builder.class);
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectTargetTypeSetOrBuilder
        public List<Integer> getTargetTypeListList() {
            return this.targetTypeList_;
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectTargetTypeSetOrBuilder
        public int getTargetTypeListCount() {
            return this.targetTypeList_.size();
        }

        @Override // autel.protocol.AITrackMissionMessage.DetectTargetTypeSetOrBuilder
        public int getTargetTypeList(int i) {
            return this.targetTypeList_.getInt(i);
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
            if (getTargetTypeListList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(10);
                codedOutputStream.writeUInt32NoTag(this.targetTypeListMemoizedSerializedSize);
            }
            for (int i = 0; i < this.targetTypeList_.size(); i++) {
                codedOutputStream.writeUInt32NoTag(this.targetTypeList_.getInt(i));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32SizeNoTag = 0;
            for (int i2 = 0; i2 < this.targetTypeList_.size(); i2++) {
                iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(this.targetTypeList_.getInt(i2)) + iComputeUInt32SizeNoTag;
            }
            int iComputeInt32SizeNoTag = 0 + iComputeUInt32SizeNoTag;
            if (!getTargetTypeListList().isEmpty()) {
                iComputeInt32SizeNoTag = CodedOutputStream.computeInt32SizeNoTag(iComputeUInt32SizeNoTag) + iComputeInt32SizeNoTag + 1;
            }
            this.targetTypeListMemoizedSerializedSize = iComputeUInt32SizeNoTag;
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32SizeNoTag;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DetectTargetTypeSet)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DetectTargetTypeSet detectTargetTypeSet = (DetectTargetTypeSet) obj;
            return getTargetTypeListList().equals(detectTargetTypeSet.getTargetTypeListList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) detectTargetTypeSet).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getTargetTypeListCount() > 0) {
                iHashCode = getTargetTypeListList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + (iHashCode * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m151newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m150toBuilder() {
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
        public Builder m147newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DetectTargetTypeSet> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DetectTargetTypeSet m153getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$DetectTargetTypeSetOrBuilder.class */
    public interface DetectTargetTypeSetOrBuilder extends MessageOrBuilder {
        List<Integer> getTargetTypeListList();

        int getTargetTypeListCount();

        int getTargetTypeList(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$ObjectInfo.class */
    public static final class ObjectInfo extends GeneratedMessageV3 implements ObjectInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int START_X_FIELD_NUMBER = 1;
        public static final int START_Y_FIELD_NUMBER = 2;
        public static final int WIDTH_FIELD_NUMBER = 3;
        public static final int HEIGHT_FIELD_NUMBER = 4;
        public static final int TYPE_FIELD_NUMBER = 5;
        public static final int CONFIDENCE_FIELD_NUMBER = 6;
        public static final int OBJECT_ID_FIELD_NUMBER = 7;
        public static final int STATUS_FIELD_NUMBER = 8;
        public static final int TRUNCATION_FIELD_NUMBER = 9;
        public static final int OCCLUSION_FIELD_NUMBER = 10;
        public static final int POSE_FIELD_NUMBER = 11;
        public static final int AGE_FIELD_NUMBER = 12;
        public static final int GESTURE_FIELD_NUMBER = 13;
        public static final int INFO_FIELD_NUMBER = 14;
        private static final ObjectInfo DEFAULT_INSTANCE = new ObjectInfo();
        private static final Parser<ObjectInfo> PARSER = new AbstractParser<ObjectInfo>() { // from class: autel.protocol.AITrackMissionMessage.ObjectInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public ObjectInfo m201parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new ObjectInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private float startX_;
        private float startY_;
        private float width_;
        private float height_;
        private int type_;
        private float confidence_;
        private int objectId_;
        private int status_;
        private int truncation_;
        private int occlusion_;
        private int pose_;
        private int age_;
        private int gesture_;
        private ByteString info_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$ObjectInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ObjectInfoOrBuilder {
            private float startX_;
            private float startY_;
            private float width_;
            private float height_;
            private int type_;
            private float confidence_;
            private int objectId_;
            private int status_;
            private int truncation_;
            private int occlusion_;
            private int pose_;
            private int age_;
            private int gesture_;
            private ByteString info_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AITrackMissionMessage.internal_static_autel_protocol_ObjectInfo_descriptor;
            }

            private Builder() {
                this.info_ = ByteString.EMPTY;
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.info_ = ByteString.EMPTY;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AITrackMissionMessage.internal_static_autel_protocol_ObjectInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(ObjectInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m234clear() {
                super.clear();
                this.startX_ = 0.0f;
                this.startY_ = 0.0f;
                this.width_ = 0.0f;
                this.height_ = 0.0f;
                this.type_ = 0;
                this.confidence_ = 0.0f;
                this.objectId_ = 0;
                this.status_ = 0;
                this.truncation_ = 0;
                this.occlusion_ = 0;
                this.pose_ = 0;
                this.age_ = 0;
                this.gesture_ = 0;
                this.info_ = ByteString.EMPTY;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AITrackMissionMessage.internal_static_autel_protocol_ObjectInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ObjectInfo m236getDefaultInstanceForType() {
                return ObjectInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ObjectInfo m233build() throws UninitializedMessageException {
                ObjectInfo objectInfoM232buildPartial = m232buildPartial();
                if (objectInfoM232buildPartial.isInitialized()) {
                    return objectInfoM232buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(objectInfoM232buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ObjectInfo m232buildPartial() {
                ObjectInfo objectInfo = new ObjectInfo(this);
                objectInfo.startX_ = this.startX_;
                objectInfo.startY_ = this.startY_;
                objectInfo.width_ = this.width_;
                objectInfo.height_ = this.height_;
                objectInfo.type_ = this.type_;
                objectInfo.confidence_ = this.confidence_;
                objectInfo.objectId_ = this.objectId_;
                objectInfo.status_ = this.status_;
                objectInfo.truncation_ = this.truncation_;
                objectInfo.occlusion_ = this.occlusion_;
                objectInfo.pose_ = this.pose_;
                objectInfo.age_ = this.age_;
                objectInfo.gesture_ = this.gesture_;
                objectInfo.info_ = this.info_;
                onBuilt();
                return objectInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m239clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m223setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m222clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m221clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m220setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m219addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m228mergeFrom(Message message) {
                if (message instanceof ObjectInfo) {
                    return mergeFrom((ObjectInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ObjectInfo objectInfo) {
                if (objectInfo == ObjectInfo.getDefaultInstance()) {
                    return this;
                }
                if (objectInfo.getStartX() != 0.0f) {
                    setStartX(objectInfo.getStartX());
                }
                if (objectInfo.getStartY() != 0.0f) {
                    setStartY(objectInfo.getStartY());
                }
                if (objectInfo.getWidth() != 0.0f) {
                    setWidth(objectInfo.getWidth());
                }
                if (objectInfo.getHeight() != 0.0f) {
                    setHeight(objectInfo.getHeight());
                }
                if (objectInfo.getType() != 0) {
                    setType(objectInfo.getType());
                }
                if (objectInfo.getConfidence() != 0.0f) {
                    setConfidence(objectInfo.getConfidence());
                }
                if (objectInfo.getObjectId() != 0) {
                    setObjectId(objectInfo.getObjectId());
                }
                if (objectInfo.getStatus() != 0) {
                    setStatus(objectInfo.getStatus());
                }
                if (objectInfo.getTruncation() != 0) {
                    setTruncation(objectInfo.getTruncation());
                }
                if (objectInfo.getOcclusion() != 0) {
                    setOcclusion(objectInfo.getOcclusion());
                }
                if (objectInfo.getPose() != 0) {
                    setPose(objectInfo.getPose());
                }
                if (objectInfo.getAge() != 0) {
                    setAge(objectInfo.getAge());
                }
                if (objectInfo.getGesture() != 0) {
                    setGesture(objectInfo.getGesture());
                }
                if (objectInfo.getInfo() != ByteString.EMPTY) {
                    setInfo(objectInfo.getInfo());
                }
                m217mergeUnknownFields(((GeneratedMessageV3) objectInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m237mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                ObjectInfo objectInfo = null;
                try {
                    try {
                        objectInfo = (ObjectInfo) ObjectInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw objectInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((ObjectInfo) null);
                    }
                }
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public float getStartX() {
                return this.startX_;
            }

            public Builder setStartX(float f) {
                this.startX_ = f;
                onChanged();
                return this;
            }

            public Builder clearStartX() {
                this.startX_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public float getStartY() {
                return this.startY_;
            }

            public Builder setStartY(float f) {
                this.startY_ = f;
                onChanged();
                return this;
            }

            public Builder clearStartY() {
                this.startY_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public float getWidth() {
                return this.width_;
            }

            public Builder setWidth(float f) {
                this.width_ = f;
                onChanged();
                return this;
            }

            public Builder clearWidth() {
                this.width_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public float getHeight() {
                return this.height_;
            }

            public Builder setHeight(float f) {
                this.height_ = f;
                onChanged();
                return this;
            }

            public Builder clearHeight() {
                this.height_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public int getType() {
                return this.type_;
            }

            public Builder setType(int i) {
                this.type_ = i;
                onChanged();
                return this;
            }

            public Builder clearType() {
                this.type_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public float getConfidence() {
                return this.confidence_;
            }

            public Builder setConfidence(float f) {
                this.confidence_ = f;
                onChanged();
                return this;
            }

            public Builder clearConfidence() {
                this.confidence_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public int getObjectId() {
                return this.objectId_;
            }

            public Builder setObjectId(int i) {
                this.objectId_ = i;
                onChanged();
                return this;
            }

            public Builder clearObjectId() {
                this.objectId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public int getStatus() {
                return this.status_;
            }

            public Builder setStatus(int i) {
                this.status_ = i;
                onChanged();
                return this;
            }

            public Builder clearStatus() {
                this.status_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public int getTruncation() {
                return this.truncation_;
            }

            public Builder setTruncation(int i) {
                this.truncation_ = i;
                onChanged();
                return this;
            }

            public Builder clearTruncation() {
                this.truncation_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public int getOcclusion() {
                return this.occlusion_;
            }

            public Builder setOcclusion(int i) {
                this.occlusion_ = i;
                onChanged();
                return this;
            }

            public Builder clearOcclusion() {
                this.occlusion_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public int getPose() {
                return this.pose_;
            }

            public Builder setPose(int i) {
                this.pose_ = i;
                onChanged();
                return this;
            }

            public Builder clearPose() {
                this.pose_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public int getAge() {
                return this.age_;
            }

            public Builder setAge(int i) {
                this.age_ = i;
                onChanged();
                return this;
            }

            public Builder clearAge() {
                this.age_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public int getGesture() {
                return this.gesture_;
            }

            public Builder setGesture(int i) {
                this.gesture_ = i;
                onChanged();
                return this;
            }

            public Builder clearGesture() {
                this.gesture_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
            public ByteString getInfo() {
                return this.info_;
            }

            public Builder setInfo(ByteString byteString) {
                byteString.getClass();
                this.info_ = byteString;
                onChanged();
                return this;
            }

            public Builder clearInfo() {
                this.info_ = ObjectInfo.getDefaultInstance().getInfo();
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m218setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m217mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private ObjectInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ObjectInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.info_ = ByteString.EMPTY;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private ObjectInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                switch (tag) {
                                    case 0:
                                        break;
                                    case 13:
                                        this.startX_ = codedInputStream.readFloat();
                                        continue;
                                    case 21:
                                        this.startY_ = codedInputStream.readFloat();
                                        continue;
                                    case 29:
                                        this.width_ = codedInputStream.readFloat();
                                        continue;
                                    case DRONE_FLIGHT_MODE_DELAYSHOT_PAUSE_VALUE:
                                        this.height_ = codedInputStream.readFloat();
                                        continue;
                                    case 40:
                                        this.type_ = codedInputStream.readUInt32();
                                        continue;
                                    case INERTIAL_SINGLE_VALUE:
                                        this.confidence_ = codedInputStream.readFloat();
                                        continue;
                                    case INERTIAL_CARRIER_VALUE:
                                        this.objectId_ = codedInputStream.readUInt32();
                                        continue;
                                    case 64:
                                        this.status_ = codedInputStream.readUInt32();
                                        continue;
                                    case 72:
                                        this.truncation_ = codedInputStream.readUInt32();
                                        continue;
                                    case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                        this.occlusion_ = codedInputStream.readUInt32();
                                        continue;
                                    case 88:
                                        this.pose_ = codedInputStream.readUInt32();
                                        continue;
                                    case 96:
                                        this.age_ = codedInputStream.readUInt32();
                                        continue;
                                    case 104:
                                        this.gesture_ = codedInputStream.readUInt32();
                                        continue;
                                    case 114:
                                        this.info_ = codedInputStream.readBytes();
                                        continue;
                                    default:
                                        if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                            break;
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
            return AITrackMissionMessage.internal_static_autel_protocol_ObjectInfo_descriptor;
        }

        public static ObjectInfo parseFrom(ByteBuffer byteBuffer) {
            return (ObjectInfo) PARSER.parseFrom(byteBuffer);
        }

        public static ObjectInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ObjectInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ObjectInfo parseFrom(ByteString byteString) {
            return (ObjectInfo) PARSER.parseFrom(byteString);
        }

        public static ObjectInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ObjectInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ObjectInfo parseFrom(byte[] bArr) {
            return (ObjectInfo) PARSER.parseFrom(bArr);
        }

        public static ObjectInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ObjectInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ObjectInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ObjectInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ObjectInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ObjectInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ObjectInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ObjectInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m197toBuilder();
        }

        public static Builder newBuilder(ObjectInfo objectInfo) {
            return DEFAULT_INSTANCE.m197toBuilder().mergeFrom(objectInfo);
        }

        public static ObjectInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ObjectInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ObjectInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AITrackMissionMessage.internal_static_autel_protocol_ObjectInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(ObjectInfo.class, Builder.class);
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public float getStartX() {
            return this.startX_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public float getStartY() {
            return this.startY_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public float getWidth() {
            return this.width_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public float getHeight() {
            return this.height_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public int getType() {
            return this.type_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public float getConfidence() {
            return this.confidence_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public int getObjectId() {
            return this.objectId_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public int getStatus() {
            return this.status_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public int getTruncation() {
            return this.truncation_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public int getOcclusion() {
            return this.occlusion_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public int getPose() {
            return this.pose_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public int getAge() {
            return this.age_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public int getGesture() {
            return this.gesture_;
        }

        @Override // autel.protocol.AITrackMissionMessage.ObjectInfoOrBuilder
        public ByteString getInfo() {
            return this.info_;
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
            if (Float.floatToRawIntBits(this.startX_) != 0) {
                codedOutputStream.writeFloat(1, this.startX_);
            }
            if (Float.floatToRawIntBits(this.startY_) != 0) {
                codedOutputStream.writeFloat(2, this.startY_);
            }
            if (Float.floatToRawIntBits(this.width_) != 0) {
                codedOutputStream.writeFloat(3, this.width_);
            }
            if (Float.floatToRawIntBits(this.height_) != 0) {
                codedOutputStream.writeFloat(4, this.height_);
            }
            int i = this.type_;
            if (i != 0) {
                codedOutputStream.writeUInt32(5, i);
            }
            if (Float.floatToRawIntBits(this.confidence_) != 0) {
                codedOutputStream.writeFloat(6, this.confidence_);
            }
            int i2 = this.objectId_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(7, i2);
            }
            int i3 = this.status_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(8, i3);
            }
            int i4 = this.truncation_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(9, i4);
            }
            int i5 = this.occlusion_;
            if (i5 != 0) {
                codedOutputStream.writeUInt32(10, i5);
            }
            int i6 = this.pose_;
            if (i6 != 0) {
                codedOutputStream.writeUInt32(11, i6);
            }
            int i7 = this.age_;
            if (i7 != 0) {
                codedOutputStream.writeUInt32(12, i7);
            }
            int i8 = this.gesture_;
            if (i8 != 0) {
                codedOutputStream.writeUInt32(13, i8);
            }
            if (!this.info_.isEmpty()) {
                codedOutputStream.writeBytes(14, this.info_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = 0;
            if (Float.floatToRawIntBits(this.startX_) != 0) {
                iComputeBytesSize = CodedOutputStream.computeFloatSize(1, this.startX_) + 0;
            }
            if (Float.floatToRawIntBits(this.startY_) != 0) {
                iComputeBytesSize = CodedOutputStream.computeFloatSize(2, this.startY_) + iComputeBytesSize;
            }
            if (Float.floatToRawIntBits(this.width_) != 0) {
                iComputeBytesSize = CodedOutputStream.computeFloatSize(3, this.width_) + iComputeBytesSize;
            }
            if (Float.floatToRawIntBits(this.height_) != 0) {
                iComputeBytesSize = CodedOutputStream.computeFloatSize(4, this.height_) + iComputeBytesSize;
            }
            int i2 = this.type_;
            if (i2 != 0) {
                iComputeBytesSize = CodedOutputStream.computeUInt32Size(5, i2) + iComputeBytesSize;
            }
            if (Float.floatToRawIntBits(this.confidence_) != 0) {
                iComputeBytesSize = CodedOutputStream.computeFloatSize(6, this.confidence_) + iComputeBytesSize;
            }
            int i3 = this.objectId_;
            if (i3 != 0) {
                iComputeBytesSize = CodedOutputStream.computeUInt32Size(7, i3) + iComputeBytesSize;
            }
            int i4 = this.status_;
            if (i4 != 0) {
                iComputeBytesSize = CodedOutputStream.computeUInt32Size(8, i4) + iComputeBytesSize;
            }
            int i5 = this.truncation_;
            if (i5 != 0) {
                iComputeBytesSize = CodedOutputStream.computeUInt32Size(9, i5) + iComputeBytesSize;
            }
            int i6 = this.occlusion_;
            if (i6 != 0) {
                iComputeBytesSize = CodedOutputStream.computeUInt32Size(10, i6) + iComputeBytesSize;
            }
            int i7 = this.pose_;
            if (i7 != 0) {
                iComputeBytesSize = CodedOutputStream.computeUInt32Size(11, i7) + iComputeBytesSize;
            }
            int i8 = this.age_;
            if (i8 != 0) {
                iComputeBytesSize = CodedOutputStream.computeUInt32Size(12, i8) + iComputeBytesSize;
            }
            int i9 = this.gesture_;
            if (i9 != 0) {
                iComputeBytesSize = CodedOutputStream.computeUInt32Size(13, i9) + iComputeBytesSize;
            }
            if (!this.info_.isEmpty()) {
                iComputeBytesSize = CodedOutputStream.computeBytesSize(14, this.info_) + iComputeBytesSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeBytesSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ObjectInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            ObjectInfo objectInfo = (ObjectInfo) obj;
            return Float.floatToIntBits(getStartX()) == Float.floatToIntBits(objectInfo.getStartX()) && Float.floatToIntBits(getStartY()) == Float.floatToIntBits(objectInfo.getStartY()) && Float.floatToIntBits(getWidth()) == Float.floatToIntBits(objectInfo.getWidth()) && Float.floatToIntBits(getHeight()) == Float.floatToIntBits(objectInfo.getHeight()) && getType() == objectInfo.getType() && Float.floatToIntBits(getConfidence()) == Float.floatToIntBits(objectInfo.getConfidence()) && getObjectId() == objectInfo.getObjectId() && getStatus() == objectInfo.getStatus() && getTruncation() == objectInfo.getTruncation() && getOcclusion() == objectInfo.getOcclusion() && getPose() == objectInfo.getPose() && getAge() == objectInfo.getAge() && getGesture() == objectInfo.getGesture() && getInfo().equals(objectInfo.getInfo()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) objectInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getInfo().hashCode() + ((((getGesture() + ((((getAge() + ((((getPose() + ((((getOcclusion() + ((((getTruncation() + ((((getStatus() + ((((getObjectId() + ((((Float.floatToIntBits(getConfidence()) + ((((getType() + ((((Float.floatToIntBits(getHeight()) + ((((Float.floatToIntBits(getWidth()) + ((((Float.floatToIntBits(getStartY()) + ((((Float.floatToIntBits(getStartX()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 13) * 53)) * 37) + 14) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m198newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m197toBuilder() {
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
        public Builder m194newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<ObjectInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public ObjectInfo m200getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$ObjectInfoOrBuilder.class */
    public interface ObjectInfoOrBuilder extends MessageOrBuilder {
        float getStartX();

        float getStartY();

        float getWidth();

        float getHeight();

        int getType();

        float getConfidence();

        int getObjectId();

        int getStatus();

        int getTruncation();

        int getOcclusion();

        int getPose();

        int getAge();

        int getGesture();

        ByteString getInfo();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$TARGET_TYPE.class */
    public enum TARGET_TYPE implements ProtocolMessageEnum {
        TARGET_TYPE_UNKNOWN(0),
        TARGET_TYPE_BOAT(2),
        TARGET_TYPE_CAR(3),
        TARGET_TYPE_PERSON(4),
        TARGET_TYPE_VEHICLE(6),
        TARGET_TYPE_CIVILIAN(30),
        TARGET_TYPE_SOLDIER(31),
        TARGET_TYPE_ARMORED_VEHICLE(32),
        TARGET_TYPE_EQUIPMENT(33),
        TARGET_TYPE_AERIAL_VEHICLE(34),
        TARGET_TYPE_SMOKE(35),
        TARGET_TYPE_FIRE(36),
        UNRECOGNIZED(-1);

        public static final int TARGET_TYPE_UNKNOWN_VALUE = 0;
        public static final int TARGET_TYPE_BOAT_VALUE = 2;
        public static final int TARGET_TYPE_CAR_VALUE = 3;
        public static final int TARGET_TYPE_PERSON_VALUE = 4;
        public static final int TARGET_TYPE_VEHICLE_VALUE = 6;
        public static final int TARGET_TYPE_CIVILIAN_VALUE = 30;
        public static final int TARGET_TYPE_SOLDIER_VALUE = 31;
        public static final int TARGET_TYPE_ARMORED_VEHICLE_VALUE = 32;
        public static final int TARGET_TYPE_EQUIPMENT_VALUE = 33;
        public static final int TARGET_TYPE_AERIAL_VEHICLE_VALUE = 34;
        public static final int TARGET_TYPE_SMOKE_VALUE = 35;
        public static final int TARGET_TYPE_FIRE_VALUE = 36;
        private static final Internal.EnumLiteMap<TARGET_TYPE> internalValueMap = new Internal.EnumLiteMap<TARGET_TYPE>() { // from class: autel.protocol.AITrackMissionMessage.TARGET_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public TARGET_TYPE m241findValueByNumber(int i) {
                return TARGET_TYPE.forNumber(i);
            }
        };
        private static final TARGET_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static TARGET_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static TARGET_TYPE forNumber(int i) {
            if (i == 0) {
                return TARGET_TYPE_UNKNOWN;
            }
            if (i == 6) {
                return TARGET_TYPE_VEHICLE;
            }
            if (i == 2) {
                return TARGET_TYPE_BOAT;
            }
            if (i == 3) {
                return TARGET_TYPE_CAR;
            }
            if (i == 4) {
                return TARGET_TYPE_PERSON;
            }
            switch (i) {
                case 30:
                    return TARGET_TYPE_CIVILIAN;
                case 31:
                    return TARGET_TYPE_SOLDIER;
                case 32:
                    return TARGET_TYPE_ARMORED_VEHICLE;
                case 33:
                    return TARGET_TYPE_EQUIPMENT;
                case 34:
                    return TARGET_TYPE_AERIAL_VEHICLE;
                case 35:
                    return TARGET_TYPE_SMOKE;
                case 36:
                    return TARGET_TYPE_FIRE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<TARGET_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) AITrackMissionMessage.getDescriptor().getEnumTypes().get(0);
        }

        public static TARGET_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        TARGET_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$TrackAreaInfo.class */
    public static final class TrackAreaInfo extends GeneratedMessageV3 implements TrackAreaInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        public static final int FRAME_ID_FIELD_NUMBER = 2;
        public static final int RESOLUTION_WIDTH_FIELD_NUMBER = 3;
        public static final int RESOLUTION_HEIGHT_FIELD_NUMBER = 4;
        public static final int OBJ_NUM_FIELD_NUMBER = 5;
        public static final int INFO_LIST_FIELD_NUMBER = 6;
        private static final TrackAreaInfo DEFAULT_INSTANCE = new TrackAreaInfo();
        private static final Parser<TrackAreaInfo> PARSER = new AbstractParser<TrackAreaInfo>() { // from class: autel.protocol.AITrackMissionMessage.TrackAreaInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public TrackAreaInfo m250parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TrackAreaInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private long timestamp_;
        private int frameId_;
        private int resolutionWidth_;
        private int resolutionHeight_;
        private int objNum_;
        private List<ObjectInfo> infoList_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$TrackAreaInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements TrackAreaInfoOrBuilder {
            private int bitField0_;
            private long timestamp_;
            private int frameId_;
            private int resolutionWidth_;
            private int resolutionHeight_;
            private int objNum_;
            private List<ObjectInfo> infoList_;
            private RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> infoListBuilder_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AITrackMissionMessage.internal_static_autel_protocol_TrackAreaInfo_descriptor;
            }

            private Builder() {
                this.infoList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.infoList_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getInfoListFieldBuilder();
                }
            }

            private void ensureInfoListIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.infoList_ = new ArrayList(this.infoList_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> getInfoListFieldBuilder() {
                if (this.infoListBuilder_ == null) {
                    this.infoListBuilder_ = new RepeatedFieldBuilderV3<>(this.infoList_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.infoList_ = null;
                }
                return this.infoListBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AITrackMissionMessage.internal_static_autel_protocol_TrackAreaInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(TrackAreaInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m283clear() {
                super.clear();
                this.timestamp_ = TrackAreaInfo.serialVersionUID;
                this.frameId_ = 0;
                this.resolutionWidth_ = 0;
                this.resolutionHeight_ = 0;
                this.objNum_ = 0;
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.infoList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AITrackMissionMessage.internal_static_autel_protocol_TrackAreaInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TrackAreaInfo m285getDefaultInstanceForType() {
                return TrackAreaInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TrackAreaInfo m282build() throws UninitializedMessageException {
                TrackAreaInfo trackAreaInfoM281buildPartial = m281buildPartial();
                if (trackAreaInfoM281buildPartial.isInitialized()) {
                    return trackAreaInfoM281buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(trackAreaInfoM281buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TrackAreaInfo m281buildPartial() {
                TrackAreaInfo trackAreaInfo = new TrackAreaInfo(this);
                int i = this.bitField0_;
                trackAreaInfo.timestamp_ = this.timestamp_;
                trackAreaInfo.frameId_ = this.frameId_;
                trackAreaInfo.resolutionWidth_ = this.resolutionWidth_;
                trackAreaInfo.resolutionHeight_ = this.resolutionHeight_;
                trackAreaInfo.objNum_ = this.objNum_;
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.infoList_ = Collections.unmodifiableList(this.infoList_);
                        this.bitField0_ &= -2;
                    }
                    trackAreaInfo.infoList_ = this.infoList_;
                } else {
                    trackAreaInfo.infoList_ = repeatedFieldBuilderV3.build();
                }
                onBuilt();
                return trackAreaInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m288clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m272setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m271clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m270clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m269setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m268addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m277mergeFrom(Message message) {
                if (message instanceof TrackAreaInfo) {
                    return mergeFrom((TrackAreaInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(TrackAreaInfo trackAreaInfo) {
                if (trackAreaInfo == TrackAreaInfo.getDefaultInstance()) {
                    return this;
                }
                if (trackAreaInfo.getTimestamp() != TrackAreaInfo.serialVersionUID) {
                    setTimestamp(trackAreaInfo.getTimestamp());
                }
                if (trackAreaInfo.getFrameId() != 0) {
                    setFrameId(trackAreaInfo.getFrameId());
                }
                if (trackAreaInfo.getResolutionWidth() != 0) {
                    setResolutionWidth(trackAreaInfo.getResolutionWidth());
                }
                if (trackAreaInfo.getResolutionHeight() != 0) {
                    setResolutionHeight(trackAreaInfo.getResolutionHeight());
                }
                if (trackAreaInfo.getObjNum() != 0) {
                    setObjNum(trackAreaInfo.getObjNum());
                }
                if (this.infoListBuilder_ == null) {
                    if (!trackAreaInfo.infoList_.isEmpty()) {
                        if (this.infoList_.isEmpty()) {
                            this.infoList_ = trackAreaInfo.infoList_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureInfoListIsMutable();
                            this.infoList_.addAll(trackAreaInfo.infoList_);
                        }
                        onChanged();
                    }
                } else if (!trackAreaInfo.infoList_.isEmpty()) {
                    if (this.infoListBuilder_.isEmpty()) {
                        this.infoListBuilder_.dispose();
                        this.infoListBuilder_ = null;
                        this.infoList_ = trackAreaInfo.infoList_;
                        this.bitField0_ &= -2;
                        this.infoListBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getInfoListFieldBuilder() : null;
                    } else {
                        this.infoListBuilder_.addAllMessages(trackAreaInfo.infoList_);
                    }
                }
                m266mergeUnknownFields(((GeneratedMessageV3) trackAreaInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m286mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                TrackAreaInfo trackAreaInfo = null;
                try {
                    try {
                        trackAreaInfo = (TrackAreaInfo) TrackAreaInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw trackAreaInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((TrackAreaInfo) null);
                    }
                }
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
            public long getTimestamp() {
                return this.timestamp_;
            }

            public Builder setTimestamp(long j) {
                this.timestamp_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimestamp() {
                this.timestamp_ = TrackAreaInfo.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
            public int getFrameId() {
                return this.frameId_;
            }

            public Builder setFrameId(int i) {
                this.frameId_ = i;
                onChanged();
                return this;
            }

            public Builder clearFrameId() {
                this.frameId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
            public int getResolutionWidth() {
                return this.resolutionWidth_;
            }

            public Builder setResolutionWidth(int i) {
                this.resolutionWidth_ = i;
                onChanged();
                return this;
            }

            public Builder clearResolutionWidth() {
                this.resolutionWidth_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
            public int getResolutionHeight() {
                return this.resolutionHeight_;
            }

            public Builder setResolutionHeight(int i) {
                this.resolutionHeight_ = i;
                onChanged();
                return this;
            }

            public Builder clearResolutionHeight() {
                this.resolutionHeight_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
            public int getObjNum() {
                return this.objNum_;
            }

            public Builder setObjNum(int i) {
                this.objNum_ = i;
                onChanged();
                return this;
            }

            public Builder clearObjNum() {
                this.objNum_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
            public List<ObjectInfo> getInfoListList() {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.infoList_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
            public int getInfoListCount() {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.infoList_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
            public ObjectInfo getInfoList(int i) {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.infoList_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setInfoList(int i, ObjectInfo objectInfo) {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    objectInfo.getClass();
                    ensureInfoListIsMutable();
                    this.infoList_.set(i, objectInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, objectInfo);
                }
                return this;
            }

            public Builder setInfoList(int i, ObjectInfo.Builder builder) {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureInfoListIsMutable();
                    this.infoList_.set(i, builder.m233build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m233build());
                }
                return this;
            }

            public Builder addInfoList(ObjectInfo objectInfo) {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    objectInfo.getClass();
                    ensureInfoListIsMutable();
                    this.infoList_.add(objectInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(objectInfo);
                }
                return this;
            }

            public Builder addInfoList(int i, ObjectInfo objectInfo) {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    objectInfo.getClass();
                    ensureInfoListIsMutable();
                    this.infoList_.add(i, objectInfo);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, objectInfo);
                }
                return this;
            }

            public Builder addInfoList(ObjectInfo.Builder builder) {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureInfoListIsMutable();
                    this.infoList_.add(builder.m233build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m233build());
                }
                return this;
            }

            public Builder addInfoList(int i, ObjectInfo.Builder builder) {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureInfoListIsMutable();
                    this.infoList_.add(i, builder.m233build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m233build());
                }
                return this;
            }

            public Builder addAllInfoList(Iterable<? extends ObjectInfo> iterable) {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureInfoListIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.infoList_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearInfoList() {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.infoList_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeInfoList(int i) {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureInfoListIsMutable();
                    this.infoList_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public ObjectInfo.Builder getInfoListBuilder(int i) {
                return getInfoListFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
            public ObjectInfoOrBuilder getInfoListOrBuilder(int i) {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                return repeatedFieldBuilderV3 == null ? this.infoList_.get(i) : (ObjectInfoOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
            public List<? extends ObjectInfoOrBuilder> getInfoListOrBuilderList() {
                RepeatedFieldBuilderV3<ObjectInfo, ObjectInfo.Builder, ObjectInfoOrBuilder> repeatedFieldBuilderV3 = this.infoListBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.infoList_);
            }

            public ObjectInfo.Builder addInfoListBuilder() {
                return getInfoListFieldBuilder().addBuilder(ObjectInfo.getDefaultInstance());
            }

            public ObjectInfo.Builder addInfoListBuilder(int i) {
                return getInfoListFieldBuilder().addBuilder(i, ObjectInfo.getDefaultInstance());
            }

            public List<ObjectInfo.Builder> getInfoListBuilderList() {
                return getInfoListFieldBuilder().getBuilderList();
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m267setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m266mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private TrackAreaInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private TrackAreaInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.infoList_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private TrackAreaInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.timestamp_ = codedInputStream.readUInt64();
                                } else if (tag == 16) {
                                    this.frameId_ = codedInputStream.readUInt32();
                                } else if (tag == 24) {
                                    this.resolutionWidth_ = codedInputStream.readUInt32();
                                } else if (tag == 32) {
                                    this.resolutionHeight_ = codedInputStream.readUInt32();
                                } else if (tag == 40) {
                                    this.objNum_ = codedInputStream.readUInt32();
                                } else if (tag == 50) {
                                    if (!(z & true)) {
                                        boolean z3 = z;
                                        this.infoList_ = new ArrayList();
                                        z = z3 | true;
                                    }
                                    this.infoList_.add((ObjectInfo) codedInputStream.readMessage(ObjectInfo.parser(), extensionRegistryLite));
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
                        this.infoList_ = Collections.unmodifiableList(this.infoList_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.infoList_ = Collections.unmodifiableList(this.infoList_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AITrackMissionMessage.internal_static_autel_protocol_TrackAreaInfo_descriptor;
        }

        public static TrackAreaInfo parseFrom(ByteBuffer byteBuffer) {
            return (TrackAreaInfo) PARSER.parseFrom(byteBuffer);
        }

        public static TrackAreaInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (TrackAreaInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static TrackAreaInfo parseFrom(ByteString byteString) {
            return (TrackAreaInfo) PARSER.parseFrom(byteString);
        }

        public static TrackAreaInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (TrackAreaInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static TrackAreaInfo parseFrom(byte[] bArr) {
            return (TrackAreaInfo) PARSER.parseFrom(bArr);
        }

        public static TrackAreaInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (TrackAreaInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static TrackAreaInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static TrackAreaInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TrackAreaInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static TrackAreaInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TrackAreaInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static TrackAreaInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m246toBuilder();
        }

        public static Builder newBuilder(TrackAreaInfo trackAreaInfo) {
            return DEFAULT_INSTANCE.m246toBuilder().mergeFrom(trackAreaInfo);
        }

        public static TrackAreaInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<TrackAreaInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new TrackAreaInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AITrackMissionMessage.internal_static_autel_protocol_TrackAreaInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(TrackAreaInfo.class, Builder.class);
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
        public long getTimestamp() {
            return this.timestamp_;
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
        public int getFrameId() {
            return this.frameId_;
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
        public int getResolutionWidth() {
            return this.resolutionWidth_;
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
        public int getResolutionHeight() {
            return this.resolutionHeight_;
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
        public int getObjNum() {
            return this.objNum_;
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
        public List<ObjectInfo> getInfoListList() {
            return this.infoList_;
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
        public List<? extends ObjectInfoOrBuilder> getInfoListOrBuilderList() {
            return this.infoList_;
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
        public int getInfoListCount() {
            return this.infoList_.size();
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
        public ObjectInfo getInfoList(int i) {
            return this.infoList_.get(i);
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackAreaInfoOrBuilder
        public ObjectInfoOrBuilder getInfoListOrBuilder(int i) {
            return this.infoList_.get(i);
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
            long j = this.timestamp_;
            if (j != serialVersionUID) {
                codedOutputStream.writeUInt64(1, j);
            }
            int i = this.frameId_;
            if (i != 0) {
                codedOutputStream.writeUInt32(2, i);
            }
            int i2 = this.resolutionWidth_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(3, i2);
            }
            int i3 = this.resolutionHeight_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(4, i3);
            }
            int i4 = this.objNum_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(5, i4);
            }
            for (int i5 = 0; i5 < this.infoList_.size(); i5++) {
                codedOutputStream.writeMessage(6, this.infoList_.get(i5));
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            long j = this.timestamp_;
            int iComputeUInt64Size = j != serialVersionUID ? CodedOutputStream.computeUInt64Size(1, j) + 0 : 0;
            int i2 = this.frameId_;
            if (i2 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeUInt32Size(2, i2) + iComputeUInt64Size;
            }
            int i3 = this.resolutionWidth_;
            if (i3 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeUInt32Size(3, i3) + iComputeUInt64Size;
            }
            int i4 = this.resolutionHeight_;
            if (i4 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeUInt32Size(4, i4) + iComputeUInt64Size;
            }
            int i5 = this.objNum_;
            if (i5 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeUInt32Size(5, i5) + iComputeUInt64Size;
            }
            for (int i6 = 0; i6 < this.infoList_.size(); i6++) {
                iComputeUInt64Size = CodedOutputStream.computeMessageSize(6, this.infoList_.get(i6)) + iComputeUInt64Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt64Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TrackAreaInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            TrackAreaInfo trackAreaInfo = (TrackAreaInfo) obj;
            return getTimestamp() == trackAreaInfo.getTimestamp() && getFrameId() == trackAreaInfo.getFrameId() && getResolutionWidth() == trackAreaInfo.getResolutionWidth() && getResolutionHeight() == trackAreaInfo.getResolutionHeight() && getObjNum() == trackAreaInfo.getObjNum() && getInfoListList().equals(trackAreaInfo.getInfoListList()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) trackAreaInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int objNum = getObjNum() + ((((getResolutionHeight() + ((((getResolutionWidth() + ((((getFrameId() + ((((Internal.hashLong(getTimestamp()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53);
            if (getInfoListCount() > 0) {
                objNum = getInfoListList().hashCode() + b.a(objNum, 37, 6, 53);
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + (objNum * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m247newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m246toBuilder() {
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
        public Builder m243newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<TrackAreaInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public TrackAreaInfo m249getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$TrackAreaInfoOrBuilder.class */
    public interface TrackAreaInfoOrBuilder extends MessageOrBuilder {
        long getTimestamp();

        int getFrameId();

        int getResolutionWidth();

        int getResolutionHeight();

        int getObjNum();

        List<ObjectInfo> getInfoListList();

        ObjectInfo getInfoList(int i);

        int getInfoListCount();

        List<? extends ObjectInfoOrBuilder> getInfoListOrBuilderList();

        ObjectInfoOrBuilder getInfoListOrBuilder(int i);
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$TrackSelectTargetMsg.class */
    public static final class TrackSelectTargetMsg extends GeneratedMessageV3 implements TrackSelectTargetMsgOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int START_X_FIELD_NUMBER = 1;
        public static final int START_Y_FIELD_NUMBER = 2;
        public static final int WIDTH_FIELD_NUMBER = 3;
        public static final int HEIGHT_FIELD_NUMBER = 4;
        private static final TrackSelectTargetMsg DEFAULT_INSTANCE = new TrackSelectTargetMsg();
        private static final Parser<TrackSelectTargetMsg> PARSER = new AbstractParser<TrackSelectTargetMsg>() { // from class: autel.protocol.AITrackMissionMessage.TrackSelectTargetMsg.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public TrackSelectTargetMsg m297parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TrackSelectTargetMsg(codedInputStream, extensionRegistryLite);
            }
        };
        private float startX_;
        private float startY_;
        private float width_;
        private float height_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$TrackSelectTargetMsg$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements TrackSelectTargetMsgOrBuilder {
            private float startX_;
            private float startY_;
            private float width_;
            private float height_;

            public static final Descriptors.Descriptor getDescriptor() {
                return AITrackMissionMessage.internal_static_autel_protocol_TrackSelectTargetMsg_descriptor;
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
                return AITrackMissionMessage.internal_static_autel_protocol_TrackSelectTargetMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(TrackSelectTargetMsg.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m330clear() {
                super.clear();
                this.startX_ = 0.0f;
                this.startY_ = 0.0f;
                this.width_ = 0.0f;
                this.height_ = 0.0f;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return AITrackMissionMessage.internal_static_autel_protocol_TrackSelectTargetMsg_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TrackSelectTargetMsg m332getDefaultInstanceForType() {
                return TrackSelectTargetMsg.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TrackSelectTargetMsg m329build() throws UninitializedMessageException {
                TrackSelectTargetMsg trackSelectTargetMsgM328buildPartial = m328buildPartial();
                if (trackSelectTargetMsgM328buildPartial.isInitialized()) {
                    return trackSelectTargetMsgM328buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(trackSelectTargetMsgM328buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TrackSelectTargetMsg m328buildPartial() {
                TrackSelectTargetMsg trackSelectTargetMsg = new TrackSelectTargetMsg(this);
                trackSelectTargetMsg.startX_ = this.startX_;
                trackSelectTargetMsg.startY_ = this.startY_;
                trackSelectTargetMsg.width_ = this.width_;
                trackSelectTargetMsg.height_ = this.height_;
                onBuilt();
                return trackSelectTargetMsg;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m335clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m319setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m318clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m317clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m316setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m315addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m324mergeFrom(Message message) {
                if (message instanceof TrackSelectTargetMsg) {
                    return mergeFrom((TrackSelectTargetMsg) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(TrackSelectTargetMsg trackSelectTargetMsg) {
                if (trackSelectTargetMsg == TrackSelectTargetMsg.getDefaultInstance()) {
                    return this;
                }
                if (trackSelectTargetMsg.getStartX() != 0.0f) {
                    setStartX(trackSelectTargetMsg.getStartX());
                }
                if (trackSelectTargetMsg.getStartY() != 0.0f) {
                    setStartY(trackSelectTargetMsg.getStartY());
                }
                if (trackSelectTargetMsg.getWidth() != 0.0f) {
                    setWidth(trackSelectTargetMsg.getWidth());
                }
                if (trackSelectTargetMsg.getHeight() != 0.0f) {
                    setHeight(trackSelectTargetMsg.getHeight());
                }
                m313mergeUnknownFields(((GeneratedMessageV3) trackSelectTargetMsg).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m333mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                TrackSelectTargetMsg trackSelectTargetMsg = null;
                try {
                    try {
                        trackSelectTargetMsg = (TrackSelectTargetMsg) TrackSelectTargetMsg.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw trackSelectTargetMsg.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((TrackSelectTargetMsg) null);
                    }
                }
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackSelectTargetMsgOrBuilder
            public float getStartX() {
                return this.startX_;
            }

            public Builder setStartX(float f) {
                this.startX_ = f;
                onChanged();
                return this;
            }

            public Builder clearStartX() {
                this.startX_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackSelectTargetMsgOrBuilder
            public float getStartY() {
                return this.startY_;
            }

            public Builder setStartY(float f) {
                this.startY_ = f;
                onChanged();
                return this;
            }

            public Builder clearStartY() {
                this.startY_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackSelectTargetMsgOrBuilder
            public float getWidth() {
                return this.width_;
            }

            public Builder setWidth(float f) {
                this.width_ = f;
                onChanged();
                return this;
            }

            public Builder clearWidth() {
                this.width_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.AITrackMissionMessage.TrackSelectTargetMsgOrBuilder
            public float getHeight() {
                return this.height_;
            }

            public Builder setHeight(float f) {
                this.height_ = f;
                onChanged();
                return this;
            }

            public Builder clearHeight() {
                this.height_ = 0.0f;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m314setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m313mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private TrackSelectTargetMsg(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private TrackSelectTargetMsg() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private TrackSelectTargetMsg(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                            if (tag == 13) {
                                this.startX_ = codedInputStream.readFloat();
                            } else if (tag == 21) {
                                this.startY_ = codedInputStream.readFloat();
                            } else if (tag == 29) {
                                this.width_ = codedInputStream.readFloat();
                            } else if (tag == 37) {
                                this.height_ = codedInputStream.readFloat();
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
            return AITrackMissionMessage.internal_static_autel_protocol_TrackSelectTargetMsg_descriptor;
        }

        public static TrackSelectTargetMsg parseFrom(ByteBuffer byteBuffer) {
            return (TrackSelectTargetMsg) PARSER.parseFrom(byteBuffer);
        }

        public static TrackSelectTargetMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (TrackSelectTargetMsg) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static TrackSelectTargetMsg parseFrom(ByteString byteString) {
            return (TrackSelectTargetMsg) PARSER.parseFrom(byteString);
        }

        public static TrackSelectTargetMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (TrackSelectTargetMsg) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static TrackSelectTargetMsg parseFrom(byte[] bArr) {
            return (TrackSelectTargetMsg) PARSER.parseFrom(bArr);
        }

        public static TrackSelectTargetMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (TrackSelectTargetMsg) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static TrackSelectTargetMsg parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static TrackSelectTargetMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TrackSelectTargetMsg parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static TrackSelectTargetMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static TrackSelectTargetMsg parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static TrackSelectTargetMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m293toBuilder();
        }

        public static Builder newBuilder(TrackSelectTargetMsg trackSelectTargetMsg) {
            return DEFAULT_INSTANCE.m293toBuilder().mergeFrom(trackSelectTargetMsg);
        }

        public static TrackSelectTargetMsg getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<TrackSelectTargetMsg> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new TrackSelectTargetMsg();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AITrackMissionMessage.internal_static_autel_protocol_TrackSelectTargetMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(TrackSelectTargetMsg.class, Builder.class);
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackSelectTargetMsgOrBuilder
        public float getStartX() {
            return this.startX_;
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackSelectTargetMsgOrBuilder
        public float getStartY() {
            return this.startY_;
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackSelectTargetMsgOrBuilder
        public float getWidth() {
            return this.width_;
        }

        @Override // autel.protocol.AITrackMissionMessage.TrackSelectTargetMsgOrBuilder
        public float getHeight() {
            return this.height_;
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
            if (Float.floatToRawIntBits(this.startX_) != 0) {
                codedOutputStream.writeFloat(1, this.startX_);
            }
            if (Float.floatToRawIntBits(this.startY_) != 0) {
                codedOutputStream.writeFloat(2, this.startY_);
            }
            if (Float.floatToRawIntBits(this.width_) != 0) {
                codedOutputStream.writeFloat(3, this.width_);
            }
            if (Float.floatToRawIntBits(this.height_) != 0) {
                codedOutputStream.writeFloat(4, this.height_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeFloatSize = 0;
            if (Float.floatToRawIntBits(this.startX_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(1, this.startX_) + 0;
            }
            if (Float.floatToRawIntBits(this.startY_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(2, this.startY_) + iComputeFloatSize;
            }
            if (Float.floatToRawIntBits(this.width_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(3, this.width_) + iComputeFloatSize;
            }
            if (Float.floatToRawIntBits(this.height_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(4, this.height_) + iComputeFloatSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeFloatSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TrackSelectTargetMsg)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            TrackSelectTargetMsg trackSelectTargetMsg = (TrackSelectTargetMsg) obj;
            return Float.floatToIntBits(getStartX()) == Float.floatToIntBits(trackSelectTargetMsg.getStartX()) && Float.floatToIntBits(getStartY()) == Float.floatToIntBits(trackSelectTargetMsg.getStartY()) && Float.floatToIntBits(getWidth()) == Float.floatToIntBits(trackSelectTargetMsg.getWidth()) && Float.floatToIntBits(getHeight()) == Float.floatToIntBits(trackSelectTargetMsg.getHeight()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) trackSelectTargetMsg).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Float.floatToIntBits(getHeight()) + ((((Float.floatToIntBits(getWidth()) + ((((Float.floatToIntBits(getStartY()) + ((((Float.floatToIntBits(getStartX()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m294newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m293toBuilder() {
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
        public Builder m290newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<TrackSelectTargetMsg> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public TrackSelectTargetMsg m296getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/AITrackMissionMessage$TrackSelectTargetMsgOrBuilder.class */
    public interface TrackSelectTargetMsgOrBuilder extends MessageOrBuilder {
        float getStartX();

        float getStartY();

        float getWidth();

        float getHeight();
    }

    private AITrackMissionMessage() {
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
        internal_static_autel_protocol_ObjectInfo_descriptor = descriptor2;
        internal_static_autel_protocol_ObjectInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"StartX", "StartY", "Width", "Height", "Type", "Confidence", "ObjectId", "Status", "Truncation", "Occlusion", "Pose", "Age", "Gesture", "Info"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_DetectObjectInfo_descriptor = descriptor3;
        internal_static_autel_protocol_DetectObjectInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"StartX", "StartY", "Width", "Height", "Type", "Status"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_DetectAreaInfo_descriptor = descriptor4;
        internal_static_autel_protocol_DetectAreaInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Timestamp", "FrameId", "ResolutionWidth", "ResolutionHeight", "ObjNum", "InfoList"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_TrackAreaInfo_descriptor = descriptor5;
        internal_static_autel_protocol_TrackAreaInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Timestamp", "FrameId", "ResolutionWidth", "ResolutionHeight", "ObjNum", "InfoList"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_autel_protocol_DetectTargetTypeSet_descriptor = descriptor6;
        internal_static_autel_protocol_DetectTargetTypeSet_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"TargetTypeList"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_autel_protocol_TrackSelectTargetMsg_descriptor = descriptor7;
        internal_static_autel_protocol_TrackSelectTargetMsg_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"StartX", "StartY", "Width", "Height"});
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_autel_protocol_AIDetectConfig_descriptor = descriptor8;
        internal_static_autel_protocol_AIDetectConfig_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"TargetTypeList", "SceneType", "LensType"});
    }
}
