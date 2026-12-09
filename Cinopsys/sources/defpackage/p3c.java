package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p3c implements wt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ qt5 x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ p3c(int i, List list, ut5 ut5Var, gt5 gt5Var, gt5 gt5Var2, e4a e4aVar, c4b c4bVar, wv0 wv0Var, wv0 wv0Var2, List list2, xqe xqeVar) {
        this.t = i;
        this.v = list;
        this.w = ut5Var;
        this.u = gt5Var;
        this.x = gt5Var2;
        this.y = e4aVar;
        this.z = c4bVar;
        this.A = wv0Var;
        this.B = wv0Var2;
        this.C = list2;
        this.D = xqeVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean boolValueOf;
        boolean z;
        uu5 uu5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        Object obj5 = this.D;
        Object obj6 = this.C;
        Object obj7 = this.B;
        Object obj8 = this.A;
        Object obj9 = this.z;
        Object obj10 = this.y;
        qt5 qt5Var = this.x;
        Object obj11 = this.w;
        Object obj12 = this.v;
        int i = this.t;
        switch (b) {
            case 0:
                t3c t3cVar = (t3c) obj12;
                e1g e1gVar = (e1g) obj11;
                et5 et5Var = (et5) qt5Var;
                et5 et5Var2 = (et5) obj10;
                ck5 ck5Var = (ck5) obj7;
                cz2 cz2Var = (cz2) obj6;
                et5 et5Var3 = (et5) obj9;
                th9 th9Var = (th9) obj5;
                et5 et5Var4 = (et5) obj8;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var2.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    uu5Var2.b0();
                } else if (zBooleanValue) {
                    uu5Var2.i0(-1685201256);
                    String str = t3cVar.c;
                    boolean zG = uu5Var2.g(e1gVar) | uu5Var2.g(et5Var) | uu5Var2.g(et5Var2);
                    Object objT = uu5Var2.T();
                    if (zG || objT == jy1Var) {
                        objT = new y4a(e1gVar, et5Var, et5Var2, (byte) 5);
                        uu5Var2.t0(objT);
                    }
                    n7b.G(str, this.u, (et5) objT, ck5Var, ual.d0(R.string.search_titles_placeholder, uu5Var2), 40.0f, ttf.f(pr9Var, 1.0f), uu5Var2, 1772544);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1684574188);
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    qg1 qg1Var = xe8.E;
                    ce0 ce0Var = jn4.a;
                    xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var2, xhdVarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var2, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var2, numValueOf);
                    tl8.K(uu5Var2);
                    e00 e00Var4 = akd.w;
                    sr9 sr9VarJ0 = leg.J0(bvc.h(uu5Var2, sr9VarF0, e00Var4, 1.0f, true), 0.0f, 0.0f, 12.0f, 0.0f, 11);
                    xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, xhdVarA2);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF1);
                    String strD0 = ual.d0(aab.X(t3cVar.a, th9Var), uu5Var2);
                    cz2 cz2VarN = null;
                    if (t3cVar.a == m9c.B) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(t3cVar.b == i1g.q);
                    }
                    aab.P(strD0, boolValueOf, et5Var4, null, uu5Var2, 0);
                    uu5Var2.r(true);
                    if (et5Var3 == null) {
                        uu5Var2.i0(-1673447366);
                        z = false;
                    } else {
                        z = false;
                        uu5Var2.i0(-1673447365);
                        cz2VarN = ul8.N(1268172777, new fz0(i, et5Var3), uu5Var2);
                    }
                    uu5Var2.r(z);
                    aab.R(cz2Var, et5Var2, cz2VarN, uu5Var2, 0, 0);
                    uu5Var2.r(true);
                    uu5Var2.r(z);
                }
                return woiVar;
            default:
                List list = (List) obj12;
                final ut5 ut5Var = (ut5) obj11;
                final gt5 gt5Var = (gt5) qt5Var;
                e4a e4aVar = (e4a) obj10;
                c4b c4bVar = (c4b) obj9;
                wv0 wv0Var = (wv0) obj8;
                wv0 wv0Var2 = (wv0) obj7;
                List list2 = (List) obj6;
                xqe xqeVar = (xqe) obj5;
                int iIntValue2 = ((Integer) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= uu5Var3.e(iIntValue2) ? 32 : 16;
                }
                final byte b2 = 1;
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    boolean z2 = ((Boolean) e4aVar.getValue()).booleanValue() || iIntValue2 != i;
                    final gri griVar = (gri) list.get(iIntValue2);
                    boolean zG2 = uu5Var3.g(ut5Var);
                    final gt5 gt5Var2 = this.u;
                    boolean zG3 = zG2 | uu5Var3.g(gt5Var2) | uu5Var3.i(griVar);
                    Object objT2 = uu5Var3.T();
                    if (zG3 || objT2 == jy1Var) {
                        final byte b3 = 0;
                        objT2 = new et5() { // from class: jri
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b4 = b3;
                                woi woiVar2 = woi.a;
                                gri griVar2 = griVar;
                                gt5 gt5Var3 = gt5Var2;
                                ut5 ut5Var2 = ut5Var;
                                switch (b4) {
                                    case 0:
                                        ut5Var2.p(gt5Var3, griVar2);
                                        break;
                                    default:
                                        ut5Var2.p(gt5Var3, griVar2);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var3.t0(objT2);
                    }
                    et5 et5Var5 = (et5) objT2;
                    boolean zG4 = uu5Var3.g(ut5Var) | uu5Var3.g(gt5Var) | uu5Var3.i(griVar);
                    Object objT3 = uu5Var3.T();
                    if (zG4 || objT3 == jy1Var) {
                        objT3 = new et5() { // from class: jri
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b4 = b2;
                                woi woiVar2 = woi.a;
                                gri griVar2 = griVar;
                                gt5 gt5Var3 = gt5Var;
                                ut5 ut5Var2 = ut5Var;
                                switch (b4) {
                                    case 0:
                                        ut5Var2.p(gt5Var3, griVar2);
                                        break;
                                    default:
                                        ut5Var2.p(gt5Var3, griVar2);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var3.t0(objT3);
                    }
                    et5 et5Var6 = (et5) objT3;
                    Object objT4 = uu5Var3.T();
                    if (objT4 == jy1Var) {
                        objT4 = new cj(c4bVar, (byte) 10);
                        uu5Var3.t0(objT4);
                    }
                    sr9 sr9VarJ = ttf.j(d77.k(pr9Var, (gt5) objT4), ((w04) uu5Var3.k(x13.e)).h0(c4bVar.h()), 0.0f, 2);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode3 = Long.hashCode(uu5Var3.U);
                    scb scbVarM3 = uu5Var3.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarJ);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, wa9VarC);
                    tl8.P(akd.x, uu5Var3, scbVarM3);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF2);
                    w40 w40Var = griVar.h;
                    if (w40Var instanceof s40) {
                        uu5Var3.i0(923266540);
                        lri.b(griVar, (s40) w40Var, z2, et5Var5, et5Var6, uu5Var3, 0);
                        uu5Var = uu5Var3;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var3;
                        if (w40Var.equals(t40.a)) {
                            uu5Var.i0(923273801);
                            r01.b(griVar, z2, et5Var5, et5Var6, uu5Var, 0);
                            uu5Var.r(false);
                        } else if (w40Var.equals(r40.a)) {
                            uu5Var.i0(923277348);
                            jb0.a(griVar, z2, et5Var5, et5Var6, uu5Var, 0);
                            uu5Var.r(false);
                        } else if (w40Var.equals(v40.a)) {
                            uu5Var.i0(923280773);
                            tne.e(griVar, z2, et5Var5, et5Var6, uu5Var, 0);
                            uu5Var.r(false);
                        } else if (w40Var.equals(p40.a)) {
                            uu5Var.i0(923284328);
                            fb.a(griVar, z2, et5Var5, et5Var6, uu5Var, 0);
                            uu5Var.r(false);
                        } else if (w40Var.equals(q40.a)) {
                            uu5Var.i0(923289044);
                            dg.b(griVar, wv0Var, wv0Var2, z2, et5Var5, et5Var6, uu5Var, 0);
                            uu5Var.r(false);
                        } else {
                            if (!w40Var.equals(u40.a)) {
                                throw q8k.g(923264980, uu5Var, false);
                            }
                            uu5Var.i0(923302224);
                            hw7.c(griVar, list2, xqeVar, z2, et5Var5, et5Var6, uu5Var, 0);
                            uu5Var.r(false);
                        }
                    }
                    uu5Var.r(true);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ p3c(t3c t3cVar, gt5 gt5Var, e1g e1gVar, et5 et5Var, et5 et5Var2, ck5 ck5Var, cz2 cz2Var, et5 et5Var3, th9 th9Var, et5 et5Var4, int i) {
        this.v = t3cVar;
        this.u = gt5Var;
        this.w = e1gVar;
        this.x = et5Var;
        this.y = et5Var2;
        this.B = ck5Var;
        this.C = cz2Var;
        this.z = et5Var3;
        this.D = th9Var;
        this.A = et5Var4;
        this.t = i;
    }
}
