package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cy9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ qh9 u;
    public final /* synthetic */ ea6 v;
    public final /* synthetic */ String w;

    public /* synthetic */ cy9(String str, qh9 qh9Var, ea6 ea6Var, String str2, byte b) {
        this.q = b;
        this.t = str;
        this.u = qh9Var;
        this.v = ea6Var;
        this.w = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        uu5 uu5Var;
        uu5 uu5Var2;
        byte b = this.q;
        woi woiVar = woi.a;
        za7 za7Var = ci7.l0;
        String str = this.w;
        ea6 ea6Var = this.v;
        qh9 qh9Var = this.u;
        String str2 = this.t;
        pr9 pr9Var = pr9.q;
        switch (b) {
            case 0:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    if (str2 == null) {
                        uu5Var3.i0(-1982740128);
                        uu5Var3.r(false);
                        uu5Var = uu5Var3;
                    } else {
                        uu5Var3.i0(-1982740127);
                        hv6 hv6Var = new hv6((Context) uu5Var3.k(st.b));
                        hv6Var.c = str2;
                        qgl.a(hv6Var.a(), qh9Var.c, d26.B(ttf.d(pr9Var, 1.0f), ea6Var, 0.0f, 6), s73.a, uu5Var3, 1573248, 1976);
                        uu5Var = uu5Var3;
                        uu5Var.r(false);
                    }
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    if (str == null) {
                        uu5Var.i0(1795475665);
                    } else {
                        uu5Var.i0(1795475666);
                        tk1.a(str, ea6Var, uu5Var, 390);
                    }
                    uu5Var.r(false);
                    uu5Var.r(true);
                }
                break;
            default:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    if (str2 == null) {
                        uu5Var4.i0(-654822988);
                        uu5Var4.r(false);
                        uu5Var2 = uu5Var4;
                    } else {
                        uu5Var4.i0(-654822987);
                        hv6 hv6Var2 = new hv6((Context) uu5Var4.k(st.b));
                        hv6Var2.c = str2;
                        qgl.a(hv6Var2.a(), qh9Var.c, d26.B(ttf.d(pr9Var, 1.0f), ea6Var, 0.0f, 6), s73.a, uu5Var4, 1573248, 1976);
                        uu5Var2 = uu5Var4;
                        uu5Var2.r(false);
                    }
                    sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC2 = tn1.c(xe8.u, false);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarD2);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC2);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    if (str == null) {
                        uu5Var2.i0(147715832);
                    } else {
                        uu5Var2.i0(147715833);
                        tk1.a(str, ea6Var, uu5Var2, 390);
                    }
                    uu5Var2.r(false);
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }
}
