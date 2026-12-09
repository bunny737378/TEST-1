package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fl5 implements vt5 {
    public final /* synthetic */ sk5 q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ sx6 u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ gt5 w;

    public fl5(sk5 sk5Var, gt5 gt5Var, sx6 sx6Var, gt5 gt5Var2, gt5 gt5Var3) {
        this.q = sk5Var;
        this.t = gt5Var;
        this.u = sx6Var;
        this.v = gt5Var2;
        this.w = gt5Var3;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((u20) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            gt5 gt5Var = this.t;
            boolean zG = uu5Var.g(gt5Var);
            sk5 sk5Var = this.q;
            boolean zG2 = zG | uu5Var.g(sk5Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG2 || objT == jy1Var) {
                objT = new el5(gt5Var, sk5Var, (byte) 0);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean zContains = this.u.contains(Long.valueOf(sk5Var.a));
            gt5 gt5Var2 = this.v;
            boolean zG3 = uu5Var.g(gt5Var2) | uu5Var.g(sk5Var);
            Object objT2 = uu5Var.T();
            if (zG3 || objT2 == jy1Var) {
                objT2 = new el5(gt5Var2, sk5Var, (byte) 1);
                uu5Var.t0(objT2);
            }
            et5 et5Var2 = (et5) objT2;
            gt5 gt5Var3 = this.w;
            boolean zG4 = uu5Var.g(gt5Var3) | uu5Var.g(sk5Var);
            Object objT3 = uu5Var.T();
            if (zG4 || objT3 == jy1Var) {
                objT3 = new el5(gt5Var3, sk5Var, (byte) 2);
                uu5Var.t0(objT3);
            }
            cs4.s(sk5Var, et5Var, null, true, zContains, et5Var2, (et5) objT3, null, uu5Var, 3072, 132);
            jz1.l(leg.H0(pr9Var, 16.0f, 0.0f, 2), 0.0f, wl2.c(0.3f, ((pl8) uu5Var.k(sl8.a)).a.B), uu5Var, 6, 2);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
