package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lu0 extends wr9 {
    public ku0 q;
    public sv2 t;

    @Override // defpackage.wr9
    public final rr9 b() {
        return new ku0(this);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final Object g(ja3 ja3Var) throws Throwable {
        sv2 sv2VarA = this.t;
        if (sv2VarA == null) {
            sv2VarA = e77.a();
            this.t = sv2VarA;
            ku0 ku0Var = this.q;
            if (ku0Var != null && ku0Var.F) {
                ku0Var.G = k2a.P(ku0Var, new ju0((Object) ku0Var, (Object) ku0Var.H, (byte) 0));
            }
        }
        Object objC = sv2VarA.C(ja3Var);
        return objC == jc3.q ? objC : woi.a;
    }

    public final int hashCode() {
        return 234;
    }
}
