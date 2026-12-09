package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class noh implements vt5 {
    public final /* synthetic */ fgd q;
    public final /* synthetic */ poh t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ hgd v;

    public noh(fgd fgdVar, poh pohVar, boolean z, hgd hgdVar, y82 y82Var) {
        this.q = fgdVar;
        this.t = pohVar;
        this.u = z;
        this.v = hgdVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        ((Number) obj3).intValue();
        uu5Var.i0(-1525724089);
        Object objT = uu5Var.T();
        if (objT == a13.a) {
            objT = tb2.h(uu5Var);
        }
        c3a c3aVar = (c3a) objT;
        sr9 sr9VarK = pz6.a(pr9.q, c3aVar, this.q).K(new aii(this.t, c3aVar, null, false, this.u, this.v, null));
        uu5Var.r(false);
        return sr9VarK;
    }
}
