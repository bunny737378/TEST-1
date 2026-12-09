package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g2e implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ int w;
    public final /* synthetic */ Object x;

    public /* synthetic */ g2e(et5 et5Var, sr9 sr9Var, boolean z, int i, boolean z2) {
        this.v = et5Var;
        this.x = sr9Var;
        this.t = z;
        this.w = i;
        this.u = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        final int i = this.w;
        Object obj3 = this.x;
        switch (b) {
            case 0:
                sr9 sr9Var = (sr9) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                    s1b s1bVar = qr1.a;
                    zk4 zk4Var = sl8.a;
                    jq1 jq1VarB = qr1.b(((pl8) uu5Var.k(zk4Var)).a.w, ((pl8) uu5Var.k(zk4Var)).a.x, 0L, 0L, uu5Var, 12);
                    final boolean z = this.u;
                    rpe.j(this.v, sr9Var, this.t, z3gVar, jq1VarB, null, null, null, null, ul8.N(31665449, new vt5() { // from class: i1e
                        @Override // defpackage.vt5
                        public final Object g(Object obj4, Object obj5, Object obj6) {
                            yhd yhdVar = (yhd) obj4;
                            uu5 uu5Var2 = (uu5) obj5;
                            int iIntValue2 = ((Integer) obj6).intValue();
                            yhdVar.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= uu5Var2.g(yhdVar) ? 4 : 2;
                            }
                            if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                o2e.g(yhdVar, i, z, uu5Var2, iIntValue2 & 14);
                            } else {
                                uu5Var2.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, 805306368, 480);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                a7e.t0((boe) obj3, this.t, this.u, this.v, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ g2e(boe boeVar, boolean z, boolean z2, et5 et5Var, int i) {
        this.x = boeVar;
        this.t = z;
        this.u = z2;
        this.v = et5Var;
        this.w = i;
    }
}
