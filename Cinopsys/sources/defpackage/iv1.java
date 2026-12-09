package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iv1 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ String t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ String v;
    public final /* synthetic */ String w;

    public /* synthetic */ iv1(String str, String str2, String str3, boolean z) {
        this.t = str;
        this.v = str2;
        this.w = str3;
        this.u = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        za7 za7Var = ci7.l0;
        String str = this.t;
        pr9 pr9Var = pr9.q;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 10.0f, 8.0f);
                    xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var, 54);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    aid aidVar = aid.a;
                    as4.f(0, uu5Var, aidVar.b(1.0f, pr9Var, false), str);
                    zk4 zk4Var = sl8.a;
                    r4h.b(this.v, null, ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 1572864, 27648, 106426);
                    String str2 = this.w;
                    if (str2 != null) {
                        uu5Var.i0(-2057046746);
                        a7e.j0(str2, ((a3g) uu5Var.k(zc8.a)).a, aidVar.b(1.0f, pr9Var, true), ((pl8) uu5Var.k(zk4Var)).b.l, ((pl8) uu5Var.k(zk4Var)).a.s, 1, 2, uu5Var, 1769472, 0);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2056495659);
                        ayc.k(uu5Var, aidVar.b(1.0f, pr9Var, true));
                        uu5Var.r(false);
                    }
                    if (this.u) {
                        uu5Var.i0(-2056375596);
                        r4c.a(ttf.p(pr9Var, 16.0f), ((pl8) uu5Var.k(zk4Var)).a.a, 2.0f, 0L, 0, 0.0f, uu5Var, 390, 56);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2056154070);
                        rs6.a(cs4.K(), null, ttf.p(pr9Var, 18.0f), wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.s), uu5Var, 48, 0);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else if (str == null || str.length() == 0) {
                    uu5Var2.i0(65468979);
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarD);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    zk4 zk4Var2 = sl8.a;
                    t5h t5hVar = ((pl8) uu5Var2.k(zk4Var2)).b.b;
                    r4h.b(this.w, null, wl2.c(0.3f, ((pl8) uu5Var2.k(zk4Var2)).a.q), null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 1572864, 0, 131002);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(65036498);
                    hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                    hv6Var.c = str;
                    z6e.y(hv6Var.a(), this.u, this.v, ttf.d(pr9Var, 1.0f), uu5Var2, 27648);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ iv1(String str, boolean z, String str2, String str3) {
        this.t = str;
        this.u = z;
        this.v = str2;
        this.w = str3;
    }
}
