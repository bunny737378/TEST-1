package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class oyc implements l5g, rg5, gu5 {
    private final u97 job;
    public final /* synthetic */ n5g q;

    public oyc(n5g n5gVar, p4g p4gVar) {
        this.q = n5gVar;
        this.job = p4gVar;
    }

    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        this.q.a(sg5Var, ja3Var);
        return jc3.q;
    }

    @Override // defpackage.gu5
    public final rg5 b(yb3 yb3Var, int i, hp1 hp1Var) {
        return (((i < 0 || i >= 2) && i != -2) || hp1Var != hp1.t) ? soe.b(this, yb3Var, i, hp1Var) : this;
    }

    @Override // defpackage.l5g
    public final Object getValue() {
        return this.q.getValue();
    }
}
