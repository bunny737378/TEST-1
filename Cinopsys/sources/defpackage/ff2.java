package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ff2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ jw6 t;

    public /* synthetic */ ff2(jw6 jw6Var, byte b) {
        this.q = b;
        this.t = jw6Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    s1b s1bVar = mh0.a;
                    rs6.a(this.t, null, ttf.p(pr9Var, 18.0f), 0L, uu5Var, 48, 8);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    rs6.a(this.t, null, ttf.p(pr9Var, 18.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 432, 0);
                    uu5Var2.r(true);
                }
                break;
            default:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    rs6.a(this.t, null, null, 0L, uu5Var3, 48, 12);
                }
                break;
        }
        return woiVar;
    }
}
