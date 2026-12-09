package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hne implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ sre t;
    public final /* synthetic */ id5 u;

    public /* synthetic */ hne(sre sreVar, id5 id5Var) {
        this.t = sreVar;
        this.u = id5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        sre sreVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var, 54);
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
                    tl8.P(akd.y, uu5Var, xhdVarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    v76.d(Boolean.valueOf(sreVar.d), null, this.u, "chip-icon", ul8.N(217146853, new old(sreVar, (byte) 4), uu5Var), uu5Var, 27648, 2);
                    r4h.b(ual.d0(sreVar.b, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, h7e.h0(uu5Var), uu5Var, 0, 24960, 110590);
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                a7e.i0(sreVar, this.u, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ hne(sre sreVar, id5 id5Var, int i) {
        this.t = sreVar;
        this.u = id5Var;
    }
}
