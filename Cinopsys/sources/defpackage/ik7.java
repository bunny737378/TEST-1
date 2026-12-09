package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ik7 implements cl7, xu1 {
    public final /* synthetic */ p1a a;
    public final j27 b = new j27((byte) 17, false);

    public ik7(ix3 ix3Var) {
        this.a = dbg.j(ix3Var, 6);
    }

    @Override // defpackage.cl7
    public final void b(wm7 wm7Var, int i) {
        int i2 = wm7Var.a;
        if (i2 == -1) {
            i2 = 2;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            wm7Var.a(i + i3);
        }
    }

    @Override // defpackage.xu1
    public final int[] c() {
        return this.a.l;
    }

    @Override // defpackage.xu1
    public final int[] d() {
        return this.a.k;
    }

    @Override // defpackage.cl7
    public final void e(bl7 bl7Var, xk7 xk7Var) {
        j27 j27Var = this.b;
        j27Var.t = xk7Var;
        j27Var.u = bl7Var;
        this.a.k(j27Var);
    }

    @Override // defpackage.xu1
    public final boolean f() {
        return this.a.f();
    }

    @Override // defpackage.cl7
    public final void g(bl7 bl7Var, float f, xk7 xk7Var) {
        j27 j27Var = this.b;
        j27Var.t = xk7Var;
        j27Var.u = bl7Var;
        this.a.j(j27Var, f);
    }

    @Override // defpackage.xu1
    public final void h() {
        this.a.h();
    }

    @Override // defpackage.xu1
    public final void a() {
    }
}
