package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m65 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ et5 w;

    public /* synthetic */ m65(boolean z, et5 et5Var, et5 et5Var2, boolean z2) {
        this.t = z;
        this.v = et5Var;
        this.w = et5Var2;
        this.u = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.w;
        et5 et5Var2 = this.v;
        boolean z = this.u;
        boolean z2 = this.t;
        byte b2 = 2;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(pr9.q, 1.0f), 64.0f), z2 ? m26.e : 4.0f, 0.0f, 2);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
                    m26.f(null, ul8.N(1190674485, new k21(et5Var2, (byte) 3), uu5Var), uu5Var, 48, 1);
                    r4h.b(ual.d0(R.string.reorder_items, uu5Var), new xj7(1.0f, true), 0L, null, 0L, null, po5.z, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.h, uu5Var, 1572864, 0, 129980);
                    m26.f(null, ul8.N(1101294764, new lx(b2, et5Var, z), uu5Var), uu5Var, 48, 1);
                    uu5Var.r(true);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else if (!z2) {
                    uu5Var2.i0(-1523513777);
                    a7e.Y(et5Var2, uu5Var2, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1524004414);
                    m26.f(leg.J0(pr9.q, z ? m26.e : 0.0f, 0.0f, 0.0f, 0.0f, 14), ul8.N(-1081092771, new k21(et5Var, (byte) 10), uu5Var2), uu5Var2, 48, 0);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ m65(boolean z, boolean z2, et5 et5Var, et5 et5Var2) {
        this.t = z;
        this.u = z2;
        this.v = et5Var;
        this.w = et5Var2;
    }
}
