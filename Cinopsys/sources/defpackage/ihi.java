package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ihi extends d4a {
    public d4a o;
    public boolean p;
    public boolean q;
    public gt5 r;
    public gt5 s;
    public final long t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ihi(d4a d4aVar, gt5 gt5Var, gt5 gt5Var2, boolean z, boolean z2) {
        gt5 gt5VarI;
        gt5 gt5VarE;
        super(0L, wyf.w, null, null);
        hnd hndVar = xyf.a;
        this.o = d4aVar;
        this.p = z;
        this.q = z2;
        this.r = xyf.i(gt5Var, (d4aVar == null || (gt5VarE = d4aVar.e()) == null) ? xyf.k.e : gt5VarE, this.p);
        d4a d4aVar2 = this.o;
        this.s = xyf.j(gt5Var2, (d4aVar2 == null || (gt5VarI = d4aVar2.i()) == null) ? xyf.k.f : gt5VarI);
        this.t = bn1.z();
    }

    @Override // defpackage.d4a
    public final void B(z3a z3aVar) {
        ul8.e0();
        throw null;
    }

    @Override // defpackage.d4a
    public final d4a C(gt5 gt5Var, gt5 gt5Var2) {
        gt5 gt5VarI = xyf.i(gt5Var, this.r, true);
        gt5 gt5VarJ = xyf.j(gt5Var2, this.s);
        return !this.p ? new ihi(D().C(null, gt5VarJ), gt5VarI, gt5VarJ, false, true) : D().C(gt5VarI, gt5VarJ);
    }

    public final d4a D() {
        d4a d4aVar = this.o;
        return d4aVar == null ? xyf.k : d4aVar;
    }

    public final void E(d4a d4aVar, gt5 gt5Var, boolean z, boolean z2) {
        gt5 gt5VarE;
        gt5 gt5VarI;
        this.o = d4aVar;
        if (d4aVar == null || (gt5VarE = d4aVar.e()) == null) {
            gt5VarE = xyf.k.e;
        }
        this.r = xyf.i(gt5Var, gt5VarE, z);
        if (d4aVar == null || (gt5VarI = d4aVar.i()) == null) {
            gt5VarI = xyf.k.f;
        }
        this.s = gt5VarI;
        this.p = z;
        this.q = z2;
        this.c = false;
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void c() {
        d4a d4aVar;
        boolean z = true;
        this.c = true;
        if (this.q && (d4aVar = this.o) != null) {
            d4aVar.c();
        }
        this.o = null;
        this.r = null;
        this.s = null;
        if (this.t == bn1.z()) {
            fsc fscVar = xyf.c;
            fscVar.getClass();
            long jZ = bn1.z();
            if (jZ == g8h.a) {
                if (fscVar.v == null) {
                    fscVar.v = this;
                    return;
                }
                return;
            }
            synchronized (fscVar.u) {
                c8h c8hVar = (c8h) ((AtomicReference) fscVar.t).get();
                int iA = c8hVar.a(jZ);
                if ((iA >= 0 ? c8hVar.c[iA] : null) == null) {
                    int iA2 = c8hVar.a(jZ);
                    if (iA2 < 0) {
                        z = false;
                    } else {
                        c8hVar.c[iA2] = this;
                    }
                    if (!z) {
                        ((AtomicReference) fscVar.t).set(c8hVar.b(jZ, this));
                    }
                }
            }
        }
    }

    @Override // defpackage.syf
    public final wyf d() {
        return D().d();
    }

    @Override // defpackage.d4a, defpackage.syf
    public final gt5 e() {
        return this.r;
    }

    @Override // defpackage.syf
    public final boolean f() {
        return D().f();
    }

    @Override // defpackage.syf
    public final long g() {
        return D().g();
    }

    @Override // defpackage.d4a, defpackage.syf
    public final int h() {
        return D().h();
    }

    @Override // defpackage.d4a, defpackage.syf
    public final gt5 i() {
        return this.s;
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void k() {
        ul8.e0();
        throw null;
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void l() {
        ul8.e0();
        throw null;
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void m() {
        D().m();
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void n(w5g w5gVar) {
        D().n(w5gVar);
    }

    @Override // defpackage.syf
    public final void r(wyf wyfVar) {
        ul8.e0();
        throw null;
    }

    @Override // defpackage.syf
    public final void s(long j) {
        ul8.e0();
        throw null;
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void t(int i) {
        D().t(i);
    }

    @Override // defpackage.d4a, defpackage.syf
    public final syf u(gt5 gt5Var) {
        gt5 gt5VarI = xyf.i(gt5Var, this.r, true);
        return !this.p ? xyf.e(D().u(null), gt5VarI, true) : D().u(gt5VarI);
    }

    @Override // defpackage.d4a
    public final jn4 w() {
        return D().w();
    }

    @Override // defpackage.d4a
    public final z3a x() {
        return D().x();
    }

    @Override // defpackage.d4a
    /* JADX INFO: renamed from: y */
    public final gt5 e() {
        return this.r;
    }
}
