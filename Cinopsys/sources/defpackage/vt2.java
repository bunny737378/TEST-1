package defpackage;

import android.content.Context;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vt2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ oei t;

    public /* synthetic */ vt2(oei oeiVar, int i) {
        this.q = (byte) 2;
        this.t = oeiVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        String strA;
        String str;
        String str2;
        byte b = this.q;
        String upperCase = "U";
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        oei oeiVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    strA = oeiVar != null ? oeiVar.a() : null;
                    if (strA == null || strA.length() == 0) {
                        uu5Var.i0(-913202166);
                        sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                        wa9 wa9VarC = tn1.c(xe8.y, false);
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
                        if (oeiVar != null && (str = oeiVar.a) != null) {
                            upperCase = xcg.x1(1, str).toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                        }
                        r4h.b(upperCase, null, ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.o, uu5Var, 0, 0, 131066);
                        uu5Var.r(true);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-913821329);
                        hv6 hv6Var = new hv6((Context) uu5Var.k(st.b));
                        hv6Var.c = strA;
                        qgl.a(hv6Var.a(), oeiVar.b(), dtk.g(ttf.d(pr9Var, 1.0f), khd.a), s73.a, uu5Var, 1572864, 1976);
                        uu5Var.r(false);
                    }
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    strA = oeiVar != null ? oeiVar.a() : null;
                    if (strA == null || strA.length() == 0) {
                        uu5Var2.i0(-84187845);
                        sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                        wa9 wa9VarC2 = tn1.c(xe8.y, false);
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
                        if (oeiVar != null && (str2 = oeiVar.a) != null) {
                            upperCase = xcg.x1(1, str2).toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                        }
                        r4h.b(upperCase, null, ((hc2) uu5Var2.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.m, uu5Var2, 0, 0, 131066);
                        uu5Var2.r(true);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-84632416);
                        hv6 hv6Var2 = new hv6((Context) uu5Var2.k(st.b));
                        hv6Var2.c = strA;
                        qgl.a(hv6Var2.a(), oeiVar.b(), dtk.g(ttf.d(pr9Var, 1.0f), khd.a), s73.a, uu5Var2, 1572864, 1976);
                        uu5Var2.r(false);
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                cz1.i(oeiVar, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ vt2(oei oeiVar, byte b) {
        this.q = b;
        this.t = oeiVar;
    }
}
