package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class in7 implements zl7 {
    public final do7 a;

    public in7(do7 do7Var) {
        this.a = do7Var;
    }

    @Override // defpackage.zl7
    public final boolean a() {
        return !this.a.h().n.isEmpty();
    }

    @Override // defpackage.zl7
    public final int b() {
        return this.a.h().q;
    }

    @Override // defpackage.zl7
    public final int c() {
        return Math.min(b() - 1, ((xn7) ql2.S0(this.a.h().n)).a);
    }

    @Override // defpackage.zl7
    public final int d() {
        int i;
        do7 do7Var = this.a;
        if (do7Var.h().n.isEmpty()) {
            return 0;
        }
        int iH = yg7.H(do7Var.h());
        int iN0 = xg7.N0(do7Var.h());
        if (iN0 == 0 || (i = iH / iN0) < 1) {
            return 1;
        }
        return i;
    }

    @Override // defpackage.zl7
    public final int e() {
        return Math.max(0, ((c4b) this.a.d.b).h());
    }
}
