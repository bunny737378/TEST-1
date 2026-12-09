package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nc5 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ long u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ nc5(String str, long j, e4a e4aVar, byte b) {
        this.q = b;
        this.t = str;
        this.u = j;
        this.v = e4aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        uu5 uu5Var2;
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        e4a e4aVar = this.v;
        switch (b) {
            case 0:
                ut5 ut5Var = (ut5) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ut5Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var3.i(ut5Var) ? 4 : 2;
                }
                int i = iIntValue;
                if (!uu5Var3.Y(i & 1, (i & 19) != 18)) {
                    uu5Var3.b0();
                } else {
                    wa9 wa9VarC = tn1.c(xe8.x, false);
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, pr9Var);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(et5Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, wa9VarC);
                    tl8.P(akd.x, uu5Var3, scbVarM);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                    if (((c4h) e4aVar.getValue()).a.t.length() == 0) {
                        uu5Var3.i0(-1927176458);
                        r4h.b(this.t, null, this.u, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(sl8.a)).b.k, uu5Var3, 0, 0, 131066);
                        uu5 uu5Var4 = uu5Var3;
                        uu5Var4.r(false);
                        uu5Var = uu5Var4;
                    } else {
                        uu5 uu5Var5 = uu5Var3;
                        uu5Var5.i0(-1926957629);
                        uu5Var5.r(false);
                        uu5Var = uu5Var5;
                    }
                    ut5Var.p(uu5Var, Integer.valueOf(i & 14));
                    uu5Var.r(true);
                }
                break;
            default:
                ut5 ut5Var2 = (ut5) obj;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ut5Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var6.i(ut5Var2) ? 4 : 2;
                }
                int i2 = iIntValue2;
                if (!uu5Var6.Y(i2 & 1, (i2 & 19) != 18)) {
                    uu5Var6.b0();
                } else {
                    wa9 wa9VarC2 = tn1.c(xe8.x, false);
                    int iHashCode2 = Long.hashCode(uu5Var6.U);
                    scb scbVarM2 = uu5Var6.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var6, pr9Var);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(et5Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(akd.y, uu5Var6, wa9VarC2);
                    tl8.P(akd.x, uu5Var6, scbVarM2);
                    tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var6);
                    tl8.P(akd.w, uu5Var6, sr9VarF1);
                    if (((c4h) e4aVar.getValue()).a.t.length() == 0) {
                        uu5Var6.i0(795701818);
                        r4h.b(this.t, null, this.u, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var6.k(sl8.a)).b.k, uu5Var6, 0, 0, 131066);
                        uu5 uu5Var7 = uu5Var6;
                        uu5Var7.r(false);
                        uu5Var2 = uu5Var7;
                    } else {
                        uu5 uu5Var8 = uu5Var6;
                        uu5Var8.i0(795920647);
                        uu5Var8.r(false);
                        uu5Var2 = uu5Var8;
                    }
                    ut5Var2.p(uu5Var2, Integer.valueOf(i2 & 14));
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }
}
