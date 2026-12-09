package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rg2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Float t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ hf5 v;
    public final /* synthetic */ d17 w;
    public final /* synthetic */ String x;

    public /* synthetic */ rg2(Float f, boolean z, hf5 hf5Var, d17 d17Var, String str, byte b) {
        this.q = b;
        this.t = f;
        this.u = z;
        this.v = hf5Var;
        this.w = d17Var;
        this.x = str;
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
                    g9h.b(ul8.N(-1852034520, new rg2(this.t, this.u, this.v, this.w, this.x, (byte) 1), uu5Var), uu5Var, 6);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), xe8.E, uu5Var2, 54);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9.q);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, xhdVarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    Float f = this.t;
                    hf5 hf5Var = this.v;
                    d17 d17Var = this.w;
                    if (f != null) {
                        uu5Var2.i0(-1292235377);
                        boolean z = this.u;
                        fke.j(f.floatValue(), ((hf5Var.c ? 30 : 36) * (z ? 1.45f : 1.0f)) + 0.0f, d17Var, z, uu5Var2, 0);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-1292066830);
                        fke.l(hf5Var.c ? 30 : 36, d17Var.a, uu5Var2, 0);
                        uu5Var2.r(false);
                    }
                    leg.H(ch2.q(this.x, d17Var, 48), null, ch2.r(d17Var), null, 0, false, 0, 0, null, null, uu5Var2, 0, 0, 2042);
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }
}
