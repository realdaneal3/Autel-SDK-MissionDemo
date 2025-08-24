package com.autel.drone.sdk.vmodelx.manager;

import com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager;
import com.autel.drone.sdk.vmodelx.module.camera.ICameraSupport;
import com.autel.drone.sdk.vmodelx.module.camera.bean.Gimbal;
import com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum;
import com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010��\n��\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n��\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018��2\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0016J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00042\u0006\u0010\u0014\u001a\u00020\tH\u0016J\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001d2\u0006\u0010\u0017\u001a\u00020\tH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005H\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0017\u001a\u00020\tH\u0016J\u001e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0&H\u0016J\u0010\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\rH\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u000e¢\u0006\u0002\n��R&\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00040\bX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n��¨\u0006)"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/CameraAbilitySetManager;", "Lcom/autel/drone/sdk/vmodelx/interfaces/ICameraAbilitySetManager;", "()V", "gimbalList", "", "", "", "lensMap", "", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/GimbalTypeEnum;", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LensTypeEnum;", "", "mCameraSupport", "Lcom/autel/drone/sdk/vmodelx/module/camera/ICameraSupport;", "mGimbals", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/Gimbal;", "mGson", "Lcom/google/gson/Gson;", "getCameraSupport", "getGimbals", "gimbalType", "getLenId", "lensType", "type", "(Lcom/autel/drone/sdk/vmodelx/module/camera/bean/LensTypeEnum;Ljava/lang/String;)Ljava/lang/Integer;", "getLensId", "xlCommon", "Lcom/autel/drone/sdk/vmodelx/module/camera/bean/Gimbal$XLCommon;", "getLensList", "", "hasWideAngle", "", "gimbalDeviceType", "iniTargetGimbal", "initGimbals", "", "gimbals", "gimbalTypes", "", "setCameraSupport", "cameraSupport", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/CameraAbilitySetManager.class */
public final class CameraAbilitySetManager implements ICameraAbilitySetManager {

    @Nullable
    private Gimbal mGimbals;

    @NotNull
    private Map<String, ? extends Object> gimbalList = new LinkedHashMap();

    @NotNull
    private Map<GimbalTypeEnum, Map<LensTypeEnum, Integer>> lensMap = new HashMap();

    @NotNull
    private final Gson mGson = new Gson();

    @Nullable
    private ICameraSupport mCameraSupport;

    @Metadata(mv = {1, 5, 1}, k = 3, xi = 48)
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/CameraAbilitySetManager$WhenMappings.class */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LensTypeEnum.values().length];
            iArr[LensTypeEnum.Zoom.ordinal()] = 1;
            iArr[LensTypeEnum.Thermal.ordinal()] = 2;
            iArr[LensTypeEnum.WideAngle.ordinal()] = 3;
            iArr[LensTypeEnum.Visible.ordinal()] = 4;
            iArr[LensTypeEnum.Telephoto.ordinal()] = 5;
            iArr[LensTypeEnum.NightVision.ordinal()] = 6;
            iArr[LensTypeEnum.TeleZoom.ordinal()] = 7;
            iArr[LensTypeEnum.TeleThermal.ordinal()] = 8;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int getLensId(LensTypeEnum lensTypeEnum, Gimbal.XLCommon xLCommon) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[lensTypeEnum.ordinal()]) {
            case 1:
                return xLCommon.getZoom();
            case 2:
                return xLCommon.getThermal();
            case 3:
                return xLCommon.getWideAngle();
            case 4:
                return xLCommon.getVisible();
            case 5:
                return xLCommon.getTelephoto();
            case 6:
                return xLCommon.getNightVision();
            case 7:
                return xLCommon.getTeleZoom();
            case 8:
                return xLCommon.getTeleThermal();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager
    @NotNull
    public Map<LensTypeEnum, Integer> getGimbals(@NotNull GimbalTypeEnum gimbalTypeEnum) {
        Intrinsics.checkNotNullParameter(gimbalTypeEnum, "gimbalType");
        Map<LensTypeEnum, Integer> map = this.lensMap.get(gimbalTypeEnum);
        Map<LensTypeEnum, Integer> map2 = map;
        if (map == null) {
            map2 = linkedHashMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
        }
        return map2;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager
    public void initGimbals(@NotNull Gimbal gimbal, @NotNull List<GimbalTypeEnum> list) {
        Intrinsics.checkNotNullParameter(gimbal, "gimbals");
        Intrinsics.checkNotNullParameter(list, "gimbalTypes");
        this.mGimbals = gimbal;
        Map<String, ? extends Object> gimbals = gimbal == null ? null : gimbal.getGimbals();
        if (gimbals == null) {
            gimbals = linkedHashMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
        }
        this.gimbalList = gimbals;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            iniTargetGimbal((GimbalTypeEnum) it.next());
        }
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager
    @Nullable
    public Gimbal.XLCommon iniTargetGimbal(@NotNull GimbalTypeEnum gimbalTypeEnum) {
        Intrinsics.checkNotNullParameter(gimbalTypeEnum, "type");
        if (this.gimbalList.isEmpty()) {
            return null;
        }
        Object objFromJson = this.mGson.fromJson(String.valueOf(this.gimbalList.get(gimbalTypeEnum.getValue())), Gimbal.XLCommon.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "mGson.fromJson(gimbalLis…bal.XLCommon::class.java)");
        Gimbal.XLCommon xLCommon = (Gimbal.XLCommon) objFromJson;
        Iterator<String> itKeys = new JSONObject(String.valueOf(this.gimbalList.get(gimbalTypeEnum.getValue()))).keys();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String string = itKeys.next().toString();
            LensTypeEnum.Companion companion = LensTypeEnum.Companion;
            arrayList.add(companion.find(string));
            map.put(companion.find(string), Integer.valueOf(getLensId(companion.find(string), xLCommon)));
        }
        this.lensMap.put(gimbalTypeEnum, map);
        return xLCommon;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager
    @Nullable
    public List<LensTypeEnum> getLensList(@NotNull GimbalTypeEnum gimbalTypeEnum) {
        Intrinsics.checkNotNullParameter(gimbalTypeEnum, "type");
        if (this.gimbalList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = new JSONObject(String.valueOf(this.gimbalList.get(gimbalTypeEnum.getValue()))).keys();
        while (itKeys.hasNext()) {
            arrayList.add(LensTypeEnum.Companion.find(itKeys.next().toString()));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0091, code lost:
    
        if (r0 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ac, code lost:
    
        if (r0 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bd, code lost:
    
        return r5.get(r6);
     */
    @Override // com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Integer getLenId(@org.jetbrains.annotations.NotNull com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum r6, @org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            r5 = this;
            r0 = r5
            r1 = r7
            r2 = r6
            java.lang.String r3 = "lensType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            java.lang.String r2 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            java.util.Map<com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum, java.util.Map<com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum, java.lang.Integer>> r0 = r0.lensMap
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1d
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L1d:
            int[] r0 = com.autel.drone.sdk.vmodelx.manager.CameraAbilitySetManager.WhenMappings.$EnumSwitchMapping$0
            r1 = r6
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 != r1) goto L97
            r0 = r5
            java.util.Map<com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum, java.util.Map<com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum, java.lang.Integer>> r0 = r0.lensMap
            com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum$Companion r1 = com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum.Companion
            r2 = r1
            r8 = r2
            r2 = r7
            com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum r1 = r1.find(r2)
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            r1 = r0
            r9 = r1
            if (r0 != 0) goto L48
            r0 = 0
            goto L53
        L48:
            r0 = r9
            r1 = r6
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
        L53:
            if (r0 != 0) goto L7e
            r0 = r5
            java.util.Map<com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum, java.util.Map<com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum, java.lang.Integer>> r0 = r0.lensMap
            r1 = r8
            r2 = r7
            com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum r1 = r1.find(r2)
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            r1 = r0
            r5 = r1
            if (r0 != 0) goto L6f
            goto Laf
        L6f:
            r0 = r5
            com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum r1 = com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum.Visible
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto Lbd
        L7e:
            r0 = r5
            java.util.Map<com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum, java.util.Map<com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum, java.lang.Integer>> r0 = r0.lensMap
            r1 = r8
            r2 = r7
            com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum r1 = r1.find(r2)
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            r1 = r0
            r5 = r1
            if (r0 != 0) goto Lb3
            goto Laf
        L97:
            r0 = r5
            java.util.Map<com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum, java.util.Map<com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum, java.lang.Integer>> r0 = r0.lensMap
            com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum$Companion r1 = com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum.Companion
            r2 = r7
            com.autel.drone.sdk.vmodelx.module.camera.bean.GimbalTypeEnum r1 = r1.find(r2)
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            r1 = r0
            r5 = r1
            if (r0 != 0) goto Lb3
        Laf:
            r0 = 0
            goto Lbd
        Lb3:
            r0 = r5
            r1 = r6
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
        Lbd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.manager.CameraAbilitySetManager.getLenId(com.autel.drone.sdk.vmodelx.module.camera.bean.LensTypeEnum, java.lang.String):java.lang.Integer");
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager
    public void setCameraSupport(@NotNull ICameraSupport iCameraSupport) {
        Intrinsics.checkNotNullParameter(iCameraSupport, "cameraSupport");
        this.mCameraSupport = iCameraSupport;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager
    @Nullable
    public ICameraSupport getCameraSupport() {
        return this.mCameraSupport;
    }

    @Override // com.autel.drone.sdk.vmodelx.interfaces.ICameraAbilitySetManager
    public boolean hasWideAngle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "gimbalDeviceType");
        List<LensTypeEnum> lensList = getLensList(GimbalTypeEnum.Companion.find(str));
        return lensList != null && lensList.contains(LensTypeEnum.WideAngle);
    }
}
