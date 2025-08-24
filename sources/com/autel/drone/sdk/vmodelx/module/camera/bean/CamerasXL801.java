package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.autel.drone.sdk.pbprotocol.constants.CameraKeyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801.class */
public class CamerasXL801 {

    @SerializedName("Gimbal")
    private Gimbal gimbal;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal.class */
    public static class Gimbal {

        @SerializedName("Verion")
        private String verion;

        @SerializedName("Type")
        private String type;

        @SerializedName("Zoom")
        private Zoom zoom;

        @SerializedName("Thermal")
        private Thermal thermal;

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal.class */
        public static class Thermal {

            @SerializedName("Manual")
            private Manual manual;

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual.class */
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

                @SerializedName("PhotoZoomValue")
                private PhotoZoomValue photoZoomValue;

                @SerializedName("VideoZoomValue")
                private VideoZoomValue videoZoomValue;

                @SerializedName("PhotoResolution")
                private PhotoResolution photoResolution;

                @SerializedName("ResolutionAndFrameRate")
                private ResolutionAndFrameRate resolutionAndFrameRate;

                @SerializedName("PIV")
                private PIV pIV;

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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$PIV.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$PhotoFileFormat.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$PhotoResolution.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$PhotoZoomValue.class */
                public static class PhotoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$PhotoZoomValue$Default.class */
                    public static class Default {

                        @SerializedName("Min")
                        private int min;

                        @SerializedName("Max")
                        private int max;

                        @SerializedName("Step")
                        private double step;

                        public int getMin() {
                            return this.min;
                        }

                        public void setMin(int i) {
                            this.min = i;
                        }

                        public int getMax() {
                            return this.max;
                        }

                        public void setMax(int i) {
                            this.max = i;
                        }

                        public double getStep() {
                            return this.step;
                        }

                        public void setStep(double d) {
                            this.step = d;
                        }
                    }

                    public RangeStepValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepValue rangeStepValue) {
                        this.defaultX = rangeStepValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$ResolutionAndFrameRate.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$VideoFileFormat.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$VideoStandard.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$VideoZoomValue.class */
                public static class VideoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$VideoZoomValue$Default.class */
                    public static class Default {

                        @SerializedName("Min")
                        private int min;

                        @SerializedName("Max")
                        private int max;

                        @SerializedName("Step")
                        private double step;

                        public int getMin() {
                            return this.min;
                        }

                        public void setMin(int i) {
                            this.min = i;
                        }

                        public int getMax() {
                            return this.max;
                        }

                        public void setMax(int i) {
                            this.max = i;
                        }

                        public double getStep() {
                            return this.step;
                        }

                        public void setStep(double d) {
                            this.step = d;
                        }
                    }

                    public RangeStepValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepValue rangeStepValue) {
                        this.defaultX = rangeStepValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Thermal$Manual$WorkMode.class */
                public static class WorkMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hDR;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<Integer> list) {
                        this.hDR = list;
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

                public PIV getPIV() {
                    return this.pIV;
                }

                public void setPIV(PIV piv) {
                    this.pIV = piv;
                }

                public VideoStandard getVideoStandard() {
                    return this.videoStandard;
                }

                public void setVideoStandard(VideoStandard videoStandard) {
                    this.videoStandard = videoStandard;
                }

                public List<Integer> getIRTempMode() {
                    return this.iRTempMode;
                }

                public void setIRTempMode(List<Integer> list) {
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

            public Manual getManual() {
                return this.manual;
            }

            public void setManual(Manual manual) {
                this.manual = manual;
            }
        }

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom.class */
        public static class Zoom {

            @SerializedName("Manual")
            private Manual manual;

            @SerializedName("Task")
            private Task task;

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual.class */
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
                private PIV pIV;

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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$AELocationMeterInfoX.class */
                public static class AELocationMeterInfoX {

                    @SerializedName("Default")
                    private Default defaultX;

                    @SerializedName("AEB")
                    private AEB aEB;

                    @SerializedName("Bust")
                    private Bust bust;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$AELocationMeterInfoX$AEB.class */
                    public static class AEB {
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$AELocationMeterInfoX$Bust.class */
                    public static class Bust {
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$AELocationMeterInfoX$Default.class */
                    public static class Default {

                        @SerializedName("Min")
                        private int min;

                        @SerializedName("Max")
                        private int max;

                        @SerializedName("Step")
                        private int step;

                        public int getMin() {
                            return this.min;
                        }

                        public void setMin(int i) {
                            this.min = i;
                        }

                        public int getMax() {
                            return this.max;
                        }

                        public void setMax(int i) {
                            this.max = i;
                        }

                        public int getStep() {
                            return this.step;
                        }

                        public void setStep(int i) {
                            this.step = i;
                        }
                    }

                    public Default getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(Default r4) {
                        this.defaultX = r4;
                    }

                    public AEB getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(AEB aeb) {
                        this.aEB = aeb;
                    }

                    public Bust getBust() {
                        return this.bust;
                    }

                    public void setBust(Bust bust) {
                        this.bust = bust;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$AELocationMeterInfoY.class */
                public static class AELocationMeterInfoY {

                    @SerializedName("Default")
                    private Default defaultX;

                    @SerializedName("AEB")
                    private AEB aEB;

                    @SerializedName("Bust")
                    private Bust bust;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$AELocationMeterInfoY$AEB.class */
                    public static class AEB {
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$AELocationMeterInfoY$Bust.class */
                    public static class Bust {
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$AELocationMeterInfoY$Default.class */
                    public static class Default {

                        @SerializedName("Min")
                        private int min;

                        @SerializedName("Max")
                        private int max;

                        @SerializedName("Step")
                        private int step;

                        public int getMin() {
                            return this.min;
                        }

                        public void setMin(int i) {
                            this.min = i;
                        }

                        public int getMax() {
                            return this.max;
                        }

                        public void setMax(int i) {
                            this.max = i;
                        }

                        public int getStep() {
                            return this.step;
                        }

                        public void setStep(int i) {
                            this.step = i;
                        }
                    }

                    public Default getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(Default r4) {
                        this.defaultX = r4;
                    }

                    public AEB getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(AEB aeb) {
                        this.aEB = aeb;
                    }

                    public Bust getBust() {
                        return this.bust;
                    }

                    public void setBust(Bust bust) {
                        this.bust = bust;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$Contrast.class */
                public static class Contrast {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aEB;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hDR;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<Integer> list) {
                        this.aEB = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<Integer> list) {
                        this.hDR = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$Dehaze.class */
                public static class Dehaze {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<?> aEB;

                    @SerializedName("Burst")
                    private List<?> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hDR;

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

                    public List<?> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<?> list) {
                        this.aEB = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<?> list) {
                        this.burst = list;
                    }

                    public List<?> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<?> list) {
                        this.hDR = list;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$DehazeMode.class */
                public static class DehazeMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<?> aEB;

                    @SerializedName("Burst")
                    private List<?> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hDR;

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

                    public List<?> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<?> list) {
                        this.aEB = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<?> list) {
                        this.burst = list;
                    }

                    public List<?> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<?> list) {
                        this.hDR = list;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$ExposureCompensation.class */
                public static class ExposureCompensation {

                    @SerializedName("Default")
                    private List<Float> defaultX;

                    @SerializedName("AEB")
                    private List<?> aEB;

                    @SerializedName("Burst")
                    private List<?> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hDR;

                    @SerializedName("NightShot")
                    private List<?> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<?> linkedZoom;

                    public List<Float> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Float> list) {
                        this.defaultX = list;
                    }

                    public List<?> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<?> list) {
                        this.aEB = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<?> list) {
                        this.burst = list;
                    }

                    public List<?> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<?> list) {
                        this.hDR = list;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$ImageStyle.class */
                public static class ImageStyle {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<?> aEB;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hDR;

                    @SerializedName("Burst")
                    private List<?> burst;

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

                    public List<?> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<?> list) {
                        this.aEB = list;
                    }

                    public List<?> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<?> list) {
                        this.hDR = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<?> list) {
                        this.burst = list;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$ImageStyleMode.class */
                public static class ImageStyleMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<?> aEB;

                    @SerializedName("Burst")
                    private List<?> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hDR;

                    @SerializedName("NightShot")
                    private List<?> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<?> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<?> list) {
                        this.aEB = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<?> list) {
                        this.burst = list;
                    }

                    public List<?> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<?> list) {
                        this.hDR = list;
                    }

                    public List<?> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<?> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$LensFocusMode.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$ManualFocus.class */
                public static class ManualFocus {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$ManualFocus$Default.class */
                    public static class Default {

                        @SerializedName("Min")
                        private int min;

                        @SerializedName("Max")
                        private int max;

                        @SerializedName("Step")
                        private int step;

                        public int getMin() {
                            return this.min;
                        }

                        public void setMin(int i) {
                            this.min = i;
                        }

                        public int getMax() {
                            return this.max;
                        }

                        public void setMax(int i) {
                            this.max = i;
                        }

                        public int getStep() {
                            return this.step;
                        }

                        public void setStep(int i) {
                            this.step = i;
                        }
                    }

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$PIV.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$PhotoFileFormat.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$PhotoISO.class */
                public static class PhotoISO {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<?> aEB;

                    @SerializedName("Burst")
                    private List<?> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hDR;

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

                    public List<?> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<?> list) {
                        this.aEB = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<?> list) {
                        this.burst = list;
                    }

                    public List<?> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<?> list) {
                        this.hDR = list;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$PhotoISOMode.class */
                public static class PhotoISOMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<?> aEB;

                    @SerializedName("Burst")
                    private List<?> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hDR;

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

                    public List<?> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<?> list) {
                        this.aEB = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<?> list) {
                        this.burst = list;
                    }

                    public List<?> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<?> list) {
                        this.hDR = list;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$PhotoResolution.class */
                public static class PhotoResolution {

                    @SerializedName("Default")
                    private List<String> defaultX;

                    @SerializedName("AEB")
                    private List<String> aEB;

                    @SerializedName("Bust")
                    private List<String> bust;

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

                    public List<String> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<String> list) {
                        this.aEB = list;
                    }

                    public List<String> getBust() {
                        return this.bust;
                    }

                    public void setBust(List<String> list) {
                        this.bust = list;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$PhotoShutterSpeed.class */
                public static class PhotoShutterSpeed {

                    @SerializedName("Default")
                    private List<String> defaultX;

                    @SerializedName("Single")
                    private List<String> single;

                    @SerializedName("AEB")
                    private List<String> aEB;

                    @SerializedName("Burst")
                    private List<String> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<String> hDR;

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

                    public List<String> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<String> list) {
                        this.aEB = list;
                    }

                    public List<String> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<String> list) {
                        this.burst = list;
                    }

                    public List<String> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<String> list) {
                        this.hDR = list;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$PhotoZoomValue.class */
                public static class PhotoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    @SerializedName("DNG")
                    private RangeStepValue dNG;

                    @SerializedName("DNG_JPG")
                    private RangeStepValue dNG_JPG;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$PhotoZoomValue$DNG.class */
                    public static class DNG {

                        @SerializedName("Min")
                        private int min;

                        @SerializedName("Max")
                        private int max;

                        @SerializedName("Step")
                        private double step;

                        public int getMin() {
                            return this.min;
                        }

                        public void setMin(int i) {
                            this.min = i;
                        }

                        public int getMax() {
                            return this.max;
                        }

                        public void setMax(int i) {
                            this.max = i;
                        }

                        public double getStep() {
                            return this.step;
                        }

                        public void setStep(double d) {
                            this.step = d;
                        }
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$PhotoZoomValue$DNGJPG.class */
                    public static class DNGJPG {
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$PhotoZoomValue$Default.class */
                    public static class Default {

                        @SerializedName("Min")
                        private int min;

                        @SerializedName("Max")
                        private int max;

                        @SerializedName("Step")
                        private double step;

                        public int getMin() {
                            return this.min;
                        }

                        public void setMin(int i) {
                            this.min = i;
                        }

                        public int getMax() {
                            return this.max;
                        }

                        public void setMax(int i) {
                            this.max = i;
                        }

                        public double getStep() {
                            return this.step;
                        }

                        public void setStep(double d) {
                            this.step = d;
                        }
                    }

                    public RangeStepValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepValue rangeStepValue) {
                        this.defaultX = rangeStepValue;
                    }

                    public RangeStepValue getDNG() {
                        return this.dNG;
                    }

                    public void setDNG(RangeStepValue rangeStepValue) {
                        this.dNG = rangeStepValue;
                    }

                    public RangeStepValue getDNG_JPG() {
                        return this.dNG_JPG;
                    }

                    public void setDNG_JPG(RangeStepValue rangeStepValue) {
                        this.dNG_JPG = rangeStepValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$ResolutionAndFrameRate.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$Saturation.class */
                public static class Saturation {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aEB;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hDR;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<Integer> list) {
                        this.aEB = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<Integer> list) {
                        this.hDR = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$Sharpness.class */
                public static class Sharpness {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aEB;

                    @SerializedName("Burst")
                    private List<Integer> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hDR;

                    @SerializedName("NightShot")
                    private List<Integer> nightShot;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<Integer> list) {
                        this.aEB = list;
                    }

                    public List<Integer> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Integer> list) {
                        this.burst = list;
                    }

                    public List<Integer> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<Integer> list) {
                        this.hDR = list;
                    }

                    public List<Integer> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Integer> list) {
                        this.nightShot = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$TransModeComprassionStandard.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$VideoComprassionStandard.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$VideoFileFormat.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$VideoISO.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$VideoISOMode.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$VideoShutterSpeed.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$VideoZoomValue.class */
                public static class VideoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    @SerializedName("8k25")
                    private RangeStepValue _$8k25;

                    @SerializedName("SuperNightVideo")
                    private RangeStepValue superNightVideo;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$VideoZoomValue$Default.class */
                    public static class Default {

                        @SerializedName("Min")
                        private int min;

                        @SerializedName("Max")
                        private int max;

                        @SerializedName("Step")
                        private double step;

                        public int getMin() {
                            return this.min;
                        }

                        public void setMin(int i) {
                            this.min = i;
                        }

                        public int getMax() {
                            return this.max;
                        }

                        public void setMax(int i) {
                            this.max = i;
                        }

                        public double getStep() {
                            return this.step;
                        }

                        public void setStep(double d) {
                            this.step = d;
                        }
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$VideoZoomValue$SuperNightVideo.class */
                    public static class SuperNightVideo {

                        @SerializedName("Min")
                        private int min;

                        @SerializedName("Max")
                        private int max;

                        @SerializedName("Step")
                        private double step;

                        public int getMin() {
                            return this.min;
                        }

                        public void setMin(int i) {
                            this.min = i;
                        }

                        public int getMax() {
                            return this.max;
                        }

                        public void setMax(int i) {
                            this.max = i;
                        }

                        public double getStep() {
                            return this.step;
                        }

                        public void setStep(double d) {
                            this.step = d;
                        }
                    }

                    public RangeStepValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepValue rangeStepValue) {
                        this.defaultX = rangeStepValue;
                    }

                    public RangeStepValue get_$8k25() {
                        return this._$8k25;
                    }

                    public void set_$8k25(RangeStepValue rangeStepValue) {
                        this._$8k25 = rangeStepValue;
                    }

                    public RangeStepValue getSuperNightVideo() {
                        return this.superNightVideo;
                    }

                    public void setSuperNightVideo(RangeStepValue rangeStepValue) {
                        this.superNightVideo = rangeStepValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$WatermarkTimestamp.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$WhiteBalance.class */
                public static class WhiteBalance {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<?> aEB;

                    @SerializedName("Burst")
                    private List<?> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<?> hDR;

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

                    public List<?> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<?> list) {
                        this.aEB = list;
                    }

                    public List<?> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<?> list) {
                        this.burst = list;
                    }

                    public List<?> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<?> list) {
                        this.hDR = list;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$WhiteBalanceColorTem.class */
                public static class WhiteBalanceColorTem {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    @SerializedName("AEB")
                    private AEB aEB;

                    @SerializedName("Burst")
                    private Burst burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private HDR hDR;

                    @SerializedName("NightShot")
                    private NightShot nightShot;

                    @SerializedName("LinkedZoom")
                    private LinkedZoom linkedZoom;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$WhiteBalanceColorTem$AEB.class */
                    public static class AEB {
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$WhiteBalanceColorTem$Burst.class */
                    public static class Burst {
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$WhiteBalanceColorTem$Default.class */
                    public static class Default {

                        @SerializedName("Min")
                        private int min;

                        @SerializedName("Max")
                        private int max;

                        @SerializedName("Step")
                        private int step;

                        public int getMin() {
                            return this.min;
                        }

                        public void setMin(int i) {
                            this.min = i;
                        }

                        public int getMax() {
                            return this.max;
                        }

                        public void setMax(int i) {
                            this.max = i;
                        }

                        public int getStep() {
                            return this.step;
                        }

                        public void setStep(int i) {
                            this.step = i;
                        }
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$WhiteBalanceColorTem$HDR.class */
                    public static class HDR {
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$WhiteBalanceColorTem$LinkedZoom.class */
                    public static class LinkedZoom {
                    }

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$WhiteBalanceColorTem$NightShot.class */
                    public static class NightShot {
                    }

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }

                    public AEB getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(AEB aeb) {
                        this.aEB = aeb;
                    }

                    public Burst getBurst() {
                        return this.burst;
                    }

                    public void setBurst(Burst burst) {
                        this.burst = burst;
                    }

                    public HDR getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(HDR hdr) {
                        this.hDR = hdr;
                    }

                    public NightShot getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(NightShot nightShot) {
                        this.nightShot = nightShot;
                    }

                    public LinkedZoom getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(LinkedZoom linkedZoom) {
                        this.linkedZoom = linkedZoom;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Manual$WorkMode.class */
                public static class WorkMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hDR;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<Integer> list) {
                        this.hDR = list;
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

                public List<Integer> getAEBCaptureCount() {
                    return this.aEBCaptureCount;
                }

                public void setAEBCaptureCount(List<Integer> list) {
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

                public AELocationMeterInfoX getAELocationMeterInfoX() {
                    return this.aELocationMeterInfoX;
                }

                public void setAELocationMeterInfoX(AELocationMeterInfoX aELocationMeterInfoX) {
                    this.aELocationMeterInfoX = aELocationMeterInfoX;
                }

                public AELocationMeterInfoY getAELocationMeterInfoY() {
                    return this.aELocationMeterInfoY;
                }

                public void setAELocationMeterInfoY(AELocationMeterInfoY aELocationMeterInfoY) {
                    this.aELocationMeterInfoY = aELocationMeterInfoY;
                }

                public PIV getPIV() {
                    return this.pIV;
                }

                public void setPIV(PIV piv) {
                    this.pIV = piv;
                }

                public VideoComprassionStandard getVideoComprassionStandard() {
                    return this.videoComprassionStandard;
                }

                public void setVideoComprassionStandard(VideoComprassionStandard videoComprassionStandard) {
                    this.videoComprassionStandard = videoComprassionStandard;
                }

                public TransModeComprassionStandard getTransModeComprassionStandard() {
                    return this.transModeComprassionStandard;
                }

                public void setTransModeComprassionStandard(TransModeComprassionStandard transModeComprassionStandard) {
                    this.transModeComprassionStandard = transModeComprassionStandard;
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

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Task.class */
            public static class Task {

                @SerializedName("WorkMode")
                private WorkMode workMode;

                @SerializedName("PhotoResolution")
                private PhotoResolution photoResolution;

                @SerializedName("ResolutionAndFrameRate")
                private ResolutionAndFrameRate resolutionAndFrameRate;

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Task$PhotoResolution.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Task$ResolutionAndFrameRate.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL801$Gimbal$Zoom$Task$WorkMode.class */
                public static class WorkMode {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hDR;

                    public List<Integer> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Integer> list) {
                        this.defaultX = list;
                    }

                    public List<Integer> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<Integer> list) {
                        this.hDR = list;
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

        public Zoom getZoom() {
            return this.zoom;
        }

        public void setZoom(Zoom zoom) {
            this.zoom = zoom;
        }

        public Thermal getThermal() {
            return this.thermal;
        }

        public void setThermal(Thermal thermal) {
            this.thermal = thermal;
        }
    }

    public Gimbal getGimbal() {
        return this.gimbal;
    }

    public void setGimbal(Gimbal gimbal) {
        this.gimbal = gimbal;
    }
}
