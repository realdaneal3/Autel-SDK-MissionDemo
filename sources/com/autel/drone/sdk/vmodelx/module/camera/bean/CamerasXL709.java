package com.autel.drone.sdk.vmodelx.module.camera.bean;

import com.autel.drone.sdk.pbprotocol.constants.CameraKeyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709.class */
public class CamerasXL709 {

    @SerializedName("Gimbal")
    private Gimbal gimbal;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal.class */
    public static class Gimbal {

        @SerializedName("Verion")
        private String verion;

        @SerializedName("Type")
        private String type;

        @SerializedName("WideAngle")
        private WideAngle wideAngle;

        @SerializedName("Thermal")
        private Thermal thermal;

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal.class */
        public static class Thermal {

            @SerializedName("Manual")
            private Manual manual;

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$IrNrEmit.class */
                public static class IrNrEmit {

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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$IrTempAlarm.class */
                public static class IrTempAlarm {

                    @SerializedName("Hot")
                    private Hot hot;

                    @SerializedName("Cold")
                    private Cold cold;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$IrTempAlarm$Cold.class */
                    public static class Cold {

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

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$IrTempAlarm$Hot.class */
                    public static class Hot {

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

                    public Hot getHot() {
                        return this.hot;
                    }

                    public void setHot(Hot hot) {
                        this.hot = hot;
                    }

                    public Cold getCold() {
                        return this.cold;
                    }

                    public void setCold(Cold cold) {
                        this.cold = cold;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$PIV.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$PhotoFileFormat.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$PhotoResolution.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$PhotoZoomValue.class */
                public static class PhotoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$PhotoZoomValue$Default.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$ResolutionAndFrameRate.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$VideoFileFormat.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$VideoStandard.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$VideoZoomValue.class */
                public static class VideoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$VideoZoomValue$Default.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$WatermarkTimestamp.class */
                public static class WatermarkTimestamp {

                    @SerializedName("JPG")
                    private int jPG;

                    public int getJPG() {
                        return this.jPG;
                    }

                    public void setJPG(int i) {
                        this.jPG = i;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$Thermal$Manual$WorkMode.class */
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

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle.class */
        public static class WideAngle {

            @SerializedName("Manual")
            private Manual manual;

            @SerializedName("Task")
            private Task task;

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$AELocationMeterInfoX.class */
                public static class AELocationMeterInfoX {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    @SerializedName("AEB")
                    private RangeStepIntValue aEB;

                    @SerializedName("Bust")
                    private RangeStepIntValue bust;

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }

                    public RangeStepIntValue getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(RangeStepIntValue rangeStepIntValue) {
                        this.aEB = rangeStepIntValue;
                    }

                    public RangeStepIntValue getBust() {
                        return this.bust;
                    }

                    public void setBust(RangeStepIntValue rangeStepIntValue) {
                        this.bust = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$AELocationMeterInfoY.class */
                public static class AELocationMeterInfoY {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    @SerializedName("AEB")
                    private RangeStepIntValue aEB;

                    @SerializedName("Bust")
                    private RangeStepIntValue bust;

                    public RangeStepIntValue getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(RangeStepIntValue rangeStepIntValue) {
                        this.defaultX = rangeStepIntValue;
                    }

                    public RangeStepIntValue getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(RangeStepIntValue rangeStepIntValue) {
                        this.aEB = rangeStepIntValue;
                    }

                    public RangeStepIntValue getBust() {
                        return this.bust;
                    }

                    public void setBust(RangeStepIntValue rangeStepIntValue) {
                        this.bust = rangeStepIntValue;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$Contrast.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$Dehaze.class */
                public static class Dehaze {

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

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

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

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$DehazeMode.class */
                public static class DehazeMode {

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

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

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

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$ExposureCompensation.class */
                public static class ExposureCompensation {

                    @SerializedName("Default")
                    private List<Float> defaultX;

                    @SerializedName("AEB")
                    private List<Float> aEB;

                    @SerializedName("Burst")
                    private List<Float> burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Float> hDR;

                    @SerializedName("NightShot")
                    private List<Float> nightShot;

                    @SerializedName("LinkedZoom")
                    private List<Float> linkedZoom;

                    public List<Float> getDefaultX() {
                        return this.defaultX;
                    }

                    public void setDefaultX(List<Float> list) {
                        this.defaultX = list;
                    }

                    public List<Float> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<Float> list) {
                        this.aEB = list;
                    }

                    public List<Float> getBurst() {
                        return this.burst;
                    }

                    public void setBurst(List<Float> list) {
                        this.burst = list;
                    }

                    public List<Float> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<Float> list) {
                        this.hDR = list;
                    }

                    public List<Float> getNightShot() {
                        return this.nightShot;
                    }

                    public void setNightShot(List<Float> list) {
                        this.nightShot = list;
                    }

                    public List<Float> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Float> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$ImageStyle.class */
                public static class ImageStyle {

                    @SerializedName("Default")
                    private List<Integer> defaultX;

                    @SerializedName("AEB")
                    private List<Integer> aEB;

                    @SerializedName(CameraKeyConstants.HDR)
                    private List<Integer> hDR;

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

                    public List<Integer> getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(List<Integer> list) {
                        this.aEB = list;
                    }

                    public List<Integer> getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(List<Integer> list) {
                        this.hDR = list;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$ImageStyleMode.class */
                public static class ImageStyleMode {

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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$LensFocusMode.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$ManualFocus.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$PIV.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$PhotoFileFormat.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$PhotoISO.class */
                public static class PhotoISO {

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

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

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

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$PhotoISOMode.class */
                public static class PhotoISOMode {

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

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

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

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$PhotoResolution.class */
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

                    @SerializedName("TimeLapse")
                    private List<String> timeLapse;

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

                    public List<String> getTimeLapse() {
                        return this.timeLapse;
                    }

                    public void setTimeLapse(List<String> list) {
                        this.timeLapse = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$PhotoShutterSpeed.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$PhotoZoomValue.class */
                public static class PhotoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    @SerializedName("DNG")
                    private RangeStepValue dNG;

                    @SerializedName("DNG_JPG")
                    private RangeStepValue dNG_JPG;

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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$ResolutionAndFrameRate.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$Saturation.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$Sharpness.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$VideoFileFormat.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$VideoISO.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$VideoISOMode.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$VideoShutterSpeed.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$VideoStandard.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$VideoZoomValue.class */
                public static class VideoZoomValue {

                    @SerializedName("Default")
                    private RangeStepValue defaultX;

                    @SerializedName("8k25")
                    private RangeStepValue _$8k25;

                    @SerializedName("SuperNightVideo")
                    private RangeStepValue superNightVideo;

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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$WatermarkTimestamp.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$WhiteBalance.class */
                public static class WhiteBalance {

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

                    @SerializedName("LinkedZoom")
                    private List<Integer> linkedZoom;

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

                    public List<Integer> getLinkedZoom() {
                        return this.linkedZoom;
                    }

                    public void setLinkedZoom(List<Integer> list) {
                        this.linkedZoom = list;
                    }
                }

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$WhiteBalanceColorTem.class */
                public static class WhiteBalanceColorTem {

                    @SerializedName("Default")
                    private RangeStepIntValue defaultX;

                    @SerializedName("AEB")
                    private RangeStepIntValue aEB;

                    @SerializedName("Burst")
                    private RangeStepIntValue burst;

                    @SerializedName(CameraKeyConstants.HDR)
                    private RangeStepIntValue hDR;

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

                    public RangeStepIntValue getAEB() {
                        return this.aEB;
                    }

                    public void setAEB(RangeStepIntValue rangeStepIntValue) {
                        this.aEB = rangeStepIntValue;
                    }

                    public RangeStepIntValue getBurst() {
                        return this.burst;
                    }

                    public void setBurst(RangeStepIntValue rangeStepIntValue) {
                        this.burst = rangeStepIntValue;
                    }

                    public RangeStepIntValue getHDR() {
                        return this.hDR;
                    }

                    public void setHDR(RangeStepIntValue rangeStepIntValue) {
                        this.hDR = rangeStepIntValue;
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Manual$WorkMode.class */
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

            /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Task.class */
            public static class Task {

                @SerializedName("WorkMode")
                private WorkMode workMode;

                @SerializedName("PhotoResolution")
                private PhotoResolution photoResolution;

                @SerializedName("ResolutionAndFrameRate")
                private ResolutionAndFrameRate resolutionAndFrameRate;

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Task$PhotoResolution.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Task$ResolutionAndFrameRate.class */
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

                /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/camera/bean/CamerasXL709$Gimbal$WideAngle$Task$WorkMode.class */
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

        public WideAngle getWideAngle() {
            return this.wideAngle;
        }

        public void setWideAngle(WideAngle wideAngle) {
            this.wideAngle = wideAngle;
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
