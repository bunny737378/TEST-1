package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c20 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ zz t;

    public /* synthetic */ c20(zz zzVar, byte b) {
        this.q = b;
        this.t = zzVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        zz zzVar = this.t;
        switch (b) {
            case 0:
                jw6 jw6Var = (jw6) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                jw6Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(jw6Var) ? 4 : 2;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    uu5Var.b0();
                } else {
                    rs6.a(jw6Var, null, ttf.p(pr9Var, 18.0f), ((wl2) zzVar.getValue()).a, uu5Var, (iIntValue & 14) | 48, 0);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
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
                    rs6.a(ez1.t(), null, ttf.p(pr9Var, 18.0f), ((wl2) zzVar.getValue()).a, uu5Var2, 48, 0);
                    ayc.k(uu5Var2, ttf.t(pr9Var, 4.0f));
                    uu5Var2.r(true);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var3.h(zBooleanValue) ? 4 : 2;
                }
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    uu5Var3.b0();
                } else {
                    rs6.a(zBooleanValue ? gq4.S() : lt4.B(), null, ttf.p(pr9Var, 14.0f), ((wl2) zzVar.getValue()).a, uu5Var3, 48, 0);
                }
                break;
        }
        return woiVar;
    }
}
