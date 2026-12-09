package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pcd extends x97 {
    public final z97 y;

    public pcd(z97 z97Var) {
        this.y = z97Var;
    }

    @Override // defpackage.x97
    public final boolean m() {
        return false;
    }

    @Override // defpackage.x97
    public final void n(Throwable th) {
        Object objA0 = l().a0();
        boolean z = objA0 instanceof vv2;
        z97 z97Var = this.y;
        if (z) {
            z97Var.f(d26.q(((vv2) objA0).a));
        } else {
            z97Var.f(ea7.a(objA0));
        }
    }
}
