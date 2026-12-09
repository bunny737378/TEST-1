package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qh2 implements vt5 {
    public final /* synthetic */ tz6 q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ hgd u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ String w;
    public final /* synthetic */ et5 x;

    public qh2(tz6 tz6Var, boolean z, hgd hgdVar, et5 et5Var, String str, et5 et5Var2) {
        this.q = tz6Var;
        this.t = z;
        this.u = hgdVar;
        this.v = et5Var;
        this.w = str;
        this.x = et5Var2;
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
        sr9 sr9VarA = pz6.a(pr9.q, c3aVar, this.q);
        String str = this.w;
        sr9 sr9VarK = sr9VarA.K(new jo2(this.v, this.x, null, c3aVar, this.u, null, str, false, this.t));
        uu5Var.r(false);
        return sr9VarK;
    }
}
