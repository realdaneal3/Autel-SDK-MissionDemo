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
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint.class */
public final class MissionWaypoint {
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionWaypointStatusReportNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionWaypointStatusReportNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionWaypointBreakRsp_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionWaypointBreakRsp_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionWaypointGUID_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionWaypointGUID_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionInterestPointStartMsg_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionInterestPointStartMsg_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionInterestPointStatusReportNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionInterestPointStatusReportNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionInterestPointInfoNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionInterestPointInfoNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionInterestPointCreatePointMsg_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionInterestPointCreatePointMsg_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionInterestPointCreatePointRsp_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionInterestPointCreatePointRsp_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionSwarmUploadFileNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionSwarmUploadFileNtfy_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionSwarmInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionSwarmInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_autel_protocol_MissionSwarmStatusNtfy_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_autel_protocol_MissionSwarmStatusNtfy_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0015MissionWaypoint.proto\u0012\u000eautel.protocol\"\u0096\u0002\n\u001fMissionWaypointStatusReportNtfy\u0012\u0011\n\ttimestamp\u0018\u0001 \u0001(\u0004\u0012\u0012\n\nmission_id\u0018\u0002 \u0001(\u0005\u0012\u000e\n\u0006wp_seq\u0018\u0003 \u0001(\r\u0012\u0017\n\u000fremain_distance\u0018\u0004 \u0001(\r\u0012\u0014\n\fmission_type\u0018\u0005 \u0001(\r\u0012\u0011\n\tphoto_num\u0018\u0006 \u0001(\r\u0012\u0013\n\u000bremain_time\u0018\u0007 \u0001(\r\u0012\u000e\n\u0006status\u0018\b \u0001(\r\u0012\f\n\u0004guid\u0018\t \u0001(\u0005\u0012\u000f\n\u0007percent\u0018\n \u0001(\u0005\u0012\u000f\n\u0007arrived\u0018\u000b \u0001(\r\u0012\u0012\n\naction_seq\u0018\f \u0001(\r\u0012\u0011\n\tspeed_set\u0018\r \u0001(\u0005\"§\u0001\n\u0017MissionWaypointBreakRsp\u0012\u0012\n\nmission_id\u0018\u0001 \u0001(\u0005\u0012\u0014\n\fexecuteIndex\u0018\u0002 \u0001(\u0005\u0012\u0014\n\fmission_type\u0018\u0003 \u0001(\u0005\u0012\u000b\n\u0003lat\u0018\u0004 \u0001(\u0005\u0012\u000b\n\u0003lon\u0018\u0005 \u0001(\u0005\u0012\u000b\n\u0003alt\u0018\u0006 \u0001(\u0005\u0012\u000e\n\u0006status\u0018\u0007 \u0001(\u0005\u0012\u0015\n\rexecuteStatus\u0018\b \u0001(\u0005\"#\n\u0013MissionWaypointGUID\u0012\f\n\u0004guid\u0018\u0001 \u0001(\u0005\"\u0099\u0001\n\u001cMissionInterestPointStartMsg\u0012\u0010\n\blatitude\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tlongitude\u0018\u0002 \u0001(\u0005\u0012\u0010\n\baltitude\u0018\u0003 \u0001(\u0005\u0012\u0013\n\u000bmissionType\u0018\u0004 \u0001(\u0005\u0012\r\n\u0005speed\u0018\u0005 \u0001(\u0005\u0012\u000e\n\u0006radius\u0018\u0006 \u0001(\u0005\u0012\u000e\n\u0006req_id\u0018\u0007 \u0001(\u0005\"²\u0001\n$MissionInterestPointStatusReportNtfy\u0012\u0011\n\ttimestamp\u0018\u0001 \u0001(\u0004\u0012\u0012\n\nmission_id\u0018\u0002 \u0001(\u0005\u0012\u0017\n\u000fremain_distance\u0018\u0003 \u0001(\u0005\u0012\u0013\n\u000bremain_time\u0018\u0004 \u0001(\u0005\u0012\u0014\n\fmission_type\u0018\u0005 \u0001(\u0005\u0012\u000f\n\u0007percent\u0018\u0006 \u0001(\u0005\u0012\u000e\n\u0006status\u0018\u0007 \u0001(\u0005\"u\n\u001cMissionInterestPointInfoNtfy\u0012\u000e\n\u0006req_id\u0018\u0001 \u0001(\u0005\u0012\u000e\n\u0006status\u0018\u0002 \u0001(\u0005\u0012\u0010\n\blatitude\u0018\u0003 \u0001(\u0001\u0012\u0011\n\tlongitude\u0018\u0004 \u0001(\u0001\u0012\u0010\n\baltitude\u0018\u0005 \u0001(\u0001\"e\n\"MissionInterestPointCreatePointMsg\u0012\u000f\n\u0007start_x\u0018\u0001 \u0001(\u0002\u0012\u000f\n\u0007start_y\u0018\u0002 \u0001(\u0002\u0012\r\n\u0005width\u0018\u0003 \u0001(\u0002\u0012\u000e\n\u0006height\u0018\u0004 \u0001(\u0002\"[\n\"MissionInterestPointCreatePointRsp\u0012\u0010\n\blatitude\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tlongitude\u0018\u0002 \u0001(\u0005\u0012\u0010\n\baltitude\u0018\u0003 \u0001(\u0005\"X\n\u001aMissionSwarmUploadFileNtfy\u0012\u0012\n\nmission_id\u0018\u0001 \u0001(\u0005\u0012\u0011\n\tfile_type\u0018\u0002 \u0001(\u0005\u0012\u0013\n\u000bresult_code\u0018\u0003 \u0001(\u0005\":\n\u0010MissionSwarmInfo\u0012\u0012\n\nmission_id\u0018\u0001 \u0001(\u0005\u0012\u0012\n\nstart_time\u0018\u0002 \u0001(\u0005\"\u0087\u0001\n\u0016MissionSwarmStatusNtfy\u0012\u0018\n\u0010task_point_index\u0018\u0001 \u0001(\u0005\u0012\u000e\n\u0006status\u0018\u0002 \u0001(\u0005\u0012\u0015\n\rrun_task_type\u0018\u0003 \u0001(\u0005\u0012\u0018\n\u0010task_stage_index\u0018\u0004 \u0001(\u0005\u0012\u0012\n\nmission_id\u0018\u0005 \u0001(\u0005*Û\u0001\n\fMISSION_TYPE\u0012\u0018\n\u0014MISSION_TYPE_UNKNOWN\u0010��\u0012\u0014\n\u0010MISSION_WAYPOINT\u0010\u0001\u0012\u0015\n\u0011MISSION_RECTANGLE\u0010\u0002\u0012\u0013\n\u000fMISSION_POLYGON\u0010\u0003\u0012\u0013\n\u000fMISSION_QBLIQUE\u0010\u0004\u0012\u0015\n\u0011MISSION_RECORDING\u0010\u0005\u0012\u0014\n\u0010MISSION_DELAYSUR\u0010\u0006\u0012\u0011\n\rMISSION_ORBIT\u0010\u0007\u0012\u001a\n\u0016MISSION_INTEREST_POINT\u0010\b*\u0089\u0001\n\u0016MISSION_CURRENT_STATUS\u0012\"\n\u001eMISSION_CURRENT_STATUS_UNKNOWN\u0010��\u0012\u0010\n\fSTATUS_PAUSE\u0010\u0001\u0012\u000e\n\nSTATUS_RUN\u0010\u0002\u0012\u0011\n\rSTATUS_FINISH\u0010\u0003\u0012\u0016\n\u0012STATUS_UNUSUALSTOP\u0010\u0004*\u0082\u0001\n\u0014MISSION_QUERY_STATUS\u0012\u0018\n\u0014QUERY_STATUS_UNKNOWN\u0010��\u0012\u0018\n\u0014STATUS_NONE_EXISTENT\u0010\u0001\u0012\u001a\n\u0016STATUS_NONE_BREAKPOINT\u0010\u0002\u0012\u001a\n\u0016STATUS_HAVE_BREAKPOINT\u0010\u0003*Å\u0001\n\u001bMISSION_INTEREST_POINT_TYPE\u0012'\n#MISSION_INTEREST_POINT_TYPE_UNKNOWN\u0010��\u0012 \n\u001cINTEREST_POINT_TYPE_TOWPARDS\u0010\u0001\u0012\u001c\n\u0018INTEREST_POINT_TYPE_LOCK\u0010\u0002\u0012\u001e\n\u001aINTEREST_POINT_TYPE_FLY_TO\u0010\u0003\u0012\u001d\n\u0019INTEREST_POINT_TYPE_ORBIT\u0010\u0004b\u0006proto3"}, new Descriptors.FileDescriptor[0]);

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MISSION_CURRENT_STATUS.class */
    public enum MISSION_CURRENT_STATUS implements ProtocolMessageEnum {
        MISSION_CURRENT_STATUS_UNKNOWN(0),
        STATUS_PAUSE(1),
        STATUS_RUN(2),
        STATUS_FINISH(3),
        STATUS_UNUSUALSTOP(4),
        UNRECOGNIZED(-1);

        public static final int MISSION_CURRENT_STATUS_UNKNOWN_VALUE = 0;
        public static final int STATUS_PAUSE_VALUE = 1;
        public static final int STATUS_RUN_VALUE = 2;
        public static final int STATUS_FINISH_VALUE = 3;
        public static final int STATUS_UNUSUALSTOP_VALUE = 4;
        private static final Internal.EnumLiteMap<MISSION_CURRENT_STATUS> internalValueMap = new Internal.EnumLiteMap<MISSION_CURRENT_STATUS>() { // from class: autel.protocol.MissionWaypoint.MISSION_CURRENT_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public MISSION_CURRENT_STATUS m6367findValueByNumber(int i) {
                return MISSION_CURRENT_STATUS.forNumber(i);
            }
        };
        private static final MISSION_CURRENT_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static MISSION_CURRENT_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static MISSION_CURRENT_STATUS forNumber(int i) {
            switch (i) {
                case 0:
                    return MISSION_CURRENT_STATUS_UNKNOWN;
                case 1:
                    return STATUS_PAUSE;
                case 2:
                    return STATUS_RUN;
                case 3:
                    return STATUS_FINISH;
                case 4:
                    return STATUS_UNUSUALSTOP;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<MISSION_CURRENT_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) MissionWaypoint.getDescriptor().getEnumTypes().get(1);
        }

        public static MISSION_CURRENT_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        MISSION_CURRENT_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MISSION_INTEREST_POINT_TYPE.class */
    public enum MISSION_INTEREST_POINT_TYPE implements ProtocolMessageEnum {
        MISSION_INTEREST_POINT_TYPE_UNKNOWN(0),
        INTEREST_POINT_TYPE_TOWPARDS(1),
        INTEREST_POINT_TYPE_LOCK(2),
        INTEREST_POINT_TYPE_FLY_TO(3),
        INTEREST_POINT_TYPE_ORBIT(4),
        UNRECOGNIZED(-1);

        public static final int MISSION_INTEREST_POINT_TYPE_UNKNOWN_VALUE = 0;
        public static final int INTEREST_POINT_TYPE_TOWPARDS_VALUE = 1;
        public static final int INTEREST_POINT_TYPE_LOCK_VALUE = 2;
        public static final int INTEREST_POINT_TYPE_FLY_TO_VALUE = 3;
        public static final int INTEREST_POINT_TYPE_ORBIT_VALUE = 4;
        private static final Internal.EnumLiteMap<MISSION_INTEREST_POINT_TYPE> internalValueMap = new Internal.EnumLiteMap<MISSION_INTEREST_POINT_TYPE>() { // from class: autel.protocol.MissionWaypoint.MISSION_INTEREST_POINT_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public MISSION_INTEREST_POINT_TYPE m6369findValueByNumber(int i) {
                return MISSION_INTEREST_POINT_TYPE.forNumber(i);
            }
        };
        private static final MISSION_INTEREST_POINT_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static MISSION_INTEREST_POINT_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static MISSION_INTEREST_POINT_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return MISSION_INTEREST_POINT_TYPE_UNKNOWN;
                case 1:
                    return INTEREST_POINT_TYPE_TOWPARDS;
                case 2:
                    return INTEREST_POINT_TYPE_LOCK;
                case 3:
                    return INTEREST_POINT_TYPE_FLY_TO;
                case 4:
                    return INTEREST_POINT_TYPE_ORBIT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<MISSION_INTEREST_POINT_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) MissionWaypoint.getDescriptor().getEnumTypes().get(3);
        }

        public static MISSION_INTEREST_POINT_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        MISSION_INTEREST_POINT_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MISSION_QUERY_STATUS.class */
    public enum MISSION_QUERY_STATUS implements ProtocolMessageEnum {
        QUERY_STATUS_UNKNOWN(0),
        STATUS_NONE_EXISTENT(1),
        STATUS_NONE_BREAKPOINT(2),
        STATUS_HAVE_BREAKPOINT(3),
        UNRECOGNIZED(-1);

        public static final int QUERY_STATUS_UNKNOWN_VALUE = 0;
        public static final int STATUS_NONE_EXISTENT_VALUE = 1;
        public static final int STATUS_NONE_BREAKPOINT_VALUE = 2;
        public static final int STATUS_HAVE_BREAKPOINT_VALUE = 3;
        private static final Internal.EnumLiteMap<MISSION_QUERY_STATUS> internalValueMap = new Internal.EnumLiteMap<MISSION_QUERY_STATUS>() { // from class: autel.protocol.MissionWaypoint.MISSION_QUERY_STATUS.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public MISSION_QUERY_STATUS m6371findValueByNumber(int i) {
                return MISSION_QUERY_STATUS.forNumber(i);
            }
        };
        private static final MISSION_QUERY_STATUS[] VALUES = values();
        private final int value;

        @Deprecated
        public static MISSION_QUERY_STATUS valueOf(int i) {
            return forNumber(i);
        }

        public static MISSION_QUERY_STATUS forNumber(int i) {
            switch (i) {
                case 0:
                    return QUERY_STATUS_UNKNOWN;
                case 1:
                    return STATUS_NONE_EXISTENT;
                case 2:
                    return STATUS_NONE_BREAKPOINT;
                case 3:
                    return STATUS_HAVE_BREAKPOINT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<MISSION_QUERY_STATUS> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) MissionWaypoint.getDescriptor().getEnumTypes().get(2);
        }

        public static MISSION_QUERY_STATUS valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        MISSION_QUERY_STATUS(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MISSION_TYPE.class */
    public enum MISSION_TYPE implements ProtocolMessageEnum {
        MISSION_TYPE_UNKNOWN(0),
        MISSION_WAYPOINT(1),
        MISSION_RECTANGLE(2),
        MISSION_POLYGON(3),
        MISSION_QBLIQUE(4),
        MISSION_RECORDING(5),
        MISSION_DELAYSUR(6),
        MISSION_ORBIT(7),
        MISSION_INTEREST_POINT(8),
        UNRECOGNIZED(-1);

        public static final int MISSION_TYPE_UNKNOWN_VALUE = 0;
        public static final int MISSION_WAYPOINT_VALUE = 1;
        public static final int MISSION_RECTANGLE_VALUE = 2;
        public static final int MISSION_POLYGON_VALUE = 3;
        public static final int MISSION_QBLIQUE_VALUE = 4;
        public static final int MISSION_RECORDING_VALUE = 5;
        public static final int MISSION_DELAYSUR_VALUE = 6;
        public static final int MISSION_ORBIT_VALUE = 7;
        public static final int MISSION_INTEREST_POINT_VALUE = 8;
        private static final Internal.EnumLiteMap<MISSION_TYPE> internalValueMap = new Internal.EnumLiteMap<MISSION_TYPE>() { // from class: autel.protocol.MissionWaypoint.MISSION_TYPE.1
            /* renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public MISSION_TYPE m6373findValueByNumber(int i) {
                return MISSION_TYPE.forNumber(i);
            }
        };
        private static final MISSION_TYPE[] VALUES = values();
        private final int value;

        @Deprecated
        public static MISSION_TYPE valueOf(int i) {
            return forNumber(i);
        }

        public static MISSION_TYPE forNumber(int i) {
            switch (i) {
                case 0:
                    return MISSION_TYPE_UNKNOWN;
                case 1:
                    return MISSION_WAYPOINT;
                case 2:
                    return MISSION_RECTANGLE;
                case 3:
                    return MISSION_POLYGON;
                case 4:
                    return MISSION_QBLIQUE;
                case 5:
                    return MISSION_RECORDING;
                case 6:
                    return MISSION_DELAYSUR;
                case 7:
                    return MISSION_ORBIT;
                case 8:
                    return MISSION_INTEREST_POINT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<MISSION_TYPE> internalGetValueMap() {
            return internalValueMap;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) MissionWaypoint.getDescriptor().getEnumTypes().get(0);
        }

        public static MISSION_TYPE valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        MISSION_TYPE(int i) {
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

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointCreatePointMsg.class */
    public static final class MissionInterestPointCreatePointMsg extends GeneratedMessageV3 implements MissionInterestPointCreatePointMsgOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int START_X_FIELD_NUMBER = 1;
        public static final int START_Y_FIELD_NUMBER = 2;
        public static final int WIDTH_FIELD_NUMBER = 3;
        public static final int HEIGHT_FIELD_NUMBER = 4;
        private static final MissionInterestPointCreatePointMsg DEFAULT_INSTANCE = new MissionInterestPointCreatePointMsg();
        private static final Parser<MissionInterestPointCreatePointMsg> PARSER = new AbstractParser<MissionInterestPointCreatePointMsg>() { // from class: autel.protocol.MissionWaypoint.MissionInterestPointCreatePointMsg.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionInterestPointCreatePointMsg m6382parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionInterestPointCreatePointMsg(codedInputStream, extensionRegistryLite);
            }
        };
        private float startX_;
        private float startY_;
        private float width_;
        private float height_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointCreatePointMsg$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionInterestPointCreatePointMsgOrBuilder {
            private float startX_;
            private float startY_;
            private float width_;
            private float height_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointCreatePointMsg_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointCreatePointMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionInterestPointCreatePointMsg.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6415clear() {
                super.clear();
                this.startX_ = 0.0f;
                this.startY_ = 0.0f;
                this.width_ = 0.0f;
                this.height_ = 0.0f;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointCreatePointMsg_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointCreatePointMsg m6417getDefaultInstanceForType() {
                return MissionInterestPointCreatePointMsg.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointCreatePointMsg m6414build() throws UninitializedMessageException {
                MissionInterestPointCreatePointMsg missionInterestPointCreatePointMsgM6413buildPartial = m6413buildPartial();
                if (missionInterestPointCreatePointMsgM6413buildPartial.isInitialized()) {
                    return missionInterestPointCreatePointMsgM6413buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionInterestPointCreatePointMsgM6413buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointCreatePointMsg m6413buildPartial() {
                MissionInterestPointCreatePointMsg missionInterestPointCreatePointMsg = new MissionInterestPointCreatePointMsg(this);
                missionInterestPointCreatePointMsg.startX_ = this.startX_;
                missionInterestPointCreatePointMsg.startY_ = this.startY_;
                missionInterestPointCreatePointMsg.width_ = this.width_;
                missionInterestPointCreatePointMsg.height_ = this.height_;
                onBuilt();
                return missionInterestPointCreatePointMsg;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6420clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6404setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6403clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6402clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6401setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6400addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6409mergeFrom(Message message) {
                if (message instanceof MissionInterestPointCreatePointMsg) {
                    return mergeFrom((MissionInterestPointCreatePointMsg) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionInterestPointCreatePointMsg missionInterestPointCreatePointMsg) {
                if (missionInterestPointCreatePointMsg == MissionInterestPointCreatePointMsg.getDefaultInstance()) {
                    return this;
                }
                if (missionInterestPointCreatePointMsg.getStartX() != 0.0f) {
                    setStartX(missionInterestPointCreatePointMsg.getStartX());
                }
                if (missionInterestPointCreatePointMsg.getStartY() != 0.0f) {
                    setStartY(missionInterestPointCreatePointMsg.getStartY());
                }
                if (missionInterestPointCreatePointMsg.getWidth() != 0.0f) {
                    setWidth(missionInterestPointCreatePointMsg.getWidth());
                }
                if (missionInterestPointCreatePointMsg.getHeight() != 0.0f) {
                    setHeight(missionInterestPointCreatePointMsg.getHeight());
                }
                m6398mergeUnknownFields(((GeneratedMessageV3) missionInterestPointCreatePointMsg).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6418mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionInterestPointCreatePointMsg missionInterestPointCreatePointMsg = null;
                try {
                    try {
                        missionInterestPointCreatePointMsg = (MissionInterestPointCreatePointMsg) MissionInterestPointCreatePointMsg.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionInterestPointCreatePointMsg.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionInterestPointCreatePointMsg) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointMsgOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointMsgOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointMsgOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointMsgOrBuilder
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
            public final Builder m6399setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6398mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionInterestPointCreatePointMsg(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionInterestPointCreatePointMsg() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private MissionInterestPointCreatePointMsg(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
            return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointCreatePointMsg_descriptor;
        }

        public static MissionInterestPointCreatePointMsg parseFrom(ByteBuffer byteBuffer) {
            return (MissionInterestPointCreatePointMsg) PARSER.parseFrom(byteBuffer);
        }

        public static MissionInterestPointCreatePointMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointCreatePointMsg) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionInterestPointCreatePointMsg parseFrom(ByteString byteString) {
            return (MissionInterestPointCreatePointMsg) PARSER.parseFrom(byteString);
        }

        public static MissionInterestPointCreatePointMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointCreatePointMsg) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionInterestPointCreatePointMsg parseFrom(byte[] bArr) {
            return (MissionInterestPointCreatePointMsg) PARSER.parseFrom(bArr);
        }

        public static MissionInterestPointCreatePointMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointCreatePointMsg) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionInterestPointCreatePointMsg parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionInterestPointCreatePointMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionInterestPointCreatePointMsg parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionInterestPointCreatePointMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionInterestPointCreatePointMsg parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionInterestPointCreatePointMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6378toBuilder();
        }

        public static Builder newBuilder(MissionInterestPointCreatePointMsg missionInterestPointCreatePointMsg) {
            return DEFAULT_INSTANCE.m6378toBuilder().mergeFrom(missionInterestPointCreatePointMsg);
        }

        public static MissionInterestPointCreatePointMsg getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionInterestPointCreatePointMsg> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionInterestPointCreatePointMsg();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointCreatePointMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionInterestPointCreatePointMsg.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointMsgOrBuilder
        public float getStartX() {
            return this.startX_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointMsgOrBuilder
        public float getStartY() {
            return this.startY_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointMsgOrBuilder
        public float getWidth() {
            return this.width_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointMsgOrBuilder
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
            if (!(obj instanceof MissionInterestPointCreatePointMsg)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionInterestPointCreatePointMsg missionInterestPointCreatePointMsg = (MissionInterestPointCreatePointMsg) obj;
            return Float.floatToIntBits(getStartX()) == Float.floatToIntBits(missionInterestPointCreatePointMsg.getStartX()) && Float.floatToIntBits(getStartY()) == Float.floatToIntBits(missionInterestPointCreatePointMsg.getStartY()) && Float.floatToIntBits(getWidth()) == Float.floatToIntBits(missionInterestPointCreatePointMsg.getWidth()) && Float.floatToIntBits(getHeight()) == Float.floatToIntBits(missionInterestPointCreatePointMsg.getHeight()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionInterestPointCreatePointMsg).unknownFields);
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
        public Builder m6379newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6378toBuilder() {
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
        public Builder m6375newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionInterestPointCreatePointMsg> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionInterestPointCreatePointMsg m6381getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointCreatePointMsgOrBuilder.class */
    public interface MissionInterestPointCreatePointMsgOrBuilder extends MessageOrBuilder {
        float getStartX();

        float getStartY();

        float getWidth();

        float getHeight();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointCreatePointRsp.class */
    public static final class MissionInterestPointCreatePointRsp extends GeneratedMessageV3 implements MissionInterestPointCreatePointRspOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int LATITUDE_FIELD_NUMBER = 1;
        public static final int LONGITUDE_FIELD_NUMBER = 2;
        public static final int ALTITUDE_FIELD_NUMBER = 3;
        private static final MissionInterestPointCreatePointRsp DEFAULT_INSTANCE = new MissionInterestPointCreatePointRsp();
        private static final Parser<MissionInterestPointCreatePointRsp> PARSER = new AbstractParser<MissionInterestPointCreatePointRsp>() { // from class: autel.protocol.MissionWaypoint.MissionInterestPointCreatePointRsp.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionInterestPointCreatePointRsp m6429parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionInterestPointCreatePointRsp(codedInputStream, extensionRegistryLite);
            }
        };
        private int latitude_;
        private int longitude_;
        private int altitude_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointCreatePointRsp$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionInterestPointCreatePointRspOrBuilder {
            private int latitude_;
            private int longitude_;
            private int altitude_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointCreatePointRsp_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointCreatePointRsp_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionInterestPointCreatePointRsp.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6462clear() {
                super.clear();
                this.latitude_ = 0;
                this.longitude_ = 0;
                this.altitude_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointCreatePointRsp_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointCreatePointRsp m6464getDefaultInstanceForType() {
                return MissionInterestPointCreatePointRsp.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointCreatePointRsp m6461build() throws UninitializedMessageException {
                MissionInterestPointCreatePointRsp missionInterestPointCreatePointRspM6460buildPartial = m6460buildPartial();
                if (missionInterestPointCreatePointRspM6460buildPartial.isInitialized()) {
                    return missionInterestPointCreatePointRspM6460buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionInterestPointCreatePointRspM6460buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointCreatePointRsp m6460buildPartial() {
                MissionInterestPointCreatePointRsp missionInterestPointCreatePointRsp = new MissionInterestPointCreatePointRsp(this);
                missionInterestPointCreatePointRsp.latitude_ = this.latitude_;
                missionInterestPointCreatePointRsp.longitude_ = this.longitude_;
                missionInterestPointCreatePointRsp.altitude_ = this.altitude_;
                onBuilt();
                return missionInterestPointCreatePointRsp;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6467clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6451setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6450clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6449clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6448setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6447addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6456mergeFrom(Message message) {
                if (message instanceof MissionInterestPointCreatePointRsp) {
                    return mergeFrom((MissionInterestPointCreatePointRsp) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionInterestPointCreatePointRsp missionInterestPointCreatePointRsp) {
                if (missionInterestPointCreatePointRsp == MissionInterestPointCreatePointRsp.getDefaultInstance()) {
                    return this;
                }
                if (missionInterestPointCreatePointRsp.getLatitude() != 0) {
                    setLatitude(missionInterestPointCreatePointRsp.getLatitude());
                }
                if (missionInterestPointCreatePointRsp.getLongitude() != 0) {
                    setLongitude(missionInterestPointCreatePointRsp.getLongitude());
                }
                if (missionInterestPointCreatePointRsp.getAltitude() != 0) {
                    setAltitude(missionInterestPointCreatePointRsp.getAltitude());
                }
                m6445mergeUnknownFields(((GeneratedMessageV3) missionInterestPointCreatePointRsp).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6465mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionInterestPointCreatePointRsp missionInterestPointCreatePointRsp = null;
                try {
                    try {
                        missionInterestPointCreatePointRsp = (MissionInterestPointCreatePointRsp) MissionInterestPointCreatePointRsp.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionInterestPointCreatePointRsp.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionInterestPointCreatePointRsp) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointRspOrBuilder
            public int getLatitude() {
                return this.latitude_;
            }

            public Builder setLatitude(int i) {
                this.latitude_ = i;
                onChanged();
                return this;
            }

            public Builder clearLatitude() {
                this.latitude_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointRspOrBuilder
            public int getLongitude() {
                return this.longitude_;
            }

            public Builder setLongitude(int i) {
                this.longitude_ = i;
                onChanged();
                return this;
            }

            public Builder clearLongitude() {
                this.longitude_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointRspOrBuilder
            public int getAltitude() {
                return this.altitude_;
            }

            public Builder setAltitude(int i) {
                this.altitude_ = i;
                onChanged();
                return this;
            }

            public Builder clearAltitude() {
                this.altitude_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6446setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6445mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionInterestPointCreatePointRsp(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionInterestPointCreatePointRsp() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private MissionInterestPointCreatePointRsp(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.latitude_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.longitude_ = codedInputStream.readInt32();
                                } else if (tag == 24) {
                                    this.altitude_ = codedInputStream.readInt32();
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
            return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointCreatePointRsp_descriptor;
        }

        public static MissionInterestPointCreatePointRsp parseFrom(ByteBuffer byteBuffer) {
            return (MissionInterestPointCreatePointRsp) PARSER.parseFrom(byteBuffer);
        }

        public static MissionInterestPointCreatePointRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointCreatePointRsp) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionInterestPointCreatePointRsp parseFrom(ByteString byteString) {
            return (MissionInterestPointCreatePointRsp) PARSER.parseFrom(byteString);
        }

        public static MissionInterestPointCreatePointRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointCreatePointRsp) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionInterestPointCreatePointRsp parseFrom(byte[] bArr) {
            return (MissionInterestPointCreatePointRsp) PARSER.parseFrom(bArr);
        }

        public static MissionInterestPointCreatePointRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointCreatePointRsp) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionInterestPointCreatePointRsp parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionInterestPointCreatePointRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionInterestPointCreatePointRsp parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionInterestPointCreatePointRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionInterestPointCreatePointRsp parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionInterestPointCreatePointRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6425toBuilder();
        }

        public static Builder newBuilder(MissionInterestPointCreatePointRsp missionInterestPointCreatePointRsp) {
            return DEFAULT_INSTANCE.m6425toBuilder().mergeFrom(missionInterestPointCreatePointRsp);
        }

        public static MissionInterestPointCreatePointRsp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionInterestPointCreatePointRsp> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionInterestPointCreatePointRsp();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointCreatePointRsp_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionInterestPointCreatePointRsp.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointRspOrBuilder
        public int getLatitude() {
            return this.latitude_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointRspOrBuilder
        public int getLongitude() {
            return this.longitude_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointCreatePointRspOrBuilder
        public int getAltitude() {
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
            int i = this.latitude_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.longitude_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.altitude_;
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
            int iComputeInt32Size = 0;
            int i2 = this.latitude_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.longitude_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.altitude_;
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
            if (!(obj instanceof MissionInterestPointCreatePointRsp)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionInterestPointCreatePointRsp missionInterestPointCreatePointRsp = (MissionInterestPointCreatePointRsp) obj;
            return getLatitude() == missionInterestPointCreatePointRsp.getLatitude() && getLongitude() == missionInterestPointCreatePointRsp.getLongitude() && getAltitude() == missionInterestPointCreatePointRsp.getAltitude() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionInterestPointCreatePointRsp).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getAltitude() + ((((getLongitude() + ((((getLatitude() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6426newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6425toBuilder() {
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
        public Builder m6422newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionInterestPointCreatePointRsp> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionInterestPointCreatePointRsp m6428getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointCreatePointRspOrBuilder.class */
    public interface MissionInterestPointCreatePointRspOrBuilder extends MessageOrBuilder {
        int getLatitude();

        int getLongitude();

        int getAltitude();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointInfoNtfy.class */
    public static final class MissionInterestPointInfoNtfy extends GeneratedMessageV3 implements MissionInterestPointInfoNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int REQ_ID_FIELD_NUMBER = 1;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int LATITUDE_FIELD_NUMBER = 3;
        public static final int LONGITUDE_FIELD_NUMBER = 4;
        public static final int ALTITUDE_FIELD_NUMBER = 5;
        private static final MissionInterestPointInfoNtfy DEFAULT_INSTANCE = new MissionInterestPointInfoNtfy();
        private static final Parser<MissionInterestPointInfoNtfy> PARSER = new AbstractParser<MissionInterestPointInfoNtfy>() { // from class: autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionInterestPointInfoNtfy m6476parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionInterestPointInfoNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int reqId_;
        private int status_;
        private double latitude_;
        private double longitude_;
        private double altitude_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointInfoNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionInterestPointInfoNtfyOrBuilder {
            private int reqId_;
            private int status_;
            private double latitude_;
            private double longitude_;
            private double altitude_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointInfoNtfy_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointInfoNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionInterestPointInfoNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6509clear() {
                super.clear();
                this.reqId_ = 0;
                this.status_ = 0;
                this.latitude_ = 0.0d;
                this.longitude_ = 0.0d;
                this.altitude_ = 0.0d;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointInfoNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointInfoNtfy m6511getDefaultInstanceForType() {
                return MissionInterestPointInfoNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointInfoNtfy m6508build() throws UninitializedMessageException {
                MissionInterestPointInfoNtfy missionInterestPointInfoNtfyM6507buildPartial = m6507buildPartial();
                if (missionInterestPointInfoNtfyM6507buildPartial.isInitialized()) {
                    return missionInterestPointInfoNtfyM6507buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionInterestPointInfoNtfyM6507buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointInfoNtfy m6507buildPartial() {
                MissionInterestPointInfoNtfy missionInterestPointInfoNtfy = new MissionInterestPointInfoNtfy(this);
                missionInterestPointInfoNtfy.reqId_ = this.reqId_;
                missionInterestPointInfoNtfy.status_ = this.status_;
                missionInterestPointInfoNtfy.latitude_ = this.latitude_;
                missionInterestPointInfoNtfy.longitude_ = this.longitude_;
                missionInterestPointInfoNtfy.altitude_ = this.altitude_;
                onBuilt();
                return missionInterestPointInfoNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6514clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6498setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6497clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6496clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6495setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6494addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6503mergeFrom(Message message) {
                if (message instanceof MissionInterestPointInfoNtfy) {
                    return mergeFrom((MissionInterestPointInfoNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionInterestPointInfoNtfy missionInterestPointInfoNtfy) {
                if (missionInterestPointInfoNtfy == MissionInterestPointInfoNtfy.getDefaultInstance()) {
                    return this;
                }
                if (missionInterestPointInfoNtfy.getReqId() != 0) {
                    setReqId(missionInterestPointInfoNtfy.getReqId());
                }
                if (missionInterestPointInfoNtfy.getStatus() != 0) {
                    setStatus(missionInterestPointInfoNtfy.getStatus());
                }
                if (missionInterestPointInfoNtfy.getLatitude() != 0.0d) {
                    setLatitude(missionInterestPointInfoNtfy.getLatitude());
                }
                if (missionInterestPointInfoNtfy.getLongitude() != 0.0d) {
                    setLongitude(missionInterestPointInfoNtfy.getLongitude());
                }
                if (missionInterestPointInfoNtfy.getAltitude() != 0.0d) {
                    setAltitude(missionInterestPointInfoNtfy.getAltitude());
                }
                m6492mergeUnknownFields(((GeneratedMessageV3) missionInterestPointInfoNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6512mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionInterestPointInfoNtfy missionInterestPointInfoNtfy = null;
                try {
                    try {
                        missionInterestPointInfoNtfy = (MissionInterestPointInfoNtfy) MissionInterestPointInfoNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionInterestPointInfoNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionInterestPointInfoNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfyOrBuilder
            public int getReqId() {
                return this.reqId_;
            }

            public Builder setReqId(int i) {
                this.reqId_ = i;
                onChanged();
                return this;
            }

            public Builder clearReqId() {
                this.reqId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfyOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfyOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfyOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfyOrBuilder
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
            public final Builder m6493setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6492mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionInterestPointInfoNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionInterestPointInfoNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private MissionInterestPointInfoNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.reqId_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.status_ = codedInputStream.readInt32();
                            } else if (tag == 25) {
                                this.latitude_ = codedInputStream.readDouble();
                            } else if (tag == 33) {
                                this.longitude_ = codedInputStream.readDouble();
                            } else if (tag == 41) {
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
            return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointInfoNtfy_descriptor;
        }

        public static MissionInterestPointInfoNtfy parseFrom(ByteBuffer byteBuffer) {
            return (MissionInterestPointInfoNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static MissionInterestPointInfoNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointInfoNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionInterestPointInfoNtfy parseFrom(ByteString byteString) {
            return (MissionInterestPointInfoNtfy) PARSER.parseFrom(byteString);
        }

        public static MissionInterestPointInfoNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointInfoNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionInterestPointInfoNtfy parseFrom(byte[] bArr) {
            return (MissionInterestPointInfoNtfy) PARSER.parseFrom(bArr);
        }

        public static MissionInterestPointInfoNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointInfoNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionInterestPointInfoNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionInterestPointInfoNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionInterestPointInfoNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionInterestPointInfoNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionInterestPointInfoNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionInterestPointInfoNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6472toBuilder();
        }

        public static Builder newBuilder(MissionInterestPointInfoNtfy missionInterestPointInfoNtfy) {
            return DEFAULT_INSTANCE.m6472toBuilder().mergeFrom(missionInterestPointInfoNtfy);
        }

        public static MissionInterestPointInfoNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionInterestPointInfoNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionInterestPointInfoNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointInfoNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionInterestPointInfoNtfy.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfyOrBuilder
        public int getReqId() {
            return this.reqId_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfyOrBuilder
        public int getStatus() {
            return this.status_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfyOrBuilder
        public double getLatitude() {
            return this.latitude_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfyOrBuilder
        public double getLongitude() {
            return this.longitude_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointInfoNtfyOrBuilder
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
            int i = this.reqId_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.status_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            if (Double.doubleToRawLongBits(this.latitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(3, this.latitude_);
            }
            if (Double.doubleToRawLongBits(this.longitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(4, this.longitude_);
            }
            if (Double.doubleToRawLongBits(this.altitude_) != serialVersionUID) {
                codedOutputStream.writeDouble(5, this.altitude_);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeDoubleSize = 0;
            int i2 = this.reqId_;
            if (i2 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.status_;
            if (i3 != 0) {
                iComputeDoubleSize = CodedOutputStream.computeInt32Size(2, i3) + iComputeDoubleSize;
            }
            if (Double.doubleToRawLongBits(this.latitude_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(3, this.latitude_) + iComputeDoubleSize;
            }
            if (Double.doubleToRawLongBits(this.longitude_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(4, this.longitude_) + iComputeDoubleSize;
            }
            if (Double.doubleToRawLongBits(this.altitude_) != serialVersionUID) {
                iComputeDoubleSize = CodedOutputStream.computeDoubleSize(5, this.altitude_) + iComputeDoubleSize;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeDoubleSize;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MissionInterestPointInfoNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionInterestPointInfoNtfy missionInterestPointInfoNtfy = (MissionInterestPointInfoNtfy) obj;
            return getReqId() == missionInterestPointInfoNtfy.getReqId() && getStatus() == missionInterestPointInfoNtfy.getStatus() && Double.doubleToLongBits(getLatitude()) == Double.doubleToLongBits(missionInterestPointInfoNtfy.getLatitude()) && Double.doubleToLongBits(getLongitude()) == Double.doubleToLongBits(missionInterestPointInfoNtfy.getLongitude()) && Double.doubleToLongBits(getAltitude()) == Double.doubleToLongBits(missionInterestPointInfoNtfy.getAltitude()) && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionInterestPointInfoNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((Internal.hashLong(Double.doubleToLongBits(getAltitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getLongitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getLatitude())) + ((((getStatus() + ((((getReqId() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6473newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6472toBuilder() {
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
        public Builder m6469newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionInterestPointInfoNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionInterestPointInfoNtfy m6475getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointInfoNtfyOrBuilder.class */
    public interface MissionInterestPointInfoNtfyOrBuilder extends MessageOrBuilder {
        int getReqId();

        int getStatus();

        double getLatitude();

        double getLongitude();

        double getAltitude();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointStartMsg.class */
    public static final class MissionInterestPointStartMsg extends GeneratedMessageV3 implements MissionInterestPointStartMsgOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int LATITUDE_FIELD_NUMBER = 1;
        public static final int LONGITUDE_FIELD_NUMBER = 2;
        public static final int ALTITUDE_FIELD_NUMBER = 3;
        public static final int MISSIONTYPE_FIELD_NUMBER = 4;
        public static final int SPEED_FIELD_NUMBER = 5;
        public static final int RADIUS_FIELD_NUMBER = 6;
        public static final int REQ_ID_FIELD_NUMBER = 7;
        private static final MissionInterestPointStartMsg DEFAULT_INSTANCE = new MissionInterestPointStartMsg();
        private static final Parser<MissionInterestPointStartMsg> PARSER = new AbstractParser<MissionInterestPointStartMsg>() { // from class: autel.protocol.MissionWaypoint.MissionInterestPointStartMsg.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionInterestPointStartMsg m6523parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionInterestPointStartMsg(codedInputStream, extensionRegistryLite);
            }
        };
        private int latitude_;
        private int longitude_;
        private int altitude_;
        private int missionType_;
        private int speed_;
        private int radius_;
        private int reqId_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointStartMsg$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionInterestPointStartMsgOrBuilder {
            private int latitude_;
            private int longitude_;
            private int altitude_;
            private int missionType_;
            private int speed_;
            private int radius_;
            private int reqId_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointStartMsg_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointStartMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionInterestPointStartMsg.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6556clear() {
                super.clear();
                this.latitude_ = 0;
                this.longitude_ = 0;
                this.altitude_ = 0;
                this.missionType_ = 0;
                this.speed_ = 0;
                this.radius_ = 0;
                this.reqId_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointStartMsg_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointStartMsg m6558getDefaultInstanceForType() {
                return MissionInterestPointStartMsg.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointStartMsg m6555build() throws UninitializedMessageException {
                MissionInterestPointStartMsg missionInterestPointStartMsgM6554buildPartial = m6554buildPartial();
                if (missionInterestPointStartMsgM6554buildPartial.isInitialized()) {
                    return missionInterestPointStartMsgM6554buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionInterestPointStartMsgM6554buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointStartMsg m6554buildPartial() {
                MissionInterestPointStartMsg missionInterestPointStartMsg = new MissionInterestPointStartMsg(this);
                missionInterestPointStartMsg.latitude_ = this.latitude_;
                missionInterestPointStartMsg.longitude_ = this.longitude_;
                missionInterestPointStartMsg.altitude_ = this.altitude_;
                missionInterestPointStartMsg.missionType_ = this.missionType_;
                missionInterestPointStartMsg.speed_ = this.speed_;
                missionInterestPointStartMsg.radius_ = this.radius_;
                missionInterestPointStartMsg.reqId_ = this.reqId_;
                onBuilt();
                return missionInterestPointStartMsg;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6561clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6545setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6544clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6543clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6542setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6541addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6550mergeFrom(Message message) {
                if (message instanceof MissionInterestPointStartMsg) {
                    return mergeFrom((MissionInterestPointStartMsg) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionInterestPointStartMsg missionInterestPointStartMsg) {
                if (missionInterestPointStartMsg == MissionInterestPointStartMsg.getDefaultInstance()) {
                    return this;
                }
                if (missionInterestPointStartMsg.getLatitude() != 0) {
                    setLatitude(missionInterestPointStartMsg.getLatitude());
                }
                if (missionInterestPointStartMsg.getLongitude() != 0) {
                    setLongitude(missionInterestPointStartMsg.getLongitude());
                }
                if (missionInterestPointStartMsg.getAltitude() != 0) {
                    setAltitude(missionInterestPointStartMsg.getAltitude());
                }
                if (missionInterestPointStartMsg.getMissionType() != 0) {
                    setMissionType(missionInterestPointStartMsg.getMissionType());
                }
                if (missionInterestPointStartMsg.getSpeed() != 0) {
                    setSpeed(missionInterestPointStartMsg.getSpeed());
                }
                if (missionInterestPointStartMsg.getRadius() != 0) {
                    setRadius(missionInterestPointStartMsg.getRadius());
                }
                if (missionInterestPointStartMsg.getReqId() != 0) {
                    setReqId(missionInterestPointStartMsg.getReqId());
                }
                m6539mergeUnknownFields(((GeneratedMessageV3) missionInterestPointStartMsg).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6559mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionInterestPointStartMsg missionInterestPointStartMsg = null;
                try {
                    try {
                        missionInterestPointStartMsg = (MissionInterestPointStartMsg) MissionInterestPointStartMsg.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionInterestPointStartMsg.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionInterestPointStartMsg) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
            public int getLatitude() {
                return this.latitude_;
            }

            public Builder setLatitude(int i) {
                this.latitude_ = i;
                onChanged();
                return this;
            }

            public Builder clearLatitude() {
                this.latitude_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
            public int getLongitude() {
                return this.longitude_;
            }

            public Builder setLongitude(int i) {
                this.longitude_ = i;
                onChanged();
                return this;
            }

            public Builder clearLongitude() {
                this.longitude_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
            public int getAltitude() {
                return this.altitude_;
            }

            public Builder setAltitude(int i) {
                this.altitude_ = i;
                onChanged();
                return this;
            }

            public Builder clearAltitude() {
                this.altitude_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
            public int getMissionType() {
                return this.missionType_;
            }

            public Builder setMissionType(int i) {
                this.missionType_ = i;
                onChanged();
                return this;
            }

            public Builder clearMissionType() {
                this.missionType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
            public int getSpeed() {
                return this.speed_;
            }

            public Builder setSpeed(int i) {
                this.speed_ = i;
                onChanged();
                return this;
            }

            public Builder clearSpeed() {
                this.speed_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
            public int getRadius() {
                return this.radius_;
            }

            public Builder setRadius(int i) {
                this.radius_ = i;
                onChanged();
                return this;
            }

            public Builder clearRadius() {
                this.radius_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
            public int getReqId() {
                return this.reqId_;
            }

            public Builder setReqId(int i) {
                this.reqId_ = i;
                onChanged();
                return this;
            }

            public Builder clearReqId() {
                this.reqId_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6540setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6539mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionInterestPointStartMsg(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionInterestPointStartMsg() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private MissionInterestPointStartMsg(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                        this.latitude_ = codedInputStream.readInt32();
                                    } else if (tag == 16) {
                                        this.longitude_ = codedInputStream.readInt32();
                                    } else if (tag == 24) {
                                        this.altitude_ = codedInputStream.readInt32();
                                    } else if (tag == 32) {
                                        this.missionType_ = codedInputStream.readInt32();
                                    } else if (tag == 40) {
                                        this.speed_ = codedInputStream.readInt32();
                                    } else if (tag == 48) {
                                        this.radius_ = codedInputStream.readInt32();
                                    } else if (tag == 56) {
                                        this.reqId_ = codedInputStream.readInt32();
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
            return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointStartMsg_descriptor;
        }

        public static MissionInterestPointStartMsg parseFrom(ByteBuffer byteBuffer) {
            return (MissionInterestPointStartMsg) PARSER.parseFrom(byteBuffer);
        }

        public static MissionInterestPointStartMsg parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointStartMsg) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionInterestPointStartMsg parseFrom(ByteString byteString) {
            return (MissionInterestPointStartMsg) PARSER.parseFrom(byteString);
        }

        public static MissionInterestPointStartMsg parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointStartMsg) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionInterestPointStartMsg parseFrom(byte[] bArr) {
            return (MissionInterestPointStartMsg) PARSER.parseFrom(bArr);
        }

        public static MissionInterestPointStartMsg parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointStartMsg) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionInterestPointStartMsg parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionInterestPointStartMsg parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionInterestPointStartMsg parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionInterestPointStartMsg parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionInterestPointStartMsg parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionInterestPointStartMsg parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6519toBuilder();
        }

        public static Builder newBuilder(MissionInterestPointStartMsg missionInterestPointStartMsg) {
            return DEFAULT_INSTANCE.m6519toBuilder().mergeFrom(missionInterestPointStartMsg);
        }

        public static MissionInterestPointStartMsg getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionInterestPointStartMsg> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionInterestPointStartMsg();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointStartMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionInterestPointStartMsg.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
        public int getLatitude() {
            return this.latitude_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
        public int getLongitude() {
            return this.longitude_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
        public int getAltitude() {
            return this.altitude_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
        public int getMissionType() {
            return this.missionType_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
        public int getSpeed() {
            return this.speed_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
        public int getRadius() {
            return this.radius_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStartMsgOrBuilder
        public int getReqId() {
            return this.reqId_;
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
            int i = this.latitude_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.longitude_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.altitude_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            int i4 = this.missionType_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(4, i4);
            }
            int i5 = this.speed_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(5, i5);
            }
            int i6 = this.radius_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(6, i6);
            }
            int i7 = this.reqId_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(7, i7);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.latitude_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.longitude_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.altitude_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int i5 = this.missionType_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i5) + iComputeInt32Size;
            }
            int i6 = this.speed_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i6) + iComputeInt32Size;
            }
            int i7 = this.radius_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(6, i7) + iComputeInt32Size;
            }
            int i8 = this.reqId_;
            if (i8 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(7, i8) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MissionInterestPointStartMsg)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionInterestPointStartMsg missionInterestPointStartMsg = (MissionInterestPointStartMsg) obj;
            return getLatitude() == missionInterestPointStartMsg.getLatitude() && getLongitude() == missionInterestPointStartMsg.getLongitude() && getAltitude() == missionInterestPointStartMsg.getAltitude() && getMissionType() == missionInterestPointStartMsg.getMissionType() && getSpeed() == missionInterestPointStartMsg.getSpeed() && getRadius() == missionInterestPointStartMsg.getRadius() && getReqId() == missionInterestPointStartMsg.getReqId() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionInterestPointStartMsg).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getReqId() + ((((getRadius() + ((((getSpeed() + ((((getMissionType() + ((((getAltitude() + ((((getLongitude() + ((((getLatitude() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6520newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6519toBuilder() {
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
        public Builder m6516newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionInterestPointStartMsg> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionInterestPointStartMsg m6522getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointStartMsgOrBuilder.class */
    public interface MissionInterestPointStartMsgOrBuilder extends MessageOrBuilder {
        int getLatitude();

        int getLongitude();

        int getAltitude();

        int getMissionType();

        int getSpeed();

        int getRadius();

        int getReqId();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointStatusReportNtfy.class */
    public static final class MissionInterestPointStatusReportNtfy extends GeneratedMessageV3 implements MissionInterestPointStatusReportNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        public static final int MISSION_ID_FIELD_NUMBER = 2;
        public static final int REMAIN_DISTANCE_FIELD_NUMBER = 3;
        public static final int REMAIN_TIME_FIELD_NUMBER = 4;
        public static final int MISSION_TYPE_FIELD_NUMBER = 5;
        public static final int PERCENT_FIELD_NUMBER = 6;
        public static final int STATUS_FIELD_NUMBER = 7;
        private static final MissionInterestPointStatusReportNtfy DEFAULT_INSTANCE = new MissionInterestPointStatusReportNtfy();
        private static final Parser<MissionInterestPointStatusReportNtfy> PARSER = new AbstractParser<MissionInterestPointStatusReportNtfy>() { // from class: autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionInterestPointStatusReportNtfy m6570parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionInterestPointStatusReportNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private long timestamp_;
        private int missionId_;
        private int remainDistance_;
        private int remainTime_;
        private int missionType_;
        private int percent_;
        private int status_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointStatusReportNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionInterestPointStatusReportNtfyOrBuilder {
            private long timestamp_;
            private int missionId_;
            private int remainDistance_;
            private int remainTime_;
            private int missionType_;
            private int percent_;
            private int status_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointStatusReportNtfy_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointStatusReportNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionInterestPointStatusReportNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6603clear() {
                super.clear();
                this.timestamp_ = MissionInterestPointStatusReportNtfy.serialVersionUID;
                this.missionId_ = 0;
                this.remainDistance_ = 0;
                this.remainTime_ = 0;
                this.missionType_ = 0;
                this.percent_ = 0;
                this.status_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointStatusReportNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointStatusReportNtfy m6605getDefaultInstanceForType() {
                return MissionInterestPointStatusReportNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointStatusReportNtfy m6602build() throws UninitializedMessageException {
                MissionInterestPointStatusReportNtfy missionInterestPointStatusReportNtfyM6601buildPartial = m6601buildPartial();
                if (missionInterestPointStatusReportNtfyM6601buildPartial.isInitialized()) {
                    return missionInterestPointStatusReportNtfyM6601buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionInterestPointStatusReportNtfyM6601buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionInterestPointStatusReportNtfy m6601buildPartial() {
                MissionInterestPointStatusReportNtfy missionInterestPointStatusReportNtfy = new MissionInterestPointStatusReportNtfy(this);
                missionInterestPointStatusReportNtfy.timestamp_ = this.timestamp_;
                missionInterestPointStatusReportNtfy.missionId_ = this.missionId_;
                missionInterestPointStatusReportNtfy.remainDistance_ = this.remainDistance_;
                missionInterestPointStatusReportNtfy.remainTime_ = this.remainTime_;
                missionInterestPointStatusReportNtfy.missionType_ = this.missionType_;
                missionInterestPointStatusReportNtfy.percent_ = this.percent_;
                missionInterestPointStatusReportNtfy.status_ = this.status_;
                onBuilt();
                return missionInterestPointStatusReportNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6608clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6592setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6591clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6590clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6589setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6588addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6597mergeFrom(Message message) {
                if (message instanceof MissionInterestPointStatusReportNtfy) {
                    return mergeFrom((MissionInterestPointStatusReportNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionInterestPointStatusReportNtfy missionInterestPointStatusReportNtfy) {
                if (missionInterestPointStatusReportNtfy == MissionInterestPointStatusReportNtfy.getDefaultInstance()) {
                    return this;
                }
                if (missionInterestPointStatusReportNtfy.getTimestamp() != MissionInterestPointStatusReportNtfy.serialVersionUID) {
                    setTimestamp(missionInterestPointStatusReportNtfy.getTimestamp());
                }
                if (missionInterestPointStatusReportNtfy.getMissionId() != 0) {
                    setMissionId(missionInterestPointStatusReportNtfy.getMissionId());
                }
                if (missionInterestPointStatusReportNtfy.getRemainDistance() != 0) {
                    setRemainDistance(missionInterestPointStatusReportNtfy.getRemainDistance());
                }
                if (missionInterestPointStatusReportNtfy.getRemainTime() != 0) {
                    setRemainTime(missionInterestPointStatusReportNtfy.getRemainTime());
                }
                if (missionInterestPointStatusReportNtfy.getMissionType() != 0) {
                    setMissionType(missionInterestPointStatusReportNtfy.getMissionType());
                }
                if (missionInterestPointStatusReportNtfy.getPercent() != 0) {
                    setPercent(missionInterestPointStatusReportNtfy.getPercent());
                }
                if (missionInterestPointStatusReportNtfy.getStatus() != 0) {
                    setStatus(missionInterestPointStatusReportNtfy.getStatus());
                }
                m6586mergeUnknownFields(((GeneratedMessageV3) missionInterestPointStatusReportNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6606mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionInterestPointStatusReportNtfy missionInterestPointStatusReportNtfy = null;
                try {
                    try {
                        missionInterestPointStatusReportNtfy = (MissionInterestPointStatusReportNtfy) MissionInterestPointStatusReportNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionInterestPointStatusReportNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionInterestPointStatusReportNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
            public long getTimestamp() {
                return this.timestamp_;
            }

            public Builder setTimestamp(long j) {
                this.timestamp_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimestamp() {
                this.timestamp_ = MissionInterestPointStatusReportNtfy.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
            public int getMissionId() {
                return this.missionId_;
            }

            public Builder setMissionId(int i) {
                this.missionId_ = i;
                onChanged();
                return this;
            }

            public Builder clearMissionId() {
                this.missionId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
            public int getRemainDistance() {
                return this.remainDistance_;
            }

            public Builder setRemainDistance(int i) {
                this.remainDistance_ = i;
                onChanged();
                return this;
            }

            public Builder clearRemainDistance() {
                this.remainDistance_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
            public int getMissionType() {
                return this.missionType_;
            }

            public Builder setMissionType(int i) {
                this.missionType_ = i;
                onChanged();
                return this;
            }

            public Builder clearMissionType() {
                this.missionType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
            public int getPercent() {
                return this.percent_;
            }

            public Builder setPercent(int i) {
                this.percent_ = i;
                onChanged();
                return this;
            }

            public Builder clearPercent() {
                this.percent_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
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
            public final Builder m6587setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6586mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionInterestPointStatusReportNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionInterestPointStatusReportNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private MissionInterestPointStatusReportNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                        this.timestamp_ = codedInputStream.readUInt64();
                                    } else if (tag == 16) {
                                        this.missionId_ = codedInputStream.readInt32();
                                    } else if (tag == 24) {
                                        this.remainDistance_ = codedInputStream.readInt32();
                                    } else if (tag == 32) {
                                        this.remainTime_ = codedInputStream.readInt32();
                                    } else if (tag == 40) {
                                        this.missionType_ = codedInputStream.readInt32();
                                    } else if (tag == 48) {
                                        this.percent_ = codedInputStream.readInt32();
                                    } else if (tag == 56) {
                                        this.status_ = codedInputStream.readInt32();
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
            return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointStatusReportNtfy_descriptor;
        }

        public static MissionInterestPointStatusReportNtfy parseFrom(ByteBuffer byteBuffer) {
            return (MissionInterestPointStatusReportNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static MissionInterestPointStatusReportNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointStatusReportNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionInterestPointStatusReportNtfy parseFrom(ByteString byteString) {
            return (MissionInterestPointStatusReportNtfy) PARSER.parseFrom(byteString);
        }

        public static MissionInterestPointStatusReportNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointStatusReportNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionInterestPointStatusReportNtfy parseFrom(byte[] bArr) {
            return (MissionInterestPointStatusReportNtfy) PARSER.parseFrom(bArr);
        }

        public static MissionInterestPointStatusReportNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionInterestPointStatusReportNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionInterestPointStatusReportNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionInterestPointStatusReportNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionInterestPointStatusReportNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionInterestPointStatusReportNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionInterestPointStatusReportNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionInterestPointStatusReportNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6566toBuilder();
        }

        public static Builder newBuilder(MissionInterestPointStatusReportNtfy missionInterestPointStatusReportNtfy) {
            return DEFAULT_INSTANCE.m6566toBuilder().mergeFrom(missionInterestPointStatusReportNtfy);
        }

        public static MissionInterestPointStatusReportNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionInterestPointStatusReportNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionInterestPointStatusReportNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionInterestPointStatusReportNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionInterestPointStatusReportNtfy.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
        public long getTimestamp() {
            return this.timestamp_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
        public int getMissionId() {
            return this.missionId_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
        public int getRemainDistance() {
            return this.remainDistance_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
        public int getRemainTime() {
            return this.remainTime_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
        public int getMissionType() {
            return this.missionType_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
        public int getPercent() {
            return this.percent_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionInterestPointStatusReportNtfyOrBuilder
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
            long j = this.timestamp_;
            if (j != serialVersionUID) {
                codedOutputStream.writeUInt64(1, j);
            }
            int i = this.missionId_;
            if (i != 0) {
                codedOutputStream.writeInt32(2, i);
            }
            int i2 = this.remainDistance_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(3, i2);
            }
            int i3 = this.remainTime_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(4, i3);
            }
            int i4 = this.missionType_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(5, i4);
            }
            int i5 = this.percent_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(6, i5);
            }
            int i6 = this.status_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(7, i6);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            long j = this.timestamp_;
            if (j != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeUInt64Size(1, j) + 0;
            }
            int i2 = this.missionId_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i2) + iComputeInt32Size;
            }
            int i3 = this.remainDistance_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i3) + iComputeInt32Size;
            }
            int i4 = this.remainTime_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i4) + iComputeInt32Size;
            }
            int i5 = this.missionType_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i5) + iComputeInt32Size;
            }
            int i6 = this.percent_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(6, i6) + iComputeInt32Size;
            }
            int i7 = this.status_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(7, i7) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MissionInterestPointStatusReportNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionInterestPointStatusReportNtfy missionInterestPointStatusReportNtfy = (MissionInterestPointStatusReportNtfy) obj;
            return getTimestamp() == missionInterestPointStatusReportNtfy.getTimestamp() && getMissionId() == missionInterestPointStatusReportNtfy.getMissionId() && getRemainDistance() == missionInterestPointStatusReportNtfy.getRemainDistance() && getRemainTime() == missionInterestPointStatusReportNtfy.getRemainTime() && getMissionType() == missionInterestPointStatusReportNtfy.getMissionType() && getPercent() == missionInterestPointStatusReportNtfy.getPercent() && getStatus() == missionInterestPointStatusReportNtfy.getStatus() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionInterestPointStatusReportNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getStatus() + ((((getPercent() + ((((getMissionType() + ((((getRemainTime() + ((((getRemainDistance() + ((((getMissionId() + ((((Internal.hashLong(getTimestamp()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6567newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6566toBuilder() {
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
        public Builder m6563newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionInterestPointStatusReportNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionInterestPointStatusReportNtfy m6569getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionInterestPointStatusReportNtfyOrBuilder.class */
    public interface MissionInterestPointStatusReportNtfyOrBuilder extends MessageOrBuilder {
        long getTimestamp();

        int getMissionId();

        int getRemainDistance();

        int getRemainTime();

        int getMissionType();

        int getPercent();

        int getStatus();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionSwarmInfo.class */
    public static final class MissionSwarmInfo extends GeneratedMessageV3 implements MissionSwarmInfoOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MISSION_ID_FIELD_NUMBER = 1;
        public static final int START_TIME_FIELD_NUMBER = 2;
        private static final MissionSwarmInfo DEFAULT_INSTANCE = new MissionSwarmInfo();
        private static final Parser<MissionSwarmInfo> PARSER = new AbstractParser<MissionSwarmInfo>() { // from class: autel.protocol.MissionWaypoint.MissionSwarmInfo.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionSwarmInfo m6617parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionSwarmInfo(codedInputStream, extensionRegistryLite);
            }
        };
        private int missionId_;
        private int startTime_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionSwarmInfo$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionSwarmInfoOrBuilder {
            private int missionId_;
            private int startTime_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionSwarmInfo_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionSwarmInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionSwarmInfo.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6650clear() {
                super.clear();
                this.missionId_ = 0;
                this.startTime_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionSwarmInfo_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionSwarmInfo m6652getDefaultInstanceForType() {
                return MissionSwarmInfo.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionSwarmInfo m6649build() throws UninitializedMessageException {
                MissionSwarmInfo missionSwarmInfoM6648buildPartial = m6648buildPartial();
                if (missionSwarmInfoM6648buildPartial.isInitialized()) {
                    return missionSwarmInfoM6648buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionSwarmInfoM6648buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionSwarmInfo m6648buildPartial() {
                MissionSwarmInfo missionSwarmInfo = new MissionSwarmInfo(this);
                missionSwarmInfo.missionId_ = this.missionId_;
                missionSwarmInfo.startTime_ = this.startTime_;
                onBuilt();
                return missionSwarmInfo;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6655clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6639setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6638clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6637clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6636setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6635addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6644mergeFrom(Message message) {
                if (message instanceof MissionSwarmInfo) {
                    return mergeFrom((MissionSwarmInfo) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionSwarmInfo missionSwarmInfo) {
                if (missionSwarmInfo == MissionSwarmInfo.getDefaultInstance()) {
                    return this;
                }
                if (missionSwarmInfo.getMissionId() != 0) {
                    setMissionId(missionSwarmInfo.getMissionId());
                }
                if (missionSwarmInfo.getStartTime() != 0) {
                    setStartTime(missionSwarmInfo.getStartTime());
                }
                m6633mergeUnknownFields(((GeneratedMessageV3) missionSwarmInfo).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6653mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionSwarmInfo missionSwarmInfo = null;
                try {
                    try {
                        missionSwarmInfo = (MissionSwarmInfo) MissionSwarmInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionSwarmInfo.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionSwarmInfo) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionSwarmInfoOrBuilder
            public int getMissionId() {
                return this.missionId_;
            }

            public Builder setMissionId(int i) {
                this.missionId_ = i;
                onChanged();
                return this;
            }

            public Builder clearMissionId() {
                this.missionId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionSwarmInfoOrBuilder
            public int getStartTime() {
                return this.startTime_;
            }

            public Builder setStartTime(int i) {
                this.startTime_ = i;
                onChanged();
                return this;
            }

            public Builder clearStartTime() {
                this.startTime_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6634setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6633mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionSwarmInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionSwarmInfo() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private MissionSwarmInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.missionId_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.startTime_ = codedInputStream.readInt32();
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
            return MissionWaypoint.internal_static_autel_protocol_MissionSwarmInfo_descriptor;
        }

        public static MissionSwarmInfo parseFrom(ByteBuffer byteBuffer) {
            return (MissionSwarmInfo) PARSER.parseFrom(byteBuffer);
        }

        public static MissionSwarmInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionSwarmInfo) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionSwarmInfo parseFrom(ByteString byteString) {
            return (MissionSwarmInfo) PARSER.parseFrom(byteString);
        }

        public static MissionSwarmInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionSwarmInfo) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionSwarmInfo parseFrom(byte[] bArr) {
            return (MissionSwarmInfo) PARSER.parseFrom(bArr);
        }

        public static MissionSwarmInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionSwarmInfo) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionSwarmInfo parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionSwarmInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionSwarmInfo parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionSwarmInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionSwarmInfo parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionSwarmInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6613toBuilder();
        }

        public static Builder newBuilder(MissionSwarmInfo missionSwarmInfo) {
            return DEFAULT_INSTANCE.m6613toBuilder().mergeFrom(missionSwarmInfo);
        }

        public static MissionSwarmInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionSwarmInfo> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionSwarmInfo();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionSwarmInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionSwarmInfo.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionSwarmInfoOrBuilder
        public int getMissionId() {
            return this.missionId_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionSwarmInfoOrBuilder
        public int getStartTime() {
            return this.startTime_;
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
            int i = this.missionId_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.startTime_;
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
            int i2 = this.missionId_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.startTime_;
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
            if (!(obj instanceof MissionSwarmInfo)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionSwarmInfo missionSwarmInfo = (MissionSwarmInfo) obj;
            return getMissionId() == missionSwarmInfo.getMissionId() && getStartTime() == missionSwarmInfo.getStartTime() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionSwarmInfo).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getStartTime() + ((((getMissionId() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6614newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6613toBuilder() {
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
        public Builder m6610newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionSwarmInfo> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionSwarmInfo m6616getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionSwarmInfoOrBuilder.class */
    public interface MissionSwarmInfoOrBuilder extends MessageOrBuilder {
        int getMissionId();

        int getStartTime();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionSwarmStatusNtfy.class */
    public static final class MissionSwarmStatusNtfy extends GeneratedMessageV3 implements MissionSwarmStatusNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TASK_POINT_INDEX_FIELD_NUMBER = 1;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int RUN_TASK_TYPE_FIELD_NUMBER = 3;
        public static final int TASK_STAGE_INDEX_FIELD_NUMBER = 4;
        public static final int MISSION_ID_FIELD_NUMBER = 5;
        private static final MissionSwarmStatusNtfy DEFAULT_INSTANCE = new MissionSwarmStatusNtfy();
        private static final Parser<MissionSwarmStatusNtfy> PARSER = new AbstractParser<MissionSwarmStatusNtfy>() { // from class: autel.protocol.MissionWaypoint.MissionSwarmStatusNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionSwarmStatusNtfy m6664parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionSwarmStatusNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int taskPointIndex_;
        private int status_;
        private int runTaskType_;
        private int taskStageIndex_;
        private int missionId_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionSwarmStatusNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionSwarmStatusNtfyOrBuilder {
            private int taskPointIndex_;
            private int status_;
            private int runTaskType_;
            private int taskStageIndex_;
            private int missionId_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionSwarmStatusNtfy_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionSwarmStatusNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionSwarmStatusNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6697clear() {
                super.clear();
                this.taskPointIndex_ = 0;
                this.status_ = 0;
                this.runTaskType_ = 0;
                this.taskStageIndex_ = 0;
                this.missionId_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionSwarmStatusNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionSwarmStatusNtfy m6699getDefaultInstanceForType() {
                return MissionSwarmStatusNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionSwarmStatusNtfy m6696build() throws UninitializedMessageException {
                MissionSwarmStatusNtfy missionSwarmStatusNtfyM6695buildPartial = m6695buildPartial();
                if (missionSwarmStatusNtfyM6695buildPartial.isInitialized()) {
                    return missionSwarmStatusNtfyM6695buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionSwarmStatusNtfyM6695buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionSwarmStatusNtfy m6695buildPartial() {
                MissionSwarmStatusNtfy missionSwarmStatusNtfy = new MissionSwarmStatusNtfy(this);
                missionSwarmStatusNtfy.taskPointIndex_ = this.taskPointIndex_;
                missionSwarmStatusNtfy.status_ = this.status_;
                missionSwarmStatusNtfy.runTaskType_ = this.runTaskType_;
                missionSwarmStatusNtfy.taskStageIndex_ = this.taskStageIndex_;
                missionSwarmStatusNtfy.missionId_ = this.missionId_;
                onBuilt();
                return missionSwarmStatusNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6702clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6686setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6685clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6684clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6683setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6682addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6691mergeFrom(Message message) {
                if (message instanceof MissionSwarmStatusNtfy) {
                    return mergeFrom((MissionSwarmStatusNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionSwarmStatusNtfy missionSwarmStatusNtfy) {
                if (missionSwarmStatusNtfy == MissionSwarmStatusNtfy.getDefaultInstance()) {
                    return this;
                }
                if (missionSwarmStatusNtfy.getTaskPointIndex() != 0) {
                    setTaskPointIndex(missionSwarmStatusNtfy.getTaskPointIndex());
                }
                if (missionSwarmStatusNtfy.getStatus() != 0) {
                    setStatus(missionSwarmStatusNtfy.getStatus());
                }
                if (missionSwarmStatusNtfy.getRunTaskType() != 0) {
                    setRunTaskType(missionSwarmStatusNtfy.getRunTaskType());
                }
                if (missionSwarmStatusNtfy.getTaskStageIndex() != 0) {
                    setTaskStageIndex(missionSwarmStatusNtfy.getTaskStageIndex());
                }
                if (missionSwarmStatusNtfy.getMissionId() != 0) {
                    setMissionId(missionSwarmStatusNtfy.getMissionId());
                }
                m6680mergeUnknownFields(((GeneratedMessageV3) missionSwarmStatusNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6700mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionSwarmStatusNtfy missionSwarmStatusNtfy = null;
                try {
                    try {
                        missionSwarmStatusNtfy = (MissionSwarmStatusNtfy) MissionSwarmStatusNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionSwarmStatusNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionSwarmStatusNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionSwarmStatusNtfyOrBuilder
            public int getTaskPointIndex() {
                return this.taskPointIndex_;
            }

            public Builder setTaskPointIndex(int i) {
                this.taskPointIndex_ = i;
                onChanged();
                return this;
            }

            public Builder clearTaskPointIndex() {
                this.taskPointIndex_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionSwarmStatusNtfyOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionSwarmStatusNtfyOrBuilder
            public int getRunTaskType() {
                return this.runTaskType_;
            }

            public Builder setRunTaskType(int i) {
                this.runTaskType_ = i;
                onChanged();
                return this;
            }

            public Builder clearRunTaskType() {
                this.runTaskType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionSwarmStatusNtfyOrBuilder
            public int getTaskStageIndex() {
                return this.taskStageIndex_;
            }

            public Builder setTaskStageIndex(int i) {
                this.taskStageIndex_ = i;
                onChanged();
                return this;
            }

            public Builder clearTaskStageIndex() {
                this.taskStageIndex_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionSwarmStatusNtfyOrBuilder
            public int getMissionId() {
                return this.missionId_;
            }

            public Builder setMissionId(int i) {
                this.missionId_ = i;
                onChanged();
                return this;
            }

            public Builder clearMissionId() {
                this.missionId_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6681setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6680mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionSwarmStatusNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionSwarmStatusNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private MissionSwarmStatusNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.taskPointIndex_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.status_ = codedInputStream.readInt32();
                            } else if (tag == 24) {
                                this.runTaskType_ = codedInputStream.readInt32();
                            } else if (tag == 32) {
                                this.taskStageIndex_ = codedInputStream.readInt32();
                            } else if (tag == 40) {
                                this.missionId_ = codedInputStream.readInt32();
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
            return MissionWaypoint.internal_static_autel_protocol_MissionSwarmStatusNtfy_descriptor;
        }

        public static MissionSwarmStatusNtfy parseFrom(ByteBuffer byteBuffer) {
            return (MissionSwarmStatusNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static MissionSwarmStatusNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionSwarmStatusNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionSwarmStatusNtfy parseFrom(ByteString byteString) {
            return (MissionSwarmStatusNtfy) PARSER.parseFrom(byteString);
        }

        public static MissionSwarmStatusNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionSwarmStatusNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionSwarmStatusNtfy parseFrom(byte[] bArr) {
            return (MissionSwarmStatusNtfy) PARSER.parseFrom(bArr);
        }

        public static MissionSwarmStatusNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionSwarmStatusNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionSwarmStatusNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionSwarmStatusNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionSwarmStatusNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionSwarmStatusNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionSwarmStatusNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionSwarmStatusNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6660toBuilder();
        }

        public static Builder newBuilder(MissionSwarmStatusNtfy missionSwarmStatusNtfy) {
            return DEFAULT_INSTANCE.m6660toBuilder().mergeFrom(missionSwarmStatusNtfy);
        }

        public static MissionSwarmStatusNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionSwarmStatusNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionSwarmStatusNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionSwarmStatusNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionSwarmStatusNtfy.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionSwarmStatusNtfyOrBuilder
        public int getTaskPointIndex() {
            return this.taskPointIndex_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionSwarmStatusNtfyOrBuilder
        public int getStatus() {
            return this.status_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionSwarmStatusNtfyOrBuilder
        public int getRunTaskType() {
            return this.runTaskType_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionSwarmStatusNtfyOrBuilder
        public int getTaskStageIndex() {
            return this.taskStageIndex_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionSwarmStatusNtfyOrBuilder
        public int getMissionId() {
            return this.missionId_;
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
            int i = this.taskPointIndex_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.status_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.runTaskType_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            int i4 = this.taskStageIndex_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(4, i4);
            }
            int i5 = this.missionId_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(5, i5);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            int i2 = this.taskPointIndex_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.status_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.runTaskType_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int i5 = this.taskStageIndex_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i5) + iComputeInt32Size;
            }
            int i6 = this.missionId_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i6) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MissionSwarmStatusNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionSwarmStatusNtfy missionSwarmStatusNtfy = (MissionSwarmStatusNtfy) obj;
            return getTaskPointIndex() == missionSwarmStatusNtfy.getTaskPointIndex() && getStatus() == missionSwarmStatusNtfy.getStatus() && getRunTaskType() == missionSwarmStatusNtfy.getRunTaskType() && getTaskStageIndex() == missionSwarmStatusNtfy.getTaskStageIndex() && getMissionId() == missionSwarmStatusNtfy.getMissionId() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionSwarmStatusNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getMissionId() + ((((getTaskStageIndex() + ((((getRunTaskType() + ((((getStatus() + ((((getTaskPointIndex() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6661newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6660toBuilder() {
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
        public Builder m6657newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionSwarmStatusNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionSwarmStatusNtfy m6663getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionSwarmStatusNtfyOrBuilder.class */
    public interface MissionSwarmStatusNtfyOrBuilder extends MessageOrBuilder {
        int getTaskPointIndex();

        int getStatus();

        int getRunTaskType();

        int getTaskStageIndex();

        int getMissionId();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionSwarmUploadFileNtfy.class */
    public static final class MissionSwarmUploadFileNtfy extends GeneratedMessageV3 implements MissionSwarmUploadFileNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MISSION_ID_FIELD_NUMBER = 1;
        public static final int FILE_TYPE_FIELD_NUMBER = 2;
        public static final int RESULT_CODE_FIELD_NUMBER = 3;
        private static final MissionSwarmUploadFileNtfy DEFAULT_INSTANCE = new MissionSwarmUploadFileNtfy();
        private static final Parser<MissionSwarmUploadFileNtfy> PARSER = new AbstractParser<MissionSwarmUploadFileNtfy>() { // from class: autel.protocol.MissionWaypoint.MissionSwarmUploadFileNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionSwarmUploadFileNtfy m6711parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionSwarmUploadFileNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private int missionId_;
        private int fileType_;
        private int resultCode_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionSwarmUploadFileNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionSwarmUploadFileNtfyOrBuilder {
            private int missionId_;
            private int fileType_;
            private int resultCode_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionSwarmUploadFileNtfy_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionSwarmUploadFileNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionSwarmUploadFileNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6744clear() {
                super.clear();
                this.missionId_ = 0;
                this.fileType_ = 0;
                this.resultCode_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionSwarmUploadFileNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionSwarmUploadFileNtfy m6746getDefaultInstanceForType() {
                return MissionSwarmUploadFileNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionSwarmUploadFileNtfy m6743build() throws UninitializedMessageException {
                MissionSwarmUploadFileNtfy missionSwarmUploadFileNtfyM6742buildPartial = m6742buildPartial();
                if (missionSwarmUploadFileNtfyM6742buildPartial.isInitialized()) {
                    return missionSwarmUploadFileNtfyM6742buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionSwarmUploadFileNtfyM6742buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionSwarmUploadFileNtfy m6742buildPartial() {
                MissionSwarmUploadFileNtfy missionSwarmUploadFileNtfy = new MissionSwarmUploadFileNtfy(this);
                missionSwarmUploadFileNtfy.missionId_ = this.missionId_;
                missionSwarmUploadFileNtfy.fileType_ = this.fileType_;
                missionSwarmUploadFileNtfy.resultCode_ = this.resultCode_;
                onBuilt();
                return missionSwarmUploadFileNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6749clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6733setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6732clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6731clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6730setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6729addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6738mergeFrom(Message message) {
                if (message instanceof MissionSwarmUploadFileNtfy) {
                    return mergeFrom((MissionSwarmUploadFileNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionSwarmUploadFileNtfy missionSwarmUploadFileNtfy) {
                if (missionSwarmUploadFileNtfy == MissionSwarmUploadFileNtfy.getDefaultInstance()) {
                    return this;
                }
                if (missionSwarmUploadFileNtfy.getMissionId() != 0) {
                    setMissionId(missionSwarmUploadFileNtfy.getMissionId());
                }
                if (missionSwarmUploadFileNtfy.getFileType() != 0) {
                    setFileType(missionSwarmUploadFileNtfy.getFileType());
                }
                if (missionSwarmUploadFileNtfy.getResultCode() != 0) {
                    setResultCode(missionSwarmUploadFileNtfy.getResultCode());
                }
                m6727mergeUnknownFields(((GeneratedMessageV3) missionSwarmUploadFileNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6747mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionSwarmUploadFileNtfy missionSwarmUploadFileNtfy = null;
                try {
                    try {
                        missionSwarmUploadFileNtfy = (MissionSwarmUploadFileNtfy) MissionSwarmUploadFileNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionSwarmUploadFileNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionSwarmUploadFileNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionSwarmUploadFileNtfyOrBuilder
            public int getMissionId() {
                return this.missionId_;
            }

            public Builder setMissionId(int i) {
                this.missionId_ = i;
                onChanged();
                return this;
            }

            public Builder clearMissionId() {
                this.missionId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionSwarmUploadFileNtfyOrBuilder
            public int getFileType() {
                return this.fileType_;
            }

            public Builder setFileType(int i) {
                this.fileType_ = i;
                onChanged();
                return this;
            }

            public Builder clearFileType() {
                this.fileType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionSwarmUploadFileNtfyOrBuilder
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

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6728setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6727mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionSwarmUploadFileNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionSwarmUploadFileNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private MissionSwarmUploadFileNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.missionId_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.fileType_ = codedInputStream.readInt32();
                                } else if (tag == 24) {
                                    this.resultCode_ = codedInputStream.readInt32();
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
            return MissionWaypoint.internal_static_autel_protocol_MissionSwarmUploadFileNtfy_descriptor;
        }

        public static MissionSwarmUploadFileNtfy parseFrom(ByteBuffer byteBuffer) {
            return (MissionSwarmUploadFileNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static MissionSwarmUploadFileNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionSwarmUploadFileNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionSwarmUploadFileNtfy parseFrom(ByteString byteString) {
            return (MissionSwarmUploadFileNtfy) PARSER.parseFrom(byteString);
        }

        public static MissionSwarmUploadFileNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionSwarmUploadFileNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionSwarmUploadFileNtfy parseFrom(byte[] bArr) {
            return (MissionSwarmUploadFileNtfy) PARSER.parseFrom(bArr);
        }

        public static MissionSwarmUploadFileNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionSwarmUploadFileNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionSwarmUploadFileNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionSwarmUploadFileNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionSwarmUploadFileNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionSwarmUploadFileNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionSwarmUploadFileNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionSwarmUploadFileNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6707toBuilder();
        }

        public static Builder newBuilder(MissionSwarmUploadFileNtfy missionSwarmUploadFileNtfy) {
            return DEFAULT_INSTANCE.m6707toBuilder().mergeFrom(missionSwarmUploadFileNtfy);
        }

        public static MissionSwarmUploadFileNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionSwarmUploadFileNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionSwarmUploadFileNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionSwarmUploadFileNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionSwarmUploadFileNtfy.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionSwarmUploadFileNtfyOrBuilder
        public int getMissionId() {
            return this.missionId_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionSwarmUploadFileNtfyOrBuilder
        public int getFileType() {
            return this.fileType_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionSwarmUploadFileNtfyOrBuilder
        public int getResultCode() {
            return this.resultCode_;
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
            int i = this.missionId_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.fileType_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.resultCode_;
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
            int iComputeInt32Size = 0;
            int i2 = this.missionId_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.fileType_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.resultCode_;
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
            if (!(obj instanceof MissionSwarmUploadFileNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionSwarmUploadFileNtfy missionSwarmUploadFileNtfy = (MissionSwarmUploadFileNtfy) obj;
            return getMissionId() == missionSwarmUploadFileNtfy.getMissionId() && getFileType() == missionSwarmUploadFileNtfy.getFileType() && getResultCode() == missionSwarmUploadFileNtfy.getResultCode() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionSwarmUploadFileNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getResultCode() + ((((getFileType() + ((((getMissionId() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6708newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6707toBuilder() {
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
        public Builder m6704newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionSwarmUploadFileNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionSwarmUploadFileNtfy m6710getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionSwarmUploadFileNtfyOrBuilder.class */
    public interface MissionSwarmUploadFileNtfyOrBuilder extends MessageOrBuilder {
        int getMissionId();

        int getFileType();

        int getResultCode();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionWaypointBreakRsp.class */
    public static final class MissionWaypointBreakRsp extends GeneratedMessageV3 implements MissionWaypointBreakRspOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int MISSION_ID_FIELD_NUMBER = 1;
        public static final int EXECUTEINDEX_FIELD_NUMBER = 2;
        public static final int MISSION_TYPE_FIELD_NUMBER = 3;
        public static final int LAT_FIELD_NUMBER = 4;
        public static final int LON_FIELD_NUMBER = 5;
        public static final int ALT_FIELD_NUMBER = 6;
        public static final int STATUS_FIELD_NUMBER = 7;
        public static final int EXECUTESTATUS_FIELD_NUMBER = 8;
        private static final MissionWaypointBreakRsp DEFAULT_INSTANCE = new MissionWaypointBreakRsp();
        private static final Parser<MissionWaypointBreakRsp> PARSER = new AbstractParser<MissionWaypointBreakRsp>() { // from class: autel.protocol.MissionWaypoint.MissionWaypointBreakRsp.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionWaypointBreakRsp m6758parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionWaypointBreakRsp(codedInputStream, extensionRegistryLite);
            }
        };
        private int missionId_;
        private int executeIndex_;
        private int missionType_;
        private int lat_;
        private int lon_;
        private int alt_;
        private int status_;
        private int executeStatus_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionWaypointBreakRsp$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionWaypointBreakRspOrBuilder {
            private int missionId_;
            private int executeIndex_;
            private int missionType_;
            private int lat_;
            private int lon_;
            private int alt_;
            private int status_;
            private int executeStatus_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionWaypointBreakRsp_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionWaypointBreakRsp_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionWaypointBreakRsp.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6791clear() {
                super.clear();
                this.missionId_ = 0;
                this.executeIndex_ = 0;
                this.missionType_ = 0;
                this.lat_ = 0;
                this.lon_ = 0;
                this.alt_ = 0;
                this.status_ = 0;
                this.executeStatus_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionWaypointBreakRsp_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionWaypointBreakRsp m6793getDefaultInstanceForType() {
                return MissionWaypointBreakRsp.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionWaypointBreakRsp m6790build() throws UninitializedMessageException {
                MissionWaypointBreakRsp missionWaypointBreakRspM6789buildPartial = m6789buildPartial();
                if (missionWaypointBreakRspM6789buildPartial.isInitialized()) {
                    return missionWaypointBreakRspM6789buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionWaypointBreakRspM6789buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionWaypointBreakRsp m6789buildPartial() {
                MissionWaypointBreakRsp missionWaypointBreakRsp = new MissionWaypointBreakRsp(this);
                missionWaypointBreakRsp.missionId_ = this.missionId_;
                missionWaypointBreakRsp.executeIndex_ = this.executeIndex_;
                missionWaypointBreakRsp.missionType_ = this.missionType_;
                missionWaypointBreakRsp.lat_ = this.lat_;
                missionWaypointBreakRsp.lon_ = this.lon_;
                missionWaypointBreakRsp.alt_ = this.alt_;
                missionWaypointBreakRsp.status_ = this.status_;
                missionWaypointBreakRsp.executeStatus_ = this.executeStatus_;
                onBuilt();
                return missionWaypointBreakRsp;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6796clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6780setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6779clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6778clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6777setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6776addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6785mergeFrom(Message message) {
                if (message instanceof MissionWaypointBreakRsp) {
                    return mergeFrom((MissionWaypointBreakRsp) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionWaypointBreakRsp missionWaypointBreakRsp) {
                if (missionWaypointBreakRsp == MissionWaypointBreakRsp.getDefaultInstance()) {
                    return this;
                }
                if (missionWaypointBreakRsp.getMissionId() != 0) {
                    setMissionId(missionWaypointBreakRsp.getMissionId());
                }
                if (missionWaypointBreakRsp.getExecuteIndex() != 0) {
                    setExecuteIndex(missionWaypointBreakRsp.getExecuteIndex());
                }
                if (missionWaypointBreakRsp.getMissionType() != 0) {
                    setMissionType(missionWaypointBreakRsp.getMissionType());
                }
                if (missionWaypointBreakRsp.getLat() != 0) {
                    setLat(missionWaypointBreakRsp.getLat());
                }
                if (missionWaypointBreakRsp.getLon() != 0) {
                    setLon(missionWaypointBreakRsp.getLon());
                }
                if (missionWaypointBreakRsp.getAlt() != 0) {
                    setAlt(missionWaypointBreakRsp.getAlt());
                }
                if (missionWaypointBreakRsp.getStatus() != 0) {
                    setStatus(missionWaypointBreakRsp.getStatus());
                }
                if (missionWaypointBreakRsp.getExecuteStatus() != 0) {
                    setExecuteStatus(missionWaypointBreakRsp.getExecuteStatus());
                }
                m6774mergeUnknownFields(((GeneratedMessageV3) missionWaypointBreakRsp).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6794mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionWaypointBreakRsp missionWaypointBreakRsp = null;
                try {
                    try {
                        missionWaypointBreakRsp = (MissionWaypointBreakRsp) MissionWaypointBreakRsp.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionWaypointBreakRsp.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionWaypointBreakRsp) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
            public int getMissionId() {
                return this.missionId_;
            }

            public Builder setMissionId(int i) {
                this.missionId_ = i;
                onChanged();
                return this;
            }

            public Builder clearMissionId() {
                this.missionId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
            public int getExecuteIndex() {
                return this.executeIndex_;
            }

            public Builder setExecuteIndex(int i) {
                this.executeIndex_ = i;
                onChanged();
                return this;
            }

            public Builder clearExecuteIndex() {
                this.executeIndex_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
            public int getMissionType() {
                return this.missionType_;
            }

            public Builder setMissionType(int i) {
                this.missionType_ = i;
                onChanged();
                return this;
            }

            public Builder clearMissionType() {
                this.missionType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
            public int getLat() {
                return this.lat_;
            }

            public Builder setLat(int i) {
                this.lat_ = i;
                onChanged();
                return this;
            }

            public Builder clearLat() {
                this.lat_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
            public int getLon() {
                return this.lon_;
            }

            public Builder setLon(int i) {
                this.lon_ = i;
                onChanged();
                return this;
            }

            public Builder clearLon() {
                this.lon_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
            public int getAlt() {
                return this.alt_;
            }

            public Builder setAlt(int i) {
                this.alt_ = i;
                onChanged();
                return this;
            }

            public Builder clearAlt() {
                this.alt_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
            public int getExecuteStatus() {
                return this.executeStatus_;
            }

            public Builder setExecuteStatus(int i) {
                this.executeStatus_ = i;
                onChanged();
                return this;
            }

            public Builder clearExecuteStatus() {
                this.executeStatus_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6775setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6774mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionWaypointBreakRsp(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionWaypointBreakRsp() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private MissionWaypointBreakRsp(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.missionId_ = codedInputStream.readInt32();
                                } else if (tag == 16) {
                                    this.executeIndex_ = codedInputStream.readInt32();
                                } else if (tag == 24) {
                                    this.missionType_ = codedInputStream.readInt32();
                                } else if (tag == 32) {
                                    this.lat_ = codedInputStream.readInt32();
                                } else if (tag == 40) {
                                    this.lon_ = codedInputStream.readInt32();
                                } else if (tag == 48) {
                                    this.alt_ = codedInputStream.readInt32();
                                } else if (tag == 56) {
                                    this.status_ = codedInputStream.readInt32();
                                } else if (tag == 64) {
                                    this.executeStatus_ = codedInputStream.readInt32();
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
            return MissionWaypoint.internal_static_autel_protocol_MissionWaypointBreakRsp_descriptor;
        }

        public static MissionWaypointBreakRsp parseFrom(ByteBuffer byteBuffer) {
            return (MissionWaypointBreakRsp) PARSER.parseFrom(byteBuffer);
        }

        public static MissionWaypointBreakRsp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionWaypointBreakRsp) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionWaypointBreakRsp parseFrom(ByteString byteString) {
            return (MissionWaypointBreakRsp) PARSER.parseFrom(byteString);
        }

        public static MissionWaypointBreakRsp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionWaypointBreakRsp) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionWaypointBreakRsp parseFrom(byte[] bArr) {
            return (MissionWaypointBreakRsp) PARSER.parseFrom(bArr);
        }

        public static MissionWaypointBreakRsp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionWaypointBreakRsp) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionWaypointBreakRsp parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionWaypointBreakRsp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionWaypointBreakRsp parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionWaypointBreakRsp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionWaypointBreakRsp parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionWaypointBreakRsp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6754toBuilder();
        }

        public static Builder newBuilder(MissionWaypointBreakRsp missionWaypointBreakRsp) {
            return DEFAULT_INSTANCE.m6754toBuilder().mergeFrom(missionWaypointBreakRsp);
        }

        public static MissionWaypointBreakRsp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionWaypointBreakRsp> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionWaypointBreakRsp();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionWaypointBreakRsp_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionWaypointBreakRsp.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
        public int getMissionId() {
            return this.missionId_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
        public int getExecuteIndex() {
            return this.executeIndex_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
        public int getMissionType() {
            return this.missionType_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
        public int getLat() {
            return this.lat_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
        public int getLon() {
            return this.lon_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
        public int getAlt() {
            return this.alt_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
        public int getStatus() {
            return this.status_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointBreakRspOrBuilder
        public int getExecuteStatus() {
            return this.executeStatus_;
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
            int i = this.missionId_;
            if (i != 0) {
                codedOutputStream.writeInt32(1, i);
            }
            int i2 = this.executeIndex_;
            if (i2 != 0) {
                codedOutputStream.writeInt32(2, i2);
            }
            int i3 = this.missionType_;
            if (i3 != 0) {
                codedOutputStream.writeInt32(3, i3);
            }
            int i4 = this.lat_;
            if (i4 != 0) {
                codedOutputStream.writeInt32(4, i4);
            }
            int i5 = this.lon_;
            if (i5 != 0) {
                codedOutputStream.writeInt32(5, i5);
            }
            int i6 = this.alt_;
            if (i6 != 0) {
                codedOutputStream.writeInt32(6, i6);
            }
            int i7 = this.status_;
            if (i7 != 0) {
                codedOutputStream.writeInt32(7, i7);
            }
            int i8 = this.executeStatus_;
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
            int i2 = this.missionId_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(1, i2) + 0;
            }
            int i3 = this.executeIndex_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i3) + iComputeInt32Size;
            }
            int i4 = this.missionType_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(3, i4) + iComputeInt32Size;
            }
            int i5 = this.lat_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(4, i5) + iComputeInt32Size;
            }
            int i6 = this.lon_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(5, i6) + iComputeInt32Size;
            }
            int i7 = this.alt_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(6, i7) + iComputeInt32Size;
            }
            int i8 = this.status_;
            if (i8 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(7, i8) + iComputeInt32Size;
            }
            int i9 = this.executeStatus_;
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
            if (!(obj instanceof MissionWaypointBreakRsp)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionWaypointBreakRsp missionWaypointBreakRsp = (MissionWaypointBreakRsp) obj;
            return getMissionId() == missionWaypointBreakRsp.getMissionId() && getExecuteIndex() == missionWaypointBreakRsp.getExecuteIndex() && getMissionType() == missionWaypointBreakRsp.getMissionType() && getLat() == missionWaypointBreakRsp.getLat() && getLon() == missionWaypointBreakRsp.getLon() && getAlt() == missionWaypointBreakRsp.getAlt() && getStatus() == missionWaypointBreakRsp.getStatus() && getExecuteStatus() == missionWaypointBreakRsp.getExecuteStatus() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionWaypointBreakRsp).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getExecuteStatus() + ((((getStatus() + ((((getAlt() + ((((getLon() + ((((getLat() + ((((getMissionType() + ((((getExecuteIndex() + ((((getMissionId() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6755newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6754toBuilder() {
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
        public Builder m6751newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionWaypointBreakRsp> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionWaypointBreakRsp m6757getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionWaypointBreakRspOrBuilder.class */
    public interface MissionWaypointBreakRspOrBuilder extends MessageOrBuilder {
        int getMissionId();

        int getExecuteIndex();

        int getMissionType();

        int getLat();

        int getLon();

        int getAlt();

        int getStatus();

        int getExecuteStatus();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionWaypointGUID.class */
    public static final class MissionWaypointGUID extends GeneratedMessageV3 implements MissionWaypointGUIDOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int GUID_FIELD_NUMBER = 1;
        private static final MissionWaypointGUID DEFAULT_INSTANCE = new MissionWaypointGUID();
        private static final Parser<MissionWaypointGUID> PARSER = new AbstractParser<MissionWaypointGUID>() { // from class: autel.protocol.MissionWaypoint.MissionWaypointGUID.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionWaypointGUID m6805parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionWaypointGUID(codedInputStream, extensionRegistryLite);
            }
        };
        private int guid_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionWaypointGUID$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionWaypointGUIDOrBuilder {
            private int guid_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionWaypointGUID_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionWaypointGUID_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionWaypointGUID.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6838clear() {
                super.clear();
                this.guid_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionWaypointGUID_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionWaypointGUID m6840getDefaultInstanceForType() {
                return MissionWaypointGUID.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionWaypointGUID m6837build() throws UninitializedMessageException {
                MissionWaypointGUID missionWaypointGUIDM6836buildPartial = m6836buildPartial();
                if (missionWaypointGUIDM6836buildPartial.isInitialized()) {
                    return missionWaypointGUIDM6836buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionWaypointGUIDM6836buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionWaypointGUID m6836buildPartial() {
                MissionWaypointGUID missionWaypointGUID = new MissionWaypointGUID(this);
                missionWaypointGUID.guid_ = this.guid_;
                onBuilt();
                return missionWaypointGUID;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6843clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6827setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6826clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6825clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6824setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6823addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6832mergeFrom(Message message) {
                if (message instanceof MissionWaypointGUID) {
                    return mergeFrom((MissionWaypointGUID) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionWaypointGUID missionWaypointGUID) {
                if (missionWaypointGUID == MissionWaypointGUID.getDefaultInstance()) {
                    return this;
                }
                if (missionWaypointGUID.getGuid() != 0) {
                    setGuid(missionWaypointGUID.getGuid());
                }
                m6821mergeUnknownFields(((GeneratedMessageV3) missionWaypointGUID).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6841mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionWaypointGUID missionWaypointGUID = null;
                try {
                    try {
                        missionWaypointGUID = (MissionWaypointGUID) MissionWaypointGUID.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionWaypointGUID.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionWaypointGUID) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointGUIDOrBuilder
            public int getGuid() {
                return this.guid_;
            }

            public Builder setGuid(int i) {
                this.guid_ = i;
                onChanged();
                return this;
            }

            public Builder clearGuid() {
                this.guid_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6822setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6821mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionWaypointGUID(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionWaypointGUID() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.google.protobuf.UninitializedMessageException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.google.protobuf.InvalidProtocolBufferException] */
        private MissionWaypointGUID(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                    this.guid_ = codedInputStream.readInt32();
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
            return MissionWaypoint.internal_static_autel_protocol_MissionWaypointGUID_descriptor;
        }

        public static MissionWaypointGUID parseFrom(ByteBuffer byteBuffer) {
            return (MissionWaypointGUID) PARSER.parseFrom(byteBuffer);
        }

        public static MissionWaypointGUID parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionWaypointGUID) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionWaypointGUID parseFrom(ByteString byteString) {
            return (MissionWaypointGUID) PARSER.parseFrom(byteString);
        }

        public static MissionWaypointGUID parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionWaypointGUID) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionWaypointGUID parseFrom(byte[] bArr) {
            return (MissionWaypointGUID) PARSER.parseFrom(bArr);
        }

        public static MissionWaypointGUID parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionWaypointGUID) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionWaypointGUID parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionWaypointGUID parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionWaypointGUID parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionWaypointGUID parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionWaypointGUID parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionWaypointGUID parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6801toBuilder();
        }

        public static Builder newBuilder(MissionWaypointGUID missionWaypointGUID) {
            return DEFAULT_INSTANCE.m6801toBuilder().mergeFrom(missionWaypointGUID);
        }

        public static MissionWaypointGUID getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionWaypointGUID> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionWaypointGUID();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionWaypointGUID_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionWaypointGUID.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointGUIDOrBuilder
        public int getGuid() {
            return this.guid_;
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
            int i = this.guid_;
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
            int i2 = this.guid_;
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
            if (!(obj instanceof MissionWaypointGUID)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionWaypointGUID missionWaypointGUID = (MissionWaypointGUID) obj;
            return getGuid() == missionWaypointGUID.getGuid() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionWaypointGUID).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getGuid() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6802newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6801toBuilder() {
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
        public Builder m6798newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionWaypointGUID> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionWaypointGUID m6804getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionWaypointGUIDOrBuilder.class */
    public interface MissionWaypointGUIDOrBuilder extends MessageOrBuilder {
        int getGuid();
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionWaypointStatusReportNtfy.class */
    public static final class MissionWaypointStatusReportNtfy extends GeneratedMessageV3 implements MissionWaypointStatusReportNtfyOrBuilder {
        private static final long serialVersionUID = 0;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        public static final int MISSION_ID_FIELD_NUMBER = 2;
        public static final int WP_SEQ_FIELD_NUMBER = 3;
        public static final int REMAIN_DISTANCE_FIELD_NUMBER = 4;
        public static final int MISSION_TYPE_FIELD_NUMBER = 5;
        public static final int PHOTO_NUM_FIELD_NUMBER = 6;
        public static final int REMAIN_TIME_FIELD_NUMBER = 7;
        public static final int STATUS_FIELD_NUMBER = 8;
        public static final int GUID_FIELD_NUMBER = 9;
        public static final int PERCENT_FIELD_NUMBER = 10;
        public static final int ARRIVED_FIELD_NUMBER = 11;
        public static final int ACTION_SEQ_FIELD_NUMBER = 12;
        public static final int SPEED_SET_FIELD_NUMBER = 13;
        private static final MissionWaypointStatusReportNtfy DEFAULT_INSTANCE = new MissionWaypointStatusReportNtfy();
        private static final Parser<MissionWaypointStatusReportNtfy> PARSER = new AbstractParser<MissionWaypointStatusReportNtfy>() { // from class: autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfy.1
            /* renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MissionWaypointStatusReportNtfy m6852parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new MissionWaypointStatusReportNtfy(codedInputStream, extensionRegistryLite);
            }
        };
        private long timestamp_;
        private int missionId_;
        private int wpSeq_;
        private int remainDistance_;
        private int missionType_;
        private int photoNum_;
        private int remainTime_;
        private int status_;
        private int guid_;
        private int percent_;
        private int arrived_;
        private int actionSeq_;
        private int speedSet_;
        private byte memoizedIsInitialized;

        /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionWaypointStatusReportNtfy$Builder.class */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MissionWaypointStatusReportNtfyOrBuilder {
            private long timestamp_;
            private int missionId_;
            private int wpSeq_;
            private int remainDistance_;
            private int missionType_;
            private int photoNum_;
            private int remainTime_;
            private int status_;
            private int guid_;
            private int percent_;
            private int arrived_;
            private int actionSeq_;
            private int speedSet_;

            public static final Descriptors.Descriptor getDescriptor() {
                return MissionWaypoint.internal_static_autel_protocol_MissionWaypointStatusReportNtfy_descriptor;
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
                return MissionWaypoint.internal_static_autel_protocol_MissionWaypointStatusReportNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionWaypointStatusReportNtfy.class, Builder.class);
            }

            /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6885clear() {
                super.clear();
                this.timestamp_ = MissionWaypointStatusReportNtfy.serialVersionUID;
                this.missionId_ = 0;
                this.wpSeq_ = 0;
                this.remainDistance_ = 0;
                this.missionType_ = 0;
                this.photoNum_ = 0;
                this.remainTime_ = 0;
                this.status_ = 0;
                this.guid_ = 0;
                this.percent_ = 0;
                this.arrived_ = 0;
                this.actionSeq_ = 0;
                this.speedSet_ = 0;
                return this;
            }

            public Descriptors.Descriptor getDescriptorForType() {
                return MissionWaypoint.internal_static_autel_protocol_MissionWaypointStatusReportNtfy_descriptor;
            }

            /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionWaypointStatusReportNtfy m6887getDefaultInstanceForType() {
                return MissionWaypointStatusReportNtfy.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionWaypointStatusReportNtfy m6884build() throws UninitializedMessageException {
                MissionWaypointStatusReportNtfy missionWaypointStatusReportNtfyM6883buildPartial = m6883buildPartial();
                if (missionWaypointStatusReportNtfyM6883buildPartial.isInitialized()) {
                    return missionWaypointStatusReportNtfyM6883buildPartial;
                }
                throw GeneratedMessageV3.Builder.newUninitializedMessageException(missionWaypointStatusReportNtfyM6883buildPartial);
            }

            /* renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MissionWaypointStatusReportNtfy m6883buildPartial() {
                MissionWaypointStatusReportNtfy missionWaypointStatusReportNtfy = new MissionWaypointStatusReportNtfy(this);
                missionWaypointStatusReportNtfy.timestamp_ = this.timestamp_;
                missionWaypointStatusReportNtfy.missionId_ = this.missionId_;
                missionWaypointStatusReportNtfy.wpSeq_ = this.wpSeq_;
                missionWaypointStatusReportNtfy.remainDistance_ = this.remainDistance_;
                missionWaypointStatusReportNtfy.missionType_ = this.missionType_;
                missionWaypointStatusReportNtfy.photoNum_ = this.photoNum_;
                missionWaypointStatusReportNtfy.remainTime_ = this.remainTime_;
                missionWaypointStatusReportNtfy.status_ = this.status_;
                missionWaypointStatusReportNtfy.guid_ = this.guid_;
                missionWaypointStatusReportNtfy.percent_ = this.percent_;
                missionWaypointStatusReportNtfy.arrived_ = this.arrived_;
                missionWaypointStatusReportNtfy.actionSeq_ = this.actionSeq_;
                missionWaypointStatusReportNtfy.speedSet_ = this.speedSet_;
                onBuilt();
                return missionWaypointStatusReportNtfy;
            }

            /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6890clone() {
                return (Builder) super.clone();
            }

            /* renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6874setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6873clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6872clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6871setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6870addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6879mergeFrom(Message message) {
                if (message instanceof MissionWaypointStatusReportNtfy) {
                    return mergeFrom((MissionWaypointStatusReportNtfy) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MissionWaypointStatusReportNtfy missionWaypointStatusReportNtfy) {
                if (missionWaypointStatusReportNtfy == MissionWaypointStatusReportNtfy.getDefaultInstance()) {
                    return this;
                }
                if (missionWaypointStatusReportNtfy.getTimestamp() != MissionWaypointStatusReportNtfy.serialVersionUID) {
                    setTimestamp(missionWaypointStatusReportNtfy.getTimestamp());
                }
                if (missionWaypointStatusReportNtfy.getMissionId() != 0) {
                    setMissionId(missionWaypointStatusReportNtfy.getMissionId());
                }
                if (missionWaypointStatusReportNtfy.getWpSeq() != 0) {
                    setWpSeq(missionWaypointStatusReportNtfy.getWpSeq());
                }
                if (missionWaypointStatusReportNtfy.getRemainDistance() != 0) {
                    setRemainDistance(missionWaypointStatusReportNtfy.getRemainDistance());
                }
                if (missionWaypointStatusReportNtfy.getMissionType() != 0) {
                    setMissionType(missionWaypointStatusReportNtfy.getMissionType());
                }
                if (missionWaypointStatusReportNtfy.getPhotoNum() != 0) {
                    setPhotoNum(missionWaypointStatusReportNtfy.getPhotoNum());
                }
                if (missionWaypointStatusReportNtfy.getRemainTime() != 0) {
                    setRemainTime(missionWaypointStatusReportNtfy.getRemainTime());
                }
                if (missionWaypointStatusReportNtfy.getStatus() != 0) {
                    setStatus(missionWaypointStatusReportNtfy.getStatus());
                }
                if (missionWaypointStatusReportNtfy.getGuid() != 0) {
                    setGuid(missionWaypointStatusReportNtfy.getGuid());
                }
                if (missionWaypointStatusReportNtfy.getPercent() != 0) {
                    setPercent(missionWaypointStatusReportNtfy.getPercent());
                }
                if (missionWaypointStatusReportNtfy.getArrived() != 0) {
                    setArrived(missionWaypointStatusReportNtfy.getArrived());
                }
                if (missionWaypointStatusReportNtfy.getActionSeq() != 0) {
                    setActionSeq(missionWaypointStatusReportNtfy.getActionSeq());
                }
                if (missionWaypointStatusReportNtfy.getSpeedSet() != 0) {
                    setSpeedSet(missionWaypointStatusReportNtfy.getSpeedSet());
                }
                m6868mergeUnknownFields(((GeneratedMessageV3) missionWaypointStatusReportNtfy).unknownFields);
                onChanged();
                return this;
            }

            public final boolean isInitialized() {
                return true;
            }

            /* renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6888mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                MissionWaypointStatusReportNtfy missionWaypointStatusReportNtfy = null;
                try {
                    try {
                        missionWaypointStatusReportNtfy = (MissionWaypointStatusReportNtfy) MissionWaypointStatusReportNtfy.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        e.getUnfinishedMessage();
                        throw missionWaypointStatusReportNtfy.unwrapIOException();
                    }
                } finally {
                    if (0 != 0) {
                        mergeFrom((MissionWaypointStatusReportNtfy) null);
                    }
                }
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public long getTimestamp() {
                return this.timestamp_;
            }

            public Builder setTimestamp(long j) {
                this.timestamp_ = j;
                onChanged();
                return this;
            }

            public Builder clearTimestamp() {
                this.timestamp_ = MissionWaypointStatusReportNtfy.serialVersionUID;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public int getMissionId() {
                return this.missionId_;
            }

            public Builder setMissionId(int i) {
                this.missionId_ = i;
                onChanged();
                return this;
            }

            public Builder clearMissionId() {
                this.missionId_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public int getWpSeq() {
                return this.wpSeq_;
            }

            public Builder setWpSeq(int i) {
                this.wpSeq_ = i;
                onChanged();
                return this;
            }

            public Builder clearWpSeq() {
                this.wpSeq_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public int getRemainDistance() {
                return this.remainDistance_;
            }

            public Builder setRemainDistance(int i) {
                this.remainDistance_ = i;
                onChanged();
                return this;
            }

            public Builder clearRemainDistance() {
                this.remainDistance_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public int getMissionType() {
                return this.missionType_;
            }

            public Builder setMissionType(int i) {
                this.missionType_ = i;
                onChanged();
                return this;
            }

            public Builder clearMissionType() {
                this.missionType_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public int getPhotoNum() {
                return this.photoNum_;
            }

            public Builder setPhotoNum(int i) {
                this.photoNum_ = i;
                onChanged();
                return this;
            }

            public Builder clearPhotoNum() {
                this.photoNum_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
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

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public int getGuid() {
                return this.guid_;
            }

            public Builder setGuid(int i) {
                this.guid_ = i;
                onChanged();
                return this;
            }

            public Builder clearGuid() {
                this.guid_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public int getPercent() {
                return this.percent_;
            }

            public Builder setPercent(int i) {
                this.percent_ = i;
                onChanged();
                return this;
            }

            public Builder clearPercent() {
                this.percent_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public int getArrived() {
                return this.arrived_;
            }

            public Builder setArrived(int i) {
                this.arrived_ = i;
                onChanged();
                return this;
            }

            public Builder clearArrived() {
                this.arrived_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public int getActionSeq() {
                return this.actionSeq_;
            }

            public Builder setActionSeq(int i) {
                this.actionSeq_ = i;
                onChanged();
                return this;
            }

            public Builder clearActionSeq() {
                this.actionSeq_ = 0;
                onChanged();
                return this;
            }

            @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
            public int getSpeedSet() {
                return this.speedSet_;
            }

            public Builder setSpeedSet(int i) {
                this.speedSet_ = i;
                onChanged();
                return this;
            }

            public Builder clearSpeedSet() {
                this.speedSet_ = 0;
                onChanged();
                return this;
            }

            /* renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6869setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6868mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        private MissionWaypointStatusReportNtfy(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private MissionWaypointStatusReportNtfy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [com.google.protobuf.InvalidProtocolBufferException] */
        /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.google.protobuf.UninitializedMessageException] */
        private MissionWaypointStatusReportNtfy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.timestamp_ = codedInputStream.readUInt64();
                                continue;
                            case 16:
                                this.missionId_ = codedInputStream.readInt32();
                                continue;
                            case 24:
                                this.wpSeq_ = codedInputStream.readUInt32();
                                continue;
                            case 32:
                                this.remainDistance_ = codedInputStream.readUInt32();
                                continue;
                            case 40:
                                this.missionType_ = codedInputStream.readUInt32();
                                continue;
                            case 48:
                                this.photoNum_ = codedInputStream.readUInt32();
                                continue;
                            case INERTIAL_CARRIER_VALUE:
                                this.remainTime_ = codedInputStream.readUInt32();
                                continue;
                            case 64:
                                this.status_ = codedInputStream.readUInt32();
                                continue;
                            case 72:
                                this.guid_ = codedInputStream.readInt32();
                                continue;
                            case DroneSystemStateLFNtfyBean.GPS_MIDDLE /* 80 */:
                                this.percent_ = codedInputStream.readInt32();
                                continue;
                            case 88:
                                this.arrived_ = codedInputStream.readUInt32();
                                continue;
                            case 96:
                                this.actionSeq_ = codedInputStream.readUInt32();
                                continue;
                            case 104:
                                this.speedSet_ = codedInputStream.readInt32();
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
            return MissionWaypoint.internal_static_autel_protocol_MissionWaypointStatusReportNtfy_descriptor;
        }

        public static MissionWaypointStatusReportNtfy parseFrom(ByteBuffer byteBuffer) {
            return (MissionWaypointStatusReportNtfy) PARSER.parseFrom(byteBuffer);
        }

        public static MissionWaypointStatusReportNtfy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionWaypointStatusReportNtfy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MissionWaypointStatusReportNtfy parseFrom(ByteString byteString) {
            return (MissionWaypointStatusReportNtfy) PARSER.parseFrom(byteString);
        }

        public static MissionWaypointStatusReportNtfy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionWaypointStatusReportNtfy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MissionWaypointStatusReportNtfy parseFrom(byte[] bArr) {
            return (MissionWaypointStatusReportNtfy) PARSER.parseFrom(bArr);
        }

        public static MissionWaypointStatusReportNtfy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (MissionWaypointStatusReportNtfy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MissionWaypointStatusReportNtfy parseFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MissionWaypointStatusReportNtfy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionWaypointStatusReportNtfy parseDelimitedFrom(InputStream inputStream) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MissionWaypointStatusReportNtfy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MissionWaypointStatusReportNtfy parseFrom(CodedInputStream codedInputStream) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MissionWaypointStatusReportNtfy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6848toBuilder();
        }

        public static Builder newBuilder(MissionWaypointStatusReportNtfy missionWaypointStatusReportNtfy) {
            return DEFAULT_INSTANCE.m6848toBuilder().mergeFrom(missionWaypointStatusReportNtfy);
        }

        public static MissionWaypointStatusReportNtfy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MissionWaypointStatusReportNtfy> parser() {
            return PARSER;
        }

        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MissionWaypointStatusReportNtfy();
        }

        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return MissionWaypoint.internal_static_autel_protocol_MissionWaypointStatusReportNtfy_fieldAccessorTable.ensureFieldAccessorsInitialized(MissionWaypointStatusReportNtfy.class, Builder.class);
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public long getTimestamp() {
            return this.timestamp_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getMissionId() {
            return this.missionId_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getWpSeq() {
            return this.wpSeq_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getRemainDistance() {
            return this.remainDistance_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getMissionType() {
            return this.missionType_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getPhotoNum() {
            return this.photoNum_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getRemainTime() {
            return this.remainTime_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getStatus() {
            return this.status_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getGuid() {
            return this.guid_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getPercent() {
            return this.percent_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getArrived() {
            return this.arrived_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getActionSeq() {
            return this.actionSeq_;
        }

        @Override // autel.protocol.MissionWaypoint.MissionWaypointStatusReportNtfyOrBuilder
        public int getSpeedSet() {
            return this.speedSet_;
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
            int i = this.missionId_;
            if (i != 0) {
                codedOutputStream.writeInt32(2, i);
            }
            int i2 = this.wpSeq_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(3, i2);
            }
            int i3 = this.remainDistance_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(4, i3);
            }
            int i4 = this.missionType_;
            if (i4 != 0) {
                codedOutputStream.writeUInt32(5, i4);
            }
            int i5 = this.photoNum_;
            if (i5 != 0) {
                codedOutputStream.writeUInt32(6, i5);
            }
            int i6 = this.remainTime_;
            if (i6 != 0) {
                codedOutputStream.writeUInt32(7, i6);
            }
            int i7 = this.status_;
            if (i7 != 0) {
                codedOutputStream.writeUInt32(8, i7);
            }
            int i8 = this.guid_;
            if (i8 != 0) {
                codedOutputStream.writeInt32(9, i8);
            }
            int i9 = this.percent_;
            if (i9 != 0) {
                codedOutputStream.writeInt32(10, i9);
            }
            int i10 = this.arrived_;
            if (i10 != 0) {
                codedOutputStream.writeUInt32(11, i10);
            }
            int i11 = this.actionSeq_;
            if (i11 != 0) {
                codedOutputStream.writeUInt32(12, i11);
            }
            int i12 = this.speedSet_;
            if (i12 != 0) {
                codedOutputStream.writeInt32(13, i12);
            }
            ((GeneratedMessageV3) this).unknownFields.writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((GeneratedMessageV3) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeInt32Size = 0;
            long j = this.timestamp_;
            if (j != serialVersionUID) {
                iComputeInt32Size = CodedOutputStream.computeUInt64Size(1, j) + 0;
            }
            int i2 = this.missionId_;
            if (i2 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(2, i2) + iComputeInt32Size;
            }
            int i3 = this.wpSeq_;
            if (i3 != 0) {
                iComputeInt32Size = CodedOutputStream.computeUInt32Size(3, i3) + iComputeInt32Size;
            }
            int i4 = this.remainDistance_;
            if (i4 != 0) {
                iComputeInt32Size = CodedOutputStream.computeUInt32Size(4, i4) + iComputeInt32Size;
            }
            int i5 = this.missionType_;
            if (i5 != 0) {
                iComputeInt32Size = CodedOutputStream.computeUInt32Size(5, i5) + iComputeInt32Size;
            }
            int i6 = this.photoNum_;
            if (i6 != 0) {
                iComputeInt32Size = CodedOutputStream.computeUInt32Size(6, i6) + iComputeInt32Size;
            }
            int i7 = this.remainTime_;
            if (i7 != 0) {
                iComputeInt32Size = CodedOutputStream.computeUInt32Size(7, i7) + iComputeInt32Size;
            }
            int i8 = this.status_;
            if (i8 != 0) {
                iComputeInt32Size = CodedOutputStream.computeUInt32Size(8, i8) + iComputeInt32Size;
            }
            int i9 = this.guid_;
            if (i9 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(9, i9) + iComputeInt32Size;
            }
            int i10 = this.percent_;
            if (i10 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(10, i10) + iComputeInt32Size;
            }
            int i11 = this.arrived_;
            if (i11 != 0) {
                iComputeInt32Size = CodedOutputStream.computeUInt32Size(11, i11) + iComputeInt32Size;
            }
            int i12 = this.actionSeq_;
            if (i12 != 0) {
                iComputeInt32Size = CodedOutputStream.computeUInt32Size(12, i12) + iComputeInt32Size;
            }
            int i13 = this.speedSet_;
            if (i13 != 0) {
                iComputeInt32Size = CodedOutputStream.computeInt32Size(13, i13) + iComputeInt32Size;
            }
            int serializedSize = ((GeneratedMessageV3) this).unknownFields.getSerializedSize() + iComputeInt32Size;
            ((GeneratedMessageV3) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MissionWaypointStatusReportNtfy)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MissionWaypointStatusReportNtfy missionWaypointStatusReportNtfy = (MissionWaypointStatusReportNtfy) obj;
            return getTimestamp() == missionWaypointStatusReportNtfy.getTimestamp() && getMissionId() == missionWaypointStatusReportNtfy.getMissionId() && getWpSeq() == missionWaypointStatusReportNtfy.getWpSeq() && getRemainDistance() == missionWaypointStatusReportNtfy.getRemainDistance() && getMissionType() == missionWaypointStatusReportNtfy.getMissionType() && getPhotoNum() == missionWaypointStatusReportNtfy.getPhotoNum() && getRemainTime() == missionWaypointStatusReportNtfy.getRemainTime() && getStatus() == missionWaypointStatusReportNtfy.getStatus() && getGuid() == missionWaypointStatusReportNtfy.getGuid() && getPercent() == missionWaypointStatusReportNtfy.getPercent() && getArrived() == missionWaypointStatusReportNtfy.getArrived() && getActionSeq() == missionWaypointStatusReportNtfy.getActionSeq() && getSpeedSet() == missionWaypointStatusReportNtfy.getSpeedSet() && ((GeneratedMessageV3) this).unknownFields.equals(((GeneratedMessageV3) missionWaypointStatusReportNtfy).unknownFields);
        }

        public int hashCode() {
            int i = ((GeneratedMessageV3) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((GeneratedMessageV3) this).unknownFields.hashCode() + ((getSpeedSet() + ((((getActionSeq() + ((((getArrived() + ((((getPercent() + ((((getGuid() + ((((getStatus() + ((((getRemainTime() + ((((getPhotoNum() + ((((getMissionType() + ((((getRemainDistance() + ((((getWpSeq() + ((((getMissionId() + ((((Internal.hashLong(getTimestamp()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 13) * 53)) * 29);
            ((GeneratedMessageV3) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        /* renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6849newBuilderForType() {
            return newBuilder();
        }

        /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6848toBuilder() {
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
        public Builder m6845newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public Parser<MissionWaypointStatusReportNtfy> getParserForType() {
            return PARSER;
        }

        /* renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public MissionWaypointStatusReportNtfy m6851getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:autel/protocol/MissionWaypoint$MissionWaypointStatusReportNtfyOrBuilder.class */
    public interface MissionWaypointStatusReportNtfyOrBuilder extends MessageOrBuilder {
        long getTimestamp();

        int getMissionId();

        int getWpSeq();

        int getRemainDistance();

        int getMissionType();

        int getPhotoNum();

        int getRemainTime();

        int getStatus();

        int getGuid();

        int getPercent();

        int getArrived();

        int getActionSeq();

        int getSpeedSet();
    }

    private MissionWaypoint() {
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
        internal_static_autel_protocol_MissionWaypointStatusReportNtfy_descriptor = descriptor2;
        internal_static_autel_protocol_MissionWaypointStatusReportNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Timestamp", "MissionId", "WpSeq", "RemainDistance", "MissionType", "PhotoNum", "RemainTime", "Status", "Guid", "Percent", "Arrived", "ActionSeq", "SpeedSet"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_autel_protocol_MissionWaypointBreakRsp_descriptor = descriptor3;
        internal_static_autel_protocol_MissionWaypointBreakRsp_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"MissionId", "ExecuteIndex", "MissionType", "Lat", "Lon", "Alt", "Status", "ExecuteStatus"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_autel_protocol_MissionWaypointGUID_descriptor = descriptor4;
        internal_static_autel_protocol_MissionWaypointGUID_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Guid"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_autel_protocol_MissionInterestPointStartMsg_descriptor = descriptor5;
        internal_static_autel_protocol_MissionInterestPointStartMsg_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Latitude", "Longitude", "Altitude", "MissionType", "Speed", "Radius", "ReqId"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_autel_protocol_MissionInterestPointStatusReportNtfy_descriptor = descriptor6;
        internal_static_autel_protocol_MissionInterestPointStatusReportNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Timestamp", "MissionId", "RemainDistance", "RemainTime", "MissionType", "Percent", "Status"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(5);
        internal_static_autel_protocol_MissionInterestPointInfoNtfy_descriptor = descriptor7;
        internal_static_autel_protocol_MissionInterestPointInfoNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"ReqId", "Status", "Latitude", "Longitude", "Altitude"});
        Descriptors.Descriptor descriptor8 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(6);
        internal_static_autel_protocol_MissionInterestPointCreatePointMsg_descriptor = descriptor8;
        internal_static_autel_protocol_MissionInterestPointCreatePointMsg_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"StartX", "StartY", "Width", "Height"});
        Descriptors.Descriptor descriptor9 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(7);
        internal_static_autel_protocol_MissionInterestPointCreatePointRsp_descriptor = descriptor9;
        internal_static_autel_protocol_MissionInterestPointCreatePointRsp_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"Latitude", "Longitude", "Altitude"});
        Descriptors.Descriptor descriptor10 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(8);
        internal_static_autel_protocol_MissionSwarmUploadFileNtfy_descriptor = descriptor10;
        internal_static_autel_protocol_MissionSwarmUploadFileNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"MissionId", "FileType", "ResultCode"});
        Descriptors.Descriptor descriptor11 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(9);
        internal_static_autel_protocol_MissionSwarmInfo_descriptor = descriptor11;
        internal_static_autel_protocol_MissionSwarmInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[]{"MissionId", "StartTime"});
        Descriptors.Descriptor descriptor12 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(10);
        internal_static_autel_protocol_MissionSwarmStatusNtfy_descriptor = descriptor12;
        internal_static_autel_protocol_MissionSwarmStatusNtfy_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor12, new String[]{"TaskPointIndex", "Status", "RunTaskType", "TaskStageIndex", "MissionId"});
    }
}
