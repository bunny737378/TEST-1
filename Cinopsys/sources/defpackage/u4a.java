package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class u4a implements ey1, u0j {
    public final fy1 q;
    public final /* synthetic */ v4a t;

    public u4a(v4a v4aVar, fy1 fy1Var) {
        this.t = v4aVar;
        this.q = fy1Var;
    }

    @Override // defpackage.ey1
    public final void D(Object obj) throws mc4 {
        this.q.D(obj);
    }

    @Override // defpackage.ey1
    public final boolean a(Throwable th) {
        return this.q.a(th);
    }

    @Override // defpackage.u0j
    public final void b(r5e r5eVar, int i) {
        this.q.b(r5eVar, i);
    }

    @Override // defpackage.ey1
    public final boolean c() {
        return this.q.v() instanceof yca;
    }

    @Override // defpackage.ja3
    public final void f(Object obj) {
        this.q.f(obj);
    }

    @Override // defpackage.ey1
    public final mu5 h(Object obj, vt5 vt5Var) {
        v4a v4aVar = this.t;
        gv0 gv0Var = new gv0(v4aVar, this);
        mu5 mu5VarI = this.q.I((woi) obj, gv0Var);
        if (mu5VarI != null) {
            v4a.A.set(v4aVar, null);
        }
        return mu5VarI;
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        return this.q.w;
    }

    @Override // defpackage.ey1
    public final void u(Object obj, vt5 vt5Var) throws mc4 {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v4a.A;
        v4a v4aVar = this.t;
        atomicReferenceFieldUpdater.set(v4aVar, null);
        pn6 pn6Var = new pn6(v4aVar, this, (byte) 12);
        fy1 fy1Var = this.q;
        fy1Var.F((woi) obj, fy1Var.u, new gv0((Object) pn6Var, (byte) 2));
    }
}
