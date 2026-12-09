package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nyc extends syf {
    public final gt5 e;
    public int f;

    public nyc(long j, wyf wyfVar, gt5 gt5Var) {
        super(j, wyfVar);
        this.e = gt5Var;
        this.f = 1;
    }

    @Override // defpackage.syf
    public final void c() {
        if (this.c) {
            return;
        }
        l();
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
    public final gt5 i() {
        return null;
    }

    @Override // defpackage.syf
    public final void k() {
        this.f++;
    }

    @Override // defpackage.syf
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
    }

    @Override // defpackage.syf
    public final void n(w5g w5gVar) {
        hnd hndVar = xyf.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.syf
    public final syf u(gt5 gt5Var) {
        xyf.v(this);
        return new o8a(this.b, this.a, xyf.i(gt5Var, this.e, true), this);
    }

    @Override // defpackage.syf
    public final void m() {
    }
}
