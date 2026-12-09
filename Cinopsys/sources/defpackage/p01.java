package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p01 implements ut5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ long t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ p01(qb1 qb1Var, v2 v2Var, sbk sbkVar, long j, int i) {
        this.v = qb1Var;
        this.w = v2Var;
        this.x = sbkVar;
        this.t = j;
        this.u = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.u;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        switch (b) {
            case 0:
                sr9 sr9Var = (sr9) obj5;
                final et5 et5Var = (et5) obj4;
                final d5g d5gVar = (d5g) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    sr9 sr9VarD = ttf.d(sr9Var, 1.0f);
                    final long j = this.t;
                    final int i2 = this.u;
                    qt.a(sr9VarD, null, ul8.N(-1170886858, new vt5() { // from class: l01
                        @Override // defpackage.vt5
                        public final Object g(Object obj6, Object obj7, Object obj8) {
                            e00 e00Var = akd.w;
                            e00 e00Var2 = akd.z;
                            e00 e00Var3 = akd.x;
                            e00 e00Var4 = akd.y;
                            ao1 ao1Var = (ao1) obj6;
                            uu5 uu5Var2 = (uu5) obj7;
                            int iIntValue2 = ((Integer) obj8).intValue();
                            rg1 rg1Var = xe8.u;
                            List list = r01.a;
                            ao1Var.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= uu5Var2.g(ao1Var) ? 4 : 2;
                            }
                            if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                float fC = (((ao1Var.c() - ((list.size() * 52.0f) + 0.0f)) + 0.0f) / (list.size() + 1)) + 0.0f;
                                boolean zD = uu5Var2.d(fC);
                                Object objT = uu5Var2.T();
                                byte b2 = 11;
                                jy1 jy1Var = a13.a;
                                if (zD || objT == jy1Var) {
                                    objT = new gf(fC, b2);
                                    uu5Var2.t0(objT);
                                }
                                gt5 gt5Var = (gt5) objT;
                                uu5Var2.i0(59167235);
                                Iterator it = list.iterator();
                                int i3 = 0;
                                while (true) {
                                    boolean zHasNext = it.hasNext();
                                    pr9 pr9Var = pr9.q;
                                    et5 et5Var2 = et5Var;
                                    za7 za7Var = ci7.l0;
                                    if (!zHasNext) {
                                        e00 e00Var5 = e00Var;
                                        e00 e00Var6 = e00Var2;
                                        e00 e00Var7 = e00Var3;
                                        e00 e00Var8 = e00Var4;
                                        ao1 ao1Var2 = ao1Var;
                                        gt5 gt5Var2 = gt5Var;
                                        rg1 rg1Var2 = rg1Var;
                                        List list2 = list;
                                        jy1 jy1Var2 = jy1Var;
                                        uu5Var2.r(false);
                                        sr9 sr9VarP = ttf.p(tl8.G(pr9Var, 0.0f, 16.0f, 1), 60.0f);
                                        boolean zG = uu5Var2.g(et5Var2) | uu5Var2.g(gt5Var2);
                                        Object objT2 = uu5Var2.T();
                                        if (zG || objT2 == jy1Var2) {
                                            objT2 = new m01(et5Var2, gt5Var2);
                                            uu5Var2.t0(objT2);
                                        }
                                        tn1.a(0, uu5Var2, ual.d(ick.Z(sr9VarP, (gt5) objT2), 2.0f, j, new z3g(12.0f, 12.0f, 12.0f, 12.0f)));
                                        sr9 sr9VarH = dtk.h(ttf.h(ttf.f(tl8.G(pr9Var, 0.0f, 88.0f, 1), 1.0f), 56.0f));
                                        wa9 wa9VarC = tn1.c(rg1Var2, false);
                                        int iHashCode = Long.hashCode(uu5Var2.U);
                                        scb scbVarM = uu5Var2.m();
                                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH);
                                        u03.d.getClass();
                                        uu5Var2.m0();
                                        if (uu5Var2.T) {
                                            uu5Var2.l(za7Var);
                                        } else {
                                            uu5Var2.w0();
                                        }
                                        tl8.P(e00Var8, uu5Var2, wa9VarC);
                                        tl8.P(e00Var7, uu5Var2, scbVarM);
                                        tb2.x(iHashCode, uu5Var2, e00Var6, uu5Var2);
                                        tl8.P(e00Var5, uu5Var2, sr9VarF0);
                                        wv0 wv0Var = (wv0) list2.get(((Number) d5gVar.getValue()).intValue());
                                        boolean zG2 = uu5Var2.g(et5Var2);
                                        Object objT3 = uu5Var2.T();
                                        if (zG2 || objT3 == jy1Var2) {
                                            objT3 = new qf(et5Var2, (byte) 9);
                                            uu5Var2.t0(objT3);
                                        }
                                        r01.d(wv0Var, ick.Z(pr9Var, (gt5) objT3), uu5Var2, 0);
                                        int i4 = i2;
                                        wv0 wv0Var2 = (wv0) list2.get(i4);
                                        boolean zG3 = uu5Var2.g(et5Var2);
                                        Object objT4 = uu5Var2.T();
                                        if (zG3 || objT4 == jy1Var2) {
                                            objT4 = new qf(et5Var2, (byte) 10);
                                            uu5Var2.t0(objT4);
                                        }
                                        r01.d(wv0Var2, ick.Z(pr9Var, (gt5) objT4), uu5Var2, 0);
                                        uu5Var2.r(true);
                                        sr9 sr9VarF = ttf.f(tl8.G(pr9Var, 0.0f, 152.0f, 1), 1.0f);
                                        wa9 wa9VarC2 = tn1.c(xe8.y, false);
                                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                                        scb scbVarM2 = uu5Var2.m();
                                        sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF);
                                        uu5Var2.m0();
                                        if (uu5Var2.T) {
                                            uu5Var2.l(za7Var);
                                        } else {
                                            uu5Var2.w0();
                                        }
                                        tl8.P(e00Var8, uu5Var2, wa9VarC2);
                                        tl8.P(e00Var7, uu5Var2, scbVarM2);
                                        tb2.x(iHashCode2, uu5Var2, e00Var6, uu5Var2);
                                        tl8.P(e00Var5, uu5Var2, sr9VarF1);
                                        String strE0 = ual.e0(R.string.backend_switched_to, new Object[]{e77.n((wv0) list2.get(i4), uu5Var2)}, uu5Var2);
                                        boolean zG4 = uu5Var2.g(et5Var2);
                                        Object objT5 = uu5Var2.T();
                                        if (zG4 || objT5 == jy1Var2) {
                                            objT5 = new qf(et5Var2, (byte) 11);
                                            uu5Var2.t0(objT5);
                                        }
                                        r01.g(0, uu5Var2, ick.Z(pr9Var, (gt5) objT5), strE0);
                                        uu5Var2.r(true);
                                        rg1 rg1Var3 = xe8.B;
                                        r01.c(et5Var2, ao1Var2.a(pr9Var, rg1Var3), uu5Var2, 0);
                                        sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                                        boolean zG5 = uu5Var2.g(et5Var2);
                                        Object objT6 = uu5Var2.T();
                                        if (zG5 || objT6 == jy1Var2) {
                                            objT6 = new qf(et5Var2, (byte) 12);
                                            uu5Var2.t0(objT6);
                                        }
                                        tn1.a(0, uu5Var2, v76.w(ick.Z(sr9VarD2, (gt5) objT6), wl2.c(0.25f, -72057594037927936L), qt.e));
                                        sr9 sr9VarA = ao1Var2.a(pr9Var, rg1Var3);
                                        boolean zG6 = uu5Var2.g(et5Var2);
                                        Object objT7 = uu5Var2.T();
                                        if (zG6 || objT7 == jy1Var2) {
                                            objT7 = new qf(et5Var2, (byte) 13);
                                            uu5Var2.t0(objT7);
                                        }
                                        r01.e(0, uu5Var2, ick.Z(sr9VarA, (gt5) objT7));
                                        break;
                                    }
                                    Object next = it.next();
                                    int i5 = i3 + 1;
                                    if (i3 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    wv0 wv0Var3 = (wv0) next;
                                    gt5 gt5Var3 = gt5Var;
                                    sr9 sr9VarP2 = ttf.p(tl8.F(pr9Var, ((cf4) gt5Var.j(Integer.valueOf(i3))).q, 20.0f), 52.0f);
                                    boolean zG7 = uu5Var2.g(et5Var2) | uu5Var2.e(i3);
                                    Object objT8 = uu5Var2.T();
                                    if (zG7 || objT8 == jy1Var) {
                                        objT8 = new lf(et5Var2, i3, (byte) 1);
                                        uu5Var2.t0(objT8);
                                    }
                                    sr9 sr9VarZ = ick.Z(sr9VarP2, (gt5) objT8);
                                    wa9 wa9VarC3 = tn1.c(rg1Var, false);
                                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                                    scb scbVarM3 = uu5Var2.m();
                                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarZ);
                                    u03.d.getClass();
                                    uu5Var2.m0();
                                    if (uu5Var2.T) {
                                        uu5Var2.l(za7Var);
                                    } else {
                                        uu5Var2.w0();
                                    }
                                    tl8.P(e00Var4, uu5Var2, wa9VarC3);
                                    tl8.P(e00Var3, uu5Var2, scbVarM3);
                                    tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
                                    tl8.P(e00Var, uu5Var2, sr9VarF2);
                                    dq4.d(ck7.O(e77.o(wv0Var3).d, 0, uu5Var2), null, b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.d(pr9Var, 1.0f)), null, null, 0.0f, null, uu5Var2, 56, 120);
                                    uu5Var2.r(true);
                                    gt5Var = gt5Var3;
                                    jy1Var = jy1Var;
                                    rg1Var = rg1Var;
                                    e00Var = e00Var;
                                    e00Var2 = e00Var2;
                                    i3 = i5;
                                    e00Var3 = e00Var3;
                                    e00Var4 = e00Var4;
                                    ao1Var = ao1Var;
                                    list = list;
                                }
                            } else {
                                uu5Var2.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, 3072, 6);
                }
                break;
            case 1:
                ((Integer) obj2).intValue();
                d81.c((qb1) obj5, (v2) obj4, (sbk) obj3, this.t, (uu5) obj, nal.K(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                uh7.t((et5) obj4, this.t, (fq9) obj5, (cz2) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                n7b.f((String) obj4, this.t, (ev6) obj3, (sr9) obj5, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                c2i.b((tke) obj5, (nz1) obj4, this.t, (d17) obj3, this.u, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ p01(et5 et5Var, long j, fq9 fq9Var, cz2 cz2Var, int i) {
        this.w = et5Var;
        this.t = j;
        this.v = fq9Var;
        this.x = cz2Var;
        this.u = i;
    }

    public /* synthetic */ p01(sr9 sr9Var, et5 et5Var, long j, int i, d5g d5gVar) {
        this.v = sr9Var;
        this.w = et5Var;
        this.t = j;
        this.u = i;
        this.x = d5gVar;
    }

    public /* synthetic */ p01(tke tkeVar, nz1 nz1Var, long j, d17 d17Var, int i, int i2) {
        this.v = tkeVar;
        this.w = nz1Var;
        this.t = j;
        this.x = d17Var;
        this.u = i;
    }

    public /* synthetic */ p01(String str, long j, ev6 ev6Var, sr9 sr9Var, int i) {
        this.w = str;
        this.t = j;
        this.x = ev6Var;
        this.v = sr9Var;
        this.u = i;
    }
}
