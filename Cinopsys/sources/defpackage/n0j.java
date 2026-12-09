package defpackage;

import androidx.lifecycle.DefaultLifecycleObserver;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class n0j implements gad, DefaultLifecycleObserver {
    public final bzc q;
    public final kv6 t;
    public final l0j u;
    public final ss7 v;
    public final u97 w;

    public n0j(bzc bzcVar, kv6 kv6Var, l0j l0jVar, ss7 ss7Var, u97 u97Var) {
        this.q = bzcVar;
        this.t = kv6Var;
        this.u = l0jVar;
        this.v = ss7Var;
        this.w = u97Var;
    }

    @Override // defpackage.gad
    public final void a() {
        l0j l0jVar = this.u;
        if (l0jVar.getView().isAttachedToWindow()) {
            return;
        }
        o0j o0jVarY = rqh.y(l0jVar.getView());
        n0j n0jVar = o0jVarY.u;
        if (n0jVar != null) {
            n0jVar.e();
        }
        o0jVarY.u = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // defpackage.gad
    public final Object d(ja3 ja3Var) {
        ss7 ss7Var = this.v;
        return ss7Var != null ? gk7.m(ss7Var, ja3Var) : woi.a;
    }

    public final void e() {
        this.w.l(null);
        l0j l0jVar = this.u;
        boolean z = l0jVar instanceof ms7;
        ss7 ss7Var = this.v;
        if (z && ss7Var != null) {
            ss7Var.f((ms7) l0jVar);
        }
        if (ss7Var != null) {
            ss7Var.f(this);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(ns7 ns7Var) {
        o0j o0jVarY = rqh.y(this.u.getView());
        synchronized (o0jVarY) {
            p4g p4gVar = o0jVarY.t;
            ja3 ja3Var = null;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            t26 t26Var = t26.q;
            ay3 ay3Var = xc4.a;
            o0jVarY.t = i53.A(t26Var, ji8.a.x, null, new tf1(o0jVarY, ja3Var, (byte) 21), 2);
            o0jVarY.q = null;
        }
    }

    @Override // defpackage.gad
    public final void start() {
        ss7 ss7Var = this.v;
        if (ss7Var != null) {
            ss7Var.a(this);
        }
        l0j l0jVar = this.u;
        if ((l0jVar instanceof ms7) && ss7Var != null) {
            ms7 ms7Var = (ms7) l0jVar;
            ss7Var.f(ms7Var);
            ss7Var.a(ms7Var);
        }
        o0j o0jVarY = rqh.y(l0jVar.getView());
        n0j n0jVar = o0jVarY.u;
        if (n0jVar != null) {
            n0jVar.e();
        }
        o0jVarY.u = this;
    }
}
