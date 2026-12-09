package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t6e implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fgd t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ hgd w;
    public final /* synthetic */ qt5 x;

    public /* synthetic */ t6e(fgd fgdVar, boolean z, boolean z2, hgd hgdVar, qt5 qt5Var, byte b) {
        this.q = b;
        this.t = fgdVar;
        this.u = z;
        this.v = z2;
        this.w = hgdVar;
        this.x = qt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        qt5 qt5Var = this.x;
        fgd fgdVar = this.t;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                ((Number) obj3).intValue();
                uu5Var.i0(-1525724089);
                Object objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = tb2.h(uu5Var);
                }
                c3a c3aVar = (c3a) objT;
                sr9 sr9VarK = pz6.a(pr9Var, c3aVar, fgdVar).K(new r6e(this.u, c3aVar, null, false, this.v, this.w, (et5) qt5Var));
                uu5Var.r(false);
                return sr9VarK;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                ((Number) obj3).intValue();
                uu5Var2.i0(-1525724089);
                Object objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = tb2.h(uu5Var2);
                }
                c3a c3aVar2 = (c3a) objT2;
                sr9 sr9VarK2 = pz6.a(pr9Var, c3aVar2, fgdVar).K(new moh(this.u, c3aVar2, null, false, this.v, this.w, (gt5) qt5Var));
                uu5Var2.r(false);
                return sr9VarK2;
        }
    }
}
