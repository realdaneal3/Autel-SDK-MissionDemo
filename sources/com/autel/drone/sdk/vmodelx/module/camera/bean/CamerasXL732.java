package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.autel.drone.sdk.pbprotocol.constants.CameraKeyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732.class */
public class CamerasXL732 {

    @SerializedName("Gimbal")
    private Gimbal gimbal;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal.class */
    public static class Gimbal {

        @SerializedName("Verion")
        private String verion;

        @SerializedName("Type")
        private String type;

        @SerializedName("WideAngle")
        private WideAngle wideAngle;

        @SerializedName("TeleZoom")
        private TeleZoom teleZoom;

        @SerializedName("Thermal")
        private Thermal thermal;

        @SerializedName("TeleThermal")
        private TeleThermal teleThermal;

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$Task.class */
        public static class Task {

            @SerializedName("WorkMode")
            private WorkMode workMode;

            @SerializedName("PhotoResolution")
            private PhotoResolution photoResolution;

            @SerializedName("ResolutionAndFrameRate")
            private ResolutionAndFrameRate resolutionAndFrameRate;

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$Task$PhotoResolution.class */
            public static class PhotoResolution {

                @SerializedName("Default")
                private List<String> defaultX;

                public List<String> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<String> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$Task$ResolutionAndFrameRate.class */
            public static class ResolutionAndFrameRate {

                @SerializedName("Default")
                private Default defaultX;

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$Task$ResolutionAndFrameRate$Default.class */
                public static class Default {

                    @SerializedName("3840x2160")
                    private List<String> $3840x2160;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$Task$WorkMode.class */
            public static class WorkMode {

                @SerializedName("Default")
                private List<Integer> defaultX;

                @SerializedName(CameraKeyConstants.HDR)
                private List<Integer> hdr;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }

                public List<Integer> getHdr() {
                    return this.hdr;
                }

                public void setHdr(List<Integer> list) {
                    this.hdr = list;
                }
            }

            public WorkMode getWorkMode() {
                return this.workMode;
            }

            public void setWorkMode(WorkMode workMode) {
                this.workMode = workMode;
            }

            public PhotoResolution getPhotoResolution() {
                return this.photoResolution;
            }

            public void setPhotoResolution(PhotoResolution photoResolution) {
                this.photoResolution = photoResolution;
            }

            public ResolutionAndFrameRate getResolutionAndFrameRate() {
                return this.resolutionAndFrameRate;
            }

            public void setResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate) {
                this.resolutionAndFrameRate = resolutionAndFrameRate;
            }
        }

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom.class */
        public static class TeleZoom {

            @SerializedName("SendPort")
            private Integer sendPort;

            @SerializedName("RecvPort")
            private Integer recvPort;

            @SerializedName("Manual")
            private Manual manual;

            @SerializedName("Task")
            private Task task;

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual.class */
            public static class Manual {

                @SerializedName("WorkMode")
                private WorkMode workMode;

                @SerializedName("TransferMode")
                private List<Integer> transferMode;

                @SerializedName("AntiFlicker")
                private List<Integer> antiFlicker;

                @SerializedName(CameraKeyConstants.StorageType)
                private List<Integer> storageType;

                @SerializedName("ManualFocus")
                private ManualFocus manualFocus;

                @SerializedName("TimeLapseInterval")
                private List<Integer> timeLapseInterval;

                @SerializedName("PhotoBurstCount")
                private List<Integer> photoBurstCount;

                @SerializedName("AEBCaptureCount")
                private List<Integer> aEBCaptureCount;

                @SerializedName("PhotoResolution")
                private PhotoResolution photoResolution;

                @SerializedName("LensFocusMode")
                private LensFocusMode lensFocusMode;

                @SerializedName(CameraKeyConstants.PhotoFileFormat)
                private PhotoFileFormat photoFileFormat;

                @SerializedName("VideoFileFormat")
                private VideoFileFormat videoFileFormat;

                @SerializedName("WatermarkTimestamp")
                private WatermarkTimestamp watermarkTimestamp;

                @SerializedName("PhotoISOMode")
                private PhotoISOMode photoISOMode;

                @SerializedName("PhotoISO")
                private PhotoISO photoISO;

                @SerializedName("ExposureCompensation")
                private ExposureCompensation exposureCompensation;

                @SerializedName(CameraKeyConstants.WhiteBalance)
                private WhiteBalance whiteBalance;

                @SerializedName("WhiteBalanceColorTem")
                private WhiteBalanceColorTem whiteBalanceColorTem;

                @SerializedName("PhotoShutterSpeed")
                private PhotoShutterSpeed photoShutterSpeed;

                @SerializedName("ImageStyleMode")
                private ImageStyleMode imageStyleMode;

                @SerializedName("Sharpness")
                private Sharpness sharpness;

                @SerializedName("Contrast")
                private Contrast contrast;

                @SerializedName("Saturation")
                private Saturation saturation;

                @SerializedName("DehazeMode")
                private DehazeMode dehazeMode;

                @SerializedName("Dehaze")
                private Dehaze dehaze;

                @SerializedName(CameraKeyConstants.ImageStyle)
                private ImageStyle imageStyle;

                @SerializedName("AELocationMeterInfoX")
                private AELocationMeterInfoX aELocationMeterInfoX;

                @SerializedName("AELocationMeterInfoY")
                private AELocationMeterInfoY aELocationMeterInfoY;

                @SerializedName("PIV")
                private PIV piv;

                @SerializedName("VideoComprassionStandard")
                private VideoComprassionStandard videoComprassionStandard;

                @SerializedName("TransModeComprassionStandard")
                private TransModeComprassionStandard transModeComprassionStandard;

                @SerializedName("VideoISOMode")
                private VideoISOMode videoISOMode;

                @SerializedName("VideoISO")
                private VideoISO videoISO;

                @SerializedName("VideoShutterSpeed")
                private VideoShutterSpeed videoShutterSpeed;

                @SerializedName("ResolutionAndFrameRate")
                private ResolutionAndFrameRate resolutionAndFrameRate;

                @SerializedName("PhotoZoomValue")
                private PhotoZoomValue photoZoomValue;

                @SerializedName("VideoZoomValue")
                private VideoZoomValue videoZoomValue;

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$AELocationMeterInfoX.class */
                public static class AELocationMeterInfoX {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    @SerializedName("AEB")
                    private RangeStepIntValue aeb;

                    @SerializedName("Bust")
                    private RangeStepIntValue bust;

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }

                    public RangeStepIntValue getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(RangeStepIntValue rangeStepIntValue) {
                        this.aeb = rangeStepIntValue;
                    }

                    public RangeStepIntValue getBust() {
                        return this.bust;
                    }

                    public void setBust(RangeStepIntValue rangeStepIntValue) {
                        this.bust = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$AELocationMeterInfoY.class */
                public static class AELocationMeterInfoY {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    @SerializedName("AEB")
                    private RangeStepIntValue aeb;

                    @SerializedName("Bust")
                    private RangeStepIntValue bust;

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }

                    public RangeStepIntValue getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(RangeStepIntValue rangeStepIntValue) {
                        this.aeb = rangeStepIntValue;
                    }

                    public RangeStepIntValue getBust() {
                        return this.bust;
                    }

                    public void setBust(RangeStepIntValue rangeStepIntValue) {
                        this.bust = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$Contrast.class */
                public static class Contrast {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$Dehaze.class */
                public static class Dehaze {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$DehazeMode.class */
                public static class DehazeMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$ExposureCompensation.class */
                public static class ExposureCompensation {

                    @SerializedName("Default")
                    private List<Double> defaultX;

                    @SerializedName("AEB")
                    private List<Double> aeb;

                    @SerializedName("Burst")
                    private List<Double> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Double> hdr;

                    @SerializedName("NightShot")
                    private List<Double> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Double> linkedZoom;

                    public List<Double> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Double> list) {
                        this.defaultX = list;
                    }

                    public List<Double> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Double> list) {
                        this.aeb = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Double> list) {
                        this.burst = list;
                    }

                    public List<?> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Double> list) {
                        this.hdr = list;
                    }

                    public List<?> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Double> list) {
                        this.nightShot = list;
                    }

                    public List<?> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Double> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$ImageStyle.class */
                public static class ImageStyle {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$ImageStyleMode.class */
                public static class ImageStyleMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$LensFocusMode.class */
                public static class LensFocusMode {

                    @SerializedName("Default")
                    private List<?> defaultX;

                    @SerializedName("Single")
                    private List<Integer> single;

                    @SerializedName("TimeLapse")
                    private List<Integer> timeLapse;

                    public List<?> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<?> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getSingle() {
                        return this.single;
                    }

                    public void setSingle(List<Integer> list) {
                        this.single = list;
                    }

                    public List<Integer> getTimeLapse() {
                        return this.timeLapse;
                    }

                    public void setTimeLapse(List<Integer> list) {
                        this.timeLapse = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$ManualFocus.class */
                public static class ManualFocus {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$PIV.class */
                public static class PIV {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$PhotoFileFormat.class */
                public static class PhotoFileFormat {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("Single")
                    private List<Integer> single;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getSingle() {
                        return this.single;
                    }

                    public void setSingle(List<Integer> list) {
                        this.single = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$PhotoISO.class */
                public static class PhotoISO {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<?> aeb;

                    @SerializedName("Burst")
                    private List<?> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hdr;

                    @SerializedName("NightShot")
                    private List<?> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<?> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<?> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<?> list) {
                        this.aeb = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<?> list) {
                        this.burst = list;
                    }

                    public List<?> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<?> list) {
                        this.hdr = list;
                    }

                    public List<?> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<?> list) {
                        this.nightShot = list;
                    }

                    public List<?> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<?> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$PhotoISOMode.class */
                public static class PhotoISOMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<?> aeb;

                    @SerializedName("Burst")
                    private List<?> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hdr;

                    @SerializedName("NightShot")
                    private List<?> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<?> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<?> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<?> list) {
                        this.aeb = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<?> list) {
                        this.burst = list;
                    }

                    public List<?> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<?> list) {
                        this.hdr = list;
                    }

                    public List<?> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<?> list) {
                        this.nightShot = list;
                    }

                    public List<?> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<?> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$PhotoResolution.class */
                public static class PhotoResolution {

                    @SerializedName("Default")
                    private List<String> defaultX;

                    @SerializedName("Bust")
                    private List<String> bust;

                    @SerializedName("TimeLapse")
                    private List<String> timeLapse;

                    @SerializedName("AEB")
                    private List<String> aeb;

                    @SerializedName("LinkedZoom")
                    private List<String> linkedZoom;

                    @SerializedName("NightShot")
                    private List<String> nightShot;

                    public List<String> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<String> list) {
                        this.defaultX = list;
                    }

                    public List<String> getBust() {
                        return this.bust;
                    }

                    public void setBust(List<String> list) {
                        this.bust = list;
                    }

                    public List<String> getTimeLapse() {
                        return this.timeLapse;
                    }

                    public void setTimeLapse(List<String> list) {
                        this.timeLapse = list;
                    }

                    public List<String> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<String> list) {
                        this.aeb = list;
                    }

                    public List<String> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<String> list) {
                        this.linkedZoom = list;
                    }

                    public List<String> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<String> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$PhotoShutterSpeed.class */
                public static class PhotoShutterSpeed {

                    @SerializedName("Default")
                    private List<String> defaultX;

                    @SerializedName("Single")
                    private List<String> single;

                    @SerializedName("AEB")
                    private List<String> aeb;

                    @SerializedName("Burst")
                    private List<String> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<String> hdr;

                    @SerializedName("NightShot")
                    private List<String> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<String> linkedZoom;

                    public List<String> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<String> list) {
                        this.defaultX = list;
                    }

                    public List<String> getSingle() {
                        return this.single;
                    }

                    public void setSingle(List<String> list) {
                        this.single = list;
                    }

                    public List<String> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<String> list) {
                        this.aeb = list;
                    }

                    public List<String> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<String> list) {
                        this.burst = list;
                    }

                    public List<String> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<String> list) {
                        this.hdr = list;
                    }

                    public List<String> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<String> list) {
                        this.nightShot = list;
                    }

                    public List<String> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<String> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$PhotoZoomValue.class */
                public static class PhotoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    @SerializedName("DNG")
                    private RangeStepValue dng;

                    @SerializedName("DNG_JPG")
                    private RangeStepValue dngJpg;

                    public RangeStepValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepValue rangeStepValue) {
                        this.defaultX = rangeStepValue;
                    }

                    public RangeStepValue getDng() {
                        return this.dng;
                    }

                    public void setDng(RangeStepValue rangeStepValue) {
                        this.dng = rangeStepValue;
                    }

                    public RangeStepValue getDngJpg() {
                        return this.dngJpg;
                    }

                    public void setDngJpg(RangeStepValue rangeStepValue) {
                        this.dngJpg = rangeStepValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$ResolutionAndFrameRate.class */
                public static class ResolutionAndFrameRate {

                    @SerializedName("Default")
                    private HashMap<String, List<String>> defaultX;

                    @SerializedName("LinkedZoom")
                    private HashMap<String, List<String>> linkedZoom;

                    @SerializedName("SuperNightVideo")
                    private HashMap<String, List<String>> superNightVideo;

                    public HashMap<String, List<String>> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(HashMap<String, List<String>> map) {
                        this.defaultX = map;
                    }

                    public HashMap<String, List<String>> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(HashMap<String, List<String>> map) {
                        this.linkedZoom = map;
                    }

                    public HashMap<String, List<String>> getSuperNightVideo() {
                        return this.superNightVideo;
                    }

                    public void setSuperNightVideo(HashMap<String, List<String>> map) {
                        this.superNightVideo = map;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$Saturation.class */
                public static class Saturation {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$Sharpness.class */
                public static class Sharpness {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$TransModeComprassionStandard.class */
                public static class TransModeComprassionStandard {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$VideoComprassionStandard.class */
                public static class VideoComprassionStandard {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$VideoFileFormat.class */
                public static class VideoFileFormat {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$VideoISO.class */
                public static class VideoISO {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$VideoISOMode.class */
                public static class VideoISOMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$VideoShutterSpeed.class */
                public static class VideoShutterSpeed {

                    @SerializedName("30")
                    private List<String> _$30;

                    @SerializedName("60")
                    private List<String> _$60;

                    @SerializedName("Default")
                    private List<String> defaultX;

                    public List<String> get_$30() {
                        return this._$30;
                    }

                    public void set_$30(List<String> list) {
                        this._$30 = list;
                    }

                    public List<String> get_$60() {
                        return this._$60;
                    }

                    public void set_$60(List<String> list) {
                        this._$60 = list;
                    }

                    public List<String> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<String> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$WatermarkTimestamp.class */
                public static class WatermarkTimestamp {

                    @SerializedName("Default")
                    private int defaultX;

                    @SerializedName("JPG")
                    private int jPG;

                    public int getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(int i) {
                        this.defaultX = i;
                    }

                    public int getJPG() {
                        return this.jPG;
                    }

                    public void setJPG(int i) {
                        this.jPG = i;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$WhiteBalance.class */
                public static class WhiteBalance {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<?> aeb;

                    @SerializedName("Burst")
                    private List<?> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hdr;

                    @SerializedName("NightShot")
                    private List<?> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<?> linkedZoom;
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$WhiteBalanceColorTem.class */
                public static class WhiteBalanceColorTem {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    @SerializedName("AEB")
                    private RangeStepIntValue aeb;

                    @SerializedName("Burst")
                    private RangeStepIntValue burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private RangeStepIntValue hdr;

                    @SerializedName("NightShot")
                    private RangeStepIntValue nightShot;

                    @SerializedName("LinkedZoom")
                    private RangeStepIntValue linkedZoom;

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }

                    public RangeStepIntValue getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(RangeStepIntValue rangeStepIntValue) {
                        this.aeb = rangeStepIntValue;
                    }

                    public RangeStepIntValue getBurst() {
                        return this.burst;
                    }

                    public void setBurst(RangeStepIntValue rangeStepIntValue) {
                        this.burst = rangeStepIntValue;
                    }

                    public RangeStepIntValue getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(RangeStepIntValue rangeStepIntValue) {
                        this.hdr = rangeStepIntValue;
                    }

                    public RangeStepIntValue getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(RangeStepIntValue rangeStepIntValue) {
                        this.nightShot = rangeStepIntValue;
                    }

                    public RangeStepIntValue getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(RangeStepIntValue rangeStepIntValue) {
                        this.linkedZoom = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$Manual$WorkMode.class */
                public static class WorkMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }
                }

                public VideoComprassionStandard getVideoComprassionStandard() {
                    return this.videoComprassionStandard;
                }

                public void setVideoComprassionStandard(VideoComprassionStandard videoComprassionStandard) {
                    this.videoComprassionStandard = videoComprassionStandard;
                }

                public WorkMode getWorkMode() {
                    return this.workMode;
                }

                public void setWorkMode(WorkMode workMode) {
                    this.workMode = workMode;
                }

                public List<Integer> getTransferMode() {
                    return this.transferMode;
                }

                public void setTransferMode(List<Integer> list) {
                    this.transferMode = list;
                }

                public List<Integer> getAntiFlicker() {
                    return this.antiFlicker;
                }

                public void setAntiFlicker(List<Integer> list) {
                    this.antiFlicker = list;
                }

                public List<Integer> getStorageType() {
                    return this.storageType;
                }

                public void setStorageType(List<Integer> list) {
                    this.storageType = list;
                }

                public ManualFocus getManualFocus() {
                    return this.manualFocus;
                }

                public void setManualFocus(ManualFocus manualFocus) {
                    this.manualFocus = manualFocus;
                }

                public List<Integer> getTimeLapseInterval() {
                    return this.timeLapseInterval;
                }

                public void setTimeLapseInterval(List<Integer> list) {
                    this.timeLapseInterval = list;
                }

                public List<Integer> getPhotoBurstCount() {
                    return this.photoBurstCount;
                }

                public void setPhotoBurstCount(List<Integer> list) {
                    this.photoBurstCount = list;
                }

                public List<Integer> getaEBCaptureCount() {
                    return this.aEBCaptureCount;
                }

                public void setaEBCaptureCount(List<Integer> list) {
                    this.aEBCaptureCount = list;
                }

                public PhotoResolution getPhotoResolution() {
                    return this.photoResolution;
                }

                public void setPhotoResolution(PhotoResolution photoResolution) {
                    this.photoResolution = photoResolution;
                }

                public LensFocusMode getLensFocusMode() {
                    return this.lensFocusMode;
                }

                public void setLensFocusMode(LensFocusMode lensFocusMode) {
                    this.lensFocusMode = lensFocusMode;
                }

                public PhotoFileFormat getPhotoFileFormat() {
                    return this.photoFileFormat;
                }

                public void setPhotoFileFormat(PhotoFileFormat photoFileFormat) {
                    this.photoFileFormat = photoFileFormat;
                }

                public VideoFileFormat getVideoFileFormat() {
                    return this.videoFileFormat;
                }

                public void setVideoFileFormat(VideoFileFormat videoFileFormat) {
                    this.videoFileFormat = videoFileFormat;
                }

                public WatermarkTimestamp getWatermarkTimestamp() {
                    return this.watermarkTimestamp;
                }

                public void setWatermarkTimestamp(WatermarkTimestamp watermarkTimestamp) {
                    this.watermarkTimestamp = watermarkTimestamp;
                }

                public PhotoISOMode getPhotoISOMode() {
                    return this.photoISOMode;
                }

                public void setPhotoISOMode(PhotoISOMode photoISOMode) {
                    this.photoISOMode = photoISOMode;
                }

                public PhotoISO getPhotoISO() {
                    return this.photoISO;
                }

                public void setPhotoISO(PhotoISO photoISO) {
                    this.photoISO = photoISO;
                }

                public ExposureCompensation getExposureCompensation() {
                    return this.exposureCompensation;
                }

                public void setExposureCompensation(ExposureCompensation exposureCompensation) {
                    this.exposureCompensation = exposureCompensation;
                }

                public WhiteBalance getWhiteBalance() {
                    return this.whiteBalance;
                }

                public void setWhiteBalance(WhiteBalance whiteBalance) {
                    this.whiteBalance = whiteBalance;
                }

                public WhiteBalanceColorTem getWhiteBalanceColorTem() {
                    return this.whiteBalanceColorTem;
                }

                public void setWhiteBalanceColorTem(WhiteBalanceColorTem whiteBalanceColorTem) {
                    this.whiteBalanceColorTem = whiteBalanceColorTem;
                }

                public PhotoShutterSpeed getPhotoShutterSpeed() {
                    return this.photoShutterSpeed;
                }

                public void setPhotoShutterSpeed(PhotoShutterSpeed photoShutterSpeed) {
                    this.photoShutterSpeed = photoShutterSpeed;
                }

                public ImageStyleMode getImageStyleMode() {
                    return this.imageStyleMode;
                }

                public void setImageStyleMode(ImageStyleMode imageStyleMode) {
                    this.imageStyleMode = imageStyleMode;
                }

                public Sharpness getSharpness() {
                    return this.sharpness;
                }

                public void setSharpness(Sharpness sharpness) {
                    this.sharpness = sharpness;
                }

                public Contrast getContrast() {
                    return this.contrast;
                }

                public void setContrast(Contrast contrast) {
                    this.contrast = contrast;
                }

                public Saturation getSaturation() {
                    return this.saturation;
                }

                public void setSaturation(Saturation saturation) {
                    this.saturation = saturation;
                }

                public DehazeMode getDehazeMode() {
                    return this.dehazeMode;
                }

                public void setDehazeMode(DehazeMode dehazeMode) {
                    this.dehazeMode = dehazeMode;
                }

                public Dehaze getDehaze() {
                    return this.dehaze;
                }

                public void setDehaze(Dehaze dehaze) {
                    this.dehaze = dehaze;
                }

                public ImageStyle getImageStyle() {
                    return this.imageStyle;
                }

                public void setImageStyle(ImageStyle imageStyle) {
                    this.imageStyle = imageStyle;
                }

                public AELocationMeterInfoX getaELocationMeterInfoX() {
                    return this.aELocationMeterInfoX;
                }

                public void setaELocationMeterInfoX(AELocationMeterInfoX aELocationMeterInfoX) {
                    this.aELocationMeterInfoX = aELocationMeterInfoX;
                }

                public AELocationMeterInfoY getaELocationMeterInfoY() {
                    return this.aELocationMeterInfoY;
                }

                public void setaELocationMeterInfoY(AELocationMeterInfoY aELocationMeterInfoY) {
                    this.aELocationMeterInfoY = aELocationMeterInfoY;
                }

                public PIV getPiv() {
                    return this.piv;
                }

                public void setPiv(PIV piv) {
                    this.piv = piv;
                }

                public VideoISOMode getVideoISOMode() {
                    return this.videoISOMode;
                }

                public void setVideoISOMode(VideoISOMode videoISOMode) {
                    this.videoISOMode = videoISOMode;
                }

                public VideoISO getVideoISO() {
                    return this.videoISO;
                }

                public void setVideoISO(VideoISO videoISO) {
                    this.videoISO = videoISO;
                }

                public VideoShutterSpeed getVideoShutterSpeed() {
                    return this.videoShutterSpeed;
                }

                public void setVideoShutterSpeed(VideoShutterSpeed videoShutterSpeed) {
                    this.videoShutterSpeed = videoShutterSpeed;
                }

                public ResolutionAndFrameRate getResolutionAndFrameRate() {
                    return this.resolutionAndFrameRate;
                }

                public void setResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate) {
                    this.resolutionAndFrameRate = resolutionAndFrameRate;
                }

                public PhotoZoomValue getPhotoZoomValue() {
                    return this.photoZoomValue;
                }

                public void setPhotoZoomValue(PhotoZoomValue photoZoomValue) {
                    this.photoZoomValue = photoZoomValue;
                }

                public VideoZoomValue getVideoZoomValue() {
                    return this.videoZoomValue;
                }

                public void setVideoZoomValue(VideoZoomValue videoZoomValue) {
                    this.videoZoomValue = videoZoomValue;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$TeleZoom$VideoZoomValue.class */
            public static class VideoZoomValue {

                @SerializedName("Default")
                private RangeStepValue defaultX;

                public RangeStepValue getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(RangeStepValue rangeStepValue) {
                    this.defaultX = rangeStepValue;
                }
            }

            public Integer getSendPort() {
                return this.sendPort;
            }

            public void setSendPort(Integer num) {
                this.sendPort = num;
            }

            public Integer getRecvPort() {
                return this.recvPort;
            }

            public void setRecvPort(Integer num) {
                this.recvPort = num;
            }

            public Manual getManual() {
                return this.manual;
            }

            public void setManual(Manual manual) {
                this.manual = manual;
            }

            public Task getTask() {
                return this.task;
            }

            public void setTask(Task task) {
                this.task = task;
            }
        }

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle.class */
        public static class WideAngle {

            @SerializedName("SendPort")
            private Integer sendPort;

            @SerializedName("RecvPort")
            private Integer recvPort;

            @SerializedName("Manual")
            private Manual manual;

            @SerializedName("Task")
            private Task task;

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual.class */
            public static class Manual {

                @SerializedName("WorkMode")
                private WorkMode workMode;

                @SerializedName("TransferMode")
                private List<Integer> transferMode;

                @SerializedName("AntiFlicker")
                private List<Integer> antiFlicker;

                @SerializedName(CameraKeyConstants.StorageType)
                private List<Integer> storageType;

                @SerializedName("ManualFocus")
                private ManualFocus manualFocus;

                @SerializedName("TimeLapseInterval")
                private List<Integer> timeLapseInterval;

                @SerializedName("PhotoBurstCount")
                private List<Integer> photoBurstCount;

                @SerializedName("AEBCaptureCount")
                private List<Integer> aEBCaptureCount;

                @SerializedName("PhotoResolution")
                private PhotoResolution photoResolution;

                @SerializedName("LensFocusMode")
                private LensFocusMode lensFocusMode;

                @SerializedName(CameraKeyConstants.PhotoFileFormat)
                private PhotoFileFormat photoFileFormat;

                @SerializedName("VideoFileFormat")
                private VideoFileFormat videoFileFormat;

                @SerializedName("WatermarkTimestamp")
                private WatermarkTimestamp watermarkTimestamp;

                @SerializedName("PhotoISOMode")
                private PhotoISOMode photoISOMode;

                @SerializedName("PhotoISO")
                private PhotoISO photoISO;

                @SerializedName("ExposureCompensation")
                private ExposureCompensation exposureCompensation;

                @SerializedName(CameraKeyConstants.WhiteBalance)
                private WhiteBalance whiteBalance;

                @SerializedName("WhiteBalanceColorTem")
                private WhiteBalanceColorTem whiteBalanceColorTem;

                @SerializedName("PhotoShutterSpeed")
                private PhotoShutterSpeed photoShutterSpeed;

                @SerializedName("ImageStyleMode")
                private ImageStyleMode imageStyleMode;

                @SerializedName("Sharpness")
                private Sharpness sharpness;

                @SerializedName("Contrast")
                private Contrast contrast;

                @SerializedName("Saturation")
                private Saturation saturation;

                @SerializedName("DehazeMode")
                private DehazeMode dehazeMode;

                @SerializedName("Dehaze")
                private Dehaze dehaze;

                @SerializedName(CameraKeyConstants.ImageStyle)
                private ImageStyle imageStyle;

                @SerializedName("AELocationMeterInfoX")
                private AELocationMeterInfoX aELocationMeterInfoX;

                @SerializedName("AELocationMeterInfoY")
                private AELocationMeterInfoY aELocationMeterInfoY;

                @SerializedName("PIV")
                private PIV piv;

                @SerializedName("VideoStandard")
                private VideoStandard videoStandard;

                @SerializedName("VideoISOMode")
                private VideoISOMode videoISOMode;

                @SerializedName("VideoISO")
                private VideoISO videoISO;

                @SerializedName("VideoShutterSpeed")
                private VideoShutterSpeed videoShutterSpeed;

                @SerializedName("ResolutionAndFrameRate")
                private ResolutionAndFrameRate resolutionAndFrameRate;

                @SerializedName("PhotoZoomValue")
                private PhotoZoomValue photoZoomValue;

                @SerializedName("VideoZoomValue")
                private VideoZoomValue videoZoomValue;

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$AELocationMeterInfoX.class */
                public static class AELocationMeterInfoX {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    @SerializedName("AEB")
                    private RangeStepIntValue aeb;

                    @SerializedName("Bust")
                    private RangeStepIntValue bust;

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }

                    public RangeStepIntValue getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(RangeStepIntValue rangeStepIntValue) {
                        this.aeb = rangeStepIntValue;
                    }

                    public RangeStepIntValue getBust() {
                        return this.bust;
                    }

                    public void setBust(RangeStepIntValue rangeStepIntValue) {
                        this.bust = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$AELocationMeterInfoY.class */
                public static class AELocationMeterInfoY {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    @SerializedName("AEB")
                    private RangeStepIntValue aeb;

                    @SerializedName("Bust")
                    private RangeStepIntValue bust;

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }

                    public RangeStepIntValue getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(RangeStepIntValue rangeStepIntValue) {
                        this.aeb = rangeStepIntValue;
                    }

                    public RangeStepIntValue getBust() {
                        return this.bust;
                    }

                    public void setBust(RangeStepIntValue rangeStepIntValue) {
                        this.bust = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$Contrast.class */
                public static class Contrast {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$Dehaze.class */
                public static class Dehaze {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$DehazeMode.class */
                public static class DehazeMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$ExposureCompensation.class */
                public static class ExposureCompensation {

                    @SerializedName("Default")
                    private List<Double> defaultX;

                    @SerializedName("AEB")
                    private List<Double> aeb;

                    @SerializedName("Burst")
                    private List<Double> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Double> hdr;

                    @SerializedName("NightShot")
                    private List<Double> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Double> linkedZoom;

                    public List<Double> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Double> list) {
                        this.defaultX = list;
                    }

                    public List<Double> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Double> list) {
                        this.aeb = list;
                    }

                    public List<Double> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Double> list) {
                        this.burst = list;
                    }

                    public List<Double> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Double> list) {
                        this.hdr = list;
                    }

                    public List<Double> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Double> list) {
                        this.nightShot = list;
                    }

                    public List<Double> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Double> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$ImageStyle.class */
                public static class ImageStyle {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$ImageStyleMode.class */
                public static class ImageStyleMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$LensFocusMode.class */
                public static class LensFocusMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("Single")
                    private List<Integer> single;

                    @SerializedName("TimeLapse")
                    private List<Integer> timeLapse;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getSingle() {
                        return this.single;
                    }

                    public void setSingle(List<Integer> list) {
                        this.single = list;
                    }

                    public List<Integer> getTimeLapse() {
                        return this.timeLapse;
                    }

                    public void setTimeLapse(List<Integer> list) {
                        this.timeLapse = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$ManualFocus.class */
                public static class ManualFocus {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$PIV.class */
                public static class PIV {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$PhotoFileFormat.class */
                public static class PhotoFileFormat {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("Single")
                    private List<Integer> single;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getSingle() {
                        return this.single;
                    }

                    public void setSingle(List<Integer> list) {
                        this.single = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$PhotoISO.class */
                public static class PhotoISO {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$PhotoISOMode.class */
                public static class PhotoISOMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$PhotoResolution.class */
                public static class PhotoResolution {

                    @SerializedName("Default")
                    private List<String> defaultX;

                    @SerializedName("Bust")
                    private List<String> bust;

                    @SerializedName("TimeLapse")
                    private List<String> timeLapse;

                    @SerializedName("AEB")
                    private List<String> aeb;

                    @SerializedName("LinkedZoom")
                    private List<String> linkedZoom;

                    @SerializedName("NightShot")
                    private List<String> nightShot;

                    public List<String> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<String> list) {
                        this.defaultX = list;
                    }

                    public List<String> getBust() {
                        return this.bust;
                    }

                    public void setBust(List<String> list) {
                        this.bust = list;
                    }

                    public List<String> getTimeLapse() {
                        return this.timeLapse;
                    }

                    public void setTimeLapse(List<String> list) {
                        this.timeLapse = list;
                    }

                    public List<String> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<String> list) {
                        this.aeb = list;
                    }

                    public List<String> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<String> list) {
                        this.linkedZoom = list;
                    }

                    public List<String> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<String> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$PhotoShutterSpeed.class */
                public static class PhotoShutterSpeed {

                    @SerializedName("Default")
                    private List<String> defaultX;

                    @SerializedName("Single")
                    private List<String> single;

                    @SerializedName("AEB")
                    private List<String> aeb;

                    @SerializedName("Burst")
                    private List<String> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<String> hdr;

                    @SerializedName("NightShot")
                    private List<String> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<String> linkedZoom;

                    public List<String> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<String> list) {
                        this.defaultX = list;
                    }

                    public List<String> getSingle() {
                        return this.single;
                    }

                    public void setSingle(List<String> list) {
                        this.single = list;
                    }

                    public List<String> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<String> list) {
                        this.aeb = list;
                    }

                    public List<String> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<String> list) {
                        this.burst = list;
                    }

                    public List<String> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<String> list) {
                        this.hdr = list;
                    }

                    public List<String> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<String> list) {
                        this.nightShot = list;
                    }

                    public List<String> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<String> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$PhotoZoomValue.class */
                public static class PhotoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    @SerializedName("DNG")
                    private RangeStepValue dng;

                    @SerializedName("DNG_JPG")
                    private RangeStepValue dngJpg;

                    public RangeStepValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepValue rangeStepValue) {
                        this.defaultX = rangeStepValue;
                    }

                    public RangeStepValue getDng() {
                        return this.dng;
                    }

                    public void setDng(RangeStepValue rangeStepValue) {
                        this.dng = rangeStepValue;
                    }

                    public RangeStepValue getDngJpg() {
                        return this.dngJpg;
                    }

                    public void setDngJpg(RangeStepValue rangeStepValue) {
                        this.dngJpg = rangeStepValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$ResolutionAndFrameRate.class */
                public static class ResolutionAndFrameRate {

                    @SerializedName("Default")
                    private HashMap<String, List<String>> defaultX;

                    @SerializedName("LinkedZoom")
                    private HashMap<String, List<String>> linkedZoom;

                    @SerializedName("SuperNightVideo")
                    private HashMap<String, List<String>> superNightVideo;

                    public HashMap<String, List<String>> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(HashMap<String, List<String>> map) {
                        this.defaultX = map;
                    }

                    public HashMap<String, List<String>> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(HashMap<String, List<String>> map) {
                        this.linkedZoom = map;
                    }

                    public HashMap<String, List<String>> getSuperNightVideo() {
                        return this.superNightVideo;
                    }

                    public void setSuperNightVideo(HashMap<String, List<String>> map) {
                        this.superNightVideo = map;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$Saturation.class */
                public static class Saturation {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$Sharpness.class */
                public static class Sharpness {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$VideoFileFormat.class */
                public static class VideoFileFormat {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$VideoISO.class */
                public static class VideoISO {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$VideoISOMode.class */
                public static class VideoISOMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$VideoShutterSpeed.class */
                public static class VideoShutterSpeed {

                    @SerializedName("30")
                    private List<String> _$30;

                    @SerializedName("60")
                    private List<String> _$60;

                    @SerializedName("Default")
                    private List<String> defaultX;

                    public List<String> get_$30() {
                        return this._$30;
                    }

                    public void set_$30(List<String> list) {
                        this._$30 = list;
                    }

                    public List<String> get_$60() {
                        return this._$60;
                    }

                    public void set_$60(List<String> list) {
                        this._$60 = list;
                    }

                    public List<String> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<String> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$VideoStandard.class */
                public static class VideoStandard {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$VideoZoomValue.class */
                public static class VideoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    public RangeStepValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepValue rangeStepValue) {
                        this.defaultX = rangeStepValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$WatermarkTimestamp.class */
                public static class WatermarkTimestamp {

                    @SerializedName("Default")
                    private Integer defaultX;

                    @SerializedName("JPG")
                    private Integer jpg;

                    public Integer getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(Integer num) {
                        this.defaultX = num;
                    }

                    public Integer getJpg() {
                        return this.jpg;
                    }

                    public void setJpg(Integer num) {
                        this.jpg = num;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$WhiteBalance.class */
                public static class WhiteBalance {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aeb;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(List<Integer> list) {
                        this.aeb = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$WhiteBalanceColorTem.class */
                public static class WhiteBalanceColorTem {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    @SerializedName("AEB")
                    private RangeStepIntValue aeb;

                    @SerializedName("Burst")
                    private RangeStepIntValue burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private RangeStepIntValue hdr;

                    @SerializedName("NightShot")
                    private RangeStepIntValue nightShot;

                    @SerializedName("LinkedZoom")
                    private RangeStepIntValue linkedZoom;

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }

                    public RangeStepIntValue getAeb() {
                        return this.aeb;
                    }

                    public void setAeb(RangeStepIntValue rangeStepIntValue) {
                        this.aeb = rangeStepIntValue;
                    }

                    public RangeStepIntValue getBurst() {
                        return this.burst;
                    }

                    public void setBurst(RangeStepIntValue rangeStepIntValue) {
                        this.burst = rangeStepIntValue;
                    }

                    public RangeStepIntValue getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(RangeStepIntValue rangeStepIntValue) {
                        this.hdr = rangeStepIntValue;
                    }

                    public RangeStepIntValue getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(RangeStepIntValue rangeStepIntValue) {
                        this.nightShot = rangeStepIntValue;
                    }

                    public RangeStepIntValue getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(RangeStepIntValue rangeStepIntValue) {
                        this.linkedZoom = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Manual$WorkMode.class */
                public static class WorkMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }
                }

                public WorkMode getWorkMode() {
                    return this.workMode;
                }

                public void setWorkMode(WorkMode workMode) {
                    this.workMode = workMode;
                }

                public List<Integer> getTransferMode() {
                    return this.transferMode;
                }

                public void setTransferMode(List<Integer> list) {
                    this.transferMode = list;
                }

                public List<Integer> getAntiFlicker() {
                    return this.antiFlicker;
                }

                public void setAntiFlicker(List<Integer> list) {
                    this.antiFlicker = list;
                }

                public List<Integer> getStorageType() {
                    return this.storageType;
                }

                public void setStorageType(List<Integer> list) {
                    this.storageType = list;
                }

                public ManualFocus getManualFocus() {
                    return this.manualFocus;
                }

                public void setManualFocus(ManualFocus manualFocus) {
                    this.manualFocus = manualFocus;
                }

                public List<Integer> getTimeLapseInterval() {
                    return this.timeLapseInterval;
                }

                public void setTimeLapseInterval(List<Integer> list) {
                    this.timeLapseInterval = list;
                }

                public List<Integer> getPhotoBurstCount() {
                    return this.photoBurstCount;
                }

                public void setPhotoBurstCount(List<Integer> list) {
                    this.photoBurstCount = list;
                }

                public List<Integer> getaEBCaptureCount() {
                    return this.aEBCaptureCount;
                }

                public void setaEBCaptureCount(List<Integer> list) {
                    this.aEBCaptureCount = list;
                }

                public PhotoResolution getPhotoResolution() {
                    return this.photoResolution;
                }

                public void setPhotoResolution(PhotoResolution photoResolution) {
                    this.photoResolution = photoResolution;
                }

                public LensFocusMode getLensFocusMode() {
                    return this.lensFocusMode;
                }

                public void setLensFocusMode(LensFocusMode lensFocusMode) {
                    this.lensFocusMode = lensFocusMode;
                }

                public PhotoFileFormat getPhotoFileFormat() {
                    return this.photoFileFormat;
                }

                public void setPhotoFileFormat(PhotoFileFormat photoFileFormat) {
                    this.photoFileFormat = photoFileFormat;
                }

                public VideoFileFormat getVideoFileFormat() {
                    return this.videoFileFormat;
                }

                public void setVideoFileFormat(VideoFileFormat videoFileFormat) {
                    this.videoFileFormat = videoFileFormat;
                }

                public WatermarkTimestamp getWatermarkTimestamp() {
                    return this.watermarkTimestamp;
                }

                public void setWatermarkTimestamp(WatermarkTimestamp watermarkTimestamp) {
                    this.watermarkTimestamp = watermarkTimestamp;
                }

                public PhotoISOMode getPhotoISOMode() {
                    return this.photoISOMode;
                }

                public void setPhotoISOMode(PhotoISOMode photoISOMode) {
                    this.photoISOMode = photoISOMode;
                }

                public PhotoISO getPhotoISO() {
                    return this.photoISO;
                }

                public void setPhotoISO(PhotoISO photoISO) {
                    this.photoISO = photoISO;
                }

                public ExposureCompensation getExposureCompensation() {
                    return this.exposureCompensation;
                }

                public void setExposureCompensation(ExposureCompensation exposureCompensation) {
                    this.exposureCompensation = exposureCompensation;
                }

                public WhiteBalance getWhiteBalance() {
                    return this.whiteBalance;
                }

                public void setWhiteBalance(WhiteBalance whiteBalance) {
                    this.whiteBalance = whiteBalance;
                }

                public WhiteBalanceColorTem getWhiteBalanceColorTem() {
                    return this.whiteBalanceColorTem;
                }

                public void setWhiteBalanceColorTem(WhiteBalanceColorTem whiteBalanceColorTem) {
                    this.whiteBalanceColorTem = whiteBalanceColorTem;
                }

                public PhotoShutterSpeed getPhotoShutterSpeed() {
                    return this.photoShutterSpeed;
                }

                public void setPhotoShutterSpeed(PhotoShutterSpeed photoShutterSpeed) {
                    this.photoShutterSpeed = photoShutterSpeed;
                }

                public ImageStyleMode getImageStyleMode() {
                    return this.imageStyleMode;
                }

                public void setImageStyleMode(ImageStyleMode imageStyleMode) {
                    this.imageStyleMode = imageStyleMode;
                }

                public Sharpness getSharpness() {
                    return this.sharpness;
                }

                public void setSharpness(Sharpness sharpness) {
                    this.sharpness = sharpness;
                }

                public Contrast getContrast() {
                    return this.contrast;
                }

                public void setContrast(Contrast contrast) {
                    this.contrast = contrast;
                }

                public Saturation getSaturation() {
                    return this.saturation;
                }

                public void setSaturation(Saturation saturation) {
                    this.saturation = saturation;
                }

                public DehazeMode getDehazeMode() {
                    return this.dehazeMode;
                }

                public void setDehazeMode(DehazeMode dehazeMode) {
                    this.dehazeMode = dehazeMode;
                }

                public Dehaze getDehaze() {
                    return this.dehaze;
                }

                public void setDehaze(Dehaze dehaze) {
                    this.dehaze = dehaze;
                }

                public ImageStyle getImageStyle() {
                    return this.imageStyle;
                }

                public void setImageStyle(ImageStyle imageStyle) {
                    this.imageStyle = imageStyle;
                }

                public AELocationMeterInfoX getaELocationMeterInfoX() {
                    return this.aELocationMeterInfoX;
                }

                public void setaELocationMeterInfoX(AELocationMeterInfoX aELocationMeterInfoX) {
                    this.aELocationMeterInfoX = aELocationMeterInfoX;
                }

                public AELocationMeterInfoY getaELocationMeterInfoY() {
                    return this.aELocationMeterInfoY;
                }

                public void setaELocationMeterInfoY(AELocationMeterInfoY aELocationMeterInfoY) {
                    this.aELocationMeterInfoY = aELocationMeterInfoY;
                }

                public PIV getPiv() {
                    return this.piv;
                }

                public void setPiv(PIV piv) {
                    this.piv = piv;
                }

                public VideoStandard getVideoStandard() {
                    return this.videoStandard;
                }

                public void setVideoStandard(VideoStandard videoStandard) {
                    this.videoStandard = videoStandard;
                }

                public VideoISOMode getVideoISOMode() {
                    return this.videoISOMode;
                }

                public void setVideoISOMode(VideoISOMode videoISOMode) {
                    this.videoISOMode = videoISOMode;
                }

                public VideoISO getVideoISO() {
                    return this.videoISO;
                }

                public void setVideoISO(VideoISO videoISO) {
                    this.videoISO = videoISO;
                }

                public VideoShutterSpeed getVideoShutterSpeed() {
                    return this.videoShutterSpeed;
                }

                public void setVideoShutterSpeed(VideoShutterSpeed videoShutterSpeed) {
                    this.videoShutterSpeed = videoShutterSpeed;
                }

                public ResolutionAndFrameRate getResolutionAndFrameRate() {
                    return this.resolutionAndFrameRate;
                }

                public void setResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate) {
                    this.resolutionAndFrameRate = resolutionAndFrameRate;
                }

                public PhotoZoomValue getPhotoZoomValue() {
                    return this.photoZoomValue;
                }

                public void setPhotoZoomValue(PhotoZoomValue photoZoomValue) {
                    this.photoZoomValue = photoZoomValue;
                }

                public VideoZoomValue getVideoZoomValue() {
                    return this.videoZoomValue;
                }

                public void setVideoZoomValue(VideoZoomValue videoZoomValue) {
                    this.videoZoomValue = videoZoomValue;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Task.class */
            public static class Task {

                @SerializedName("WorkMode")
                private WorkMode workMode;

                @SerializedName("PhotoResolution")
                private PhotoResolution photoResolution;

                @SerializedName("ResolutionAndFrameRate")
                private ResolutionAndFrameRate resolutionAndFrameRate;

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Task$PhotoResolution.class */
                public static class PhotoResolution {

                    @SerializedName("Default")
                    private List<String> defaultX;

                    public List<String> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<String> list) {
                        this.defaultX = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Task$ResolutionAndFrameRate.class */
                public static class ResolutionAndFrameRate {

                    @SerializedName("Default")
                    private HashMap<String, List<String>> defaultX;

                    public HashMap<String, List<String>> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(HashMap<String, List<String>> map) {
                        this.defaultX = map;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Gimbal$WideAngle$Task$WorkMode.class */
                public static class WorkMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hdr;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getHdr() {
                        return this.hdr;
                    }

                    public void setHdr(List<Integer> list) {
                        this.hdr = list;
                    }
                }

                public WorkMode getWorkMode() {
                    return this.workMode;
                }

                public void setWorkMode(WorkMode workMode) {
                    this.workMode = workMode;
                }

                public PhotoResolution getPhotoResolution() {
                    return this.photoResolution;
                }

                public void setPhotoResolution(PhotoResolution photoResolution) {
                    this.photoResolution = photoResolution;
                }

                public ResolutionAndFrameRate getResolutionAndFrameRate() {
                    return this.resolutionAndFrameRate;
                }

                public void setResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate) {
                    this.resolutionAndFrameRate = resolutionAndFrameRate;
                }
            }

            public Integer getSendPort() {
                return this.sendPort;
            }

            public void setSendPort(Integer num) {
                this.sendPort = num;
            }

            public Integer getRecvPort() {
                return this.recvPort;
            }

            public void setRecvPort(Integer num) {
                this.recvPort = num;
            }

            public Manual getManual() {
                return this.manual;
            }

            public void setManual(Manual manual) {
                this.manual = manual;
            }

            public Task getTask() {
                return this.task;
            }

            public void setTask(Task task) {
                this.task = task;
            }
        }

        public String getVerion() {
            return this.verion;
        }

        public void setVerion(String str) {
            this.verion = str;
        }

        public String getType() {
            return this.type;
        }

        public void setType(String str) {
            this.type = str;
        }

        public WideAngle getWideAngle() {
            return this.wideAngle;
        }

        public void setWideAngle(WideAngle wideAngle) {
            this.wideAngle = wideAngle;
        }

        public TeleZoom getTeleZoom() {
            return this.teleZoom;
        }

        public void setTeleZoom(TeleZoom teleZoom) {
            this.teleZoom = teleZoom;
        }

        public Thermal getThermal() {
            return this.thermal;
        }

        public void setThermal(Thermal thermal) {
            this.thermal = thermal;
        }

        public TeleThermal getTeleThermal() {
            return this.teleThermal;
        }

        public void setTeleThermal(TeleThermal teleThermal) {
            this.teleThermal = teleThermal;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal.class */
    public static class TeleThermal {

        @SerializedName("SendPort")
        private Integer sendPort;

        @SerializedName("RecvPort")
        private Integer recvPort;

        @SerializedName("Manual")
        private Manual manual;

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual.class */
        public static class Manual {

            @SerializedName("WorkMode")
            private WorkMode workMode;

            @SerializedName(CameraKeyConstants.PhotoFileFormat)
            private PhotoFileFormat photoFileFormat;

            @SerializedName("VideoFileFormat")
            private VideoFileFormat videoFileFormat;

            @SerializedName("TimeLapseInterval")
            private List<Integer> timeLapseInterval;

            @SerializedName(CameraKeyConstants.StorageType)
            private List<Integer> storageType;

            @SerializedName("PhotoBurstCount")
            private List<Integer> photoBurstCount;

            @SerializedName("WatermarkTimestamp")
            private WatermarkTimestamp watermarkTimestamp;

            @SerializedName("PhotoZoomValue")
            private PhotoZoomValue photoZoomValue;

            @SerializedName("VideoZoomValue")
            private VideoZoomValue videoZoomValue;

            @SerializedName("PhotoResolution")
            private PhotoResolution photoResolution;

            @SerializedName("ResolutionAndFrameRate")
            private ResolutionAndFrameRate resolutionAndFrameRate;

            @SerializedName("PIV")
            private PIV piv;

            @SerializedName("VideoStandard")
            private VideoStandard videoStandard;

            @SerializedName("IRTempMode")
            private List<Integer> iRTempMode;

            @SerializedName("IrImageMode")
            private IrImageMode irImageMode;

            @SerializedName("IrImageEnhance")
            private RangeStepIntValue irImageEnhance;

            @SerializedName("IrNr")
            private List<Integer> irNr;

            @SerializedName("IrIsoThermMode")
            private List<Integer> irIsoThermMode;

            @SerializedName("IrGain")
            private IrGain irGain;

            @SerializedName("IrTempAlarm")
            private IRHotColdValue irTempAlarm;

            @SerializedName("IrNrEmit")
            private RangeStepIntValue irNrEmit;

            @SerializedName("IrColor")
            private List<Integer> irColor;

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$IrGain.class */
            public static class IrGain {

                @SerializedName("0")
                private RangeStepIntValue $0;

                @SerializedName("1")
                private RangeStepIntValue $1;
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$IrImageMode.class */
            public static class IrImageMode {

                @SerializedName("Mode")
                private List<Integer> mode;

                @SerializedName("Contrast")
                private RangeStepIntValue contrast;

                @SerializedName("Lum")
                private RangeStepIntValue lum;
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$PIV.class */
            public static class PIV {

                @SerializedName("Default")
                private List<Integer> defaultX;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$PhotoFileFormat.class */
            public static class PhotoFileFormat {

                @SerializedName("Default")
                private List<Integer> defaultX;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$PhotoResolution.class */
            public static class PhotoResolution {

                @SerializedName("Default")
                private List<String> defaultX;

                public List<String> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<String> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$PhotoZoomValue.class */
            public static class PhotoZoomValue {

                @SerializedName("Default")
                private RangeStepValue defaultX;

                public RangeStepValue getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(RangeStepValue rangeStepValue) {
                    this.defaultX = rangeStepValue;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$ResolutionAndFrameRate.class */
            public static class ResolutionAndFrameRate {

                @SerializedName("Default")
                private HashMap<String, List<String>> defaultX;

                public HashMap<String, List<String>> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(HashMap<String, List<String>> map) {
                    this.defaultX = map;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$VideoFileFormat.class */
            public static class VideoFileFormat {

                @SerializedName("Default")
                private List<Integer> defaultX;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$VideoStandard.class */
            public static class VideoStandard {

                @SerializedName("Default")
                private List<Integer> defaultX;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$VideoZoomValue.class */
            public static class VideoZoomValue {

                @SerializedName("Default")
                private RangeStepValue defaultX;

                public RangeStepValue getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(RangeStepValue rangeStepValue) {
                    this.defaultX = rangeStepValue;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$WatermarkTimestamp.class */
            public static class WatermarkTimestamp {

                @SerializedName("Default")
                private Integer defaultX;

                @SerializedName("JPG")
                private Integer jpg;

                public Integer getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(Integer num) {
                    this.defaultX = num;
                }

                public Integer getJpg() {
                    return this.jpg;
                }

                public void setJpg(Integer num) {
                    this.jpg = num;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$TeleThermal$Manual$WorkMode.class */
            public static class WorkMode {

                @SerializedName("Default")
                private List<Integer> defaultX;

                @SerializedName(CameraKeyConstants.HDR)
                private List<Integer> hdr;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }

                public List<Integer> getHdr() {
                    return this.hdr;
                }

                public void setHdr(List<Integer> list) {
                    this.hdr = list;
                }
            }

            public WorkMode getWorkMode() {
                return this.workMode;
            }

            public void setWorkMode(WorkMode workMode) {
                this.workMode = workMode;
            }

            public PhotoFileFormat getPhotoFileFormat() {
                return this.photoFileFormat;
            }

            public void setPhotoFileFormat(PhotoFileFormat photoFileFormat) {
                this.photoFileFormat = photoFileFormat;
            }

            public VideoFileFormat getVideoFileFormat() {
                return this.videoFileFormat;
            }

            public void setVideoFileFormat(VideoFileFormat videoFileFormat) {
                this.videoFileFormat = videoFileFormat;
            }

            public List<Integer> getTimeLapseInterval() {
                return this.timeLapseInterval;
            }

            public void setTimeLapseInterval(List<Integer> list) {
                this.timeLapseInterval = list;
            }

            public List<Integer> getStorageType() {
                return this.storageType;
            }

            public void setStorageType(List<Integer> list) {
                this.storageType = list;
            }

            public List<Integer> getPhotoBurstCount() {
                return this.photoBurstCount;
            }

            public void setPhotoBurstCount(List<Integer> list) {
                this.photoBurstCount = list;
            }

            public WatermarkTimestamp getWatermarkTimestamp() {
                return this.watermarkTimestamp;
            }

            public void setWatermarkTimestamp(WatermarkTimestamp watermarkTimestamp) {
                this.watermarkTimestamp = watermarkTimestamp;
            }

            public PhotoZoomValue getPhotoZoomValue() {
                return this.photoZoomValue;
            }

            public void setPhotoZoomValue(PhotoZoomValue photoZoomValue) {
                this.photoZoomValue = photoZoomValue;
            }

            public VideoZoomValue getVideoZoomValue() {
                return this.videoZoomValue;
            }

            public void setVideoZoomValue(VideoZoomValue videoZoomValue) {
                this.videoZoomValue = videoZoomValue;
            }

            public PhotoResolution getPhotoResolution() {
                return this.photoResolution;
            }

            public void setPhotoResolution(PhotoResolution photoResolution) {
                this.photoResolution = photoResolution;
            }

            public ResolutionAndFrameRate getResolutionAndFrameRate() {
                return this.resolutionAndFrameRate;
            }

            public void setResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate) {
                this.resolutionAndFrameRate = resolutionAndFrameRate;
            }

            public PIV getPiv() {
                return this.piv;
            }

            public void setPiv(PIV piv) {
                this.piv = piv;
            }

            public VideoStandard getVideoStandard() {
                return this.videoStandard;
            }

            public void setVideoStandard(VideoStandard videoStandard) {
                this.videoStandard = videoStandard;
            }

            public List<Integer> getiRTempMode() {
                return this.iRTempMode;
            }

            public void setiRTempMode(List<Integer> list) {
                this.iRTempMode = list;
            }

            public IrImageMode getIrImageMode() {
                return this.irImageMode;
            }

            public void setIrImageMode(IrImageMode irImageMode) {
                this.irImageMode = irImageMode;
            }

            public RangeStepIntValue getIrImageEnhance() {
                return this.irImageEnhance;
            }

            public void setIrImageEnhance(RangeStepIntValue rangeStepIntValue) {
                this.irImageEnhance = rangeStepIntValue;
            }

            public List<Integer> getIrNr() {
                return this.irNr;
            }

            public void setIrNr(List<Integer> list) {
                this.irNr = list;
            }

            public List<Integer> getIrIsoThermMode() {
                return this.irIsoThermMode;
            }

            public void setIrIsoThermMode(List<Integer> list) {
                this.irIsoThermMode = list;
            }

            public IrGain getIrGain() {
                return this.irGain;
            }

            public void setIrGain(IrGain irGain) {
                this.irGain = irGain;
            }

            public IRHotColdValue getIrTempAlarm() {
                return this.irTempAlarm;
            }

            public void setIrTempAlarm(IRHotColdValue iRHotColdValue) {
                this.irTempAlarm = iRHotColdValue;
            }

            public RangeStepIntValue getIrNrEmit() {
                return this.irNrEmit;
            }

            public void setIrNrEmit(RangeStepIntValue rangeStepIntValue) {
                this.irNrEmit = rangeStepIntValue;
            }

            public List<Integer> getIrColor() {
                return this.irColor;
            }

            public void setIrColor(List<Integer> list) {
                this.irColor = list;
            }
        }

        public Integer getSendPort() {
            return this.sendPort;
        }

        public void setSendPort(Integer num) {
            this.sendPort = num;
        }

        public Integer getRecvPort() {
            return this.recvPort;
        }

        public void setRecvPort(Integer num) {
            this.recvPort = num;
        }

        public Manual getManual() {
            return this.manual;
        }

        public void setManual(Manual manual) {
            this.manual = manual;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal.class */
    public static class Thermal {

        @SerializedName("SendPort")
        private Integer sendPort;

        @SerializedName("RecvPort")
        private Integer recvPort;

        @SerializedName("Manual")
        private Manual manual;

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual.class */
        public static class Manual {

            @SerializedName("WorkMode")
            private WorkMode workMode;

            @SerializedName(CameraKeyConstants.PhotoFileFormat)
            private PhotoFileFormat photoFileFormat;

            @SerializedName("VideoFileFormat")
            private VideoFileFormat videoFileFormat;

            @SerializedName("TimeLapseInterval")
            private List<Integer> timeLapseInterval;

            @SerializedName(CameraKeyConstants.StorageType)
            private List<Integer> storageType;

            @SerializedName("PhotoBurstCount")
            private List<Integer> photoBurstCount;

            @SerializedName("WatermarkTimestamp")
            private WatermarkTimestamp watermarkTimestamp;

            @SerializedName("PhotoZoomValue")
            private PhotoZoomValue photoZoomValue;

            @SerializedName("VideoZoomValue")
            private VideoZoomValue videoZoomValue;

            @SerializedName("PhotoResolution")
            private PhotoResolution photoResolution;

            @SerializedName("ResolutionAndFrameRate")
            private ResolutionAndFrameRate resolutionAndFrameRate;

            @SerializedName("PIV")
            private PIV piv;

            @SerializedName("VideoStandard")
            private VideoStandard videoStandard;

            @SerializedName("IRTempMode")
            private List<Integer> iRTempMode;

            @SerializedName("IrImageMode")
            private IrImageMode irImageMode;

            @SerializedName("IrImageEnhance")
            private RangeStepIntValue irImageEnhance;

            @SerializedName("IrNr")
            private List<Integer> irNr;

            @SerializedName("IrIsoThermMode")
            private List<Integer> irIsoThermMode;

            @SerializedName("IrGain")
            private IrGain irGain;

            @SerializedName("IrTempAlarm")
            private IRHotColdValue irTempAlarm;

            @SerializedName("IrNrEmit")
            private RangeStepIntValue irNrEmit;

            @SerializedName("IrColor")
            private List<Integer> irColor;

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual$PIV.class */
            public static class PIV {

                @SerializedName("Default")
                private List<Integer> defaultX;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual$PhotoFileFormat.class */
            public static class PhotoFileFormat {

                @SerializedName("Default")
                private List<Integer> defaultX;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual$PhotoResolution.class */
            public static class PhotoResolution {

                @SerializedName("Default")
                private List<String> defaultX;

                public List<String> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<String> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual$PhotoZoomValue.class */
            public static class PhotoZoomValue {

                @SerializedName("Default")
                private RangeStepValue defaultX;

                public RangeStepValue getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(RangeStepValue rangeStepValue) {
                    this.defaultX = rangeStepValue;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual$ResolutionAndFrameRate.class */
            public static class ResolutionAndFrameRate {

                @SerializedName("Default")
                private HashMap<String, List<String>> defaultX;

                public HashMap<String, List<String>> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(HashMap<String, List<String>> map) {
                    this.defaultX = map;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual$VideoFileFormat.class */
            public static class VideoFileFormat {

                @SerializedName("Default")
                private List<Integer> defaultX;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual$VideoStandard.class */
            public static class VideoStandard {

                @SerializedName("Default")
                private List<Integer> defaultX;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual$VideoZoomValue.class */
            public static class VideoZoomValue {

                @SerializedName("Default")
                private RangeStepValue defaultX;

                public RangeStepValue getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(RangeStepValue rangeStepValue) {
                    this.defaultX = rangeStepValue;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual$WatermarkTimestamp.class */
            public static class WatermarkTimestamp {

                @SerializedName("Default")
                private Integer defaultX;

                @SerializedName("JPG")
                private Integer jpg;

                public Integer getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(Integer num) {
                    this.defaultX = num;
                }

                public Integer getJpg() {
                    return this.jpg;
                }

                public void setJpg(Integer num) {
                    this.jpg = num;
                }
            }

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL732$Thermal$Manual$WorkMode.class */
            public static class WorkMode {

                @SerializedName("Default")
                private List<Integer> defaultX;

                @SerializedName(CameraKeyConstants.HDR)
                private List<Integer> hdr;

                public List<Integer> getDefaultX() {
                    return this.defaultX;
                }

                public void setDefaultX(List<Integer> list) {
                    this.defaultX = list;
                }

                public List<Integer> getHdr() {
                    return this.hdr;
                }

                public void setHdr(List<Integer> list) {
                    this.hdr = list;
                }
            }

            public WorkMode getWorkMode() {
                return this.workMode;
            }

            public void setWorkMode(WorkMode workMode) {
                this.workMode = workMode;
            }

            public PhotoFileFormat getPhotoFileFormat() {
                return this.photoFileFormat;
            }

            public void setPhotoFileFormat(PhotoFileFormat photoFileFormat) {
                this.photoFileFormat = photoFileFormat;
            }

            public VideoFileFormat getVideoFileFormat() {
                return this.videoFileFormat;
            }

            public void setVideoFileFormat(VideoFileFormat videoFileFormat) {
                this.videoFileFormat = videoFileFormat;
            }

            public List<Integer> getTimeLapseInterval() {
                return this.timeLapseInterval;
            }

            public void setTimeLapseInterval(List<Integer> list) {
                this.timeLapseInterval = list;
            }

            public List<Integer> getStorageType() {
                return this.storageType;
            }

            public void setStorageType(List<Integer> list) {
                this.storageType = list;
            }

            public List<Integer> getPhotoBurstCount() {
                return this.photoBurstCount;
            }

            public void setPhotoBurstCount(List<Integer> list) {
                this.photoBurstCount = list;
            }

            public WatermarkTimestamp getWatermarkTimestamp() {
                return this.watermarkTimestamp;
            }

            public void setWatermarkTimestamp(WatermarkTimestamp watermarkTimestamp) {
                this.watermarkTimestamp = watermarkTimestamp;
            }

            public PhotoZoomValue getPhotoZoomValue() {
                return this.photoZoomValue;
            }

            public void setPhotoZoomValue(PhotoZoomValue photoZoomValue) {
                this.photoZoomValue = photoZoomValue;
            }

            public VideoZoomValue getVideoZoomValue() {
                return this.videoZoomValue;
            }

            public void setVideoZoomValue(VideoZoomValue videoZoomValue) {
                this.videoZoomValue = videoZoomValue;
            }

            public PhotoResolution getPhotoResolution() {
                return this.photoResolution;
            }

            public void setPhotoResolution(PhotoResolution photoResolution) {
                this.photoResolution = photoResolution;
            }

            public ResolutionAndFrameRate getResolutionAndFrameRate() {
                return this.resolutionAndFrameRate;
            }

            public void setResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate) {
                this.resolutionAndFrameRate = resolutionAndFrameRate;
            }

            public PIV getPiv() {
                return this.piv;
            }

            public void setPiv(PIV piv) {
                this.piv = piv;
            }

            public VideoStandard getVideoStandard() {
                return this.videoStandard;
            }

            public void setVideoStandard(VideoStandard videoStandard) {
                this.videoStandard = videoStandard;
            }

            public List<Integer> getiRTempMode() {
                return this.iRTempMode;
            }

            public void setiRTempMode(List<Integer> list) {
                this.iRTempMode = list;
            }

            public IrImageMode getIrImageMode() {
                return this.irImageMode;
            }

            public void setIrImageMode(IrImageMode irImageMode) {
                this.irImageMode = irImageMode;
            }

            public RangeStepIntValue getIrImageEnhance() {
                return this.irImageEnhance;
            }

            public void setIrImageEnhance(RangeStepIntValue rangeStepIntValue) {
                this.irImageEnhance = rangeStepIntValue;
            }

            public List<Integer> getIrNr() {
                return this.irNr;
            }

            public void setIrNr(List<Integer> list) {
                this.irNr = list;
            }

            public List<Integer> getIrIsoThermMode() {
                return this.irIsoThermMode;
            }

            public void setIrIsoThermMode(List<Integer> list) {
                this.irIsoThermMode = list;
            }

            public IrGain getIrGain() {
                return this.irGain;
            }

            public void setIrGain(IrGain irGain) {
                this.irGain = irGain;
            }

            public IRHotColdValue getIrTempAlarm() {
                return this.irTempAlarm;
            }

            public void setIrTempAlarm(IRHotColdValue iRHotColdValue) {
                this.irTempAlarm = iRHotColdValue;
            }

            public RangeStepIntValue getIrNrEmit() {
                return this.irNrEmit;
            }

            public void setIrNrEmit(RangeStepIntValue rangeStepIntValue) {
                this.irNrEmit = rangeStepIntValue;
            }

            public List<Integer> getIrColor() {
                return this.irColor;
            }

            public void setIrColor(List<Integer> list) {
                this.irColor = list;
            }
        }

        public Integer getSendPort() {
            return this.sendPort;
        }

        public void setSendPort(Integer num) {
            this.sendPort = num;
        }

        public Integer getRecvPort() {
            return this.recvPort;
        }

        public void setRecvPort(Integer num) {
            this.recvPort = num;
        }

        public Manual getManual() {
            return this.manual;
        }

        public void setManual(Manual manual) {
            this.manual = manual;
        }
    }

    public Gimbal getGimbal() {
        return this.gimbal;
    }

    public void setGimbal(Gimbal gimbal) {
        this.gimbal = gimbal;
    }
}
