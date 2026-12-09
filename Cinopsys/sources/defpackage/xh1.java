package defpackage;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicMarkableReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xh1 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ xh1(qe3 qe3Var, Throwable th) {
        this.q = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.t = qe3Var;
        this.u = th;
    }

    @Override // java.lang.Runnable
    public final void run() throws mc4 {
        yy3 yy3Var;
        boolean zEquals = false;
        switch (this.q) {
            case 0:
                ((gt5) this.t).j((ujc) this.u);
                return;
            case 1:
                pw2 pw2Var = (pw2) this.t;
                pw2Var.q.a(new gw2((goa) this.u, pw2Var));
                return;
            case 2:
                wra wraVar = (wra) this.t;
                hgc hgcVar = (hgc) this.u;
                if (wraVar.b != wra.d) {
                    ds.r("provide() can be called only once.");
                    return;
                }
                synchronized (wraVar) {
                    yy3Var = wraVar.a;
                    wraVar.a = null;
                    wraVar.b = hgcVar;
                    break;
                }
                yy3Var.a(hgcVar);
                return;
            case 3:
                jo7 jo7Var = (jo7) this.t;
                hgc hgcVar2 = (hgc) this.u;
                synchronized (jo7Var) {
                    if (jo7Var.b == null) {
                        jo7Var.a.add(hgcVar2);
                    } else {
                        jo7Var.b.add(hgcVar2.get());
                    }
                }
                return;
            case 4:
                ((ne3) this.t).b((String) this.u, Boolean.FALSE);
                return;
            case 5:
                ((qe3) this.t).a((z23) this.u);
                return;
            case 6:
                qe3 qe3Var = (qe3) this.t;
                String str = (String) this.u;
                lb5 lb5Var = qe3Var.g.d;
                String strA = ce7.a(1024, str);
                synchronized (((AtomicMarkableReference) lb5Var.z)) {
                    String str2 = (String) ((AtomicMarkableReference) lb5Var.z).getReference();
                    String str3 = iv2.a;
                    if (strA != null) {
                        zEquals = strA.equals(str2);
                    } else if (str2 == null) {
                        zEquals = true;
                    }
                    if (zEquals) {
                        return;
                    }
                    ((AtomicMarkableReference) lb5Var.z).set(strA, true);
                    ((eg3) ((ai2) lb5Var.v).u).a(new n0(lb5Var, (byte) 15));
                    return;
                }
            case 7:
                qe3 qe3Var2 = (qe3) this.t;
                Throwable th = (Throwable) this.u;
                Map map = Collections.EMPTY_MAP;
                ne3 ne3Var = qe3Var2.g;
                Thread threadCurrentThread = Thread.currentThread();
                ne3Var.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                dg3 dg3Var = ne3Var.n;
                if (dg3Var == null || !dg3Var.e.get()) {
                    long j = jCurrentTimeMillis / 1000;
                    String strE = ne3Var.e();
                    if (strE == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    lz4 lz4Var = new lz4(strE, j, map);
                    kbe kbeVar = ne3Var.m;
                    String strConcat = "Persisting non-fatal event for session ".concat(strE);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", strConcat, null);
                    }
                    kbeVar.h(th, threadCurrentThread, "error", lz4Var, false);
                    return;
                }
                return;
            case 8:
                dl3 dl3Var = (dl3) this.t;
                Runnable runnable = (Runnable) this.u;
                Process.setThreadPriority(dl3Var.c);
                StrictMode.ThreadPolicy threadPolicy = dl3Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 9:
                Runnable runnable2 = (Runnable) this.t;
                d04 d04Var = (d04) ((ehd) this.u).q;
                try {
                    runnable2.run();
                    d04Var.k(null);
                    return;
                } catch (Exception e) {
                    d04Var.l(e);
                    return;
                }
            case 10:
                w54 w54Var = (w54) this.t;
                Context context = (Context) this.u;
                if (w54Var.a != null || context == null) {
                    return;
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
                sharedPreferences.contains("");
                w54Var.a = sharedPreferences;
                return;
            case 11:
                Runnable runnable3 = (Runnable) this.t;
                sc4 sc4Var = (sc4) this.u;
                try {
                    runnable3.run();
                    return;
                } catch (Throwable th2) {
                    Log.e("[Purchases] - ERROR", "Exception running command: " + th2);
                    ((Handler) sc4Var.c).post(new uh1(th2, (byte) 1));
                    return;
                }
            case 12:
                ((fy1) this.t).G((e76) this.u);
                return;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.t;
                JobParameters jobParameters = (JobParameters) this.u;
                int i = JobInfoSchedulerService.q;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 14:
                z9d z9dVar = (z9d) this.t;
                CountDownLatch countDownLatch = (CountDownLatch) this.u;
                try {
                    rhi.a().d.e(((pr0) z9dVar.h.t).b(frb.u), 1);
                    break;
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 15:
                ((te3) this.t).a((er0) this.u);
                return;
            case 16:
                ((y9e) ((gy0) this.t).u).y((v4g) this.u, 3);
                return;
            case 17:
                Runnable runnable4 = (Runnable) this.t;
                j70 j70Var = (j70) this.u;
                try {
                    runnable4.run();
                    return;
                } finally {
                    j70Var.a();
                }
            case 18:
                qhi qhiVar = (qhi) this.t;
                hbb hbbVar = (hbb) this.u;
                qhiVar.d(hbbVar.a, hbbVar.b);
                return;
            case 19:
                lb5 lb5Var2 = (lb5) this.t;
                ((jl9) lb5Var2.u).i((String) lb5Var2.t, (List) this.u);
                return;
            default:
                qfk qfkVar = (qfk) this.t;
                ss7 ss7Var = (ss7) this.u;
                if (qfkVar.u) {
                    return;
                }
                qfkVar.v = ss7Var;
                ss7Var.a(qfkVar);
                return;
        }
    }

    public /* synthetic */ xh1(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
