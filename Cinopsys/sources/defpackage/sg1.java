package defpackage;

import j$.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sg1 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lke t;
    public final /* synthetic */ fz1 u;
    public final /* synthetic */ d17 v;
    public final /* synthetic */ boolean w;

    public /* synthetic */ sg1(lke lkeVar, fz1 fz1Var, d17 d17Var, boolean z, byte b) {
        this.q = b;
        this.t = lkeVar;
        this.u = fz1Var;
        this.v = d17Var;
        this.w = z;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01be  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v41 */
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        uub uubVar;
        d17 d17Var;
        lke lkeVar;
        d17 d17Var2;
        boolean z;
        boolean z2;
        uu5 uu5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        boolean z3 = this.w;
        switch (b) {
            case 0:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                uub uubVar2 = (uub) obj;
                v3g v3gVar = (v3g) obj2;
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                pg1 pg1Var = xe8.G;
                be0 be0Var = jn4.c;
                uubVar2.getClass();
                v3gVar.getClass();
                int i = (iIntValue & 6) == 0 ? ((iIntValue & 8) == 0 ? uu5Var2.g(uubVar2) : uu5Var2.i(uubVar2) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? uu5Var2.g(v3gVar) : uu5Var2.i(v3gVar) ? 32 : 16;
                }
                if (uu5Var2.Y(i & 1, (i & 147) != 146)) {
                    bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                    u03.d.getClass();
                    uu5Var2.m0();
                    int i2 = i;
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var4, uu5Var2, bo2VarA);
                    tl8.P(e00Var3, uu5Var2, scbVarM);
                    tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
                    tl8.P(e00Var, uu5Var2, sr9VarF0);
                    lke lkeVar2 = this.t;
                    cz2 cz2VarO = g9h.o(lkeVar2);
                    Collection collection = lkeVar2.p;
                    fz1 fz1Var = this.u;
                    d17 d17Var3 = this.v;
                    g9h.k(lkeVar2, fz1Var, d17Var3, null, false, cz2VarO, uu5Var2, 0, 24);
                    ayc.k(uu5Var2, ttf.h(pr9Var, g9h.l(lkeVar2.a, v3gVar)));
                    bo2 bo2VarA2 = zn2.a(new ee0(v3gVar.a + 48, true, new ds()), pg1Var, uu5Var2, 0);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var4, uu5Var2, bo2VarA2);
                    tl8.P(e00Var3, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
                    tl8.P(e00Var, uu5Var2, sr9VarF1);
                    String str = lkeVar2.m;
                    if (str == null) {
                        uu5Var2.i0(-8119547);
                        uu5Var2.r(false);
                        uubVar = uubVar2;
                        lkeVar = lkeVar2;
                        d17Var = d17Var3;
                    } else {
                        uu5Var2.i0(-8119546);
                        uubVar = uubVar2;
                        d17Var = d17Var3;
                        lkeVar = lkeVar2;
                        k2g.n(lkeVar, str, d17Var, uubVar, uu5Var2, (i2 << 9) & 7168);
                        uu5Var2.r(false);
                    }
                    if (collection.isEmpty()) {
                        d17Var2 = d17Var;
                        uu5Var2.i0(-7691219);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-8020842);
                        d17 d17Var4 = d17Var;
                        xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), xe8.D, uu5Var2, 6);
                        int iHashCode3 = Long.hashCode(uu5Var2.U);
                        scb scbVarM3 = uu5Var2.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var4, uu5Var2, xhdVarA);
                        tl8.P(e00Var3, uu5Var2, scbVarM3);
                        tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
                        tl8.P(e00Var, uu5Var2, sr9VarF2);
                        uu5Var2.i0(1875117167);
                        Iterator it = ql2.q1(collection, 3).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                pke pkeVar = (pke) it.next();
                                e00 e00Var5 = e00Var2;
                                if (1.0f <= 0.0d) {
                                    h17.a("invalid weight; must be greater than zero");
                                }
                                xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                                bo2 bo2VarA3 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                                Iterator it2 = it;
                                int iHashCode4 = Long.hashCode(uu5Var2.U);
                                scb scbVarM4 = uu5Var2.m();
                                sr9 sr9VarF3 = v7h.f0(uu5Var2, xj7Var);
                                u03.d.getClass();
                                uu5Var2.m0();
                                if (uu5Var2.T) {
                                    uu5Var2.l(za7Var);
                                } else {
                                    uu5Var2.w0();
                                }
                                tl8.P(e00Var4, uu5Var2, bo2VarA3);
                                tl8.P(e00Var3, uu5Var2, scbVarM4);
                                tb2.x(iHashCode4, uu5Var2, e00Var5, uu5Var2);
                                tl8.P(e00Var, uu5Var2, sr9VarF3);
                                d17 d17Var5 = d17Var4;
                                g9h.a(pkeVar, d17Var5, 0.0f, 0, uu5Var2, 0, 12);
                                uu5Var2.r(true);
                                d17Var4 = d17Var5;
                                e00Var2 = e00Var5;
                                it = it2;
                            } else {
                                d17Var2 = d17Var4;
                                uu5Var2.r(false);
                                uu5Var2.i0(1875119997);
                                int iB = ((k0) collection).b();
                                if (iB > 3) {
                                    iB = 3;
                                }
                                int i3 = 3 - iB;
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if (1.0f <= 0.0d) {
                                        h17.a("invalid weight; must be greater than zero");
                                    }
                                    tn1.a(0, uu5Var2, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                                }
                                lra.x(uu5Var2, false, true, false);
                            }
                        }
                    }
                    if (uubVar.d || z3) {
                        uu5Var2.i0(-7127763);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-7540032);
                        if (lkeVar.z.isEmpty()) {
                            z = false;
                            uu5Var2.i0(-7346437);
                            String str2 = lkeVar.u;
                            if (str2 == null) {
                                uu5Var2.i0(-7346438);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(-7346437);
                                Set set = fke.a;
                                leg.I(str2, null, fke.o(new t5h(d17Var2.a, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.y), null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                                z = false;
                                uu5Var2.r(false);
                            }
                            uu5Var2.r(z);
                        } else {
                            uu5Var2.i0(-7491145);
                            z = false;
                            k2g.q(lkeVar, fz1Var, d17Var2, uu5Var2, 0);
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(z);
                    }
                    uu5Var2.r(true);
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                break;
            default:
                uub uubVar3 = (uub) obj;
                v3g v3gVar2 = (v3g) obj2;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                uubVar3.getClass();
                v3gVar2.getClass();
                int i5 = (iIntValue2 & 6) == 0 ? iIntValue2 | (uu5Var3.g(uubVar3) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i5 |= (iIntValue2 & 64) == 0 ? uu5Var3.g(v3gVar2) : uu5Var3.i(v3gVar2) ? 32 : 16;
                }
                if (uu5Var3.Y(i5 & 1, (i5 & 147) != 146)) {
                    be0 be0Var2 = jn4.c;
                    pg1 pg1Var2 = xe8.G;
                    bo2 bo2VarA4 = zn2.a(be0Var2, pg1Var2, uu5Var3, 0);
                    int iHashCode5 = Long.hashCode(uu5Var3.U);
                    scb scbVarM5 = uu5Var3.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var3, pr9Var);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    e00 e00Var6 = akd.y;
                    tl8.P(e00Var6, uu5Var3, bo2VarA4);
                    e00 e00Var7 = akd.x;
                    tl8.P(e00Var7, uu5Var3, scbVarM5);
                    Integer numValueOf = Integer.valueOf(iHashCode5);
                    e00 e00Var8 = akd.z;
                    tl8.P(e00Var8, uu5Var3, numValueOf);
                    tl8.K(uu5Var3);
                    e00 e00Var9 = akd.w;
                    tl8.P(e00Var9, uu5Var3, sr9VarF4);
                    lke lkeVar3 = this.t;
                    cz2 cz2VarO2 = g9h.o(lkeVar3);
                    Collection collection2 = lkeVar3.r;
                    bz1 bz1Var = lkeVar3.a;
                    fz1 fz1Var2 = this.u;
                    d17 d17Var6 = this.v;
                    g9h.k(lkeVar3, fz1Var2, d17Var6, null, false, cz2VarO2, uu5Var3, 0, 24);
                    ayc.k(uu5Var3, ttf.h(pr9Var, g9h.l(bz1Var, v3gVar2)));
                    bo2 bo2VarA5 = zn2.a(new ee0(v3gVar2.a + 48, true, new ds()), pg1Var2, uu5Var3, 0);
                    int iHashCode6 = Long.hashCode(uu5Var3.U);
                    scb scbVarM6 = uu5Var3.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var3, pr9Var);
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var6, uu5Var3, bo2VarA5);
                    tl8.P(e00Var7, uu5Var3, scbVarM6);
                    tb2.x(iHashCode6, uu5Var3, e00Var8, uu5Var3);
                    tl8.P(e00Var9, uu5Var3, sr9VarF5);
                    bz1 bz1Var2 = bz1.u;
                    bz1 bz1Var3 = bz1.v;
                    int i6 = (i5 << 9) & 7168;
                    g9h.d(lkeVar3, d17Var6, bz1Var == bz1Var3 ? 120.0f : (z3 && bz1Var == bz1Var2) ? 132.0f : 144.0f, uubVar3, uu5Var3, i6);
                    if (lkeVar3.p.isEmpty()) {
                        uu5 uu5Var4 = uu5Var3;
                        z2 = 0;
                        uu5Var4.i0(1311828629);
                        uu5Var4.r(false);
                        uu5Var = uu5Var4;
                    } else {
                        uu5Var3.i0(1311696011);
                        g9h.h(lkeVar3, d17Var6, (bz1Var == bz1Var3 || z3) ? 3 : 2, uubVar3, uu5Var3, i6);
                        uu5 uu5Var5 = uu5Var3;
                        z2 = 0;
                        uu5Var5.r(false);
                        uu5Var = uu5Var5;
                    }
                    if (r17.d) {
                        uu5Var.i0(596509265);
                        uu5Var.r(z2);
                    } else {
                        k0 k0Var = (k0) collection2;
                        if (k0Var.isEmpty()) {
                            uu5Var.i0(596509265);
                            uu5Var.r(z2);
                        } else if (bz1Var == bz1Var3) {
                            uu5Var.i0(596511393);
                            g9h.j(lkeVar3, d17Var6, uu5Var, z2);
                            uu5Var.r(z2);
                        } else {
                            uu5Var.i0(596517053);
                            g9h.c(lkeVar3, d17Var6, Math.min(uubVar3.b, Math.min((bz1Var != bz1Var2 || ((k0) lkeVar3.s).b() < 2) ? 3 : 2, k0Var.b())), uu5Var, 0);
                            uu5Var.r(false);
                        }
                    }
                    uu5Var.r(true);
                    uu5Var.r(true);
                } else {
                    uu5Var3.b0();
                }
                break;
        }
        return woiVar;
    }
}
