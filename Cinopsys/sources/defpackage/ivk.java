package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ivk extends qtk implements jvk {
    public static jvk asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof jvk ? (jvk) iInterfaceQueryLocalInterface : new gvk(iBinder);
    }

    @Override // defpackage.qtk
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        boolean z;
        pvk mvkVar = null;
        bwk rvkVar = null;
        pvk mvkVar2 = null;
        pvk mvkVar3 = null;
        pvk mvkVar4 = null;
        pvk mvkVar5 = null;
        ewk cwkVar = null;
        ewk cwkVar2 = null;
        ewk cwkVar3 = null;
        pvk mvkVar6 = null;
        pvk mvkVar7 = null;
        pvk mvkVar8 = null;
        pvk mvkVar9 = null;
        pvk mvkVar10 = null;
        pvk mvkVar11 = null;
        swk gwkVar = null;
        pvk mvkVar12 = null;
        pvk mvkVar13 = null;
        pvk mvkVar14 = null;
        pvk mvkVar15 = null;
        pvk mvkVar16 = null;
        switch (i) {
            case 1:
                vr6 vr6VarF = uka.f(parcel.readStrongBinder());
                vwk vwkVar = (vwk) stk.a(parcel, vwk.CREATOR);
                long j = parcel.readLong();
                stk.d(parcel);
                initialize(vr6VarF, vwkVar, j);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) stk.a(parcel, Bundle.CREATOR);
                boolean z2 = parcel.readInt() != 0;
                boolean z3 = parcel.readInt() != 0;
                long j2 = parcel.readLong();
                stk.d(parcel);
                logEvent(string, string2, bundle, z2, z3, j2);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) stk.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar = iInterfaceQueryLocalInterface instanceof pvk ? (pvk) iInterfaceQueryLocalInterface : new mvk(strongBinder);
                }
                pvk pvkVar = mvkVar;
                long j3 = parcel.readLong();
                stk.d(parcel);
                logEventAndBundle(string3, string4, bundle2, pvkVar, j3);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                vr6 vr6VarF2 = uka.f(parcel.readStrongBinder());
                ClassLoader classLoader = stk.a;
                z = parcel.readInt() != 0;
                long j4 = parcel.readLong();
                stk.d(parcel);
                setUserProperty(string5, string6, vr6VarF2, z, j4);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                ClassLoader classLoader2 = stk.a;
                z = parcel.readInt() != 0;
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar16 = iInterfaceQueryLocalInterface2 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface2 : new mvk(strongBinder2);
                }
                stk.d(parcel);
                getUserProperties(string7, string8, z, mvkVar16);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar15 = iInterfaceQueryLocalInterface3 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface3 : new mvk(strongBinder3);
                }
                stk.d(parcel);
                getMaxUserProperties(string9, mvkVar15);
                break;
            case 7:
                String string10 = parcel.readString();
                long j5 = parcel.readLong();
                stk.d(parcel);
                setUserId(string10, j5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) stk.a(parcel, Bundle.CREATOR);
                long j6 = parcel.readLong();
                stk.d(parcel);
                setConditionalUserProperty(bundle3, j6);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) stk.a(parcel, Bundle.CREATOR);
                stk.d(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar14 = iInterfaceQueryLocalInterface4 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface4 : new mvk(strongBinder4);
                }
                stk.d(parcel);
                getConditionalUserProperties(string13, string14, mvkVar14);
                break;
            case 11:
                ClassLoader classLoader3 = stk.a;
                z = parcel.readInt() != 0;
                long j7 = parcel.readLong();
                stk.d(parcel);
                setMeasurementEnabled(z, j7);
                break;
            case 12:
                long j8 = parcel.readLong();
                stk.d(parcel);
                resetAnalyticsData(j8);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                long j9 = parcel.readLong();
                stk.d(parcel);
                setMinimumSessionDuration(j9);
                break;
            case 14:
                long j10 = parcel.readLong();
                stk.d(parcel);
                setSessionTimeoutDuration(j10);
                break;
            case 15:
                vr6 vr6VarF3 = uka.f(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j11 = parcel.readLong();
                stk.d(parcel);
                setCurrentScreen(vr6VarF3, string15, string16, j11);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar13 = iInterfaceQueryLocalInterface5 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface5 : new mvk(strongBinder5);
                }
                stk.d(parcel);
                getCurrentScreenName(mvkVar13);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar12 = iInterfaceQueryLocalInterface6 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface6 : new mvk(strongBinder6);
                }
                stk.d(parcel);
                getCurrentScreenClass(mvkVar12);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    gwkVar = iInterfaceQueryLocalInterface7 instanceof swk ? (swk) iInterfaceQueryLocalInterface7 : new gwk(strongBinder7);
                }
                stk.d(parcel);
                setInstanceIdProvider(gwkVar);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar11 = iInterfaceQueryLocalInterface8 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface8 : new mvk(strongBinder8);
                }
                stk.d(parcel);
                getCachedAppInstanceId(mvkVar11);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar10 = iInterfaceQueryLocalInterface9 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface9 : new mvk(strongBinder9);
                }
                stk.d(parcel);
                getAppInstanceId(mvkVar10);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar9 = iInterfaceQueryLocalInterface10 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface10 : new mvk(strongBinder10);
                }
                stk.d(parcel);
                getGmpAppId(mvkVar9);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar8 = iInterfaceQueryLocalInterface11 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface11 : new mvk(strongBinder11);
                }
                stk.d(parcel);
                generateEventId(mvkVar8);
                break;
            case 23:
                String string17 = parcel.readString();
                long j12 = parcel.readLong();
                stk.d(parcel);
                beginAdUnitExposure(string17, j12);
                break;
            case 24:
                String string18 = parcel.readString();
                long j13 = parcel.readLong();
                stk.d(parcel);
                endAdUnitExposure(string18, j13);
                break;
            case 25:
                vr6 vr6VarF4 = uka.f(parcel.readStrongBinder());
                long j14 = parcel.readLong();
                stk.d(parcel);
                onActivityStarted(vr6VarF4, j14);
                break;
            case 26:
                vr6 vr6VarF5 = uka.f(parcel.readStrongBinder());
                long j15 = parcel.readLong();
                stk.d(parcel);
                onActivityStopped(vr6VarF5, j15);
                break;
            case 27:
                vr6 vr6VarF6 = uka.f(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) stk.a(parcel, Bundle.CREATOR);
                long j16 = parcel.readLong();
                stk.d(parcel);
                onActivityCreated(vr6VarF6, bundle5, j16);
                break;
            case 28:
                vr6 vr6VarF7 = uka.f(parcel.readStrongBinder());
                long j17 = parcel.readLong();
                stk.d(parcel);
                onActivityDestroyed(vr6VarF7, j17);
                break;
            case 29:
                vr6 vr6VarF8 = uka.f(parcel.readStrongBinder());
                long j18 = parcel.readLong();
                stk.d(parcel);
                onActivityPaused(vr6VarF8, j18);
                break;
            case 30:
                vr6 vr6VarF9 = uka.f(parcel.readStrongBinder());
                long j19 = parcel.readLong();
                stk.d(parcel);
                onActivityResumed(vr6VarF9, j19);
                break;
            case 31:
                vr6 vr6VarF10 = uka.f(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar7 = iInterfaceQueryLocalInterface12 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface12 : new mvk(strongBinder12);
                }
                long j20 = parcel.readLong();
                stk.d(parcel);
                onActivitySaveInstanceState(vr6VarF10, mvkVar7, j20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) stk.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar6 = iInterfaceQueryLocalInterface13 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface13 : new mvk(strongBinder13);
                }
                long j21 = parcel.readLong();
                stk.d(parcel);
                performAction(bundle6, mvkVar6, j21);
                break;
            case 33:
                int i2 = parcel.readInt();
                String string19 = parcel.readString();
                vr6 vr6VarF11 = uka.f(parcel.readStrongBinder());
                vr6 vr6VarF12 = uka.f(parcel.readStrongBinder());
                vr6 vr6VarF13 = uka.f(parcel.readStrongBinder());
                stk.d(parcel);
                logHealthData(i2, string19, vr6VarF11, vr6VarF12, vr6VarF13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    cwkVar3 = iInterfaceQueryLocalInterface14 instanceof ewk ? (ewk) iInterfaceQueryLocalInterface14 : new cwk(strongBinder14);
                }
                stk.d(parcel);
                setEventInterceptor(cwkVar3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    cwkVar2 = iInterfaceQueryLocalInterface15 instanceof ewk ? (ewk) iInterfaceQueryLocalInterface15 : new cwk(strongBinder15);
                }
                stk.d(parcel);
                registerOnMeasurementEventListener(cwkVar2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    cwkVar = iInterfaceQueryLocalInterface16 instanceof ewk ? (ewk) iInterfaceQueryLocalInterface16 : new cwk(strongBinder16);
                }
                stk.d(parcel);
                unregisterOnMeasurementEventListener(cwkVar);
                break;
            case 37:
                HashMap hashMap = parcel.readHashMap(stk.a);
                stk.d(parcel);
                initForTests(hashMap);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar5 = iInterfaceQueryLocalInterface17 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface17 : new mvk(strongBinder17);
                }
                int i3 = parcel.readInt();
                stk.d(parcel);
                getTestFlag(mvkVar5, i3);
                break;
            case 39:
                ClassLoader classLoader4 = stk.a;
                z = parcel.readInt() != 0;
                stk.d(parcel);
                setDataCollectionEnabled(z);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar4 = iInterfaceQueryLocalInterface18 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface18 : new mvk(strongBinder18);
                }
                stk.d(parcel);
                isDataCollectionEnabled(mvkVar4);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) stk.a(parcel, Bundle.CREATOR);
                stk.d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j22 = parcel.readLong();
                stk.d(parcel);
                clearMeasurementEnabled(j22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) stk.a(parcel, Bundle.CREATOR);
                long j23 = parcel.readLong();
                stk.d(parcel);
                setConsent(bundle8, j23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) stk.a(parcel, Bundle.CREATOR);
                long j24 = parcel.readLong();
                stk.d(parcel);
                setConsentThirdParty(bundle9, j24);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar3 = iInterfaceQueryLocalInterface19 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface19 : new mvk(strongBinder19);
                }
                stk.d(parcel);
                getSessionId(mvkVar3);
                break;
            case 48:
                Intent intent = (Intent) stk.a(parcel, Intent.CREATOR);
                stk.d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                xwk xwkVar = (xwk) stk.a(parcel, xwk.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j25 = parcel.readLong();
                stk.d(parcel);
                setCurrentScreenByScionActivityInfo(xwkVar, string20, string21, j25);
                break;
            case 51:
                xwk xwkVar2 = (xwk) stk.a(parcel, xwk.CREATOR);
                long j26 = parcel.readLong();
                stk.d(parcel);
                onActivityStartedByScionActivityInfo(xwkVar2, j26);
                break;
            case 52:
                xwk xwkVar3 = (xwk) stk.a(parcel, xwk.CREATOR);
                long j27 = parcel.readLong();
                stk.d(parcel);
                onActivityStoppedByScionActivityInfo(xwkVar3, j27);
                break;
            case 53:
                xwk xwkVar4 = (xwk) stk.a(parcel, xwk.CREATOR);
                Bundle bundle10 = (Bundle) stk.a(parcel, Bundle.CREATOR);
                long j28 = parcel.readLong();
                stk.d(parcel);
                onActivityCreatedByScionActivityInfo(xwkVar4, bundle10, j28);
                break;
            case 54:
                xwk xwkVar5 = (xwk) stk.a(parcel, xwk.CREATOR);
                long j29 = parcel.readLong();
                stk.d(parcel);
                onActivityDestroyedByScionActivityInfo(xwkVar5, j29);
                break;
            case 55:
                xwk xwkVar6 = (xwk) stk.a(parcel, xwk.CREATOR);
                long j30 = parcel.readLong();
                stk.d(parcel);
                onActivityPausedByScionActivityInfo(xwkVar6, j30);
                break;
            case 56:
                xwk xwkVar7 = (xwk) stk.a(parcel, xwk.CREATOR);
                long j31 = parcel.readLong();
                stk.d(parcel);
                onActivityResumedByScionActivityInfo(xwkVar7, j31);
                break;
            case 57:
                xwk xwkVar8 = (xwk) stk.a(parcel, xwk.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    mvkVar2 = iInterfaceQueryLocalInterface20 instanceof pvk ? (pvk) iInterfaceQueryLocalInterface20 : new mvk(strongBinder20);
                }
                long j32 = parcel.readLong();
                stk.d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(xwkVar8, mvkVar2, j32);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    rvkVar = iInterfaceQueryLocalInterface21 instanceof bwk ? (bwk) iInterfaceQueryLocalInterface21 : new rvk(strongBinder21);
                }
                stk.d(parcel);
                retrieveAndUploadBatches(rvkVar);
                break;
            case 59:
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                Bundle bundle11 = (Bundle) stk.a(parcel, Bundle.CREATOR);
                boolean z4 = parcel.readInt() != 0;
                boolean z5 = parcel.readInt() != 0;
                long j33 = parcel.readLong();
                long j34 = parcel.readLong();
                stk.d(parcel);
                logEventWithElapsedTime(string22, string23, bundle11, z4, z5, j33, j34);
                break;
            case 60:
                vr6 vr6VarF14 = uka.f(parcel.readStrongBinder());
                vwk vwkVar2 = (vwk) stk.a(parcel, vwk.CREATOR);
                long j35 = parcel.readLong();
                long j36 = parcel.readLong();
                stk.d(parcel);
                initializeWithElapsedTime(vr6VarF14, vwkVar2, j35, j36);
                break;
            case 61:
                long j37 = parcel.readLong();
                long j38 = parcel.readLong();
                stk.d(parcel);
                resetAnalyticsDataWithElapsedTime(j37, j38);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
