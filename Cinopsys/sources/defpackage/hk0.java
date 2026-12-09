package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hk0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ jw6 t;
    public final /* synthetic */ String u;

    public /* synthetic */ hk0(jw6 jw6Var, String str, int i) {
        this.q = (byte) 2;
        this.t = jw6Var;
        this.u = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    rs6.a(this.t, this.u, null, 0L, uu5Var, 0, 12);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    rs6.a(this.t, this.u, null, 0L, uu5Var2, 0, 12);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                uh7.f(this.t, this.u, (uu5) obj, nal.K(1));
                break;
            default:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, pr9Var);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(ci7.l0);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, xhdVarA);
                    tl8.P(akd.x, uu5Var3, scbVarM);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                    rs6.a(this.t, null, null, ((hc2) uu5Var3.k(p6h.g)).i, uu5Var3, 48, 4);
                    zk4 zk4Var = sl8.a;
                    r4h.b(this.u, leg.J0(pr9Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), ((pl8) uu5Var3.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var3.k(zk4Var)).b.g, uu5Var3, 1572912, 24960, 110520);
                    uu5Var3.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ hk0(jw6 jw6Var, String str, byte b) {
        this.q = b;
        this.t = jw6Var;
        this.u = str;
    }
}
