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
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage.class */
public final class FlightControlMessage {
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneAttitude_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneAttitude_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_NoFlyZoneFileInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_NoFlyZoneFileInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_RTKAuthInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_RTKAuthInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneCommonParamSet_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneCommonParamSet_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_HomeLocation_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_HomeLocation_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneLedStatus_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneLedStatus_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_DroneAllLedStatus_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_DroneAllLedStatus_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001aFlightControlMessage.proto\u0012\u000eautel.protocol\"9\n\rDroneAttitude\u0012\r\n\u0005pitch\u0018\u0001 \u0001(\u0002\u0012\f\n\u0004roll\u0018\u0002 \u0001(\u0002\u0012\u000b\n\u0003yaw\u0018\u0003 \u0001(\u0002\"9\n\u0011NoFlyZoneFileInfo\u0012\u0013\n\u000bcountryCode\u0018\u0001 \u0001(\t\u0012\u000f\n\u0007fileMd5\u0018\u0002 \u0001(\t\"V\n\u000bRTKAuthInfo\u0012\u000f\n\u0007account\u0018\u0001 \u0001(\t\u0012\u0010\n\bpassword\u0018\u0002 \u0001(\t\u0012\u0010\n\bdeviceId\u0018\u0003 \u0001(\t\u0012\u0012\n\ndeviceType\u0018\u0004 \u0001(\t\"\u0088\u0002\n\u0013DroneCommonParamSet\u0012\u0012\n\nsupportRTK\u0018\u0001 \u0001(\b\u0012\u0011\n\tbeginMode\u0018\u0002 \u0001(\b\u0012\u0011\n\tgearLevel\u0018\u0003 \u0001(\u0005\u0012\u0012\n\nlostAction\u0018\u0004 \u0001(\u0005\u0012\u0011\n\tmaxHeight\u0018\u0005 \u0001(\u0002\u0012\u0010\n\bmaxRange\u0018\u0006 \u0001(\u0002\u0012\u0012\n\nbackHeight\u0018\u0007 \u0001(\u0002\u0012\u001a\n\u0012batLowWarningValue\u0018\b \u0001(\u0005\u0012\u001e\n\u0016batSeriousWarningValue\u0018\t \u0001(\u0005\u0012\u0014\n\fattiAllowFly\u0018\n \u0001(\b\u0012\u0018\n\u0010magErrorAllowFly\u0018\u000b \u0001(\b\"Q\n\fHomeLocation\u0012\u0010\n\blatitude\u0018\u0001 \u0001(\u0003\u0012\u0011\n\tlongitude\u0018\u0002 \u0001(\u0003\u0012\u000e\n\u0006height\u0018\u0003 \u0001(\u0003\u0012\f\n\u0004type\u0018\u0004 \u0001(\r\"4\n\u000eDroneLedStatus\u0012\u000f\n\u0007ledType\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tledstatus\u0018\u0002 \u0001(\u0005\"_\n\u0011DroneAllLedStatus\u00122\n\nledsStatus\u0018\u0001 \u0003(\u000b2\u001e.autel.protocol.DroneLedStatus\u0012\u0016\n\u000enightLedStatus\u0018\u0002 \u0001(\u0005b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneAllLedStatus.class */
    public static final class DroneAllLedStatus extends GeneratedMessageV3 implements DroneAllLedStatusOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int LEDSSTATUS_FIELD_NUMBER = 1;
        public static final int NIGHTLEDSTATUS_FIELD_NUMBER = 2;
        private static final DroneAllLedStatus DEFAULT_INSTANCE = new DroneAllLedStatus();
        private static final Parser<DroneAllLedStatus> PARSER = new AbstractParser<DroneAllLedStatus>() { // from class: autel.protocol.FlightControlMessage.DroneAllLedStatus.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneAllLedStatus m5745parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneAllLedStatus(codedInputStream, extensionRegistryLite);
            }
        };
        private List<DroneLedStatus> ledsStatus_;
        private int nightLedStatus_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneAllLedStatus$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneAllLedStatusOrBuilder {
            private int bitField0_;
            private List<DroneLedStatus> ledsStatus_;
            private RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> ledsStatusBuilder_;
            private int nightLedStatus_;

            public static final Descriptors.Descriptor getDescriptor() {
                return FlightControlMessage.internal_static_autel_protocol_DroneAllLedStatus_descriptor;
            }

            private Builder() {
                this.ledsStatus_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.ledsStatus_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getLedsStatusFieldBuilder();
                }
            }

            private void ensureLedsStatusIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.ledsStatus_ = new ArrayList(this.ledsStatus_);
                    this.bitField0_ |= 1;
                }
            }

            private RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> getLedsStatusFieldBuilder() {
                if (this.ledsStatusBuilder_ == null) {
                    this.ledsStatusBuilder_ = new RepeatedFieldBuilderV3<>(this.ledsStatus_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.ledsStatus_ = null;
                }
                return this.ledsStatusBuilder_;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return FlightControlMessage.internal_static_autel_protocol_DroneAllLedStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneAllLedStatus.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5778clear() {
                super.clear();
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.ledsStatus_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                this.nightLedStatus_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return FlightControlMessage.internal_static_autel_protocol_DroneAllLedStatus_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneAllLedStatus m5780getDefaultInstanceForType() {
                return DroneAllLedStatus.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneAllLedStatus m5777build() throws UninitializedMessageException {
                DroneAllLedStatus droneAllLedStatusM5776buildPartial = m5776buildPartial();
                if (droneAllLedStatusM5776buildPartial.isInitialized()) {
                    return droneAllLedStatusM5776buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneAllLedStatusM5776buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneAllLedStatus m5776buildPartial() {
                DroneAllLedStatus droneAllLedStatus = new DroneAllLedStatus(this);
                int i = this.bitField0_;
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if ((i & 1) != 0) {
                        this.ledsStatus_ = Collections.unmodifiableList(this.ledsStatus_);
                        this.bitField0_ &= -2;
                    }
                    droneAllLedStatus.ledsStatus_ = this.ledsStatus_;
                } else {
                    droneAllLedStatus.ledsStatus_ = repeatedFieldBuilderV3.build();
                }
                droneAllLedStatus.nightLedStatus_ = this.nightLedStatus_;
                onBuilt();
                return droneAllLedStatus;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5783clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5767setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5766clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5765clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5764setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5763addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5772mergeFrom(Message message) {
                if (message instanceof DroneAllLedStatus) {
                    return mergeFrom((DroneAllLedStatus) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneAllLedStatus droneAllLedStatus) {
                if (droneAllLedStatus == DroneAllLedStatus.getDefaultInstance()) {
                    return this;
                }
                if (this.ledsStatusBuilder_ == null) {
                    if (!droneAllLedStatus.ledsStatus_.isEmpty()) {
                        if (this.ledsStatus_.isEmpty()) {
                            this.ledsStatus_ = droneAllLedStatus.ledsStatus_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureLedsStatusIsMutable();
                            this.ledsStatus_.addAll(droneAllLedStatus.ledsStatus_);
                        }
                        onChanged();
                    }
                } else if (!droneAllLedStatus.ledsStatus_.isEmpty()) {
                    if (this.ledsStatusBuilder_.isEmpty()) {
                        this.ledsStatusBuilder_.dispose();
                        this.ledsStatusBuilder_ = null;
                        this.ledsStatus_ = droneAllLedStatus.ledsStatus_;
                        this.bitField0_ &= -2;
                        this.ledsStatusBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getLedsStatusFieldBuilder() : null;
                    } else {
                        this.ledsStatusBuilder_.addAllMessages(droneAllLedStatus.ledsStatus_);
                    }
                }
                if (droneAllLedStatus.getNightLedStatus() != 0) {
                    setNightLedStatus(droneAllLedStatus.getNightLedStatus());
                }
                m5761mergeUnknownFields(((GeneratedMessageV3) droneAllLedStatus).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5781mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneAllLedStatus droneAllLedStatus = null;
                try {
                    try {
                        droneAllLedStatus = (DroneAllLedStatus) DroneAllLedStatus.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneAllLedStatus.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneAllLedStatus) null);
                    }
                }
            }

            @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
            public List<DroneLedStatus> getLedsStatusList() {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.ledsStatus_) : repeatedFieldBuilderV3.getMessageList();
            }

            @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
            public int getLedsStatusCount() {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                return repeatedFieldBuilderV3 == null ? this.ledsStatus_.size() : repeatedFieldBuilderV3.getCount();
            }

            @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
            public DroneLedStatus getLedsStatus(int i) {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                return repeatedFieldBuilderV3 == null ? this.ledsStatus_.get(i) : repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setLedsStatus(int i, DroneLedStatus droneLedStatus) {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneLedStatus.getClass();
                    ensureLedsStatusIsMutable();
                    this.ledsStatus_.set(i, droneLedStatus);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, droneLedStatus);
                }
                return this;
            }

            public Builder setLedsStatus(int i, DroneLedStatus.Builder builder) {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureLedsStatusIsMutable();
                    this.ledsStatus_.set(i, builder.m5918build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(i, builder.m5918build());
                }
                return this;
            }

            public Builder addLedsStatus(DroneLedStatus droneLedStatus) {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneLedStatus.getClass();
                    ensureLedsStatusIsMutable();
                    this.ledsStatus_.add(droneLedStatus);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(droneLedStatus);
                }
                return this;
            }

            public Builder addLedsStatus(int i, DroneLedStatus droneLedStatus) {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    droneLedStatus.getClass();
                    ensureLedsStatusIsMutable();
                    this.ledsStatus_.add(i, droneLedStatus);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, droneLedStatus);
                }
                return this;
            }

            public Builder addLedsStatus(DroneLedStatus.Builder builder) {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureLedsStatusIsMutable();
                    this.ledsStatus_.add(builder.m5918build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builder.m5918build());
                }
                return this;
            }

            public Builder addLedsStatus(int i, DroneLedStatus.Builder builder) {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureLedsStatusIsMutable();
                    this.ledsStatus_.add(i, builder.m5918build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(i, builder.m5918build());
                }
                return this;
            }

            public Builder addAllLedsStatus(Iterable<? extends DroneLedStatus> iterable) {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureLedsStatusIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.ledsStatus_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(iterable);
                }
                return this;
            }

            public Builder clearLedsStatus() {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.ledsStatus_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public Builder removeLedsStatus(int i) {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureLedsStatusIsMutable();
                    this.ledsStatus_.remove(i);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(i);
                }
                return this;
            }

            public DroneLedStatus.Builder getLedsStatusBuilder(int i) {
                return getLedsStatusFieldBuilder().getBuilder(i);
            }

            @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
            public DroneLedStatusOrBuilder getLedsStatusOrBuilder(int i) {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                return repeatedFieldBuilderV3 == null ? this.ledsStatus_.get(i) : (DroneLedStatusOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
            public List<? extends DroneLedStatusOrBuilder> getLedsStatusOrBuilderList() {
                RepeatedFieldBuilderV3<DroneLedStatus, DroneLedStatus.Builder, DroneLedStatusOrBuilder> repeatedFieldBuilderV3 = this.ledsStatusBuilder_;
                return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.ledsStatus_);
            }

            public DroneLedStatus.Builder addLedsStatusBuilder() {
                return getLedsStatusFieldBuilder().addBuilder(DroneLedStatus.getDefaultInstance());
            }

            public DroneLedStatus.Builder addLedsStatusBuilder(int i) {
                return getLedsStatusFieldBuilder().addBuilder(i, DroneLedStatus.getDefaultInstance());
            }

            public List<DroneLedStatus.Builder> getLedsStatusBuilderList() {
                return getLedsStatusFieldBuilder().getBuilderList();
            }

            @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
            public int getNightLedStatus() {
                return this.nightLedStatus_;
            }

            public Builder setNightLedStatus(int i) {
                this.nightLedStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearNightLedStatus() {
                this.nightLedStatus_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5762setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5761mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneAllLedStatus(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneAllLedStatus() {
            this.memoizedIsInitialized = (byte) -1;
            this.ledsStatus_ = Collections.emptyList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5 */
        private DroneAllLedStatus(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                            this.ledsStatus_ = new ArrayList();
                                            z = z3 | true;
                                        }
                                        this.ledsStatus_.add((DroneLedStatus) codedInputStream.readMessage(DroneLedStatus.parser(), extensionRegistryLite));
                                    } else if (tag == 16) {
                                        this.nightLedStatus_ = codedInputStream.readInt32();
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, (int) tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e) {
                                throw tag.setUnfinishedMessage(e);
                            }
                        } catch (UninitializedMessageException unused) {
                            throw tag.asInvalidProtocolBufferException().setUnfinishedMessage(this);
                        }
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z & true) {
                        this.ledsStatus_ = Collections.unmodifiableList(this.ledsStatus_);
                    }
                    ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z & true) {
                this.ledsStatus_ = Collections.unmodifiableList(this.ledsStatus_);
            }
            ((GeneratedMessageV3) this).unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return FlightControlMessage.internal_static_autel_protocol_DroneAllLedStatus_descriptor;
        }

        public static DroneAllLedStatus parseFrom(ByteBuffer byteBuffer) {
            return (DroneAllLedStatus) PARSER.parseFrom(byteBuffer);
        }

        public static DroneAllLedStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneAllLedStatus) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneAllLedStatus parseFrom(ByteString byteString) {
            return (DroneAllLedStatus) PARSER.parseFrom(byteString);
        }

        public static DroneAllLedStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneAllLedStatus) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneAllLedStatus parseFrom(byte[] bArr) {
            return (DroneAllLedStatus) PARSER.parseFrom(bArr);
        }

        public static DroneAllLedStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneAllLedStatus) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneAllLedStatus parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneAllLedStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneAllLedStatus parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneAllLedStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneAllLedStatus parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneAllLedStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5741toBuilder();
        }

        public static Builder newBuilder(DroneAllLedStatus droneAllLedStatus) {
            return DEFAULT_INSTANCE.m5741toBuilder().mergeFrom(droneAllLedStatus);
        }

        public static DroneAllLedStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneAllLedStatus> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneAllLedStatus();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return FlightControlMessage.internal_static_autel_protocol_DroneAllLedStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneAllLedStatus.class, Builder.class);
        }

        @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
        public List<DroneLedStatus> getLedsStatusList() {
            return this.ledsStatus_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
        public List<? extends DroneLedStatusOrBuilder> getLedsStatusOrBuilderList() {
            return this.ledsStatus_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
        public int getLedsStatusCount() {
            return this.ledsStatus_.size();
        }

        @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
        public DroneLedStatus getLedsStatus(int i) {
            return this.ledsStatus_.get(i);
        }

        @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
        public DroneLedStatusOrBuilder getLedsStatusOrBuilder(int i) {
            return this.ledsStatus_.get(i);
        }

        @Override // autel.protocol.FlightControlMessage.DroneAllLedStatusOrBuilder
        public int getNightLedStatus() {
            return this.nightLedStatus_;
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
            for (int i = 0; i < this.ledsStatus_.size(); i++) {
                codedOutputStream.writeMessage(1, this.ledsStatus_.get(i));
            }
            int i2 = this.nightLedStatus_;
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
            for (int i2 = 0; i2 < this.ledsStatus_.size(); i2++) {
                iComputeInt32Size = CodedOutputStream.computeMessageSize(1, this.ledsStatus_.get(i2)) + iComputeInt32Size;
            }
            int i3 = this.nightLedStatus_;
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
            if (!(obj instanceof DroneAllLedStatus)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneAllLedStatus droneAllLedStatus = (DroneAllLedStatus) obj;
            return getLedsStatusList().equals(droneAllLedStatus.getLedsStatusList()) && getNightLedStatus() == droneAllLedStatus.getNightLedStatus() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneAllLedStatus).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getLedsStatusCount() > 0) {
                iHashCode = getLedsStatusList().hashCode() + b.a(iHashCode, 37, 1, 53);
            }
            int iHashCode2 = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getNightLedStatus() + b.a(iHashCode, 37, 2, 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5742newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5741toBuilder() {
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
        public Builder m5738newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneAllLedStatus> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneAllLedStatus m5744getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneAllLedStatusOrBuilder.class */
    public interface DroneAllLedStatusOrBuilder extends MessageOrBuilder {
        List<DroneLedStatus> getLedsStatusList();

        DroneLedStatus getLedsStatus(int i);

        int getLedsStatusCount();

        List<? extends DroneLedStatusOrBuilder> getLedsStatusOrBuilderList();

        DroneLedStatusOrBuilder getLedsStatusOrBuilder(int i);

        int getNightLedStatus();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneAttitude.class */
    public static final class DroneAttitude extends GeneratedMessageV3 implements DroneAttitudeOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int PITCH_FIELD_NUMBER = 1;
        public static final int ROLL_FIELD_NUMBER = 2;
        public static final int YAW_FIELD_NUMBER = 3;
        private static final DroneAttitude DEFAULT_INSTANCE = new DroneAttitude();
        private static final Parser<DroneAttitude> PARSER = new AbstractParser<DroneAttitude>() { // from class: autel.protocol.FlightControlMessage.DroneAttitude.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneAttitude m5792parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneAttitude(codedInputStream, extensionRegistryLite);
            }
        };
        private float pitch_;
        private float roll_;
        private float yaw_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneAttitude$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneAttitudeOrBuilder {
            private float pitch_;
            private float roll_;
            private float yaw_;

            public static final Descriptors.Descriptor getDescriptor() {
                return FlightControlMessage.internal_static_autel_protocol_DroneAttitude_descriptor;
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
                return FlightControlMessage.internal_static_autel_protocol_DroneAttitude_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneAttitude.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5825clear() {
                super.clear();
                this.pitch_ = 0.0f;
                this.roll_ = 0.0f;
                this.yaw_ = 0.0f;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return FlightControlMessage.internal_static_autel_protocol_DroneAttitude_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneAttitude m5827getDefaultInstanceForType() {
                return DroneAttitude.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneAttitude m5824build() throws UninitializedMessageException {
                DroneAttitude droneAttitudeM5823buildPartial = m5823buildPartial();
                if (droneAttitudeM5823buildPartial.isInitialized()) {
                    return droneAttitudeM5823buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneAttitudeM5823buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneAttitude m5823buildPartial() {
                DroneAttitude droneAttitude = new DroneAttitude(this);
                droneAttitude.pitch_ = this.pitch_;
                droneAttitude.roll_ = this.roll_;
                droneAttitude.yaw_ = this.yaw_;
                onBuilt();
                return droneAttitude;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5830clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5814setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5813clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5812clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5811setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5810addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5819mergeFrom(Message message) {
                if (message instanceof DroneAttitude) {
                    return mergeFrom((DroneAttitude) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneAttitude droneAttitude) {
                if (droneAttitude == DroneAttitude.getDefaultInstance()) {
                    return this;
                }
                if (droneAttitude.getPitch() != 0.0f) {
                    setPitch(droneAttitude.getPitch());
                }
                if (droneAttitude.getRoll() != 0.0f) {
                    setRoll(droneAttitude.getRoll());
                }
                if (droneAttitude.getYaw() != 0.0f) {
                    setYaw(droneAttitude.getYaw());
                }
                m5808mergeUnknownFields(((GeneratedMessageV3) droneAttitude).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5828mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneAttitude droneAttitude = null;
                try {
                    try {
                        droneAttitude = (DroneAttitude) DroneAttitude.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneAttitude.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneAttitude) null);
                    }
                }
            }

            @Override // autel.protocol.FlightControlMessage.DroneAttitudeOrBuilder
            public float getPitch() {
                return this.pitch_;
            }

            public Builder setPitch(float f) {
                this.pitch_ = f;
                onChanged();
                return this;
            }

            public Builder clearPitch() {
                this.pitch_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneAttitudeOrBuilder
            public float getRoll() {
                return this.roll_;
            }

            public Builder setRoll(float f) {
                this.roll_ = f;
                onChanged();
                return this;
            }

            public Builder clearRoll() {
                this.roll_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneAttitudeOrBuilder
            public float getYaw() {
                return this.yaw_;
            }

            public Builder setYaw(float f) {
                this.yaw_ = f;
                onChanged();
                return this;
            }

            public Builder clearYaw() {
                this.yaw_ = 0.0f;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5809setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5808mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneAttitude(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneAttitude() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneAttitude(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.pitch_ = codedInputStream.readFloat();
                                } else if (tag == 21) {
                                    this.roll_ = codedInputStream.readFloat();
                                } else if (tag == 29) {
                                    this.yaw_ = codedInputStream.readFloat();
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
            return FlightControlMessage.internal_static_autel_protocol_DroneAttitude_descriptor;
        }

        public static DroneAttitude parseFrom(ByteBuffer byteBuffer) {
            return (DroneAttitude) PARSER.parseFrom(byteBuffer);
        }

        public static DroneAttitude parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneAttitude) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneAttitude parseFrom(ByteString byteString) {
            return (DroneAttitude) PARSER.parseFrom(byteString);
        }

        public static DroneAttitude parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneAttitude) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneAttitude parseFrom(byte[] bArr) {
            return (DroneAttitude) PARSER.parseFrom(bArr);
        }

        public static DroneAttitude parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneAttitude) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneAttitude parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneAttitude parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneAttitude parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneAttitude parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneAttitude parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneAttitude parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5788toBuilder();
        }

        public static Builder newBuilder(DroneAttitude droneAttitude) {
            return DEFAULT_INSTANCE.m5788toBuilder().mergeFrom(droneAttitude);
        }

        public static DroneAttitude getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneAttitude> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneAttitude();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return FlightControlMessage.internal_static_autel_protocol_DroneAttitude_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneAttitude.class, Builder.class);
        }

        @Override // autel.protocol.FlightControlMessage.DroneAttitudeOrBuilder
        public float getPitch() {
            return this.pitch_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneAttitudeOrBuilder
        public float getRoll() {
            return this.roll_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneAttitudeOrBuilder
        public float getYaw() {
            return this.yaw_;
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
            if (Float.floatToRawIntBits(this.pitch_) != 0) {
                codedOutputStream.writeFloat(1, this.pitch_);
            }
            if (Float.floatToRawIntBits(this.roll_) != 0) {
                codedOutputStream.writeFloat(2, this.roll_);
            }
            if (Float.floatToRawIntBits(this.yaw_) != 0) {
                codedOutputStream.writeFloat(3, this.yaw_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeFloatSize = 0;
            if (Float.floatToRawIntBits(this.pitch_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(1, this.pitch_) + 0;
            }
            if (Float.floatToRawIntBits(this.roll_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(2, this.roll_) + iComputeFloatSize;
            }
            if (Float.floatToRawIntBits(this.yaw_) != 0) {
                iComputeFloatSize = CodedOutputStream.computeFloatSize(3, this.yaw_) + iComputeFloatSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeFloatSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneAttitude)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneAttitude droneAttitude = (DroneAttitude) obj;
            return Float.floatToIntBits(getPitch()) == Float.floatToIntBits(droneAttitude.getPitch()) && Float.floatToIntBits(getRoll()) == Float.floatToIntBits(droneAttitude.getRoll()) && Float.floatToIntBits(getYaw()) == Float.floatToIntBits(droneAttitude.getYaw()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneAttitude).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Float.floatToIntBits(getYaw()) + ((((Float.floatToIntBits(getRoll()) + ((((Float.floatToIntBits(getPitch()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5789newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5788toBuilder() {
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
        public Builder m5785newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneAttitude> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneAttitude m5791getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneAttitudeOrBuilder.class */
    public interface DroneAttitudeOrBuilder extends MessageOrBuilder {
        float getPitch();

        float getRoll();

        float getYaw();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneCommonParamSet.class */
    public static final class DroneCommonParamSet extends GeneratedMessageV3 implements DroneCommonParamSetOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int SUPPORTRTK_FIELD_NUMBER = 1;
        public static final int BEGINMODE_FIELD_NUMBER = 2;
        public static final int GEARLEVEL_FIELD_NUMBER = 3;
        public static final int LOSTACTION_FIELD_NUMBER = 4;
        public static final int MAXHEIGHT_FIELD_NUMBER = 5;
        public static final int MAXRANGE_FIELD_NUMBER = 6;
        public static final int BACKHEIGHT_FIELD_NUMBER = 7;
        public static final int BATLOWWARNINGVALUE_FIELD_NUMBER = 8;
        public static final int BATSERIOUSWARNINGVALUE_FIELD_NUMBER = 9;
        public static final int ATTIALLOWFLY_FIELD_NUMBER = 10;
        public static final int MAGERRORALLOWFLY_FIELD_NUMBER = 11;
        private static final DroneCommonParamSet DEFAULT_INSTANCE = new DroneCommonParamSet();
        private static final Parser<DroneCommonParamSet> PARSER = new AbstractParser<DroneCommonParamSet>() { // from class: autel.protocol.FlightControlMessage.DroneCommonParamSet.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneCommonParamSet m5839parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneCommonParamSet(codedInputStream, extensionRegistryLite);
            }
        };
        private boolean supportRTK_;
        private boolean beginMode_;
        private int gearLevel_;
        private int lostAction_;
        private float maxHeight_;
        private float maxRange_;
        private float backHeight_;
        private int batLowWarningValue_;
        private int batSeriousWarningValue_;
        private boolean attiAllowFly_;
        private boolean magErrorAllowFly_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneCommonParamSet$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneCommonParamSetOrBuilder {
            private boolean supportRTK_;
            private boolean beginMode_;
            private int gearLevel_;
            private int lostAction_;
            private float maxHeight_;
            private float maxRange_;
            private float backHeight_;
            private int batLowWarningValue_;
            private int batSeriousWarningValue_;
            private boolean attiAllowFly_;
            private boolean magErrorAllowFly_;

            public static final Descriptors.Descriptor getDescriptor() {
                return FlightControlMessage.internal_static_autel_protocol_DroneCommonParamSet_descriptor;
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
                return FlightControlMessage.internal_static_autel_protocol_DroneCommonParamSet_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneCommonParamSet.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5872clear() {
                super.clear();
                this.supportRTK_ = false;
                this.beginMode_ = false;
                this.gearLevel_ = 0;
                this.lostAction_ = 0;
                this.maxHeight_ = 0.0f;
                this.maxRange_ = 0.0f;
                this.backHeight_ = 0.0f;
                this.batLowWarningValue_ = 0;
                this.batSeriousWarningValue_ = 0;
                this.attiAllowFly_ = false;
                this.magErrorAllowFly_ = false;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return FlightControlMessage.internal_static_autel_protocol_DroneCommonParamSet_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommonParamSet m5874getDefaultInstanceForType() {
                return DroneCommonParamSet.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommonParamSet m5871build() throws UninitializedMessageException {
                DroneCommonParamSet droneCommonParamSetM5870buildPartial = m5870buildPartial();
                if (droneCommonParamSetM5870buildPartial.isInitialized()) {
                    return droneCommonParamSetM5870buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneCommonParamSetM5870buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneCommonParamSet m5870buildPartial() {
                DroneCommonParamSet droneCommonParamSet = new DroneCommonParamSet(this);
                droneCommonParamSet.supportRTK_ = this.supportRTK_;
                droneCommonParamSet.beginMode_ = this.beginMode_;
                droneCommonParamSet.gearLevel_ = this.gearLevel_;
                droneCommonParamSet.lostAction_ = this.lostAction_;
                droneCommonParamSet.maxHeight_ = this.maxHeight_;
                droneCommonParamSet.maxRange_ = this.maxRange_;
                droneCommonParamSet.backHeight_ = this.backHeight_;
                droneCommonParamSet.batLowWarningValue_ = this.batLowWarningValue_;
                droneCommonParamSet.batSeriousWarningValue_ = this.batSeriousWarningValue_;
                droneCommonParamSet.attiAllowFly_ = this.attiAllowFly_;
                droneCommonParamSet.magErrorAllowFly_ = this.magErrorAllowFly_;
                onBuilt();
                return droneCommonParamSet;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5877clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5861setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5860clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5859clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5858setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5857addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5866mergeFrom(Message message) {
                if (message instanceof DroneCommonParamSet) {
                    return mergeFrom((DroneCommonParamSet) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneCommonParamSet droneCommonParamSet) {
                if (droneCommonParamSet == DroneCommonParamSet.getDefaultInstance()) {
                    return this;
                }
                if (droneCommonParamSet.getSupportRTK()) {
                    setSupportRTK(droneCommonParamSet.getSupportRTK());
                }
                if (droneCommonParamSet.getBeginMode()) {
                    setBeginMode(droneCommonParamSet.getBeginMode());
                }
                if (droneCommonParamSet.getGearLevel() != 0) {
                    setGearLevel(droneCommonParamSet.getGearLevel());
                }
                if (droneCommonParamSet.getLostAction() != 0) {
                    setLostAction(droneCommonParamSet.getLostAction());
                }
                if (droneCommonParamSet.getMaxHeight() != 0.0f) {
                    setMaxHeight(droneCommonParamSet.getMaxHeight());
                }
                if (droneCommonParamSet.getMaxRange() != 0.0f) {
                    setMaxRange(droneCommonParamSet.getMaxRange());
                }
                if (droneCommonParamSet.getBackHeight() != 0.0f) {
                    setBackHeight(droneCommonParamSet.getBackHeight());
                }
                if (droneCommonParamSet.getBatLowWarningValue() != 0) {
                    setBatLowWarningValue(droneCommonParamSet.getBatLowWarningValue());
                }
                if (droneCommonParamSet.getBatSeriousWarningValue() != 0) {
                    setBatSeriousWarningValue(droneCommonParamSet.getBatSeriousWarningValue());
                }
                if (droneCommonParamSet.getAttiAllowFly()) {
                    setAttiAllowFly(droneCommonParamSet.getAttiAllowFly());
                }
                if (droneCommonParamSet.getMagErrorAllowFly()) {
                    setMagErrorAllowFly(droneCommonParamSet.getMagErrorAllowFly());
                }
                m5855mergeUnknownFields(((GeneratedMessageV3) droneCommonParamSet).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5875mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneCommonParamSet droneCommonParamSet = null;
                try {
                    try {
                        droneCommonParamSet = (DroneCommonParamSet) DroneCommonParamSet.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneCommonParamSet.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneCommonParamSet) null);
                    }
                }
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public boolean getSupportRTK() {
                return this.supportRTK_;
            }

            public Builder setSupportRTK(boolean z) {
                this.supportRTK_ = z;
                onChanged();
                return this;
            }

            public Builder clearSupportRTK() {
                this.supportRTK_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public boolean getBeginMode() {
                return this.beginMode_;
            }

            public Builder setBeginMode(boolean z) {
                this.beginMode_ = z;
                onChanged();
                return this;
            }

            public Builder clearBeginMode() {
                this.beginMode_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public int getGearLevel() {
                return this.gearLevel_;
            }

            public Builder setGearLevel(int i) {
                this.gearLevel_ = i;
                onChanged();
                return this;
            }

            public Builder clearGearLevel() {
                this.gearLevel_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public int getLostAction() {
                return this.lostAction_;
            }

            public Builder setLostAction(int i) {
                this.lostAction_ = i;
                onChanged();
                return this;
            }

            public Builder clearLostAction() {
                this.lostAction_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public float getMaxHeight() {
                return this.maxHeight_;
            }

            public Builder setMaxHeight(float f) {
                this.maxHeight_ = f;
                onChanged();
                return this;
            }

            public Builder clearMaxHeight() {
                this.maxHeight_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public float getMaxRange() {
                return this.maxRange_;
            }

            public Builder setMaxRange(float f) {
                this.maxRange_ = f;
                onChanged();
                return this;
            }

            public Builder clearMaxRange() {
                this.maxRange_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public float getBackHeight() {
                return this.backHeight_;
            }

            public Builder setBackHeight(float f) {
                this.backHeight_ = f;
                onChanged();
                return this;
            }

            public Builder clearBackHeight() {
                this.backHeight_ = 0.0f;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public int getBatLowWarningValue() {
                return this.batLowWarningValue_;
            }

            public Builder setBatLowWarningValue(int i) {
                this.batLowWarningValue_ = i;
                onChanged();
                return this;
            }

            public Builder clearBatLowWarningValue() {
                this.batLowWarningValue_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public int getBatSeriousWarningValue() {
                return this.batSeriousWarningValue_;
            }

            public Builder setBatSeriousWarningValue(int i) {
                this.batSeriousWarningValue_ = i;
                onChanged();
                return this;
            }

            public Builder clearBatSeriousWarningValue() {
                this.batSeriousWarningValue_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public boolean getAttiAllowFly() {
                return this.attiAllowFly_;
            }

            public Builder setAttiAllowFly(boolean z) {
                this.attiAllowFly_ = z;
                onChanged();
                return this;
            }

            public Builder clearAttiAllowFly() {
                this.attiAllowFly_ = false;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
            public boolean getMagErrorAllowFly() {
                return this.magErrorAllowFly_;
            }

            public Builder setMagErrorAllowFly(boolean z) {
                this.magErrorAllowFly_ = z;
                onChanged();
                return this;
            }

            public Builder clearMagErrorAllowFly() {
                this.magErrorAllowFly_ = false;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5856setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5855mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneCommonParamSet(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneCommonParamSet() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneCommonParamSet(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.supportRTK_ = codedInputStream.readBool();
                                    continue;
                                case 16:
                                    this.beginMode_ = codedInputStream.readBool();
                                    continue;
                                case 24:
                                    this.gearLevel_ = codedInputStream.readInt32();
                                    continue;
                                case 32:
                                    this.lostAction_ = codedInputStream.readInt32();
                                    continue;
                                case DRONE_FLIGHT_MODE_PORTRAIT_TAKINGOFF_VALUE:
                                    this.maxHeight_ = codedInputStream.readFloat();
                                    continue;
                                case INERTIAL_SINGLE_VALUE:
                                    this.maxRange_ = codedInputStream.readFloat();
                                    continue;
                                case 61:
                                    this.backHeight_ = codedInputStream.readFloat();
                                    continue;
                                case 64:
                                    this.batLowWarningValue_ = codedInputStream.readInt32();
                                    continue;
                                case 72:
                                    this.batSeriousWarningValue_ = codedInputStream.readInt32();
                                    continue;
                                case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                    this.attiAllowFly_ = codedInputStream.readBool();
                                    continue;
                                case 88:
                                    this.magErrorAllowFly_ = codedInputStream.readBool();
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
            return FlightControlMessage.internal_static_autel_protocol_DroneCommonParamSet_descriptor;
        }

        public static DroneCommonParamSet parseFrom(ByteBuffer byteBuffer) {
            return (DroneCommonParamSet) PARSER.parseFrom(byteBuffer);
        }

        public static DroneCommonParamSet parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommonParamSet) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneCommonParamSet parseFrom(ByteString byteString) {
            return (DroneCommonParamSet) PARSER.parseFrom(byteString);
        }

        public static DroneCommonParamSet parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommonParamSet) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneCommonParamSet parseFrom(byte[] bArr) {
            return (DroneCommonParamSet) PARSER.parseFrom(bArr);
        }

        public static DroneCommonParamSet parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneCommonParamSet) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneCommonParamSet parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneCommonParamSet parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneCommonParamSet parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneCommonParamSet parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneCommonParamSet parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneCommonParamSet parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5835toBuilder();
        }

        public static Builder newBuilder(DroneCommonParamSet droneCommonParamSet) {
            return DEFAULT_INSTANCE.m5835toBuilder().mergeFrom(droneCommonParamSet);
        }

        public static DroneCommonParamSet getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneCommonParamSet> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneCommonParamSet();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return FlightControlMessage.internal_static_autel_protocol_DroneCommonParamSet_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneCommonParamSet.class, Builder.class);
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public boolean getSupportRTK() {
            return this.supportRTK_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public boolean getBeginMode() {
            return this.beginMode_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public int getGearLevel() {
            return this.gearLevel_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public int getLostAction() {
            return this.lostAction_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public float getMaxHeight() {
            return this.maxHeight_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public float getMaxRange() {
            return this.maxRange_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public float getBackHeight() {
            return this.backHeight_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public int getBatLowWarningValue() {
            return this.batLowWarningValue_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public int getBatSeriousWarningValue() {
            return this.batSeriousWarningValue_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public boolean getAttiAllowFly() {
            return this.attiAllowFly_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneCommonParamSetOrBuilder
        public boolean getMagErrorAllowFly() {
            return this.magErrorAllowFly_;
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
            boolean z = this.supportRTK_;
            if (z) {
                codedOutputStream.writeBool(1, z);
            }
            boolean z2 = this.beginMode_;
            if (z2) {
                codedOutputStream.writeBool(2, z2);
            }
            int i = this.gearLevel_;
            if (i != 0) {
                codedOutputStream.writeInt32(3, i);
            }
            int i2 = this.lostAction_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(4, i2);
            }
            if (Float.floatToRawIntBits(this.maxHeight_) != 0) {
                codedOutputStream.writeFloat(5, this.maxHeight_);
            }
            if (Float.floatToRawIntBits(this.maxRange_) != 0) {
                codedOutputStream.writeFloat(6, this.maxRange_);
            }
            if (Float.floatToRawIntBits(this.backHeight_) != 0) {
                codedOutputStream.writeFloat(7, this.backHeight_);
            }
            int i3 = this.batLowWarningValue_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(8, i3);
            }
            int i4 = this.batSeriousWarningValue_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(9, i4);
            }
            boolean z3 = this.attiAllowFly_;
            if (z3) {
                codedOutputStream.writeBool(10, z3);
            }
            boolean z4 = this.magErrorAllowFly_;
            if (z4) {
                codedOutputStream.writeBool(11, z4);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBoolSize = 0;
            boolean z = this.supportRTK_;
            if (z) {
                iComputeBoolSize = CodedOutputStream.computeBoolSize(1, z) + 0;
            }
            boolean z2 = this.beginMode_;
            if (z2) {
                iComputeBoolSize = CodedOutputStream.computeBoolSize(2, z2) + iComputeBoolSize;
            }
            int i2 = this.gearLevel_;
            if (i2 != 0) {
                iComputeBoolSize = CodedOutputStream.computeInt32Size(3, i2) + iComputeBoolSize;
            }
            int i3 = this.lostAction_;
            if (i3 != 0) {
                iComputeBoolSize = CodedOutputStream.computeInt32Size(4, i3) + iComputeBoolSize;
            }
            if (Float.floatToRawIntBits(this.maxHeight_) != 0) {
                iComputeBoolSize = CodedOutputStream.computeFloatSize(5, this.maxHeight_) + iComputeBoolSize;
            }
            if (Float.floatToRawIntBits(this.maxRange_) != 0) {
                iComputeBoolSize = CodedOutputStream.computeFloatSize(6, this.maxRange_) + iComputeBoolSize;
            }
            if (Float.floatToRawIntBits(this.backHeight_) != 0) {
                iComputeBoolSize = CodedOutputStream.computeFloatSize(7, this.backHeight_) + iComputeBoolSize;
            }
            int i4 = this.batLowWarningValue_;
            if (i4 != 0) {
                iComputeBoolSize = CodedOutputStream.computeInt32Size(8, i4) + iComputeBoolSize;
            }
            int i5 = this.batSeriousWarningValue_;
            if (i5 != 0) {
                iComputeBoolSize = CodedOutputStream.computeInt32Size(9, i5) + iComputeBoolSize;
            }
            boolean z3 = this.attiAllowFly_;
            if (z3) {
                iComputeBoolSize = CodedOutputStream.computeBoolSize(10, z3) + iComputeBoolSize;
            }
            boolean z4 = this.magErrorAllowFly_;
            if (z4) {
                iComputeBoolSize = CodedOutputStream.computeBoolSize(11, z4) + iComputeBoolSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeBoolSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DroneCommonParamSet)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneCommonParamSet droneCommonParamSet = (DroneCommonParamSet) obj;
            return getSupportRTK() == droneCommonParamSet.getSupportRTK() && getBeginMode() == droneCommonParamSet.getBeginMode() && getGearLevel() == droneCommonParamSet.getGearLevel() && getLostAction() == droneCommonParamSet.getLostAction() && Float.floatToIntBits(getMaxHeight()) == Float.floatToIntBits(droneCommonParamSet.getMaxHeight()) && Float.floatToIntBits(getMaxRange()) == Float.floatToIntBits(droneCommonParamSet.getMaxRange()) && Float.floatToIntBits(getBackHeight()) == Float.floatToIntBits(droneCommonParamSet.getBackHeight()) && getBatLowWarningValue() == droneCommonParamSet.getBatLowWarningValue() && getBatSeriousWarningValue() == droneCommonParamSet.getBatSeriousWarningValue() && getAttiAllowFly() == droneCommonParamSet.getAttiAllowFly() && getMagErrorAllowFly() == droneCommonParamSet.getMagErrorAllowFly() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneCommonParamSet).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashBoolean(getMagErrorAllowFly()) + ((((Internal.hashBoolean(getAttiAllowFly()) + ((((getBatSeriousWarningValue() + ((((getBatLowWarningValue() + ((((Float.floatToIntBits(getBackHeight()) + ((((Float.floatToIntBits(getMaxRange()) + ((((Float.floatToIntBits(getMaxHeight()) + ((((getLostAction() + ((((getGearLevel() + ((((Internal.hashBoolean(getBeginMode()) + ((((Internal.hashBoolean(getSupportRTK()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5836newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5835toBuilder() {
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
        public Builder m5832newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneCommonParamSet> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneCommonParamSet m5838getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneCommonParamSetOrBuilder.class */
    public interface DroneCommonParamSetOrBuilder extends MessageOrBuilder {
        boolean getSupportRTK();

        boolean getBeginMode();

        int getGearLevel();

        int getLostAction();

        float getMaxHeight();

        float getMaxRange();

        float getBackHeight();

        int getBatLowWarningValue();

        int getBatSeriousWarningValue();

        boolean getAttiAllowFly();

        boolean getMagErrorAllowFly();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneLedStatus.class */
    public static final class DroneLedStatus extends GeneratedMessageV3 implements DroneLedStatusOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int LEDTYPE_FIELD_NUMBER = 1;
        public static final int LEDSTATUS_FIELD_NUMBER = 2;
        private static final DroneLedStatus DEFAULT_INSTANCE = new DroneLedStatus();
        private static final Parser<DroneLedStatus> PARSER = new AbstractParser<DroneLedStatus>() { // from class: autel.protocol.FlightControlMessage.DroneLedStatus.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public DroneLedStatus m5886parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new DroneLedStatus(codedInputStream, extensionRegistryLite);
            }
        };
        private int ledType_;
        private int ledstatus_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneLedStatus$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DroneLedStatusOrBuilder {
            private int ledType_;
            private int ledstatus_;

            public static final Descriptors.Descriptor getDescriptor() {
                return FlightControlMessage.internal_static_autel_protocol_DroneLedStatus_descriptor;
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
                return FlightControlMessage.internal_static_autel_protocol_DroneLedStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneLedStatus.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5919clear() {
                super.clear();
                this.ledType_ = 0;
                this.ledstatus_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return FlightControlMessage.internal_static_autel_protocol_DroneLedStatus_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneLedStatus m5921getDefaultInstanceForType() {
                return DroneLedStatus.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneLedStatus m5918build() throws UninitializedMessageException {
                DroneLedStatus droneLedStatusM5917buildPartial = m5917buildPartial();
                if (droneLedStatusM5917buildPartial.isInitialized()) {
                    return droneLedStatusM5917buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(droneLedStatusM5917buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DroneLedStatus m5917buildPartial() {
                DroneLedStatus droneLedStatus = new DroneLedStatus(this);
                droneLedStatus.ledType_ = this.ledType_;
                droneLedStatus.ledstatus_ = this.ledstatus_;
                onBuilt();
                return droneLedStatus;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5924clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5908setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5907clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5906clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5905setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5904addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5913mergeFrom(Message message) {
                if (message instanceof DroneLedStatus) {
                    return mergeFrom((DroneLedStatus) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DroneLedStatus droneLedStatus) {
                if (droneLedStatus == DroneLedStatus.getDefaultInstance()) {
                    return this;
                }
                if (droneLedStatus.getLedType() != 0) {
                    setLedType(droneLedStatus.getLedType());
                }
                if (droneLedStatus.getLedstatus() != 0) {
                    setLedstatus(droneLedStatus.getLedstatus());
                }
                m5902mergeUnknownFields(((GeneratedMessageV3) droneLedStatus).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5922mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                DroneLedStatus droneLedStatus = null;
                try {
                    try {
                        droneLedStatus = (DroneLedStatus) DroneLedStatus.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw droneLedStatus.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((DroneLedStatus) null);
                    }
                }
            }

            @Override // autel.protocol.FlightControlMessage.DroneLedStatusOrBuilder
            public int getLedType() {
                return this.ledType_;
            }

            public Builder setLedType(int i) {
                this.ledType_ = i;
                onChanged();
                return this;
            }

            public Builder clearLedType() {
                this.ledType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.DroneLedStatusOrBuilder
            public int getLedstatus() {
                return this.ledstatus_;
            }

            public Builder setLedstatus(int i) {
                this.ledstatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearLedstatus() {
                this.ledstatus_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5903setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5902mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private DroneLedStatus(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DroneLedStatus() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private DroneLedStatus(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.ledType_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.ledstatus_ = codedInputStream.readInt32();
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
            return FlightControlMessage.internal_static_autel_protocol_DroneLedStatus_descriptor;
        }

        public static DroneLedStatus parseFrom(ByteBuffer byteBuffer) {
            return (DroneLedStatus) PARSER.parseFrom(byteBuffer);
        }

        public static DroneLedStatus parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneLedStatus) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DroneLedStatus parseFrom(ByteString byteString) {
            return (DroneLedStatus) PARSER.parseFrom(byteString);
        }

        public static DroneLedStatus parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneLedStatus) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DroneLedStatus parseFrom(byte[] bArr) {
            return (DroneLedStatus) PARSER.parseFrom(bArr);
        }

        public static DroneLedStatus parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DroneLedStatus) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DroneLedStatus parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DroneLedStatus parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneLedStatus parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DroneLedStatus parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DroneLedStatus parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DroneLedStatus parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5882toBuilder();
        }

        public static Builder newBuilder(DroneLedStatus droneLedStatus) {
            return DEFAULT_INSTANCE.m5882toBuilder().mergeFrom(droneLedStatus);
        }

        public static DroneLedStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DroneLedStatus> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DroneLedStatus();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return FlightControlMessage.internal_static_autel_protocol_DroneLedStatus_fieldAccessorTable.ensureFieldAccessorsInitialized(DroneLedStatus.class, Builder.class);
        }

        @Override // autel.protocol.FlightControlMessage.DroneLedStatusOrBuilder
        public int getLedType() {
            return this.ledType_;
        }

        @Override // autel.protocol.FlightControlMessage.DroneLedStatusOrBuilder
        public int getLedstatus() {
            return this.ledstatus_;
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
            int i = this.ledType_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.ledstatus_;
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
            int i2 = this.ledType_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.ledstatus_;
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
            if (!(obj instanceof DroneLedStatus)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            DroneLedStatus droneLedStatus = (DroneLedStatus) obj;
            return getLedType() == droneLedStatus.getLedType() && getLedstatus() == droneLedStatus.getLedstatus() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) droneLedStatus).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getLedstatus() + ((((getLedType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5883newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5882toBuilder() {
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
        public Builder m5879newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<DroneLedStatus> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DroneLedStatus m5885getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$DroneLedStatusOrBuilder.class */
    public interface DroneLedStatusOrBuilder extends MessageOrBuilder {
        int getLedType();

        int getLedstatus();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$HomeLocation.class */
    public static final class HomeLocation extends GeneratedMessageV3 implements HomeLocationOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int LATITUDE_FIELD_NUMBER = 1;
        public static final int LONGITUDE_FIELD_NUMBER = 2;
        public static final int HEIGHT_FIELD_NUMBER = 3;
        public static final int TYPE_FIELD_NUMBER = 4;
        private static final HomeLocation DEFAULT_INSTANCE = new HomeLocation();
        private static final Parser<HomeLocation> PARSER = new AbstractParser<HomeLocation>() { // from class: autel.protocol.FlightControlMessage.HomeLocation.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public HomeLocation m5933parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new HomeLocation(codedInputStream, extensionRegistryLite);
            }
        };
        private long latitude_;
        private long longitude_;
        private long height_;
        private int type_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$HomeLocation$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements HomeLocationOrBuilder {
            private long latitude_;
            private long longitude_;
            private long height_;
            private int type_;

            public static final Descriptors.Descriptor getDescriptor() {
                return FlightControlMessage.internal_static_autel_protocol_HomeLocation_descriptor;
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
                return FlightControlMessage.internal_static_autel_protocol_HomeLocation_fieldAccessorTable.ensureFieldAccessorsInitialized(HomeLocation.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5966clear() {
                super.clear();
                this.latitude_ = HomeLocation.serialVersionUID;
                this.longitude_ = HomeLocation.serialVersionUID;
                this.height_ = HomeLocation.serialVersionUID;
                this.type_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return FlightControlMessage.internal_static_autel_protocol_HomeLocation_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public HomeLocation m5968getDefaultInstanceForType() {
                return HomeLocation.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public HomeLocation m5965build() throws UninitializedMessageException {
                HomeLocation homeLocationM5964buildPartial = m5964buildPartial();
                if (homeLocationM5964buildPartial.isInitialized()) {
                    return homeLocationM5964buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(homeLocationM5964buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public HomeLocation m5964buildPartial() {
                HomeLocation homeLocation = new HomeLocation(this);
                homeLocation.latitude_ = this.latitude_;
                homeLocation.longitude_ = this.longitude_;
                homeLocation.height_ = this.height_;
                homeLocation.type_ = this.type_;
                onBuilt();
                return homeLocation;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5971clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5955setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5954clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5953clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5952setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5951addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5960mergeFrom(Message message) {
                if (message instanceof HomeLocation) {
                    return mergeFrom((HomeLocation) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(HomeLocation homeLocation) {
                if (homeLocation == HomeLocation.getDefaultInstance()) {
                    return this;
                }
                if (homeLocation.getLatitude() != HomeLocation.serialVersionUID) {
                    setLatitude(homeLocation.getLatitude());
                }
                if (homeLocation.getLongitude() != HomeLocation.serialVersionUID) {
                    setLongitude(homeLocation.getLongitude());
                }
                if (homeLocation.getHeight() != HomeLocation.serialVersionUID) {
                    setHeight(homeLocation.getHeight());
                }
                if (homeLocation.getType() != 0) {
                    setType(homeLocation.getType());
                }
                m5949mergeUnknownFields(((GeneratedMessageV3) homeLocation).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5969mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                HomeLocation homeLocation = null;
                try {
                    try {
                        homeLocation = (HomeLocation) HomeLocation.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw homeLocation.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((HomeLocation) null);
                    }
                }
            }

            @Override // autel.protocol.FlightControlMessage.HomeLocationOrBuilder
            public long getLatitude() {
                return this.latitude_;
            }

            public Builder setLatitude(long j) {
                this.latitude_ = j;
                onChanged();
                return this;
            }

            public Builder clearLatitude() {
                this.latitude_ = HomeLocation.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.HomeLocationOrBuilder
            public long getLongitude() {
                return this.longitude_;
            }

            public Builder setLongitude(long j) {
                this.longitude_ = j;
                onChanged();
                return this;
            }

            public Builder clearLongitude() {
                this.longitude_ = HomeLocation.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.HomeLocationOrBuilder
            public long getHeight() {
                return this.height_;
            }

            public Builder setHeight(long j) {
                this.height_ = j;
                onChanged();
                return this;
            }

            public Builder clearHeight() {
                this.height_ = HomeLocation.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.HomeLocationOrBuilder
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

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5950setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5949mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private HomeLocation(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private HomeLocation() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private HomeLocation(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.latitude_ = codedInputStream.readInt64();
                            } else if (tag == 16) {
                                this.longitude_ = codedInputStream.readInt64();
                            } else if (tag == 24) {
                                this.height_ = codedInputStream.readInt64();
                            } else if (tag == 32) {
                                this.type_ = codedInputStream.readUInt32();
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
            return FlightControlMessage.internal_static_autel_protocol_HomeLocation_descriptor;
        }

        public static HomeLocation parseFrom(ByteBuffer byteBuffer) {
            return (HomeLocation) PARSER.parseFrom(byteBuffer);
        }

        public static HomeLocation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (HomeLocation) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static HomeLocation parseFrom(ByteString byteString) {
            return (HomeLocation) PARSER.parseFrom(byteString);
        }

        public static HomeLocation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (HomeLocation) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static HomeLocation parseFrom(byte[] bArr) {
            return (HomeLocation) PARSER.parseFrom(bArr);
        }

        public static HomeLocation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (HomeLocation) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static HomeLocation parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static HomeLocation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static HomeLocation parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static HomeLocation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static HomeLocation parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static HomeLocation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5929toBuilder();
        }

        public static Builder newBuilder(HomeLocation homeLocation) {
            return DEFAULT_INSTANCE.m5929toBuilder().mergeFrom(homeLocation);
        }

        public static HomeLocation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<HomeLocation> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new HomeLocation();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return FlightControlMessage.internal_static_autel_protocol_HomeLocation_fieldAccessorTable.ensureFieldAccessorsInitialized(HomeLocation.class, Builder.class);
        }

        @Override // autel.protocol.FlightControlMessage.HomeLocationOrBuilder
        public long getLatitude() {
            return this.latitude_;
        }

        @Override // autel.protocol.FlightControlMessage.HomeLocationOrBuilder
        public long getLongitude() {
            return this.longitude_;
        }

        @Override // autel.protocol.FlightControlMessage.HomeLocationOrBuilder
        public long getHeight() {
            return this.height_;
        }

        @Override // autel.protocol.FlightControlMessage.HomeLocationOrBuilder
        public int getType() {
            return this.type_;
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
            long j = this.latitude_;
            if (j != serialVersionUID) {
                codedOutputStream.writeInt64(1, j);
            }
            long j2 = this.longitude_;
            if (j2 != serialVersionUID) {
                codedOutputStream.writeInt64(2, j2);
            }
            long j3 = this.height_;
            if (j3 != serialVersionUID) {
                codedOutputStream.writeInt64(3, j3);
            }
            int i = this.type_;
            if (i != 0) {
                codedOutputStream.writeUInt32(4, i);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeUInt32Size = 0;
            long j = this.latitude_;
            if (j != serialVersionUID) {
                iComputeUInt32Size = CodedOutputStream.computeInt64Size(1, j) + 0;
            }
            long j2 = this.longitude_;
            if (j2 != serialVersionUID) {
                iComputeUInt32Size = CodedOutputStream.computeInt64Size(2, j2) + iComputeUInt32Size;
            }
            long j3 = this.height_;
            if (j3 != serialVersionUID) {
                iComputeUInt32Size = CodedOutputStream.computeInt64Size(3, j3) + iComputeUInt32Size;
            }
            int i2 = this.type_;
            if (i2 != 0) {
                iComputeUInt32Size = CodedOutputStream.computeUInt32Size(4, i2) + iComputeUInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeUInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof HomeLocation)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            HomeLocation homeLocation = (HomeLocation) obj;
            return getLatitude() == homeLocation.getLatitude() && getLongitude() == homeLocation.getLongitude() && getHeight() == homeLocation.getHeight() && getType() == homeLocation.getType() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) homeLocation).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getType() + ((((Internal.hashLong(getHeight()) + ((((Internal.hashLong(getLongitude()) + ((((Internal.hashLong(getLatitude()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5930newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5929toBuilder() {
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
        public Builder m5926newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<HomeLocation> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public HomeLocation m5932getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$HomeLocationOrBuilder.class */
    public interface HomeLocationOrBuilder extends MessageOrBuilder {
        long getLatitude();

        long getLongitude();

        long getHeight();

        int getType();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$NoFlyZoneFileInfo.class */
    public static final class NoFlyZoneFileInfo extends GeneratedMessageV3 implements NoFlyZoneFileInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int COUNTRYCODE_FIELD_NUMBER = 1;
        public static final int FILEMD5_FIELD_NUMBER = 2;
        private static final NoFlyZoneFileInfo DEFAULT_INSTANCE = new NoFlyZoneFileInfo();
        private static final Parser<NoFlyZoneFileInfo> PARSER = new AbstractParser<NoFlyZoneFileInfo>() { // from class: autel.protocol.FlightControlMessage.NoFlyZoneFileInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public NoFlyZoneFileInfo m5980parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new NoFlyZoneFileInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object countryCode_;
        private volatile Object fileMd5_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$NoFlyZoneFileInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements NoFlyZoneFileInfoOrBuilder {
            private Object countryCode_;
            private Object fileMd5_;

            public static final Descriptors.Descriptor getDescriptor() {
                return FlightControlMessage.internal_static_autel_protocol_NoFlyZoneFileInfo_descriptor;
            }

            private Builder() {
                this.countryCode_ = "";
                this.fileMd5_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.countryCode_ = "";
                this.fileMd5_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return FlightControlMessage.internal_static_autel_protocol_NoFlyZoneFileInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(NoFlyZoneFileInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6013clear() {
                super.clear();
                this.countryCode_ = "";
                this.fileMd5_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return FlightControlMessage.internal_static_autel_protocol_NoFlyZoneFileInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NoFlyZoneFileInfo m6015getDefaultInstanceForType() {
                return NoFlyZoneFileInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NoFlyZoneFileInfo m6012build() throws UninitializedMessageException {
                NoFlyZoneFileInfo noFlyZoneFileInfoM6011buildPartial = m6011buildPartial();
                if (noFlyZoneFileInfoM6011buildPartial.isInitialized()) {
                    return noFlyZoneFileInfoM6011buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(noFlyZoneFileInfoM6011buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NoFlyZoneFileInfo m6011buildPartial() {
                NoFlyZoneFileInfo noFlyZoneFileInfo = new NoFlyZoneFileInfo(this);
                noFlyZoneFileInfo.countryCode_ = this.countryCode_;
                noFlyZoneFileInfo.fileMd5_ = this.fileMd5_;
                onBuilt();
                return noFlyZoneFileInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6018clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6002setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6001clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6000clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5999setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5998addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6007mergeFrom(Message message) {
                if (message instanceof NoFlyZoneFileInfo) {
                    return mergeFrom((NoFlyZoneFileInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(NoFlyZoneFileInfo noFlyZoneFileInfo) {
                if (noFlyZoneFileInfo == NoFlyZoneFileInfo.getDefaultInstance()) {
                    return this;
                }
                if (!noFlyZoneFileInfo.getCountryCode().isEmpty()) {
                    this.countryCode_ = noFlyZoneFileInfo.countryCode_;
                    onChanged();
                }
                if (!noFlyZoneFileInfo.getFileMd5().isEmpty()) {
                    this.fileMd5_ = noFlyZoneFileInfo.fileMd5_;
                    onChanged();
                }
                m5996mergeUnknownFields(((GeneratedMessageV3) noFlyZoneFileInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6016mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                NoFlyZoneFileInfo noFlyZoneFileInfo = null;
                try {
                    try {
                        noFlyZoneFileInfo = (NoFlyZoneFileInfo) NoFlyZoneFileInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw noFlyZoneFileInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((NoFlyZoneFileInfo) null);
                    }
                }
            }

            @Override // autel.protocol.FlightControlMessage.NoFlyZoneFileInfoOrBuilder
            public String getCountryCode() {
                Object obj = this.countryCode_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.countryCode_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.FlightControlMessage.NoFlyZoneFileInfoOrBuilder
            public ByteString getCountryCodeBytes() {
                Object obj = this.countryCode_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.countryCode_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setCountryCode(String str) {
                str.getClass();
                this.countryCode_ = str;
                onChanged();
                return this;
            }

            public Builder clearCountryCode() {
                this.countryCode_ = NoFlyZoneFileInfo.getDefaultInstance().getCountryCode();
                onChanged();
                return this;
            }

            public Builder setCountryCodeBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.countryCode_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.NoFlyZoneFileInfoOrBuilder
            public String getFileMd5() {
                Object obj = this.fileMd5_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.fileMd5_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.FlightControlMessage.NoFlyZoneFileInfoOrBuilder
            public ByteString getFileMd5Bytes() {
                Object obj = this.fileMd5_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.fileMd5_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setFileMd5(String str) {
                str.getClass();
                this.fileMd5_ = str;
                onChanged();
                return this;
            }

            public Builder clearFileMd5() {
                this.fileMd5_ = NoFlyZoneFileInfo.getDefaultInstance().getFileMd5();
                onChanged();
                return this;
            }

            public Builder setFileMd5Bytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.fileMd5_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5997setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5996mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private NoFlyZoneFileInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private NoFlyZoneFileInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.countryCode_ = "";
            this.fileMd5_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private NoFlyZoneFileInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.countryCode_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 18) {
                                    this.fileMd5_ = codedInputStream.readStringRequireUtf8();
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
            return FlightControlMessage.internal_static_autel_protocol_NoFlyZoneFileInfo_descriptor;
        }

        public static NoFlyZoneFileInfo parseFrom(ByteBuffer byteBuffer) {
            return (NoFlyZoneFileInfo) PARSER.parseFrom(byteBuffer);
        }

        public static NoFlyZoneFileInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (NoFlyZoneFileInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static NoFlyZoneFileInfo parseFrom(ByteString byteString) {
            return (NoFlyZoneFileInfo) PARSER.parseFrom(byteString);
        }

        public static NoFlyZoneFileInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (NoFlyZoneFileInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static NoFlyZoneFileInfo parseFrom(byte[] bArr) {
            return (NoFlyZoneFileInfo) PARSER.parseFrom(bArr);
        }

        public static NoFlyZoneFileInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (NoFlyZoneFileInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static NoFlyZoneFileInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static NoFlyZoneFileInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NoFlyZoneFileInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static NoFlyZoneFileInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NoFlyZoneFileInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static NoFlyZoneFileInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5976toBuilder();
        }

        public static Builder newBuilder(NoFlyZoneFileInfo noFlyZoneFileInfo) {
            return DEFAULT_INSTANCE.m5976toBuilder().mergeFrom(noFlyZoneFileInfo);
        }

        public static NoFlyZoneFileInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<NoFlyZoneFileInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new NoFlyZoneFileInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return FlightControlMessage.internal_static_autel_protocol_NoFlyZoneFileInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(NoFlyZoneFileInfo.class, Builder.class);
        }

        @Override // autel.protocol.FlightControlMessage.NoFlyZoneFileInfoOrBuilder
        public String getCountryCode() {
            Object obj = this.countryCode_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.countryCode_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.FlightControlMessage.NoFlyZoneFileInfoOrBuilder
        public ByteString getCountryCodeBytes() {
            Object obj = this.countryCode_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.countryCode_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.FlightControlMessage.NoFlyZoneFileInfoOrBuilder
        public String getFileMd5() {
            Object obj = this.fileMd5_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.fileMd5_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.FlightControlMessage.NoFlyZoneFileInfoOrBuilder
        public ByteString getFileMd5Bytes() {
            Object obj = this.fileMd5_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.fileMd5_ = byteStringCopyFromUtf8;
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
            if (!GeneratedMessageV3.isStringEmpty(this.countryCode_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.countryCode_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.fileMd5_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.fileMd5_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.countryCode_)) {
                iComputeStringSize = GeneratedMessageV3.computeStringSize(1, this.countryCode_) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.fileMd5_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.fileMd5_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NoFlyZoneFileInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            NoFlyZoneFileInfo noFlyZoneFileInfo = (NoFlyZoneFileInfo) obj;
            return getCountryCode().equals(noFlyZoneFileInfo.getCountryCode()) && getFileMd5().equals(noFlyZoneFileInfo.getFileMd5()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) noFlyZoneFileInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getFileMd5().hashCode() + ((((getCountryCode().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5977newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5976toBuilder() {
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
        public Builder m5973newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<NoFlyZoneFileInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NoFlyZoneFileInfo m5979getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$NoFlyZoneFileInfoOrBuilder.class */
    public interface NoFlyZoneFileInfoOrBuilder extends MessageOrBuilder {
        String getCountryCode();

        ByteString getCountryCodeBytes();

        String getFileMd5();

        ByteString getFileMd5Bytes();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$RTKAuthInfo.class */
    public static final class RTKAuthInfo extends GeneratedMessageV3 implements RTKAuthInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int ACCOUNT_FIELD_NUMBER = 1;
        public static final int PASSWORD_FIELD_NUMBER = 2;
        public static final int DEVICEID_FIELD_NUMBER = 3;
        public static final int DEVICETYPE_FIELD_NUMBER = 4;
        private static final RTKAuthInfo DEFAULT_INSTANCE = new RTKAuthInfo();
        private static final Parser<RTKAuthInfo> PARSER = new AbstractParser<RTKAuthInfo>() { // from class: autel.protocol.FlightControlMessage.RTKAuthInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public RTKAuthInfo m6027parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new RTKAuthInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private volatile Object account_;
        private volatile Object password_;
        private volatile Object deviceId_;
        private volatile Object deviceType_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$RTKAuthInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RTKAuthInfoOrBuilder {
            private Object account_;
            private Object password_;
            private Object deviceId_;
            private Object deviceType_;

            public static final Descriptors.Descriptor getDescriptor() {
                return FlightControlMessage.internal_static_autel_protocol_RTKAuthInfo_descriptor;
            }

            private Builder() {
                this.account_ = "";
                this.password_ = "";
                this.deviceId_ = "";
                this.deviceType_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.account_ = "";
                this.password_ = "";
                this.deviceId_ = "";
                this.deviceType_ = "";
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return FlightControlMessage.internal_static_autel_protocol_RTKAuthInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(RTKAuthInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6060clear() {
                super.clear();
                this.account_ = "";
                this.password_ = "";
                this.deviceId_ = "";
                this.deviceType_ = "";
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return FlightControlMessage.internal_static_autel_protocol_RTKAuthInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RTKAuthInfo m6062getDefaultInstanceForType() {
                return RTKAuthInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RTKAuthInfo m6059build() throws UninitializedMessageException {
                RTKAuthInfo rTKAuthInfoM6058buildPartial = m6058buildPartial();
                if (rTKAuthInfoM6058buildPartial.isInitialized()) {
                    return rTKAuthInfoM6058buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(rTKAuthInfoM6058buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public RTKAuthInfo m6058buildPartial() {
                RTKAuthInfo rTKAuthInfo = new RTKAuthInfo(this);
                rTKAuthInfo.account_ = this.account_;
                rTKAuthInfo.password_ = this.password_;
                rTKAuthInfo.deviceId_ = this.deviceId_;
                rTKAuthInfo.deviceType_ = this.deviceType_;
                onBuilt();
                return rTKAuthInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6065clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6049setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6048clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6047clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6046setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6045addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6054mergeFrom(Message message) {
                if (message instanceof RTKAuthInfo) {
                    return mergeFrom((RTKAuthInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(RTKAuthInfo rTKAuthInfo) {
                if (rTKAuthInfo == RTKAuthInfo.getDefaultInstance()) {
                    return this;
                }
                if (!rTKAuthInfo.getAccount().isEmpty()) {
                    this.account_ = rTKAuthInfo.account_;
                    onChanged();
                }
                if (!rTKAuthInfo.getPassword().isEmpty()) {
                    this.password_ = rTKAuthInfo.password_;
                    onChanged();
                }
                if (!rTKAuthInfo.getDeviceId().isEmpty()) {
                    this.deviceId_ = rTKAuthInfo.deviceId_;
                    onChanged();
                }
                if (!rTKAuthInfo.getDeviceType().isEmpty()) {
                    this.deviceType_ = rTKAuthInfo.deviceType_;
                    onChanged();
                }
                m6043mergeUnknownFields(((GeneratedMessageV3) rTKAuthInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6063mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                RTKAuthInfo rTKAuthInfo = null;
                try {
                    try {
                        rTKAuthInfo = (RTKAuthInfo) RTKAuthInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw rTKAuthInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((RTKAuthInfo) null);
                    }
                }
            }

            @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
            public String getAccount() {
                Object obj = this.account_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.account_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
            public ByteString getAccountBytes() {
                Object obj = this.account_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.account_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setAccount(String str) {
                str.getClass();
                this.account_ = str;
                onChanged();
                return this;
            }

            public Builder clearAccount() {
                this.account_ = RTKAuthInfo.getDefaultInstance().getAccount();
                onChanged();
                return this;
            }

            public Builder setAccountBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.account_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
            public String getPassword() {
                Object obj = this.password_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.password_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
            public ByteString getPasswordBytes() {
                Object obj = this.password_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.password_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setPassword(String str) {
                str.getClass();
                this.password_ = str;
                onChanged();
                return this;
            }

            public Builder clearPassword() {
                this.password_ = RTKAuthInfo.getDefaultInstance().getPassword();
                onChanged();
                return this;
            }

            public Builder setPasswordBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.password_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
            public String getDeviceId() {
                Object obj = this.deviceId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.deviceId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
            public ByteString getDeviceIdBytes() {
                Object obj = this.deviceId_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDeviceId(String str) {
                str.getClass();
                this.deviceId_ = str;
                onChanged();
                return this;
            }

            public Builder clearDeviceId() {
                this.deviceId_ = RTKAuthInfo.getDefaultInstance().getDeviceId();
                onChanged();
                return this;
            }

            public Builder setDeviceIdBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.deviceId_ = byteString;
                onChanged();
                return this;
            }

            @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
            public String getDeviceType() {
                Object obj = this.deviceType_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.deviceType_ = stringUtf8;
                return stringUtf8;
            }

            @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
            public ByteString getDeviceTypeBytes() {
                Object obj = this.deviceType_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceType_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            public Builder setDeviceType(String str) {
                str.getClass();
                this.deviceType_ = str;
                onChanged();
                return this;
            }

            public Builder clearDeviceType() {
                this.deviceType_ = RTKAuthInfo.getDefaultInstance().getDeviceType();
                onChanged();
                return this;
            }

            public Builder setDeviceTypeBytes(ByteString byteString) {
                byteString.getClass();
                GeneratedMessageV3.checkByteStringIsUtf8(byteString);
                this.deviceType_ = byteString;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6044setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6043mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private RTKAuthInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private RTKAuthInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.account_ = "";
            this.password_ = "";
            this.deviceId_ = "";
            this.deviceType_ = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private RTKAuthInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.account_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                this.password_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 26) {
                                this.deviceId_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 34) {
                                this.deviceType_ = codedInputStream.readStringRequireUtf8();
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
            return FlightControlMessage.internal_static_autel_protocol_RTKAuthInfo_descriptor;
        }

        public static RTKAuthInfo parseFrom(ByteBuffer byteBuffer) {
            return (RTKAuthInfo) PARSER.parseFrom(byteBuffer);
        }

        public static RTKAuthInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (RTKAuthInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static RTKAuthInfo parseFrom(ByteString byteString) {
            return (RTKAuthInfo) PARSER.parseFrom(byteString);
        }

        public static RTKAuthInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (RTKAuthInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static RTKAuthInfo parseFrom(byte[] bArr) {
            return (RTKAuthInfo) PARSER.parseFrom(bArr);
        }

        public static RTKAuthInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (RTKAuthInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static RTKAuthInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static RTKAuthInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RTKAuthInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static RTKAuthInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static RTKAuthInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static RTKAuthInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6023toBuilder();
        }

        public static Builder newBuilder(RTKAuthInfo rTKAuthInfo) {
            return DEFAULT_INSTANCE.m6023toBuilder().mergeFrom(rTKAuthInfo);
        }

        public static RTKAuthInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RTKAuthInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new RTKAuthInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return FlightControlMessage.internal_static_autel_protocol_RTKAuthInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(RTKAuthInfo.class, Builder.class);
        }

        @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
        public String getAccount() {
            Object obj = this.account_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.account_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
        public ByteString getAccountBytes() {
            Object obj = this.account_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.account_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
        public String getPassword() {
            Object obj = this.password_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.password_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
        public ByteString getPasswordBytes() {
            Object obj = this.password_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.password_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
        public String getDeviceId() {
            Object obj = this.deviceId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
        public ByteString getDeviceIdBytes() {
            Object obj = this.deviceId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
        public String getDeviceType() {
            Object obj = this.deviceType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceType_ = stringUtf8;
            return stringUtf8;
        }

        @Override // autel.protocol.FlightControlMessage.RTKAuthInfoOrBuilder
        public ByteString getDeviceTypeBytes() {
            Object obj = this.deviceType_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceType_ = byteStringCopyFromUtf8;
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
            if (!GeneratedMessageV3.isStringEmpty(this.account_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.account_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.password_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.password_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.deviceId_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.deviceId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.deviceType_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.deviceType_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = 0;
            if (!GeneratedMessageV3.isStringEmpty(this.account_)) {
                iComputeStringSize = GeneratedMessageV3.computeStringSize(1, this.account_) + 0;
            }
            if (!GeneratedMessageV3.isStringEmpty(this.password_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.password_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.deviceId_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.deviceId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.deviceType_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.deviceType_);
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeStringSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RTKAuthInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            RTKAuthInfo rTKAuthInfo = (RTKAuthInfo) obj;
            return getAccount().equals(rTKAuthInfo.getAccount()) && getPassword().equals(rTKAuthInfo.getPassword()) && getDeviceId().equals(rTKAuthInfo.getDeviceId()) && getDeviceType().equals(rTKAuthInfo.getDeviceType()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) rTKAuthInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getDeviceType().hashCode() + ((((getDeviceId().hashCode() + ((((getPassword().hashCode() + ((((getAccount().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6024newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6023toBuilder() {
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
        public Builder m6020newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<RTKAuthInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public RTKAuthInfo m6026getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/FlightControlMessage$RTKAuthInfoOrBuilder.class */
    public interface RTKAuthInfoOrBuilder extends MessageOrBuilder {
        String getAccount();

        ByteString getAccountBytes();

        String getPassword();

        ByteString getPasswordBytes();

        String getDeviceId();

        ByteString getDeviceIdBytes();

        String getDeviceType();

        ByteString getDeviceTypeBytes();
    }

    private FlightControlMessage() {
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
        internal_static_autel_protocol_DroneAttitude_descriptor = descriptor2;
        internal_static_autel_protocol_DroneAttitude_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Pitch", "Roll", "Yaw"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_NoFlyZoneFileInfo_descriptor = descriptor3;
        internal_static_autel_protocol_NoFlyZoneFileInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"CountryCode", "FileMd5"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_RTKAuthInfo_descriptor = descriptor4;
        internal_static_autel_protocol_RTKAuthInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Account", "Password", "DeviceId", "DeviceType"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_DroneCommonParamSet_descriptor = descriptor5;
        internal_static_autel_protocol_DroneCommonParamSet_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"SupportRTK", "BeginMode", "GearLevel", "LostAction", "MaxHeight", "MaxRange", "BackHeight", "BatLowWarningValue", "BatSeriousWarningValue", "AttiAllowFly", "MagErrorAllowFly"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_autel_protocol_HomeLocation_descriptor = descriptor6;
        internal_static_autel_protocol_HomeLocation_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Latitude", "Longitude", "Height", "Type"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_autel_protocol_DroneLedStatus_descriptor = descriptor7;
        internal_static_autel_protocol_DroneLedStatus_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"LedType", "Ledstatus"});
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_autel_protocol_DroneAllLedStatus_descriptor = descriptor8;
        internal_static_autel_protocol_DroneAllLedStatus_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"LedsStatus", "NightLedStatus"});
    }
}
