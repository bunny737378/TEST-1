package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ph2 implements vt5 {
    public final /* synthetic */ tz6 q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ String u;
    public final /* synthetic */ hgd v;
    public final /* synthetic */ et5 w;

    public ph2(tz6 tz6Var, boolean z, String str, hgd hgdVar, et5 et5Var) {
        this.q = tz6Var;
        this.t = z;
        this.u = str;
        this.v = hgdVar;
        this.w = et5Var;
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
        sr9 sr9VarK = pz6.a(pr9.q, c3aVar, this.q).K(new oh2(c3aVar, null, false, this.t, this.u, this.v, this.w));
        uu5Var.r(false);
        return sr9VarK;
    }
}
