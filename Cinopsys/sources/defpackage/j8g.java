package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j8g implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ t8g u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ j8g(List list, t8g t8gVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = t8gVar;
        this.v = gt5Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        List list = this.t;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    e9g e9gVar = (e9g) list.get(iIntValue);
                    uu5Var.i0(-1050041325);
                    h9g.l(e9gVar, this.u, this.v, ttf.t(pr9Var, 116.0f), uu5Var, 3072, 0);
                    uu5Var.r(false);
                }
                break;
            default:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var2.g(rl7Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    sa2 sa2Var = (sa2) list.get(iIntValue3);
                    uu5Var2.i0(1080010925);
                    sr9 sr9VarT = ttf.t(pr9Var, 116.0f);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarT);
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
                    h9g.l(sa2Var.a, this.u, this.v, ttf.f(pr9Var, 1.0f), uu5Var2, 3072, 0);
                    String str = sa2Var.b;
                    if (str == null) {
                        uu5Var2.i0(-523028437);
                    } else {
                        uu5Var2.i0(-523028436);
                        s6e.c(str, sa2Var.c, this.u, yn1.a.b(pr9Var), uu5Var2, 0);
                    }
                    uu5Var2.r(false);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
