package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dn4 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ dn4(cz2 cz2Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = cz2Var;
        this.u = e4aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        do2 do2Var = do2.a;
        za7 za7Var = ci7.l0;
        e4a e4aVar = this.u;
        cz2 cz2Var = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    sr9 sr9VarC0 = bf3.c0(ttf.j(pr9.q, 0.0f, in4.b, 1), bf3.a0(uu5Var), true);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarC0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    Object objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = new l94(e4aVar, (byte) 12);
                        uu5Var.t0(objT);
                    }
                    cz2Var.n(do2Var, (et5) objT, uu5Var, 54);
                    uu5Var.r(true);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    sr9 sr9VarJ0 = leg.J0(pr9.q, 56.0f, 0.0f, 16.0f, 8.0f, 2);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA2);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    Object objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = new atd(e4aVar, (byte) 21);
                        uu5Var2.t0(objT2);
                    }
                    cz2Var.n(do2Var, (et5) objT2, uu5Var2, 54);
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }
}
