package autel.protocol;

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

/* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage.class */
public final class RtkMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_RtkCommand_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RtkCommand_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RtkWorkModeCommand_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RtkWorkModeCommand_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_NestRtkStatusNotify_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_NestRtkStatusNotify_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RtkRtcmData_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RtkRtcmData_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RtkReportInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RtkReportInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RtkGpggaInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RtkGpggaInfo_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0010RtkMessage.proto\u0012\u000eautel.protocol\u001a\u0010NestDefine.proto\"\u001f\n\nRtkCommand\u0012\u0011\n\trtkSwitch\u0018\u0001 \u0001(\b\"]\n\u0012RtkWorkModeCommand\u0012\u0010\n\bworkMode\u0018\u0001 \u0001(\r\u0012\u0010\n\blatitude\u0018\u0002 \u0001(\u0001\u0012\u0011\n\tlongitude\u0018\u0003 \u0001(\u0001\u0012\u0010\n\baltitude\u0018\u0004 \u0001(\u0001\"ì\u0001\n\u0013NestRtkStatusNotify\u0012\u0011\n\tfixStatus\u0018\u0001 \u0001(\r\u0012\u0010\n\blatitude\u0018\u0002 \u0001(\u0001\u0012\u0011\n\tlongitude\u0018\u0003 \u0001(\u0001\u0012\u0010\n\baltitude\u0018\u0004 \u0001(\u0001\u0012\u0013\n\u000bsetLatitude\u0018\u0005 \u0001(\u0001\u0012\u0014\n\fsetLongitude\u0018\u0006 \u0001(\u0001\u0012\u0013\n\u000bsetAltitude\u0018\u0007 \u0001(\u0001\u0012\u0010\n\bworkMode\u0018\b \u0001(\r\u0012\u0013\n\u000brtcmIsValid\u0018\t \u0001(\b\u0012\u0012\n\nrtcmSwitch\u0018\n \u0001(\b\u0012\u0010\n\brtkDebug\u0018\u000b \u0001(\b\"~\n\u000bRtkRtcmData\u0012\u0012\n\nrtcmSource\u0018\u0001 \u0001(\u0005\u0012\u0019\n\u0011rtcmPackageSerial\u0018\u0002 \u0001(\u0005\u0012\u0016\n\u000ertcmPackageCnt\u0018\u0003 \u0001(\u0005\u0012\u0016\n\u000ertcmPackageIdx\u0018\u0004 \u0001(\u0005\u0012\u0010\n\brtcmData\u0018\u0005 \u0001(\f\"ë\u0002\n\rRtkReportInfo\u0012\u0010\n\bsolState\u0018\u0001 \u0001(\u0005\u0012\u000f\n\u0007posType\u0018\u0002 \u0001(\u0005\u0012\u000b\n\u0003lat\u0018\u0003 \u0001(\u0001\u0012\u000b\n\u0003lon\u0018\u0004 \u0001(\u0001\u0012\u000b\n\u0003hgt\u0018\u0005 \u0001(\u0001\u0012\u0010\n\blatSigma\u0018\u0006 \u0001(\u0002\u0012\u0010\n\blonSigma\u0018\u0007 \u0001(\u0002\u0012\u0010\n\bhgtSigma\u0018\b \u0001(\u0002\u0012\r\n\u0005svCnt\u0018\t \u0001(\u0005\u0012\u000f\n\u0007solnSVs\u0018\n \u0001(\u0005\u0012\u000e\n\u0006gpsCnt\u0018\u000b \u0001(\u0005\u0012\u0011\n\tbeidouCnt\u0018\f \u0001(\u0005\u0012\u0012\n\nglonassCnt\u0018\r \u0001(\u0005\u0012\u0012\n\ngalileoCnt\u0018\u000e \u0001(\u0005\u0012\r\n\u0005inPos\u0018\u000f \u0001(\u0005\u0012\u000f\n\u0007rtkUsed\u0018\u0010 \u0001(\u0005\u0012\u000e\n\u0006fixSta\u0018\u0011 \u0001(\u0005\u0012\u0014\n\flocationType\u0018\u0012 \u0001(\u0005\u0012\u0012\n\nsignalType\u0018\u0013 \u0001(\u0005\u0012\u0015\n\rcoordinateSys\u0018\u0014 \u0001(\u0005\"S\n\fRtkGpggaInfo\u0012\u0017\n\u000fgpggaPackageCnt\u0018\u0001 \u0001(\u0005\u0012\u0017\n\u000fgpggaPackageIdx\u0018\u0002 \u0001(\u0005\u0012\u0011\n\tgpggaData\u0018\u0003 \u0001(\fb\u0006proto3"}, new Descriptors.FileDescriptor[]{NestDefine.getDescriptor()});

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$NestRtkStatusNotify.class */
    public static final class NestRtkStatusNotify extends GeneratedMessageV3 implements NestRtkStatusNotifyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int FIXSTATUS_FIELD_NUMBER = 1;
        public static final int LATITUDE_FIELD_NUMBER = 2;
        public static final int LONGITUDE_FIELD_NUMBER = 3;
        public static final int ALTITUDE_FIELD_NUMBER = 4;
        public static final int SETLATITUDE_FIELD_NUMBER = 5;
        public static final int SETLONGITUDE_FIELD_NUMBER = 6;
        public static final int SETALTITUDE_FIELD_NUMBER = 7;
        public static final int WORKMODE_FIELD_NUMBER = 8;
        public static final int RTCMISVALID_FIELD_NUMBER = 9;
        public static final int RTCMSWITCH_FIELD_NUMBER = 10;
        public static final int RTKDEBUG_FIELD_NUMBER = 11;
        private static final NestRtkStatusNotify DEFAULT_INSTANCE = new NestRtkStatusNotify();
        private static final Parser<NestRtkStatusNotify> PARSER = new AbstractParser<NestRtkStatusNotify>() { // from class: autel.protocol.RtkMessage.NestRtkStatusNotify.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public NestRtkStatusNotify m9239parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new NestRtkStatusNotify(codedInputStream, extensionRegistryLite);
            }
        };
        private int fixStatus_;
        private double latitude_;
        private double longitude_;
        private double altitude_;
        private double setLatitude_;
        private double setLongitude_;
        private double setAltitude_;
        private int workMode_;
        private boolean rtcmIsValid_;
        private boolean rtcmSwitch_;
        private boolean rtkDebug_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$NestRtkStatusNotify$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements NestRtkStatusNotifyOrBuilder {
            private int fixStatus_;
            private double latitude_;
            private double longitude_;
            private double altitude_;
            private double setLatitude_;
            private double setLongitude_;
            private double setAltitude_;
            private int workMode_;
            private boolean rtcmIsValid_;
            private boolean rtcmSwitch_;
            private boolean rtkDebug_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RtkMessage.internal_static_autel_protocol_NestRtkStatusNotify_descriptor;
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
                return RtkMessage.internal_static_autel_protocol_NestRtkStatusNotify_fieldAccessorTable.ensureFieldAccessorsInitialized(NestRtkStatusNotify.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9272clear() {
                super.clear();
                this.fixStatus_ = 0;
                this.latitude_ = 0.0d;
                this.longitude_ = 0.0d;
                this.altitude_ = 0.0d;
                this.setLatitude_ = 0.0d;
                this.setLongitude_ = 0.0d;
                this.setAltitude_ = 0.0d;
                this.workMode_ = 0;
                this.rtcmIsValid_ = false;
                this.rtcmSwitch_ = false;
                this.rtkDebug_ = false;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RtkMessage.internal_static_autel_protocol_NestRtkStatusNotify_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NestRtkStatusNotify m9274getDefaultInstanceForType() {
                return NestRtkStatusNotify.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NestRtkStatusNotify m9271build() throws UninitializedMessageException {
                NestRtkStatusNotify nestRtkStatusNotifyM9270buildPartial = m9270buildPartial();
                if (nestRtkStatusNotifyM9270buildPartial.isInitialized()) {
                    return nestRtkStatusNotifyM9270buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(nestRtkStatusNotifyM9270buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NestRtkStatusNotify m9270buildPartial() {
                NestRtkStatusNotify nestRtkStatusNotify = new NestRtkStatusNotify(this);
                nestRtkStatusNotify.fixStatus_ = this.fixStatus_;
                nestRtkStatusNotify.latitude_ = this.latitude_;
                nestRtkStatusNotify.longitude_ = this.longitude_;
                nestRtkStatusNotify.altitude_ = this.altitude_;
                nestRtkStatusNotify.setLatitude_ = this.setLatitude_;
                nestRtkStatusNotify.setLongitude_ = this.setLongitude_;
                nestRtkStatusNotify.setAltitude_ = this.setAltitude_;
                nestRtkStatusNotify.workMode_ = this.workMode_;
                nestRtkStatusNotify.rtcmIsValid_ = this.rtcmIsValid_;
                nestRtkStatusNotify.rtcmSwitch_ = this.rtcmSwitch_;
                nestRtkStatusNotify.rtkDebug_ = this.rtkDebug_;
                onBuilt();
                return nestRtkStatusNotify;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9277clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9261setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9260clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9259clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9258setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9257addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9266mergeFrom(Message message) {
                if (message instanceof NestRtkStatusNotify) {
                    return mergeFrom((NestRtkStatusNotify) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(NestRtkStatusNotify nestRtkStatusNotify) {
                if (nestRtkStatusNotify == NestRtkStatusNotify.getDefaultInstance()) {
                    return this;
                }
                if (nestRtkStatusNotify.getFixStatus() != 0) {
                    setFixStatus(nestRtkStatusNotify.getFixStatus());
                }
                if (nestRtkStatusNotify.getLatitude() != 0.0d) {
                    setLatitude(nestRtkStatusNotify.getLatitude());
                }
                if (nestRtkStatusNotify.getLongitude() != 0.0d) {
                    setLongitude(nestRtkStatusNotify.getLongitude());
                }
                if (nestRtkStatusNotify.getAltitude() != 0.0d) {
                    setAltitude(nestRtkStatusNotify.getAltitude());
                }
                if (nestRtkStatusNotify.getSetLatitude() != 0.0d) {
                    setSetLatitude(nestRtkStatusNotify.getSetLatitude());
                }
                if (nestRtkStatusNotify.getSetLongitude() != 0.0d) {
                    setSetLongitude(nestRtkStatusNotify.getSetLongitude());
                }
                if (nestRtkStatusNotify.getSetAltitude() != 0.0d) {
                    setSetAltitude(nestRtkStatusNotify.getSetAltitude());
                }
                if (nestRtkStatusNotify.getWorkMode() != 0) {
                    setWorkMode(nestRtkStatusNotify.getWorkMode());
                }
                if (nestRtkStatusNotify.getRtcmIsValid()) {
                    setRtcmIsValid(nestRtkStatusNotify.getRtcmIsValid());
                }
                if (nestRtkStatusNotify.getRtcmSwitch()) {
                    setRtcmSwitch(nestRtkStatusNotify.getRtcmSwitch());
                }
                if (nestRtkStatusNotify.getRtkDebug()) {
                    setRtkDebug(nestRtkStatusNotify.getRtkDebug());
                }
                m9255mergeUnknownFields(((GeneratedMessageV3) nestRtkStatusNotify).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9275mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                NestRtkStatusNotify nestRtkStatusNotify = null;
                try {
                    try {
                        nestRtkStatusNotify = (NestRtkStatusNotify) NestRtkStatusNotify.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw nestRtkStatusNotify.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((NestRtkStatusNotify) null);
                    }
                }
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public int getFixStatus() {
                return this.fixStatus_;
            }

            public Builder setFixStatus(int i) {
                this.fixStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearFixStatus() {
                this.fixStatus_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public double getLatitude() {
                return this.latitude_;
            }

            public Builder setLatitude(double d) {
                this.latitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearLatitude() {
                this.latitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public double getLongitude() {
                return this.longitude_;
            }

            public Builder setLongitude(double d) {
                this.longitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearLongitude() {
                this.longitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public double getAltitude() {
                return this.altitude_;
            }

            public Builder setAltitude(double d) {
                this.altitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearAltitude() {
                this.altitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public double getSetLatitude() {
                return this.setLatitude_;
            }

            public Builder setSetLatitude(double d) {
                this.setLatitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearSetLatitude() {
                this.setLatitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public double getSetLongitude() {
                return this.setLongitude_;
            }

            public Builder setSetLongitude(double d) {
                this.setLongitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearSetLongitude() {
                this.setLongitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public double getSetAltitude() {
                return this.setAltitude_;
            }

            public Builder setSetAltitude(double d) {
                this.setAltitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearSetAltitude() {
                this.setAltitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public int getWorkMode() {
                return this.workMode_;
            }

            public Builder setWorkMode(int i) {
                this.workMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearWorkMode() {
                this.workMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public boolean getRtcmIsValid() {
                return this.rtcmIsValid_;
            }

            public Builder setRtcmIsValid(boolean z) {
                this.rtcmIsValid_ = z;
                onChanged();
                return this;
            }

            public Builder clearRtcmIsValid() {
                this.rtcmIsValid_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public boolean getRtcmSwitch() {
                return this.rtcmSwitch_;
            }

            public Builder setRtcmSwitch(boolean z) {
                this.rtcmSwitch_ = z;
                onChanged();
                return this;
            }

            public Builder clearRtcmSwitch() {
                this.rtcmSwitch_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
            public boolean getRtkDebug() {
                return this.rtkDebug_;
            }

            public Builder setRtkDebug(boolean z) {
                this.rtkDebug_ = z;
                onChanged();
                return this;
            }

            public Builder clearRtkDebug() {
                this.rtkDebug_ = false;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9256setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9255mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private NestRtkStatusNotify(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private NestRtkStatusNotify() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private NestRtkStatusNotify(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.fixStatus_ = codedInputStream.readUInt32();
                                    continue;
                                case 17:
                                    this.latitude_ = codedInputStream.readDouble();
                                    continue;
                                case 25:
                                    this.longitude_ = codedInputStream.readDouble();
                                    continue;
                                case 33:
                                    this.altitude_ = codedInputStream.readDouble();
                                    continue;
                                case DRONE_FLIGHT_MODE_SHOTVIDEO_TRACKING_VALUE:
                                    this.setLatitude_ = codedInputStream.readDouble();
                                    continue;
                                case 49:
                                    this.setLongitude_ = codedInputStream.readDouble();
                                    continue;
                                case 57:
                                    this.setAltitude_ = codedInputStream.readDouble();
                                    continue;
                                case 64:
                                    this.workMode_ = codedInputStream.readUInt32();
                                    continue;
                                case 72:
                                    this.rtcmIsValid_ = codedInputStream.readBool();
                                    continue;
                                case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                    this.rtcmSwitch_ = codedInputStream.readBool();
                                    continue;
                                case 88:
                                    this.rtkDebug_ = codedInputStream.readBool();
                                    continue;
                                default:
                                    if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                        break;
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
            return RtkMessage.internal_static_autel_protocol_NestRtkStatusNotify_descriptor;
        }

        public static NestRtkStatusNotify parseFrom(ByteBuffer byteBuffer) {
            return (NestRtkStatusNotify) PARSER.parseFrom(byteBuffer);
        }

        public static NestRtkStatusNotify parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (NestRtkStatusNotify) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static NestRtkStatusNotify parseFrom(ByteString byteString) {
            return (NestRtkStatusNotify) PARSER.parseFrom(byteString);
        }

        public static NestRtkStatusNotify parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (NestRtkStatusNotify) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static NestRtkStatusNotify parseFrom(byte[] bArr) {
            return (NestRtkStatusNotify) PARSER.parseFrom(bArr);
        }

        public static NestRtkStatusNotify parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (NestRtkStatusNotify) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static NestRtkStatusNotify parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static NestRtkStatusNotify parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NestRtkStatusNotify parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static NestRtkStatusNotify parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NestRtkStatusNotify parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static NestRtkStatusNotify parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9235toBuilder();
        }

        public static Builder newBuilder(NestRtkStatusNotify nestRtkStatusNotify) {
            return DEFAULT_INSTANCE.m9235toBuilder().mergeFrom(nestRtkStatusNotify);
        }

        public static NestRtkStatusNotify getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<NestRtkStatusNotify> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new NestRtkStatusNotify();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RtkMessage.internal_static_autel_protocol_NestRtkStatusNotify_fieldAccessorTable.ensureFieldAccessorsInitialized(NestRtkStatusNotify.class, Builder.class);
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public int getFixStatus() {
            return this.fixStatus_;
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public double getLatitude() {
            return this.latitude_;
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public double getLongitude() {
            return this.longitude_;
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public double getAltitude() {
            return this.altitude_;
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public double getSetLatitude() {
            return this.setLatitude_;
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public double getSetLongitude() {
            return this.setLongitude_;
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public double getSetAltitude() {
            return this.setAltitude_;
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public int getWorkMode() {
            return this.workMode_;
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public boolean getRtcmIsValid() {
            return this.rtcmIsValid_;
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public boolean getRtcmSwitch() {
            return this.rtcmSwitch_;
        }

        @Override // autel.protocol.RtkMessage.NestRtkStatusNotifyOrBuilder
        public boolean getRtkDebug() {
            return this.rtkDebug_;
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
            int i = this.fixStatus_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            if (Double.doubleToRawLongBits(this.latitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(2, this.latitude_);
            }
            if (Double.doubleToRawLongBits(this.longitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(3, this.longitude_);
            }
            if (Double.doubleToRawLongBits(this.altitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(4, this.altitude_);
            }
            if (Double.doubleToRawLongBits(this.setLatitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(5, this.setLatitude_);
            }
            if (Double.doubleToRawLongBits(this.setLongitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(6, this.setLongitude_);
            }
            if (Double.doubleToRawLongBits(this.setAltitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(7, this.setAltitude_);
            }
            int i2 = this.workMode_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(8, i2);
            }
            boolean z = this.rtcmIsValid_;
            if (z) {
                codedOutputStream.writeBool(9, z);
            }
            boolean z2 = this.rtcmSwitch_;
            if (z2) {
                codedOutputStream.writeBool(10, z2);
            }
            boolean z3 = this.rtkDebug_;
            if (z3) {
                codedOutputStream.writeBool(11, z3);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBoolSize = 0;
            int i2 = this.fixStatus_;
            if (i2 != 0) {
                iComputeBoolSize = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            if (Double.doubleToRawLongBits(this.latitude_) != serialVersionUID) {
                iComputeBoolSize = CodedOutputStream.computeDoubleSize(2, this.latitude_) + iComputeBoolSize;
            }
            if (Double.doubleToRawLongBits(this.longitude_) != serialVersionUID) {
                iComputeBoolSize = CodedOutputStream.computeDoubleSize(3, this.longitude_) + iComputeBoolSize;
            }
            if (Double.doubleToRawLongBits(this.altitude_) != serialVersionUID) {
                iComputeBoolSize = CodedOutputStream.computeDoubleSize(4, this.altitude_) + iComputeBoolSize;
            }
            if (Double.doubleToRawLongBits(this.setLatitude_) != serialVersionUID) {
                iComputeBoolSize = CodedOutputStream.computeDoubleSize(5, this.setLatitude_) + iComputeBoolSize;
            }
            if (Double.doubleToRawLongBits(this.setLongitude_) != serialVersionUID) {
                iComputeBoolSize = CodedOutputStream.computeDoubleSize(6, this.setLongitude_) + iComputeBoolSize;
            }
            if (Double.doubleToRawLongBits(this.setAltitude_) != serialVersionUID) {
                iComputeBoolSize = CodedOutputStream.computeDoubleSize(7, this.setAltitude_) + iComputeBoolSize;
            }
            int i3 = this.workMode_;
            if (i3 != 0) {
                iComputeBoolSize = CodedOutputStream.computeUInt32Size(8, i3) + iComputeBoolSize;
            }
            boolean z = this.rtcmIsValid_;
            if (z) {
                iComputeBoolSize = CodedOutputStream.computeBoolSize(9, z) + iComputeBoolSize;
            }
            boolean z2 = this.rtcmSwitch_;
            if (z2) {
                iComputeBoolSize = CodedOutputStream.computeBoolSize(10, z2) + iComputeBoolSize;
            }
            boolean z3 = this.rtkDebug_;
            if (z3) {
                iComputeBoolSize = CodedOutputStream.computeBoolSize(11, z3) + iComputeBoolSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeBoolSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NestRtkStatusNotify)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            NestRtkStatusNotify nestRtkStatusNotify = (NestRtkStatusNotify) obj;
            return getFixStatus() == nestRtkStatusNotify.getFixStatus() && Double.doubleToLongBits(getLatitude()) == Double.doubleToLongBits(nestRtkStatusNotify.getLatitude()) && Double.doubleToLongBits(getLongitude()) == Double.doubleToLongBits(nestRtkStatusNotify.getLongitude()) && Double.doubleToLongBits(getAltitude()) == Double.doubleToLongBits(nestRtkStatusNotify.getAltitude()) && Double.doubleToLongBits(getSetLatitude()) == Double.doubleToLongBits(nestRtkStatusNotify.getSetLatitude()) && Double.doubleToLongBits(getSetLongitude()) == Double.doubleToLongBits(nestRtkStatusNotify.getSetLongitude()) && Double.doubleToLongBits(getSetAltitude()) == Double.doubleToLongBits(nestRtkStatusNotify.getSetAltitude()) && getWorkMode() == nestRtkStatusNotify.getWorkMode() && getRtcmIsValid() == nestRtkStatusNotify.getRtcmIsValid() && getRtcmSwitch() == nestRtkStatusNotify.getRtcmSwitch() && getRtkDebug() == nestRtkStatusNotify.getRtkDebug() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) nestRtkStatusNotify).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashBoolean(getRtkDebug()) + ((((Internal.hashBoolean(getRtcmSwitch()) + ((((Internal.hashBoolean(getRtcmIsValid()) + ((((getWorkMode() + ((((Internal.hashLong(Double.doubleToLongBits(getSetAltitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getSetLongitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getSetLatitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getAltitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getLongitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getLatitude())) + ((((getFixStatus() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9236newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9235toBuilder() {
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
        public Builder m9232newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<NestRtkStatusNotify> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NestRtkStatusNotify m9238getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$NestRtkStatusNotifyOrBuilder.class */
    public interface NestRtkStatusNotifyOrBuilder extends MessageOrBuilder {
        int getFixStatus();

        double getLatitude();

        double getLongitude();

        double getAltitude();

        double getSetLatitude();

        double getSetLongitude();

        double getSetAltitude();

        int getWorkMode();

        boolean getRtcmIsValid();

        boolean getRtcmSwitch();

        boolean getRtkDebug();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkCommand.class */
    public static final class RtkCommand extends GeneratedMessageV3 implements RtkCommandOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RTKSWITCH_FIELD_NUMBER = 1;
        private static final RtkCommand DEFAULT_INSTANCE = new RtkCommand();
        private static final Parser<RtkCommand> PARSER = new AbstractParser<RtkCommand>() { // from class: autel.protocol.RtkMessage.RtkCommand.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RtkCommand m9286parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RtkCommand(codedInputStream, extensionRegistryLite);
            }
        };
        private boolean rtkSwitch_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkCommand$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RtkCommandOrBuilder {
            private boolean rtkSwitch_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RtkMessage.internal_static_autel_protocol_RtkCommand_descriptor;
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
                return RtkMessage.internal_static_autel_protocol_RtkCommand_fieldAccessorTable.ensureFieldAccessorsInitialized(RtkCommand.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9319clear() {
                super.clear();
                this.rtkSwitch_ = false;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RtkMessage.internal_static_autel_protocol_RtkCommand_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkCommand m9321getDefaultInstanceForType() {
                return RtkCommand.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkCommand m9318build() throws UninitializedMessageException {
                RtkCommand rtkCommandM9317buildPartial = m9317buildPartial();
                if (rtkCommandM9317buildPartial.isInitialized()) {
                    return rtkCommandM9317buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rtkCommandM9317buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkCommand m9317buildPartial() {
                RtkCommand rtkCommand = new RtkCommand(this);
                rtkCommand.rtkSwitch_ = this.rtkSwitch_;
                onBuilt();
                return rtkCommand;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9324clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9308setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9307clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9306clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9305setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9304addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9313mergeFrom(Message message) {
                if (message instanceof RtkCommand) {
                    return mergeFrom((RtkCommand) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RtkCommand rtkCommand) {
                if (rtkCommand == RtkCommand.getDefaultInstance()) {
                    return this;
                }
                if (rtkCommand.getRtkSwitch()) {
                    setRtkSwitch(rtkCommand.getRtkSwitch());
                }
                m9302mergeUnknownFields(((GeneratedMessageV3) rtkCommand).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9322mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RtkCommand rtkCommand = null;
                try {
                    try {
                        rtkCommand = (RtkCommand) RtkCommand.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rtkCommand.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RtkCommand) null);
                    }
                }
            }

            @Override // autel.protocol.RtkMessage.RtkCommandOrBuilder
            public boolean getRtkSwitch() {
                return this.rtkSwitch_;
            }

            public Builder setRtkSwitch(boolean z) {
                this.rtkSwitch_ = z;
                onChanged();
                return this;
            }

            public Builder clearRtkSwitch() {
                this.rtkSwitch_ = false;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9303setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9302mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RtkCommand(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RtkCommand() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RtkCommand(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.rtkSwitch_ = codedInputStream.readBool();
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
            return RtkMessage.internal_static_autel_protocol_RtkCommand_descriptor;
        }

        public static RtkCommand parseFrom(ByteBuffer byteBuffer) {
            return (RtkCommand) PARSER.parseFrom(byteBuffer);
        }

        public static RtkCommand parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkCommand) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RtkCommand parseFrom(ByteString byteString) {
            return (RtkCommand) PARSER.parseFrom(byteString);
        }

        public static RtkCommand parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkCommand) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RtkCommand parseFrom(byte[] bArr) {
            return (RtkCommand) PARSER.parseFrom(bArr);
        }

        public static RtkCommand parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkCommand) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RtkCommand parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RtkCommand parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RtkCommand parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RtkCommand parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RtkCommand parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RtkCommand parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9282toBuilder();
        }

        public static Builder newBuilder(RtkCommand rtkCommand) {
            return DEFAULT_INSTANCE.m9282toBuilder().mergeFrom(rtkCommand);
        }

        public static RtkCommand getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RtkCommand> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RtkCommand();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RtkMessage.internal_static_autel_protocol_RtkCommand_fieldAccessorTable.ensureFieldAccessorsInitialized(RtkCommand.class, Builder.class);
        }

        @Override // autel.protocol.RtkMessage.RtkCommandOrBuilder
        public boolean getRtkSwitch() {
            return this.rtkSwitch_;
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
            boolean z = this.rtkSwitch_;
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
            boolean z = this.rtkSwitch_;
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
            if (!(obj instanceof RtkCommand)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RtkCommand rtkCommand = (RtkCommand) obj;
            return getRtkSwitch() == rtkCommand.getRtkSwitch() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rtkCommand).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashBoolean(getRtkSwitch()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9283newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9282toBuilder() {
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
        public Builder m9279newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RtkCommand> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RtkCommand m9285getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkCommandOrBuilder.class */
    public interface RtkCommandOrBuilder extends MessageOrBuilder {
        boolean getRtkSwitch();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkGpggaInfo.class */
    public static final class RtkGpggaInfo extends GeneratedMessageV3 implements RtkGpggaInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int GPGGAPACKAGECNT_FIELD_NUMBER = 1;
        public static final int GPGGAPACKAGEIDX_FIELD_NUMBER = 2;
        public static final int GPGGADATA_FIELD_NUMBER = 3;
        private static final RtkGpggaInfo DEFAULT_INSTANCE = new RtkGpggaInfo();
        private static final Parser<RtkGpggaInfo> PARSER = new AbstractParser<RtkGpggaInfo>() { // from class: autel.protocol.RtkMessage.RtkGpggaInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RtkGpggaInfo m9333parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RtkGpggaInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private int gpggaPackageCnt_;
        private int gpggaPackageIdx_;
        private ByteString gpggaData_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkGpggaInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RtkGpggaInfoOrBuilder {
            private int gpggaPackageCnt_;
            private int gpggaPackageIdx_;
            private ByteString gpggaData_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RtkMessage.internal_static_autel_protocol_RtkGpggaInfo_descriptor;
            }

            private Builder() {
                this.gpggaData_ = ByteString.EMPTY;
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.gpggaData_ = ByteString.EMPTY;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return RtkMessage.internal_static_autel_protocol_RtkGpggaInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(RtkGpggaInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9366clear() {
                super.clear();
                this.gpggaPackageCnt_ = 0;
                this.gpggaPackageIdx_ = 0;
                this.gpggaData_ = ByteString.EMPTY;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RtkMessage.internal_static_autel_protocol_RtkGpggaInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkGpggaInfo m9368getDefaultInstanceForType() {
                return RtkGpggaInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkGpggaInfo m9365build() throws UninitializedMessageException {
                RtkGpggaInfo rtkGpggaInfoM9364buildPartial = m9364buildPartial();
                if (rtkGpggaInfoM9364buildPartial.isInitialized()) {
                    return rtkGpggaInfoM9364buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rtkGpggaInfoM9364buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkGpggaInfo m9364buildPartial() {
                RtkGpggaInfo rtkGpggaInfo = new RtkGpggaInfo(this);
                rtkGpggaInfo.gpggaPackageCnt_ = this.gpggaPackageCnt_;
                rtkGpggaInfo.gpggaPackageIdx_ = this.gpggaPackageIdx_;
                rtkGpggaInfo.gpggaData_ = this.gpggaData_;
                onBuilt();
                return rtkGpggaInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9371clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9355setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9354clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9353clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9352setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9351addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9360mergeFrom(Message message) {
                if (message instanceof RtkGpggaInfo) {
                    return mergeFrom((RtkGpggaInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RtkGpggaInfo rtkGpggaInfo) {
                if (rtkGpggaInfo == RtkGpggaInfo.getDefaultInstance()) {
                    return this;
                }
                if (rtkGpggaInfo.getGpggaPackageCnt() != 0) {
                    setGpggaPackageCnt(rtkGpggaInfo.getGpggaPackageCnt());
                }
                if (rtkGpggaInfo.getGpggaPackageIdx() != 0) {
                    setGpggaPackageIdx(rtkGpggaInfo.getGpggaPackageIdx());
                }
                if (rtkGpggaInfo.getGpggaData() != ByteString.EMPTY) {
                    setGpggaData(rtkGpggaInfo.getGpggaData());
                }
                m9349mergeUnknownFields(((GeneratedMessageV3) rtkGpggaInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9369mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RtkGpggaInfo rtkGpggaInfo = null;
                try {
                    try {
                        rtkGpggaInfo = (RtkGpggaInfo) RtkGpggaInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rtkGpggaInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RtkGpggaInfo) null);
                    }
                }
            }

            @Override // autel.protocol.RtkMessage.RtkGpggaInfoOrBuilder
            public int getGpggaPackageCnt() {
                return this.gpggaPackageCnt_;
            }

            public Builder setGpggaPackageCnt(int i) {
                this.gpggaPackageCnt_ = i;
                onChanged();
                return this;
            }

            public Builder clearGpggaPackageCnt() {
                this.gpggaPackageCnt_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkGpggaInfoOrBuilder
            public int getGpggaPackageIdx() {
                return this.gpggaPackageIdx_;
            }

            public Builder setGpggaPackageIdx(int i) {
                this.gpggaPackageIdx_ = i;
                onChanged();
                return this;
            }

            public Builder clearGpggaPackageIdx() {
                this.gpggaPackageIdx_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkGpggaInfoOrBuilder
            public ByteString getGpggaData() {
                return this.gpggaData_;
            }

            public Builder setGpggaData(ByteString byteString) {
                byteString.getClass();
                this.gpggaData_ = byteString;
                onChanged();
                return this;
            }

            public Builder clearGpggaData() {
                this.gpggaData_ = RtkGpggaInfo.getDefaultInstance().getGpggaData();
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9350setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9349mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RtkGpggaInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RtkGpggaInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.gpggaData_ = ByteString.EMPTY;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RtkGpggaInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.gpggaPackageCnt_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.gpggaPackageIdx_ = codedInputStream.readInt32();
                                } else if (tag == 26) {
                                    this.gpggaData_ = codedInputStream.readBytes();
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
            return RtkMessage.internal_static_autel_protocol_RtkGpggaInfo_descriptor;
        }

        public static RtkGpggaInfo parseFrom(ByteBuffer byteBuffer) {
            return (RtkGpggaInfo) PARSER.parseFrom(byteBuffer);
        }

        public static RtkGpggaInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkGpggaInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RtkGpggaInfo parseFrom(ByteString byteString) {
            return (RtkGpggaInfo) PARSER.parseFrom(byteString);
        }

        public static RtkGpggaInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkGpggaInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RtkGpggaInfo parseFrom(byte[] bArr) {
            return (RtkGpggaInfo) PARSER.parseFrom(bArr);
        }

        public static RtkGpggaInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkGpggaInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RtkGpggaInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RtkGpggaInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RtkGpggaInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RtkGpggaInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RtkGpggaInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RtkGpggaInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9329toBuilder();
        }

        public static Builder newBuilder(RtkGpggaInfo rtkGpggaInfo) {
            return DEFAULT_INSTANCE.m9329toBuilder().mergeFrom(rtkGpggaInfo);
        }

        public static RtkGpggaInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RtkGpggaInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RtkGpggaInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RtkMessage.internal_static_autel_protocol_RtkGpggaInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(RtkGpggaInfo.class, Builder.class);
        }

        @Override // autel.protocol.RtkMessage.RtkGpggaInfoOrBuilder
        public int getGpggaPackageCnt() {
            return this.gpggaPackageCnt_;
        }

        @Override // autel.protocol.RtkMessage.RtkGpggaInfoOrBuilder
        public int getGpggaPackageIdx() {
            return this.gpggaPackageIdx_;
        }

        @Override // autel.protocol.RtkMessage.RtkGpggaInfoOrBuilder
        public ByteString getGpggaData() {
            return this.gpggaData_;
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
            int i = this.gpggaPackageCnt_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.gpggaPackageIdx_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            if (!this.gpggaData_.isEmpty()) {
                codedOutputStream.writeBytes(3, this.gpggaData_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = 0;
            int i2 = this.gpggaPackageCnt_;
            if (i2 != 0) {
                iComputeBytesSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.gpggaPackageIdx_;
            if (i3 != 0) {
                iComputeBytesSize = CodedOutputStream.computeInt32Size(2, i3) + iComputeBytesSize;
            }
            if (!this.gpggaData_.isEmpty()) {
                iComputeBytesSize = CodedOutputStream.computeBytesSize(3, this.gpggaData_) + iComputeBytesSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeBytesSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RtkGpggaInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RtkGpggaInfo rtkGpggaInfo = (RtkGpggaInfo) obj;
            return getGpggaPackageCnt() == rtkGpggaInfo.getGpggaPackageCnt() && getGpggaPackageIdx() == rtkGpggaInfo.getGpggaPackageIdx() && getGpggaData().equals(rtkGpggaInfo.getGpggaData()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rtkGpggaInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getGpggaData().hashCode() + ((((getGpggaPackageIdx() + ((((getGpggaPackageCnt() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9330newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9329toBuilder() {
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
        public Builder m9326newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RtkGpggaInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RtkGpggaInfo m9332getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkGpggaInfoOrBuilder.class */
    public interface RtkGpggaInfoOrBuilder extends MessageOrBuilder {
        int getGpggaPackageCnt();

        int getGpggaPackageIdx();

        ByteString getGpggaData();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkReportInfo.class */
    public static final class RtkReportInfo extends GeneratedMessageV3 implements RtkReportInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int SOLSTATE_FIELD_NUMBER = 1;
        public static final int POSTYPE_FIELD_NUMBER = 2;
        public static final int LAT_FIELD_NUMBER = 3;
        public static final int LON_FIELD_NUMBER = 4;
        public static final int HGT_FIELD_NUMBER = 5;
        public static final int LATSIGMA_FIELD_NUMBER = 6;
        public static final int LONSIGMA_FIELD_NUMBER = 7;
        public static final int HGTSIGMA_FIELD_NUMBER = 8;
        public static final int SVCNT_FIELD_NUMBER = 9;
        public static final int SOLNSVS_FIELD_NUMBER = 10;
        public static final int GPSCNT_FIELD_NUMBER = 11;
        public static final int BEIDOUCNT_FIELD_NUMBER = 12;
        public static final int GLONASSCNT_FIELD_NUMBER = 13;
        public static final int GALILEOCNT_FIELD_NUMBER = 14;
        public static final int INPOS_FIELD_NUMBER = 15;
        public static final int RTKUSED_FIELD_NUMBER = 16;
        public static final int FIXSTA_FIELD_NUMBER = 17;
        public static final int LOCATIONTYPE_FIELD_NUMBER = 18;
        public static final int SIGNALTYPE_FIELD_NUMBER = 19;
        public static final int COORDINATESYS_FIELD_NUMBER = 20;
        private static final RtkReportInfo DEFAULT_INSTANCE = new RtkReportInfo();
        private static final Parser<RtkReportInfo> PARSER = new AbstractParser<RtkReportInfo>() { // from class: autel.protocol.RtkMessage.RtkReportInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RtkReportInfo m9380parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RtkReportInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private int solState_;
        private int posType_;
        private double lat_;
        private double lon_;
        private double hgt_;
        private float latSigma_;
        private float lonSigma_;
        private float hgtSigma_;
        private int svCnt_;
        private int solnSVs_;
        private int gpsCnt_;
        private int beidouCnt_;
        private int glonassCnt_;
        private int galileoCnt_;
        private int inPos_;
        private int rtkUsed_;
        private int fixSta_;
        private int locationType_;
        private int signalType_;
        private int coordinateSys_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkReportInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RtkReportInfoOrBuilder {
            private int solState_;
            private int posType_;
            private double lat_;
            private double lon_;
            private double hgt_;
            private float latSigma_;
            private float lonSigma_;
            private float hgtSigma_;
            private int svCnt_;
            private int solnSVs_;
            private int gpsCnt_;
            private int beidouCnt_;
            private int glonassCnt_;
            private int galileoCnt_;
            private int inPos_;
            private int rtkUsed_;
            private int fixSta_;
            private int locationType_;
            private int signalType_;
            private int coordinateSys_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RtkMessage.internal_static_autel_protocol_RtkReportInfo_descriptor;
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
                return RtkMessage.internal_static_autel_protocol_RtkReportInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(RtkReportInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9413clear() {
                super.clear();
                this.solState_ = 0;
                this.posType_ = 0;
                this.lat_ = 0.0d;
                this.lon_ = 0.0d;
                this.hgt_ = 0.0d;
                this.latSigma_ = 0.0f;
                this.lonSigma_ = 0.0f;
                this.hgtSigma_ = 0.0f;
                this.svCnt_ = 0;
                this.solnSVs_ = 0;
                this.gpsCnt_ = 0;
                this.beidouCnt_ = 0;
                this.glonassCnt_ = 0;
                this.galileoCnt_ = 0;
                this.inPos_ = 0;
                this.rtkUsed_ = 0;
                this.fixSta_ = 0;
                this.locationType_ = 0;
                this.signalType_ = 0;
                this.coordinateSys_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RtkMessage.internal_static_autel_protocol_RtkReportInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkReportInfo m9415getDefaultInstanceForType() {
                return RtkReportInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkReportInfo m9412build() throws UninitializedMessageException {
                RtkReportInfo rtkReportInfoM9411buildPartial = m9411buildPartial();
                if (rtkReportInfoM9411buildPartial.isInitialized()) {
                    return rtkReportInfoM9411buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rtkReportInfoM9411buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkReportInfo m9411buildPartial() {
                RtkReportInfo rtkReportInfo = new RtkReportInfo(this);
                rtkReportInfo.solState_ = this.solState_;
                rtkReportInfo.posType_ = this.posType_;
                rtkReportInfo.lat_ = this.lat_;
                rtkReportInfo.lon_ = this.lon_;
                rtkReportInfo.hgt_ = this.hgt_;
                rtkReportInfo.latSigma_ = this.latSigma_;
                rtkReportInfo.lonSigma_ = this.lonSigma_;
                rtkReportInfo.hgtSigma_ = this.hgtSigma_;
                rtkReportInfo.svCnt_ = this.svCnt_;
                rtkReportInfo.solnSVs_ = this.solnSVs_;
                rtkReportInfo.gpsCnt_ = this.gpsCnt_;
                rtkReportInfo.beidouCnt_ = this.beidouCnt_;
                rtkReportInfo.glonassCnt_ = this.glonassCnt_;
                rtkReportInfo.galileoCnt_ = this.galileoCnt_;
                rtkReportInfo.inPos_ = this.inPos_;
                rtkReportInfo.rtkUsed_ = this.rtkUsed_;
                rtkReportInfo.fixSta_ = this.fixSta_;
                rtkReportInfo.locationType_ = this.locationType_;
                rtkReportInfo.signalType_ = this.signalType_;
                rtkReportInfo.coordinateSys_ = this.coordinateSys_;
                onBuilt();
                return rtkReportInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9418clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9402setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9401clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9400clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9399setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9398addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9407mergeFrom(Message message) {
                if (message instanceof RtkReportInfo) {
                    return mergeFrom((RtkReportInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RtkReportInfo rtkReportInfo) {
                if (rtkReportInfo == RtkReportInfo.getDefaultInstance()) {
                    return this;
                }
                if (rtkReportInfo.getSolState() != 0) {
                    setSolState(rtkReportInfo.getSolState());
                }
                if (rtkReportInfo.getPosType() != 0) {
                    setPosType(rtkReportInfo.getPosType());
                }
                if (rtkReportInfo.getLat() != 0.0d) {
                    setLat(rtkReportInfo.getLat());
                }
                if (rtkReportInfo.getLon() != 0.0d) {
                    setLon(rtkReportInfo.getLon());
                }
                if (rtkReportInfo.getHgt() != 0.0d) {
                    setHgt(rtkReportInfo.getHgt());
                }
                if (rtkReportInfo.getLatSigma() != 0.0f) {
                    setLatSigma(rtkReportInfo.getLatSigma());
                }
                if (rtkReportInfo.getLonSigma() != 0.0f) {
                    setLonSigma(rtkReportInfo.getLonSigma());
                }
                if (rtkReportInfo.getHgtSigma() != 0.0f) {
                    setHgtSigma(rtkReportInfo.getHgtSigma());
                }
                if (rtkReportInfo.getSvCnt() != 0) {
                    setSvCnt(rtkReportInfo.getSvCnt());
                }
                if (rtkReportInfo.getSolnSVs() != 0) {
                    setSolnSVs(rtkReportInfo.getSolnSVs());
                }
                if (rtkReportInfo.getGpsCnt() != 0) {
                    setGpsCnt(rtkReportInfo.getGpsCnt());
                }
                if (rtkReportInfo.getBeidouCnt() != 0) {
                    setBeidouCnt(rtkReportInfo.getBeidouCnt());
                }
                if (rtkReportInfo.getGlonassCnt() != 0) {
                    setGlonassCnt(rtkReportInfo.getGlonassCnt());
                }
                if (rtkReportInfo.getGalileoCnt() != 0) {
                    setGalileoCnt(rtkReportInfo.getGalileoCnt());
                }
                if (rtkReportInfo.getInPos() != 0) {
                    setInPos(rtkReportInfo.getInPos());
                }
                if (rtkReportInfo.getRtkUsed() != 0) {
                    setRtkUsed(rtkReportInfo.getRtkUsed());
                }
                if (rtkReportInfo.getFixSta() != 0) {
                    setFixSta(rtkReportInfo.getFixSta());
                }
                if (rtkReportInfo.getLocationType() != 0) {
                    setLocationType(rtkReportInfo.getLocationType());
                }
                if (rtkReportInfo.getSignalType() != 0) {
                    setSignalType(rtkReportInfo.getSignalType());
                }
                if (rtkReportInfo.getCoordinateSys() != 0) {
                    setCoordinateSys(rtkReportInfo.getCoordinateSys());
                }
                m9396mergeUnknownFields(((GeneratedMessageV3) rtkReportInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9416mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RtkReportInfo rtkReportInfo = null;
                try {
                    try {
                        rtkReportInfo = (RtkReportInfo) RtkReportInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rtkReportInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RtkReportInfo) null);
                    }
                }
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getSolState() {
                return this.solState_;
            }

            public Builder setSolState(int i) {
                this.solState_ = i;
                onChanged();
                return this;
            }

            public Builder clearSolState() {
                this.solState_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getPosType() {
                return this.posType_;
            }

            public Builder setPosType(int i) {
                this.posType_ = i;
                onChanged();
                return this;
            }

            public Builder clearPosType() {
                this.posType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public double getLat() {
                return this.lat_;
            }

            public Builder setLat(double d) {
                this.lat_ = d;
                onChanged();
                return this;
            }

            public Builder clearLat() {
                this.lat_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public double getLon() {
                return this.lon_;
            }

            public Builder setLon(double d) {
                this.lon_ = d;
                onChanged();
                return this;
            }

            public Builder clearLon() {
                this.lon_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public double getHgt() {
                return this.hgt_;
            }

            public Builder setHgt(double d) {
                this.hgt_ = d;
                onChanged();
                return this;
            }

            public Builder clearHgt() {
                this.hgt_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public float getLatSigma() {
                return this.latSigma_;
            }

            public Builder setLatSigma(float f) {
                this.latSigma_ = f;
                onChanged();
                return this;
            }

            public Builder clearLatSigma() {
                this.latSigma_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public float getLonSigma() {
                return this.lonSigma_;
            }

            public Builder setLonSigma(float f) {
                this.lonSigma_ = f;
                onChanged();
                return this;
            }

            public Builder clearLonSigma() {
                this.lonSigma_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public float getHgtSigma() {
                return this.hgtSigma_;
            }

            public Builder setHgtSigma(float f) {
                this.hgtSigma_ = f;
                onChanged();
                return this;
            }

            public Builder clearHgtSigma() {
                this.hgtSigma_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getSvCnt() {
                return this.svCnt_;
            }

            public Builder setSvCnt(int i) {
                this.svCnt_ = i;
                onChanged();
                return this;
            }

            public Builder clearSvCnt() {
                this.svCnt_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getSolnSVs() {
                return this.solnSVs_;
            }

            public Builder setSolnSVs(int i) {
                this.solnSVs_ = i;
                onChanged();
                return this;
            }

            public Builder clearSolnSVs() {
                this.solnSVs_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getGpsCnt() {
                return this.gpsCnt_;
            }

            public Builder setGpsCnt(int i) {
                this.gpsCnt_ = i;
                onChanged();
                return this;
            }

            public Builder clearGpsCnt() {
                this.gpsCnt_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getBeidouCnt() {
                return this.beidouCnt_;
            }

            public Builder setBeidouCnt(int i) {
                this.beidouCnt_ = i;
                onChanged();
                return this;
            }

            public Builder clearBeidouCnt() {
                this.beidouCnt_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getGlonassCnt() {
                return this.glonassCnt_;
            }

            public Builder setGlonassCnt(int i) {
                this.glonassCnt_ = i;
                onChanged();
                return this;
            }

            public Builder clearGlonassCnt() {
                this.glonassCnt_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getGalileoCnt() {
                return this.galileoCnt_;
            }

            public Builder setGalileoCnt(int i) {
                this.galileoCnt_ = i;
                onChanged();
                return this;
            }

            public Builder clearGalileoCnt() {
                this.galileoCnt_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getInPos() {
                return this.inPos_;
            }

            public Builder setInPos(int i) {
                this.inPos_ = i;
                onChanged();
                return this;
            }

            public Builder clearInPos() {
                this.inPos_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getRtkUsed() {
                return this.rtkUsed_;
            }

            public Builder setRtkUsed(int i) {
                this.rtkUsed_ = i;
                onChanged();
                return this;
            }

            public Builder clearRtkUsed() {
                this.rtkUsed_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getFixSta() {
                return this.fixSta_;
            }

            public Builder setFixSta(int i) {
                this.fixSta_ = i;
                onChanged();
                return this;
            }

            public Builder clearFixSta() {
                this.fixSta_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getLocationType() {
                return this.locationType_;
            }

            public Builder setLocationType(int i) {
                this.locationType_ = i;
                onChanged();
                return this;
            }

            public Builder clearLocationType() {
                this.locationType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getSignalType() {
                return this.signalType_;
            }

            public Builder setSignalType(int i) {
                this.signalType_ = i;
                onChanged();
                return this;
            }

            public Builder clearSignalType() {
                this.signalType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
            public int getCoordinateSys() {
                return this.coordinateSys_;
            }

            public Builder setCoordinateSys(int i) {
                this.coordinateSys_ = i;
                onChanged();
                return this;
            }

            public Builder clearCoordinateSys() {
                this.coordinateSys_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9397setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9396mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RtkReportInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RtkReportInfo() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RtkReportInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.solState_ = codedInputStream.readInt32();
                                    continue;
                                case 16:
                                    this.posType_ = codedInputStream.readInt32();
                                    continue;
                                case 25:
                                    this.lat_ = codedInputStream.readDouble();
                                    continue;
                                case 33:
                                    this.lon_ = codedInputStream.readDouble();
                                    continue;
                                case DRONE_FLIGHT_MODE_SHOTVIDEO_TRACKING_VALUE:
                                    this.hgt_ = codedInputStream.readDouble();
                                    continue;
                                case INERTIAL_SINGLE_VALUE:
                                    this.latSigma_ = codedInputStream.readFloat();
                                    continue;
                                case 61:
                                    this.lonSigma_ = codedInputStream.readFloat();
                                    continue;
                                case 69:
                                    this.hgtSigma_ = codedInputStream.readFloat();
                                    continue;
                                case 72:
                                    this.svCnt_ = codedInputStream.readInt32();
                                    continue;
                                case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                    this.solnSVs_ = codedInputStream.readInt32();
                                    continue;
                                case 88:
                                    this.gpsCnt_ = codedInputStream.readInt32();
                                    continue;
                                case 96:
                                    this.beidouCnt_ = codedInputStream.readInt32();
                                    continue;
                                case 104:
                                    this.glonassCnt_ = codedInputStream.readInt32();
                                    continue;
                                case 112:
                                    this.galileoCnt_ = codedInputStream.readInt32();
                                    continue;
                                case 120:
                                    this.inPos_ = codedInputStream.readInt32();
                                    continue;
                                case 128:
                                    this.rtkUsed_ = codedInputStream.readInt32();
                                    continue;
                                case 136:
                                    this.fixSta_ = codedInputStream.readInt32();
                                    continue;
                                case 144:
                                    this.locationType_ = codedInputStream.readInt32();
                                    continue;
                                case 152:
                                    this.signalType_ = codedInputStream.readInt32();
                                    continue;
                                case FCS_NORMAL_GIMBAL_PITCH_RATE_VALUE:
                                    this.coordinateSys_ = codedInputStream.readInt32();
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
            return RtkMessage.internal_static_autel_protocol_RtkReportInfo_descriptor;
        }

        public static RtkReportInfo parseFrom(ByteBuffer byteBuffer) {
            return (RtkReportInfo) PARSER.parseFrom(byteBuffer);
        }

        public static RtkReportInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkReportInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RtkReportInfo parseFrom(ByteString byteString) {
            return (RtkReportInfo) PARSER.parseFrom(byteString);
        }

        public static RtkReportInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkReportInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RtkReportInfo parseFrom(byte[] bArr) {
            return (RtkReportInfo) PARSER.parseFrom(bArr);
        }

        public static RtkReportInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkReportInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RtkReportInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RtkReportInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RtkReportInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RtkReportInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RtkReportInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RtkReportInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9376toBuilder();
        }

        public static Builder newBuilder(RtkReportInfo rtkReportInfo) {
            return DEFAULT_INSTANCE.m9376toBuilder().mergeFrom(rtkReportInfo);
        }

        public static RtkReportInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RtkReportInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RtkReportInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RtkMessage.internal_static_autel_protocol_RtkReportInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(RtkReportInfo.class, Builder.class);
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getSolState() {
            return this.solState_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getPosType() {
            return this.posType_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public double getLat() {
            return this.lat_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public double getLon() {
            return this.lon_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public double getHgt() {
            return this.hgt_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public float getLatSigma() {
            return this.latSigma_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public float getLonSigma() {
            return this.lonSigma_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public float getHgtSigma() {
            return this.hgtSigma_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getSvCnt() {
            return this.svCnt_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getSolnSVs() {
            return this.solnSVs_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getGpsCnt() {
            return this.gpsCnt_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getBeidouCnt() {
            return this.beidouCnt_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getGlonassCnt() {
            return this.glonassCnt_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getGalileoCnt() {
            return this.galileoCnt_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getInPos() {
            return this.inPos_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getRtkUsed() {
            return this.rtkUsed_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getFixSta() {
            return this.fixSta_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getLocationType() {
            return this.locationType_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getSignalType() {
            return this.signalType_;
        }

        @Override // autel.protocol.RtkMessage.RtkReportInfoOrBuilder
        public int getCoordinateSys() {
            return this.coordinateSys_;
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
            int i = this.solState_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.posType_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            if (Double.doubleToRawLongBits(this.lat_) != serialVersionUID) {
                codedOutputStream.writeDouble(3, this.lat_);
            }
            if (Double.doubleToRawLongBits(this.lon_) != serialVersionUID) {
                codedOutputStream.writeDouble(4, this.lon_);
            }
            if (Double.doubleToRawLongBits(this.hgt_) != serialVersionUID) {
                codedOutputStream.writeDouble(5, this.hgt_);
            }
            if (Float.floatToRawIntBits(this.latSigma_) != 0) {
                codedOutputStream.writeFloat(6, this.latSigma_);
            }
            if (Float.floatToRawIntBits(this.lonSigma_) != 0) {
                codedOutputStream.writeFloat(7, this.lonSigma_);
            }
            if (Float.floatToRawIntBits(this.hgtSigma_) != 0) {
                codedOutputStream.writeFloat(8, this.hgtSigma_);
            }
            int i3 = this.svCnt_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(9, i3);
            }
            int i4 = this.solnSVs_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(10, i4);
            }
            int i5 = this.gpsCnt_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(11, i5);
            }
            int i6 = this.beidouCnt_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(12, i6);
            }
            int i7 = this.glonassCnt_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(13, i7);
            }
            int i8 = this.galileoCnt_;
            if (i8 != 0) {
                codedOutputStream.writeInt32(14, i8);
            }
            int i9 = this.inPos_;
            if (i9 != 0) {
                codedOutputStream.writeInt32(15, i9);
            }
            int i10 = this.rtkUsed_;
            if (i10 != 0) {
                codedOutputStream.writeInt32(16, i10);
            }
            int i11 = this.fixSta_;
            if (i11 != 0) {
                codedOutputStream.writeInt32(17, i11);
            }
            int i12 = this.locationType_;
            if (i12 != 0) {
                codedOutputStream.writeInt32(18, i12);
            }
            int i13 = this.signalType_;
            if (i13 != 0) {
                codedOutputStream.writeInt32(19, i13);
            }
            int i14 = this.coordinateSys_;
            if (i14 != 0) {
                codedOutputStream.writeInt32(20, i14);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.solState_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.posType_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            if (Double.doubleToRawLongBits(this.lat_) != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeDoubleSize(3, this.lat_) + iComputeInt32Size;
            }
            if (Double.doubleToRawLongBits(this.lon_) != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeDoubleSize(4, this.lon_) + iComputeInt32Size;
            }
            if (Double.doubleToRawLongBits(this.hgt_) != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeDoubleSize(5, this.hgt_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.latSigma_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(6, this.latSigma_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.lonSigma_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(7, this.lonSigma_) + iComputeInt32Size;
            }
            if (Float.floatToRawIntBits(this.hgtSigma_) != 0) {
                iComputeInt32Size = CodedOutputStream.computeFloatSize(8, this.hgtSigma_) + iComputeInt32Size;
            }
            int i4 = this.svCnt_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(9, i4) + iComputeInt32Size;
            }
            int i5 = this.solnSVs_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(10, i5) + iComputeInt32Size;
            }
            int i6 = this.gpsCnt_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(11, i6) + iComputeInt32Size;
            }
            int i7 = this.beidouCnt_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(12, i7) + iComputeInt32Size;
            }
            int i8 = this.glonassCnt_;
            if (i8 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(13, i8) + iComputeInt32Size;
            }
            int i9 = this.galileoCnt_;
            if (i9 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(14, i9) + iComputeInt32Size;
            }
            int i10 = this.inPos_;
            if (i10 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(15, i10) + iComputeInt32Size;
            }
            int i11 = this.rtkUsed_;
            if (i11 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(16, i11) + iComputeInt32Size;
            }
            int i12 = this.fixSta_;
            if (i12 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(17, i12) + iComputeInt32Size;
            }
            int i13 = this.locationType_;
            if (i13 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(18, i13) + iComputeInt32Size;
            }
            int i14 = this.signalType_;
            if (i14 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(19, i14) + iComputeInt32Size;
            }
            int i15 = this.coordinateSys_;
            if (i15 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(20, i15) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RtkReportInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RtkReportInfo rtkReportInfo = (RtkReportInfo) obj;
            return getSolState() == rtkReportInfo.getSolState() && getPosType() == rtkReportInfo.getPosType() && Double.doubleToLongBits(getLat()) == Double.doubleToLongBits(rtkReportInfo.getLat()) && Double.doubleToLongBits(getLon()) == Double.doubleToLongBits(rtkReportInfo.getLon()) && Double.doubleToLongBits(getHgt()) == Double.doubleToLongBits(rtkReportInfo.getHgt()) && Float.floatToIntBits(getLatSigma()) == Float.floatToIntBits(rtkReportInfo.getLatSigma()) && Float.floatToIntBits(getLonSigma()) == Float.floatToIntBits(rtkReportInfo.getLonSigma()) && Float.floatToIntBits(getHgtSigma()) == Float.floatToIntBits(rtkReportInfo.getHgtSigma()) && getSvCnt() == rtkReportInfo.getSvCnt() && getSolnSVs() == rtkReportInfo.getSolnSVs() && getGpsCnt() == rtkReportInfo.getGpsCnt() && getBeidouCnt() == rtkReportInfo.getBeidouCnt() && getGlonassCnt() == rtkReportInfo.getGlonassCnt() && getGalileoCnt() == rtkReportInfo.getGalileoCnt() && getInPos() == rtkReportInfo.getInPos() && getRtkUsed() == rtkReportInfo.getRtkUsed() && getFixSta() == rtkReportInfo.getFixSta() && getLocationType() == rtkReportInfo.getLocationType() && getSignalType() == rtkReportInfo.getSignalType() && getCoordinateSys() == rtkReportInfo.getCoordinateSys() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rtkReportInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getCoordinateSys() + ((((getSignalType() + ((((getLocationType() + ((((getFixSta() + ((((getRtkUsed() + ((((getInPos() + ((((getGalileoCnt() + ((((getGlonassCnt() + ((((getBeidouCnt() + ((((getGpsCnt() + ((((getSolnSVs() + ((((getSvCnt() + ((((Float.floatToIntBits(getHgtSigma()) + ((((Float.floatToIntBits(getLonSigma()) + ((((Float.floatToIntBits(getLatSigma()) + ((((Internal.hashLong(Double.doubleToLongBits(getHgt())) + ((((Internal.hashLong(Double.doubleToLongBits(getLon())) + ((((Internal.hashLong(Double.doubleToLongBits(getLat())) + ((((getPosType() + ((((getSolState() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 13) * 53)) * 37) + 14) * 53)) * 37) + 15) * 53)) * 37) + 16) * 53)) * 37) + 17) * 53)) * 37) + 18) * 53)) * 37) + 19) * 53)) * 37) + 20) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9377newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9376toBuilder() {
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
        public Builder m9373newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RtkReportInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RtkReportInfo m9379getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkReportInfoOrBuilder.class */
    public interface RtkReportInfoOrBuilder extends MessageOrBuilder {
        int getSolState();

        int getPosType();

        double getLat();

        double getLon();

        double getHgt();

        float getLatSigma();

        float getLonSigma();

        float getHgtSigma();

        int getSvCnt();

        int getSolnSVs();

        int getGpsCnt();

        int getBeidouCnt();

        int getGlonassCnt();

        int getGalileoCnt();

        int getInPos();

        int getRtkUsed();

        int getFixSta();

        int getLocationType();

        int getSignalType();

        int getCoordinateSys();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkRtcmData.class */
    public static final class RtkRtcmData extends GeneratedMessageV3 implements RtkRtcmDataOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int RTCMSOURCE_FIELD_NUMBER = 1;
        public static final int RTCMPACKAGESERIAL_FIELD_NUMBER = 2;
        public static final int RTCMPACKAGECNT_FIELD_NUMBER = 3;
        public static final int RTCMPACKAGEIDX_FIELD_NUMBER = 4;
        public static final int RTCMDATA_FIELD_NUMBER = 5;
        private static final RtkRtcmData DEFAULT_INSTANCE = new RtkRtcmData();
        private static final Parser<RtkRtcmData> PARSER = new AbstractParser<RtkRtcmData>() { // from class: autel.protocol.RtkMessage.RtkRtcmData.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RtkRtcmData m9427parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RtkRtcmData(codedInputStream, extensionRegistryLite);
            }
        };
        private int rtcmSource_;
        private int rtcmPackageSerial_;
        private int rtcmPackageCnt_;
        private int rtcmPackageIdx_;
        private ByteString rtcmData_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkRtcmData$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RtkRtcmDataOrBuilder {
            private int rtcmSource_;
            private int rtcmPackageSerial_;
            private int rtcmPackageCnt_;
            private int rtcmPackageIdx_;
            private ByteString rtcmData_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RtkMessage.internal_static_autel_protocol_RtkRtcmData_descriptor;
            }

            private Builder() {
                this.rtcmData_ = ByteString.EMPTY;
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.rtcmData_ = ByteString.EMPTY;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return RtkMessage.internal_static_autel_protocol_RtkRtcmData_fieldAccessorTable.ensureFieldAccessorsInitialized(RtkRtcmData.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9460clear() {
                super.clear();
                this.rtcmSource_ = 0;
                this.rtcmPackageSerial_ = 0;
                this.rtcmPackageCnt_ = 0;
                this.rtcmPackageIdx_ = 0;
                this.rtcmData_ = ByteString.EMPTY;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RtkMessage.internal_static_autel_protocol_RtkRtcmData_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkRtcmData m9462getDefaultInstanceForType() {
                return RtkRtcmData.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkRtcmData m9459build() throws UninitializedMessageException {
                RtkRtcmData rtkRtcmDataM9458buildPartial = m9458buildPartial();
                if (rtkRtcmDataM9458buildPartial.isInitialized()) {
                    return rtkRtcmDataM9458buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rtkRtcmDataM9458buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkRtcmData m9458buildPartial() {
                RtkRtcmData rtkRtcmData = new RtkRtcmData(this);
                rtkRtcmData.rtcmSource_ = this.rtcmSource_;
                rtkRtcmData.rtcmPackageSerial_ = this.rtcmPackageSerial_;
                rtkRtcmData.rtcmPackageCnt_ = this.rtcmPackageCnt_;
                rtkRtcmData.rtcmPackageIdx_ = this.rtcmPackageIdx_;
                rtkRtcmData.rtcmData_ = this.rtcmData_;
                onBuilt();
                return rtkRtcmData;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9465clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9449setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9448clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9447clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9446setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9445addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9454mergeFrom(Message message) {
                if (message instanceof RtkRtcmData) {
                    return mergeFrom((RtkRtcmData) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RtkRtcmData rtkRtcmData) {
                if (rtkRtcmData == RtkRtcmData.getDefaultInstance()) {
                    return this;
                }
                if (rtkRtcmData.getRtcmSource() != 0) {
                    setRtcmSource(rtkRtcmData.getRtcmSource());
                }
                if (rtkRtcmData.getRtcmPackageSerial() != 0) {
                    setRtcmPackageSerial(rtkRtcmData.getRtcmPackageSerial());
                }
                if (rtkRtcmData.getRtcmPackageCnt() != 0) {
                    setRtcmPackageCnt(rtkRtcmData.getRtcmPackageCnt());
                }
                if (rtkRtcmData.getRtcmPackageIdx() != 0) {
                    setRtcmPackageIdx(rtkRtcmData.getRtcmPackageIdx());
                }
                if (rtkRtcmData.getRtcmData() != ByteString.EMPTY) {
                    setRtcmData(rtkRtcmData.getRtcmData());
                }
                m9443mergeUnknownFields(((GeneratedMessageV3) rtkRtcmData).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9463mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RtkRtcmData rtkRtcmData = null;
                try {
                    try {
                        rtkRtcmData = (RtkRtcmData) RtkRtcmData.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rtkRtcmData.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RtkRtcmData) null);
                    }
                }
            }

            @Override // autel.protocol.RtkMessage.RtkRtcmDataOrBuilder
            public int getRtcmSource() {
                return this.rtcmSource_;
            }

            public Builder setRtcmSource(int i) {
                this.rtcmSource_ = i;
                onChanged();
                return this;
            }

            public Builder clearRtcmSource() {
                this.rtcmSource_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkRtcmDataOrBuilder
            public int getRtcmPackageSerial() {
                return this.rtcmPackageSerial_;
            }

            public Builder setRtcmPackageSerial(int i) {
                this.rtcmPackageSerial_ = i;
                onChanged();
                return this;
            }

            public Builder clearRtcmPackageSerial() {
                this.rtcmPackageSerial_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkRtcmDataOrBuilder
            public int getRtcmPackageCnt() {
                return this.rtcmPackageCnt_;
            }

            public Builder setRtcmPackageCnt(int i) {
                this.rtcmPackageCnt_ = i;
                onChanged();
                return this;
            }

            public Builder clearRtcmPackageCnt() {
                this.rtcmPackageCnt_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkRtcmDataOrBuilder
            public int getRtcmPackageIdx() {
                return this.rtcmPackageIdx_;
            }

            public Builder setRtcmPackageIdx(int i) {
                this.rtcmPackageIdx_ = i;
                onChanged();
                return this;
            }

            public Builder clearRtcmPackageIdx() {
                this.rtcmPackageIdx_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkRtcmDataOrBuilder
            public ByteString getRtcmData() {
                return this.rtcmData_;
            }

            public Builder setRtcmData(ByteString byteString) {
                byteString.getClass();
                this.rtcmData_ = byteString;
                onChanged();
                return this;
            }

            public Builder clearRtcmData() {
                this.rtcmData_ = RtkRtcmData.getDefaultInstance().getRtcmData();
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9444setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9443mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RtkRtcmData(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RtkRtcmData() {
            this.memoizedIsInitialized = (byte) -1;
            this.rtcmData_ = ByteString.EMPTY;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RtkRtcmData(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.rtcmSource_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.rtcmPackageSerial_ = codedInputStream.readInt32();
                            } else if (tag == 24) {
                                this.rtcmPackageCnt_ = codedInputStream.readInt32();
                            } else if (tag == 32) {
                                this.rtcmPackageIdx_ = codedInputStream.readInt32();
                            } else if (tag == 42) {
                                this.rtcmData_ = codedInputStream.readBytes();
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
            return RtkMessage.internal_static_autel_protocol_RtkRtcmData_descriptor;
        }

        public static RtkRtcmData parseFrom(ByteBuffer byteBuffer) {
            return (RtkRtcmData) PARSER.parseFrom(byteBuffer);
        }

        public static RtkRtcmData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkRtcmData) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RtkRtcmData parseFrom(ByteString byteString) {
            return (RtkRtcmData) PARSER.parseFrom(byteString);
        }

        public static RtkRtcmData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkRtcmData) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RtkRtcmData parseFrom(byte[] bArr) {
            return (RtkRtcmData) PARSER.parseFrom(bArr);
        }

        public static RtkRtcmData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkRtcmData) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RtkRtcmData parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RtkRtcmData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RtkRtcmData parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RtkRtcmData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RtkRtcmData parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RtkRtcmData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9423toBuilder();
        }

        public static Builder newBuilder(RtkRtcmData rtkRtcmData) {
            return DEFAULT_INSTANCE.m9423toBuilder().mergeFrom(rtkRtcmData);
        }

        public static RtkRtcmData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RtkRtcmData> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RtkRtcmData();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RtkMessage.internal_static_autel_protocol_RtkRtcmData_fieldAccessorTable.ensureFieldAccessorsInitialized(RtkRtcmData.class, Builder.class);
        }

        @Override // autel.protocol.RtkMessage.RtkRtcmDataOrBuilder
        public int getRtcmSource() {
            return this.rtcmSource_;
        }

        @Override // autel.protocol.RtkMessage.RtkRtcmDataOrBuilder
        public int getRtcmPackageSerial() {
            return this.rtcmPackageSerial_;
        }

        @Override // autel.protocol.RtkMessage.RtkRtcmDataOrBuilder
        public int getRtcmPackageCnt() {
            return this.rtcmPackageCnt_;
        }

        @Override // autel.protocol.RtkMessage.RtkRtcmDataOrBuilder
        public int getRtcmPackageIdx() {
            return this.rtcmPackageIdx_;
        }

        @Override // autel.protocol.RtkMessage.RtkRtcmDataOrBuilder
        public ByteString getRtcmData() {
            return this.rtcmData_;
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
            int i = this.rtcmSource_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.rtcmPackageSerial_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.rtcmPackageCnt_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            int i4 = this.rtcmPackageIdx_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(4, i4);
            }
            if (!this.rtcmData_.isEmpty()) {
                codedOutputStream.writeBytes(5, this.rtcmData_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBytesSize = 0;
            int i2 = this.rtcmSource_;
            if (i2 != 0) {
                iComputeBytesSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.rtcmPackageSerial_;
            if (i3 != 0) {
                iComputeBytesSize = CodedOutputStream.computeInt32Size(2, i3) + iComputeBytesSize;
            }
            int i4 = this.rtcmPackageCnt_;
            if (i4 != 0) {
                iComputeBytesSize = CodedOutputStream.computeInt32Size(3, i4) + iComputeBytesSize;
            }
            int i5 = this.rtcmPackageIdx_;
            if (i5 != 0) {
                iComputeBytesSize = CodedOutputStream.computeInt32Size(4, i5) + iComputeBytesSize;
            }
            if (!this.rtcmData_.isEmpty()) {
                iComputeBytesSize = CodedOutputStream.computeBytesSize(5, this.rtcmData_) + iComputeBytesSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeBytesSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RtkRtcmData)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RtkRtcmData rtkRtcmData = (RtkRtcmData) obj;
            return getRtcmSource() == rtkRtcmData.getRtcmSource() && getRtcmPackageSerial() == rtkRtcmData.getRtcmPackageSerial() && getRtcmPackageCnt() == rtkRtcmData.getRtcmPackageCnt() && getRtcmPackageIdx() == rtkRtcmData.getRtcmPackageIdx() && getRtcmData().equals(rtkRtcmData.getRtcmData()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rtkRtcmData).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getRtcmData().hashCode() + ((((getRtcmPackageIdx() + ((((getRtcmPackageCnt() + ((((getRtcmPackageSerial() + ((((getRtcmSource() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9424newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9423toBuilder() {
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
        public Builder m9420newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RtkRtcmData> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RtkRtcmData m9426getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkRtcmDataOrBuilder.class */
    public interface RtkRtcmDataOrBuilder extends MessageOrBuilder {
        int getRtcmSource();

        int getRtcmPackageSerial();

        int getRtcmPackageCnt();

        int getRtcmPackageIdx();

        ByteString getRtcmData();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkWorkModeCommand.class */
    public static final class RtkWorkModeCommand extends GeneratedMessageV3 implements RtkWorkModeCommandOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int WORKMODE_FIELD_NUMBER = 1;
        public static final int LATITUDE_FIELD_NUMBER = 2;
        public static final int LONGITUDE_FIELD_NUMBER = 3;
        public static final int ALTITUDE_FIELD_NUMBER = 4;
        private static final RtkWorkModeCommand DEFAULT_INSTANCE = new RtkWorkModeCommand();
        private static final Parser<RtkWorkModeCommand> PARSER = new AbstractParser<RtkWorkModeCommand>() { // from class: autel.protocol.RtkMessage.RtkWorkModeCommand.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RtkWorkModeCommand m9474parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RtkWorkModeCommand(codedInputStream, extensionRegistryLite);
            }
        };
        private int workMode_;
        private double latitude_;
        private double longitude_;
        private double altitude_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkWorkModeCommand$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RtkWorkModeCommandOrBuilder {
            private int workMode_;
            private double latitude_;
            private double longitude_;
            private double altitude_;

            public static final Descriptors.Descriptor getDescriptor() {
                return RtkMessage.internal_static_autel_protocol_RtkWorkModeCommand_descriptor;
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
                return RtkMessage.internal_static_autel_protocol_RtkWorkModeCommand_fieldAccessorTable.ensureFieldAccessorsInitialized(RtkWorkModeCommand.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9507clear() {
                super.clear();
                this.workMode_ = 0;
                this.latitude_ = 0.0d;
                this.longitude_ = 0.0d;
                this.altitude_ = 0.0d;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return RtkMessage.internal_static_autel_protocol_RtkWorkModeCommand_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkWorkModeCommand m9509getDefaultInstanceForType() {
                return RtkWorkModeCommand.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkWorkModeCommand m9506build() throws UninitializedMessageException {
                RtkWorkModeCommand rtkWorkModeCommandM9505buildPartial = m9505buildPartial();
                if (rtkWorkModeCommandM9505buildPartial.isInitialized()) {
                    return rtkWorkModeCommandM9505buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rtkWorkModeCommandM9505buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RtkWorkModeCommand m9505buildPartial() {
                RtkWorkModeCommand rtkWorkModeCommand = new RtkWorkModeCommand(this);
                rtkWorkModeCommand.workMode_ = this.workMode_;
                rtkWorkModeCommand.latitude_ = this.latitude_;
                rtkWorkModeCommand.longitude_ = this.longitude_;
                rtkWorkModeCommand.altitude_ = this.altitude_;
                onBuilt();
                return rtkWorkModeCommand;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9512clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9496setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9495clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9494clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9493setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9492addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9501mergeFrom(Message message) {
                if (message instanceof RtkWorkModeCommand) {
                    return mergeFrom((RtkWorkModeCommand) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RtkWorkModeCommand rtkWorkModeCommand) {
                if (rtkWorkModeCommand == RtkWorkModeCommand.getDefaultInstance()) {
                    return this;
                }
                if (rtkWorkModeCommand.getWorkMode() != 0) {
                    setWorkMode(rtkWorkModeCommand.getWorkMode());
                }
                if (rtkWorkModeCommand.getLatitude() != 0.0d) {
                    setLatitude(rtkWorkModeCommand.getLatitude());
                }
                if (rtkWorkModeCommand.getLongitude() != 0.0d) {
                    setLongitude(rtkWorkModeCommand.getLongitude());
                }
                if (rtkWorkModeCommand.getAltitude() != 0.0d) {
                    setAltitude(rtkWorkModeCommand.getAltitude());
                }
                m9490mergeUnknownFields(((GeneratedMessageV3) rtkWorkModeCommand).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9510mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RtkWorkModeCommand rtkWorkModeCommand = null;
                try {
                    try {
                        rtkWorkModeCommand = (RtkWorkModeCommand) RtkWorkModeCommand.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rtkWorkModeCommand.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RtkWorkModeCommand) null);
                    }
                }
            }

            @Override // autel.protocol.RtkMessage.RtkWorkModeCommandOrBuilder
            public int getWorkMode() {
                return this.workMode_;
            }

            public Builder setWorkMode(int i) {
                this.workMode_ = i;
                onChanged();
                return this;
            }

            public Builder clearWorkMode() {
                this.workMode_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkWorkModeCommandOrBuilder
            public double getLatitude() {
                return this.latitude_;
            }

            public Builder setLatitude(double d) {
                this.latitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearLatitude() {
                this.latitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkWorkModeCommandOrBuilder
            public double getLongitude() {
                return this.longitude_;
            }

            public Builder setLongitude(double d) {
                this.longitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearLongitude() {
                this.longitude_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // autel.protocol.RtkMessage.RtkWorkModeCommandOrBuilder
            public double getAltitude() {
                return this.altitude_;
            }

            public Builder setAltitude(double d) {
                this.altitude_ = d;
                onChanged();
                return this;
            }

            public Builder clearAltitude() {
                this.altitude_ = 0.0d;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9491setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9490mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RtkWorkModeCommand(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RtkWorkModeCommand() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RtkWorkModeCommand(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.workMode_ = codedInputStream.readUInt32();
                            } else if (tag == 17) {
                                this.latitude_ = codedInputStream.readDouble();
                            } else if (tag == 25) {
                                this.longitude_ = codedInputStream.readDouble();
                            } else if (tag == 33) {
                                this.altitude_ = codedInputStream.readDouble();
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
            return RtkMessage.internal_static_autel_protocol_RtkWorkModeCommand_descriptor;
        }

        public static RtkWorkModeCommand parseFrom(ByteBuffer byteBuffer) {
            return (RtkWorkModeCommand) PARSER.parseFrom(byteBuffer);
        }

        public static RtkWorkModeCommand parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkWorkModeCommand) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RtkWorkModeCommand parseFrom(ByteString byteString) {
            return (RtkWorkModeCommand) PARSER.parseFrom(byteString);
        }

        public static RtkWorkModeCommand parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkWorkModeCommand) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RtkWorkModeCommand parseFrom(byte[] bArr) {
            return (RtkWorkModeCommand) PARSER.parseFrom(bArr);
        }

        public static RtkWorkModeCommand parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RtkWorkModeCommand) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RtkWorkModeCommand parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RtkWorkModeCommand parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RtkWorkModeCommand parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RtkWorkModeCommand parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RtkWorkModeCommand parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RtkWorkModeCommand parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9470toBuilder();
        }

        public static Builder newBuilder(RtkWorkModeCommand rtkWorkModeCommand) {
            return DEFAULT_INSTANCE.m9470toBuilder().mergeFrom(rtkWorkModeCommand);
        }

        public static RtkWorkModeCommand getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RtkWorkModeCommand> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RtkWorkModeCommand();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return RtkMessage.internal_static_autel_protocol_RtkWorkModeCommand_fieldAccessorTable.ensureFieldAccessorsInitialized(RtkWorkModeCommand.class, Builder.class);
        }

        @Override // autel.protocol.RtkMessage.RtkWorkModeCommandOrBuilder
        public int getWorkMode() {
            return this.workMode_;
        }

        @Override // autel.protocol.RtkMessage.RtkWorkModeCommandOrBuilder
        public double getLatitude() {
            return this.latitude_;
        }

        @Override // autel.protocol.RtkMessage.RtkWorkModeCommandOrBuilder
        public double getLongitude() {
            return this.longitude_;
        }

        @Override // autel.protocol.RtkMessage.RtkWorkModeCommandOrBuilder
        public double getAltitude() {
            return this.altitude_;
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
            int i = this.workMode_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            if (Double.doubleToRawLongBits(this.latitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(2, this.latitude_);
            }
            if (Double.doubleToRawLongBits(this.longitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(3, this.longitude_);
            }
            if (Double.doubleToRawLongBits(this.altitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(4, this.altitude_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeDoubleSize = 0;
            int i2 = this.workMode_;
            if (i2 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeUInt32Size(1, i2) + 0;
            }
            if (Double.doubleToRawLongBits(this.latitude_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(2, this.latitude_) + iComputeDoubleSize;
            }
            if (Double.doubleToRawLongBits(this.longitude_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(3, this.longitude_) + iComputeDoubleSize;
            }
            if (Double.doubleToRawLongBits(this.altitude_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(4, this.altitude_) + iComputeDoubleSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeDoubleSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RtkWorkModeCommand)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RtkWorkModeCommand rtkWorkModeCommand = (RtkWorkModeCommand) obj;
            return getWorkMode() == rtkWorkModeCommand.getWorkMode() && Double.doubleToLongBits(getLatitude()) == Double.doubleToLongBits(rtkWorkModeCommand.getLatitude()) && Double.doubleToLongBits(getLongitude()) == Double.doubleToLongBits(rtkWorkModeCommand.getLongitude()) && Double.doubleToLongBits(getAltitude()) == Double.doubleToLongBits(rtkWorkModeCommand.getAltitude()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rtkWorkModeCommand).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashLong(Double.doubleToLongBits(getAltitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getLongitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getLatitude())) + ((((getWorkMode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9471newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9470toBuilder() {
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
        public Builder m9467newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RtkWorkModeCommand> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RtkWorkModeCommand m9473getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/RtkMessage$RtkWorkModeCommandOrBuilder.class */
    public interface RtkWorkModeCommandOrBuilder extends MessageOrBuilder {
        int getWorkMode();

        double getLatitude();

        double getLongitude();

        double getAltitude();
    }

    private RtkMessage() {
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
        internal_static_autel_protocol_RtkCommand_descriptor = descriptor2;
        internal_static_autel_protocol_RtkCommand_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"RtkSwitch"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_RtkWorkModeCommand_descriptor = descriptor3;
        internal_static_autel_protocol_RtkWorkModeCommand_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"WorkMode", "Latitude", "Longitude", "Altitude"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_NestRtkStatusNotify_descriptor = descriptor4;
        internal_static_autel_protocol_NestRtkStatusNotify_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"FixStatus", "Latitude", "Longitude", "Altitude", "SetLatitude", "SetLongitude", "SetAltitude", "WorkMode", "RtcmIsValid", "RtcmSwitch", "RtkDebug"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_RtkRtcmData_descriptor = descriptor5;
        internal_static_autel_protocol_RtkRtcmData_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"RtcmSource", "RtcmPackageSerial", "RtcmPackageCnt", "RtcmPackageIdx", "RtcmData"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_autel_protocol_RtkReportInfo_descriptor = descriptor6;
        internal_static_autel_protocol_RtkReportInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"SolState", "PosType", "Lat", "Lon", "Hgt", "LatSigma", "LonSigma", "HgtSigma", "SvCnt", "SolnSVs", "GpsCnt", "BeidouCnt", "GlonassCnt", "GalileoCnt", "InPos", "RtkUsed", "FixSta", "LocationType", "SignalType", "CoordinateSys"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_autel_protocol_RtkGpggaInfo_descriptor = descriptor7;
        internal_static_autel_protocol_RtkGpggaInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"GpggaPackageCnt", "GpggaPackageIdx", "GpggaData"});
        NestDefine.getDescriptor();
    }
}
