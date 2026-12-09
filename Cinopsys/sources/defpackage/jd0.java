package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jd0 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ jd0(cz2 cz2Var, et5 et5Var, boolean z) {
        this.t = z;
        this.u = cz2Var;
        this.v = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        cz2 cz2Var = this.u;
        boolean z = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hoe.u(z, et5Var, cz2Var, (uu5) obj, nal.K(385));
                break;
            default:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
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
                    cz2 cz2VarN = ul8.N(-1980894616, new x10((byte) 8, z), uu5Var);
                    cz2 cz2VarN2 = ul8.N(946381418, new a6(et5Var, (byte) 13), uu5Var);
                    s1b s1bVar = nqh.a;
                    v60.b(cz2VarN, null, cz2VarN2, null, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var.k(sl8.a)).a.n, uu5Var, 62), uu5Var), null, uu5Var, 390, 442);
                    if (z) {
                        bvc.r(uu5Var, 1030286444, 6, cz2Var, uu5Var);
                    } else {
                        uu5Var.i0(1874116382);
                    }
                    uu5Var.r(false);
                    uu5Var.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ jd0(boolean z, et5 et5Var, cz2 cz2Var, int i) {
        this.t = z;
        this.v = et5Var;
        this.u = cz2Var;
    }
}
