package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v81 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ long t;
    public final /* synthetic */ long u;
    public final /* synthetic */ Object v;

    public /* synthetic */ v81(long j, nz1 nz1Var, long j2) {
        this.t = j;
        this.v = nz1Var;
        this.u = j2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        int i;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                wpa.c((sr9) obj3, this.t, this.u, (uu5) obj, nal.K(1));
                return woiVar;
            default:
                nz1 nz1Var = (nz1) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                    return woiVar;
                }
                xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var, 54);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                pr9 pr9Var = pr9.q;
                sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                u03.d.getClass();
                uu5Var.m0();
                boolean z = uu5Var.T;
                za7 za7Var = ci7.l0;
                if (z) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00 e00Var = akd.y;
                tl8.P(e00Var, uu5Var, xhdVarA);
                e00 e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00 e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var, numValueOf);
                tl8.K(uu5Var);
                e00 e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var, sr9VarF0);
                sr9 sr9VarP = ttf.p(pr9Var, 20.0f);
                jhd jhdVar = khd.a;
                sr9 sr9VarD = ual.d(v76.w(dtk.g(sr9VarP, jhdVar), this.t, qt.e), 1.0f, ((pl8) uu5Var.k(sl8.a)).a.B, jhdVar);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarD);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC);
                tl8.P(e00Var2, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF1);
                long jY = ((w04) uu5Var.k(x13.e)).y(9.0f);
                kkb kkbVar = new kkb();
                vu7.a(0.5f);
                r4h.b("Aa", null, this.u, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new t5h(0L, jY, null, null, null, 0L, 0L, 0, 0, jY, kkbVar, new yu7(0.5f, 17, 0), 0, 15073277), uu5Var, 6, 0, 131066);
                uu5Var.r(true);
                int iOrdinal = nz1Var.ordinal();
                if (iOrdinal == 0) {
                    i = R.string.settings_theme_light;
                } else if (iOrdinal == 1) {
                    i = R.string.settings_theme_dark;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    i = R.string.share_card_screen_theme_amoled;
                }
                r4h.b(ual.d0(i, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, h7e.h0(uu5Var), uu5Var, 0, 24960, 110590);
                uu5Var.r(true);
                return woiVar;
        }
    }

    public /* synthetic */ v81(sr9 sr9Var, long j, long j2, int i) {
        this.v = sr9Var;
        this.t = j;
        this.u = j2;
    }
}
