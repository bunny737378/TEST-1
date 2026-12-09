package com.google.firebase.perf;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.SessionManager;
import defpackage.b14;
import defpackage.bc0;
import defpackage.bg2;
import defpackage.boi;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.e9e;
import defpackage.f33;
import defpackage.fe5;
import defpackage.gy0;
import defpackage.hi2;
import defpackage.hr0;
import defpackage.je5;
import defpackage.jy1;
import defpackage.ke5;
import defpackage.lb5;
import defpackage.le5;
import defpackage.m70;
import defpackage.me4;
import defpackage.mhi;
import defpackage.msb;
import defpackage.nd5;
import defpackage.o3d;
import defpackage.p26;
import defpackage.plc;
import defpackage.qhi;
import defpackage.qp3;
import defpackage.rw2;
import defpackage.ual;
import defpackage.vgl;
import defpackage.wd5;
import defpackage.xb0;
import defpackage.yw3;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfRegistrar implements ComponentRegistrar {
    private static final String EARLY_LIBRARY_NAME = "fire-perf-early";
    private static final String LIBRARY_NAME = "fire-perf";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static fe5 lambda$getComponents$0(plc plcVar, rw2 rw2Var) {
        byte b;
        AppStartTrace appStartTrace;
        int i;
        xb0 xb0Var;
        nd5 nd5Var = (nd5) rw2Var.a(nd5.class);
        hr0 hr0Var = (hr0) rw2Var.c(hr0.class).get();
        Executor executor = (Executor) rw2Var.g(plcVar);
        fe5 fe5Var = new fe5();
        nd5Var.a();
        Context context = nd5Var.a;
        f33 f33VarE = f33.e();
        f33VarE.getClass();
        f33.d.b = e9e.u(context);
        f33VarE.c.c(context);
        bc0 bc0VarA = bc0.a();
        synchronized (bc0VarA) {
            b = 1;
            if (!bc0VarA.G) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof Application) {
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(bc0VarA);
                    bc0VarA.G = true;
                }
            }
        }
        ke5 ke5Var = new ke5();
        synchronized (bc0VarA.y) {
            bc0VarA.y.add(ke5Var);
        }
        if (hr0Var != null) {
            Object[] objArr = 0;
            if (AppStartTrace.R != null) {
                appStartTrace = AppStartTrace.R;
            } else {
                qhi qhiVar = qhi.K;
                hi2 hi2Var = new hi2((byte) (objArr == true ? 1 : 0));
                if (AppStartTrace.R == null) {
                    synchronized (AppStartTrace.class) {
                        if (AppStartTrace.R == null) {
                            AppStartTrace.R = new AppStartTrace(qhiVar, hi2Var, f33.e(), new ThreadPoolExecutor(0, 1, 10 + ((long) AppStartTrace.Q), TimeUnit.SECONDS, new LinkedBlockingQueue()));
                        }
                    }
                }
                appStartTrace = AppStartTrace.R;
            }
            synchronized (appStartTrace) {
                if (!appStartTrace.q) {
                    msb.A.x.a(appStartTrace);
                    Context applicationContext2 = context.getApplicationContext();
                    if (applicationContext2 instanceof Application) {
                        ((Application) applicationContext2).registerActivityLifecycleCallbacks(appStartTrace);
                        appStartTrace.N = appStartTrace.N || AppStartTrace.d((Application) applicationContext2);
                        int i2 = Build.VERSION.SDK_INT;
                        if (((ActivityManager) ((Application) applicationContext2).getSystemService("activity")) == null) {
                            xb0Var = new xb0(2);
                        } else {
                            try {
                                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                                i = runningAppProcessInfo.importance;
                            } catch (Throwable unused) {
                                i = -1;
                            }
                            if (i2 >= 34) {
                                xb0Var = new xb0(i == 100 ? 1 : 2);
                            } else {
                                xb0Var = new xb0(2);
                            }
                        }
                        appStartTrace.O = xb0Var;
                        appStartTrace.q = true;
                        appStartTrace.w = (Application) applicationContext2;
                    }
                }
            }
            if (Build.VERSION.SDK_INT < 34) {
                executor.execute(new m70(appStartTrace, b));
            }
        }
        SessionManager.getInstance().initializeGaugeCollection();
        return fe5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static je5 providesFirebasePerformance(rw2 rw2Var) {
        rw2Var.a(fe5.class);
        gy0 gy0Var = new gy0((nd5) rw2Var.a(nd5.class), (wd5) rw2Var.a(wd5.class), rw2Var.c(o3d.class), rw2Var.c(mhi.class), (byte) 7);
        byte b = 11;
        lb5 lb5Var = new lb5(new le5(gy0Var, (byte) 0), new vgl(gy0Var, b), new p26((Object) gy0Var, (byte) 13), new le5(gy0Var, (byte) 1), new bg2(gy0Var, b), new jy1(gy0Var), new hi2(gy0Var, b), (byte) 1);
        me4 me4Var = new me4();
        me4Var.t = me4.u;
        me4Var.q = lb5Var;
        return (je5) me4Var.get();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<dw2> getComponents() {
        plc plcVar = new plc(boi.class, Executor.class);
        cw2 cw2VarB = dw2.b(je5.class);
        cw2VarB.a = LIBRARY_NAME;
        cw2VarB.a(b14.b(nd5.class));
        cw2VarB.a(new b14(1, 1, o3d.class));
        cw2VarB.a(b14.b(wd5.class));
        cw2VarB.a(new b14(1, 1, mhi.class));
        cw2VarB.a(b14.b(fe5.class));
        cw2VarB.f = new qp3((byte) 20);
        dw2 dw2VarB = cw2VarB.b();
        cw2 cw2VarB2 = dw2.b(fe5.class);
        cw2VarB2.a = EARLY_LIBRARY_NAME;
        cw2VarB2.a(b14.b(nd5.class));
        cw2VarB2.a(new b14(0, 1, hr0.class));
        cw2VarB2.a(new b14(plcVar, 1, 0));
        cw2VarB2.c();
        cw2VarB2.f = new yw3(plcVar, (byte) 1);
        return Arrays.asList(dw2VarB, cw2VarB2.b(), ual.w(LIBRARY_NAME, "23.0.1"));
    }
}
