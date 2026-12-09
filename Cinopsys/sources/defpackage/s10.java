package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s10 implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 3;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ s10(pw7 pw7Var, vtc vtcVar, boolean z, e4a e4aVar, boolean z2, v2 v2Var, mxc mxcVar, v2 v2Var2, tdb tdbVar, e4a e4aVar2, ut5 ut5Var) {
        this.v = pw7Var;
        this.w = vtcVar;
        this.t = z;
        this.x = e4aVar;
        this.u = z2;
        this.y = v2Var;
        this.z = mxcVar;
        this.A = v2Var2;
        this.B = tdbVar;
        this.C = e4aVar2;
        this.D = ut5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i;
        b4b b4bVar;
        b4b b4bVar2;
        String strE0;
        byte b = this.q;
        boolean z = this.t;
        jy1 jy1Var = a13.a;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        Object obj4 = this.D;
        Object obj5 = this.C;
        Object obj6 = this.A;
        Object obj7 = this.z;
        Object obj8 = this.y;
        Object obj9 = this.x;
        Object obj10 = this.B;
        Object obj11 = this.w;
        Object obj12 = this.v;
        switch (b) {
            case 0:
                zm1 zm1Var = (zm1) obj12;
                et5 et5Var = (et5) obj9;
                et5 et5Var2 = (et5) obj8;
                c30 c30Var = (c30) obj7;
                c3a c3aVar = (c3a) obj10;
                vm1 vm1Var = (vm1) obj4;
                zm1 zm1Var2 = (zm1) obj11;
                c30 c30Var2 = (c30) obj6;
                c3a c3aVar2 = (c3a) obj5;
                yhd yhdVar = (yhd) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yhdVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(yhdVar) ? 4 : 2;
                }
                int i2 = iIntValue;
                if (!uu5Var.Y(i2 & 1, (iIntValue & 19) != 18)) {
                    uu5Var.b0();
                } else {
                    boolean zI = uu5Var.i(zm1Var);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new yh(0, zm1Var, zm1.class, "trigger", "trigger()V", 0, (byte) 4);
                        uu5Var.t0(objT);
                    }
                    et5 et5VarV = m20.v(z, (et5) ((fu5) objT), et5Var, uu5Var);
                    String strD0 = ual.d0(R.string.mark_as_watched, uu5Var);
                    sr9 sr9VarB = yhdVar.b(m20.w(uu5Var), pr9Var, true);
                    boolean zI2 = uu5Var.i(zm1Var) | uu5Var.g(c30Var);
                    Object objT2 = uu5Var.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new v10(zm1Var, c30Var, (byte) 2);
                        uu5Var.t0(objT2);
                    }
                    m20.k(et5VarV, strD0, sr9VarB, et5Var2, false, false, (et5) objT2, c3aVar, null, null, d77.j, uu5Var, 12582912, 816);
                    String strD1 = ual.d0(R.string.watchlist, uu5Var);
                    boolean z2 = this.u;
                    String strD2 = ual.d0(z2 ? R.string.remove_from_watchlist : R.string.add_to_watchlist, uu5Var);
                    boolean zI3 = uu5Var.i(zm1Var2) | uu5Var.g(c30Var2);
                    Object objT3 = uu5Var.T();
                    if (zI3 || objT3 == jy1Var) {
                        objT3 = new v10(zm1Var2, c30Var2, (byte) 3);
                        uu5Var.t0(objT3);
                    }
                    m20.m(yhdVar, strD1, vm1Var, null, null, 0.0f, strD2, z2, false, (et5) objT3, c3aVar2, null, ul8.N(1253789919, new x10((byte) 1, z2), uu5Var), uu5Var, i2 & 14, 390, 1180);
                }
                break;
            case 1:
                pw7 pw7Var = (pw7) obj12;
                vtc vtcVar = (vtc) obj11;
                e4a e4aVar = (e4a) obj9;
                v2 v2Var = (v2) obj8;
                mxc mxcVar = (mxc) obj7;
                v2 v2Var2 = (v2) obj6;
                tdb tdbVar = (tdb) obj10;
                e4a e4aVar2 = (e4a) obj5;
                ut5 ut5Var = (ut5) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    Object objT4 = uu5Var2.T();
                    if (objT4 == jy1Var) {
                        objT4 = new b4b(0.0f);
                        uu5Var2.t0(objT4);
                    }
                    b4b b4bVar3 = (b4b) objT4;
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    Object objT5 = uu5Var2.T();
                    if (objT5 == jy1Var) {
                        i = 0;
                        objT5 = new ew4(b4bVar3, (byte) 0);
                        uu5Var2.t0(objT5);
                    } else {
                        i = 0;
                    }
                    sr9 sr9VarC0 = bf3.c0(ayc.S(sr9VarF, (gt5) objT5), bf3.a0(uu5Var2), true);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, i);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarC0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    boolean zG = uu5Var2.g(e4aVar);
                    Object objT6 = uu5Var2.T();
                    if (zG || objT6 == jy1Var) {
                        objT6 = new l94(e4aVar, (byte) 18);
                        uu5Var2.t0(objT6);
                    }
                    qw4.o(pw7Var, vtcVar, this.t, (et5) objT6, uu5Var2, 0);
                    s6e.l(this.u, null, v2Var, false, ul8.N(-863663043, new pg0((Object) mxcVar, (Object) v2Var2, (Object) tdbVar, (Object) e4aVar2, (Object) b4bVar3, (Object) ut5Var, (byte) 5), uu5Var2), uu5Var2, 24576, 10);
                    bvc.s(pr9Var, 24.0f, uu5Var2, true);
                }
                break;
            case 2:
                final List list = (List) obj12;
                d5g d5gVar = (d5g) obj11;
                Map map = (Map) obj9;
                lqd lqdVar = (lqd) obj8;
                List list2 = (List) obj7;
                final Map map2 = (Map) obj6;
                final gt5 gt5Var = (gt5) obj10;
                final k3b k3bVar = (k3b) obj5;
                final gt5 gt5Var2 = (gt5) obj4;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var3.g(ao1Var) ? 4 : 2;
                }
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    uu5Var3.b0();
                } else {
                    float fC = (ao1Var.c() - 32.0f) + 0.0f;
                    float f = qw4.f;
                    float f2 = qw4.g;
                    float f3 = ((cf4) zsk.x(new cf4((((((fC - f) + 0.0f) - (((list.size() - 1) * f2) + 0.0f)) + 0.0f) / list.size()) + 0.0f), new cf4(qw4.c), new cf4(qw4.d))).q;
                    be0 be0Var = jn4.c;
                    pg1 pg1Var = xe8.G;
                    bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                    int iHashCode2 = Long.hashCode(uu5Var3.U);
                    scb scbVarM2 = uu5Var3.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var3, pr9Var);
                    u03.d.getClass();
                    uu5Var3.m0();
                    boolean z3 = uu5Var3.T;
                    za7 za7Var = ci7.l0;
                    if (z3) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var3, bo2VarA2);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var3, scbVarM2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var3, numValueOf);
                    tl8.K(uu5Var3);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var3, sr9VarF1);
                    Object objT7 = uu5Var3.T();
                    if (objT7 == jy1Var) {
                        objT7 = new b4b(0.0f);
                        uu5Var3.t0(objT7);
                    }
                    b4b b4bVar4 = (b4b) objT7;
                    Object objT8 = uu5Var3.T();
                    if (objT8 == jy1Var) {
                        objT8 = new b4b(0.0f);
                        uu5Var3.t0(objT8);
                    }
                    b4b b4bVar5 = (b4b) objT8;
                    Object objT9 = uu5Var3.T();
                    if (objT9 == jy1Var) {
                        objT9 = new b4b(0.0f);
                        uu5Var3.t0(objT9);
                    }
                    b4b b4bVar6 = (b4b) objT9;
                    long j = ((pl8) uu5Var3.k(sl8.a)).a.I;
                    Object objT10 = uu5Var3.T();
                    if (objT10 == jy1Var) {
                        objT10 = new ew4(b4bVar4, (byte) 1);
                        uu5Var3.t0(objT10);
                    }
                    tn1.a(6, uu5Var3, ttf.h(ayc.S(pr9Var, (gt5) objT10), 0.0f));
                    Object objT11 = uu5Var3.T();
                    if (objT11 == jy1Var) {
                        objT11 = new ew4(b4bVar6, (byte) 2);
                        uu5Var3.t0(objT11);
                    }
                    sr9 sr9VarS = ayc.S(pr9Var, (gt5) objT11);
                    bo2 bo2VarA3 = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                    int iHashCode3 = Long.hashCode(uu5Var3.U);
                    scb scbVarM3 = uu5Var3.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarS);
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var, uu5Var3, bo2VarA3);
                    tl8.P(e00Var2, uu5Var3, scbVarM3);
                    tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                    tl8.P(e00Var4, uu5Var3, sr9VarF2);
                    sr9 sr9VarO0 = bn1.o0(ttf.f(pr9Var, 1.0f), 1.0f);
                    Object objT12 = uu5Var3.T();
                    if (objT12 == jy1Var) {
                        b4bVar = b4bVar5;
                        objT12 = new ew4(b4bVar, (byte) 3);
                        uu5Var3.t0(objT12);
                    } else {
                        b4bVar = b4bVar5;
                    }
                    sr9 sr9VarS2 = ayc.S(sr9VarO0, (gt5) objT12);
                    boolean zG2 = uu5Var3.g(d5gVar);
                    Object objT13 = uu5Var3.T();
                    if (zG2 || objT13 == jy1Var) {
                        b4bVar2 = b4bVar4;
                        objT13 = new mf(d5gVar, b4bVar2, b4bVar6, b4bVar, (byte) 11);
                        uu5Var3.t0(objT13);
                    } else {
                        b4bVar2 = b4bVar4;
                    }
                    sr9 sr9VarZ = ick.Z(sr9VarS2, (gt5) objT13);
                    boolean zG3 = uu5Var3.g(d5gVar) | uu5Var3.f(j);
                    Object objT14 = uu5Var3.T();
                    if (zG3 || objT14 == jy1Var) {
                        objT14 = new ek0(d5gVar, b4bVar2, j, (byte) 1);
                        uu5Var3.t0(objT14);
                    }
                    sr9 sr9VarH0 = leg.H0(leg.H0(bv3.r(sr9VarZ, (gt5) objT14), 16.0f, 0.0f, 2), 0.0f, f2, 1);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var3, 0);
                    int iHashCode4 = Long.hashCode(uu5Var3.U);
                    scb scbVarM4 = uu5Var3.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarH0);
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var, uu5Var3, xhdVarA);
                    tl8.P(e00Var2, uu5Var3, scbVarM4);
                    tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
                    tl8.P(e00Var4, uu5Var3, sr9VarF3);
                    ayc.k(uu5Var3, ttf.t(pr9Var, f));
                    float f4 = f3;
                    lqd lqdVar2 = lqdVar;
                    qw4.p(list, map, f4, lqdVar2, uu5Var3, 0);
                    uu5 uu5Var4 = uu5Var3;
                    uu5Var4.r(true);
                    sr9 sr9VarH1 = leg.H0(pr9Var, 16.0f, 0.0f, 2);
                    bo2 bo2VarA4 = zn2.a(new ee0(f2, true, new ds()), pg1Var, uu5Var4, 6);
                    int iHashCode5 = Long.hashCode(uu5Var4.U);
                    scb scbVarM5 = uu5Var4.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var4, sr9VarH1);
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(e00Var, uu5Var4, bo2VarA4);
                    tl8.P(e00Var2, uu5Var4, scbVarM5);
                    tb2.x(iHashCode5, uu5Var4, e00Var3, uu5Var4);
                    Iterator itP = b3.p(uu5Var4, sr9VarF4, e00Var4, -1156345410, list2);
                    while (itP.hasNext()) {
                        final int iIntValue4 = ((Number) itP.next()).intValue();
                        if (z) {
                            uu5Var4.i0(-891060934);
                            uu5Var4.r(false);
                            strE0 = String.valueOf(iIntValue4);
                        } else {
                            uu5Var4.i0(-891060383);
                            strE0 = ual.e0(R.string.chart_point_episode, new Object[]{Integer.valueOf(iIntValue4)}, uu5Var4);
                            uu5Var4.r(false);
                        }
                        uu5 uu5Var5 = uu5Var4;
                        final boolean z4 = this.u;
                        lqd lqdVar3 = lqdVar2;
                        final float f5 = f4;
                        qw4.g(strE0, lqdVar3, ul8.N(639821359, new ut5() { // from class: lw4
                            /* JADX WARN: Code duplicated, block: B:21:0x0070  */
                            @Override // defpackage.ut5
                            public final Object p(Object obj13, Object obj14) {
                                boolean z5;
                                uu5 uu5Var6 = (uu5) obj13;
                                int iIntValue5 = ((Integer) obj14).intValue();
                                if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        gvc gvcVar = (gvc) map2.get(new k3b(Integer.valueOf(((Number) it.next()).intValue()), Integer.valueOf(iIntValue4)));
                                        boolean z6 = gvcVar != null && ((Boolean) gt5Var.j(gvcVar)).booleanValue();
                                        if (gvcVar != null) {
                                            if (e77.i(k3bVar, new k3b(gvcVar.e, gvcVar.f))) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                        } else {
                                            z5 = false;
                                        }
                                        boolean zG4 = uu5Var6.g(gvcVar);
                                        gt5 gt5Var3 = gt5Var2;
                                        boolean zG5 = zG4 | uu5Var6.g(gt5Var3);
                                        Object objT15 = uu5Var6.T();
                                        if (zG5 || objT15 == a13.a) {
                                            objT15 = new mw4(gvcVar, gt5Var3);
                                            uu5Var6.t0(objT15);
                                        }
                                        qw4.i(gvcVar, f5, z4, z6, z5, (et5) objT15, uu5Var6, 0);
                                    }
                                } else {
                                    uu5Var6.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var5), uu5Var5, 384);
                        lqdVar2 = lqdVar3;
                        uu5Var4 = uu5Var5;
                        f4 = f5;
                    }
                    uu5 uu5Var6 = uu5Var4;
                    uu5Var6.r(false);
                    uu5Var6.r(true);
                    uu5Var6.r(true);
                    uu5Var6.r(true);
                }
                break;
            default:
                String str = (String) obj12;
                vbd vbdVar = (vbd) obj11;
                c3a c3aVar3 = (c3a) obj10;
                cz2 cz2Var = (cz2) obj9;
                cz2 cz2Var2 = (cz2) obj8;
                cz2 cz2Var3 = (cz2) obj7;
                cz2 cz2Var4 = (cz2) obj6;
                s0h s0hVar = (s0h) obj5;
                fje fjeVar = (fje) obj4;
                ut5 ut5Var2 = (ut5) obj;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= uu5Var7.i(ut5Var2) ? 4 : 2;
                }
                int i3 = iIntValue5;
                if (!uu5Var7.Y(i3 & 1, (i3 & 19) != 18)) {
                    uu5Var7.b0();
                } else {
                    g gVar = g.R;
                    boolean z5 = this.t;
                    gVar.h(str, ut5Var2, z5, this.u, vbdVar, c3aVar3, false, cz2Var, cz2Var2, cz2Var3, cz2Var4, s0hVar, null, ul8.N(-656940872, new s9(z5, c3aVar3, s0hVar, fjeVar, (byte) 18), uu5Var7), uu5Var7, (i3 << 3) & 112);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ s10(String str, boolean z, boolean z2, vbd vbdVar, c3a c3aVar, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, cz2 cz2Var4, s0h s0hVar, fje fjeVar) {
        this.v = str;
        this.t = z;
        this.u = z2;
        this.w = vbdVar;
        this.B = c3aVar;
        this.x = cz2Var;
        this.y = cz2Var2;
        this.z = cz2Var3;
        this.A = cz2Var4;
        this.C = s0hVar;
        this.D = fjeVar;
    }

    public /* synthetic */ s10(List list, d5g d5gVar, Map map, lqd lqdVar, List list2, boolean z, Map map2, boolean z2, gt5 gt5Var, k3b k3bVar, gt5 gt5Var2) {
        this.v = list;
        this.w = d5gVar;
        this.x = map;
        this.y = lqdVar;
        this.z = list2;
        this.t = z;
        this.A = map2;
        this.u = z2;
        this.B = gt5Var;
        this.C = k3bVar;
        this.D = gt5Var2;
    }

    public /* synthetic */ s10(boolean z, zm1 zm1Var, et5 et5Var, et5 et5Var2, c30 c30Var, c3a c3aVar, boolean z2, vm1 vm1Var, zm1 zm1Var2, c30 c30Var2, c3a c3aVar2) {
        this.t = z;
        this.v = zm1Var;
        this.x = et5Var;
        this.y = et5Var2;
        this.z = c30Var;
        this.B = c3aVar;
        this.u = z2;
        this.D = vm1Var;
        this.w = zm1Var2;
        this.A = c30Var2;
        this.C = c3aVar2;
    }
}
