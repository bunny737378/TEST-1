package defpackage;

import com.cinopsys.movieshows.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ld0 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ ld0(ea6 ea6Var, y76 y76Var, boolean z, String str, String str2, e4a e4aVar) {
        this.q = (byte) 8;
        this.w = ea6Var;
        this.y = y76Var;
        this.t = z;
        this.x = str;
        this.v = str2;
        this.u = e4aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v14 */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i;
        boolean z;
        ?? r13;
        String str;
        boolean z2;
        int i2;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        boolean z3 = this.t;
        woi woiVar = woi.a;
        Object obj4 = this.u;
        Object obj5 = this.v;
        Object obj6 = this.x;
        Object obj7 = this.y;
        Object obj8 = this.w;
        byte b2 = 1;
        switch (b) {
            case 0:
                hd0 hd0Var = (hd0) obj8;
                String str2 = (String) obj6;
                ArrayList arrayList = (ArrayList) obj7;
                gt5 gt5Var = (gt5) obj5;
                e4a e4aVar = (e4a) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                    ee0 ee0Var = new ee0(16.0f, true, new ds());
                    pg1 pg1Var = xe8.H;
                    bo2 bo2VarA = zn2.a(ee0Var, pg1Var, uu5Var, 54);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var.m0();
                    boolean z4 = uu5Var.T;
                    za7 za7Var = ci7.l0;
                    if (z4) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var, bo2VarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var, numValueOf);
                    tl8.K(uu5Var);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var, sr9VarF0);
                    if (z3) {
                        str2 = str2;
                        uu5Var.i0(53857850);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(53558018);
                        ed0 ed0Var = hd0Var.a;
                        if (ed0Var == ed0.t || ed0Var == ed0.v) {
                            uu5Var.i0(53594753);
                            hoe.w(hd0Var.b, true, 240.0f, null, uu5Var, 3504);
                            z = false;
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(53720954);
                            fcb.k(hd0Var.b, 88.0f, null, str2, null, uu5Var, 48, 20);
                            z = false;
                            uu5Var.r(false);
                        }
                        uu5Var.r(z);
                    }
                    bo2 bo2VarA2 = zn2.a(new ee0(4.0f, true, new ds()), pg1Var, uu5Var, 54);
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, bo2VarA2);
                    tl8.P(e00Var2, uu5Var, scbVarM2);
                    tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF1);
                    int iOrdinal = hd0Var.a.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.apply_to_title_photo;
                    } else if (iOrdinal == 1) {
                        i = R.string.apply_to_title_cover;
                    } else {
                        if (iOrdinal != 2 && iOrdinal != 3) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.apply_to_title_remove;
                    }
                    String strD0 = ual.d0(i, uu5Var);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, 0L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.g, uu5Var, 1572864, 0, 129982);
                    r4h.b(ual.d0(R.string.apply_to_hint, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 130042);
                    uu5Var.r(true);
                    p7e.a(null, ul8.N(-464582953, new qa0((Object) hd0Var, (Object) e4aVar, (Object) str2, (byte) 2), uu5Var), uu5Var, 48, 1);
                    String strD1 = ual.d0(R.string.apply_to_confirm, uu5Var);
                    boolean z5 = !arrayList.isEmpty();
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.i(arrayList);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new e5(gt5Var, arrayList, (byte) 11);
                        uu5Var.t0(objT);
                    }
                    in4.d(384, 16, (et5) objT, uu5Var, null, strD1, z5, false);
                    uu5Var.r(true);
                } else {
                    woiVar = woiVar;
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                bu0 bu0Var = (bu0) obj8;
                e4a e4aVar2 = (e4a) obj4;
                ut5 ut5Var = (ut5) obj6;
                gt5 gt5Var2 = (gt5) obj5;
                c4b c4bVar = (c4b) obj7;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    sr9 sr9VarC = ttf.c(ttf.f(pr9Var, 1.0f), ((Boolean) uu5Var2.k(qf2.b)).booleanValue() ? 1.0f : 0.9f);
                    boolean z6 = this.t;
                    if (bu0Var == null) {
                        uu5Var2.i0(-17896065);
                        int iH = c4bVar.h();
                        boolean zG2 = uu5Var2.g(e4aVar2);
                        Object objT2 = uu5Var2.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new d6(e4aVar2, (byte) 7);
                            uu5Var2.t0(objT2);
                        }
                        au0.b(iH, z6, sr9VarC, (gt5) objT2, uu5Var2, 0);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-17759169);
                        boolean zG3 = uu5Var2.g(e4aVar2);
                        Object objT3 = uu5Var2.T();
                        if (zG3 || objT3 == jy1Var) {
                            objT3 = new rd(e4aVar2, (byte) 8);
                            uu5Var2.t0(objT3);
                        }
                        d26.a(0, 1, (et5) objT3, uu5Var2, false);
                        boolean zG4 = uu5Var2.g(e4aVar2);
                        Object objT4 = uu5Var2.T();
                        if (zG4 || objT4 == jy1Var) {
                            objT4 = new d6(e4aVar2, (byte) 8);
                            uu5Var2.t0(objT4);
                        }
                        gt5 gt5Var3 = (gt5) objT4;
                        boolean zG5 = uu5Var2.g(e4aVar2);
                        Object objT5 = uu5Var2.T();
                        if (zG5 || objT5 == jy1Var) {
                            objT5 = new rd(e4aVar2, (byte) 9);
                            uu5Var2.t0(objT5);
                        }
                        et5 et5Var = (et5) objT5;
                        boolean zG6 = uu5Var2.g(ut5Var) | uu5Var2.i(bu0Var);
                        Object objT6 = uu5Var2.T();
                        if (zG6 || objT6 == jy1Var) {
                            objT6 = new e5(ut5Var, bu0Var, (byte) 17);
                            uu5Var2.t0(objT6);
                        }
                        et5 et5Var2 = (et5) objT6;
                        boolean zG7 = uu5Var2.g(gt5Var2) | uu5Var2.i(bu0Var);
                        Object objT7 = uu5Var2.T();
                        if (zG7 || objT7 == jy1Var) {
                            objT7 = new nt0(gt5Var2, bu0Var, (byte) 2);
                            uu5Var2.t0(objT7);
                        }
                        au0.a(bu0Var, z6, sr9VarC, gt5Var3, et5Var, et5Var2, (et5) objT7, uu5Var2, 0);
                        uu5Var2.r(false);
                    }
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                pw7 pw7Var = (pw7) obj8;
                vtc vtcVar = (vtc) obj6;
                gt5 gt5Var4 = (gt5) obj5;
                rxc rxcVar = (rxc) obj7;
                gt5 gt5Var5 = (gt5) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    sr9 sr9VarJ1 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var3), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                    int iHashCode3 = Long.hashCode(uu5Var3.U);
                    scb scbVarM3 = uu5Var3.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarJ1);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(ci7.l0);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, bo2VarA3);
                    tl8.P(akd.x, uu5Var3, scbVarM3);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF2);
                    qf2.d(0, 30, null, uu5Var3, null, ual.d0(R.string.chart_settings_title, uu5Var3), null, false);
                    if (pw7Var.b() > 1) {
                        uu5Var3.i0(-164592605);
                        r13 = 0;
                        qw4.h(R.string.chart_source, 0, uu5Var3);
                        p7e.a(null, ul8.N(-672734275, new qa0(pw7Var, vtcVar, gt5Var4, false, (byte) 7), uu5Var3), uu5Var3, 48, 1);
                        uu5Var3.r(false);
                    } else {
                        r13 = 0;
                        uu5Var3.i0(-164110183);
                        uu5Var3.r(false);
                    }
                    if (z3) {
                        uu5Var3.i0(-164061854);
                        if (pw7Var.b() > 1) {
                            bvc.p(16.0f, 2072918465, uu5Var3, uu5Var3, pr9Var);
                        } else {
                            uu5Var3.i0(-163983207);
                        }
                        uu5Var3.r(r13);
                        qw4.h(R.string.chart_view, r13, uu5Var3);
                        p7e.a(null, ul8.N(-643273050, new nb(rxcVar, gt5Var5, (byte) 23), uu5Var3), uu5Var3, 48, 1);
                        uu5Var3.r(r13);
                    } else {
                        uu5Var3.i0(-163547719);
                        uu5Var3.r(r13);
                    }
                    uu5Var3.r(true);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                List<k3b> list = (List) obj8;
                List list2 = (List) obj7;
                String str3 = (String) obj6;
                String str4 = (String) obj4;
                gt5 gt5Var6 = (gt5) obj5;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    for (k3b k3bVar : list) {
                        String str5 = (String) k3bVar.q;
                        int iIntValue5 = ((Number) k3bVar.t).intValue();
                        ta2 ta2VarT = dr4.t(str5, list2);
                        String strD2 = ual.d0(iIntValue5, uu5Var4);
                        boolean z7 = ta2VarT == ta2.t;
                        boolean z8 = ta2VarT == ta2.u;
                        int iOrdinal2 = ta2VarT.ordinal();
                        if (iOrdinal2 == 0) {
                            str = null;
                        } else if (iOrdinal2 == 1) {
                            str = str3;
                        } else {
                            if (iOrdinal2 != 2) {
                                qp3.c();
                                return null;
                            }
                            str = str4;
                        }
                        boolean zG8 = uu5Var4.g(gt5Var6) | uu5Var4.i(list2) | uu5Var4.g(str5) | uu5Var4.h(z3);
                        Object objT8 = uu5Var4.T();
                        if (zG8 || objT8 == jy1Var) {
                            objT8 = new r10(gt5Var6, list2, str5, z3);
                            uu5Var4.t0(objT8);
                        }
                        q6e.e(strD2, z7, (et5) objT8, z8, str, uu5Var4, 0, 0);
                    }
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                nv9 nv9Var = (nv9) obj8;
                vt9 vt9Var = (vt9) obj6;
                gt5 gt5Var7 = (gt5) obj5;
                r14 r14Var = (r14) obj7;
                e4a e4aVar3 = (e4a) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var5.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    String str6 = nv9Var.b;
                    List list3 = nv9Var.l;
                    String str7 = vt9Var.b;
                    String str8 = nv9Var.a;
                    boolean zG9 = uu5Var5.g(gt5Var7);
                    Object objT9 = uu5Var5.T();
                    if (zG9 || objT9 == jy1Var) {
                        objT9 = new fl3(gt5Var7, e4aVar3, (byte) 3);
                        uu5Var5.t0(objT9);
                    }
                    et5 et5Var3 = (et5) objT9;
                    boolean zI = uu5Var5.i(r14Var);
                    Object objT10 = uu5Var5.T();
                    if (zI || objT10 == jy1Var) {
                        objT10 = new iy9(r14Var, (byte) 1);
                        uu5Var5.t0(objT10);
                    }
                    sy1.g(str6, list3, str7, et5Var3, null, str8, (et5) objT10, false, ul8.N(-778920310, new xt0(nv9Var, z3, gt5Var7, b2), uu5Var5), uu5Var5, 100663296, 144);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                aca acaVar = (aca) obj8;
                String str9 = (String) obj6;
                String str10 = (String) obj7;
                Map map = (Map) obj5;
                vt5 vt5Var = (vt5) obj4;
                ujc ujcVar = (ujc) obj;
                fob fobVar = (fob) obj2;
                JSONObject jSONObject = (JSONObject) obj3;
                ujcVar.getClass();
                fobVar.getClass();
                if (fobVar == fob.SHOULD_BE_MARKED_SYNCED) {
                    if (z3) {
                        ((pq6) acaVar.j).n(ual.a0(str9));
                    }
                    ((fsc) acaVar.g).k(str10, map, k2g.F(jSONObject));
                }
                vt5Var.g(ujcVar, fobVar, jSONObject);
                return woiVar;
            case 6:
                pl2 pl2Var = (pl2) obj8;
                List list4 = (List) obj6;
                ut5 ut5Var2 = (ut5) obj7;
                ut5 ut5Var3 = (ut5) obj4;
                gt5 gt5Var8 = (gt5) obj5;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= uu5Var6.h(zBooleanValue) ? 4 : 2;
                }
                if (!uu5Var6.Y(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    uu5Var6.b0();
                } else if (zBooleanValue) {
                    uu5Var6.i0(-1516304808);
                    lyb.i(0, uu5Var6, null);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.i0(-1516235957);
                    uu5Var6.f0(366735578, pl2Var);
                    lyb.b(ql2.q1(list4, 6), ut5Var2, ut5Var3, null, gt5Var8, this.t, uu5Var6, 0);
                    uu5Var6.r(false);
                    uu5Var6.r(false);
                }
                return woiVar;
            case 7:
                List list5 = (List) obj8;
                gt5 gt5Var9 = (gt5) obj5;
                gt5 gt5Var10 = (gt5) obj7;
                vt5 vt5Var2 = (vt5) obj4;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var7.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    for (Object obj9 : list5) {
                        boolean zI2 = e77.i(obj9, obj6);
                        boolean zG10 = uu5Var7.g(gt5Var9) | uu5Var7.i(obj9);
                        Object objT11 = uu5Var7.T();
                        if (zG10 || objT11 == jy1Var) {
                            objT11 = new an4((byte) 4, gt5Var9, obj9);
                            uu5Var7.t0(objT11);
                        }
                        h7e.g(zI2, (et5) objT11, null, false, 3, null, null, ul8.N(1507586080, new zf(gt5Var10, obj9, this.t, zI2, vt5Var2), uu5Var7), uu5Var7, 100663296, 220);
                    }
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            default:
                ea6 ea6Var = (ea6) obj8;
                y76 y76Var = (y76) obj7;
                String str11 = (String) obj6;
                String str12 = (String) obj5;
                e4a e4aVar4 = (e4a) obj4;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var8.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    sr9 sr9VarY = gq4.Y(dtk.g(ttf.d(pr9Var, 1.0f), khd.b(4.0f)), new j96(ea6Var, null, 6), y76Var);
                    boolean zH = uu5Var8.h(z3) | uu5Var8.g(str11);
                    Object objT12 = uu5Var8.T();
                    if (zH || objT12 == jy1Var) {
                        z2 = false;
                        objT12 = new u2g((byte) 0, str11, z3);
                        uu5Var8.t0(objT12);
                    } else {
                        z2 = false;
                    }
                    sr9 sr9VarB = a8e.b(sr9VarY, z2, (gt5) objT12);
                    if (z3) {
                        uu5Var8.i0(1434009610);
                        boolean zG11 = uu5Var8.g(e4aVar4);
                        Object objT13 = uu5Var8.T();
                        if (zG11 || objT13 == jy1Var) {
                            objT13 = new fme(e4aVar4, (byte) 26);
                            uu5Var8.t0(objT13);
                        }
                        sr9VarB = aab.m0(sr9VarB, str12, (et5) objT13, uu5Var8);
                        i2 = 0;
                        uu5Var8.r(false);
                    } else {
                        i2 = 0;
                        uu5Var8.i0(1434112406);
                        uu5Var8.r(false);
                    }
                    tn1.a(i2, uu5Var8, sr9VarB);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ ld0(pl2 pl2Var, List list, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var, boolean z) {
        this.q = (byte) 6;
        this.w = pl2Var;
        this.x = list;
        this.y = ut5Var;
        this.u = ut5Var2;
        this.v = gt5Var;
        this.t = z;
    }

    public /* synthetic */ ld0(bu0 bu0Var, boolean z, e4a e4aVar, ut5 ut5Var, gt5 gt5Var, c4b c4bVar) {
        this.q = (byte) 1;
        this.w = bu0Var;
        this.t = z;
        this.u = e4aVar;
        this.x = ut5Var;
        this.v = gt5Var;
        this.y = c4bVar;
    }

    public /* synthetic */ ld0(pw7 pw7Var, boolean z, vtc vtcVar, gt5 gt5Var, rxc rxcVar, gt5 gt5Var2) {
        this.q = (byte) 2;
        this.w = pw7Var;
        this.t = z;
        this.x = vtcVar;
        this.v = gt5Var;
        this.y = rxcVar;
        this.u = gt5Var2;
    }

    public /* synthetic */ ld0(nv9 nv9Var, vt9 vt9Var, gt5 gt5Var, r14 r14Var, e4a e4aVar, boolean z) {
        this.q = (byte) 4;
        this.w = nv9Var;
        this.x = vt9Var;
        this.v = gt5Var;
        this.y = r14Var;
        this.u = e4aVar;
        this.t = z;
    }

    public /* synthetic */ ld0(List list, Object obj, gt5 gt5Var, gt5 gt5Var2, boolean z, vt5 vt5Var) {
        this.q = (byte) 7;
        this.w = list;
        this.x = obj;
        this.v = gt5Var;
        this.y = gt5Var2;
        this.t = z;
        this.u = vt5Var;
    }

    public /* synthetic */ ld0(List list, List list2, String str, String str2, gt5 gt5Var, boolean z) {
        this.q = (byte) 3;
        this.w = list;
        this.y = list2;
        this.x = str;
        this.u = str2;
        this.v = gt5Var;
        this.t = z;
    }

    public /* synthetic */ ld0(boolean z, Object obj, String str, Serializable serializable, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = z;
        this.w = obj;
        this.x = str;
        this.y = serializable;
        this.v = obj2;
        this.u = obj3;
    }
}
