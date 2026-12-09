package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class gvk extends gkk implements jvk {
    public gvk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService", (byte) 1);
    }

    @Override // defpackage.jvk
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeLong(j);
        H(parcelG, 23);
    }

    @Override // defpackage.jvk
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        stk.b(parcelG, bundle);
        H(parcelG, 9);
    }

    @Override // defpackage.jvk
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeLong(j);
        H(parcelG, 24);
    }

    @Override // defpackage.jvk
    public final void generateEventId(pvk pvkVar) {
        Parcel parcelG = g();
        stk.c(parcelG, pvkVar);
        H(parcelG, 22);
    }

    @Override // defpackage.jvk
    public final void getCachedAppInstanceId(pvk pvkVar) {
        Parcel parcelG = g();
        stk.c(parcelG, pvkVar);
        H(parcelG, 19);
    }

    @Override // defpackage.jvk
    public final void getConditionalUserProperties(String str, String str2, pvk pvkVar) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        stk.c(parcelG, pvkVar);
        H(parcelG, 10);
    }

    @Override // defpackage.jvk
    public final void getCurrentScreenClass(pvk pvkVar) {
        Parcel parcelG = g();
        stk.c(parcelG, pvkVar);
        H(parcelG, 17);
    }

    @Override // defpackage.jvk
    public final void getCurrentScreenName(pvk pvkVar) {
        Parcel parcelG = g();
        stk.c(parcelG, pvkVar);
        H(parcelG, 16);
    }

    @Override // defpackage.jvk
    public final void getGmpAppId(pvk pvkVar) {
        Parcel parcelG = g();
        stk.c(parcelG, pvkVar);
        H(parcelG, 21);
    }

    @Override // defpackage.jvk
    public final void getMaxUserProperties(String str, pvk pvkVar) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        stk.c(parcelG, pvkVar);
        H(parcelG, 6);
    }

    @Override // defpackage.jvk
    public final void getUserProperties(String str, String str2, boolean z, pvk pvkVar) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        ClassLoader classLoader = stk.a;
        parcelG.writeInt(z ? 1 : 0);
        stk.c(parcelG, pvkVar);
        H(parcelG, 5);
    }

    @Override // defpackage.jvk
    public final void initialize(vr6 vr6Var, vwk vwkVar, long j) {
        Parcel parcelG = g();
        stk.c(parcelG, vr6Var);
        stk.b(parcelG, vwkVar);
        parcelG.writeLong(j);
        H(parcelG, 1);
    }

    @Override // defpackage.jvk
    public final void initializeWithElapsedTime(vr6 vr6Var, vwk vwkVar, long j, long j2) {
        Parcel parcelG = g();
        stk.c(parcelG, vr6Var);
        stk.b(parcelG, vwkVar);
        parcelG.writeLong(j);
        parcelG.writeLong(j2);
        H(parcelG, 60);
    }

    @Override // defpackage.jvk
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        stk.b(parcelG, bundle);
        parcelG.writeInt(z ? 1 : 0);
        parcelG.writeInt(1);
        parcelG.writeLong(j);
        H(parcelG, 2);
    }

    @Override // defpackage.jvk
    public final void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        stk.b(parcelG, bundle);
        parcelG.writeInt(z ? 1 : 0);
        parcelG.writeInt(1);
        parcelG.writeLong(j);
        parcelG.writeLong(j2);
        H(parcelG, 59);
    }

    @Override // defpackage.jvk
    public final void logHealthData(int i, String str, vr6 vr6Var, vr6 vr6Var2, vr6 vr6Var3) {
        Parcel parcelG = g();
        parcelG.writeInt(5);
        parcelG.writeString("Error with data collection. Data lost.");
        stk.c(parcelG, vr6Var);
        stk.c(parcelG, vr6Var2);
        stk.c(parcelG, vr6Var3);
        H(parcelG, 33);
    }

    @Override // defpackage.jvk
    public final void onActivityCreatedByScionActivityInfo(xwk xwkVar, Bundle bundle, long j) {
        Parcel parcelG = g();
        stk.b(parcelG, xwkVar);
        stk.b(parcelG, bundle);
        parcelG.writeLong(j);
        H(parcelG, 53);
    }

    @Override // defpackage.jvk
    public final void onActivityDestroyedByScionActivityInfo(xwk xwkVar, long j) {
        Parcel parcelG = g();
        stk.b(parcelG, xwkVar);
        parcelG.writeLong(j);
        H(parcelG, 54);
    }

    @Override // defpackage.jvk
    public final void onActivityPausedByScionActivityInfo(xwk xwkVar, long j) {
        Parcel parcelG = g();
        stk.b(parcelG, xwkVar);
        parcelG.writeLong(j);
        H(parcelG, 55);
    }

    @Override // defpackage.jvk
    public final void onActivityResumedByScionActivityInfo(xwk xwkVar, long j) {
        Parcel parcelG = g();
        stk.b(parcelG, xwkVar);
        parcelG.writeLong(j);
        H(parcelG, 56);
    }

    @Override // defpackage.jvk
    public final void onActivitySaveInstanceStateByScionActivityInfo(xwk xwkVar, pvk pvkVar, long j) {
        Parcel parcelG = g();
        stk.b(parcelG, xwkVar);
        stk.c(parcelG, pvkVar);
        parcelG.writeLong(j);
        H(parcelG, 57);
    }

    @Override // defpackage.jvk
    public final void onActivityStartedByScionActivityInfo(xwk xwkVar, long j) {
        Parcel parcelG = g();
        stk.b(parcelG, xwkVar);
        parcelG.writeLong(j);
        H(parcelG, 51);
    }

    @Override // defpackage.jvk
    public final void onActivityStoppedByScionActivityInfo(xwk xwkVar, long j) {
        Parcel parcelG = g();
        stk.b(parcelG, xwkVar);
        parcelG.writeLong(j);
        H(parcelG, 52);
    }

    @Override // defpackage.jvk
    public final void registerOnMeasurementEventListener(ewk ewkVar) {
        Parcel parcelG = g();
        stk.c(parcelG, ewkVar);
        H(parcelG, 35);
    }

    @Override // defpackage.jvk
    public final void retrieveAndUploadBatches(bwk bwkVar) {
        Parcel parcelG = g();
        stk.c(parcelG, bwkVar);
        H(parcelG, 58);
    }

    @Override // defpackage.jvk
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelG = g();
        stk.b(parcelG, bundle);
        parcelG.writeLong(j);
        H(parcelG, 8);
    }

    @Override // defpackage.jvk
    public final void setCurrentScreenByScionActivityInfo(xwk xwkVar, String str, String str2, long j) {
        Parcel parcelG = g();
        stk.b(parcelG, xwkVar);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeLong(j);
        H(parcelG, 50);
    }

    @Override // defpackage.jvk
    public final void setDataCollectionEnabled(boolean z) {
        throw null;
    }

    @Override // defpackage.jvk
    public final void setMeasurementEnabled(boolean z, long j) {
        Parcel parcelG = g();
        ClassLoader classLoader = stk.a;
        parcelG.writeInt(z ? 1 : 0);
        parcelG.writeLong(j);
        H(parcelG, 11);
    }

    @Override // defpackage.jvk
    public final void setUserProperty(String str, String str2, vr6 vr6Var, boolean z, long j) {
        Parcel parcelG = g();
        parcelG.writeString(null);
        parcelG.writeString(str2);
        stk.c(parcelG, vr6Var);
        parcelG.writeInt(0);
        parcelG.writeLong(j);
        H(parcelG, 4);
    }
}
