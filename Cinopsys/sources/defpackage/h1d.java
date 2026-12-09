package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h1d implements wb3 {
    public final i1d q;

    public h1d(i1d i1dVar) {
        this.q = i1dVar;
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.yb3
    public final /* bridge */ yb3 E(xb3 xb3Var) {
        return i53.D(this, xb3Var);
    }

    @Override // defpackage.yb3
    public final /* bridge */ yb3 O(yb3 yb3Var) {
        return i53.G(this, yb3Var);
    }

    @Override // defpackage.yb3
    public final /* bridge */ wb3 R(xb3 xb3Var) {
        return i53.u(this, xb3Var);
    }

    @Override // defpackage.wb3
    public final xb3 getKey() {
        return this.q;
    }
}
