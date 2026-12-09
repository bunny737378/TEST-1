package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class igi implements d5g {
    public final ngi q;
    public gt5 t;
    public gt5 u;
    public final /* synthetic */ jgi v;

    public igi(jgi jgiVar, ngi ngiVar, gt5 gt5Var, gt5 gt5Var2) {
        this.v = jgiVar;
        this.q = ngiVar;
        this.t = gt5Var;
        this.u = gt5Var2;
    }

    public final void b(lgi lgiVar, Object obj, j30 j30Var) {
        Object objJ = this.u.j(lgiVar.d());
        boolean zH = this.v.c.h();
        ngi ngiVar = this.q;
        if (zH) {
            ngiVar.g(this.u.j(lgiVar.b()), objJ, (id5) this.t.j(lgiVar));
        } else {
            ngiVar.h(objJ, (id5) this.t.j(lgiVar), obj, j30Var);
        }
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        b(this.v.c.f(), null, null);
        return this.q.B.getValue();
    }
}
