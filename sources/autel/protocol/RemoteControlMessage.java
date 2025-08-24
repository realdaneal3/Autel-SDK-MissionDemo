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

/* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage.class */
public final class RemoteControlMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_RCHardwareStateNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RCHardwareStateNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RCHardwareButtonInfoNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RCHardwareButtonInfoNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RCStateNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RCStateNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RockerCalibrationStateNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RockerCalibrationStateNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RCBandInfoTypeNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RCBandInfoTypeNtfy_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001aRemoteControlMessage.proto\u0012\u000eautel.protocol\u001a\u0019RemoteControlDefine.proto\"õ\u0001\n\u0013RCHardwareStateNtfy\u0012\u001b\n\u0013leftHorizontalValue\u0018\u0001 \u0001(\u0005\u0012\u0019\n\u0011leftVerticalValue\u0018\u0002 \u0001(\u0005\u0012\u001c\n\u0014rightHorizontalValue\u0018\u0003 \u0001(\u0005\u0012\u001a\n\u0012rightVerticalValue\u0018\u0004 \u0001(\u0005\u0012\u0013\n\u000bwheelValue1\u0018\u0005 \u0001(\u0005\u0012\u0013\n\u000bwheelValue2\u0018\u0006 \u0001(\u0005\u0012\u0012\n\nflightMode\u0018\u0007 \u0001(\u0005\u0012\u0012\n\nbuttonType\u0018\b \u0001(\u0005\u0012\u001a\n\u0012combinedButtonType\u0018\t \u0001(\u0005\"m\n\u0018RCHardwareButtonInfoNtfy\u0012\u0012\n\nbuttonType\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tclickType\u0018\u0002 \u0001(\u0005\u0012\u0017\n\u000fthumbWheelValue\u0018\u0003 \u0001(\u0005\u0012\u0011\n\ttimeStamp\u0018\u0004 \u0001(\u0004\"Ä\u0001\n\u000bRCStateNtfy\u0012\u0017\n\u000frcSignalQuality\u0018\u0001 \u0001(\r\u0012\u0018\n\u0010dspSignalQuality\u0018\u0002 \u0001(\r\u0012\u001a\n\u0012remainPowerPercent\u0018\u0003 \u0001(\r\u0012\u0018\n\u0010calibrationState\u0018\u0004 \u0001(\r\u0012\u001a\n\u0012batteryTemperature\u0018\u0005 \u0001(\r\u0012\u0017\n\u000fchargingVoltage\u0018\u0006 \u0001(\r\u0012\u0017\n\u000fisDroneNestMode\u0018\u0007 \u0001(\r\"¢\u0001\n\u001aRockerCalibrationStateNtfy\u0012\u0018\n\u0010rightStickStatus\u0018\u0001 \u0001(\r\u0012\u0017\n\u000fleftStickStatus\u0018\u0002 \u0001(\r\u0012\u001d\n\u0015rightThumbWheelStatus\u0018\u0003 \u0001(\r\u0012\u001c\n\u0014leftThumbWheelStatus\u0018\u0004 \u0001(\r\u0012\u0014\n\fmidValibFlag\u0018\u0005 \u0001(\r\"\u009b\u0001\n\u0012RCBandInfoTypeNtfy\u0012\u0010\n\bbandMode\u0018\u0001 \u0001(\t\u0012\u0011\n\tbandWidth\u0018\u0002 \u0001(\t\u0012\u0010\n\bdistrict\u0018\u0003 \u0001(\r\u0012\u001a\n\u0012disableSetBandMode\u0018\u0004 \u0001(\r\u0012\u000e\n\u0006RCType\u0018\u0005 \u0001(\r\u0012\u0011\n\tmodemMode\u0018\u0006 \u0001(\r\u0012\u000f\n\u0007fccMode\u0018\u0007 \u0001(\rb\u0006proto3"}, new Descriptors.FileDescriptor[]{RemoteControlDefine.getDescriptor()});

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCBandInfoTypeNtfy.class */
    public static final class RCBandInfoTypeNtfy extends GeneratedMessageV3 implements RCBandInfoTypeNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int BANDMODE_FIELD_NUMBER = 1;
        public static final int BANDWIDTH_FIELD_NUMBER = 2;
        public static final int DISTRICT_FIELD_NUMBER = 3;
        public static final int DISABLESETBANDMODE_FIELD_NUMBER = 4;
        public static final int RCTYPE_FIELD_NUMBER = 5;
        public static final int MODEMMODE_FIELD_NUMBER = 6;
        public static final int FCCMODE_FIELD_NUMBER = 7;
        private static final RCBandInfoTypeNtfy DEFAULT_INSTANCE = new RCBandInfoTypeNtfy();
        private static final Parser<RCBandInfoTypeNtfy> PARSER = new AbstractParser<RCBandInfoTypeNtfy>() { // from class: autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RCBandInfoTypeNtfy m8908parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RCBandInfoTypeNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object bandMode_;
        private volatile Object bandWidth_;
        private int district_;
        private int disableSetBandMode_;
        private int rCType_;
        private int modemMode_;
        private int fccMode_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCBandInfoTypeNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RCBandInfoTypeNtfyOrBuilder {
            private Object bandMode_;
            private Object bandWidth_;
            private int district_;
            private int disableSetBandMode_;
            private int rCType_;
            private int modemMode_;
            private int fccMode_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RemoteControlMessage.internal_static_autel_protocol_RCBandInfoTypeNtfy_descriptor;
            }

            private Builder() {
                this.bandMode_ = "";
                this.bandWidth_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.bandMode_ = "";
                this.bandWidth_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return RemoteControlMessage.internal_static_autel_protocol_RCBandInfoTypeNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RCBandInfoTypeNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8941clear() {
                super.clear();
                this.bandMode_ = "";
                this.bandWidth_ = "";
                this.district_ = 0;
                this.disableSetBandMode_ = 0;
                this.rCType_ = 0;
                this.modemMode_ = 0;
                this.fccMode_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RemoteControlMessage.internal_static_autel_protocol_RCBandInfoTypeNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCBandInfoTypeNtfy m8943getDefaultInstanceForType() {
                return RCBandInfoTypeNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCBandInfoTypeNtfy m8940build() throws UninitializedMessageException {
                RCBandInfoTypeNtfy rCBandInfoTypeNtfyM8939buildPartial = m8939buildPartial();
                if (rCBandInfoTypeNtfyM8939buildPartial.isInitialized()) {
                    return rCBandInfoTypeNtfyM8939buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rCBandInfoTypeNtfyM8939buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCBandInfoTypeNtfy m8939buildPartial() {
                RCBandInfoTypeNtfy rCBandInfoTypeNtfy = new RCBandInfoTypeNtfy(this);
                rCBandInfoTypeNtfy.bandMode_ = this.bandMode_;
                rCBandInfoTypeNtfy.bandWidth_ = this.bandWidth_;
                rCBandInfoTypeNtfy.district_ = this.district_;
                rCBandInfoTypeNtfy.disableSetBandMode_ = this.disableSetBandMode_;
                rCBandInfoTypeNtfy.rCType_ = this.rCType_;
                rCBandInfoTypeNtfy.modemMode_ = this.modemMode_;
                rCBandInfoTypeNtfy.fccMode_ = this.fccMode_;
                onBuilt();
                return rCBandInfoTypeNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8946clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8930setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8929clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8928clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8927setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8926addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8935mergeFrom(Message message) {
                if (message instanceof RCBandInfoTypeNtfy) {
                    return mergeFrom((RCBandInfoTypeNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RCBandInfoTypeNtfy rCBandInfoTypeNtfy) {
                if (rCBandInfoTypeNtfy == RCBandInfoTypeNtfy.getDefaultInstance()) {
                    return this;
                }
                if (!rCBandInfoTypeNtfy.getBandMode().isEmpty()) {
                    this.bandMode_ = rCBandInfoTypeNtfy.bandMode_;
                    onChanged();
                }
                if (!rCBandInfoTypeNtfy.getBandWidth().isEmpty()) {
                    this.bandWidth_ = rCBandInfoTypeNtfy.bandWidth_;
                    onChanged();
                }
                if (rCBandInfoTypeNtfy.getDistrict() != 0) {
                    setDistrict(rCBandInfoTypeNtfy.getDistrict());
                }
                if (rCBandInfoTypeNtfy.getDisableSetBandMode() != 0) {
                    setDisableSetBandMode(rCBandInfoTypeNtfy.getDisableSetBandMode());
                }
                if (rCBandInfoTypeNtfy.getRCType() != 0) {
                    setRCType(rCBandInfoTypeNtfy.getRCType());
                }
                if (rCBandInfoTypeNtfy.getModemMode() != 0) {
                    setModemMode(rCBandInfoTypeNtfy.getModemMode());
                }
                if (rCBandInfoTypeNtfy.getFccMode() != 0) {
                    setFccMode(rCBandInfoTypeNtfy.getFccMode());
                }
                m8924mergeUnknownFields(((GeneratedMessageV3) rCBandInfoTypeNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8944mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RCBandInfoTypeNtfy rCBandInfoTypeNtfy = null;
                try {
                    try {
                        rCBandInfoTypeNtfy = (RCBandInfoTypeNtfy) RCBandInfoTypeNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rCBandInfoTypeNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RCBandInfoTypeNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
            public String getBandMode() {
                Object obj = this.bandMode_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.bandMode_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
            public ByteString getBandModeBytes() {
                Object obj = this.bandMode_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.bandMode_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setBandMode(String str) {
                str.getClass();
                this.bandMode_ = str;
                onChanged();
                return this;
            }

            public Builder clearBandMode() {
                this.bandMode_ = RCBandInfoTypeNtfy.getDefaultInstance().getBandMode();
                onChanged();
                return this;
            }

            public Builder setBandModeBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.bandMode_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
            public String getBandWidth() {
                Object obj = this.bandWidth_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.bandWidth_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
            public ByteString getBandWidthBytes() {
                Object obj = this.bandWidth_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.bandWidth_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setBandWidth(String str) {
                str.getClass();
                this.bandWidth_ = str;
                onChanged();
                return this;
            }

            public Builder clearBandWidth() {
                this.bandWidth_ = RCBandInfoTypeNtfy.getDefaultInstance().getBandWidth();
                onChanged();
                return this;
            }

            public Builder setBandWidthBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.bandWidth_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
            public int getDistrict() {
                return this.district_;
            }

            public Builder setDistrict(int i) {
                this.district_ = i;
                onChanged();
                return this;
            }

            public Builder clearDistrict() {
                this.district_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
            public int getDisableSetBandMode() {
                return this.disableSetBandMode_;
            }

            public Builder setDisableSetBandMode(int i) {
                this.disableSetBandMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearDisableSetBandMode() {
                this.disableSetBandMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
            public int getRCType() {
                return this.rCType_;
            }

            public Builder setRCType(int i) {
                this.rCType_ = i;
                onChanged();
                return this;
            }

            public Builder clearRCType() {
                this.rCType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
            public int getModemMode() {
                return this.modemMode_;
            }

            public Builder setModemMode(int i) {
                this.modemMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearModemMode() {
                this.modemMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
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

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8925setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8924mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RCBandInfoTypeNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RCBandInfoTypeNtfy() {
            this.memoizedIsInitialized = (byte) -1;
            this.bandMode_ = "";
            this.bandWidth_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private RCBandInfoTypeNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                        this.bandMode_ = codedInputStream.readStringRequireUtf8();
                                    } else if (tag == 18) {
                                        this.bandWidth_ = codedInputStream.readStringRequireUtf8();
                                    } else if (tag == 24) {
                                        this.district_ = codedInputStream.readUInt32();
                                    } else if (tag == 32) {
                                        this.disableSetBandMode_ = codedInputStream.readUInt32();
                                    } else if (tag == 40) {
                                        this.rCType_ = codedInputStream.readUInt32();
                                    } else if (tag == 48) {
                                        this.modemMode_ = codedInputStream.readUInt32();
                                    } else if (tag == 56) {
                                        this.fccMode_ = codedInputStream.readUInt32();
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
            return RemoteControlMessage.internal_static_autel_protocol_RCBandInfoTypeNtfy_descriptor;
        }

        public static RCBandInfoTypeNtfy parseFrom(ByteBuffer byteBuffer) {
            return (RCBandInfoTypeNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static RCBandInfoTypeNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RCBandInfoTypeNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RCBandInfoTypeNtfy parseFrom(ByteString byteString) {
            return (RCBandInfoTypeNtfy) PARSER.parseFrom(byteString);
        }

        public static RCBandInfoTypeNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RCBandInfoTypeNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RCBandInfoTypeNtfy parseFrom(byte[] bArr) {
            return (RCBandInfoTypeNtfy) PARSER.parseFrom(bArr);
        }

        public static RCBandInfoTypeNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RCBandInfoTypeNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RCBandInfoTypeNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RCBandInfoTypeNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RCBandInfoTypeNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RCBandInfoTypeNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RCBandInfoTypeNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RCBandInfoTypeNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8904toBuilder();
        }

        public static Builder newBuilder(RCBandInfoTypeNtfy rCBandInfoTypeNtfy) {
            return DEFAULT_INSTANCE.m8904toBuilder().mergeFrom(rCBandInfoTypeNtfy);
        }

        public static RCBandInfoTypeNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RCBandInfoTypeNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RCBandInfoTypeNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RemoteControlMessage.internal_static_autel_protocol_RCBandInfoTypeNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RCBandInfoTypeNtfy.class, Builder.class);
        }

        @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
        public String getBandMode() {
            Object obj = this.bandMode_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.bandMode_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
        public ByteString getBandModeBytes() {
            Object obj = this.bandMode_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.bandMode_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
        public String getBandWidth() {
            Object obj = this.bandWidth_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.bandWidth_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
        public ByteString getBandWidthBytes() {
            Object obj = this.bandWidth_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.bandWidth_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
        public int getDistrict() {
            return this.district_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
        public int getDisableSetBandMode() {
            return this.disableSetBandMode_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
        public int getRCType() {
            return this.rCType_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
        public int getModemMode() {
            return this.modemMode_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCBandInfoTypeNtfyOrBuilder
        public int getFccMode() {
            return this.fccMode_;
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
            if (!GeneratedMessageV3.isStringEmpty(this.bandMode_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.bandMode_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.bandWidth_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.bandWidth_);
            }
            int i = this.district_;
            if (i != 0) {
                codedOutputStream.writeUInt32(3, i);
            }
            int i2 = this.disableSetBandMode_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(4, i2);
            }
            int i3 = this.rCType_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(5, i3);
            }
            int i4 = this.modemMode_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(6, i4);
            }
            int i5 = this.fccMode_;
            if (i5 != 0) {
                codedOutputStream.writeUInt32(7, i5);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.bandMode_)) {
                iComputeUInt32Size = GeneratedMessageV3.computeStringSize(1, this.bandMode_) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.bandWidth_)) {
                iComputeUInt32Size += GeneratedMessageV3.computeStringSize(2, this.bandWidth_);
            }
            int i2 = this.district_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(3, i2) + iComputeUInt32Size;
            }
            int i3 = this.disableSetBandMode_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(4, i3) + iComputeUInt32Size;
            }
            int i4 = this.rCType_;
            if (i4 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(5, i4) + iComputeUInt32Size;
            }
            int i5 = this.modemMode_;
            if (i5 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(6, i5) + iComputeUInt32Size;
            }
            int i6 = this.fccMode_;
            if (i6 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(7, i6) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RCBandInfoTypeNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RCBandInfoTypeNtfy rCBandInfoTypeNtfy = (RCBandInfoTypeNtfy) obj;
            return getBandMode().equals(rCBandInfoTypeNtfy.getBandMode()) && getBandWidth().equals(rCBandInfoTypeNtfy.getBandWidth()) && getDistrict() == rCBandInfoTypeNtfy.getDistrict() && getDisableSetBandMode() == rCBandInfoTypeNtfy.getDisableSetBandMode() && getRCType() == rCBandInfoTypeNtfy.getRCType() && getModemMode() == rCBandInfoTypeNtfy.getModemMode() && getFccMode() == rCBandInfoTypeNtfy.getFccMode() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rCBandInfoTypeNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getFccMode() + ((((getModemMode() + ((((getRCType() + ((((getDisableSetBandMode() + ((((getDistrict() + ((((getBandWidth().hashCode() + ((((getBandMode().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8905newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8904toBuilder() {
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
        public Builder m8901newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RCBandInfoTypeNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RCBandInfoTypeNtfy m8907getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCBandInfoTypeNtfyOrBuilder.class */
    public interface RCBandInfoTypeNtfyOrBuilder extends MessageOrBuilder {
        String getBandMode();

        ByteString getBandModeBytes();

        String getBandWidth();

        ByteString getBandWidthBytes();

        int getDistrict();

        int getDisableSetBandMode();

        int getRCType();

        int getModemMode();

        int getFccMode();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCHardwareButtonInfoNtfy.class */
    public static final class RCHardwareButtonInfoNtfy extends GeneratedMessageV3 implements RCHardwareButtonInfoNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int BUTTONTYPE_FIELD_NUMBER = 1;
        public static final int CLICKTYPE_FIELD_NUMBER = 2;
        public static final int THUMBWHEELVALUE_FIELD_NUMBER = 3;
        public static final int TIMESTAMP_FIELD_NUMBER = 4;
        private static final RCHardwareButtonInfoNtfy DEFAULT_INSTANCE = new RCHardwareButtonInfoNtfy();
        private static final Parser<RCHardwareButtonInfoNtfy> PARSER = new AbstractParser<RCHardwareButtonInfoNtfy>() { // from class: autel.protocol.RemoteControlMessage.RCHardwareButtonInfoNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RCHardwareButtonInfoNtfy m8955parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RCHardwareButtonInfoNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int buttonType_;
        private int clickType_;
        private int thumbWheelValue_;
        private long timeStamp_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCHardwareButtonInfoNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RCHardwareButtonInfoNtfyOrBuilder {
            private int buttonType_;
            private int clickType_;
            private int thumbWheelValue_;
            private long timeStamp_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RemoteControlMessage.internal_static_autel_protocol_RCHardwareButtonInfoNtfy_descriptor;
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
                return RemoteControlMessage.internal_static_autel_protocol_RCHardwareButtonInfoNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RCHardwareButtonInfoNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8988clear() {
                super.clear();
                this.buttonType_ = 0;
                this.clickType_ = 0;
                this.thumbWheelValue_ = 0;
                this.timeStamp_ = RCHardwareButtonInfoNtfy.serialVersionUID;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RemoteControlMessage.internal_static_autel_protocol_RCHardwareButtonInfoNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCHardwareButtonInfoNtfy m8990getDefaultInstanceForType() {
                return RCHardwareButtonInfoNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCHardwareButtonInfoNtfy m8987build() throws UninitializedMessageException {
                RCHardwareButtonInfoNtfy rCHardwareButtonInfoNtfyM8986buildPartial = m8986buildPartial();
                if (rCHardwareButtonInfoNtfyM8986buildPartial.isInitialized()) {
                    return rCHardwareButtonInfoNtfyM8986buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rCHardwareButtonInfoNtfyM8986buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCHardwareButtonInfoNtfy m8986buildPartial() {
                RCHardwareButtonInfoNtfy rCHardwareButtonInfoNtfy = new RCHardwareButtonInfoNtfy(this);
                rCHardwareButtonInfoNtfy.buttonType_ = this.buttonType_;
                rCHardwareButtonInfoNtfy.clickType_ = this.clickType_;
                rCHardwareButtonInfoNtfy.thumbWheelValue_ = this.thumbWheelValue_;
                rCHardwareButtonInfoNtfy.timeStamp_ = this.timeStamp_;
                onBuilt();
                return rCHardwareButtonInfoNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8993clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8977setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8976clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8975clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8974setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8973addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8982mergeFrom(Message message) {
                if (message instanceof RCHardwareButtonInfoNtfy) {
                    return mergeFrom((RCHardwareButtonInfoNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RCHardwareButtonInfoNtfy rCHardwareButtonInfoNtfy) {
                if (rCHardwareButtonInfoNtfy == RCHardwareButtonInfoNtfy.getDefaultInstance()) {
                    return this;
                }
                if (rCHardwareButtonInfoNtfy.getButtonType() != 0) {
                    setButtonType(rCHardwareButtonInfoNtfy.getButtonType());
                }
                if (rCHardwareButtonInfoNtfy.getClickType() != 0) {
                    setClickType(rCHardwareButtonInfoNtfy.getClickType());
                }
                if (rCHardwareButtonInfoNtfy.getThumbWheelValue() != 0) {
                    setThumbWheelValue(rCHardwareButtonInfoNtfy.getThumbWheelValue());
                }
                if (rCHardwareButtonInfoNtfy.getTimeStamp() != RCHardwareButtonInfoNtfy.serialVersionUID) {
                    setTimeStamp(rCHardwareButtonInfoNtfy.getTimeStamp());
                }
                m8971mergeUnknownFields(((GeneratedMessageV3) rCHardwareButtonInfoNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8991mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RCHardwareButtonInfoNtfy rCHardwareButtonInfoNtfy = null;
                try {
                    try {
                        rCHardwareButtonInfoNtfy = (RCHardwareButtonInfoNtfy) RCHardwareButtonInfoNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rCHardwareButtonInfoNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RCHardwareButtonInfoNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareButtonInfoNtfyOrBuilder
            public int getButtonType() {
                return this.buttonType_;
            }

            public Builder setButtonType(int i) {
                this.buttonType_ = i;
                onChanged();
                return this;
            }

            public Builder clearButtonType() {
                this.buttonType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareButtonInfoNtfyOrBuilder
            public int getClickType() {
                return this.clickType_;
            }

            public Builder setClickType(int i) {
                this.clickType_ = i;
                onChanged();
                return this;
            }

            public Builder clearClickType() {
                this.clickType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareButtonInfoNtfyOrBuilder
            public int getThumbWheelValue() {
                return this.thumbWheelValue_;
            }

            public Builder setThumbWheelValue(int i) {
                this.thumbWheelValue_ = i;
                onChanged();
                return this;
            }

            public Builder clearThumbWheelValue() {
                this.thumbWheelValue_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareButtonInfoNtfyOrBuilder
            public long getTimeStamp() {
                return this.timeStamp_;
            }

            public Builder setTimeStamp(long j) {
                this.timeStamp_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimeStamp() {
                this.timeStamp_ = RCHardwareButtonInfoNtfy.serialVersionUID;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8972setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8971mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RCHardwareButtonInfoNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RCHardwareButtonInfoNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RCHardwareButtonInfoNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.buttonType_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.clickType_ = codedInputStream.readInt32();
                            } else if (tag == 24) {
                                this.thumbWheelValue_ = codedInputStream.readInt32();
                            } else if (tag == 32) {
                                this.timeStamp_ = codedInputStream.readUInt64();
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
            return RemoteControlMessage.internal_static_autel_protocol_RCHardwareButtonInfoNtfy_descriptor;
        }

        public static RCHardwareButtonInfoNtfy parseFrom(ByteBuffer byteBuffer) {
            return (RCHardwareButtonInfoNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static RCHardwareButtonInfoNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RCHardwareButtonInfoNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RCHardwareButtonInfoNtfy parseFrom(ByteString byteString) {
            return (RCHardwareButtonInfoNtfy) PARSER.parseFrom(byteString);
        }

        public static RCHardwareButtonInfoNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RCHardwareButtonInfoNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RCHardwareButtonInfoNtfy parseFrom(byte[] bArr) {
            return (RCHardwareButtonInfoNtfy) PARSER.parseFrom(bArr);
        }

        public static RCHardwareButtonInfoNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RCHardwareButtonInfoNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RCHardwareButtonInfoNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RCHardwareButtonInfoNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RCHardwareButtonInfoNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RCHardwareButtonInfoNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RCHardwareButtonInfoNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RCHardwareButtonInfoNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8951toBuilder();
        }

        public static Builder newBuilder(RCHardwareButtonInfoNtfy rCHardwareButtonInfoNtfy) {
            return DEFAULT_INSTANCE.m8951toBuilder().mergeFrom(rCHardwareButtonInfoNtfy);
        }

        public static RCHardwareButtonInfoNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RCHardwareButtonInfoNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RCHardwareButtonInfoNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RemoteControlMessage.internal_static_autel_protocol_RCHardwareButtonInfoNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RCHardwareButtonInfoNtfy.class, Builder.class);
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareButtonInfoNtfyOrBuilder
        public int getButtonType() {
            return this.buttonType_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareButtonInfoNtfyOrBuilder
        public int getClickType() {
            return this.clickType_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareButtonInfoNtfyOrBuilder
        public int getThumbWheelValue() {
            return this.thumbWheelValue_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareButtonInfoNtfyOrBuilder
        public long getTimeStamp() {
            return this.timeStamp_;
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
            int i = this.buttonType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.clickType_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.thumbWheelValue_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            long j = this.timeStamp_;
            if (j != serialVersionUID) {
                codedOutputStream.writeUInt64(4, j);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt64Size = 0;
            int i2 = this.buttonType_;
            if (i2 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.clickType_;
            if (i3 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeUInt64Size;
            }
            int i4 = this.thumbWheelValue_;
            if (i4 != 0) {
                iComputeUInt64Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeUInt64Size;
            }
            long j = this.timeStamp_;
            if (j != serialVersionUID) {
                iComputeUInt64Size = CodedOutputStream.computeUInt64Size(4, j) + iComputeUInt64Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt64Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RCHardwareButtonInfoNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RCHardwareButtonInfoNtfy rCHardwareButtonInfoNtfy = (RCHardwareButtonInfoNtfy) obj;
            return getButtonType() == rCHardwareButtonInfoNtfy.getButtonType() && getClickType() == rCHardwareButtonInfoNtfy.getClickType() && getThumbWheelValue() == rCHardwareButtonInfoNtfy.getThumbWheelValue() && getTimeStamp() == rCHardwareButtonInfoNtfy.getTimeStamp() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rCHardwareButtonInfoNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashLong(getTimeStamp()) + ((((getThumbWheelValue() + ((((getClickType() + ((((getButtonType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8952newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8951toBuilder() {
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
        public Builder m8948newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RCHardwareButtonInfoNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RCHardwareButtonInfoNtfy m8954getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCHardwareButtonInfoNtfyOrBuilder.class */
    public interface RCHardwareButtonInfoNtfyOrBuilder extends MessageOrBuilder {
        int getButtonType();

        int getClickType();

        int getThumbWheelValue();

        long getTimeStamp();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCHardwareStateNtfy.class */
    public static final class RCHardwareStateNtfy extends GeneratedMessageV3 implements RCHardwareStateNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int LEFTHORIZONTALVALUE_FIELD_NUMBER = 1;
        public static final int LEFTVERTICALVALUE_FIELD_NUMBER = 2;
        public static final int RIGHTHORIZONTALVALUE_FIELD_NUMBER = 3;
        public static final int RIGHTVERTICALVALUE_FIELD_NUMBER = 4;
        public static final int WHEELVALUE1_FIELD_NUMBER = 5;
        public static final int WHEELVALUE2_FIELD_NUMBER = 6;
        public static final int FLIGHTMODE_FIELD_NUMBER = 7;
        public static final int BUTTONTYPE_FIELD_NUMBER = 8;
        public static final int COMBINEDBUTTONTYPE_FIELD_NUMBER = 9;
        private static final RCHardwareStateNtfy DEFAULT_INSTANCE = new RCHardwareStateNtfy();
        private static final Parser<RCHardwareStateNtfy> PARSER = new AbstractParser<RCHardwareStateNtfy>() { // from class: autel.protocol.RemoteControlMessage.RCHardwareStateNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RCHardwareStateNtfy m9002parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RCHardwareStateNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int leftHorizontalValue_;
        private int leftVerticalValue_;
        private int rightHorizontalValue_;
        private int rightVerticalValue_;
        private int wheelValue1_;
        private int wheelValue2_;
        private int flightMode_;
        private int buttonType_;
        private int combinedButtonType_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCHardwareStateNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RCHardwareStateNtfyOrBuilder {
            private int leftHorizontalValue_;
            private int leftVerticalValue_;
            private int rightHorizontalValue_;
            private int rightVerticalValue_;
            private int wheelValue1_;
            private int wheelValue2_;
            private int flightMode_;
            private int buttonType_;
            private int combinedButtonType_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RemoteControlMessage.internal_static_autel_protocol_RCHardwareStateNtfy_descriptor;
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
                return RemoteControlMessage.internal_static_autel_protocol_RCHardwareStateNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RCHardwareStateNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9035clear() {
                super.clear();
                this.leftHorizontalValue_ = 0;
                this.leftVerticalValue_ = 0;
                this.rightHorizontalValue_ = 0;
                this.rightVerticalValue_ = 0;
                this.wheelValue1_ = 0;
                this.wheelValue2_ = 0;
                this.flightMode_ = 0;
                this.buttonType_ = 0;
                this.combinedButtonType_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RemoteControlMessage.internal_static_autel_protocol_RCHardwareStateNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCHardwareStateNtfy m9037getDefaultInstanceForType() {
                return RCHardwareStateNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCHardwareStateNtfy m9034build() throws UninitializedMessageException {
                RCHardwareStateNtfy rCHardwareStateNtfyM9033buildPartial = m9033buildPartial();
                if (rCHardwareStateNtfyM9033buildPartial.isInitialized()) {
                    return rCHardwareStateNtfyM9033buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rCHardwareStateNtfyM9033buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCHardwareStateNtfy m9033buildPartial() {
                RCHardwareStateNtfy rCHardwareStateNtfy = new RCHardwareStateNtfy(this);
                rCHardwareStateNtfy.leftHorizontalValue_ = this.leftHorizontalValue_;
                rCHardwareStateNtfy.leftVerticalValue_ = this.leftVerticalValue_;
                rCHardwareStateNtfy.rightHorizontalValue_ = this.rightHorizontalValue_;
                rCHardwareStateNtfy.rightVerticalValue_ = this.rightVerticalValue_;
                rCHardwareStateNtfy.wheelValue1_ = this.wheelValue1_;
                rCHardwareStateNtfy.wheelValue2_ = this.wheelValue2_;
                rCHardwareStateNtfy.flightMode_ = this.flightMode_;
                rCHardwareStateNtfy.buttonType_ = this.buttonType_;
                rCHardwareStateNtfy.combinedButtonType_ = this.combinedButtonType_;
                onBuilt();
                return rCHardwareStateNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9040clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9024setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9023clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9022clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9021setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9020addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9029mergeFrom(Message message) {
                if (message instanceof RCHardwareStateNtfy) {
                    return mergeFrom((RCHardwareStateNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RCHardwareStateNtfy rCHardwareStateNtfy) {
                if (rCHardwareStateNtfy == RCHardwareStateNtfy.getDefaultInstance()) {
                    return this;
                }
                if (rCHardwareStateNtfy.getLeftHorizontalValue() != 0) {
                    setLeftHorizontalValue(rCHardwareStateNtfy.getLeftHorizontalValue());
                }
                if (rCHardwareStateNtfy.getLeftVerticalValue() != 0) {
                    setLeftVerticalValue(rCHardwareStateNtfy.getLeftVerticalValue());
                }
                if (rCHardwareStateNtfy.getRightHorizontalValue() != 0) {
                    setRightHorizontalValue(rCHardwareStateNtfy.getRightHorizontalValue());
                }
                if (rCHardwareStateNtfy.getRightVerticalValue() != 0) {
                    setRightVerticalValue(rCHardwareStateNtfy.getRightVerticalValue());
                }
                if (rCHardwareStateNtfy.getWheelValue1() != 0) {
                    setWheelValue1(rCHardwareStateNtfy.getWheelValue1());
                }
                if (rCHardwareStateNtfy.getWheelValue2() != 0) {
                    setWheelValue2(rCHardwareStateNtfy.getWheelValue2());
                }
                if (rCHardwareStateNtfy.getFlightMode() != 0) {
                    setFlightMode(rCHardwareStateNtfy.getFlightMode());
                }
                if (rCHardwareStateNtfy.getButtonType() != 0) {
                    setButtonType(rCHardwareStateNtfy.getButtonType());
                }
                if (rCHardwareStateNtfy.getCombinedButtonType() != 0) {
                    setCombinedButtonType(rCHardwareStateNtfy.getCombinedButtonType());
                }
                m9018mergeUnknownFields(((GeneratedMessageV3) rCHardwareStateNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9038mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RCHardwareStateNtfy rCHardwareStateNtfy = null;
                try {
                    try {
                        rCHardwareStateNtfy = (RCHardwareStateNtfy) RCHardwareStateNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rCHardwareStateNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RCHardwareStateNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
            public int getLeftHorizontalValue() {
                return this.leftHorizontalValue_;
            }

            public Builder setLeftHorizontalValue(int i) {
                this.leftHorizontalValue_ = i;
                onChanged();
                return this;
            }

            public Builder clearLeftHorizontalValue() {
                this.leftHorizontalValue_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
            public int getLeftVerticalValue() {
                return this.leftVerticalValue_;
            }

            public Builder setLeftVerticalValue(int i) {
                this.leftVerticalValue_ = i;
                onChanged();
                return this;
            }

            public Builder clearLeftVerticalValue() {
                this.leftVerticalValue_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
            public int getRightHorizontalValue() {
                return this.rightHorizontalValue_;
            }

            public Builder setRightHorizontalValue(int i) {
                this.rightHorizontalValue_ = i;
                onChanged();
                return this;
            }

            public Builder clearRightHorizontalValue() {
                this.rightHorizontalValue_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
            public int getRightVerticalValue() {
                return this.rightVerticalValue_;
            }

            public Builder setRightVerticalValue(int i) {
                this.rightVerticalValue_ = i;
                onChanged();
                return this;
            }

            public Builder clearRightVerticalValue() {
                this.rightVerticalValue_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
            public int getWheelValue1() {
                return this.wheelValue1_;
            }

            public Builder setWheelValue1(int i) {
                this.wheelValue1_ = i;
                onChanged();
                return this;
            }

            public Builder clearWheelValue1() {
                this.wheelValue1_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
            public int getWheelValue2() {
                return this.wheelValue2_;
            }

            public Builder setWheelValue2(int i) {
                this.wheelValue2_ = i;
                onChanged();
                return this;
            }

            public Builder clearWheelValue2() {
                this.wheelValue2_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
            public int getFlightMode() {
                return this.flightMode_;
            }

            public Builder setFlightMode(int i) {
                this.flightMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearFlightMode() {
                this.flightMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
            public int getButtonType() {
                return this.buttonType_;
            }

            public Builder setButtonType(int i) {
                this.buttonType_ = i;
                onChanged();
                return this;
            }

            public Builder clearButtonType() {
                this.buttonType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
            public int getCombinedButtonType() {
                return this.combinedButtonType_;
            }

            public Builder setCombinedButtonType(int i) {
                this.combinedButtonType_ = i;
                onChanged();
                return this;
            }

            public Builder clearCombinedButtonType() {
                this.combinedButtonType_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9019setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9018mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RCHardwareStateNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RCHardwareStateNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RCHardwareStateNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.leftHorizontalValue_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.leftVerticalValue_ = codedInputStream.readInt32();
                                } else if (tag == 24) {
                                    this.rightHorizontalValue_ = codedInputStream.readInt32();
                                } else if (tag == 32) {
                                    this.rightVerticalValue_ = codedInputStream.readInt32();
                                } else if (tag == 40) {
                                    this.wheelValue1_ = codedInputStream.readInt32();
                                } else if (tag == 48) {
                                    this.wheelValue2_ = codedInputStream.readInt32();
                                } else if (tag == 56) {
                                    this.flightMode_ = codedInputStream.readInt32();
                                } else if (tag == 64) {
                                    this.buttonType_ = codedInputStream.readInt32();
                                } else if (tag == 72) {
                                    this.combinedButtonType_ = codedInputStream.readInt32();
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
            return RemoteControlMessage.internal_static_autel_protocol_RCHardwareStateNtfy_descriptor;
        }

        public static RCHardwareStateNtfy parseFrom(ByteBuffer byteBuffer) {
            return (RCHardwareStateNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static RCHardwareStateNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RCHardwareStateNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RCHardwareStateNtfy parseFrom(ByteString byteString) {
            return (RCHardwareStateNtfy) PARSER.parseFrom(byteString);
        }

        public static RCHardwareStateNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RCHardwareStateNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RCHardwareStateNtfy parseFrom(byte[] bArr) {
            return (RCHardwareStateNtfy) PARSER.parseFrom(bArr);
        }

        public static RCHardwareStateNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RCHardwareStateNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RCHardwareStateNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RCHardwareStateNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RCHardwareStateNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RCHardwareStateNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RCHardwareStateNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RCHardwareStateNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8998toBuilder();
        }

        public static Builder newBuilder(RCHardwareStateNtfy rCHardwareStateNtfy) {
            return DEFAULT_INSTANCE.m8998toBuilder().mergeFrom(rCHardwareStateNtfy);
        }

        public static RCHardwareStateNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RCHardwareStateNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RCHardwareStateNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RemoteControlMessage.internal_static_autel_protocol_RCHardwareStateNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RCHardwareStateNtfy.class, Builder.class);
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
        public int getLeftHorizontalValue() {
            return this.leftHorizontalValue_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
        public int getLeftVerticalValue() {
            return this.leftVerticalValue_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
        public int getRightHorizontalValue() {
            return this.rightHorizontalValue_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
        public int getRightVerticalValue() {
            return this.rightVerticalValue_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
        public int getWheelValue1() {
            return this.wheelValue1_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
        public int getWheelValue2() {
            return this.wheelValue2_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
        public int getFlightMode() {
            return this.flightMode_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
        public int getButtonType() {
            return this.buttonType_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCHardwareStateNtfyOrBuilder
        public int getCombinedButtonType() {
            return this.combinedButtonType_;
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
            int i = this.leftHorizontalValue_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.leftVerticalValue_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.rightHorizontalValue_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            int i4 = this.rightVerticalValue_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(4, i4);
            }
            int i5 = this.wheelValue1_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(5, i5);
            }
            int i6 = this.wheelValue2_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(6, i6);
            }
            int i7 = this.flightMode_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(7, i7);
            }
            int i8 = this.buttonType_;
            if (i8 != 0) {
                codedOutputStream.writeInt32(8, i8);
            }
            int i9 = this.combinedButtonType_;
            if (i9 != 0) {
                codedOutputStream.writeInt32(9, i9);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.leftHorizontalValue_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.leftVerticalValue_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.rightHorizontalValue_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int i5 = this.rightVerticalValue_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i5) + iComputeInt32Size;
            }
            int i6 = this.wheelValue1_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i6) + iComputeInt32Size;
            }
            int i7 = this.wheelValue2_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(6, i7) + iComputeInt32Size;
            }
            int i8 = this.flightMode_;
            if (i8 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(7, i8) + iComputeInt32Size;
            }
            int i9 = this.buttonType_;
            if (i9 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(8, i9) + iComputeInt32Size;
            }
            int i10 = this.combinedButtonType_;
            if (i10 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(9, i10) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RCHardwareStateNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RCHardwareStateNtfy rCHardwareStateNtfy = (RCHardwareStateNtfy) obj;
            return getLeftHorizontalValue() == rCHardwareStateNtfy.getLeftHorizontalValue() && getLeftVerticalValue() == rCHardwareStateNtfy.getLeftVerticalValue() && getRightHorizontalValue() == rCHardwareStateNtfy.getRightHorizontalValue() && getRightVerticalValue() == rCHardwareStateNtfy.getRightVerticalValue() && getWheelValue1() == rCHardwareStateNtfy.getWheelValue1() && getWheelValue2() == rCHardwareStateNtfy.getWheelValue2() && getFlightMode() == rCHardwareStateNtfy.getFlightMode() && getButtonType() == rCHardwareStateNtfy.getButtonType() && getCombinedButtonType() == rCHardwareStateNtfy.getCombinedButtonType() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rCHardwareStateNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getCombinedButtonType() + ((((getButtonType() + ((((getFlightMode() + ((((getWheelValue2() + ((((getWheelValue1() + ((((getRightVerticalValue() + ((((getRightHorizontalValue() + ((((getLeftVerticalValue() + ((((getLeftHorizontalValue() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8999newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8998toBuilder() {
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
        public Builder m8995newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RCHardwareStateNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RCHardwareStateNtfy m9001getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCHardwareStateNtfyOrBuilder.class */
    public interface RCHardwareStateNtfyOrBuilder extends MessageOrBuilder {
        int getLeftHorizontalValue();

        int getLeftVerticalValue();

        int getRightHorizontalValue();

        int getRightVerticalValue();

        int getWheelValue1();

        int getWheelValue2();

        int getFlightMode();

        int getButtonType();

        int getCombinedButtonType();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCStateNtfy.class */
    public static final class RCStateNtfy extends GeneratedMessageV3 implements RCStateNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RCSIGNALQUALITY_FIELD_NUMBER = 1;
        public static final int DSPSIGNALQUALITY_FIELD_NUMBER = 2;
        public static final int REMAINPOWERPERCENT_FIELD_NUMBER = 3;
        public static final int CALIBRATIONSTATE_FIELD_NUMBER = 4;
        public static final int BATTERYTEMPERATURE_FIELD_NUMBER = 5;
        public static final int CHARGINGVOLTAGE_FIELD_NUMBER = 6;
        public static final int ISDRONENESTMODE_FIELD_NUMBER = 7;
        private static final RCStateNtfy DEFAULT_INSTANCE = new RCStateNtfy();
        private static final Parser<RCStateNtfy> PARSER = new AbstractParser<RCStateNtfy>() { // from class: autel.protocol.RemoteControlMessage.RCStateNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RCStateNtfy m9049parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RCStateNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int rcSignalQuality_;
        private int dspSignalQuality_;
        private int remainPowerPercent_;
        private int calibrationState_;
        private int batteryTemperature_;
        private int chargingVoltage_;
        private int isDroneNestMode_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCStateNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RCStateNtfyOrBuilder {
            private int rcSignalQuality_;
            private int dspSignalQuality_;
            private int remainPowerPercent_;
            private int calibrationState_;
            private int batteryTemperature_;
            private int chargingVoltage_;
            private int isDroneNestMode_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RemoteControlMessage.internal_static_autel_protocol_RCStateNtfy_descriptor;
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
                return RemoteControlMessage.internal_static_autel_protocol_RCStateNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RCStateNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9082clear() {
                super.clear();
                this.rcSignalQuality_ = 0;
                this.dspSignalQuality_ = 0;
                this.remainPowerPercent_ = 0;
                this.calibrationState_ = 0;
                this.batteryTemperature_ = 0;
                this.chargingVoltage_ = 0;
                this.isDroneNestMode_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RemoteControlMessage.internal_static_autel_protocol_RCStateNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCStateNtfy m9084getDefaultInstanceForType() {
                return RCStateNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCStateNtfy m9081build() throws UninitializedMessageException {
                RCStateNtfy rCStateNtfyM9080buildPartial = m9080buildPartial();
                if (rCStateNtfyM9080buildPartial.isInitialized()) {
                    return rCStateNtfyM9080buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rCStateNtfyM9080buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RCStateNtfy m9080buildPartial() {
                RCStateNtfy rCStateNtfy = new RCStateNtfy(this);
                rCStateNtfy.rcSignalQuality_ = this.rcSignalQuality_;
                rCStateNtfy.dspSignalQuality_ = this.dspSignalQuality_;
                rCStateNtfy.remainPowerPercent_ = this.remainPowerPercent_;
                rCStateNtfy.calibrationState_ = this.calibrationState_;
                rCStateNtfy.batteryTemperature_ = this.batteryTemperature_;
                rCStateNtfy.chargingVoltage_ = this.chargingVoltage_;
                rCStateNtfy.isDroneNestMode_ = this.isDroneNestMode_;
                onBuilt();
                return rCStateNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9087clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9071setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9070clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9069clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9068setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9067addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9076mergeFrom(Message message) {
                if (message instanceof RCStateNtfy) {
                    return mergeFrom((RCStateNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RCStateNtfy rCStateNtfy) {
                if (rCStateNtfy == RCStateNtfy.getDefaultInstance()) {
                    return this;
                }
                if (rCStateNtfy.getRcSignalQuality() != 0) {
                    setRcSignalQuality(rCStateNtfy.getRcSignalQuality());
                }
                if (rCStateNtfy.getDspSignalQuality() != 0) {
                    setDspSignalQuality(rCStateNtfy.getDspSignalQuality());
                }
                if (rCStateNtfy.getRemainPowerPercent() != 0) {
                    setRemainPowerPercent(rCStateNtfy.getRemainPowerPercent());
                }
                if (rCStateNtfy.getCalibrationState() != 0) {
                    setCalibrationState(rCStateNtfy.getCalibrationState());
                }
                if (rCStateNtfy.getBatteryTemperature() != 0) {
                    setBatteryTemperature(rCStateNtfy.getBatteryTemperature());
                }
                if (rCStateNtfy.getChargingVoltage() != 0) {
                    setChargingVoltage(rCStateNtfy.getChargingVoltage());
                }
                if (rCStateNtfy.getIsDroneNestMode() != 0) {
                    setIsDroneNestMode(rCStateNtfy.getIsDroneNestMode());
                }
                m9065mergeUnknownFields(((GeneratedMessageV3) rCStateNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9085mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RCStateNtfy rCStateNtfy = null;
                try {
                    try {
                        rCStateNtfy = (RCStateNtfy) RCStateNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rCStateNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RCStateNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
            public int getRcSignalQuality() {
                return this.rcSignalQuality_;
            }

            public Builder setRcSignalQuality(int i) {
                this.rcSignalQuality_ = i;
                onChanged();
                return this;
            }

            public Builder clearRcSignalQuality() {
                this.rcSignalQuality_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
            public int getDspSignalQuality() {
                return this.dspSignalQuality_;
            }

            public Builder setDspSignalQuality(int i) {
                this.dspSignalQuality_ = i;
                onChanged();
                return this;
            }

            public Builder clearDspSignalQuality() {
                this.dspSignalQuality_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
            public int getRemainPowerPercent() {
                return this.remainPowerPercent_;
            }

            public Builder setRemainPowerPercent(int i) {
                this.remainPowerPercent_ = i;
                onChanged();
                return this;
            }

            public Builder clearRemainPowerPercent() {
                this.remainPowerPercent_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
            public int getCalibrationState() {
                return this.calibrationState_;
            }

            public Builder setCalibrationState(int i) {
                this.calibrationState_ = i;
                onChanged();
                return this;
            }

            public Builder clearCalibrationState() {
                this.calibrationState_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
            public int getBatteryTemperature() {
                return this.batteryTemperature_;
            }

            public Builder setBatteryTemperature(int i) {
                this.batteryTemperature_ = i;
                onChanged();
                return this;
            }

            public Builder clearBatteryTemperature() {
                this.batteryTemperature_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
            public int getChargingVoltage() {
                return this.chargingVoltage_;
            }

            public Builder setChargingVoltage(int i) {
                this.chargingVoltage_ = i;
                onChanged();
                return this;
            }

            public Builder clearChargingVoltage() {
                this.chargingVoltage_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
            public int getIsDroneNestMode() {
                return this.isDroneNestMode_;
            }

            public Builder setIsDroneNestMode(int i) {
                this.isDroneNestMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearIsDroneNestMode() {
                this.isDroneNestMode_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9066setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9065mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RCStateNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RCStateNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private RCStateNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                        this.rcSignalQuality_ = codedInputStream.readUInt32();
                                    } else if (tag == 16) {
                                        this.dspSignalQuality_ = codedInputStream.readUInt32();
                                    } else if (tag == 24) {
                                        this.remainPowerPercent_ = codedInputStream.readUInt32();
                                    } else if (tag == 32) {
                                        this.calibrationState_ = codedInputStream.readUInt32();
                                    } else if (tag == 40) {
                                        this.batteryTemperature_ = codedInputStream.readUInt32();
                                    } else if (tag == 48) {
                                        this.chargingVoltage_ = codedInputStream.readUInt32();
                                    } else if (tag == 56) {
                                        this.isDroneNestMode_ = codedInputStream.readUInt32();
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
            return RemoteControlMessage.internal_static_autel_protocol_RCStateNtfy_descriptor;
        }

        public static RCStateNtfy parseFrom(ByteBuffer byteBuffer) {
            return (RCStateNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static RCStateNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RCStateNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RCStateNtfy parseFrom(ByteString byteString) {
            return (RCStateNtfy) PARSER.parseFrom(byteString);
        }

        public static RCStateNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RCStateNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RCStateNtfy parseFrom(byte[] bArr) {
            return (RCStateNtfy) PARSER.parseFrom(bArr);
        }

        public static RCStateNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RCStateNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RCStateNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RCStateNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RCStateNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RCStateNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RCStateNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RCStateNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9045toBuilder();
        }

        public static Builder newBuilder(RCStateNtfy rCStateNtfy) {
            return DEFAULT_INSTANCE.m9045toBuilder().mergeFrom(rCStateNtfy);
        }

        public static RCStateNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RCStateNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RCStateNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RemoteControlMessage.internal_static_autel_protocol_RCStateNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RCStateNtfy.class, Builder.class);
        }

        @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
        public int getRcSignalQuality() {
            return this.rcSignalQuality_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
        public int getDspSignalQuality() {
            return this.dspSignalQuality_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
        public int getRemainPowerPercent() {
            return this.remainPowerPercent_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
        public int getCalibrationState() {
            return this.calibrationState_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
        public int getBatteryTemperature() {
            return this.batteryTemperature_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
        public int getChargingVoltage() {
            return this.chargingVoltage_;
        }

        @Override // autel.protocol.RemoteControlMessage.RCStateNtfyOrBuilder
        public int getIsDroneNestMode() {
            return this.isDroneNestMode_;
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
            int i = this.rcSignalQuality_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.dspSignalQuality_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            int i3 = this.remainPowerPercent_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(3, i3);
            }
            int i4 = this.calibrationState_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(4, i4);
            }
            int i5 = this.batteryTemperature_;
            if (i5 != 0) {
                codedOutputStream.writeUInt32(5, i5);
            }
            int i6 = this.chargingVoltage_;
            if (i6 != 0) {
                codedOutputStream.writeUInt32(6, i6);
            }
            int i7 = this.isDroneNestMode_;
            if (i7 != 0) {
                codedOutputStream.writeUInt32(7, i7);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            int i2 = this.rcSignalQuality_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.dspSignalQuality_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i3) + iComputeUInt32Size;
            }
            int i4 = this.remainPowerPercent_;
            if (i4 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(3, i4) + iComputeUInt32Size;
            }
            int i5 = this.calibrationState_;
            if (i5 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(4, i5) + iComputeUInt32Size;
            }
            int i6 = this.batteryTemperature_;
            if (i6 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(5, i6) + iComputeUInt32Size;
            }
            int i7 = this.chargingVoltage_;
            if (i7 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(6, i7) + iComputeUInt32Size;
            }
            int i8 = this.isDroneNestMode_;
            if (i8 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(7, i8) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RCStateNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RCStateNtfy rCStateNtfy = (RCStateNtfy) obj;
            return getRcSignalQuality() == rCStateNtfy.getRcSignalQuality() && getDspSignalQuality() == rCStateNtfy.getDspSignalQuality() && getRemainPowerPercent() == rCStateNtfy.getRemainPowerPercent() && getCalibrationState() == rCStateNtfy.getCalibrationState() && getBatteryTemperature() == rCStateNtfy.getBatteryTemperature() && getChargingVoltage() == rCStateNtfy.getChargingVoltage() && getIsDroneNestMode() == rCStateNtfy.getIsDroneNestMode() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rCStateNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getIsDroneNestMode() + ((((getChargingVoltage() + ((((getBatteryTemperature() + ((((getCalibrationState() + ((((getRemainPowerPercent() + ((((getDspSignalQuality() + ((((getRcSignalQuality() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9046newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9045toBuilder() {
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
        public Builder m9042newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RCStateNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RCStateNtfy m9048getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RCStateNtfyOrBuilder.class */
    public interface RCStateNtfyOrBuilder extends MessageOrBuilder {
        int getRcSignalQuality();

        int getDspSignalQuality();

        int getRemainPowerPercent();

        int getCalibrationState();

        int getBatteryTemperature();

        int getChargingVoltage();

        int getIsDroneNestMode();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RockerCalibrationStateNtfy.class */
    public static final class RockerCalibrationStateNtfy extends GeneratedMessageV3 implements RockerCalibrationStateNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RIGHTSTICKSTATUS_FIELD_NUMBER = 1;
        public static final int LEFTSTICKSTATUS_FIELD_NUMBER = 2;
        public static final int RIGHTTHUMBWHEELSTATUS_FIELD_NUMBER = 3;
        public static final int LEFTTHUMBWHEELSTATUS_FIELD_NUMBER = 4;
        public static final int MIDVALIBFLAG_FIELD_NUMBER = 5;
        private static final RockerCalibrationStateNtfy DEFAULT_INSTANCE = new RockerCalibrationStateNtfy();
        private static final Parser<RockerCalibrationStateNtfy> PARSER = new AbstractParser<RockerCalibrationStateNtfy>() { // from class: autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RockerCalibrationStateNtfy m9096parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RockerCalibrationStateNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int rightStickStatus_;
        private int leftStickStatus_;
        private int rightThumbWheelStatus_;
        private int leftThumbWheelStatus_;
        private int midValibFlag_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RockerCalibrationStateNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RockerCalibrationStateNtfyOrBuilder {
            private int rightStickStatus_;
            private int leftStickStatus_;
            private int rightThumbWheelStatus_;
            private int leftThumbWheelStatus_;
            private int midValibFlag_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RemoteControlMessage.internal_static_autel_protocol_RockerCalibrationStateNtfy_descriptor;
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
                return RemoteControlMessage.internal_static_autel_protocol_RockerCalibrationStateNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RockerCalibrationStateNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9129clear() {
                super.clear();
                this.rightStickStatus_ = 0;
                this.leftStickStatus_ = 0;
                this.rightThumbWheelStatus_ = 0;
                this.leftThumbWheelStatus_ = 0;
                this.midValibFlag_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RemoteControlMessage.internal_static_autel_protocol_RockerCalibrationStateNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RockerCalibrationStateNtfy m9131getDefaultInstanceForType() {
                return RockerCalibrationStateNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RockerCalibrationStateNtfy m9128build() throws UninitializedMessageException {
                RockerCalibrationStateNtfy rockerCalibrationStateNtfyM9127buildPartial = m9127buildPartial();
                if (rockerCalibrationStateNtfyM9127buildPartial.isInitialized()) {
                    return rockerCalibrationStateNtfyM9127buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rockerCalibrationStateNtfyM9127buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RockerCalibrationStateNtfy m9127buildPartial() {
                RockerCalibrationStateNtfy rockerCalibrationStateNtfy = new RockerCalibrationStateNtfy(this);
                rockerCalibrationStateNtfy.rightStickStatus_ = this.rightStickStatus_;
                rockerCalibrationStateNtfy.leftStickStatus_ = this.leftStickStatus_;
                rockerCalibrationStateNtfy.rightThumbWheelStatus_ = this.rightThumbWheelStatus_;
                rockerCalibrationStateNtfy.leftThumbWheelStatus_ = this.leftThumbWheelStatus_;
                rockerCalibrationStateNtfy.midValibFlag_ = this.midValibFlag_;
                onBuilt();
                return rockerCalibrationStateNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9134clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9118setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9117clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9116clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9115setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9114addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9123mergeFrom(Message message) {
                if (message instanceof RockerCalibrationStateNtfy) {
                    return mergeFrom((RockerCalibrationStateNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RockerCalibrationStateNtfy rockerCalibrationStateNtfy) {
                if (rockerCalibrationStateNtfy == RockerCalibrationStateNtfy.getDefaultInstance()) {
                    return this;
                }
                if (rockerCalibrationStateNtfy.getRightStickStatus() != 0) {
                    setRightStickStatus(rockerCalibrationStateNtfy.getRightStickStatus());
                }
                if (rockerCalibrationStateNtfy.getLeftStickStatus() != 0) {
                    setLeftStickStatus(rockerCalibrationStateNtfy.getLeftStickStatus());
                }
                if (rockerCalibrationStateNtfy.getRightThumbWheelStatus() != 0) {
                    setRightThumbWheelStatus(rockerCalibrationStateNtfy.getRightThumbWheelStatus());
                }
                if (rockerCalibrationStateNtfy.getLeftThumbWheelStatus() != 0) {
                    setLeftThumbWheelStatus(rockerCalibrationStateNtfy.getLeftThumbWheelStatus());
                }
                if (rockerCalibrationStateNtfy.getMidValibFlag() != 0) {
                    setMidValibFlag(rockerCalibrationStateNtfy.getMidValibFlag());
                }
                m9112mergeUnknownFields(((GeneratedMessageV3) rockerCalibrationStateNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9132mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RockerCalibrationStateNtfy rockerCalibrationStateNtfy = null;
                try {
                    try {
                        rockerCalibrationStateNtfy = (RockerCalibrationStateNtfy) RockerCalibrationStateNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rockerCalibrationStateNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RockerCalibrationStateNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfyOrBuilder
            public int getRightStickStatus() {
                return this.rightStickStatus_;
            }

            public Builder setRightStickStatus(int i) {
                this.rightStickStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearRightStickStatus() {
                this.rightStickStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfyOrBuilder
            public int getLeftStickStatus() {
                return this.leftStickStatus_;
            }

            public Builder setLeftStickStatus(int i) {
                this.leftStickStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearLeftStickStatus() {
                this.leftStickStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfyOrBuilder
            public int getRightThumbWheelStatus() {
                return this.rightThumbWheelStatus_;
            }

            public Builder setRightThumbWheelStatus(int i) {
                this.rightThumbWheelStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearRightThumbWheelStatus() {
                this.rightThumbWheelStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfyOrBuilder
            public int getLeftThumbWheelStatus() {
                return this.leftThumbWheelStatus_;
            }

            public Builder setLeftThumbWheelStatus(int i) {
                this.leftThumbWheelStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearLeftThumbWheelStatus() {
                this.leftThumbWheelStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfyOrBuilder
            public int getMidValibFlag() {
                return this.midValibFlag_;
            }

            public Builder setMidValibFlag(int i) {
                this.midValibFlag_ = i;
                onChanged();
                return this;
            }

            public Builder clearMidValibFlag() {
                this.midValibFlag_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9113setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9112mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RockerCalibrationStateNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RockerCalibrationStateNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RockerCalibrationStateNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.rightStickStatus_ = codedInputStream.readUInt32();
                            } else if (tag == 16) {
                                this.leftStickStatus_ = codedInputStream.readUInt32();
                            } else if (tag == 24) {
                                this.rightThumbWheelStatus_ = codedInputStream.readUInt32();
                            } else if (tag == 32) {
                                this.leftThumbWheelStatus_ = codedInputStream.readUInt32();
                            } else if (tag == 40) {
                                this.midValibFlag_ = codedInputStream.readUInt32();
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
            return RemoteControlMessage.internal_static_autel_protocol_RockerCalibrationStateNtfy_descriptor;
        }

        public static RockerCalibrationStateNtfy parseFrom(ByteBuffer byteBuffer) {
            return (RockerCalibrationStateNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static RockerCalibrationStateNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RockerCalibrationStateNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RockerCalibrationStateNtfy parseFrom(ByteString byteString) {
            return (RockerCalibrationStateNtfy) PARSER.parseFrom(byteString);
        }

        public static RockerCalibrationStateNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RockerCalibrationStateNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RockerCalibrationStateNtfy parseFrom(byte[] bArr) {
            return (RockerCalibrationStateNtfy) PARSER.parseFrom(bArr);
        }

        public static RockerCalibrationStateNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RockerCalibrationStateNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RockerCalibrationStateNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RockerCalibrationStateNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RockerCalibrationStateNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RockerCalibrationStateNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RockerCalibrationStateNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RockerCalibrationStateNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9092toBuilder();
        }

        public static Builder newBuilder(RockerCalibrationStateNtfy rockerCalibrationStateNtfy) {
            return DEFAULT_INSTANCE.m9092toBuilder().mergeFrom(rockerCalibrationStateNtfy);
        }

        public static RockerCalibrationStateNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RockerCalibrationStateNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RockerCalibrationStateNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RemoteControlMessage.internal_static_autel_protocol_RockerCalibrationStateNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(RockerCalibrationStateNtfy.class, Builder.class);
        }

        @Override // autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfyOrBuilder
        public int getRightStickStatus() {
            return this.rightStickStatus_;
        }

        @Override // autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfyOrBuilder
        public int getLeftStickStatus() {
            return this.leftStickStatus_;
        }

        @Override // autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfyOrBuilder
        public int getRightThumbWheelStatus() {
            return this.rightThumbWheelStatus_;
        }

        @Override // autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfyOrBuilder
        public int getLeftThumbWheelStatus() {
            return this.leftThumbWheelStatus_;
        }

        @Override // autel.protocol.RemoteControlMessage.RockerCalibrationStateNtfyOrBuilder
        public int getMidValibFlag() {
            return this.midValibFlag_;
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
            int i = this.rightStickStatus_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.leftStickStatus_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            int i3 = this.rightThumbWheelStatus_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(3, i3);
            }
            int i4 = this.leftThumbWheelStatus_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(4, i4);
            }
            int i5 = this.midValibFlag_;
            if (i5 != 0) {
                codedOutputStream.writeUInt32(5, i5);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            int i2 = this.rightStickStatus_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.leftStickStatus_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i3) + iComputeUInt32Size;
            }
            int i4 = this.rightThumbWheelStatus_;
            if (i4 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(3, i4) + iComputeUInt32Size;
            }
            int i5 = this.leftThumbWheelStatus_;
            if (i5 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(4, i5) + iComputeUInt32Size;
            }
            int i6 = this.midValibFlag_;
            if (i6 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(5, i6) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RockerCalibrationStateNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RockerCalibrationStateNtfy rockerCalibrationStateNtfy = (RockerCalibrationStateNtfy) obj;
            return getRightStickStatus() == rockerCalibrationStateNtfy.getRightStickStatus() && getLeftStickStatus() == rockerCalibrationStateNtfy.getLeftStickStatus() && getRightThumbWheelStatus() == rockerCalibrationStateNtfy.getRightThumbWheelStatus() && getLeftThumbWheelStatus() == rockerCalibrationStateNtfy.getLeftThumbWheelStatus() && getMidValibFlag() == rockerCalibrationStateNtfy.getMidValibFlag() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rockerCalibrationStateNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getMidValibFlag() + ((((getLeftThumbWheelStatus() + ((((getRightThumbWheelStatus() + ((((getLeftStickStatus() + ((((getRightStickStatus() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9093newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9092toBuilder() {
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
        public Builder m9089newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RockerCalibrationStateNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RockerCalibrationStateNtfy m9095getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RemoteControlMessage$RockerCalibrationStateNtfyOrBuilder.class */
    public interface RockerCalibrationStateNtfyOrBuilder extends MessageOrBuilder {
        int getRightStickStatus();

        int getLeftStickStatus();

        int getRightThumbWheelStatus();

        int getLeftThumbWheelStatus();

        int getMidValibFlag();
    }

    private RemoteControlMessage() {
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
        internal_static_autel_protocol_RCHardwareStateNtfy_descriptor = descriptor2;
        internal_static_autel_protocol_RCHardwareStateNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"LeftHorizontalValue", "LeftVerticalValue", "RightHorizontalValue", "RightVerticalValue", "WheelValue1", "WheelValue2", "FlightMode", "ButtonType", "CombinedButtonType"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_RCHardwareButtonInfoNtfy_descriptor = descriptor3;
        internal_static_autel_protocol_RCHardwareButtonInfoNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"ButtonType", "ClickType", "ThumbWheelValue", "TimeStamp"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_RCStateNtfy_descriptor = descriptor4;
        internal_static_autel_protocol_RCStateNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"RcSignalQuality", "DspSignalQuality", "RemainPowerPercent", "CalibrationState", "BatteryTemperature", "ChargingVoltage", "IsDroneNestMode"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_RockerCalibrationStateNtfy_descriptor = descriptor5;
        internal_static_autel_protocol_RockerCalibrationStateNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"RightStickStatus", "LeftStickStatus", "RightThumbWheelStatus", "LeftThumbWheelStatus", "MidValibFlag"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_autel_protocol_RCBandInfoTypeNtfy_descriptor = descriptor6;
        internal_static_autel_protocol_RCBandInfoTypeNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"BandMode", "BandWidth", "District", "DisableSetBandMode", "RCType", "ModemMode", "FccMode"});
        RemoteControlDefine.getDescriptor();
    }
}
