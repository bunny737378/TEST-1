package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f42 extends a42 {
    public final vt5 w;

    public f42(vt5 vt5Var, rg5 rg5Var, yb3 yb3Var, int i, hp1 hp1Var) {
        super(rg5Var, yb3Var, i, hp1Var);
        this.w = vt5Var;
    }

    @Override // defpackage.u32
    public final u32 f(yb3 yb3Var, int i, hp1 hp1Var) {
        return new f42(this.w, this.v, yb3Var, i, hp1Var);
    }

    @Override // defpackage.a42
    public final Object i(sg5 sg5Var, ja3 ja3Var) {
        Object objQ = bv3.q(ja3Var, new c42(this, sg5Var, null));
        return objQ == jc3.q ? objQ : woi.a;
    }
}
