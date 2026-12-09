package defpackage;

import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.feature.widget.RevealEpisodeAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w52 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ w52(String str, snc sncVar, et5 et5Var, boolean z) {
        this.q = (byte) 4;
        this.u = str;
        this.w = sncVar;
        this.v = et5Var;
        this.t = z;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        xld xldVar;
        uu5 uu5Var;
        String str;
        byte b = this.q;
        tx5 tx5Var = tx5.a;
        jy1 jy1Var = a13.a;
        boolean z = this.t;
        woi woiVar = woi.a;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.u;
        switch (b) {
            case 0:
                ze zeVar = (ze) obj6;
                et5 et5Var = (et5) obj5;
                et5 et5Var2 = (et5) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var2.b0();
                } else if (zeVar == null) {
                    uu5Var2.i0(-1085004242);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1085004241);
                    hz1.c(zeVar, et5Var, et5Var2, this.t, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                break;
            case 1:
                dtg dtgVar = (dtg) obj6;
                sr9 sr9Var = (sr9) obj5;
                wv0 wv0Var = (wv0) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Object objT = uu5Var3.T();
                    if (objT == jy1Var) {
                        objT = new v52((byte) 16);
                        uu5Var3.t0(objT);
                    }
                    rn3.b(dtgVar, sr9Var, (gt5) objT, null, "connectionStatus", null, ul8.N(-790446789, new b53(wv0Var, z), uu5Var3), uu5Var3, 1597824, 40);
                } else {
                    uu5Var3.b0();
                }
                break;
            case 2:
                v2 v2Var = (v2) obj6;
                dw6 dw6Var = (dw6) obj5;
                vt5 vt5Var = (vt5) obj4;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    Boolean boolValueOf = Boolean.valueOf(z && v2Var.isEmpty());
                    Object objT2 = uu5Var4.T();
                    if (objT2 == jy1Var) {
                        objT2 = new et6((byte) 5);
                        uu5Var4.t0(objT2);
                    }
                    rn3.b(boolValueOf, null, (gt5) objT2, null, "imagesTransition", null, ul8.N(38512158, new vb((Object) dw6Var, (Object) v2Var, (Object) vt5Var, (byte) 6), uu5Var4), uu5Var4, 1597824, 42);
                } else {
                    uu5Var4.b0();
                }
                break;
            case 3:
                String str2 = (String) obj6;
                et5 et5Var3 = (et5) obj5;
                et5 et5Var4 = (et5) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var5), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var5, 48);
                    int iHashCode = Long.hashCode(uu5Var5.U);
                    scb scbVarM = uu5Var5.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var5.m0();
                    boolean z2 = uu5Var5.T;
                    za7 za7Var = ci7.l0;
                    if (z2) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var5, bo2VarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var5, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var5, numValueOf);
                    tl8.K(uu5Var5);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var5, sr9VarF0);
                    r4h.b(ual.d0(R.string.delete_note_title, uu5Var5), null, 0L, null, 0L, null, po5.A, 0L, null, new xyg(5), 0L, 0, false, 0, 0, null, akd.o(uu5Var5).g, uu5Var5, 1572864, 0, 129982);
                    ayc.k(uu5Var5, ttf.h(pr9Var, 8.0f));
                    r4h.b(ual.e0(R.string.delete_note_message, new Object[]{str2}, uu5Var5), null, akd.n(uu5Var5).s, null, 0L, null, null, 0L, null, new xyg(5), 0L, 0, false, 0, 0, null, akd.o(uu5Var5).k, uu5Var5, 0, 0, 130042);
                    sr9 sr9VarD = cg5.d(pr9Var, 24.0f, uu5Var5, pr9Var, 1.0f);
                    xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var5, 6);
                    int iHashCode2 = Long.hashCode(uu5Var5.U);
                    scb scbVarM2 = uu5Var5.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var5, sr9VarD);
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(e00Var, uu5Var5, xhdVarA);
                    tl8.P(e00Var2, uu5Var5, scbVarM2);
                    tb2.x(iHashCode2, uu5Var5, e00Var3, uu5Var5);
                    tl8.P(e00Var4, uu5Var5, sr9VarF1);
                    boolean z3 = !z;
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    sr9 sr9VarJ = ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2);
                    z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                    s1b s1bVar = qr1.a;
                    rpe.j(et5Var3, sr9VarJ, z3, z3gVar, qr1.b(qf2.g(akd.n(uu5Var5).r, uu5Var5), akd.n(uu5Var5).q, 0L, 0L, uu5Var5, 12), null, null, null, null, pyk.N, uu5Var5, 805306368, 480);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    rpe.j(et5Var4, ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2), z3, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qr1.b(akd.n(uu5Var5).a, akd.n(uu5Var5).b, 0L, 0L, uu5Var5, 12), null, null, null, null, ul8.N(981307427, new u10((byte) 14, z), uu5Var5), uu5Var5, 805306368, 480);
                    uu5Var5.r(true);
                    uu5Var5.r(true);
                } else {
                    uu5Var5.b0();
                }
                break;
            case 4:
                String str3 = (String) obj6;
                snc sncVar = (snc) obj4;
                et5 et5Var5 = (et5) obj5;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    uu5Var6.b0();
                } else if (str3 == null) {
                    uu5Var6.i0(1783655004);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.i0(1783655005);
                    m20.j(str3, sncVar.G, et5Var5 != null, et5Var5, this.t, leg.J0(pr9.q, 0.0f, 8.0f, 0.0f, 0.0f, 13), uu5Var6, 196608, 0);
                    uu5Var6.r(false);
                }
                break;
            case 5:
                xld xldVar2 = (xld) obj6;
                omd omdVar = (omd) obj5;
                List<k3b> list = omdVar.t;
                e4a e4aVar = (e4a) obj4;
                do2 do2Var = (do2) obj;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                do2Var.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= uu5Var7.g(do2Var) ? 4 : 2;
                }
                int i = iIntValue6;
                if (!uu5Var7.Y(i & 1, (i & 19) != 18)) {
                    uu5Var7.b0();
                } else if (((rld) e4aVar.getValue()).g) {
                    uu5Var7.i0(-1698306388);
                    aab.t(0, uu5Var7);
                    uu5Var7.r(false);
                } else {
                    uu5Var7.i0(-1698235274);
                    uu5Var7.r(false);
                    if (((rld) e4aVar.getValue()).h) {
                        uu5Var7.i0(-1698183473);
                        String strD0 = ual.d0(R.string.error_generic, uu5Var7);
                        zk4 zk4Var = sl8.a;
                        r4h.b(strD0, null, ((pl8) uu5Var7.k(zk4Var)).a.w, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var7.k(zk4Var)).b.k, uu5Var7, 0, 0, 131066);
                        uu5Var7.r(false);
                    } else {
                        uu5Var7.i0(-1697982314);
                        uu5Var7.r(false);
                    }
                    String str4 = ((rld) e4aVar.getValue()).b;
                    boolean zI = uu5Var7.i(xldVar2);
                    Object objT3 = uu5Var7.T();
                    if (zI || objT3 == jy1Var) {
                        objT3 = new wfb(1, xldVar2, xld.class, "setName", "setName(Ljava/lang/String;)V", 0, (byte) 16);
                        xldVar = xldVar2;
                        uu5Var7.t0(objT3);
                    } else {
                        xldVar = xldVar2;
                    }
                    in4.i(str4, (gt5) ((fu5) objT3), ual.d0(R.string.smart_list_name_hint, uu5Var7), null, false, 0, 0, !((rld) e4aVar.getValue()).f, null, null, uu5Var7, 0, 888);
                    aab.Q(omdVar, xldVar, uu5Var7, 0);
                    boolean zI2 = uu5Var7.i(xldVar);
                    Object objT4 = uu5Var7.T();
                    if (zI2 || objT4 == jy1Var) {
                        xld xldVar3 = xldVar;
                        uu5Var = uu5Var7;
                        ogb ogbVar = new ogb(0, xldVar3, xld.class, "clearFilters", "clearFilters()V", 0, (byte) 18);
                        xldVar = xldVar3;
                        uu5Var.t0(ogbVar);
                        objT4 = ogbVar;
                    } else {
                        uu5Var = uu5Var7;
                    }
                    aab.n((et5) ((fu5) objT4), uu5Var, 0);
                    aab.m((rld) e4aVar.getValue(), xldVar, uu5Var, 0);
                    uu5 uu5Var8 = uu5Var;
                    aab.A(do2Var, this.t, omdVar, xldVar, uu5Var8, i & 14);
                    if (list.isEmpty()) {
                        uu5Var8.i0(-1697471434);
                        uu5Var8.r(false);
                    } else {
                        uu5Var8.i0(-1697531016);
                        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                        for (k3b k3bVar : list) {
                            arrayList.add(((String) k3bVar.q) + "=" + ((String) k3bVar.t));
                        }
                        aab.u(0, uu5Var8, arrayList);
                        uu5Var8.r(false);
                    }
                    ayc.k(uu5Var8, ttf.h(pr9.q, 4.0f));
                }
                break;
            case 6:
                String str5 = (String) obj6;
                v2 v2Var2 = (v2) obj5;
                tdb tdbVar = (tdb) obj4;
                rl7 rl7Var = (rl7) obj;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                rl7Var.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= uu5Var9.g(rl7Var) ? 4 : 2;
                }
                if (uu5Var9.Y(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    syd.v(str5, v2Var2, tdbVar, syd.F(rl7Var, z), uu5Var9, 0);
                } else {
                    uu5Var9.b0();
                }
                break;
            case 7:
                wb1 wb1Var = (wb1) obj6;
                et5 et5Var6 = (et5) obj5;
                et5 et5Var7 = (et5) obj4;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var10.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    ul8.d((!wb1Var.a || xcg.X0(wb1Var.c) || z) ? false : true, null, qr4.d(null, 15).a(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2)), qr4.m(null, 15).a(qr4.g(ayc.o0(120, 0, et9.a, 2), 0.0f, 2)), null, ul8.N(1953014610, new qa0((Object) wb1Var, (Object) et5Var6, (Object) et5Var7, (byte) 28), uu5Var10), uu5Var10, 196608, 18);
                } else {
                    uu5Var10.b0();
                }
                break;
            case 8:
                cte cteVar = (cte) obj6;
                bqc bqcVar = (bqc) obj5;
                wv0 wv0Var2 = (wv0) obj4;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var11.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    c6e.g(cteVar, this.t, bqcVar.a, bqcVar.b, bqcVar.c, bqcVar.d, bqcVar.e, bqcVar.f, bqcVar.g, bqcVar.h, bqcVar.i, bqcVar.j, bqcVar.k, bqcVar.l, wv0Var2, uu5Var11, 0);
                } else {
                    uu5Var11.b0();
                }
                break;
            case 9:
                g8k g8kVar = (g8k) obj6;
                k8k k8kVar = (k8k) obj5;
                ebg ebgVar = (ebg) obj4;
                zhd zhdVar = (zhd) obj;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                zhdVar.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= (iIntValue10 & 8) == 0 ? uu5Var12.g(zhdVar) : uu5Var12.i(zhdVar) ? 4 : 2;
                }
                if (uu5Var12.Y(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    lt4.i(new cx(R.drawable.ic_widget_streak_flame), null, a7e.c1(tx5Var, 32.0f), 0, null, uu5Var12, 48, 24);
                    h6e.O(a7e.i1(tx5Var, 8.0f), uu5Var12, 0);
                    a7e.p0(String.valueOf(g8kVar.a), null, new s5h(k8kVar.c(), new e6h(qt.D(24)), new no5(700), 120), 1, uu5Var12, 3072, 2);
                    h6e.O(a7e.i1(tx5Var, 8.0f), uu5Var12, 0);
                    a7e.p0(ebgVar.c, zhd.a(), new s5h(k8kVar.b(), new e6h(qt.D(12)), new no5(500), 120), 2, uu5Var12, 3072, 0);
                    if (z) {
                        uu5Var12.i0(-704943214);
                        uu5Var12.r(false);
                    } else {
                        uu5Var12.i0(-706719142);
                        vbb.L(null, 1, ul8.N(-1933293873, new dne(g8kVar, k8kVar, ebgVar, (byte) 11), uu5Var12), uu5Var12, 3072, 3);
                        lt4.i(new cx(R.drawable.ic_chevron_right), null, a7e.d1(wj7.Z(tx5Var, 6.0f, 0.0f), 28.0f, 16.0f), 0, new cm2(new vmb(k8kVar.b(), (byte) 9)), uu5Var12, 32816, 8);
                        uu5Var12.r(false);
                    }
                } else {
                    uu5Var12.b0();
                }
                break;
            default:
                qv4 qv4Var = (qv4) obj6;
                l7k l7kVar = (l7k) obj5;
                k8k k8kVar2 = (k8k) obj4;
                zhd zhdVar2 = (zhd) obj;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                zhdVar2.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= (iIntValue11 & 8) == 0 ? uu5Var13.g(zhdVar2) : uu5Var13.i(zhdVar2) ? 4 : 2;
                }
                if (uu5Var13.Y(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    k3b k3bVar2 = (k3b) qv4Var.w;
                    if (z) {
                        k3bVar2 = null;
                    }
                    if (k3bVar2 != null) {
                        uu5Var13.i0(-739232559);
                        a7e.p0((String) k3bVar2.q, wj7.Z(k2g.t(tx5Var, new cx(((Number) k3bVar2.t).intValue())), 5.0f, 1.0f), xuh.A(new mf5(-4294967296L), 10, true), 1, uu5Var13, 3072, 0);
                        uu5Var13.r(false);
                    } else {
                        uu5Var13.i0(-738960596);
                        uu5Var13.r(false);
                    }
                    a7e.p0((String) qv4Var.q, wj7.Z(tx5Var, k3bVar2 != null ? 4.0f : 0.0f, 0.0f), xuh.A(l7kVar.e, 12, true), 1, uu5Var13, 3072, 0);
                    vx5 vx5VarZ = wj7.Z(zhd.a(), 3.0f, 0.0f);
                    String strConcat = (z || (str = (String) qv4Var.t) == null) ? "" : "· ".concat(str);
                    String str6 = (String) qv4Var.u;
                    if (str6 != null) {
                        vx5VarZ = k2g.w(vx5VarZ, new mid(RevealEpisodeAction.class, dbg.h0((oe[]) Arrays.copyOf(new oe[]{new oe(RevealEpisodeAction.a, str6)}, 1))));
                    }
                    a7e.p0(strConcat, vx5VarZ, xuh.A(k8kVar2.b(), 11, false), 1, uu5Var13, 3072, 0);
                    lt4.i(new cx(R.drawable.ic_chevron_right), null, a7e.c1(tx5Var, 16.0f), 0, null, uu5Var13, 48, 24);
                } else {
                    uu5Var13.b0();
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ w52(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
        this.w = obj3;
    }

    public /* synthetic */ w52(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
        this.v = obj2;
        this.w = obj3;
    }

    public /* synthetic */ w52(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = z;
    }

    public /* synthetic */ w52(boolean z, v2 v2Var, dw6 dw6Var, vt5 vt5Var) {
        this.q = (byte) 2;
        this.t = z;
        this.u = v2Var;
        this.v = dw6Var;
        this.w = vt5Var;
    }
}
