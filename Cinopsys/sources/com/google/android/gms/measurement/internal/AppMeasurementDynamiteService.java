package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import defpackage.bwk;
import defpackage.del;
import defpackage.ds;
import defpackage.eb2;
import defpackage.ewk;
import defpackage.f4l;
import defpackage.gcl;
import defpackage.h6l;
import defpackage.i1l;
import defpackage.iik;
import defpackage.itk;
import defpackage.ivk;
import defpackage.j7l;
import defpackage.k2l;
import defpackage.lzk;
import defpackage.m70;
import defpackage.m7l;
import defpackage.n02;
import defpackage.n0l;
import defpackage.nz3;
import defpackage.p6l;
import defpackage.pvk;
import defpackage.qwk;
import defpackage.s3l;
import defpackage.s6l;
import defpackage.swk;
import defpackage.u6l;
import defpackage.u8l;
import defpackage.ual;
import defpackage.uka;
import defpackage.v0l;
import defpackage.ve0;
import defpackage.vr6;
import defpackage.vwk;
import defpackage.w1l;
import defpackage.wsk;
import defpackage.xwk;
import defpackage.y6l;
import defpackage.z0l;
import defpackage.zrk;
import defpackage.zwk;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementDynamiteService extends ivk {
    public f4l f;
    public final ve0 g;

    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        this.f = null;
        this.g = new ve0(0);
    }

    @Override // defpackage.jvk
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        f();
        qwk qwkVar = this.f.F;
        f4l.j(qwkVar);
        qwkVar.a0(str, j);
    }

    @Override // defpackage.jvk
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        u8lVar.r0(str, str2, bundle);
    }

    @Override // defpackage.jvk
    public void clearMeasurementEnabled(long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        u8lVar.a0();
        n0l n0lVar = ((f4l) u8lVar.q).y;
        f4l.m(n0lVar);
        n0lVar.j0(new nz3(u8lVar, null, (byte) 12));
    }

    @Override // defpackage.jvk
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        f();
        qwk qwkVar = this.f.F;
        f4l.j(qwkVar);
        qwkVar.b0(str, j);
    }

    public final void f() {
        if (this.f != null) {
            return;
        }
        ds.r("Attempting to perform action before initialize.");
    }

    public final void g(String str, pvk pvkVar) {
        f();
        gcl gclVar = this.f.A;
        f4l.k(gclVar);
        gclVar.P0(str, pvkVar);
    }

    @Override // defpackage.jvk
    public void generateEventId(pvk pvkVar) throws RemoteException {
        f();
        gcl gclVar = this.f.A;
        f4l.k(gclVar);
        long jC1 = gclVar.c1();
        f();
        gcl gclVar2 = this.f.A;
        f4l.k(gclVar2);
        gclVar2.Q0(pvkVar, jC1);
    }

    @Override // defpackage.jvk
    public void getAppInstanceId(pvk pvkVar) throws RemoteException {
        f();
        n0l n0lVar = this.f.y;
        f4l.m(n0lVar);
        n0lVar.j0(new s3l(this, pvkVar, (byte) 0));
    }

    @Override // defpackage.jvk
    public void getCachedAppInstanceId(pvk pvkVar) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        g((String) u8lVar.y.get(), pvkVar);
    }

    @Override // defpackage.jvk
    public void getConditionalUserProperties(String str, String str2, pvk pvkVar) throws RemoteException {
        f();
        n0l n0lVar = this.f.y;
        f4l.m(n0lVar);
        n0lVar.j0(new n02(this, pvkVar, str, str2, (byte) 6));
    }

    @Override // defpackage.jvk
    public void getCurrentScreenClass(pvk pvkVar) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        i1l i1lVar = ((f4l) u8lVar.q).D;
        f4l.l(i1lVar);
        v0l v0lVar = i1lVar.u;
        g(v0lVar != null ? v0lVar.b : null, pvkVar);
    }

    @Override // defpackage.jvk
    public void getCurrentScreenName(pvk pvkVar) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        i1l i1lVar = ((f4l) u8lVar.q).D;
        f4l.l(i1lVar);
        v0l v0lVar = i1lVar.u;
        g(v0lVar != null ? v0lVar.a : null, pvkVar);
    }

    @Override // defpackage.jvk
    public void getGmpAppId(pvk pvkVar) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        g(u8lVar.s0(), pvkVar);
    }

    @Override // defpackage.jvk
    public void getMaxUserProperties(String str, pvk pvkVar) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        ual.m(str);
        zrk zrkVar = ((f4l) u8lVar.q).v;
        f();
        gcl gclVar = this.f.A;
        f4l.k(gclVar);
        gclVar.R0(pvkVar, 25);
    }

    @Override // defpackage.jvk
    public void getSessionId(pvk pvkVar) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        n0l n0lVar = ((f4l) u8lVar.q).y;
        f4l.m(n0lVar);
        n0lVar.j0(new zwk(u8lVar, pvkVar));
    }

    @Override // defpackage.jvk
    public void getTestFlag(pvk pvkVar, int i) throws RemoteException {
        f();
        if (i == 0) {
            gcl gclVar = this.f.A;
            f4l.k(gclVar);
            u8l u8lVar = this.f.E;
            f4l.l(u8lVar);
            AtomicReference atomicReference = new AtomicReference();
            n0l n0lVar = ((f4l) u8lVar.q).y;
            f4l.m(n0lVar);
            gclVar.P0((String) n0lVar.k0(atomicReference, 15000L, "String test flag value", new j7l(u8lVar, atomicReference, (byte) 1)), pvkVar);
            return;
        }
        if (i == 1) {
            gcl gclVar2 = this.f.A;
            f4l.k(gclVar2);
            u8l u8lVar2 = this.f.E;
            f4l.l(u8lVar2);
            AtomicReference atomicReference2 = new AtomicReference();
            n0l n0lVar2 = ((f4l) u8lVar2.q).y;
            f4l.m(n0lVar2);
            gclVar2.Q0(pvkVar, ((Long) n0lVar2.k0(atomicReference2, 15000L, "long test flag value", new j7l(u8lVar2, atomicReference2, (byte) 2))).longValue());
            return;
        }
        if (i == 2) {
            gcl gclVar3 = this.f.A;
            f4l.k(gclVar3);
            u8l u8lVar3 = this.f.E;
            f4l.l(u8lVar3);
            AtomicReference atomicReference3 = new AtomicReference();
            n0l n0lVar3 = ((f4l) u8lVar3.q).y;
            f4l.m(n0lVar3);
            double dDoubleValue = ((Double) n0lVar3.k0(atomicReference3, 15000L, "double test flag value", new j7l(u8lVar3, atomicReference3, (byte) 4))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                pvkVar.y(bundle);
                return;
            } catch (RemoteException e) {
                k2l k2lVar = ((f4l) gclVar3.q).x;
                f4l.m(k2lVar);
                k2lVar.A.b("Error returning double value to wrapper", e);
                return;
            }
        }
        if (i == 3) {
            gcl gclVar4 = this.f.A;
            f4l.k(gclVar4);
            u8l u8lVar4 = this.f.E;
            f4l.l(u8lVar4);
            AtomicReference atomicReference4 = new AtomicReference();
            n0l n0lVar4 = ((f4l) u8lVar4.q).y;
            f4l.m(n0lVar4);
            gclVar4.R0(pvkVar, ((Integer) n0lVar4.k0(atomicReference4, 15000L, "int test flag value", new j7l(u8lVar4, atomicReference4, (byte) 3))).intValue());
            return;
        }
        if (i != 4) {
            return;
        }
        gcl gclVar5 = this.f.A;
        f4l.k(gclVar5);
        u8l u8lVar5 = this.f.E;
        f4l.l(u8lVar5);
        AtomicReference atomicReference5 = new AtomicReference();
        n0l n0lVar5 = ((f4l) u8lVar5.q).y;
        f4l.m(n0lVar5);
        gclVar5.T0(pvkVar, ((Boolean) n0lVar5.k0(atomicReference5, 15000L, "boolean test flag value", new j7l(u8lVar5, atomicReference5, (byte) 0))).booleanValue());
    }

    @Override // defpackage.jvk
    public void getUserProperties(String str, String str2, boolean z, pvk pvkVar) throws RemoteException {
        f();
        n0l n0lVar = this.f.y;
        f4l.m(n0lVar);
        n0lVar.j0(new y6l(this, pvkVar, str, str2, z));
    }

    @Override // defpackage.jvk
    public void initForTests(Map map) throws RemoteException {
        f();
    }

    @Override // defpackage.jvk
    @Deprecated
    public void initialize(vr6 vr6Var, vwk vwkVar, long j) throws RemoteException {
        f4l f4lVar = this.f;
        if (f4lVar != null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.A.a("Attempting to initialize multiple times");
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Context context = (Context) uka.g(vr6Var);
        ual.p(context);
        f4l f4lVarA = f4l.a(context, vwkVar, Long.valueOf(j), null);
        this.f = f4lVarA;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        n0l n0lVar = f4lVarA.y;
        f4l.m(n0lVar);
        n0lVar.j0(new w1l(this, f4lVarA, jElapsedRealtime2));
    }

    @Override // defpackage.jvk
    public void initializeWithElapsedTime(vr6 vr6Var, vwk vwkVar, long j, long j2) {
        f4l f4lVar = this.f;
        if (f4lVar != null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.A.a("Attempting to initialize multiple times");
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Context context = (Context) uka.g(vr6Var);
        ual.p(context);
        f4l f4lVarA = f4l.a(context, vwkVar, Long.valueOf(j), Long.valueOf(j2));
        this.f = f4lVarA;
        if (f4lVarA.v.j0(null, z0l.l1) && f4lVarA.v.j0(null, z0l.S0)) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            n0l n0lVar = f4lVarA.y;
            f4l.m(n0lVar);
            n0lVar.j0(new w1l(f4lVarA, jElapsedRealtime2));
        }
    }

    @Override // defpackage.jvk
    public void isDataCollectionEnabled(pvk pvkVar) throws RemoteException {
        f();
        n0l n0lVar = this.f.y;
        f4l.m(n0lVar);
        n0lVar.j0(new s3l(this, pvkVar, (byte) 1));
    }

    @Override // defpackage.jvk
    @Deprecated
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        f();
        f4l f4lVar = this.f;
        try {
            if (f4lVar.v.j0(null, z0l.h1)) {
                n0l n0lVar = f4lVar.y;
                f4l.m(n0lVar);
                n0lVar.j0(new m70(f4lVar, (byte) 24));
            }
        } catch (IllegalStateException e) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.A.b("Failed to record legacy logEvent diagnostic", e);
        }
        u8l u8lVar = f4lVar.E;
        f4l.l(u8lVar);
        u8lVar.i0(str, str2, bundle, z, z2, j, 0L);
    }

    @Override // defpackage.jvk
    public void logEventAndBundle(String str, String str2, Bundle bundle, pvk pvkVar, long j) throws RemoteException {
        f();
        ual.m(str2);
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", "auto");
        itk itkVar = new itk(str2, new wsk(bundle2), "auto", j, 0L);
        n0l n0lVar = this.f.y;
        f4l.m(n0lVar);
        n0lVar.j0(new n02(this, pvkVar, itkVar, str, (byte) 2));
    }

    @Override // defpackage.jvk
    public void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        u8lVar.i0(str, str2, bundle, z, z2, j, j2);
    }

    @Override // defpackage.jvk
    public void logHealthData(int i, String str, vr6 vr6Var, vr6 vr6Var2, vr6 vr6Var3) throws RemoteException {
        f();
        Object objG = vr6Var == null ? null : uka.g(vr6Var);
        Object objG2 = vr6Var2 == null ? null : uka.g(vr6Var2);
        Object objG3 = vr6Var3 != null ? uka.g(vr6Var3) : null;
        k2l k2lVar = this.f.x;
        f4l.m(k2lVar);
        k2lVar.e0(i, true, false, str, objG, objG2, objG3);
    }

    @Override // defpackage.jvk
    public void onActivityCreated(vr6 vr6Var, Bundle bundle, long j) throws RemoteException {
        f();
        Activity activity = (Activity) uka.g(vr6Var);
        ual.p(activity);
        onActivityCreatedByScionActivityInfo(xwk.d(activity), bundle, j);
    }

    @Override // defpackage.jvk
    public void onActivityCreatedByScionActivityInfo(xwk xwkVar, Bundle bundle, long j) {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        eb2 eb2Var = u8lVar.u;
        if (eb2Var != null) {
            u8l u8lVar2 = this.f.E;
            f4l.l(u8lVar2);
            u8lVar2.C0();
            eb2Var.c(xwkVar, bundle);
        }
    }

    @Override // defpackage.jvk
    public void onActivityDestroyed(vr6 vr6Var, long j) throws RemoteException {
        f();
        Activity activity = (Activity) uka.g(vr6Var);
        ual.p(activity);
        onActivityDestroyedByScionActivityInfo(xwk.d(activity), j);
    }

    @Override // defpackage.jvk
    public void onActivityDestroyedByScionActivityInfo(xwk xwkVar, long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        eb2 eb2Var = u8lVar.u;
        if (eb2Var != null) {
            u8l u8lVar2 = this.f.E;
            f4l.l(u8lVar2);
            u8lVar2.C0();
            eb2Var.d(xwkVar);
        }
    }

    @Override // defpackage.jvk
    public void onActivityPaused(vr6 vr6Var, long j) throws RemoteException {
        f();
        Activity activity = (Activity) uka.g(vr6Var);
        ual.p(activity);
        onActivityPausedByScionActivityInfo(xwk.d(activity), j);
    }

    @Override // defpackage.jvk
    public void onActivityPausedByScionActivityInfo(xwk xwkVar, long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        eb2 eb2Var = u8lVar.u;
        if (eb2Var != null) {
            u8l u8lVar2 = this.f.E;
            f4l.l(u8lVar2);
            u8lVar2.C0();
            eb2Var.e(xwkVar);
        }
    }

    @Override // defpackage.jvk
    public void onActivityResumed(vr6 vr6Var, long j) throws RemoteException {
        f();
        Activity activity = (Activity) uka.g(vr6Var);
        ual.p(activity);
        onActivityResumedByScionActivityInfo(xwk.d(activity), j);
    }

    @Override // defpackage.jvk
    public void onActivityResumedByScionActivityInfo(xwk xwkVar, long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        eb2 eb2Var = u8lVar.u;
        if (eb2Var != null) {
            u8l u8lVar2 = this.f.E;
            f4l.l(u8lVar2);
            u8lVar2.C0();
            eb2Var.f(xwkVar);
        }
    }

    @Override // defpackage.jvk
    public void onActivitySaveInstanceState(vr6 vr6Var, pvk pvkVar, long j) throws RemoteException {
        f();
        Activity activity = (Activity) uka.g(vr6Var);
        ual.p(activity);
        onActivitySaveInstanceStateByScionActivityInfo(xwk.d(activity), pvkVar, j);
    }

    @Override // defpackage.jvk
    public void onActivitySaveInstanceStateByScionActivityInfo(xwk xwkVar, pvk pvkVar, long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        eb2 eb2Var = u8lVar.u;
        Bundle bundle = new Bundle();
        if (eb2Var != null) {
            u8l u8lVar2 = this.f.E;
            f4l.l(u8lVar2);
            u8lVar2.C0();
            eb2Var.g(xwkVar, bundle);
        }
        try {
            pvkVar.y(bundle);
        } catch (RemoteException e) {
            k2l k2lVar = this.f.x;
            f4l.m(k2lVar);
            k2lVar.A.b("Error returning bundle value to wrapper", e);
        }
    }

    @Override // defpackage.jvk
    public void onActivityStarted(vr6 vr6Var, long j) throws RemoteException {
        f();
        Activity activity = (Activity) uka.g(vr6Var);
        ual.p(activity);
        onActivityStartedByScionActivityInfo(xwk.d(activity), j);
    }

    @Override // defpackage.jvk
    public void onActivityStartedByScionActivityInfo(xwk xwkVar, long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        if (u8lVar.u != null) {
            u8l u8lVar2 = this.f.E;
            f4l.l(u8lVar2);
            u8lVar2.C0();
        }
    }

    @Override // defpackage.jvk
    public void onActivityStopped(vr6 vr6Var, long j) throws RemoteException {
        f();
        Activity activity = (Activity) uka.g(vr6Var);
        ual.p(activity);
        onActivityStoppedByScionActivityInfo(xwk.d(activity), j);
    }

    @Override // defpackage.jvk
    public void onActivityStoppedByScionActivityInfo(xwk xwkVar, long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        if (u8lVar.u != null) {
            u8l u8lVar2 = this.f.E;
            f4l.l(u8lVar2);
            u8lVar2.C0();
        }
    }

    @Override // defpackage.jvk
    public void performAction(Bundle bundle, pvk pvkVar, long j) throws RemoteException {
        f();
        pvkVar.y(null);
    }

    @Override // defpackage.jvk
    public void registerOnMeasurementEventListener(ewk ewkVar) throws RemoteException {
        Object delVar;
        f();
        ve0 ve0Var = this.g;
        synchronized (ve0Var) {
            delVar = (h6l) ve0Var.get(Integer.valueOf(ewkVar.d()));
            if (delVar == null) {
                delVar = new del(this, ewkVar);
                ve0Var.put(Integer.valueOf(ewkVar.d()), delVar);
            }
        }
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        u8lVar.a0();
        if (u8lVar.w.add(delVar)) {
            return;
        }
        k2l k2lVar = ((f4l) u8lVar.q).x;
        f4l.m(k2lVar);
        k2lVar.A.a("OnEventListener already registered");
    }

    @Override // defpackage.jvk
    @Deprecated
    public void resetAnalyticsData(long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        u8lVar.y.set(null);
        n0l n0lVar = ((f4l) u8lVar.q).y;
        f4l.m(n0lVar);
        n0lVar.j0(new u6l(u8lVar, j, (byte) 1));
    }

    @Override // defpackage.jvk
    public void resetAnalyticsDataWithElapsedTime(long j, long j2) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        u8lVar.y.set(null);
        n0l n0lVar = ((f4l) u8lVar.q).y;
        f4l.m(n0lVar);
        n0lVar.j0(new u6l(u8lVar, j, (byte) 1));
    }

    @Override // defpackage.jvk
    public void retrieveAndUploadBatches(bwk bwkVar) {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        u8lVar.g0(new zwk(this, bwkVar, (byte) 29));
    }

    @Override // defpackage.jvk
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        f();
        f4l f4lVar = this.f;
        if (bundle == null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.a("Conditional user property must not be null");
        } else {
            u8l u8lVar = f4lVar.E;
            f4l.l(u8lVar);
            u8lVar.q0(bundle, j);
        }
    }

    @Override // defpackage.jvk
    public void setConsent(Bundle bundle, long j) throws RemoteException {
    }

    @Override // defpackage.jvk
    public void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        f4l f4lVar = (f4l) u8lVar.q;
        if (f4lVar.v.j0(null, z0l.j1)) {
            lzk lzkVar = lzk.c;
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                if (!lzk.d.contains(it.next())) {
                    n0l n0lVar = f4lVar.y;
                    f4l.m(n0lVar);
                    n0lVar.j0(new s6l(u8lVar, (byte) 4));
                    break;
                }
            }
        }
        u8lVar.D0(bundle, -20, j);
    }

    @Override // defpackage.jvk
    public void setCurrentScreen(vr6 vr6Var, String str, String str2, long j) throws RemoteException {
        f();
        Activity activity = (Activity) uka.g(vr6Var);
        ual.p(activity);
        setCurrentScreenByScionActivityInfo(xwk.d(activity), str, str2, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008e, code lost:
    
        if (r4 > 500) goto L31;
     */
    @Override // defpackage.jvk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreenByScionActivityInfo(defpackage.xwk r13, java.lang.String r14, java.lang.String r15, long r16) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(xwk, java.lang.String, java.lang.String, long):void");
    }

    @Override // defpackage.jvk
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        u8lVar.a0();
        n0l n0lVar = ((f4l) u8lVar.q).y;
        f4l.m(n0lVar);
        n0lVar.j0(new p6l(u8lVar, z));
    }

    @Override // defpackage.jvk
    public void setDefaultEventParameters(Bundle bundle) {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        n0l n0lVar = ((f4l) u8lVar.q).y;
        f4l.m(n0lVar);
        n0lVar.j0(new m7l(u8lVar, bundle2, (byte) 2));
    }

    @Override // defpackage.jvk
    public void setEventInterceptor(ewk ewkVar) throws RemoteException {
        f();
        iik iikVar = new iik(this, ewkVar);
        n0l n0lVar = this.f.y;
        f4l.m(n0lVar);
        boolean zG0 = n0lVar.g0();
        f4l f4lVar = this.f;
        if (!zG0) {
            n0l n0lVar2 = f4lVar.y;
            f4l.m(n0lVar2);
            n0lVar2.j0(new zwk(this, iikVar, false, (byte) 22));
            return;
        }
        u8l u8lVar = f4lVar.E;
        f4l.l(u8lVar);
        u8lVar.P();
        u8lVar.a0();
        iik iikVar2 = u8lVar.v;
        if (iikVar != iikVar2) {
            ual.r("EventInterceptor already set.", iikVar2 == null);
        }
        u8lVar.v = iikVar;
    }

    @Override // defpackage.jvk
    public void setInstanceIdProvider(swk swkVar) throws RemoteException {
        f();
    }

    @Override // defpackage.jvk
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        Boolean boolValueOf = Boolean.valueOf(z);
        u8lVar.a0();
        n0l n0lVar = ((f4l) u8lVar.q).y;
        f4l.m(n0lVar);
        n0lVar.j0(new nz3(u8lVar, boolValueOf, (byte) 12));
    }

    @Override // defpackage.jvk
    public void setMinimumSessionDuration(long j) throws RemoteException {
        f();
    }

    @Override // defpackage.jvk
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        n0l n0lVar = ((f4l) u8lVar.q).y;
        f4l.m(n0lVar);
        n0lVar.j0(new u6l(u8lVar, j, (byte) 0));
    }

    @Override // defpackage.jvk
    public void setSgtmDebugInfo(Intent intent) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        if (intent != null) {
            Uri data = intent.getData();
            f4l f4lVar = (f4l) u8lVar.q;
            if (data == null) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.D.a("Activity intent has no data. Preview Mode was not enabled.");
                return;
            }
            zrk zrkVar = f4lVar.v;
            k2l k2lVar2 = f4lVar.x;
            if (zrkVar.j0(null, z0l.G0)) {
                data = Uri.parse(data.toString());
            }
            String queryParameter = data.getQueryParameter("sgtm_debug_enable");
            if (queryParameter == null || !queryParameter.equals("1")) {
                f4l.m(k2lVar2);
                k2lVar2.D.a("[sgtm] Preview Mode was not enabled.");
                zrkVar.u = null;
            } else {
                String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
                if (TextUtils.isEmpty(queryParameter2)) {
                    return;
                }
                f4l.m(k2lVar2);
                k2lVar2.D.b("[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
                zrkVar.u = queryParameter2;
            }
        }
    }

    @Override // defpackage.jvk
    public void setUserId(String str, long j) throws RemoteException {
        f();
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        f4l f4lVar = (f4l) u8lVar.q;
        if (str == null || !TextUtils.isEmpty(str)) {
            n0l n0lVar = f4lVar.y;
            f4l.m(n0lVar);
            n0lVar.j0(new zwk(u8lVar, str, (byte) 23));
            u8lVar.n0(null, "_id", str, true, j);
            return;
        }
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.A.a("User ID must be non-empty or null");
        if (f4lVar.v.j0(null, z0l.i1)) {
            n0l n0lVar2 = f4lVar.y;
            f4l.m(n0lVar2);
            n0lVar2.j0(new s6l(u8lVar, (byte) 1));
        }
    }

    @Override // defpackage.jvk
    public void setUserProperty(String str, String str2, vr6 vr6Var, boolean z, long j) throws RemoteException {
        f();
        Object objG = uka.g(vr6Var);
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        u8lVar.n0(str, str2, objG, z, j);
    }

    @Override // defpackage.jvk
    public void unregisterOnMeasurementEventListener(ewk ewkVar) throws RemoteException {
        Object delVar;
        f();
        ve0 ve0Var = this.g;
        synchronized (ve0Var) {
            delVar = (h6l) ve0Var.remove(Integer.valueOf(ewkVar.d()));
        }
        if (delVar == null) {
            delVar = new del(this, ewkVar);
        }
        u8l u8lVar = this.f.E;
        f4l.l(u8lVar);
        u8lVar.a0();
        if (u8lVar.w.remove(delVar)) {
            return;
        }
        k2l k2lVar = ((f4l) u8lVar.q).x;
        f4l.m(k2lVar);
        k2lVar.A.a("OnEventListener had not been registered");
    }
}
