package defpackage;

import android.app.Application;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.ComponentName;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zwk implements Runnable {
    public final /* synthetic */ byte q;
    public final Object t;
    public final Object u;

    public zwk(u8l u8lVar, pvk pvkVar) {
        this.q = (byte) 19;
        this.t = pvkVar;
        Objects.requireNonNull(u8lVar);
        this.u = u8lVar;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x04da A[Catch: all -> 0x04e7, TryCatch #1 {, blocks: (B:172:0x04bd, B:174:0x04c1, B:176:0x04c5, B:181:0x04d2, B:183:0x04da, B:184:0x04e3), top: B:290:0x04bd }] */
    /* JADX WARN: Code duplicated, block: B:294:0x026b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x025a  */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thD;
        sj9 sj9Var;
        boolean z;
        boolean z2;
        Long lValueOf;
        boolean z3 = false;
        byte b = 1;
        switch (this.q) {
            case 0:
                x7 x7Var = (x7) this.u;
                gxk gxkVar = (gxk) this.t;
                if ((gxkVar instanceof awk) && (thD = ((awk) gxkVar).d()) != null) {
                    x7Var.a(thD);
                    return;
                }
                try {
                    if (!gxkVar.isDone()) {
                        throw new IllegalStateException(qqh.C("Future was expected to be done: %s", gxkVar));
                    }
                    while (true) {
                        try {
                            Object obj = gxkVar.get();
                            if (z3) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int iIntValue = num.intValue();
                            uwk uwkVar = (uwk) x7Var.d;
                            if (iIntValue <= 0) {
                                ((Runnable) x7Var.c).run();
                                return;
                            }
                            byte b2 = x7Var.a;
                            ih1 ih1VarA = dxk.a(num.intValue(), "Billing override value was set by a license tester.");
                            uwkVar.R(93, b2, ih1VarA);
                            ((r63) x7Var.b).accept(ih1VarA);
                            return;
                        } catch (InterruptedException unused) {
                            z3 = true;
                        } catch (Throwable th) {
                            if (z3) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    x7Var.a(e.getCause());
                    return;
                } catch (Throwable th2) {
                    x7Var.a(th2);
                    return;
                }
                break;
            case 1:
                de deVar = (de) this.t;
                ge geVar = (ge) this.u;
                uj9 uj9Var = geVar.u;
                if (uj9Var != null && (sj9Var = uj9Var.e) != null) {
                    sj9Var.g(uj9Var);
                }
                View view = (View) geVar.z;
                if (view != null && view.getWindowToken() != null) {
                    if (deVar.b()) {
                        geVar.K = deVar;
                    } else if (deVar.e != null) {
                        deVar.d(0, 0, false, false);
                        geVar.K = deVar;
                    }
                }
                geVar.M = null;
                return;
            case 2:
                ((ig) this.t).q = this.u;
                return;
            case 3:
                ((Application) this.t).unregisterActivityLifecycleCallbacks((ig) this.u);
                return;
            case 4:
                Object obj2 = this.u;
                Object obj3 = this.t;
                try {
                    Method method = jg.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        jg.e.invoke(obj3, obj2, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e2) {
                    if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                        throw e2;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th3);
                    return;
                }
            case 5:
                z8a z8aVar = (z8a) this.t;
                Typeface typeface = (Typeface) this.u;
                u80 u80Var = (u80) z8aVar.t;
                if (u80Var != null) {
                    u80Var.m(typeface);
                    return;
                }
                return;
            case 6:
                oj0 oj0Var = (oj0) this.u;
                Object obj4 = this.t;
                boolean z4 = oj0Var.u.get();
                kjk kjkVar = oj0Var.w;
                if (z4) {
                    if (kjkVar.h == oj0Var) {
                        SystemClock.uptimeMillis();
                        kjkVar.h = null;
                        kjkVar.a();
                    }
                } else if (kjkVar.g != oj0Var) {
                    if (kjkVar.h == oj0Var) {
                        SystemClock.uptimeMillis();
                        kjkVar.h = null;
                        kjkVar.a();
                    }
                } else if (!kjkVar.c) {
                    SystemClock.uptimeMillis();
                    kjkVar.g = null;
                    k88 k88Var = kjkVar.a;
                    if (k88Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            k88Var.i(obj4);
                        } else {
                            k88Var.g(obj4);
                        }
                    }
                }
                oj0Var.t = 3;
                return;
            case 7:
                ((sn5) this.t).accept(this.u);
                return;
            case 8:
                ((fy1) this.u).G((j05) this.t);
                return;
            case 9:
                u78 u78Var = (u78) this.t;
                vmb vmbVar = (vmb) this.u;
                fjk fjkVar = u78Var.b;
                if (fjkVar != null) {
                    try {
                        byte[] bArr = (byte[]) vmbVar.t;
                        aok aokVar = aok.a;
                        int i = knk.a;
                        ydl ydlVarU = ydl.u(bArr, aok.b);
                        boolean z5 = false;
                        for (pdl pdlVar : ((hel) fjkVar.t).f) {
                            List listT = ydlVarU.t();
                            pdlVar.getClass();
                            n14 n14Var = xdl.h;
                            n14Var.getClass();
                            if (listT == null || listT.isEmpty()) {
                                z = false;
                            } else {
                                Iterator it = listT.iterator();
                                z = false;
                                while (it.hasNext()) {
                                    mdl mdlVar = (mdl) n14Var.a.get((String) it.next());
                                    if (mdlVar != null) {
                                        xdl xdlVar = mdlVar.a;
                                        if (xdlVar.d) {
                                            vx vxVar = xdlVar.a;
                                            if (vxVar != null && (vxVar.a || ((oel) vxVar.e).b == 3 || xdlVar.g.A())) {
                                                synchronized (xdlVar) {
                                                    vx vxVar2 = xdlVar.a;
                                                    if (vxVar2 != null) {
                                                        if (vxVar2.a) {
                                                            xdlVar.a = null;
                                                            xdlVar.f.a.incrementAndGet();
                                                        } else if ((((oel) vxVar2.e).b == 3) || xdlVar.g.A()) {
                                                            xdlVar.a = null;
                                                            xdlVar.f.a.incrementAndGet();
                                                        }
                                                    }
                                                }
                                            }
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                        z |= z2;
                                    }
                                }
                            }
                            if (z && !z5) {
                                ((lel) fjkVar.q).a();
                                z5 = true;
                            }
                        }
                        return;
                    } catch (vok unused2) {
                        fjkVar.getClass();
                        return;
                    }
                }
                return;
            case 10:
                jik jikVar = (jik) this.u;
                vik vikVar = (vik) this.t;
                x43 x43Var = vikVar.t;
                if (x43Var.t == 0) {
                    djk djkVar = vikVar.u;
                    ual.p(djkVar);
                    x43 x43Var2 = djkVar.u;
                    if (x43Var2.t != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(x43Var2)), new Exception());
                        jikVar.m.b(x43Var2);
                        jikVar.l.p();
                        return;
                    }
                    m2b m2bVar = jikVar.m;
                    IBinder iBinder = djkVar.t;
                    gr6 gr6VarF = iBinder == null ? null : u5.f(iBinder);
                    Set set = jikVar.j;
                    m2bVar.getClass();
                    if (gr6VarF == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        m2bVar.b(new x43(4, null, null));
                    } else {
                        m2bVar.v = gr6VarF;
                        m2bVar.w = set;
                        if (m2bVar.q) {
                            ((f50) m2bVar.t).m(gr6VarF, set);
                        }
                    }
                } else {
                    jikVar.m.b(x43Var);
                }
                jikVar.l.p();
                return;
            case 11:
                xg1 xg1Var = (xg1) this.t;
                wkc wkcVar = (wkc) this.u;
                ih1 ih1Var = dxk.k;
                xg1Var.u(24, 9, ih1Var);
                buk bukVar = quk.t;
                wkcVar.b(ih1Var, avk.w);
                return;
            case 12:
                xg1 xg1Var2 = (xg1) this.t;
                ih1 ih1Var2 = (ih1) this.u;
                ki1 ki1Var = xg1Var2.f.b;
                ngl nglVar = xg1Var2.f;
                if (ki1Var != null) {
                    nglVar.b.y(ih1Var2, null);
                    return;
                } else {
                    nuk.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                xg1 xg1Var3 = (xg1) this.t;
                cc ccVar = (cc) this.u;
                ih1 ih1Var3 = dxk.k;
                xg1Var3.u(24, 3, ih1Var3);
                ccVar.j(ih1Var3);
                return;
            case 14:
                xg1 xg1Var4 = (xg1) this.t;
                x23 x23Var = (x23) this.u;
                ih1 ih1Var4 = dxk.k;
                xg1Var4.u(24, 13, ih1Var4);
                x23Var.d(ih1Var4, null);
                return;
            case 15:
                Future future = (Future) this.t;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                Runnable runnable = (Runnable) this.u;
                future.cancel(true);
                nuk.h("BillingClient", "Async task is taking too long, cancel it!");
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 16:
                xg1 xg1Var5 = (xg1) this.t;
                tlc tlcVar = (tlc) this.u;
                ih1 ih1Var5 = dxk.k;
                xg1Var5.u(24, 7, ih1Var5);
                buk bukVar2 = quk.t;
                avk avkVar = avk.w;
                tlcVar.a(ih1Var5, new slc(avkVar, avkVar));
                return;
            case 17:
                h37 h37Var = (h37) this.u;
                f4l f4lVar = ((l3l) h37Var.u).q;
                n0l n0lVar = f4lVar.y;
                f4l.m(n0lVar);
                n0lVar.P();
                Bundle bundle = new Bundle();
                bundle.putString("package_name", (String) h37Var.t);
                try {
                    utk utkVar = (utk) ((ytk) this.t);
                    Parcel parcelG = utkVar.g();
                    stk.b(parcelG, bundle);
                    Parcel parcelF = utkVar.f(parcelG, 1);
                    Bundle bundle2 = (Bundle) stk.a(parcelF, Bundle.CREATOR);
                    parcelF.recycle();
                    if (bundle2 == null) {
                        k2l k2lVar = f4lVar.x;
                        f4l.m(k2lVar);
                        k2lVar.x.a("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e3) {
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.b("Exception occurred while retrieving the Install Referrer", e3.getMessage());
                }
                n0l n0lVar2 = f4lVar.y;
                f4l.m(n0lVar2);
                n0lVar2.P();
                throw new IllegalStateException("Unexpected call on client side");
            case 18:
                sbl sblVar = ((w5l) this.u).f;
                sblVar.X();
                dpk dpkVar = (dpk) this.t;
                if (dpkVar.u.d() == null) {
                    sblVar.getClass();
                    String str = dpkVar.q;
                    ual.p(str);
                    vel velVarR = sblVar.R(str);
                    if (velVarR != null) {
                        sblVar.c0(dpkVar, velVarR);
                        return;
                    }
                    return;
                }
                sblVar.getClass();
                String str2 = dpkVar.q;
                ual.p(str2);
                vel velVarR2 = sblVar.R(str2);
                if (velVarR2 != null) {
                    sblVar.b0(dpkVar, velVarR2);
                    return;
                }
                return;
            case 19:
                pvk pvkVar = (pvk) this.t;
                u8l u8lVar = (u8l) this.u;
                o1l o1lVar = ((f4l) u8lVar.q).z;
                f4l.l(o1lVar);
                f4l f4lVar2 = (f4l) o1lVar.q;
                h3l h3lVar = f4lVar2.w;
                h3l h3lVar2 = f4lVar2.w;
                f4l.k(h3lVar);
                if (h3lVar.g0().i(kzk.u)) {
                    f4l.k(h3lVar2);
                    f4lVar2.C.getClass();
                    if (!h3lVar2.i0(System.currentTimeMillis())) {
                        f4l.k(h3lVar2);
                        if (h3lVar2.H.a() != 0) {
                            f4l.k(h3lVar2);
                            lValueOf = Long.valueOf(h3lVar2.H.a());
                        }
                    }
                    if (lValueOf == null) {
                        gcl gclVar = ((f4l) u8lVar.q).A;
                        f4l.k(gclVar);
                        gclVar.Q0(pvkVar, lValueOf.longValue());
                        return;
                    } else {
                        try {
                            pvkVar.y(null);
                            return;
                        } catch (RemoteException e4) {
                            k2l k2lVar3 = ((f4l) u8lVar.q).x;
                            f4l.m(k2lVar3);
                            k2lVar3.x.b("getSessionId failed with exception", e4);
                            return;
                        }
                    }
                }
                k2l k2lVar4 = f4lVar2.x;
                f4l.m(k2lVar4);
                k2lVar4.C.a("Analytics storage consent denied; will not get session id");
                lValueOf = null;
                if (lValueOf == null) {
                    pvkVar.y(null);
                    return;
                }
                gcl gclVar2 = ((f4l) u8lVar.q).A;
                f4l.k(gclVar2);
                gclVar2.Q0(pvkVar, lValueOf.longValue());
                return;
            case 20:
                f4l f4lVar3 = (f4l) ((u8l) this.u).q;
                h3l h3lVar3 = f4lVar3.w;
                k2l k2lVar5 = f4lVar3.x;
                f4l.k(h3lVar3);
                h3lVar3.P();
                h3lVar3.P();
                hzk hzkVarB = hzk.b(h3lVar3.e0().getString("dma_consent_settings", null));
                hzk hzkVar = (hzk) this.t;
                int i2 = hzkVar.a;
                if (!lzk.l(i2, hzkVarB.a)) {
                    f4l.m(k2lVar5);
                    k2lVar5.D.b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i2));
                    return;
                }
                SharedPreferences.Editor editorEdit = h3lVar3.e0().edit();
                editorEdit.putString("dma_consent_settings", hzkVar.b);
                editorEdit.apply();
                f4l.m(k2lVar5);
                k2lVar5.F.b("Setting DMA consent(FE)", hzkVar);
                if (f4lVar3.o().k0()) {
                    eal ealVarO = f4lVar3.o();
                    ealVarO.P();
                    ealVarO.a0();
                    ealVarO.o0(new z9l(ealVarO, b));
                    return;
                }
                eal ealVarO2 = f4lVar3.o();
                ealVarO2.P();
                ealVarO2.a0();
                if (ealVarO2.i0()) {
                    ealVarO2.o0(new k9l(ealVarO2, ealVarO2.q0(false)));
                    return;
                }
                return;
            case 21:
                u8l u8lVar2 = (u8l) this.t;
                Runnable runnable2 = (Runnable) this.u;
                AtomicBoolean atomicBoolean = u8lVar2.K;
                try {
                    u8lVar2.u0(runnable2);
                    return;
                } finally {
                    atomicBoolean.set(false);
                }
            case 22:
                u8l u8lVar3 = ((AppMeasurementDynamiteService) this.u).f.E;
                f4l.l(u8lVar3);
                iik iikVar = (iik) this.t;
                u8lVar3.P();
                u8lVar3.a0();
                iik iikVar2 = u8lVar3.v;
                if (iikVar != iikVar2) {
                    ual.r("EventInterceptor already set.", iikVar2 == null);
                }
                u8lVar3.v = iikVar;
                return;
            case 23:
                f4l f4lVar4 = (f4l) ((u8l) this.t).q;
                p1l p1lVarQ = f4lVar4.q();
                String str3 = (String) this.u;
                String str4 = p1lVarQ.J;
                if (str4 != null && !str4.equals(str3)) {
                    z3 = true;
                }
                p1lVarQ.J = str3;
                if (z3) {
                    f4lVar4.q().e0();
                    return;
                }
                return;
            case 24:
                aal aalVar = (aal) this.u;
                synchronized (aalVar) {
                    aalVar.q = false;
                    eal ealVar = aalVar.u;
                    if (!ealVar.r0()) {
                        k2l k2lVar6 = ((f4l) ealVar.q).x;
                        f4l.m(k2lVar6);
                        k2lVar6.F.a("Connected to service");
                        f1l f1lVar = (f1l) this.t;
                        ealVar.P();
                        ealVar.v = f1lVar;
                        ealVar.n0();
                        ealVar.p0();
                    }
                    break;
                }
                return;
            case 25:
                ((aal) this.u).u.l0((ComponentName) this.t);
                return;
            case 26:
                eal ealVar2 = ((aal) this.u).u;
                ealVar2.v = null;
                if (((x43) this.t).t != 7777) {
                    ealVar2.p0();
                    return;
                }
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = ealVar2.y;
                if (scheduledExecutorServiceNewScheduledThreadPool == null) {
                    scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
                    ealVar2.y = scheduledExecutorServiceNewScheduledThreadPool;
                }
                scheduledExecutorServiceNewScheduledThreadPool.schedule(new m70((Object) this, (byte) 22), ((Long) z0l.j0.a(null)).longValue(), TimeUnit.MILLISECONDS);
                return;
            case 27:
                sbl sblVar2 = (sbl) this.t;
                sblVar2.X();
                Runnable runnable3 = (Runnable) this.u;
                sblVar2.g().P();
                ArrayList arrayList = sblVar2.J;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    sblVar2.J = arrayList;
                }
                arrayList.add(runnable3);
                sblVar2.r();
                return;
            case 28:
                z8a z8aVar2 = (z8a) this.t;
                JobParameters jobParameters = (JobParameters) this.u;
                int jobId = jobParameters.getJobId();
                StringBuilder sb = new StringBuilder(String.valueOf(jobId).length() + 76);
                sb.append("[sgtm] AppMeasurementJobService processed last Scion upload request. jobId: ");
                sb.append(jobId);
                Log.v("FA", sb.toString());
                ((qal) ((Service) z8aVar2.t)).c(jobParameters);
                return;
            default:
                try {
                    ((bwk) this.u).b();
                    return;
                } catch (RemoteException e5) {
                    f4l f4lVar5 = ((AppMeasurementDynamiteService) this.t).f;
                    ual.p(f4lVar5);
                    k2l k2lVar7 = f4lVar5.x;
                    f4l.m(k2lVar7);
                    k2lVar7.A.b("Failed to call IDynamiteUploadBatchesCallback", e5);
                    return;
                }
        }
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                w1 w1Var = new w1(zwk.class.getSimpleName(), (byte) 29);
                x7 x7Var = (x7) this.u;
                fjk fjkVar = new fjk();
                ((fjk) w1Var.v).t = fjkVar;
                w1Var.v = fjkVar;
                fjkVar.q = x7Var;
                return w1Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ zwk(Object obj, Object obj2, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
    }

    public zwk(h37 h37Var, ytk ytkVar, h37 h37Var2) {
        this.q = (byte) 17;
        this.t = ytkVar;
        this.u = h37Var;
    }

    public zwk(z8a z8aVar, sbl sblVar, Runnable runnable) {
        this.q = (byte) 27;
        this.t = sblVar;
        this.u = runnable;
    }

    public /* synthetic */ zwk(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
