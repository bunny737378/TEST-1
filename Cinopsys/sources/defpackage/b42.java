package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b42 extends a42 {
    public b42(rg5 rg5Var, yb3 yb3Var, int i, hp1 hp1Var, int i2) {
        super(rg5Var, (i2 & 2) != 0 ? ip4.q : yb3Var, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? hp1.q : hp1Var);
    }

    @Override // defpackage.u32
    public final u32 f(yb3 yb3Var, int i, hp1 hp1Var) {
        return new b42(this.v, yb3Var, i, hp1Var);
    }

    @Override // defpackage.u32
    public final rg5 g() {
        return this.v;
    }
}
