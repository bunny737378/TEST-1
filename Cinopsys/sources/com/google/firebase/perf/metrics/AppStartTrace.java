package com.google.firebase.perf.metrics;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.SessionManager;
import defpackage.arh;
import defpackage.bjb;
import defpackage.cs7;
import defpackage.ef5;
import defpackage.f33;
import defpackage.hi2;
import defpackage.hr0;
import defpackage.ms7;
import defpackage.msb;
import defpackage.nd5;
import defpackage.pv;
import defpackage.q33;
import defpackage.qbh;
import defpackage.qhi;
import defpackage.roa;
import defpackage.rra;
import defpackage.sbb;
import defpackage.xb0;
import defpackage.xqh;
import defpackage.yob;
import defpackage.yt;
import defpackage.zb0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks, ms7 {
    public static final qbh P = new qbh();
    public static final int Q = 60000000;
    public static volatile AppStartTrace R;
    public static ThreadPoolExecutor S;
    public sbb J;
    public final qhi t;
    public final f33 u;
    public final xqh v;
    public Application w;
    public final qbh y;
    public final qbh z;
    public boolean q = false;
    public boolean x = false;
    public qbh A = null;
    public qbh B = null;
    public qbh C = null;
    public qbh D = null;
    public qbh E = null;
    public qbh F = null;
    public qbh G = null;
    public qbh H = null;
    public qbh I = null;
    public boolean K = false;
    public int L = 0;
    public final zb0 M = new zb0(this);
    public boolean N = false;
    public xb0 O = null;

    public AppStartTrace(qhi qhiVar, hi2 hi2Var, f33 f33Var, ThreadPoolExecutor threadPoolExecutor) {
        qbh qbhVar = null;
        this.t = qhiVar;
        this.u = f33Var;
        S = threadPoolExecutor;
        xqh xqhVarH = arh.H();
        xqhVarH.p("_experiment_app_start_ttid");
        this.v = xqhVarH;
        long startElapsedRealtime = Process.getStartElapsedRealtime();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long micros = timeUnit.toMicros(startElapsedRealtime);
        this.y = new qbh((micros - qbh.a()) + qbh.e(), micros);
        hr0 hr0Var = (hr0) nd5.c().b(hr0.class);
        if (hr0Var != null) {
            long micros2 = timeUnit.toMicros(hr0Var.b);
            qbhVar = new qbh((micros2 - qbh.a()) + qbh.e(), micros2);
        }
        this.z = qbhVar;
    }

    public static boolean d(Application application) {
        ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = application.getPackageName();
        String strD = bjb.D(packageName, ":");
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.startsWith(strD))) {
                return true;
            }
        }
        return false;
    }

    public static void setLauncherActivityOnCreateTime(String str) {
    }

    public static void setLauncherActivityOnResumeTime(String str) {
    }

    public static void setLauncherActivityOnStartTime(String str) {
    }

    public final qbh a() {
        qbh qbhVar = this.z;
        return qbhVar != null ? qbhVar : P;
    }

    public final qbh b() {
        qbh qbhVar = this.y;
        return qbhVar != null ? qbhVar : a();
    }

    public final void e(xqh xqhVar) {
        if (this.G == null || this.H == null || this.I == null) {
            return;
        }
        S.execute(new yt(this, xqhVar, (byte) 2));
        f();
    }

    public final synchronized void f() {
        if (this.q) {
            msb.A.x.f(this);
            this.w.unregisterActivityLifecycleCallbacks(this);
            this.q = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            xb0 xb0Var = this.O;
            if (xb0Var == null || xb0Var.a != 1) {
                this.K = true;
            }
        } else if (this.B != null) {
            this.K = true;
            this.B = null;
        }
        if (this.K || this.A != null) {
            return;
        }
        this.N = this.N || d(this.w);
        new WeakReference(activity);
        this.A = new qbh();
        if (b().c(this.A) > Q) {
            this.x = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        View viewFindViewById;
        if (this.K || this.x) {
            return;
        }
        f33 f33Var = this.u;
        f33Var.getClass();
        rra rraVarG = f33Var.g(q33.K());
        if (!(rraVarG.b() ? ((Boolean) rraVarG.a()).booleanValue() : false) || (viewFindViewById = activity.findViewById(R.id.content)) == null) {
            return;
        }
        viewFindViewById.getViewTreeObserver().removeOnDrawListener(this.M);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [yb0] */
    /* JADX WARN: Type inference failed for: r4v2, types: [yb0] */
    /* JADX WARN: Type inference failed for: r4v4, types: [yb0] */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        View viewFindViewById;
        if (this.K || this.x) {
            return;
        }
        f33 f33Var = this.u;
        f33Var.getClass();
        rra rraVarG = f33Var.g(q33.K());
        final byte b = 0;
        boolean zBooleanValue = rraVarG.b() ? ((Boolean) rraVarG.a()).booleanValue() : false;
        if (zBooleanValue && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
            viewFindViewById.getViewTreeObserver().addOnDrawListener(this.M);
            ef5.a(viewFindViewById, new Runnable(this) { // from class: yb0
                public final /* synthetic */ AppStartTrace t;

                {
                    this.t = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    AppStartTrace appStartTrace = this.t;
                    switch (b2) {
                        case 0:
                            qbh qbhVar = AppStartTrace.P;
                            xqh xqhVar = appStartTrace.v;
                            if (appStartTrace.I == null) {
                                appStartTrace.I = new qbh();
                                xqh xqhVarH = arh.H();
                                xqhVarH.p("_experiment_onDrawFoQ");
                                xqhVarH.n(appStartTrace.b().q);
                                xqhVarH.o(appStartTrace.b().c(appStartTrace.I));
                                xqhVar.l((arh) xqhVarH.h());
                                if (appStartTrace.y != null) {
                                    xqh xqhVarH2 = arh.H();
                                    xqhVarH2.p("_experiment_procStart_to_classLoad");
                                    xqhVarH2.n(appStartTrace.b().q);
                                    xqhVarH2.o(appStartTrace.b().c(appStartTrace.a()));
                                    xqhVar.l((arh) xqhVarH2.h());
                                }
                                String str = appStartTrace.N ? "true" : "false";
                                xqhVar.j();
                                ((arh) xqhVar.t).G().put("systemDeterminedForeground", str);
                                xqhVar.m("onDrawCount", appStartTrace.L);
                                rbb rbbVarA = appStartTrace.J.a();
                                xqhVar.j();
                                ((arh) xqhVar.t).t(rbbVarA);
                                appStartTrace.e(xqhVar);
                            }
                            break;
                        case 1:
                            qbh qbhVar2 = AppStartTrace.P;
                            xqh xqhVar2 = appStartTrace.v;
                            if (appStartTrace.G == null) {
                                appStartTrace.G = new qbh();
                                xqhVar2.n(appStartTrace.b().q);
                                xqhVar2.o(appStartTrace.b().c(appStartTrace.G));
                                appStartTrace.e(xqhVar2);
                            }
                            break;
                        case 2:
                            qbh qbhVar3 = AppStartTrace.P;
                            xqh xqhVar3 = appStartTrace.v;
                            if (appStartTrace.H == null) {
                                appStartTrace.H = new qbh();
                                xqh xqhVarH3 = arh.H();
                                xqhVarH3.p("_experiment_preDrawFoQ");
                                xqhVarH3.n(appStartTrace.b().q);
                                xqhVarH3.o(appStartTrace.b().c(appStartTrace.H));
                                xqhVar3.l((arh) xqhVarH3.h());
                                appStartTrace.e(xqhVar3);
                            }
                            break;
                        default:
                            qbh qbhVar4 = AppStartTrace.P;
                            xqh xqhVarH4 = arh.H();
                            xqhVarH4.p("_as");
                            xqhVarH4.n(appStartTrace.a().q);
                            xqhVarH4.o(appStartTrace.a().c(appStartTrace.D));
                            ArrayList arrayList = new ArrayList(3);
                            xqh xqhVarH5 = arh.H();
                            xqhVarH5.p("_astui");
                            xqhVarH5.n(appStartTrace.a().q);
                            xqhVarH5.o(appStartTrace.a().c(appStartTrace.A));
                            arrayList.add((arh) xqhVarH5.h());
                            if (appStartTrace.C != null) {
                                xqh xqhVarH6 = arh.H();
                                xqhVarH6.p("_astfd");
                                xqhVarH6.n(appStartTrace.A.q);
                                xqhVarH6.o(appStartTrace.A.c(appStartTrace.C));
                                arrayList.add((arh) xqhVarH6.h());
                                xqh xqhVarH7 = arh.H();
                                xqhVarH7.p("_asti");
                                xqhVarH7.n(appStartTrace.C.q);
                                xqhVarH7.o(appStartTrace.C.c(appStartTrace.D));
                                arrayList.add((arh) xqhVarH7.h());
                            }
                            xqhVarH4.j();
                            ((arh) xqhVarH4.t).s(arrayList);
                            rbb rbbVarA2 = appStartTrace.J.a();
                            xqhVarH4.j();
                            ((arh) xqhVarH4.t).t(rbbVarA2);
                            appStartTrace.t.c((arh) xqhVarH4.h(), bd0.w);
                            break;
                    }
                }
            });
            final byte b2 = 1;
            final byte b3 = 2;
            yob.a(viewFindViewById, new Runnable(this) { // from class: yb0
                public final /* synthetic */ AppStartTrace t;

                {
                    this.t = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b2;
                    AppStartTrace appStartTrace = this.t;
                    switch (b4) {
                        case 0:
                            qbh qbhVar = AppStartTrace.P;
                            xqh xqhVar = appStartTrace.v;
                            if (appStartTrace.I == null) {
                                appStartTrace.I = new qbh();
                                xqh xqhVarH = arh.H();
                                xqhVarH.p("_experiment_onDrawFoQ");
                                xqhVarH.n(appStartTrace.b().q);
                                xqhVarH.o(appStartTrace.b().c(appStartTrace.I));
                                xqhVar.l((arh) xqhVarH.h());
                                if (appStartTrace.y != null) {
                                    xqh xqhVarH2 = arh.H();
                                    xqhVarH2.p("_experiment_procStart_to_classLoad");
                                    xqhVarH2.n(appStartTrace.b().q);
                                    xqhVarH2.o(appStartTrace.b().c(appStartTrace.a()));
                                    xqhVar.l((arh) xqhVarH2.h());
                                }
                                String str = appStartTrace.N ? "true" : "false";
                                xqhVar.j();
                                ((arh) xqhVar.t).G().put("systemDeterminedForeground", str);
                                xqhVar.m("onDrawCount", appStartTrace.L);
                                rbb rbbVarA = appStartTrace.J.a();
                                xqhVar.j();
                                ((arh) xqhVar.t).t(rbbVarA);
                                appStartTrace.e(xqhVar);
                            }
                            break;
                        case 1:
                            qbh qbhVar2 = AppStartTrace.P;
                            xqh xqhVar2 = appStartTrace.v;
                            if (appStartTrace.G == null) {
                                appStartTrace.G = new qbh();
                                xqhVar2.n(appStartTrace.b().q);
                                xqhVar2.o(appStartTrace.b().c(appStartTrace.G));
                                appStartTrace.e(xqhVar2);
                            }
                            break;
                        case 2:
                            qbh qbhVar3 = AppStartTrace.P;
                            xqh xqhVar3 = appStartTrace.v;
                            if (appStartTrace.H == null) {
                                appStartTrace.H = new qbh();
                                xqh xqhVarH3 = arh.H();
                                xqhVarH3.p("_experiment_preDrawFoQ");
                                xqhVarH3.n(appStartTrace.b().q);
                                xqhVarH3.o(appStartTrace.b().c(appStartTrace.H));
                                xqhVar3.l((arh) xqhVarH3.h());
                                appStartTrace.e(xqhVar3);
                            }
                            break;
                        default:
                            qbh qbhVar4 = AppStartTrace.P;
                            xqh xqhVarH4 = arh.H();
                            xqhVarH4.p("_as");
                            xqhVarH4.n(appStartTrace.a().q);
                            xqhVarH4.o(appStartTrace.a().c(appStartTrace.D));
                            ArrayList arrayList = new ArrayList(3);
                            xqh xqhVarH5 = arh.H();
                            xqhVarH5.p("_astui");
                            xqhVarH5.n(appStartTrace.a().q);
                            xqhVarH5.o(appStartTrace.a().c(appStartTrace.A));
                            arrayList.add((arh) xqhVarH5.h());
                            if (appStartTrace.C != null) {
                                xqh xqhVarH6 = arh.H();
                                xqhVarH6.p("_astfd");
                                xqhVarH6.n(appStartTrace.A.q);
                                xqhVarH6.o(appStartTrace.A.c(appStartTrace.C));
                                arrayList.add((arh) xqhVarH6.h());
                                xqh xqhVarH7 = arh.H();
                                xqhVarH7.p("_asti");
                                xqhVarH7.n(appStartTrace.C.q);
                                xqhVarH7.o(appStartTrace.C.c(appStartTrace.D));
                                arrayList.add((arh) xqhVarH7.h());
                            }
                            xqhVarH4.j();
                            ((arh) xqhVarH4.t).s(arrayList);
                            rbb rbbVarA2 = appStartTrace.J.a();
                            xqhVarH4.j();
                            ((arh) xqhVarH4.t).t(rbbVarA2);
                            appStartTrace.t.c((arh) xqhVarH4.h(), bd0.w);
                            break;
                    }
                }
            }, new Runnable(this) { // from class: yb0
                public final /* synthetic */ AppStartTrace t;

                {
                    this.t = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    AppStartTrace appStartTrace = this.t;
                    switch (b4) {
                        case 0:
                            qbh qbhVar = AppStartTrace.P;
                            xqh xqhVar = appStartTrace.v;
                            if (appStartTrace.I == null) {
                                appStartTrace.I = new qbh();
                                xqh xqhVarH = arh.H();
                                xqhVarH.p("_experiment_onDrawFoQ");
                                xqhVarH.n(appStartTrace.b().q);
                                xqhVarH.o(appStartTrace.b().c(appStartTrace.I));
                                xqhVar.l((arh) xqhVarH.h());
                                if (appStartTrace.y != null) {
                                    xqh xqhVarH2 = arh.H();
                                    xqhVarH2.p("_experiment_procStart_to_classLoad");
                                    xqhVarH2.n(appStartTrace.b().q);
                                    xqhVarH2.o(appStartTrace.b().c(appStartTrace.a()));
                                    xqhVar.l((arh) xqhVarH2.h());
                                }
                                String str = appStartTrace.N ? "true" : "false";
                                xqhVar.j();
                                ((arh) xqhVar.t).G().put("systemDeterminedForeground", str);
                                xqhVar.m("onDrawCount", appStartTrace.L);
                                rbb rbbVarA = appStartTrace.J.a();
                                xqhVar.j();
                                ((arh) xqhVar.t).t(rbbVarA);
                                appStartTrace.e(xqhVar);
                            }
                            break;
                        case 1:
                            qbh qbhVar2 = AppStartTrace.P;
                            xqh xqhVar2 = appStartTrace.v;
                            if (appStartTrace.G == null) {
                                appStartTrace.G = new qbh();
                                xqhVar2.n(appStartTrace.b().q);
                                xqhVar2.o(appStartTrace.b().c(appStartTrace.G));
                                appStartTrace.e(xqhVar2);
                            }
                            break;
                        case 2:
                            qbh qbhVar3 = AppStartTrace.P;
                            xqh xqhVar3 = appStartTrace.v;
                            if (appStartTrace.H == null) {
                                appStartTrace.H = new qbh();
                                xqh xqhVarH3 = arh.H();
                                xqhVarH3.p("_experiment_preDrawFoQ");
                                xqhVarH3.n(appStartTrace.b().q);
                                xqhVarH3.o(appStartTrace.b().c(appStartTrace.H));
                                xqhVar3.l((arh) xqhVarH3.h());
                                appStartTrace.e(xqhVar3);
                            }
                            break;
                        default:
                            qbh qbhVar4 = AppStartTrace.P;
                            xqh xqhVarH4 = arh.H();
                            xqhVarH4.p("_as");
                            xqhVarH4.n(appStartTrace.a().q);
                            xqhVarH4.o(appStartTrace.a().c(appStartTrace.D));
                            ArrayList arrayList = new ArrayList(3);
                            xqh xqhVarH5 = arh.H();
                            xqhVarH5.p("_astui");
                            xqhVarH5.n(appStartTrace.a().q);
                            xqhVarH5.o(appStartTrace.a().c(appStartTrace.A));
                            arrayList.add((arh) xqhVarH5.h());
                            if (appStartTrace.C != null) {
                                xqh xqhVarH6 = arh.H();
                                xqhVarH6.p("_astfd");
                                xqhVarH6.n(appStartTrace.A.q);
                                xqhVarH6.o(appStartTrace.A.c(appStartTrace.C));
                                arrayList.add((arh) xqhVarH6.h());
                                xqh xqhVarH7 = arh.H();
                                xqhVarH7.p("_asti");
                                xqhVarH7.n(appStartTrace.C.q);
                                xqhVarH7.o(appStartTrace.C.c(appStartTrace.D));
                                arrayList.add((arh) xqhVarH7.h());
                            }
                            xqhVarH4.j();
                            ((arh) xqhVarH4.t).s(arrayList);
                            rbb rbbVarA2 = appStartTrace.J.a();
                            xqhVarH4.j();
                            ((arh) xqhVarH4.t).t(rbbVarA2);
                            appStartTrace.t.c((arh) xqhVarH4.h(), bd0.w);
                            break;
                    }
                }
            });
        }
        if (this.D != null) {
            return;
        }
        new WeakReference(activity);
        this.D = new qbh();
        this.J = SessionManager.getInstance().perfSession();
        pv.d().a("onResume(): " + activity.getClass().getName() + ": " + a().c(this.D) + " microseconds");
        final byte b4 = 3;
        S.execute(new Runnable(this) { // from class: yb0
            public final /* synthetic */ AppStartTrace t;

            {
                this.t = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                AppStartTrace appStartTrace = this.t;
                switch (b5) {
                    case 0:
                        qbh qbhVar = AppStartTrace.P;
                        xqh xqhVar = appStartTrace.v;
                        if (appStartTrace.I == null) {
                            appStartTrace.I = new qbh();
                            xqh xqhVarH = arh.H();
                            xqhVarH.p("_experiment_onDrawFoQ");
                            xqhVarH.n(appStartTrace.b().q);
                            xqhVarH.o(appStartTrace.b().c(appStartTrace.I));
                            xqhVar.l((arh) xqhVarH.h());
                            if (appStartTrace.y != null) {
                                xqh xqhVarH2 = arh.H();
                                xqhVarH2.p("_experiment_procStart_to_classLoad");
                                xqhVarH2.n(appStartTrace.b().q);
                                xqhVarH2.o(appStartTrace.b().c(appStartTrace.a()));
                                xqhVar.l((arh) xqhVarH2.h());
                            }
                            String str = appStartTrace.N ? "true" : "false";
                            xqhVar.j();
                            ((arh) xqhVar.t).G().put("systemDeterminedForeground", str);
                            xqhVar.m("onDrawCount", appStartTrace.L);
                            rbb rbbVarA = appStartTrace.J.a();
                            xqhVar.j();
                            ((arh) xqhVar.t).t(rbbVarA);
                            appStartTrace.e(xqhVar);
                        }
                        break;
                    case 1:
                        qbh qbhVar2 = AppStartTrace.P;
                        xqh xqhVar2 = appStartTrace.v;
                        if (appStartTrace.G == null) {
                            appStartTrace.G = new qbh();
                            xqhVar2.n(appStartTrace.b().q);
                            xqhVar2.o(appStartTrace.b().c(appStartTrace.G));
                            appStartTrace.e(xqhVar2);
                        }
                        break;
                    case 2:
                        qbh qbhVar3 = AppStartTrace.P;
                        xqh xqhVar3 = appStartTrace.v;
                        if (appStartTrace.H == null) {
                            appStartTrace.H = new qbh();
                            xqh xqhVarH3 = arh.H();
                            xqhVarH3.p("_experiment_preDrawFoQ");
                            xqhVarH3.n(appStartTrace.b().q);
                            xqhVarH3.o(appStartTrace.b().c(appStartTrace.H));
                            xqhVar3.l((arh) xqhVarH3.h());
                            appStartTrace.e(xqhVar3);
                        }
                        break;
                    default:
                        qbh qbhVar4 = AppStartTrace.P;
                        xqh xqhVarH4 = arh.H();
                        xqhVarH4.p("_as");
                        xqhVarH4.n(appStartTrace.a().q);
                        xqhVarH4.o(appStartTrace.a().c(appStartTrace.D));
                        ArrayList arrayList = new ArrayList(3);
                        xqh xqhVarH5 = arh.H();
                        xqhVarH5.p("_astui");
                        xqhVarH5.n(appStartTrace.a().q);
                        xqhVarH5.o(appStartTrace.a().c(appStartTrace.A));
                        arrayList.add((arh) xqhVarH5.h());
                        if (appStartTrace.C != null) {
                            xqh xqhVarH6 = arh.H();
                            xqhVarH6.p("_astfd");
                            xqhVarH6.n(appStartTrace.A.q);
                            xqhVarH6.o(appStartTrace.A.c(appStartTrace.C));
                            arrayList.add((arh) xqhVarH6.h());
                            xqh xqhVarH7 = arh.H();
                            xqhVarH7.p("_asti");
                            xqhVarH7.n(appStartTrace.C.q);
                            xqhVarH7.o(appStartTrace.C.c(appStartTrace.D));
                            arrayList.add((arh) xqhVarH7.h());
                        }
                        xqhVarH4.j();
                        ((arh) xqhVarH4.t).s(arrayList);
                        rbb rbbVarA2 = appStartTrace.J.a();
                        xqhVarH4.j();
                        ((arh) xqhVarH4.t).t(rbbVarA2);
                        appStartTrace.t.c((arh) xqhVarH4.h(), bd0.w);
                        break;
                }
            }
        });
        if (!zBooleanValue) {
            f();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        if (this.K || this.C != null || this.x) {
            return;
        }
        this.C = new qbh();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @roa(cs7.ON_STOP)
    public void onAppEnteredBackground() {
        if (this.K || this.x || this.F != null) {
            return;
        }
        this.F = new qbh();
        xqh xqhVarH = arh.H();
        xqhVarH.p("_experiment_firstBackgrounding");
        xqhVarH.n(b().q);
        xqhVarH.o(b().c(this.F));
        this.v.l((arh) xqhVarH.h());
    }

    @roa(cs7.ON_START)
    public void onAppEnteredForeground() {
        if (this.K || this.x || this.E != null) {
            return;
        }
        this.E = new qbh();
        xqh xqhVarH = arh.H();
        xqhVarH.p("_experiment_firstForegrounding");
        xqhVarH.n(b().q);
        xqhVarH.o(b().c(this.E));
        this.v.l((arh) xqhVarH.h());
    }
}
