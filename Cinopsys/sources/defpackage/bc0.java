package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseIntArray;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class bc0 implements Application.ActivityLifecycleCallbacks {
    public static final pv I = pv.d();
    public static volatile bc0 J;
    public final qhi A;
    public final f33 B;
    public final hi2 C;
    public qbh D;
    public qbh E;
    public bd0 F;
    public boolean G;
    public boolean H;
    public final WeakHashMap q;
    public final WeakHashMap t;
    public final WeakHashMap u;
    public final WeakHashMap v;
    public final HashMap w;
    public final HashSet x;
    public final HashSet y;
    public final AtomicInteger z;

    public bc0(qhi qhiVar, hi2 hi2Var) {
        f33 f33VarE = f33.e();
        pv pvVar = pr5.e;
        this.q = new WeakHashMap();
        this.t = new WeakHashMap();
        this.u = new WeakHashMap();
        this.v = new WeakHashMap();
        this.w = new HashMap();
        this.x = new HashSet();
        this.y = new HashSet();
        this.z = new AtomicInteger(0);
        this.F = bd0.v;
        this.G = false;
        this.H = true;
        this.A = qhiVar;
        this.C = hi2Var;
        this.B = f33VarE;
    }

    public static bc0 a() {
        if (J == null) {
            synchronized (bc0.class) {
                if (J == null) {
                    J = new bc0(qhi.K, new hi2((byte) 0));
                }
            }
        }
        return J;
    }

    public final void b(String str) {
        synchronized (this.w) {
            Long l = (Long) this.w.get(str);
            HashMap map = this.w;
            if (l == null) {
                map.put(str, 1L);
            } else {
                map.put(str, Long.valueOf(l.longValue() + 1));
            }
        }
    }

    public final void c() {
        synchronized (this.y) {
            Iterator it = this.y.iterator();
            while (it.hasNext()) {
                if (((ke5) it.next()) != null) {
                    try {
                        pv pvVar = je5.b;
                    } catch (IllegalStateException e) {
                        ke5.a.g("FirebaseApp is not initialized. Firebase Performance will not be collecting any performance metrics until initialized. %s", e);
                    }
                }
            }
        }
    }

    public final void d(Activity activity) {
        rra rraVar;
        WeakHashMap weakHashMap = this.v;
        Trace trace = (Trace) weakHashMap.get(activity);
        if (trace == null) {
            return;
        }
        weakHashMap.remove(activity);
        pr5 pr5Var = (pr5) this.t.get(activity);
        p26 p26Var = pr5Var.b;
        HashMap map = pr5Var.c;
        pv pvVar = pr5.e;
        if (pr5Var.d) {
            if (!map.isEmpty()) {
                pvVar.a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
                map.clear();
            }
            rra rraVarA = pr5Var.a();
            try {
                p26Var.x(pr5Var.a);
            } catch (IllegalArgumentException | NullPointerException e) {
                if ((e instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                    throw e;
                }
                pvVar.g("View not hardware accelerated. Unable to collect FrameMetrics. %s", e.toString());
                rraVarA = new rra();
            }
            ((bc4) p26Var.t).c = new SparseIntArray[9];
            pr5Var.d = false;
            rraVar = rraVarA;
        } else {
            pvVar.a("Cannot stop because no recording was started");
            rraVar = new rra();
        }
        if (rraVar.b()) {
            ppd.a(trace, (or5) rraVar.a());
            trace.stop();
        } else {
            I.g("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        }
    }

    public final void e(String str, qbh qbhVar, qbh qbhVar2) {
        if (this.B.n()) {
            xqh xqhVarH = arh.H();
            xqhVarH.p(str);
            xqhVarH.n(qbhVar.q);
            xqhVarH.o(qbhVar.c(qbhVar2));
            rbb rbbVarA = SessionManager.getInstance().perfSession().a();
            xqhVarH.j();
            ((arh) xqhVarH.t).t(rbbVarA);
            int andSet = this.z.getAndSet(0);
            synchronized (this.w) {
                HashMap map = this.w;
                xqhVarH.j();
                ((arh) xqhVarH.t).F().putAll(map);
                if (andSet != 0) {
                    xqhVarH.m("_tsns", andSet);
                }
                this.w.clear();
            }
            this.A.c((arh) xqhVarH.h(), bd0.w);
        }
    }

    public final void f(Activity activity) {
        if (this.B.n()) {
            pr5 pr5Var = new pr5(activity);
            this.t.put(activity, pr5Var);
            if (activity instanceof lq5) {
                dr5 dr5Var = new dr5(this.C, this.A, this, pr5Var);
                this.u.put(activity, dr5Var);
                ((CopyOnWriteArrayList) ((lq5) activity).n().l.q).add(new oq5(dr5Var));
            }
        }
    }

    public final void g(bd0 bd0Var) {
        this.F = bd0Var;
        synchronized (this.x) {
            Iterator it = this.x.iterator();
            while (it.hasNext()) {
                ac0 ac0Var = (ac0) ((WeakReference) it.next()).get();
                if (ac0Var != null) {
                    ac0Var.onUpdateAppState(this.F);
                } else {
                    it.remove();
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        f(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.t.remove(activity);
        if (this.u.containsKey(activity)) {
            wq5 wq5VarN = ((lq5) activity).n();
            dr5 dr5Var = (dr5) this.u.remove(activity);
            pe8 pe8Var = wq5VarN.l;
            synchronized (((CopyOnWriteArrayList) pe8Var.q)) {
                int size = ((CopyOnWriteArrayList) pe8Var.q).size();
                for (int i = 0; i < size; i++) {
                    if (((oq5) ((CopyOnWriteArrayList) pe8Var.q).get(i)).a == dr5Var) {
                        ((CopyOnWriteArrayList) pe8Var.q).remove(i);
                        break;
                    }
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        if (this.q.isEmpty()) {
            this.D = new qbh();
            this.q.put(activity, Boolean.TRUE);
            if (this.H) {
                g(bd0.u);
                c();
                this.H = false;
            } else {
                e("_bs", this.E, this.D);
                g(bd0.u);
            }
        } else {
            this.q.put(activity, Boolean.TRUE);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        if (this.B.n()) {
            if (!this.t.containsKey(activity)) {
                f(activity);
            }
            ((pr5) this.t.get(activity)).b();
            Trace trace = new Trace("_st_".concat(activity.getClass().getSimpleName()), this.A, this.C, this);
            trace.start();
            this.v.put(activity, trace);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStopped(Activity activity) {
        d(activity);
        if (this.q.containsKey(activity)) {
            this.q.remove(activity);
            if (this.q.isEmpty()) {
                qbh qbhVar = new qbh();
                this.E = qbhVar;
                e("_fs", this.D, qbhVar);
                g(bd0.v);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
