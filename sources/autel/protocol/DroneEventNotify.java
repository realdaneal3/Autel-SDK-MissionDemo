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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneEventNotify.class */
public final class DroneEventNotify {
    private static final Descriptors.Descriptor internal_static_autel_protocol_EventInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_EventInfo_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0016DroneEventNotify.proto\u0012\u000eautel.protocol\"]\n\tEventInfo\u0012\u0016\n\u000ecomponent_type\u0018\u0001 \u0001(\u0005\u0012\u0014\n\fcomponent_id\u0018\u0002 \u0001(\u0005\u0012\u0010\n\bpriority\u0018\u0003 \u0001(\u0005\u0012\u0010\n\bevent_id\u0018\u0004 \u0001(\u0005*¶\u0001\n\u0014DRONE_EVENT_PRIORITY\u0012 \n\u001cDRONE_EVENT_PRIORITY_UNKNOWN\u0010��\u0012\u001d\n\u0019DRONE_EVENT_PRIORITY_HINT\u0010\u0001\u0012!\n\u001dDRONE_EVENT_PRIORITY_CRITICAL\u0010\u0002\u0012\"\n\u001eDRONE_EVENT_PRIORITY_EMERGENCY\u0010\u0003\u0012\u0016\n\u0012DRONE_EVENT_NORMAL\u0010\u0004*U\n\u0010DRONE_EVENT_ENUM\u0012\u0017\n\u0013DRONE_EVENT_UNKNOWN\u0010��\u0012(\n#EVENT_CLICK_BATTERY_CONNECT_CONFIRM\u0010\u0081\u0012b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneEventNotify$DRONE_EVENT_ENUM.class */
    public enum DRONE_EVENT_ENUM implements ProtocolMessageEnum {
        DRONE_EVENT_UNKNOWN(0),
        EVENT_CLICK_BATTERY_CONNECT_CONFIRM(EVENT_CLICK_BATTERY_CONNECT_CONFIRM_VALUE),
        UNRECOGNIZED(-1);

        public static final int DRONE_EVENT_UNKNOWN_VALUE = 0;
        public static final int EVENT_CLICK_BATTERY_CONNECT_CONFIRM_VALUE = 2305;
        private static final Internal.EnumLiteMap<DRONE_EVENT_ENUM> internalValueMap = new Internal.EnumLiteMap<DRONE_EVENT_ENUM>() { // from class: autel.protocol.DroneEventNotify.DRONE_EVENT_ENUM.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_EVENT_ENUM m5645findValueByNumber(int i) {
                return DRONE_EVENT_ENUM.forNumber(i);
            }
        };
        private static final DRONE_EVENT_ENUM[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_EVENT_ENUM valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_EVENT_ENUM forNumber(int i) {
            if (i == 0) {
                return DRONE_EVENT_UNKNOWN;
            }
            if (i != 2305) {
                return null;
            }
            return EVENT_CLICK_BATTERY_CONNECT_CONFIRM;
        }

        public static Internal.EnumLiteMap<DRONE_EVENT_ENUM> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DroneEventNotify.getDescriptor().getEnumTypes().get(1);
        }

        public static DRONE_EVENT_ENUM valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_EVENT_ENUM(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneEventNotify$DRONE_EVENT_PRIORITY.class */
    public enum DRONE_EVENT_PRIORITY implements ProtocolMessageEnum {
        DRONE_EVENT_PRIORITY_UNKNOWN(0),
        DRONE_EVENT_PRIORITY_HINT(1),
        DRONE_EVENT_PRIORITY_CRITICAL(2),
        DRONE_EVENT_PRIORITY_EMERGENCY(3),
        DRONE_EVENT_NORMAL(4),
        UNRECOGNIZED(-1);

        public static final int DRONE_EVENT_PRIORITY_UNKNOWN_VALUE = 0;
        public static final int DRONE_EVENT_PRIORITY_HINT_VALUE = 1;
        public static final int DRONE_EVENT_PRIORITY_CRITICAL_VALUE = 2;
        public static final int DRONE_EVENT_PRIORITY_EMERGENCY_VALUE = 3;
        public static final int DRONE_EVENT_NORMAL_VALUE = 4;
        private static final Internal.EnumLiteMap<DRONE_EVENT_PRIORITY> internalValueMap = new Internal.EnumLiteMap<DRONE_EVENT_PRIORITY>() { // from class: autel.protocol.DroneEventNotify.DRONE_EVENT_PRIORITY.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public DRONE_EVENT_PRIORITY m5647findValueByNumber(int i) {
                return DRONE_EVENT_PRIORITY.forNumber(i);
            }
        };
        private static final DRONE_EVENT_PRIORITY[] VALUES = values();
        private final int value;

        @Deprecated
        public static DRONE_EVENT_PRIORITY valueOf(int i) {
            return forNumber(i);
        }

        public static DRONE_EVENT_PRIORITY forNumber(int i) {
            switch (i) {
                case 0:
                    return DRONE_EVENT_PRIORITY_UNKNOWN;
                case 1:
                    return DRONE_EVENT_PRIORITY_HINT;
                case 2:
                    return DRONE_EVENT_PRIORITY_CRITICAL;
                case 3:
                    return DRONE_EVENT_PRIORITY_EMERGENCY;
                case 4:
                    return DRONE_EVENT_NORMAL;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DRONE_EVENT_PRIORITY> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) DroneEventNotify.getDescriptor().getEnumTypes().get(0);
        }

        public static DRONE_EVENT_PRIORITY valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        DRONE_EVENT_PRIORITY(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneEventNotify$EventInfo.class */
    public static final class EventInfo extends GeneratedMessageV3 implements EventInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int COMPONENT_TYPE_FIELD_NUMBER = 1;
        public static final int COMPONENT_ID_FIELD_NUMBER = 2;
        public static final int PRIORITY_FIELD_NUMBER = 3;
        public static final int EVENT_ID_FIELD_NUMBER = 4;
        private static final EventInfo DEFAULT_INSTANCE = new EventInfo();
        private static final Parser<EventInfo> PARSER = new AbstractParser<EventInfo>() { // from class: autel.protocol.DroneEventNotify.EventInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public EventInfo m5656parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new EventInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private int componentType_;
        private int componentId_;
        private int priority_;
        private int eventId_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneEventNotify$EventInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements EventInfoOrBuilder {
            private int componentType_;
            private int componentId_;
            private int priority_;
            private int eventId_;

            public static final Descriptors.Descriptor getDescriptor() {
                return DroneEventNotify.internal_static_autel_protocol_EventInfo_descriptor;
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
                return DroneEventNotify.internal_static_autel_protocol_EventInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(EventInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5689clear() {
                super.clear();
                this.componentType_ = 0;
                this.componentId_ = 0;
                this.priority_ = 0;
                this.eventId_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return DroneEventNotify.internal_static_autel_protocol_EventInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public EventInfo m5691getDefaultInstanceForType() {
                return EventInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public EventInfo m5688build() throws UninitializedMessageException {
                EventInfo eventInfoM5687buildPartial = m5687buildPartial();
                if (eventInfoM5687buildPartial.isInitialized()) {
                    return eventInfoM5687buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(eventInfoM5687buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public EventInfo m5687buildPartial() {
                EventInfo eventInfo = new EventInfo(this);
                eventInfo.componentType_ = this.componentType_;
                eventInfo.componentId_ = this.componentId_;
                eventInfo.priority_ = this.priority_;
                eventInfo.eventId_ = this.eventId_;
                onBuilt();
                return eventInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5694clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5678setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5677clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5676clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5675setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5674addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5683mergeFrom(Message message) {
                if (message instanceof EventInfo) {
                    return mergeFrom((EventInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(EventInfo eventInfo) {
                if (eventInfo == EventInfo.getDefaultInstance()) {
                    return this;
                }
                if (eventInfo.getComponentType() != 0) {
                    setComponentType(eventInfo.getComponentType());
                }
                if (eventInfo.getComponentId() != 0) {
                    setComponentId(eventInfo.getComponentId());
                }
                if (eventInfo.getPriority() != 0) {
                    setPriority(eventInfo.getPriority());
                }
                if (eventInfo.getEventId() != 0) {
                    setEventId(eventInfo.getEventId());
                }
                m5672mergeUnknownFields(((GeneratedMessageV3) eventInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5692mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                EventInfo eventInfo = null;
                try {
                    try {
                        eventInfo = (EventInfo) EventInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw eventInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((EventInfo) null);
                    }
                }
            }

            @Override // autel.protocol.DroneEventNotify.EventInfoOrBuilder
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

            @Override // autel.protocol.DroneEventNotify.EventInfoOrBuilder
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

            @Override // autel.protocol.DroneEventNotify.EventInfoOrBuilder
            public int getPriority() {
                return this.priority_;
            }

            public Builder setPriority(int i) {
                this.priority_ = i;
                onChanged();
                return this;
            }

            public Builder clearPriority() {
                this.priority_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.DroneEventNotify.EventInfoOrBuilder
            public int getEventId() {
                return this.eventId_;
            }

            public Builder setEventId(int i) {
                this.eventId_ = i;
                onChanged();
                return this;
            }

            public Builder clearEventId() {
                this.eventId_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5673setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5672mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private EventInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private EventInfo() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private EventInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.componentType_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.componentId_ = codedInputStream.readInt32();
                            } else if (tag == 24) {
                                this.priority_ = codedInputStream.readInt32();
                            } else if (tag == 32) {
                                this.eventId_ = codedInputStream.readInt32();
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
            return DroneEventNotify.internal_static_autel_protocol_EventInfo_descriptor;
        }

        public static EventInfo parseFrom(ByteBuffer byteBuffer) {
            return (EventInfo) PARSER.parseFrom(byteBuffer);
        }

        public static EventInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (EventInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static EventInfo parseFrom(ByteString byteString) {
            return (EventInfo) PARSER.parseFrom(byteString);
        }

        public static EventInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (EventInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static EventInfo parseFrom(byte[] bArr) {
            return (EventInfo) PARSER.parseFrom(bArr);
        }

        public static EventInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (EventInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static EventInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static EventInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static EventInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static EventInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static EventInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static EventInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5652toBuilder();
        }

        public static Builder newBuilder(EventInfo eventInfo) {
            return DEFAULT_INSTANCE.m5652toBuilder().mergeFrom(eventInfo);
        }

        public static EventInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<EventInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new EventInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return DroneEventNotify.internal_static_autel_protocol_EventInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(EventInfo.class, Builder.class);
        }

        @Override // autel.protocol.DroneEventNotify.EventInfoOrBuilder
        public int getComponentType() {
            return this.componentType_;
        }

        @Override // autel.protocol.DroneEventNotify.EventInfoOrBuilder
        public int getComponentId() {
            return this.componentId_;
        }

        @Override // autel.protocol.DroneEventNotify.EventInfoOrBuilder
        public int getPriority() {
            return this.priority_;
        }

        @Override // autel.protocol.DroneEventNotify.EventInfoOrBuilder
        public int getEventId() {
            return this.eventId_;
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
            int i3 = this.priority_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            int i4 = this.eventId_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(4, i4);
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
            int i4 = this.priority_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int i5 = this.eventId_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i5) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EventInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            EventInfo eventInfo = (EventInfo) obj;
            return getComponentType() == eventInfo.getComponentType() && getComponentId() == eventInfo.getComponentId() && getPriority() == eventInfo.getPriority() && getEventId() == eventInfo.getEventId() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) eventInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getEventId() + ((((getPriority() + ((((getComponentId() + ((((getComponentType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5653newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5652toBuilder() {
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
        public Builder m5649newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<EventInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public EventInfo m5655getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/DroneEventNotify$EventInfoOrBuilder.class */
    public interface EventInfoOrBuilder extends MessageOrBuilder {
        int getComponentType();

        int getComponentId();

        int getPriority();

        int getEventId();
    }

    private DroneEventNotify() {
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
        internal_static_autel_protocol_EventInfo_descriptor = descriptor2;
        internal_static_autel_protocol_EventInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ComponentType", "ComponentId", "Priority", "EventId"});
    }
}
