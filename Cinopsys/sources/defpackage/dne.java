package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.feature.widget.ToggleCalendarModeAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dne implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ dne(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        qb6 qb6Var;
        byte b;
        byte b2 = this.q;
        tx5 tx5Var = tx5.a;
        za7 za7Var = ci7.l0;
        jy1 jy1Var = a13.a;
        pr9 pr9Var = pr9.q;
        byte b3 = 6;
        woi woiVar = woi.a;
        byte b4 = 14;
        Object obj4 = this.v;
        Object obj5 = this.u;
        Object obj6 = this.t;
        switch (b2) {
            case 0:
                ome omeVar = (ome) obj6;
                tme tmeVar = (tme) obj5;
                vk4 vk4Var = (vk4) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    jw6 jw6VarE = fcb.E();
                    boolean z = omeVar.J;
                    boolean zI = uu5Var.i(tmeVar);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new wfb(1, tmeVar, tme.class, "setIdentity", "setIdentity(Z)V", 0, (byte) 24);
                        uu5Var.t0(objT);
                    }
                    a7e.i0(new sre(true, R.string.share_card_screen_identity, jw6VarE, z, (gt5) ((fu5) objT)), vk4Var, uu5Var, 0);
                    boolean z2 = !omeVar.L.isEmpty();
                    jw6 jw6VarB = dbb.b;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Outlined.QrCode2", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVar = new q6b();
                        q6bVar.j(15.0f, 21.0f);
                        q6bVar.g(-2.0f);
                        q6bVar.o(-2.0f);
                        q6bVar.g(2.0f);
                        q6bVar.n(21.0f);
                        q6bVar.c();
                        q6bVar.j(13.0f, 14.0f);
                        q6bVar.g(-2.0f);
                        q6bVar.o(5.0f);
                        q6bVar.g(2.0f);
                        q6bVar.n(14.0f);
                        q6bVar.c();
                        cg5.B(q6bVar, 21.0f, 12.0f, -2.0f, 4.0f);
                        q6bVar.g(2.0f);
                        q6bVar.n(12.0f);
                        q6bVar.c();
                        q6bVar.j(19.0f, 10.0f);
                        q6bVar.g(-2.0f);
                        q6bVar.o(2.0f);
                        q6bVar.g(2.0f);
                        q6bVar.n(10.0f);
                        q6bVar.c();
                        q6bVar.j(7.0f, 12.0f);
                        q6bVar.f(5.0f);
                        q6bVar.o(2.0f);
                        q6bVar.g(2.0f);
                        q6bVar.n(12.0f);
                        q6bVar.c();
                        q6bVar.j(5.0f, 10.0f);
                        q6bVar.f(3.0f);
                        q6bVar.o(2.0f);
                        q6bVar.g(2.0f);
                        q6bVar.n(10.0f);
                        q6bVar.c();
                        q6bVar.j(12.0f, 5.0f);
                        q6bVar.g(2.0f);
                        q6bVar.n(3.0f);
                        q6bVar.g(-2.0f);
                        q6bVar.n(5.0f);
                        q6bVar.c();
                        q6bVar.j(4.5f, 4.5f);
                        q6bVar.o(3.0f);
                        q6bVar.g(3.0f);
                        q6bVar.o(-3.0f);
                        q6bVar.f(4.5f);
                        q6bVar.c();
                        q6bVar.j(9.0f, 9.0f);
                        q6bVar.f(3.0f);
                        q6bVar.n(3.0f);
                        q6bVar.g(6.0f);
                        q6bVar.n(9.0f);
                        q6bVar.c();
                        q6bVar.j(4.5f, 16.5f);
                        q6bVar.o(3.0f);
                        q6bVar.g(3.0f);
                        q6bVar.o(-3.0f);
                        q6bVar.f(4.5f);
                        q6bVar.c();
                        q6bVar.j(9.0f, 21.0f);
                        q6bVar.f(3.0f);
                        q6bVar.o(-6.0f);
                        q6bVar.g(6.0f);
                        q6bVar.n(21.0f);
                        q6bVar.c();
                        q6bVar.j(16.5f, 4.5f);
                        q6bVar.o(3.0f);
                        q6bVar.g(3.0f);
                        q6bVar.o(-3.0f);
                        q6bVar.f(16.5f);
                        q6bVar.c();
                        q6bVar.j(21.0f, 9.0f);
                        q6bVar.g(-6.0f);
                        q6bVar.n(3.0f);
                        q6bVar.g(6.0f);
                        q6bVar.n(9.0f);
                        q6bVar.c();
                        q6bVar.j(19.0f, 19.0f);
                        q6bVar.o(-3.0f);
                        q6bVar.i(-4.0f, 0.0f);
                        q6bVar.o(2.0f);
                        q6bVar.g(2.0f);
                        q6bVar.o(3.0f);
                        q6bVar.g(4.0f);
                        q6bVar.o(-2.0f);
                        q6bVar.f(19.0f);
                        q6bVar.c();
                        q6bVar.j(17.0f, 12.0f);
                        q6bVar.i(-4.0f, 0.0f);
                        q6bVar.o(2.0f);
                        q6bVar.g(4.0f);
                        q6bVar.n(12.0f);
                        q6bVar.c();
                        q6bVar.j(13.0f, 10.0f);
                        q6bVar.f(7.0f);
                        q6bVar.o(2.0f);
                        q6bVar.g(2.0f);
                        q6bVar.o(2.0f);
                        q6bVar.g(2.0f);
                        q6bVar.o(-2.0f);
                        q6bVar.g(2.0f);
                        q6bVar.n(10.0f);
                        q6bVar.c();
                        q6bVar.j(14.0f, 9.0f);
                        q6bVar.n(7.0f);
                        q6bVar.g(-2.0f);
                        q6bVar.n(5.0f);
                        q6bVar.g(-2.0f);
                        q6bVar.o(4.0f);
                        tb2.y(q6bVar, 14.0f, 9.0f, 6.75f, 5.25f);
                        q6bVar.g(-1.5f);
                        q6bVar.o(1.5f);
                        q6bVar.g(1.5f);
                        q6bVar.n(5.25f);
                        q6bVar.c();
                        cg5.B(q6bVar, 6.75f, 17.25f, -1.5f, 1.5f);
                        q6bVar.g(1.5f);
                        q6bVar.n(17.25f);
                        q6bVar.c();
                        q6bVar.j(18.75f, 5.25f);
                        q6bVar.g(-1.5f);
                        q6bVar.o(1.5f);
                        q6bVar.g(1.5f);
                        q6bVar.n(5.25f);
                        q6bVar.c();
                        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        dbb.b = jw6VarB;
                    }
                    boolean z3 = omeVar.K;
                    boolean zI2 = uu5Var.i(tmeVar);
                    Object objT2 = uu5Var.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new wfb(1, tmeVar, tme.class, "setQr", "setQr(Z)V", 0, (byte) 25);
                        uu5Var.t0(objT2);
                    }
                    a7e.i0(new sre(z2, R.string.share_card_screen_qr, jw6VarB, z3, (gt5) ((fu5) objT2)), vk4Var, uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                cte cteVar = (cte) obj6;
                gt5 gt5Var = (gt5) obj5;
                gt5 gt5Var2 = (gt5) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    c6e.k(cteVar.J, gt5Var, gt5Var2, uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                bwf bwfVar = (bwf) obj6;
                et5 et5Var = (et5) obj5;
                List<vwf> list = (List) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    String str = bwfVar.b;
                    int i = bwfVar.m;
                    ywf ywfVar = bwfVar.d;
                    String strS0 = c6e.s0(bwfVar.e, uu5Var3, 1);
                    int i2 = bwfVar.f;
                    et5 et5Var2 = bwfVar.g != null ? et5Var : null;
                    ArrayList arrayList = new ArrayList();
                    for (vwf vwfVar : list) {
                        if (vwfVar instanceof twf) {
                            wh9 wh9Var = wh9.t;
                            l1i l1iVar = ((twf) vwfVar).a;
                            Integer num = l1iVar.c.d;
                            bzh bzhVar = l1iVar.u;
                            qb6Var = new qb6(wh9Var, num, bzhVar != null ? bzhVar.b() : null, String.valueOf(l1iVar.c.a));
                        } else {
                            if (!(vwfVar instanceof uwf)) {
                                qp3.c();
                                return null;
                            }
                            wh9 wh9Var2 = wh9.u;
                            hai haiVar = ((uwf) vwfVar).a;
                            Integer num2 = haiVar.c.d;
                            bzh bzhVar2 = haiVar.u;
                            qb6Var = new qb6(wh9Var2, num2, bzhVar2 != null ? bzhVar2.b() : null, String.valueOf(haiVar.c.a));
                        }
                        if (qb6Var.c == null) {
                            qb6Var = null;
                        }
                        if (qb6Var != null) {
                            arrayList.add(qb6Var);
                        }
                    }
                    h6e.I(str, i, ywfVar, strS0, i2, et5Var2, ql2.q1(arrayList, 4), null, uu5Var3, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                t8g t8gVar = (t8g) obj6;
                zd9 zd9Var = (zd9) obj5;
                ea8 ea8Var = (ea8) obj4;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var4, 0);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, pr9Var);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, bo2VarA);
                    tl8.P(akd.x, uu5Var4, scbVarM);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF0);
                    r4h.b(ual.d0(R.string.calendar, uu5Var4), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var4.k(sl8.a)).b.g, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var4, 0, 0, 131070);
                    o7g.l(t8gVar, zd9Var, ea8Var != null, null, uu5Var4, 0, 8);
                    uu5Var4.r(true);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                zd9 zd9Var2 = (zd9) obj6;
                gt5 gt5Var3 = (gt5) obj5;
                e4a e4aVar = (e4a) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    for (zd9 zd9Var3 : zd9.w) {
                        boolean zE = uu5Var5.e(zd9Var3.ordinal()) | uu5Var5.e(zd9Var2.ordinal());
                        Object objT3 = uu5Var5.T();
                        if (zE || objT3 == jy1Var) {
                            objT3 = new hyd((Object) zd9Var3, (Object) zd9Var2, (byte) 17);
                            uu5Var5.t0(objT3);
                        }
                        sr9 sr9VarB = a8e.b(pr9Var, false, (gt5) objT3);
                        cz2 cz2VarN = ul8.N(-1455399666, new f7e(zd9Var3, (byte) 6), uu5Var5);
                        boolean zG = uu5Var5.g(gt5Var3) | uu5Var5.e(zd9Var3.ordinal());
                        Object objT4 = uu5Var5.T();
                        if (zG || objT4 == jy1Var) {
                            b = b4;
                            objT4 = new etd(gt5Var3, zd9Var3, e4aVar, b);
                            uu5Var5.t0(objT4);
                        } else {
                            b = b4;
                        }
                        o7g.o(cz2VarN, (et5) objT4, sr9VarB, null, ul8.N(1473302154, new nge(zd9Var3, zd9Var2, b), uu5Var5), false, null, null, uu5Var5, 24582, 488);
                        b4 = b;
                    }
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                kv2 kv2Var = (kv2) obj6;
                n15 n15Var = (n15) obj5;
                l8g l8gVar = (l8g) obj4;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    uu5Var6.b0();
                } else if (kv2Var != null) {
                    uu5Var6.i0(-1964139220);
                    a7e.M(kv2Var.b, n15Var.b, n15Var.c, null, l8gVar, leg.J0(pr9.q, 0.0f, 12.0f, 0.0f, 0.0f, 13), uu5Var6, 3072);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.i0(-1963750976);
                    uu5Var6.r(false);
                }
                return woiVar;
            case 6:
                mx6 mx6Var = (mx6) obj6;
                t8g t8gVar2 = (t8g) obj5;
                et5 et5Var3 = (et5) obj4;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    d8g.f(((k0) mx6Var).b() - 12, t8gVar2, ttf.t(pr9Var, 116.0f), et5Var3, uu5Var7, 384);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                lgb lgbVar = (lgb) obj6;
                n15 n15Var2 = (n15) obj5;
                l8g l8gVar2 = (l8g) obj4;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    uu5Var8.b0();
                } else if (lgbVar != null) {
                    uu5Var8.i0(-1667752212);
                    String str2 = lgbVar.b;
                    v2 v2Var = n15Var2.b;
                    boolean z4 = n15Var2.c;
                    boolean zG2 = uu5Var8.g(l8gVar2) | uu5Var8.i(lgbVar);
                    Object objT5 = uu5Var8.T();
                    if (zG2 || objT5 == jy1Var) {
                        objT5 = new ghe((Object) l8gVar2, (Object) lgbVar, (byte) 17);
                        uu5Var8.t0(objT5);
                    }
                    a7e.M(str2, v2Var, z4, (et5) objT5, l8gVar2, leg.J0(pr9.q, 0.0f, 12.0f, 0.0f, 0.0f, 13), uu5Var8, 0);
                    uu5Var8.r(false);
                } else {
                    uu5Var8.i0(-1667364929);
                    uu5Var8.r(false);
                }
                return woiVar;
            case 8:
                List list2 = (List) obj6;
                w9h w9hVar = (w9h) obj5;
                ut5 ut5Var = (ut5) obj4;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.stats_select_month, uu5Var9), leg.G0(pr9Var, 16.0f, 8.0f), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var9.k(sl8.a)).b.h, uu5Var9, 1572912, 0, 131004);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj7 : list2) {
                        Integer numValueOf = Integer.valueOf(((w9h) obj7).a);
                        Object objV = linkedHashMap.get(numValueOf);
                        if (objV == null) {
                            objV = cg5.v(linkedHashMap, numValueOf);
                        }
                        ((List) objV).add(obj7);
                    }
                    qt.a(null, null, ul8.N(-1972912391, new dne(linkedHashMap, w9hVar, ut5Var, (byte) 9), uu5Var9), uu5Var9, 3072, 7);
                    ayc.k(uu5Var9, ttf.h(pr9Var, 32.0f));
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 9:
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) obj6;
                w9h w9hVar2 = (w9h) obj5;
                ut5 ut5Var2 = (ut5) obj4;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= uu5Var10.g(ao1Var) ? 4 : 2;
                }
                if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    v56 v56Var = new v56(cz1.t0((ao1Var.c() - 32.0f) + 0.0f, 90.0f, 8.0f));
                    s1b s1bVar = new s1b(16.0f, 8.0f, 16.0f, 8.0f);
                    ee0 ee0Var = new ee0(8.0f, true, new ds());
                    ee0 ee0Var2 = new ee0(8.0f, true, new ds());
                    sr9 sr9VarH = ttf.h(pr9Var, 400.0f);
                    boolean zI3 = uu5Var10.i(linkedHashMap2) | uu5Var10.i(w9hVar2) | uu5Var10.g(ut5Var2);
                    Object objT6 = uu5Var10.T();
                    if (zI3 || objT6 == jy1Var) {
                        objT6 = new qxb((Object) linkedHashMap2, (Object) w9hVar2, (Object) ut5Var2, (byte) 24);
                        uu5Var10.t0(objT6);
                    }
                    jn4.n(v56Var, sr9VarH, null, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT6, uu5Var10, 1772592, 1940);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 10:
                deb debVar = (deb) obj6;
                et5 et5Var4 = (et5) obj5;
                gt5 gt5Var4 = (gt5) obj4;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var11, 0);
                    int iHashCode2 = Long.hashCode(uu5Var11.U);
                    scb scbVarM2 = uu5Var11.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var11, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var11.m0();
                    if (uu5Var11.T) {
                        uu5Var11.l(za7Var);
                    } else {
                        uu5Var11.w0();
                    }
                    tl8.P(akd.y, uu5Var11, bo2VarA2);
                    tl8.P(akd.x, uu5Var11, scbVarM2);
                    tl8.P(akd.z, uu5Var11, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var11);
                    tl8.P(akd.w, uu5Var11, sr9VarF1);
                    qf2.d(0, 2, et5Var4, uu5Var11, null, ual.d0(R.string.smart_list_filter_title, uu5Var11), ual.d0(R.string.clear_all, uu5Var11), !debVar.isEmpty());
                    p7e.a(bf3.c0(b3.i(1.0f, dtk.g(pr9Var, p7e.a), false), bf3.a0(uu5Var11), true), ul8.N(344120211, new ixe((byte) 4, gt5Var4, (Object) debVar), uu5Var11), uu5Var11, 48, 0);
                    uu5Var11.r(true);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 11:
                g8k g8kVar = (g8k) obj6;
                k8k k8kVar = (k8k) obj5;
                ebg ebgVar = (ebg) obj4;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((zhd) obj).getClass();
                if (uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    ArrayList arrayList2 = g8kVar.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj8 = arrayList2.get(i4);
                        int i5 = i4 + 1;
                        int i6 = i3 + 1;
                        if (i3 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        k2g.k(a7e.d1(tx5Var, 14.0f, 22.0f), tm.e, ul8.N(1527954537, new s9(i3 == g8kVar.c, (Object) k8kVar, obj8, (Object) ebgVar, (byte) 28), uu5Var12), uu5Var12, 384, 0);
                        i4 = i5;
                        i3 = i6;
                    }
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 12:
                String str3 = (String) obj6;
                String str4 = (String) obj5;
                Integer num3 = (Integer) obj4;
                sr9 sr9Var = (sr9) obj;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                sr9Var.getClass();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= uu5Var13.g(sr9Var) ? 4 : 2;
                }
                if (uu5Var13.Y(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var13, 0);
                    int iHashCode3 = Long.hashCode(uu5Var13.U);
                    scb scbVarM3 = uu5Var13.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var13, sr9Var);
                    u03.d.getClass();
                    uu5Var13.m0();
                    if (uu5Var13.T) {
                        uu5Var13.l(za7Var);
                    } else {
                        uu5Var13.w0();
                    }
                    tl8.P(akd.y, uu5Var13, bo2VarA3);
                    tl8.P(akd.x, uu5Var13, scbVarM3);
                    tl8.P(akd.z, uu5Var13, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var13);
                    tl8.P(akd.w, uu5Var13, sr9VarF2);
                    dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(4.0f, true, new ds()), xe8.E, 0, 0, ul8.N(-374910911, new ixe(str4, num3, b3), uu5Var13), uu5Var13, 1575936, 49);
                    zk4 zk4Var = sl8.a;
                    r4h.b(str3, null, ((pl8) uu5Var13.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var13.k(zk4Var)).b.l, uu5Var13, 0, 0, 131066);
                    uu5Var13.r(true);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                vqi vqiVar = (vqi) obj6;
                List list3 = (List) obj5;
                wqi wqiVar = (wqi) obj4;
                zhd zhdVar = (zhd) obj;
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                zhdVar.getClass();
                if ((iIntValue14 & 6) == 0) {
                    iIntValue14 |= (iIntValue14 & 8) == 0 ? uu5Var14.g(zhdVar) : uu5Var14.i(zhdVar) ? 4 : 2;
                }
                if (uu5Var14.Y(iIntValue14 & 1, (iIntValue14 & 19) != 18)) {
                    int i7 = vqiVar.a;
                    for (int i8 = 0; i8 < i7; i8++) {
                        bri.c.w(zhdVar, (yqi) ql2.N0(i8, list3), wqiVar, vqiVar.d + 0.0f, uu5Var14, (iIntValue14 & 14) | 24576);
                    }
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 14:
                b8k b8kVar = (b8k) obj6;
                k8k k8kVar2 = (k8k) obj5;
                l7k l7kVar = (l7k) obj4;
                zhd zhdVar2 = (zhd) obj;
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                zhdVar2.getClass();
                if ((iIntValue15 & 6) == 0) {
                    iIntValue15 |= (iIntValue15 & 8) == 0 ? uu5Var15.g(zhdVar2) : uu5Var15.i(zhdVar2) ? 4 : 2;
                }
                if (uu5Var15.Y(iIntValue15 & 1, (iIntValue15 & 19) != 18)) {
                    a7e.p0(b8kVar.d, zhd.a(), xuh.A(k8kVar2.b(), 11, false), 1, uu5Var15, 3072, 0);
                    xuh.k(b8kVar.e, l7kVar, uu5Var15, 64);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            default:
                a58 a58Var = (a58) obj6;
                Context context = (Context) obj5;
                k8k k8kVar3 = (k8k) obj4;
                zhd zhdVar3 = (zhd) obj;
                uu5 uu5Var16 = (uu5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                zhdVar3.getClass();
                if ((iIntValue16 & 6) == 0) {
                    iIntValue16 |= (iIntValue16 & 8) == 0 ? uu5Var16.g(zhdVar3) : uu5Var16.i(zhdVar3) ? 4 : 2;
                }
                if (uu5Var16.Y(iIntValue16 & 1, (iIntValue16 & 19) != 18)) {
                    a7e.p0(a58Var.b, k2g.w(zhd.a(), xuh.y(context, a58Var.c)), xuh.A(k8kVar3.c(), 13, true), 1, uu5Var16, 3072, 0);
                    if (a58Var.f) {
                        uu5Var16.i0(-879420177);
                        lt4.i(new cx(R.drawable.ic_widget_swap), null, k2g.w(wj7.Y(a7e.c1(tx5Var, 28.0f), 2.0f), new mid(ToggleCalendarModeAction.class, dbg.h0((oe[]) Arrays.copyOf(new oe[0], 0)))), 0, new cm2(new vmb(k8kVar3.d(-62449915405533184L, -4294967296L), (byte) 9)), uu5Var16, 32816, 8);
                        uu5Var16.r(false);
                    } else {
                        uu5Var16.i0(-879045387);
                        uu5Var16.r(false);
                    }
                } else {
                    uu5Var16.b0();
                }
                return woiVar;
        }
    }
}
