package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b53 implements wt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;

    public /* synthetic */ b53(wv0 wv0Var, boolean z) {
        this.u = wv0Var;
        this.t = z;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        long jC;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj5 = this.u;
        pr9 pr9Var = pr9.q;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) obj5;
                dtg dtgVar = (dtg) obj2;
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? uu5Var.g(dtgVar) : uu5Var.i(dtgVar) ? 32 : 16;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    uu5Var.b0();
                } else if (dtgVar instanceof ctg) {
                    uu5Var.i0(589850102);
                    hz1.w((ctg) dtgVar, wv0Var, this.t, ttf.f(pr9Var, 1.0f), uu5Var, ((iIntValue >> 3) & 14) | 3072);
                    uu5Var.r(false);
                } else if (dtgVar instanceof btg) {
                    uu5Var.i0(589858691);
                    hz1.u((btg) dtgVar, ttf.f(pr9Var, 1.0f), uu5Var, ((iIntValue >> 3) & 14) | 48);
                    uu5Var.r(false);
                } else {
                    bvc.p(0.0f, 589863736, uu5Var, uu5Var, pr9Var);
                    uu5Var.r(false);
                }
                return woiVar;
            default:
                jw6 jw6Var = (jw6) obj5;
                on3 on3Var = (on3) obj2;
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                on3Var.getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var2.e(on3Var.ordinal()) ? 32 : 16;
                }
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    int iOrdinal = on3Var.ordinal();
                    if (iOrdinal == 0) {
                        uu5Var2.i0(2031339631);
                        if (this.t) {
                            uu5Var2.i0(2031497886);
                            jC = wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.s);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(2031635185);
                            jC = ((pl8) uu5Var2.k(sl8.a)).a.s;
                            uu5Var2.r(false);
                        }
                        rs6.a(jw6Var, null, ttf.p(pr9Var, 24.0f), jC, uu5Var2, 48, 0);
                        uu5Var2.r(false);
                    } else if (iOrdinal == 1) {
                        uu5Var2.i0(2029736311);
                        r4c.a(ttf.p(pr9Var, 24.0f), ((pl8) uu5Var2.k(sl8.a)).a.s, 2.0f, 0L, 0, 0.0f, uu5Var2, 384, 56);
                        uu5Var2.r(false);
                    } else if (iOrdinal == 2) {
                        uu5Var2.i0(2030110729);
                        rs6.a(ez1.t(), null, ttf.p(pr9Var, 24.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 48, 0);
                        uu5Var2.r(false);
                    } else if (iOrdinal == 3) {
                        uu5Var2.i0(2030528206);
                        rs6.a(cz1.f0(), null, ttf.p(pr9Var, 24.0f), ((pl8) uu5Var2.k(sl8.a)).a.w, uu5Var2, 48, 0);
                        uu5Var2.r(false);
                    } else {
                        if (iOrdinal != 4) {
                            throw q8k.g(-1874188341, uu5Var2, false);
                        }
                        uu5Var2.i0(2030941250);
                        jw6 jw6VarJ = cs4.J();
                        float f = r9g.a;
                        rs6.a(jw6VarJ, null, ttf.p(pr9Var, 24.0f), -93458488360960L, uu5Var2, 48, 0);
                        uu5Var2.r(false);
                    }
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ b53(boolean z, jw6 jw6Var) {
        this.t = z;
        this.u = jw6Var;
    }
}
