package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class ugd {
    public da3 a;
    public yb3 b;
    public Executor c;
    public j70 d;
    public bm2 e;
    public y87 f;
    public final pe8 g;
    public boolean h;
    public final ThreadLocal i;
    public final LinkedHashMap j;
    public boolean k;

    public ugd() {
        new bt(0, this, ugd.class, "onClosed", "onClosed()V", 0, (byte) 12);
        pe8 pe8Var = new pe8();
        pe8Var.q = new AtomicInteger(0);
        pe8Var.t = new AtomicBoolean(false);
        this.g = pe8Var;
        this.i = new ThreadLocal();
        this.j = new LinkedHashMap();
        this.k = true;
    }

    public final void a() {
        if (!this.h && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            ds.r("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        a();
        a();
        rr5 rr5VarJ = g().J();
        if (!rr5VarJ.P()) {
            bki.X(new x40(f(), null, (byte) 8));
        }
        if (rr5VarJ.q.isWriteAheadLoggingEnabled()) {
            rr5VarJ.g();
        } else {
            rr5VarJ.c();
        }
    }

    public List c(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(ual.G((kg2) entry.getKey()), entry.getValue());
        }
        return mp4.q;
    }

    public abstract y87 d();

    public zgd e() {
        throw new zca(0);
    }

    public final y87 f() {
        y87 y87Var = this.f;
        if (y87Var != null) {
            return y87Var;
        }
        e77.X("internalTracker");
        throw null;
    }

    public final rgg g() {
        bm2 bm2Var = this.e;
        if (bm2Var == null) {
            e77.X("connectionManager");
            throw null;
        }
        rgg rggVarJ = bm2Var.j();
        if (rggVarJ != null) {
            return rggVarJ;
        }
        ds.r("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public Set h() {
        return ql2.D1(new ArrayList(rl2.t0(tp4.q, 10)));
    }

    public LinkedHashMap i() {
        int iQ = kk8.Q(rl2.t0(tp4.q, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        return new LinkedHashMap(iQ);
    }

    public final boolean j() {
        bm2 bm2Var = this.e;
        if (bm2Var != null) {
            return bm2Var.j() != null;
        }
        e77.X("connectionManager");
        throw null;
    }

    public final boolean k() {
        return m() && g().J().P();
    }

    public final void l() {
        g().J().m();
        if (k()) {
            return;
        }
        y87 y87VarF = f();
        y87VarF.b.g(y87VarF.e, y87VarF.f);
    }

    public final boolean m() {
        bm2 bm2Var = this.e;
        if (bm2Var == null) {
            e77.X("connectionManager");
            throw null;
        }
        rr5 rr5Var = (rr5) bm2Var.x;
        if (rr5Var != null) {
            return rr5Var.q.isOpen();
        }
        return false;
    }

    public final Object n(Callable callable) {
        b();
        try {
            Object objCall = callable.call();
            p();
            return objCall;
        } finally {
            l();
        }
    }

    public final void o(Runnable runnable) {
        b();
        try {
            runnable.run();
            p();
        } finally {
            l();
        }
    }

    public final void p() {
        g().J().w();
    }

    public final Object q(boolean z, ut5 ut5Var, la3 la3Var) {
        bm2 bm2Var = this.e;
        if (bm2Var == null) {
            e77.X("connectionManager");
            throw null;
        }
        rgg rggVar = (rgg) ((pgg) bm2Var.w).q.t;
        rggVar.getClass();
        return ut5Var.p(new ugg(new ogg(rggVar.J())), la3Var);
    }
}
