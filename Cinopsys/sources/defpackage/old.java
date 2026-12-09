package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import j$.time.format.DateTimeFormatter;
import j$.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class old implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ old(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        sch schVar = (sch) this.t;
        sr9 sr9Var = (sr9) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        sr9Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(sr9Var) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            String str = schVar.e;
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.e, uu5Var, 0, 0, 131070);
            xj7 xj7VarH = fk2.h(pr9.q, 12.0f, uu5Var, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7VarH);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(4.0f, true, new ds()), qg1Var, 0, 0, d77.o0, uu5Var, 1575936, 49);
            r4h.b(ual.d0(R.string.support_screen_lifetime_subtitle, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        z2h z2hVar = (z2h) this.t;
        sr9 sr9Var = (sr9) obj;
        uu5 uu5Var = (uu5) obj2;
        ((Integer) obj3).getClass();
        uu5Var.i0(1980580247);
        w04 w04Var = (w04) uu5Var.k(x13.e);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tl8.B(new a57(0L));
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        boolean zI = uu5Var.i(z2hVar);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == jy1Var) {
            objT2 = new ghe((Object) z2hVar, (Object) e4aVar, (byte) 28);
            uu5Var.t0(objT2);
        }
        et5 et5Var = (et5) objT2;
        boolean zG = uu5Var.g(w04Var);
        Object objT3 = uu5Var.T();
        if (zG || objT3 == jy1Var) {
            objT3 = new dj9(w04Var, e4aVar, (byte) 1);
            uu5Var.t0(objT3);
        }
        g30 g30Var = m7e.a;
        sr9 sr9VarO = v7h.O(sr9Var, new k08(et5Var, (qt5) objT3, (byte) 24));
        uu5Var.r(false);
        return sr9VarO;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        fui fuiVar = (fui) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zI = uu5Var.i(fuiVar);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                ogb ogbVar = new ogb(0, fuiVar, fui.class, "retryLoadMore", "retryLoadMore()V", 0, (byte) 28);
                uu5Var.t0(ogbVar);
                objT = ogbVar;
            }
            dr4.k(null, (et5) ((fu5) objT), null, uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v37 */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        boolean z;
        String strL;
        long j;
        boolean z2;
        ?? r13;
        int i;
        int i2;
        ?? r14;
        long j2;
        j0h j0hVar;
        sr9 sr9VarW;
        byte b = this.q;
        aid aidVar = aid.a;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        byte b2 = 16;
        woi woiVar = woi.a;
        boolean z3 = false;
        Object obj4 = this.t;
        byte b3 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        String str = (String) obj5;
                        Object objT = uu5Var.T();
                        if (objT == a13.a) {
                            objT = new noc((byte) 25);
                            uu5Var.t0(objT);
                        }
                        ra2.g((et5) objT, ul8.N(-380142204, new bda(str, b2), uu5Var), null, false, null, null, null, null, null, null, uu5Var, 3126);
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                jpd jpdVar = (jpd) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ee0 ee0Var = new ee0(12.0f, true, new ds());
                    sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var2), true), 24.0f, 0.0f, 2), 0.0f, 8.0f, 0.0f, 24.0f, 5);
                    bo2 bo2VarA = zn2.a(ee0Var, xe8.G, uu5Var2, 6);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var2, bo2VarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var2, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var2, numValueOf);
                    tl8.K(uu5Var2);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var2, sr9VarF0);
                    String strD0 = ual.d0(R.string.screen_time, uu5Var2);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.g, uu5Var2, 0, 0, 131066);
                    ea8 ea8Var = jpdVar.a;
                    kpd kpdVar = jpdVar.b;
                    r4h.b(cg5.m(ea8Var.q.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)), " – ", ual.d0(R.string.screen_time_today, uu5Var2)), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var2, 0, 0, 131066);
                    ayc.k(uu5Var2, ttf.h(pr9Var, 4.0f));
                    ipd.a(jpdVar.c, ual.d0(R.string.screen_time_today, uu5Var2), ttf.h(ttf.f(pr9Var, 1.0f), 132.0f), uu5Var2, 384);
                    ipd.b(jpdVar.d, ttf.j(ttf.f(pr9Var, 1.0f), 132.0f, 0.0f, 2), uu5Var2, 48);
                    ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    qg1 qg1Var = xe8.D;
                    xhd xhdVarA = uhd.a(ee0Var2, qg1Var, uu5Var2, 6);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, xhdVarA);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF1);
                    long j3 = kpdVar.a;
                    int i4 = kpdVar.j;
                    q7b.w(R.string.screen_time_total, j3, kpdVar.b, aidVar.b(1.0f, pr9Var, true), uu5Var2, 0);
                    q7b.w(R.string.screen_time_avg_per_day, kpdVar.c, kpdVar.d, aidVar.b(1.0f, pr9Var, true), uu5Var2, 0);
                    uu5Var2.r(true);
                    ee0 ee0Var3 = new ee0(12.0f, true, new ds());
                    sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
                    xhd xhdVarA2 = uhd.a(ee0Var3, qg1Var, uu5Var2, 6);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF2);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, xhdVarA2);
                    tl8.P(e00Var2, uu5Var2, scbVarM3);
                    tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF3);
                    q7b.w(R.string.screen_time_shows, kpdVar.e, kpdVar.f, aidVar.b(1.0f, pr9Var, true), uu5Var2, 0);
                    q7b.w(R.string.screen_time_movies, kpdVar.g, kpdVar.h, aidVar.b(1.0f, pr9Var, true), uu5Var2, 0);
                    uu5Var2.r(true);
                    ee0 ee0Var4 = new ee0(12.0f, true, new ds());
                    sr9 sr9VarF4 = ttf.f(pr9Var, 1.0f);
                    xhd xhdVarA3 = uhd.a(ee0Var4, qg1Var, uu5Var2, 6);
                    int iHashCode4 = Long.hashCode(uu5Var2.U);
                    scb scbVarM4 = uu5Var2.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarF4);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, xhdVarA3);
                    tl8.P(e00Var2, uu5Var2, scbVarM4);
                    tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF5);
                    String strJ = bjb.j(kpdVar.i, "%");
                    String strD1 = ual.d0(R.string.screen_time_waking_share, uu5Var2);
                    if (i4 > 0) {
                        uu5Var2.i0(1721402198);
                        z = false;
                        uu5Var2.r(false);
                        strL = "+" + i4 + "%";
                    } else {
                        z = false;
                        if (i4 < 0) {
                            uu5Var2.i0(1721405717);
                            uu5Var2.r(false);
                            strL = i4 + "%";
                        } else {
                            strL = cg5.l(uu5Var2, 1721408091, R.string.screen_time_delta_same, uu5Var2, false);
                        }
                    }
                    String str2 = strL;
                    if (i4 > 0) {
                        uu5Var2.i0(1721413847);
                        uu5Var2.r(z);
                        j = -71905839958458368L;
                    } else if (i4 < 0) {
                        uu5Var2.i0(1721416373);
                        uu5Var2.r(z);
                        j = -10914851928932352L;
                    } else {
                        uu5Var2.i0(1721418556);
                        j = ((pl8) uu5Var2.k(zk4Var)).a.s;
                        uu5Var2.r(z);
                    }
                    ipd.c(strJ, strD1, str2, j, ttf.h(aidVar.b(1.0f, pr9Var, true), 96.0f), uu5Var2, 0);
                    ayc.k(uu5Var2, aidVar.b(1.0f, pr9Var, true));
                    uu5Var2.r(true);
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                lsd lsdVar = (lsd) obj4;
                zhd zhdVar = (zhd) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                zhdVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? uu5Var3.g(zhdVar) : uu5Var3.i(zhdVar) ? 4 : 2;
                }
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    cx cxVar = new cx(android.R.drawable.ic_menu_search);
                    tx5 tx5Var = tx5.a;
                    lt4.i(cxVar, null, a7e.c1(tx5Var, 20.0f), 0, new cm2(new vmb(lsdVar.a.d(-9191440634341228544L, -9173638170992967680L), (byte) 9)), uu5Var3, 32816, 8);
                    h6e.O(a7e.i1(tx5Var, 12.0f), uu5Var3, 0);
                    a7e.p0(lsdVar.b, zhd.a(), new s5h(lsdVar.a.d(-9191440634341228544L, -9173638170992967680L), new e6h(qt.D(13)), null, 124), 1, uu5Var3, 3072, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                fge fgeVar = (fge) obj4;
                mge mgeVar = (mge) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                mgeVar.getClass();
                qfe qfeVar = mgeVar.c;
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= (iIntValue4 & 8) == 0 ? uu5Var4.g(mgeVar) : uu5Var4.i(mgeVar) ? 4 : 2;
                }
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    Context context = (Context) uu5Var4.k(st.b);
                    String strD2 = ual.d0(R.string.settings_category_summary_separator, uu5Var4);
                    boolean zE = uu5Var4.e(fgeVar.ordinal()) | uu5Var4.g(qfeVar) | uu5Var4.g(strD2);
                    Object objT2 = uu5Var4.T();
                    jy1 jy1Var = a13.a;
                    if (zE || objT2 == jy1Var) {
                        Iterable iterable = (Iterable) jk8.R(fgeVar, ege.c);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            vl2.x0(arrayList2, ((fce) it.next()).c);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj6 = arrayList2.get(i5);
                            i5++;
                            if (z6e.Z((ece) obj6, qfeVar)) {
                                arrayList3.add(obj6);
                            }
                        }
                        objT2 = ql2.R0(ql2.q1(arrayList3, 3), strD2, null, null, new hyd((Object) context, (Object) mgeVar, (byte) 2), 30);
                        uu5Var4.t0(objT2);
                    }
                    String str3 = (String) objT2;
                    wzi wziVarA = zl9.a(uu5Var4);
                    e4a e4aVarB = zsk.B(((gba) d26.R(r1d.a(gba.class), wziVarA, null, (szi) uu5Var4.k(zl9.a), v76.I(wziVarA), uu5Var4)).c, uu5Var4);
                    jw6 jw6Var = fgeVar.v;
                    String strD3 = ual.d0(fgeVar.u, uu5Var4);
                    boolean zE2 = ((iIntValue4 & 14) == 4 || ((iIntValue4 & 8) != 0 && uu5Var4.i(mgeVar))) | uu5Var4.e(fgeVar.ordinal());
                    Object objT3 = uu5Var4.T();
                    if (zE2 || objT3 == jy1Var) {
                        objT3 = new d8c(mgeVar, fgeVar, (byte) 27);
                        uu5Var4.t0(objT3);
                    }
                    et5 et5Var = (et5) objT3;
                    deb debVar = (deb) e4aVarB.getValue();
                    vaa vaaVar = fgeVar.w;
                    debVar.getClass();
                    if (vaaVar == null || debVar.isEmpty()) {
                        z2 = false;
                    } else {
                        Iterator<E> it2 = debVar.iterator();
                        while (it2.hasNext()) {
                            ((uaa) it2.next()).getClass();
                            if (vaa.q == vaaVar) {
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    s6e.a(jw6Var, strD3, str3, et5Var, 0L, false, false, z2, uu5Var4, 0, 112);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                sre sreVar = (sre) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= uu5Var5.h(zBooleanValue) ? 4 : 2;
                }
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    rs6.a(zBooleanValue ? ez1.t() : sreVar.c, null, ttf.p(pr9Var, 18.0f), 0L, uu5Var5, 48, 8);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                bwf bwfVar = (bwf) obj4;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    if (bwfVar.c) {
                        i = 1696501450;
                        i2 = R.string.smart_list_device_only;
                        r13 = 0;
                    } else {
                        r13 = 0;
                        i = 1696503369;
                        i2 = R.string.smart_list_no_results;
                    }
                    h6e.l(r13, uu5Var6, cg5.l(uu5Var6, i, i2, uu5Var6, r13));
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                axf axfVar = (axf) obj4;
                ArrayList arrayList4 = axfVar.a;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    pr9 pr9Var2 = pr9.q;
                    sr9 sr9VarJ1 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var2, 1.0f), bf3.a0(uu5Var7), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var7, 0);
                    int iHashCode5 = Long.hashCode(uu5Var7.U);
                    scb scbVarM5 = uu5Var7.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var7, sr9VarJ1);
                    u03.d.getClass();
                    uu5Var7.m0();
                    if (uu5Var7.T) {
                        uu5Var7.l(za7Var);
                    } else {
                        uu5Var7.w0();
                    }
                    tl8.P(akd.y, uu5Var7, bo2VarA2);
                    tl8.P(akd.x, uu5Var7, scbVarM5);
                    tl8.P(akd.z, uu5Var7, Integer.valueOf(iHashCode5));
                    tl8.K(uu5Var7);
                    tl8.P(akd.w, uu5Var7, sr9VarF6);
                    qf2.d(0, 30, null, uu5Var7, null, ual.d0(R.string.smart_list_recipe_title, uu5Var7), null, false);
                    z6e.q(axfVar.a(), uu5Var7, 0);
                    if (ql2.e1(ql2.e1(arrayList4, ql2.D1(axfVar.a())), ql2.D1(axfVar.b())).isEmpty()) {
                        r14 = 0;
                        uu5Var7.i0(-773387335);
                        uu5Var7.r(false);
                    } else {
                        bvc.p(16.0f, -773489201, uu5Var7, uu5Var7, pr9Var2);
                        r14 = 0;
                        z6e.q(ql2.e1(ql2.e1(arrayList4, ql2.D1(axfVar.a())), ql2.D1(axfVar.b())), uu5Var7, 0);
                        uu5Var7.r(false);
                    }
                    if (axfVar.b().isEmpty()) {
                        uu5Var7.i0(-773238535);
                        uu5Var7.r(r14);
                    } else {
                        bvc.p(16.0f, -773339440, uu5Var7, uu5Var7, pr9Var2);
                        z6e.q(axfVar.b(), uu5Var7, r14);
                        uu5Var7.r(r14);
                    }
                    if (arrayList4.size() > axfVar.a().size()) {
                        uu5Var7.i0(-772850663);
                        uu5Var7.r(r14);
                    } else {
                        uu5Var7.i0(-773173993);
                        String strD4 = ual.d0(R.string.smart_list_recipe_all, uu5Var7);
                        zk4 zk4Var2 = sl8.a;
                        r4h.b(strD4, leg.J0(pr9Var2, 4.0f, 16.0f, 4.0f, 0.0f, 8), ((pl8) uu5Var7.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var7.k(zk4Var2)).b.k, uu5Var7, 48, 0, 131064);
                        uu5Var7.r(false);
                    }
                    String strD5 = ual.d0(R.string.smart_list_recipe_footer, uu5Var7);
                    zk4 zk4Var3 = sl8.a;
                    r4h.b(strD5, leg.J0(pr9Var2, 4.0f, 16.0f, 4.0f, 0.0f, 8), ((pl8) uu5Var7.k(zk4Var3)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var7.k(zk4Var3)).b.l, uu5Var7, 48, 0, 131064);
                    uu5Var7.r(true);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                jxf jxfVar = (jxf) obj4;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    ArrayList arrayList5 = jxfVar.b;
                    int size3 = arrayList5.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        Object obj7 = arrayList5.get(i6);
                        i6++;
                        lxf lxfVar = (lxf) obj7;
                        jhd jhdVar = khd.a;
                        String str4 = lxfVar.a;
                        boolean z4 = lxfVar.b;
                        zk4 zk4Var4 = sl8.a;
                        t5h t5hVar = ((pl8) uu5Var8.k(zk4Var4)).b.m;
                        if (z4) {
                            uu5Var8.i0(-1451744874);
                            j2 = ((pl8) uu5Var8.k(zk4Var4)).a.s;
                            uu5Var8.r(false);
                            j0hVar = j0h.d;
                        } else {
                            uu5Var8.i0(-1451657795);
                            j2 = ((pl8) uu5Var8.k(zk4Var4)).a.q;
                            uu5Var8.r(false);
                            j0hVar = null;
                        }
                        long j4 = j2;
                        j0h j0hVar2 = j0hVar;
                        sr9 sr9VarG = dtk.g(pr9Var, jhdVar);
                        if (z4) {
                            uu5Var8.i0(-1451235389);
                            ll1 ll1VarC = h8e.c(1.0f, ((pl8) uu5Var8.k(zk4Var4)).a.A);
                            sr9VarW = ual.e(pr9Var, ll1VarC.a, ll1VarC.b, jhdVar);
                            uu5Var8.r(false);
                        } else {
                            uu5Var8.i0(-1451097656);
                            sr9VarW = v76.w(pr9Var, qf2.g(((pl8) uu5Var8.k(zk4Var4)).a.r, uu5Var8), qt.e);
                            uu5Var8.r(false);
                        }
                        r4h.b(str4, leg.G0(sr9VarG.K(sr9VarW), 12.0f, 6.0f), j4, null, 0L, null, null, 0L, j0hVar2, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var8, 0, 0, 130552);
                    }
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 8:
                e00 e00Var5 = akd.w;
                e00 e00Var6 = akd.z;
                e00 e00Var7 = akd.x;
                e00 e00Var8 = akd.y;
                ls9 ls9Var = (ls9) obj4;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    uu5Var9.b0();
                } else if (ls9Var == null) {
                    uu5Var9.i0(-513086649);
                    sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 96.0f, 1);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode6 = Long.hashCode(uu5Var9.U);
                    scb scbVarM6 = uu5Var9.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var9, sr9VarH0);
                    u03.d.getClass();
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(e00Var8, uu5Var9, wa9VarC);
                    tl8.P(e00Var7, uu5Var9, scbVarM6);
                    tb2.x(iHashCode6, uu5Var9, e00Var6, uu5Var9);
                    tl8.P(e00Var5, uu5Var9, sr9VarF7);
                    r4c.a(null, ((pl8) uu5Var9.k(sl8.a)).a.a, 0.0f, 0L, 0, 0.0f, uu5Var9, 0, 61);
                    uu5Var9.r(true);
                    uu5Var9.r(false);
                } else {
                    uu5Var9.i0(-512792583);
                    uu5Var9.r(false);
                    gu3 gu3Var = gu3.a;
                    ea8 ea8VarN = gu3.N();
                    String str5 = gu3.i(gk7.x(ea8VarN.c()), true) + " " + ea8VarN.q.getYear();
                    sr9 sr9VarJ2 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var9), true), 24.0f, 0.0f, 2), 0.0f, 8.0f, 0.0f, 24.0f, 5);
                    bo2 bo2VarA3 = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var9, 6);
                    int iHashCode7 = Long.hashCode(uu5Var9.U);
                    scb scbVarM7 = uu5Var9.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var9, sr9VarJ2);
                    u03.d.getClass();
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(e00Var8, uu5Var9, bo2VarA3);
                    tl8.P(e00Var7, uu5Var9, scbVarM7);
                    tb2.x(iHashCode7, uu5Var9, e00Var6, uu5Var9);
                    tl8.P(e00Var5, uu5Var9, sr9VarF8);
                    String strD6 = ual.d0(R.string.streak_sheet_title, uu5Var9);
                    zk4 zk4Var5 = sl8.a;
                    r4h.b(strD6, null, ((pl8) uu5Var9.k(zk4Var5)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var9.k(zk4Var5)).b.f, uu5Var9, 1572864, 0, 131002);
                    r4h.b(str5, null, ((pl8) uu5Var9.k(zk4Var5)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var9.k(zk4Var5)).b.k, uu5Var9, 0, 0, 131066);
                    ayc.k(uu5Var9, ttf.h(pr9Var, 4.0f));
                    fbg.c(ls9Var.a, leg.G0(v76.w(ttf.f(pr9Var, 1.0f), qf2.g(((pl8) uu5Var9.k(zk4Var5)).a.G, uu5Var9), new z3g(16.0f, 16.0f, 16.0f, 16.0f)), 14.0f, 12.0f), uu5Var9, 0);
                    ee0 ee0Var5 = new ee0(12.0f, true, new ds());
                    sr9 sr9VarF9 = ttf.f(pr9Var, 1.0f);
                    qg1 qg1Var2 = xe8.D;
                    xhd xhdVarA4 = uhd.a(ee0Var5, qg1Var2, uu5Var9, 6);
                    int iHashCode8 = Long.hashCode(uu5Var9.U);
                    scb scbVarM8 = uu5Var9.m();
                    sr9 sr9VarF10 = v7h.f0(uu5Var9, sr9VarF9);
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(e00Var8, uu5Var9, xhdVarA4);
                    tl8.P(e00Var7, uu5Var9, scbVarM8);
                    tb2.x(iHashCode8, uu5Var9, e00Var6, uu5Var9);
                    tl8.P(e00Var5, uu5Var9, sr9VarF10);
                    s6e.o(String.valueOf(ls9Var.c), ual.d0(R.string.streak_label_current, uu5Var9), ual.d0(R.string.streak_sub_keep_going, uu5Var9), aidVar.b(1.0f, pr9Var, true), uu5Var9, 0);
                    s6e.o(String.valueOf(ls9Var.d), ual.d0(R.string.streak_label_previous, uu5Var9), ual.d0(R.string.streak_sub_days_active, uu5Var9), aidVar.b(1.0f, pr9Var, true), uu5Var9, 0);
                    uu5Var9.r(true);
                    ee0 ee0Var6 = new ee0(12.0f, true, new ds());
                    sr9 sr9VarF11 = ttf.f(pr9Var, 1.0f);
                    xhd xhdVarA5 = uhd.a(ee0Var6, qg1Var2, uu5Var9, 6);
                    int iHashCode9 = Long.hashCode(uu5Var9.U);
                    scb scbVarM9 = uu5Var9.m();
                    sr9 sr9VarF12 = v7h.f0(uu5Var9, sr9VarF11);
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(e00Var8, uu5Var9, xhdVarA5);
                    tl8.P(e00Var7, uu5Var9, scbVarM9);
                    tb2.x(iHashCode9, uu5Var9, e00Var6, uu5Var9);
                    tl8.P(e00Var5, uu5Var9, sr9VarF12);
                    s6e.o(String.valueOf(ls9Var.e), ual.d0(R.string.streak_label_monthly, uu5Var9), ual.d0(R.string.this_month, uu5Var9), aidVar.b(1.0f, pr9Var, true), uu5Var9, 0);
                    s6e.o(String.valueOf(ls9Var.f), ual.d0(R.string.streak_label_dropped, uu5Var9), ual.d0(R.string.this_month, uu5Var9), aidVar.b(1.0f, pr9Var, true), uu5Var9, 0);
                    uu5Var9.r(true);
                    ee0 ee0Var7 = new ee0(12.0f, true, new ds());
                    sr9 sr9VarF13 = ttf.f(pr9Var, 1.0f);
                    xhd xhdVarA6 = uhd.a(ee0Var7, qg1Var2, uu5Var9, 6);
                    int iHashCode10 = Long.hashCode(uu5Var9.U);
                    scb scbVarM10 = uu5Var9.m();
                    sr9 sr9VarF14 = v7h.f0(uu5Var9, sr9VarF13);
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(e00Var8, uu5Var9, xhdVarA6);
                    tl8.P(e00Var7, uu5Var9, scbVarM10);
                    tb2.x(iHashCode10, uu5Var9, e00Var6, uu5Var9);
                    tl8.P(e00Var5, uu5Var9, sr9VarF14);
                    s6e.o(ls9Var.g + "  (" + ls9Var.h + "%)", ual.d0(R.string.streak_label_active_days, uu5Var9), ual.d0(R.string.this_month, uu5Var9), aidVar.b(1.0f, pr9Var, true), uu5Var9, 0);
                    s6e.o(String.valueOf(ls9Var.i), ual.d0(R.string.streak_label_active_days, uu5Var9), ual.d0(R.string.streak_sub_this_year, uu5Var9), aidVar.b(1.0f, pr9Var, true), uu5Var9, 0);
                    uu5Var9.r(true);
                    uu5Var9.r(true);
                }
                return woiVar;
            case 9:
                return a(obj, obj2, obj3);
            case 10:
                h1h h1hVar = (h1h) obj4;
                int iIntValue10 = ((Integer) obj).intValue();
                int iIntValue11 = ((Integer) obj2).intValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                egi egiVar = h1hVar.I;
                r0h r0hVarC = zBooleanValue2 ? egiVar.a.c() : egiVar.f();
                long j5 = r0hVarC.v;
                if (h1hVar.L && Math.min(iIntValue10, iIntValue11) >= 0 && Math.max(iIntValue10, iIntValue11) <= r0hVarC.u.length()) {
                    int i7 = h5h.c;
                    if (iIntValue10 != ((int) (j5 >> 32)) || iIntValue11 != ((int) (j5 & 4294967295L))) {
                        long jC = ual.c(iIntValue10, iIntValue11);
                        if (zBooleanValue2 || iIntValue10 == iIntValue11) {
                            h1hVar.K.z(c6h.q);
                        } else {
                            h1hVar.K.z(c6h.u);
                        }
                        egi egiVar2 = h1hVar.I;
                        if (zBooleanValue2) {
                            egiVar2.n(jC);
                        } else {
                            egiVar2.m(jC);
                        }
                    }
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 11:
                return c(obj, obj2, obj3);
            case 12:
                return e(obj, obj2, obj3);
            default:
                w2j w2jVar = (w2j) obj4;
                kqh kqhVar = (kqh) obj;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                kqhVar.getClass();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= (iIntValue12 & 8) == 0 ? uu5Var10.g(kqhVar) : uu5Var10.i(kqhVar) ? 4 : 2;
                }
                if (uu5Var10.Y(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    hqh.a(kqhVar, null, 0.0f, null, 0L, 0L, ul8.N(-1300948897, new x2j(w2jVar, b3), uu5Var10), uu5Var10, (iIntValue12 & 14) | 805306368, 255);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
        }
    }
}
