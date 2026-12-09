package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yb implements vt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;

    public /* synthetic */ yb(int i, v2 v2Var) {
        this.t = i;
        this.u = v2Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        int iMin = 1;
        int i = this.t;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                v2 v2Var = (v2) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(ttf.f(pr9.q, 1.0f), 10.0f, 4.0f, 10.0f, 0.0f, 8);
                    Object objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new k5((byte) 21);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarB = a8e.b(sr9VarJ0, true, (gt5) objT);
                    xhd xhdVarA = uhd.a(jn4.g, xe8.D, uu5Var, 6);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    String strD0 = ual.d0(i, uu5Var);
                    zk4 zk4Var = sl8.a;
                    t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
                    zk4 zk4Var2 = p6h.g;
                    r4h.b(strD0, null, ((hc2) uu5Var.k(zk4Var2)).g, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
                    r4h.b(x7g.d(v2Var.b()), null, ((hc2) uu5Var.k(zk4Var2)).g, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.m, uu5Var, 0, 0, 131066);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                return woi.a;
            default:
                Integer num = (Integer) obj2;
                num.intValue();
                ((fl7) obj).getClass();
                int iOrdinal = ((ja4) ((gt5) obj4).j(num)).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        iMin = (i << 1) / 3;
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        ja4.q.getClass();
                        iMin = Math.min(i, 3);
                    }
                }
                return new x56(v76.e(iMin));
        }
    }

    public /* synthetic */ yb(int i, gt5 gt5Var) {
        this.u = gt5Var;
        this.t = i;
    }
}
