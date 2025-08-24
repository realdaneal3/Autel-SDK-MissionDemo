package autel.protocol;

import autel.protocol.BatteryDefine;
import com.autel.base.proguard.i;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.flight.bean.DroneSystemStateLFNtfyBean;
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

/* loaded from: expose-release.aar:classes.jar:autel/protocol/BatteryMessage.class */
public final class BatteryMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_BatteryWarningNotify_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_BatteryWarningNotify_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_BatteryRawReportNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_BatteryRawReportNtfy_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0014BatteryMessage.proto\u0012\u000eautel.protocol\u001a\u0013BatteryDefine.proto\"ð\u0002\n\u0014BatteryWarningNotify\u0012\u0015\n\risVoltageHigh\u0018\u0001 \u0001(\b\u0012\u0014\n\fisVoltageLow\u0018\u0002 \u0001(\b\u0012\u001a\n\u0012isMeasuringFailure\u0018\u0003 \u0001(\b\u0012\u001d\n\u0015isLowVoltageProtected\u0018\u0004 \u0001(\b\u0012\u001f\n\u0017isShortCircuitProtected\u0018\u0005 \u0001(\b\u0012\u001b\n\u0013isVoltageDifference\u0018\u0006 \u0001(\b\u0012\u0016\n\u000eisShortCircuit\u0018\u0007 \u0001(\b\u0012\u0014\n\fisOverloaded\u0018\b \u0001(\b\u0012G\n\u0012temperatureWarning\u0018\t \u0001(\u000e2+.autel.protocol.BATTERY_TEMPERATURE_WARNING\u0012;\n\fpowerWarning\u0018\n \u0001(\u000e2%.autel.protocol.BATTERY_POWER_WARNING\"ð\u0001\n\u0014BatteryRawReportNtfy\u0012\u0013\n\u000bsafe_status\u0018\u0001 \u0001(\r\u0012\u000f\n\u0007voltage\u0018\u0002 \u0001(\r\u0012\u000f\n\u0007current\u0018\u0003 \u0001(\u0005\u0012\u0012\n\nremain_cap\u0018\u0004 \u0001(\r\u0012\u0010\n\bfull_cap\u0018\u0005 \u0001(\r\u0012\u0012\n\ndesign_cap\u0018\u0006 \u0001(\r\u0012\u0013\n\u000btemperature\u0018\u0007 \u0001(\u0005\u0012\u0013\n\u000bremain_time\u0018\b \u0001(\r\u0012\u000b\n\u0003sop\u0018\t \u0001(\u0005\u0012\f\n\u0004rsoc\u0018\n \u0001(\r\u0012\u0010\n\bmaxerror\u0018\u000b \u0001(\r\u0012\u0010\n\bcell_num\u0018\f \u0001(\rb\u0006proto3"}, new Descriptors.FileDescriptor[]{BatteryDefine.getDescriptor()});

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/BatteryMessage$BatteryRawReportNtfy.class */
    public static final class BatteryRawReportNtfy extends GeneratedMessageV3 implements BatteryRawReportNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int SAFE_STATUS_FIELD_NUMBER = 1;
        public static final int VOLTAGE_FIELD_NUMBER = 2;
        public static final int CURRENT_FIELD_NUMBER = 3;
        public static final int REMAIN_CAP_FIELD_NUMBER = 4;
        public static final int FULL_CAP_FIELD_NUMBER = 5;
        public static final int DESIGN_CAP_FIELD_NUMBER = 6;
        public static final int TEMPERATURE_FIELD_NUMBER = 7;
        public static final int REMAIN_TIME_FIELD_NUMBER = 8;
        public static final int SOP_FIELD_NUMBER = 9;
        public static final int RSOC_FIELD_NUMBER = 10;
        public static final int MAXERROR_FIELD_NUMBER = 11;
        public static final int CELL_NUM_FIELD_NUMBER = 12;
        private static final BatteryRawReportNtfy DEFAULT_INSTANCE = new BatteryRawReportNtfy();
        private static final Parser<BatteryRawReportNtfy> PARSER = new AbstractParser<BatteryRawReportNtfy>() { // from class: autel.protocol.BatteryMessage.BatteryRawReportNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public BatteryRawReportNtfy m928parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new BatteryRawReportNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int safeStatus_;
        private int voltage_;
        private int current_;
        private int remainCap_;
        private int fullCap_;
        private int designCap_;
        private int temperature_;
        private int remainTime_;
        private int sop_;
        private int rsoc_;
        private int maxerror_;
        private int cellNum_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/BatteryMessage$BatteryRawReportNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BatteryRawReportNtfyOrBuilder {
            private int safeStatus_;
            private int voltage_;
            private int current_;
            private int remainCap_;
            private int fullCap_;
            private int designCap_;
            private int temperature_;
            private int remainTime_;
            private int sop_;
            private int rsoc_;
            private int maxerror_;
            private int cellNum_;

            public static final Descriptors.Descriptor getDescriptor() {
                return BatteryMessage.internal_static_autel_protocol_BatteryRawReportNtfy_descriptor;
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
                return BatteryMessage.internal_static_autel_protocol_BatteryRawReportNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(BatteryRawReportNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m961clear() {
                super.clear();
                this.safeStatus_ = 0;
                this.voltage_ = 0;
                this.current_ = 0;
                this.remainCap_ = 0;
                this.fullCap_ = 0;
                this.designCap_ = 0;
                this.temperature_ = 0;
                this.remainTime_ = 0;
                this.sop_ = 0;
                this.rsoc_ = 0;
                this.maxerror_ = 0;
                this.cellNum_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return BatteryMessage.internal_static_autel_protocol_BatteryRawReportNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BatteryRawReportNtfy m963getDefaultInstanceForType() {
                return BatteryRawReportNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BatteryRawReportNtfy m960build() throws UninitializedMessageException {
                BatteryRawReportNtfy batteryRawReportNtfyM959buildPartial = m959buildPartial();
                if (batteryRawReportNtfyM959buildPartial.isInitialized()) {
                    return batteryRawReportNtfyM959buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(batteryRawReportNtfyM959buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BatteryRawReportNtfy m959buildPartial() {
                BatteryRawReportNtfy batteryRawReportNtfy = new BatteryRawReportNtfy(this);
                batteryRawReportNtfy.safeStatus_ = this.safeStatus_;
                batteryRawReportNtfy.voltage_ = this.voltage_;
                batteryRawReportNtfy.current_ = this.current_;
                batteryRawReportNtfy.remainCap_ = this.remainCap_;
                batteryRawReportNtfy.fullCap_ = this.fullCap_;
                batteryRawReportNtfy.designCap_ = this.designCap_;
                batteryRawReportNtfy.temperature_ = this.temperature_;
                batteryRawReportNtfy.remainTime_ = this.remainTime_;
                batteryRawReportNtfy.sop_ = this.sop_;
                batteryRawReportNtfy.rsoc_ = this.rsoc_;
                batteryRawReportNtfy.maxerror_ = this.maxerror_;
                batteryRawReportNtfy.cellNum_ = this.cellNum_;
                onBuilt();
                return batteryRawReportNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m966clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m950setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m949clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m948clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m947setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m946addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m955mergeFrom(Message message) {
                if (message instanceof BatteryRawReportNtfy) {
                    return mergeFrom((BatteryRawReportNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(BatteryRawReportNtfy batteryRawReportNtfy) {
                if (batteryRawReportNtfy == BatteryRawReportNtfy.getDefaultInstance()) {
                    return this;
                }
                if (batteryRawReportNtfy.getSafeStatus() != 0) {
                    setSafeStatus(batteryRawReportNtfy.getSafeStatus());
                }
                if (batteryRawReportNtfy.getVoltage() != 0) {
                    setVoltage(batteryRawReportNtfy.getVoltage());
                }
                if (batteryRawReportNtfy.getCurrent() != 0) {
                    setCurrent(batteryRawReportNtfy.getCurrent());
                }
                if (batteryRawReportNtfy.getRemainCap() != 0) {
                    setRemainCap(batteryRawReportNtfy.getRemainCap());
                }
                if (batteryRawReportNtfy.getFullCap() != 0) {
                    setFullCap(batteryRawReportNtfy.getFullCap());
                }
                if (batteryRawReportNtfy.getDesignCap() != 0) {
                    setDesignCap(batteryRawReportNtfy.getDesignCap());
                }
                if (batteryRawReportNtfy.getTemperature() != 0) {
                    setTemperature(batteryRawReportNtfy.getTemperature());
                }
                if (batteryRawReportNtfy.getRemainTime() != 0) {
                    setRemainTime(batteryRawReportNtfy.getRemainTime());
                }
                if (batteryRawReportNtfy.getSop() != 0) {
                    setSop(batteryRawReportNtfy.getSop());
                }
                if (batteryRawReportNtfy.getRsoc() != 0) {
                    setRsoc(batteryRawReportNtfy.getRsoc());
                }
                if (batteryRawReportNtfy.getMaxerror() != 0) {
                    setMaxerror(batteryRawReportNtfy.getMaxerror());
                }
                if (batteryRawReportNtfy.getCellNum() != 0) {
                    setCellNum(batteryRawReportNtfy.getCellNum());
                }
                m944mergeUnknownFields(((GeneratedMessageV3) batteryRawReportNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m964mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                BatteryRawReportNtfy batteryRawReportNtfy = null;
                try {
                    try {
                        batteryRawReportNtfy = (BatteryRawReportNtfy) BatteryRawReportNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw batteryRawReportNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((BatteryRawReportNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getSafeStatus() {
                return this.safeStatus_;
            }

            public Builder setSafeStatus(int i) {
                this.safeStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearSafeStatus() {
                this.safeStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getVoltage() {
                return this.voltage_;
            }

            public Builder setVoltage(int i) {
                this.voltage_ = i;
                onChanged();
                return this;
            }

            public Builder clearVoltage() {
                this.voltage_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getCurrent() {
                return this.current_;
            }

            public Builder setCurrent(int i) {
                this.current_ = i;
                onChanged();
                return this;
            }

            public Builder clearCurrent() {
                this.current_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getRemainCap() {
                return this.remainCap_;
            }

            public Builder setRemainCap(int i) {
                this.remainCap_ = i;
                onChanged();
                return this;
            }

            public Builder clearRemainCap() {
                this.remainCap_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getFullCap() {
                return this.fullCap_;
            }

            public Builder setFullCap(int i) {
                this.fullCap_ = i;
                onChanged();
                return this;
            }

            public Builder clearFullCap() {
                this.fullCap_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getDesignCap() {
                return this.designCap_;
            }

            public Builder setDesignCap(int i) {
                this.designCap_ = i;
                onChanged();
                return this;
            }

            public Builder clearDesignCap() {
                this.designCap_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getTemperature() {
                return this.temperature_;
            }

            public Builder setTemperature(int i) {
                this.temperature_ = i;
                onChanged();
                return this;
            }

            public Builder clearTemperature() {
                this.temperature_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getRemainTime() {
                return this.remainTime_;
            }

            public Builder setRemainTime(int i) {
                this.remainTime_ = i;
                onChanged();
                return this;
            }

            public Builder clearRemainTime() {
                this.remainTime_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getSop() {
                return this.sop_;
            }

            public Builder setSop(int i) {
                this.sop_ = i;
                onChanged();
                return this;
            }

            public Builder clearSop() {
                this.sop_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getRsoc() {
                return this.rsoc_;
            }

            public Builder setRsoc(int i) {
                this.rsoc_ = i;
                onChanged();
                return this;
            }

            public Builder clearRsoc() {
                this.rsoc_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getMaxerror() {
                return this.maxerror_;
            }

            public Builder setMaxerror(int i) {
                this.maxerror_ = i;
                onChanged();
                return this;
            }

            public Builder clearMaxerror() {
                this.maxerror_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
            public int getCellNum() {
                return this.cellNum_;
            }

            public Builder setCellNum(int i) {
                this.cellNum_ = i;
                onChanged();
                return this;
            }

            public Builder clearCellNum() {
                this.cellNum_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m945setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m944mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private BatteryRawReportNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private BatteryRawReportNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private BatteryRawReportNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                        switch (tag) {
                            case 0:
                                break;
                            case 8:
                                this.safeStatus_ = codedInputStream.readUInt32();
                                continue;
                            case 16:
                                this.voltage_ = codedInputStream.readUInt32();
                                continue;
                            case 24:
                                this.current_ = codedInputStream.readInt32();
                                continue;
                            case 32:
                                this.remainCap_ = codedInputStream.readUInt32();
                                continue;
                            case 40:
                                this.fullCap_ = codedInputStream.readUInt32();
                                continue;
                            case 48:
                                this.designCap_ = codedInputStream.readUInt32();
                                continue;
                            case INERTIAL_CARRIER_VALUE:
                                this.temperature_ = codedInputStream.readInt32();
                                continue;
                            case 64:
                                this.remainTime_ = codedInputStream.readUInt32();
                                continue;
                            case 72:
                                this.sop_ = codedInputStream.readInt32();
                                continue;
                            case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                this.rsoc_ = codedInputStream.readUInt32();
                                continue;
                            case 88:
                                this.maxerror_ = codedInputStream.readUInt32();
                                continue;
                            case 96:
                                this.cellNum_ = codedInputStream.readUInt32();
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
            return BatteryMessage.internal_static_autel_protocol_BatteryRawReportNtfy_descriptor;
        }

        public static BatteryRawReportNtfy parseFrom(ByteBuffer byteBuffer) {
            return (BatteryRawReportNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static BatteryRawReportNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (BatteryRawReportNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static BatteryRawReportNtfy parseFrom(ByteString byteString) {
            return (BatteryRawReportNtfy) PARSER.parseFrom(byteString);
        }

        public static BatteryRawReportNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (BatteryRawReportNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static BatteryRawReportNtfy parseFrom(byte[] bArr) {
            return (BatteryRawReportNtfy) PARSER.parseFrom(bArr);
        }

        public static BatteryRawReportNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (BatteryRawReportNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static BatteryRawReportNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static BatteryRawReportNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BatteryRawReportNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static BatteryRawReportNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BatteryRawReportNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static BatteryRawReportNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m924toBuilder();
        }

        public static Builder newBuilder(BatteryRawReportNtfy batteryRawReportNtfy) {
            return DEFAULT_INSTANCE.m924toBuilder().mergeFrom(batteryRawReportNtfy);
        }

        public static BatteryRawReportNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<BatteryRawReportNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new BatteryRawReportNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return BatteryMessage.internal_static_autel_protocol_BatteryRawReportNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(BatteryRawReportNtfy.class, Builder.class);
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getSafeStatus() {
            return this.safeStatus_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getVoltage() {
            return this.voltage_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getCurrent() {
            return this.current_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getRemainCap() {
            return this.remainCap_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getFullCap() {
            return this.fullCap_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getDesignCap() {
            return this.designCap_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getTemperature() {
            return this.temperature_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getRemainTime() {
            return this.remainTime_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getSop() {
            return this.sop_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getRsoc() {
            return this.rsoc_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getMaxerror() {
            return this.maxerror_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryRawReportNtfyOrBuilder
        public int getCellNum() {
            return this.cellNum_;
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
            int i = this.safeStatus_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.voltage_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            int i3 = this.current_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            int i4 = this.remainCap_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(4, i4);
            }
            int i5 = this.fullCap_;
            if (i5 != 0) {
                codedOutputStream.writeUInt32(5, i5);
            }
            int i6 = this.designCap_;
            if (i6 != 0) {
                codedOutputStream.writeUInt32(6, i6);
            }
            int i7 = this.temperature_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(7, i7);
            }
            int i8 = this.remainTime_;
            if (i8 != 0) {
                codedOutputStream.writeUInt32(8, i8);
            }
            int i9 = this.sop_;
            if (i9 != 0) {
                codedOutputStream.writeInt32(9, i9);
            }
            int i10 = this.rsoc_;
            if (i10 != 0) {
                codedOutputStream.writeUInt32(10, i10);
            }
            int i11 = this.maxerror_;
            if (i11 != 0) {
                codedOutputStream.writeUInt32(11, i11);
            }
            int i12 = this.cellNum_;
            if (i12 != 0) {
                codedOutputStream.writeUInt32(12, i12);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            int i2 = this.safeStatus_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            int i3 = this.voltage_;
            if (i3 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i3) + iComputeUInt32Size;
            }
            int i4 = this.current_;
            if (i4 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeUInt32Size;
            }
            int i5 = this.remainCap_;
            if (i5 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(4, i5) + iComputeUInt32Size;
            }
            int i6 = this.fullCap_;
            if (i6 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(5, i6) + iComputeUInt32Size;
            }
            int i7 = this.designCap_;
            if (i7 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(6, i7) + iComputeUInt32Size;
            }
            int i8 = this.temperature_;
            if (i8 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeInt32Size(7, i8) + iComputeUInt32Size;
            }
            int i9 = this.remainTime_;
            if (i9 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(8, i9) + iComputeUInt32Size;
            }
            int i10 = this.sop_;
            if (i10 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeInt32Size(9, i10) + iComputeUInt32Size;
            }
            int i11 = this.rsoc_;
            if (i11 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(10, i11) + iComputeUInt32Size;
            }
            int i12 = this.maxerror_;
            if (i12 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(11, i12) + iComputeUInt32Size;
            }
            int i13 = this.cellNum_;
            if (i13 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(12, i13) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BatteryRawReportNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            BatteryRawReportNtfy batteryRawReportNtfy = (BatteryRawReportNtfy) obj;
            return getSafeStatus() == batteryRawReportNtfy.getSafeStatus() && getVoltage() == batteryRawReportNtfy.getVoltage() && getCurrent() == batteryRawReportNtfy.getCurrent() && getRemainCap() == batteryRawReportNtfy.getRemainCap() && getFullCap() == batteryRawReportNtfy.getFullCap() && getDesignCap() == batteryRawReportNtfy.getDesignCap() && getTemperature() == batteryRawReportNtfy.getTemperature() && getRemainTime() == batteryRawReportNtfy.getRemainTime() && getSop() == batteryRawReportNtfy.getSop() && getRsoc() == batteryRawReportNtfy.getRsoc() && getMaxerror() == batteryRawReportNtfy.getMaxerror() && getCellNum() == batteryRawReportNtfy.getCellNum() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) batteryRawReportNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getCellNum() + ((((getMaxerror() + ((((getRsoc() + ((((getSop() + ((((getRemainTime() + ((((getTemperature() + ((((getDesignCap() + ((((getFullCap() + ((((getRemainCap() + ((((getCurrent() + ((((getVoltage() + ((((getSafeStatus() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m925newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m924toBuilder() {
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
        public Builder m921newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<BatteryRawReportNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BatteryRawReportNtfy m927getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/BatteryMessage$BatteryRawReportNtfyOrBuilder.class */
    public interface BatteryRawReportNtfyOrBuilder extends MessageOrBuilder {
        int getSafeStatus();

        int getVoltage();

        int getCurrent();

        int getRemainCap();

        int getFullCap();

        int getDesignCap();

        int getTemperature();

        int getRemainTime();

        int getSop();

        int getRsoc();

        int getMaxerror();

        int getCellNum();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/BatteryMessage$BatteryWarningNotify.class */
    public static final class BatteryWarningNotify extends GeneratedMessageV3 implements BatteryWarningNotifyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int ISVOLTAGEHIGH_FIELD_NUMBER = 1;
        public static final int ISVOLTAGELOW_FIELD_NUMBER = 2;
        public static final int ISMEASURINGFAILURE_FIELD_NUMBER = 3;
        public static final int ISLOWVOLTAGEPROTECTED_FIELD_NUMBER = 4;
        public static final int ISSHORTCIRCUITPROTECTED_FIELD_NUMBER = 5;
        public static final int ISVOLTAGEDIFFERENCE_FIELD_NUMBER = 6;
        public static final int ISSHORTCIRCUIT_FIELD_NUMBER = 7;
        public static final int ISOVERLOADED_FIELD_NUMBER = 8;
        public static final int TEMPERATUREWARNING_FIELD_NUMBER = 9;
        public static final int POWERWARNING_FIELD_NUMBER = 10;
        private static final BatteryWarningNotify DEFAULT_INSTANCE = new BatteryWarningNotify();
        private static final Parser<BatteryWarningNotify> PARSER = new AbstractParser<BatteryWarningNotify>() { // from class: autel.protocol.BatteryMessage.BatteryWarningNotify.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public BatteryWarningNotify m975parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new BatteryWarningNotify(codedInputStream, extensionRegistryLite);
            }
        };
        private boolean isVoltageHigh_;
        private boolean isVoltageLow_;
        private boolean isMeasuringFailure_;
        private boolean isLowVoltageProtected_;
        private boolean isShortCircuitProtected_;
        private boolean isVoltageDifference_;
        private boolean isShortCircuit_;
        private boolean isOverloaded_;
        private int temperatureWarning_;
        private int powerWarning_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/BatteryMessage$BatteryWarningNotify$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BatteryWarningNotifyOrBuilder {
            private boolean isVoltageHigh_;
            private boolean isVoltageLow_;
            private boolean isMeasuringFailure_;
            private boolean isLowVoltageProtected_;
            private boolean isShortCircuitProtected_;
            private boolean isVoltageDifference_;
            private boolean isShortCircuit_;
            private boolean isOverloaded_;
            private int temperatureWarning_;
            private int powerWarning_;

            public static final Descriptors.Descriptor getDescriptor() {
                return BatteryMessage.internal_static_autel_protocol_BatteryWarningNotify_descriptor;
            }

            private Builder() {
                this.temperatureWarning_ = 0;
                this.powerWarning_ = 0;
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.temperatureWarning_ = 0;
                this.powerWarning_ = 0;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return BatteryMessage.internal_static_autel_protocol_BatteryWarningNotify_fieldAccessorTable.ensureFieldAccessorsInitialized(BatteryWarningNotify.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1008clear() {
                super.clear();
                this.isVoltageHigh_ = false;
                this.isVoltageLow_ = false;
                this.isMeasuringFailure_ = false;
                this.isLowVoltageProtected_ = false;
                this.isShortCircuitProtected_ = false;
                this.isVoltageDifference_ = false;
                this.isShortCircuit_ = false;
                this.isOverloaded_ = false;
                this.temperatureWarning_ = 0;
                this.powerWarning_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return BatteryMessage.internal_static_autel_protocol_BatteryWarningNotify_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BatteryWarningNotify m1010getDefaultInstanceForType() {
                return BatteryWarningNotify.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BatteryWarningNotify m1007build() throws UninitializedMessageException {
                BatteryWarningNotify batteryWarningNotifyM1006buildPartial = m1006buildPartial();
                if (batteryWarningNotifyM1006buildPartial.isInitialized()) {
                    return batteryWarningNotifyM1006buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(batteryWarningNotifyM1006buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public BatteryWarningNotify m1006buildPartial() {
                BatteryWarningNotify batteryWarningNotify = new BatteryWarningNotify(this);
                batteryWarningNotify.isVoltageHigh_ = this.isVoltageHigh_;
                batteryWarningNotify.isVoltageLow_ = this.isVoltageLow_;
                batteryWarningNotify.isMeasuringFailure_ = this.isMeasuringFailure_;
                batteryWarningNotify.isLowVoltageProtected_ = this.isLowVoltageProtected_;
                batteryWarningNotify.isShortCircuitProtected_ = this.isShortCircuitProtected_;
                batteryWarningNotify.isVoltageDifference_ = this.isVoltageDifference_;
                batteryWarningNotify.isShortCircuit_ = this.isShortCircuit_;
                batteryWarningNotify.isOverloaded_ = this.isOverloaded_;
                batteryWarningNotify.temperatureWarning_ = this.temperatureWarning_;
                batteryWarningNotify.powerWarning_ = this.powerWarning_;
                onBuilt();
                return batteryWarningNotify;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1013clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m997setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m996clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m995clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m994setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m993addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1002mergeFrom(Message message) {
                if (message instanceof BatteryWarningNotify) {
                    return mergeFrom((BatteryWarningNotify) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(BatteryWarningNotify batteryWarningNotify) {
                if (batteryWarningNotify == BatteryWarningNotify.getDefaultInstance()) {
                    return this;
                }
                if (batteryWarningNotify.getIsVoltageHigh()) {
                    setIsVoltageHigh(batteryWarningNotify.getIsVoltageHigh());
                }
                if (batteryWarningNotify.getIsVoltageLow()) {
                    setIsVoltageLow(batteryWarningNotify.getIsVoltageLow());
                }
                if (batteryWarningNotify.getIsMeasuringFailure()) {
                    setIsMeasuringFailure(batteryWarningNotify.getIsMeasuringFailure());
                }
                if (batteryWarningNotify.getIsLowVoltageProtected()) {
                    setIsLowVoltageProtected(batteryWarningNotify.getIsLowVoltageProtected());
                }
                if (batteryWarningNotify.getIsShortCircuitProtected()) {
                    setIsShortCircuitProtected(batteryWarningNotify.getIsShortCircuitProtected());
                }
                if (batteryWarningNotify.getIsVoltageDifference()) {
                    setIsVoltageDifference(batteryWarningNotify.getIsVoltageDifference());
                }
                if (batteryWarningNotify.getIsShortCircuit()) {
                    setIsShortCircuit(batteryWarningNotify.getIsShortCircuit());
                }
                if (batteryWarningNotify.getIsOverloaded()) {
                    setIsOverloaded(batteryWarningNotify.getIsOverloaded());
                }
                if (batteryWarningNotify.temperatureWarning_ != 0) {
                    setTemperatureWarningValue(batteryWarningNotify.getTemperatureWarningValue());
                }
                if (batteryWarningNotify.powerWarning_ != 0) {
                    setPowerWarningValue(batteryWarningNotify.getPowerWarningValue());
                }
                m991mergeUnknownFields(((GeneratedMessageV3) batteryWarningNotify).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m1011mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                BatteryWarningNotify batteryWarningNotify = null;
                try {
                    try {
                        batteryWarningNotify = (BatteryWarningNotify) BatteryWarningNotify.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw batteryWarningNotify.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((BatteryWarningNotify) null);
                    }
                }
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public boolean getIsVoltageHigh() {
                return this.isVoltageHigh_;
            }

            public Builder setIsVoltageHigh(boolean z) {
                this.isVoltageHigh_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsVoltageHigh() {
                this.isVoltageHigh_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public boolean getIsVoltageLow() {
                return this.isVoltageLow_;
            }

            public Builder setIsVoltageLow(boolean z) {
                this.isVoltageLow_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsVoltageLow() {
                this.isVoltageLow_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public boolean getIsMeasuringFailure() {
                return this.isMeasuringFailure_;
            }

            public Builder setIsMeasuringFailure(boolean z) {
                this.isMeasuringFailure_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsMeasuringFailure() {
                this.isMeasuringFailure_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public boolean getIsLowVoltageProtected() {
                return this.isLowVoltageProtected_;
            }

            public Builder setIsLowVoltageProtected(boolean z) {
                this.isLowVoltageProtected_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsLowVoltageProtected() {
                this.isLowVoltageProtected_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public boolean getIsShortCircuitProtected() {
                return this.isShortCircuitProtected_;
            }

            public Builder setIsShortCircuitProtected(boolean z) {
                this.isShortCircuitProtected_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsShortCircuitProtected() {
                this.isShortCircuitProtected_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public boolean getIsVoltageDifference() {
                return this.isVoltageDifference_;
            }

            public Builder setIsVoltageDifference(boolean z) {
                this.isVoltageDifference_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsVoltageDifference() {
                this.isVoltageDifference_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public boolean getIsShortCircuit() {
                return this.isShortCircuit_;
            }

            public Builder setIsShortCircuit(boolean z) {
                this.isShortCircuit_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsShortCircuit() {
                this.isShortCircuit_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public boolean getIsOverloaded() {
                return this.isOverloaded_;
            }

            public Builder setIsOverloaded(boolean z) {
                this.isOverloaded_ = z;
                onChanged();
                return this;
            }

            public Builder clearIsOverloaded() {
                this.isOverloaded_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public int getTemperatureWarningValue() {
                return this.temperatureWarning_;
            }

            public Builder setTemperatureWarningValue(int i) {
                this.temperatureWarning_ = i;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public BatteryDefine.BATTERY_TEMPERATURE_WARNING getTemperatureWarning() {
                BatteryDefine.BATTERY_TEMPERATURE_WARNING battery_temperature_warningValueOf = BatteryDefine.BATTERY_TEMPERATURE_WARNING.valueOf(this.temperatureWarning_);
                BatteryDefine.BATTERY_TEMPERATURE_WARNING battery_temperature_warning = battery_temperature_warningValueOf;
                if (battery_temperature_warningValueOf == null) {
                    battery_temperature_warning = BatteryDefine.BATTERY_TEMPERATURE_WARNING.UNRECOGNIZED;
                }
                return battery_temperature_warning;
            }

            public Builder setTemperatureWarning(BatteryDefine.BATTERY_TEMPERATURE_WARNING battery_temperature_warning) {
                battery_temperature_warning.getClass();
                this.temperatureWarning_ = battery_temperature_warning.getNumber();
                onChanged();
                return this;
            }

            public Builder clearTemperatureWarning() {
                this.temperatureWarning_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public int getPowerWarningValue() {
                return this.powerWarning_;
            }

            public Builder setPowerWarningValue(int i) {
                this.powerWarning_ = i;
                onChanged();
                return this;
            }

            @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
            public BatteryDefine.BATTERY_POWER_WARNING getPowerWarning() {
                BatteryDefine.BATTERY_POWER_WARNING battery_power_warningValueOf = BatteryDefine.BATTERY_POWER_WARNING.valueOf(this.powerWarning_);
                BatteryDefine.BATTERY_POWER_WARNING battery_power_warning = battery_power_warningValueOf;
                if (battery_power_warningValueOf == null) {
                    battery_power_warning = BatteryDefine.BATTERY_POWER_WARNING.UNRECOGNIZED;
                }
                return battery_power_warning;
            }

            public Builder setPowerWarning(BatteryDefine.BATTERY_POWER_WARNING battery_power_warning) {
                battery_power_warning.getClass();
                this.powerWarning_ = battery_power_warning.getNumber();
                onChanged();
                return this;
            }

            public Builder clearPowerWarning() {
                this.powerWarning_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m992setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m991mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private BatteryWarningNotify(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private BatteryWarningNotify() {
            this.memoizedIsInitialized = (byte) -1;
            this.temperatureWarning_ = 0;
            this.powerWarning_ = 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private BatteryWarningNotify(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.isVoltageHigh_ = codedInputStream.readBool();
                                    continue;
                                case 16:
                                    this.isVoltageLow_ = codedInputStream.readBool();
                                    continue;
                                case 24:
                                    this.isMeasuringFailure_ = codedInputStream.readBool();
                                    continue;
                                case 32:
                                    this.isLowVoltageProtected_ = codedInputStream.readBool();
                                    continue;
                                case 40:
                                    this.isShortCircuitProtected_ = codedInputStream.readBool();
                                    continue;
                                case 48:
                                    this.isVoltageDifference_ = codedInputStream.readBool();
                                    continue;
                                case INERTIAL_CARRIER_VALUE:
                                    this.isShortCircuit_ = codedInputStream.readBool();
                                    continue;
                                case 64:
                                    this.isOverloaded_ = codedInputStream.readBool();
                                    continue;
                                case 72:
                                    this.temperatureWarning_ = codedInputStream.readEnum();
                                    continue;
                                case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                    this.powerWarning_ = codedInputStream.readEnum();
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
            return BatteryMessage.internal_static_autel_protocol_BatteryWarningNotify_descriptor;
        }

        public static BatteryWarningNotify parseFrom(ByteBuffer byteBuffer) {
            return (BatteryWarningNotify) PARSER.parseFrom(byteBuffer);
        }

        public static BatteryWarningNotify parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (BatteryWarningNotify) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static BatteryWarningNotify parseFrom(ByteString byteString) {
            return (BatteryWarningNotify) PARSER.parseFrom(byteString);
        }

        public static BatteryWarningNotify parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (BatteryWarningNotify) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static BatteryWarningNotify parseFrom(byte[] bArr) {
            return (BatteryWarningNotify) PARSER.parseFrom(bArr);
        }

        public static BatteryWarningNotify parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (BatteryWarningNotify) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static BatteryWarningNotify parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static BatteryWarningNotify parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BatteryWarningNotify parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static BatteryWarningNotify parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BatteryWarningNotify parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static BatteryWarningNotify parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m971toBuilder();
        }

        public static Builder newBuilder(BatteryWarningNotify batteryWarningNotify) {
            return DEFAULT_INSTANCE.m971toBuilder().mergeFrom(batteryWarningNotify);
        }

        public static BatteryWarningNotify getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<BatteryWarningNotify> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new BatteryWarningNotify();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return BatteryMessage.internal_static_autel_protocol_BatteryWarningNotify_fieldAccessorTable.ensureFieldAccessorsInitialized(BatteryWarningNotify.class, Builder.class);
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public boolean getIsVoltageHigh() {
            return this.isVoltageHigh_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public boolean getIsVoltageLow() {
            return this.isVoltageLow_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public boolean getIsMeasuringFailure() {
            return this.isMeasuringFailure_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public boolean getIsLowVoltageProtected() {
            return this.isLowVoltageProtected_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public boolean getIsShortCircuitProtected() {
            return this.isShortCircuitProtected_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public boolean getIsVoltageDifference() {
            return this.isVoltageDifference_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public boolean getIsShortCircuit() {
            return this.isShortCircuit_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public boolean getIsOverloaded() {
            return this.isOverloaded_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public int getTemperatureWarningValue() {
            return this.temperatureWarning_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public BatteryDefine.BATTERY_TEMPERATURE_WARNING getTemperatureWarning() {
            BatteryDefine.BATTERY_TEMPERATURE_WARNING battery_temperature_warningValueOf = BatteryDefine.BATTERY_TEMPERATURE_WARNING.valueOf(this.temperatureWarning_);
            BatteryDefine.BATTERY_TEMPERATURE_WARNING battery_temperature_warning = battery_temperature_warningValueOf;
            if (battery_temperature_warningValueOf == null) {
                battery_temperature_warning = BatteryDefine.BATTERY_TEMPERATURE_WARNING.UNRECOGNIZED;
            }
            return battery_temperature_warning;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public int getPowerWarningValue() {
            return this.powerWarning_;
        }

        @Override // autel.protocol.BatteryMessage.BatteryWarningNotifyOrBuilder
        public BatteryDefine.BATTERY_POWER_WARNING getPowerWarning() {
            BatteryDefine.BATTERY_POWER_WARNING battery_power_warningValueOf = BatteryDefine.BATTERY_POWER_WARNING.valueOf(this.powerWarning_);
            BatteryDefine.BATTERY_POWER_WARNING battery_power_warning = battery_power_warningValueOf;
            if (battery_power_warningValueOf == null) {
                battery_power_warning = BatteryDefine.BATTERY_POWER_WARNING.UNRECOGNIZED;
            }
            return battery_power_warning;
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
            boolean z = this.isVoltageHigh_;
            if (z) {
                codedOutputStream.writeBool(1, z);
            }
            boolean z2 = this.isVoltageLow_;
            if (z2) {
                codedOutputStream.writeBool(2, z2);
            }
            boolean z3 = this.isMeasuringFailure_;
            if (z3) {
                codedOutputStream.writeBool(3, z3);
            }
            boolean z4 = this.isLowVoltageProtected_;
            if (z4) {
                codedOutputStream.writeBool(4, z4);
            }
            boolean z5 = this.isShortCircuitProtected_;
            if (z5) {
                codedOutputStream.writeBool(5, z5);
            }
            boolean z6 = this.isVoltageDifference_;
            if (z6) {
                codedOutputStream.writeBool(6, z6);
            }
            boolean z7 = this.isShortCircuit_;
            if (z7) {
                codedOutputStream.writeBool(7, z7);
            }
            boolean z8 = this.isOverloaded_;
            if (z8) {
                codedOutputStream.writeBool(8, z8);
            }
            if (this.temperatureWarning_ != BatteryDefine.BATTERY_TEMPERATURE_WARNING.BATTERY_TEMPERATURE_WARNING_NORMAL.getNumber()) {
                codedOutputStream.writeEnum(9, this.temperatureWarning_);
            }
            if (this.powerWarning_ != BatteryDefine.BATTERY_POWER_WARNING.BATTERY_POWER_WARNING_NONE.getNumber()) {
                codedOutputStream.writeEnum(10, this.powerWarning_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = 0;
            boolean z = this.isVoltageHigh_;
            if (z) {
                iComputeEnumSize = CodedOutputStream.computeBoolSize(1, z) + 0;
            }
            boolean z2 = this.isVoltageLow_;
            if (z2) {
                iComputeEnumSize = CodedOutputStream.computeBoolSize(2, z2) + iComputeEnumSize;
            }
            boolean z3 = this.isMeasuringFailure_;
            if (z3) {
                iComputeEnumSize = CodedOutputStream.computeBoolSize(3, z3) + iComputeEnumSize;
            }
            boolean z4 = this.isLowVoltageProtected_;
            if (z4) {
                iComputeEnumSize = CodedOutputStream.computeBoolSize(4, z4) + iComputeEnumSize;
            }
            boolean z5 = this.isShortCircuitProtected_;
            if (z5) {
                iComputeEnumSize = CodedOutputStream.computeBoolSize(5, z5) + iComputeEnumSize;
            }
            boolean z6 = this.isVoltageDifference_;
            if (z6) {
                iComputeEnumSize = CodedOutputStream.computeBoolSize(6, z6) + iComputeEnumSize;
            }
            boolean z7 = this.isShortCircuit_;
            if (z7) {
                iComputeEnumSize = CodedOutputStream.computeBoolSize(7, z7) + iComputeEnumSize;
            }
            boolean z8 = this.isOverloaded_;
            if (z8) {
                iComputeEnumSize = CodedOutputStream.computeBoolSize(8, z8) + iComputeEnumSize;
            }
            if (this.temperatureWarning_ != BatteryDefine.BATTERY_TEMPERATURE_WARNING.BATTERY_TEMPERATURE_WARNING_NORMAL.getNumber()) {
                iComputeEnumSize = CodedOutputStream.computeEnumSize(9, this.temperatureWarning_) + iComputeEnumSize;
            }
            if (this.powerWarning_ != BatteryDefine.BATTERY_POWER_WARNING.BATTERY_POWER_WARNING_NONE.getNumber()) {
                iComputeEnumSize = CodedOutputStream.computeEnumSize(10, this.powerWarning_) + iComputeEnumSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeEnumSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BatteryWarningNotify)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            BatteryWarningNotify batteryWarningNotify = (BatteryWarningNotify) obj;
            return getIsVoltageHigh() == batteryWarningNotify.getIsVoltageHigh() && getIsVoltageLow() == batteryWarningNotify.getIsVoltageLow() && getIsMeasuringFailure() == batteryWarningNotify.getIsMeasuringFailure() && getIsLowVoltageProtected() == batteryWarningNotify.getIsLowVoltageProtected() && getIsShortCircuitProtected() == batteryWarningNotify.getIsShortCircuitProtected() && getIsVoltageDifference() == batteryWarningNotify.getIsVoltageDifference() && getIsShortCircuit() == batteryWarningNotify.getIsShortCircuit() && getIsOverloaded() == batteryWarningNotify.getIsOverloaded() && this.temperatureWarning_ == batteryWarningNotify.temperatureWarning_ && this.powerWarning_ == batteryWarningNotify.powerWarning_ && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) batteryWarningNotify).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((i.a((((Internal.hashBoolean(getIsOverloaded()) + ((((Internal.hashBoolean(getIsShortCircuit()) + ((((Internal.hashBoolean(getIsVoltageDifference()) + ((((Internal.hashBoolean(getIsShortCircuitProtected()) + ((((Internal.hashBoolean(getIsLowVoltageProtected()) + ((((Internal.hashBoolean(getIsMeasuringFailure()) + ((((Internal.hashBoolean(getIsVoltageLow()) + ((((Internal.hashBoolean(getIsVoltageHigh()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53, this.temperatureWarning_, 37, 10, 53) + this.powerWarning_) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m972newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m971toBuilder() {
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
        public Builder m968newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<BatteryWarningNotify> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BatteryWarningNotify m974getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/BatteryMessage$BatteryWarningNotifyOrBuilder.class */
    public interface BatteryWarningNotifyOrBuilder extends MessageOrBuilder {
        boolean getIsVoltageHigh();

        boolean getIsVoltageLow();

        boolean getIsMeasuringFailure();

        boolean getIsLowVoltageProtected();

        boolean getIsShortCircuitProtected();

        boolean getIsVoltageDifference();

        boolean getIsShortCircuit();

        boolean getIsOverloaded();

        int getTemperatureWarningValue();

        BatteryDefine.BATTERY_TEMPERATURE_WARNING getTemperatureWarning();

        int getPowerWarningValue();

        BatteryDefine.BATTERY_POWER_WARNING getPowerWarning();
    }

    private BatteryMessage() {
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
        internal_static_autel_protocol_BatteryWarningNotify_descriptor = descriptor2;
        internal_static_autel_protocol_BatteryWarningNotify_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"IsVoltageHigh", "IsVoltageLow", "IsMeasuringFailure", "IsLowVoltageProtected", "IsShortCircuitProtected", "IsVoltageDifference", "IsShortCircuit", "IsOverloaded", "TemperatureWarning", "PowerWarning"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_BatteryRawReportNtfy_descriptor = descriptor3;
        internal_static_autel_protocol_BatteryRawReportNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"SafeStatus", "Voltage", "Current", "RemainCap", "FullCap", "DesignCap", "Temperature", "RemainTime", "Sop", "Rsoc", "Maxerror", "CellNum"});
        BatteryDefine.getDescriptor();
    }
}
