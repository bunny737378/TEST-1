package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jhi extends syf {
    public final syf e;
    public final boolean f;
    public final boolean g;
    public gt5 h;
    public final long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jhi(syf syfVar, gt5 gt5Var, boolean z, boolean z2) {
        gt5 gt5VarE;
        super(0L, wyf.w);
        hnd hndVar = xyf.a;
        this.e = syfVar;
        this.f = z;
        this.g = z2;
        this.h = xyf.i(gt5Var, (syfVar == null || (gt5VarE = syfVar.e()) == null) ? xyf.k.e : gt5VarE, z);
        this.i = bn1.z();
    }

    @Override // defpackage.syf
    public final void c() {
        syf syfVar;
        this.c = true;
        if (!this.g || (syfVar = this.e) == null) {
            return;
        }
        syfVar.c();
    }

    @Override // defpackage.syf
    public final wyf d() {
        return v().d();
    }

    @Override // defpackage.syf
    public final gt5 e() {
        return this.h;
    }

    @Override // defpackage.syf
    public final boolean f() {
        return v().f();
    }

    @Override // defpackage.syf
    public final long g() {
        return v().g();
    }

    @Override // defpackage.syf
    public final gt5 i() {
        return null;
    }

    @Override // defpackage.syf
    public final void k() {
        ul8.e0();
        throw null;
    }

    @Override // defpackage.syf
    public final void l() {
        ul8.e0();
        throw null;
    }

    @Override // defpackage.syf
    public final void m() {
        v().m();
    }

    @Override // defpackage.syf
    public final void n(w5g w5gVar) {
        v().n(w5gVar);
    }

    @Override // defpackage.syf
    public final syf u(gt5 gt5Var) {
        gt5 gt5VarI = xyf.i(gt5Var, this.h, true);
        return !this.f ? xyf.e(v().u(null), gt5VarI, true) : v().u(gt5VarI);
    }

    public final syf v() {
        syf syfVar = this.e;
        return syfVar == null ? xyf.k : syfVar;
    }
}
