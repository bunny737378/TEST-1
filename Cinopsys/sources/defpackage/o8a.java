package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o8a extends syf {
    public final gt5 e;
    public final syf f;

    public o8a(long j, wyf wyfVar, gt5 gt5Var, syf syfVar) {
        super(j, wyfVar);
        this.e = gt5Var;
        this.f = syfVar;
        syfVar.k();
    }

    @Override // defpackage.syf
    public final void c() {
        syf syfVar = this.f;
        if (this.c) {
            return;
        }
        if (this.b != syfVar.g()) {
            a();
        }
        syfVar.l();
        this.c = true;
        synchronized (xyf.d) {
            o();
        }
    }

    @Override // defpackage.syf
    public final gt5 e() {
        return this.e;
    }

    @Override // defpackage.syf
    public final boolean f() {
        return true;
    }

    @Override // defpackage.syf
    public final syf u(gt5 gt5Var) {
        return new o8a(this.b, this.a, xyf.i(gt5Var, this.e, true), this.f);
    }
}
