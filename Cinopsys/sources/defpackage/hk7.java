package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hk7 implements zl7 {
    public final ml7 a;

    public hk7(ml7 ml7Var) {
        this.a = ml7Var;
    }

    @Override // defpackage.zl7
    public final boolean a() {
        return !this.a.h().p.isEmpty();
    }

    @Override // defpackage.zl7
    public final int b() {
        return this.a.h().s;
    }

    @Override // defpackage.zl7
    public final int c() {
        return ((yk7) ql2.S0(this.a.h().p)).a;
    }

    @Override // defpackage.zl7
    public final int d() {
        int i;
        ml7 ml7Var = this.a;
        if (ml7Var.h().p.isEmpty()) {
            return 0;
        }
        int iT = uh7.T(ml7Var.h());
        int iB0 = k2a.b0(ml7Var.h());
        if (iB0 == 0 || (i = iT / iB0) < 1) {
            return 1;
        }
        return i;
    }

    @Override // defpackage.zl7
    public final int e() {
        return ((c4b) this.a.c.b).h();
    }
}
