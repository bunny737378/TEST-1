package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hed implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ hed(xld xldVar, et5 et5Var, e4a e4aVar) {
        this.q = (byte) 1;
        this.u = xldVar;
        this.t = et5Var;
        this.v = e4aVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:107:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:120:0x02f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:122:0x02fc A[PHI: r2
      0x02fc: PHI (r2v103 java.lang.Double) = (r2v102 java.lang.Double), (r2v113 java.lang.Double) binds: [B:119:0x02f6, B:121:0x02fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:126:0x0307  */
    /* JADX WARN: Code duplicated, block: B:131:0x0318  */
    /* JADX WARN: Code duplicated, block: B:133:0x031c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0321  */
    /* JADX WARN: Code duplicated, block: B:137:0x0329  */
    /* JADX WARN: Code duplicated, block: B:138:0x032e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0332  */
    /* JADX WARN: Code duplicated, block: B:142:0x0336  */
    /* JADX WARN: Code duplicated, block: B:144:0x0341  */
    /* JADX WARN: Code duplicated, block: B:146:0x0345  */
    /* JADX WARN: Code duplicated, block: B:148:0x034a  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:93:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:95:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:97:0x02c2  */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        uu5 uu5Var;
        int i;
        Object wneVar;
        String lowerCase;
        Double d;
        Double d2;
        Integer num;
        Integer num2;
        Double d3;
        Double d4;
        Double d5;
        wv0 wv0Var;
        Double d6;
        Double d7;
        Double d8;
        String str;
        String str2;
        boolean z;
        String str3;
        cte cteVar;
        s25 s25Var;
        s25 s25Var2;
        Double d9;
        s25 s25Var3;
        String str4;
        byte b = this.q;
        byte b2 = 25;
        byte b3 = 10;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.t;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                vbb.J((v2) obj5, (l8g) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            case 1:
                xld xldVar = (xld) obj5;
                et5 et5Var = (et5) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var2.b0();
                } else if (!((rld) e4aVar.getValue()).g) {
                    uu5Var2.i0(-1158712079);
                    String strD0 = ual.d0(R.string.save, uu5Var2);
                    rld rldVar = (rld) e4aVar.getValue();
                    boolean z2 = (xcg.X0(rldVar.b) || rldVar.f) ? false : true;
                    boolean z3 = ((rld) e4aVar.getValue()).f;
                    boolean zI = uu5Var2.i(xldVar) | uu5Var2.g(et5Var);
                    Object objT = uu5Var2.T();
                    if (zI || objT == jy1Var) {
                        objT = new d8c(xldVar, et5Var, (byte) 20);
                        uu5Var2.t0(objT);
                    }
                    in4.d(0, 16, (et5) objT, uu5Var2, null, strD0, z2, z3);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1158442999);
                    uu5Var2.r(false);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                ipd.a((mx6) obj5, (String) obj3, (sr9) obj4, (uu5) obj, nal.K(385));
                break;
            case 3:
                l1d l1dVar = (l1d) obj5;
                nrd nrdVar = (nrd) obj3;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long jI = nrdVar.i(nrdVar.e(fFloatValue - l1dVar.q));
                nrd nrdVar2 = ((krd) obj4).a;
                l1dVar.q += nrdVar.e(nrdVar.h(nrdVar2.d(nrdVar2.k, jI, 1)));
                break;
            case 4:
                cz2 cz2Var = (cz2) obj5;
                cz2 cz2Var2 = (cz2) obj3;
                id5 id5Var = (id5) obj4;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    Object objT2 = uu5Var3.T();
                    if (objT2 == jy1Var) {
                        objT2 = jn4.B(uu5Var3);
                        uu5Var3.t0(objT2);
                    }
                    hc3 hc3Var = (hc3) objT2;
                    Object objT3 = uu5Var3.T();
                    if (objT3 == jy1Var) {
                        objT3 = new w5e(hc3Var, id5Var);
                        uu5Var3.t0(objT3);
                    }
                    w5e w5eVar = (w5e) objT3;
                    sr9 sr9VarW = lyb.w(pr9Var, y67.q);
                    cz2 cz2Var3 = new cz2(1271844412, true, new x77(bn1.O(cz2Var, cz2Var2), (byte) 1));
                    Object objT4 = uu5Var3.T();
                    if (objT4 == jy1Var) {
                        objT4 = new k1a(w5eVar);
                        uu5Var3.t0(objT4);
                    }
                    wa9 wa9Var = (wa9) objT4;
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarW);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, wa9Var);
                    tl8.P(akd.x, uu5Var3, scbVarM);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                    fk2.t(0, cz2Var3, uu5Var3, true);
                }
                break;
            case 5:
                ArrayList arrayList = (ArrayList) obj5;
                gce gceVar = (gce) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        ece eceVar = (ece) obj6;
                        sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                        gce gceVar2 = eceVar.a;
                        sr9VarF.getClass();
                        gceVar2.getClass();
                        sr9 sr9VarO = v7h.O(sr9VarF, new k08(gceVar2, gceVar, b2));
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                        int i3 = size;
                        int iHashCode2 = Long.hashCode(uu5Var4.U);
                        scb scbVarM2 = uu5Var4.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarO);
                        u03.d.getClass();
                        uu5Var4.m0();
                        if (uu5Var4.T) {
                            uu5Var4.l(za7Var);
                        } else {
                            uu5Var4.w0();
                        }
                        tl8.P(akd.y, uu5Var4, bo2VarA);
                        tl8.P(akd.x, uu5Var4, scbVarM2);
                        tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode2));
                        tl8.K(uu5Var4);
                        tl8.P(akd.w, uu5Var4, sr9VarF1);
                        eceVar.h.g(obj4, uu5Var4, 0);
                        uu5Var4.r(true);
                        size = i3;
                        b2 = 25;
                    }
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                a7e.Z((et5) obj4, (et5) obj5, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                a7e.z((gce) obj5, (do7) obj3, (et5) obj4, (uu5) obj, nal.K(385));
                break;
            case 8:
                ((Integer) obj2).getClass();
                a7e.Q((List) obj5, (String) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            case 9:
                e4a e4aVar2 = (e4a) obj5;
                e4a e4aVar3 = (e4a) obj3;
                et5 et5Var2 = (et5) obj4;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    boolean zBooleanValue = ((Boolean) e4aVar3.getValue()).booleanValue();
                    String str5 = (String) e4aVar2.getValue();
                    boolean zG = uu5Var5.g(e4aVar2);
                    Object objT5 = uu5Var5.T();
                    if (zG || objT5 == jy1Var) {
                        objT5 = new ixa(e4aVar2, (byte) 25);
                        uu5Var5.t0(objT5);
                    }
                    gt5 gt5Var = (gt5) objT5;
                    boolean zG2 = uu5Var5.g(e4aVar3) | uu5Var5.g(e4aVar2);
                    Object objT6 = uu5Var5.T();
                    if (zG2 || objT6 == jy1Var) {
                        objT6 = new nl1(e4aVar3, e4aVar2, b3);
                        uu5Var5.t0(objT6);
                    }
                    et5 et5Var3 = (et5) objT6;
                    boolean zG3 = uu5Var5.g(e4aVar3);
                    Object objT7 = uu5Var5.T();
                    if (zG3 || objT7 == jy1Var) {
                        objT7 = new atd(e4aVar3, (byte) 22);
                        uu5Var5.t0(objT7);
                    }
                    a7e.b0(zBooleanValue, str5, gt5Var, et5Var3, (et5) objT7, et5Var2, uu5Var5, 0);
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                a7e.O((wb1) obj5, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                h7e.q((String) obj5, (gt5) obj3, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 12:
                e4a e4aVar4 = (e4a) obj5;
                ome omeVar = (ome) obj3;
                tme tmeVar = (tme) obj4;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var6.b0();
                } else {
                    kf0 kf0Var = (kf0) e4aVar4.getValue();
                    if (kf0Var == null) {
                        uu5Var6.i0(2139178579);
                    } else {
                        uu5Var6.i0(2139178580);
                        Object objT8 = uu5Var6.T();
                        if (objT8 == jy1Var) {
                            objT8 = new fme(e4aVar4, (byte) 8);
                            uu5Var6.t0(objT8);
                        }
                        o7g.e(omeVar, tmeVar, kf0Var, (et5) objT8, uu5Var6, 3072);
                    }
                    uu5Var6.r(false);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                c6e.j((lf9) obj5, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 14:
                String str6 = (String) obj5;
                String str7 = (String) obj3;
                nx4 nx4Var = (nx4) obj4;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var7.b0();
                } else {
                    sr9 sr9VarF2 = leg.F0(pr9Var, 12.0f);
                    xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var7, 54);
                    int iHashCode3 = Long.hashCode(uu5Var7.U);
                    scb scbVarM3 = uu5Var7.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var7, sr9VarF2);
                    u03.d.getClass();
                    uu5Var7.m0();
                    if (uu5Var7.T) {
                        uu5Var7.l(za7Var);
                    } else {
                        uu5Var7.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var7, xhdVarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var7, scbVarM3);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var7, numValueOf);
                    tl8.K(uu5Var7);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var7, sr9VarF3);
                    if (str6 != null) {
                        uu5Var7.i0(1428938721);
                        hv6 hv6Var = new hv6((Context) uu5Var7.k(st.b));
                        hv6Var.c = str6;
                        i = 0;
                        qgl.a(hv6Var.a(), null, b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(1.7777778f, ttf.t(pr9Var, 112.0f), false)), s73.a, uu5Var7, 1572912, 1976);
                        uu5Var = uu5Var7;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var7;
                        i = 0;
                        uu5Var.i0(1429363483);
                        uu5Var.r(false);
                    }
                    xj7 xj7Var = new xj7(1.0f, true);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var, i);
                    int iHashCode4 = Long.hashCode(uu5Var.U);
                    scb scbVarM4 = uu5Var.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var, xj7Var);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, bo2VarA2);
                    tl8.P(e00Var2, uu5Var, scbVarM4);
                    tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF4);
                    zk4 zk4Var = sl8.a;
                    r4h.b(str7, null, wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.q), null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.o, uu5Var, 1572864, 0, 131002);
                    ayc.k(uu5Var, ttf.h(pr9Var, 4.0f));
                    String strX = lt4.x(nx4Var.e, nx4Var.a);
                    ea8 ea8Var = nx4Var.c;
                    if (ea8Var != null) {
                        strX = lra.p(strX, " · ", dq4.m(ea8Var.toString()));
                    }
                    r4h.b(strX, null, ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 1572864, 0, 131002);
                    String str8 = nx4Var.b;
                    if (str8 == null) {
                        uu5Var.i0(1496688208);
                        uu5Var.r(false);
                    } else {
                        bvc.p(2.0f, 1496688209, uu5Var, uu5Var, pr9Var);
                        a7e.j0(str8, ((a3g) uu5Var.k(zc8.a)).a, null, ((pl8) uu5Var.k(zk4Var)).b.l, ((pl8) uu5Var.k(zk4Var)).a.q, 2, 2, uu5Var, 1769472, 4);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    uu5Var.r(true);
                }
                break;
            case 15:
                ((Integer) obj2).getClass();
                c6e.H((nxe) obj5, (String) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 16:
                ut5 ut5Var = (ut5) obj5;
                cte cteVar2 = (cte) obj3;
                e4a e4aVar5 = (e4a) obj4;
                String str9 = (String) obj;
                String str10 = (String) obj2;
                nxe nxeVar = (nxe) e4aVar5.getValue();
                z1d z1dVar = aoe.a;
                nxeVar.getClass();
                cte cteVar3 = nxeVar.d;
                if (cteVar3 == null) {
                    wneVar = null;
                } else {
                    s25 s25Var4 = cteVar3.H;
                    q3j q3jVar = nxeVar.o0 ? q3j.u : nxeVar.p0 ? q3j.v : q3j.t;
                    String str11 = cteVar3.b;
                    Integer num3 = cteVar3.c;
                    cnh cnhVar = nxeVar.D;
                    Integer numG0 = (cnhVar == null || (str4 = cnhVar.h) == null) ? null : edg.G0(10, xcg.x1(4, str4));
                    Set set = aoe.b;
                    String str12 = cteVar3.l;
                    if (str12 != null) {
                        lowerCase = str12.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } else {
                        lowerCase = null;
                    }
                    ydh ydhVar = new ydh(num3, numG0, ql2.E0(set, lowerCase));
                    String str13 = nxeVar.t0;
                    ea8 ea8VarA = str13 != null ? aoe.a(str13) : null;
                    Integer num4 = nxeVar.i0;
                    Double dValueOf = nxeVar.j0;
                    if (dValueOf == null) {
                        if (num4 != null) {
                            dValueOf = Double.valueOf(num4.intValue());
                        } else {
                            str10 = str10;
                            d = null;
                        }
                        String str14 = cteVar3.d;
                        if (cteVar3 == null) {
                            d2 = null;
                        } else {
                            d9 = cteVar3.F;
                            if (d9 == null) {
                                s25Var3 = cteVar3.H;
                                if (s25Var3 != null) {
                                    d9 = s25Var3.a;
                                } else {
                                    d2 = null;
                                }
                            }
                            d2 = d9;
                        }
                        if (cteVar3 != null || (s25Var2 = cteVar3.H) == null) {
                            num = null;
                        } else {
                            num = s25Var2.c;
                        }
                        if (cteVar3 != null || (s25Var = cteVar3.H) == null) {
                            num2 = null;
                        } else {
                            num2 = s25Var.b;
                        }
                        if (s25Var4 != null) {
                            d3 = s25Var4.e;
                        } else {
                            d3 = null;
                        }
                        if (cteVar3 == null) {
                            d4 = null;
                        } else {
                            if (cteVar3.q) {
                                cteVar = cteVar3;
                            } else {
                                cteVar = null;
                            }
                            if (cteVar != null) {
                                d4 = cteVar.G;
                            } else {
                                d4 = null;
                            }
                        }
                        if (d4 != null) {
                            d5 = d4;
                        } else if (s25Var4 != null) {
                            d4 = s25Var4.j;
                            d5 = d4;
                        } else {
                            d5 = null;
                        }
                        wv0Var = nxeVar.e;
                        d6 = cteVar3.h;
                        if (d6 != null) {
                            double dDoubleValue = d6.doubleValue();
                            if (wv0Var == wv0.v || dDoubleValue <= 0.0d) {
                                d7 = null;
                            } else {
                                d7 = d6;
                            }
                        } else {
                            d7 = null;
                        }
                        if (s25Var4 != null) {
                            d8 = s25Var4.d;
                        } else {
                            d8 = null;
                        }
                        List listB = aoe.b(d2, num, num2, d3, d5, d7, d8);
                        if (str9 == null) {
                            str = cteVar3.e;
                        } else {
                            str = str9;
                        }
                        if (str10 == null) {
                            str3 = cteVar3.f;
                            if (str3 == null) {
                                str3 = (String) ql2.M0(cteVar3.g);
                            }
                            str2 = str3;
                        } else {
                            str2 = str10;
                        }
                        if (str10 != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wneVar = new wne(new edh(ydhVar, str11, ea8VarA, q3jVar, d, str14, listB, str, str2, z, 8416), new zne("show", cteVar3.a, (Integer) null, (Integer) null, h7e.W(cteVar3), h7e.P(cteVar3), 12));
                    }
                    d = dValueOf;
                    String str15 = cteVar3.d;
                    if (cteVar3 == null) {
                        d2 = null;
                    } else {
                        d9 = cteVar3.F;
                        if (d9 == null) {
                            s25Var3 = cteVar3.H;
                            if (s25Var3 != null) {
                                d9 = s25Var3.a;
                            } else {
                                d2 = null;
                            }
                        }
                        d2 = d9;
                    }
                    if (cteVar3 != null) {
                        num = null;
                    } else {
                        num = null;
                    }
                    if (cteVar3 != null) {
                        num2 = null;
                    } else {
                        num2 = null;
                    }
                    if (s25Var4 != null) {
                        d3 = s25Var4.e;
                    } else {
                        d3 = null;
                    }
                    if (cteVar3 == null) {
                        d4 = null;
                    } else {
                        if (cteVar3.q) {
                            cteVar = cteVar3;
                        } else {
                            cteVar = null;
                        }
                        if (cteVar != null) {
                            d4 = cteVar.G;
                        } else {
                            d4 = null;
                        }
                    }
                    if (d4 != null) {
                        d5 = d4;
                    } else if (s25Var4 != null) {
                        d4 = s25Var4.j;
                        d5 = d4;
                    } else {
                        d5 = null;
                    }
                    wv0Var = nxeVar.e;
                    d6 = cteVar3.h;
                    if (d6 != null) {
                        double dDoubleValue2 = d6.doubleValue();
                        if (wv0Var == wv0.v) {
                            d7 = null;
                        } else {
                            d7 = null;
                        }
                    } else {
                        d7 = null;
                    }
                    if (s25Var4 != null) {
                        d8 = s25Var4.d;
                    } else {
                        d8 = null;
                    }
                    List listB2 = aoe.b(d2, num, num2, d3, d5, d7, d8);
                    if (str9 == null) {
                        str = cteVar3.e;
                    } else {
                        str = str9;
                    }
                    if (str10 == null) {
                        str3 = cteVar3.f;
                        if (str3 == null) {
                            str3 = (String) ql2.M0(cteVar3.g);
                        }
                        str2 = str3;
                    } else {
                        str2 = str10;
                    }
                    if (str10 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wneVar = new wne(new edh(ydhVar, str11, ea8VarA, q3jVar, d, str15, listB2, str, str2, z, 8416), new zne("show", cteVar3.a, (Integer) null, (Integer) null, h7e.W(cteVar3), h7e.P(cteVar3), 12));
                }
                String str16 = bne.a;
                ut5Var.p(wneVar, bne.c(((nxe) e4aVar5.getValue()).e, false, cteVar2.b, cteVar2.c, h7e.S(cteVar2), cteVar2.a, cteVar2.q, !e77.i(cteVar2.r, "movie") ? h7e.W(cteVar2) : null));
                break;
            case 17:
                ((Integer) obj2).getClass();
                h7e.s((iwf) obj5, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 18:
                qx3 qx3Var = (qx3) obj5;
                t0g t0gVar = (t0g) obj3;
                e4a e4aVar6 = (e4a) obj4;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!uu5Var8.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uu5Var8.b0();
                } else {
                    i0g i0gVar = ((j0g) e4aVar6.getValue()).a;
                    int iH = ((c4b) qx3Var.e.u).h();
                    float fH = ((b4b) qx3Var.e.v).h();
                    sr9 sr9VarF5 = ttf.f(pr9Var, 1.0f);
                    boolean zI2 = uu5Var8.i(t0gVar);
                    Object objT9 = uu5Var8.T();
                    if (zI2 || objT9 == jy1Var) {
                        objT9 = new e0g(t0gVar, (byte) 1);
                        uu5Var8.t0(objT9);
                    }
                    mbc.f(i0gVar, (gt5) objT9, sr9VarF5, iH, fH, uu5Var8, 384);
                }
                break;
            case 19:
                ((Integer) obj2).getClass();
                h7e.y((et5) obj4, (gce) obj5, (u3g) obj3, (uu5) obj, nal.K(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                h6e.t((String) obj5, (t8g) obj3, (xj7) obj4, (uu5) obj, nal.K(1));
                break;
            case 21:
                ped pedVar = (ped) obj5;
                t8g t8gVar = (t8g) obj3;
                k9g k9gVar = (k9g) obj4;
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!uu5Var9.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    uu5Var9.b0();
                } else {
                    h6e.P(pedVar.a.a(), t8gVar, k9gVar, uu5Var9, 0);
                }
                break;
            case 22:
                v2 v2Var = (v2) obj5;
                e4a e4aVar7 = (e4a) obj3;
                t8g t8gVar2 = (t8g) obj4;
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!uu5Var10.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    uu5Var10.b0();
                } else {
                    int i4 = !((Boolean) e4aVar7.getValue()).booleanValue() ? 1 : 0;
                    boolean zG4 = uu5Var10.g(e4aVar7);
                    Object objT10 = uu5Var10.T();
                    if (zG4 || objT10 == jy1Var) {
                        objT10 = new axe(e4aVar7, (byte) 6);
                        uu5Var10.t0(objT10);
                    }
                    c6e.Q(v2Var, i4, (gt5) objT10, t8gVar2.l, ((pl8) uu5Var10.k(sl8.a)).a.s, null, false, uu5Var10, 0, 96);
                }
                break;
            case 23:
                ((Integer) obj2).getClass();
                o7g.t((List) obj5, (l8g) obj3, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                o7g.E((String) obj5, (t8g) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                q6e.h((zd9) obj5, (gt5) obj3, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                s6e.h((mx6) obj5, (t8g) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 27:
                ((Integer) obj2).getClass();
                z6e.i((hw5) obj5, (t8g) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                h9g.j((t8g) obj5, (sr9) obj3, (cz2) obj4, (uu5) obj, nal.K(385));
                break;
            default:
                ((Integer) obj2).getClass();
                bbg.d((Map) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ hed(et5 et5Var, Object obj, Object obj2, int i, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = obj;
        this.v = obj2;
    }

    public /* synthetic */ hed(Object obj, et5 et5Var, Object obj2, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = et5Var;
        this.v = obj2;
    }

    public /* synthetic */ hed(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = obj3;
    }

    public /* synthetic */ hed(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = obj3;
    }
}
