package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class po2 implements vx5 {
    public final vx5 a;
    public final vx5 b;

    public po2(vx5 vx5Var, vx5 vx5Var2) {
        this.a = vx5Var;
        this.b = vx5Var2;
    }

    @Override // defpackage.vx5
    public final Object a(ut5 ut5Var, Object obj) {
        return this.b.a(ut5Var, this.a.a(ut5Var, obj));
    }

    @Override // defpackage.vx5
    public final boolean b(gt5 gt5Var) {
        return this.a.b(gt5Var) || this.b.b(gt5Var);
    }

    @Override // defpackage.vx5
    public final boolean c(et6 et6Var) {
        return this.a.c(et6Var) && this.b.c(et6Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof po2)) {
            return false;
        }
        po2 po2Var = (po2) obj;
        return this.a.equals(po2Var.a) && e77.i(this.b, po2Var.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("["), (String) a(new oo2((byte) 0), ""), ']');
    }
}
