package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tx1 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ tx1(String str, v2 v2Var, boolean z, List list, et5 et5Var, t8g t8gVar, l8g l8gVar) {
        this.q = (byte) 8;
        this.u = str;
        this.x = v2Var;
        this.t = z;
        this.y = list;
        this.v = et5Var;
        this.z = t8gVar;
        this.w = l8gVar;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:91:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:93:0x02fb  */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        boolean z;
        i4 i4Var;
        qgi qgiVarV;
        Boolean bool;
        uu5 uu5Var2;
        Integer numValueOf;
        Integer num;
        uu5 uu5Var3;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        boolean z2 = this.t;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        byte b2 = 16;
        Object obj4 = this.w;
        Object obj5 = this.z;
        Object obj6 = this.v;
        Object obj7 = this.y;
        Object obj8 = this.x;
        Object obj9 = this.u;
        switch (b) {
            case 0:
                String str = (String) obj9;
                String str2 = (String) obj8;
                hc3 hc3Var = (hc3) obj7;
                xqe xqeVar = (xqe) obj5;
                et5 et5Var = (et5) obj6;
                e4a e4aVar = (e4a) obj4;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var4.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    pg1 pg1Var = xe8.G;
                    be0 be0Var = jn4.c;
                    bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var4, 48);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var4, bo2VarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var4, scbVarM);
                    Integer numValueOf2 = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var4, numValueOf2);
                    tl8.K(uu5Var4);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var4, sr9VarF0);
                    sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var4), true);
                    bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var4, 0);
                    int iHashCode2 = Long.hashCode(uu5Var4.U);
                    scb scbVarM2 = uu5Var4.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarC0);
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(e00Var, uu5Var4, bo2VarA2);
                    tl8.P(e00Var2, uu5Var4, scbVarM2);
                    tb2.x(iHashCode2, uu5Var4, e00Var3, uu5Var4);
                    tl8.P(e00Var4, uu5Var4, sr9VarF1);
                    r4h.b(ual.d0(R.string.currently_watching, uu5Var4), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var4).g, uu5Var4, 1572864, 0, 131006);
                    ayc.k(uu5Var4, ttf.h(pr9Var, 12.0f));
                    r4h.b(ual.e0(R.string.currently_watching_message, new Object[]{str2}, uu5Var4), null, akd.n(uu5Var4).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var4).k, uu5Var4, 0, 0, 131066);
                    uu5Var4.r(true);
                    if (str != null) {
                        bvc.p(16.0f, -1374223209, uu5Var4, uu5Var4, pr9Var);
                        yy1.d(0, uu5Var4, null, str);
                        uu5Var4.r(false);
                    } else {
                        uu5Var4.i0(-1374096357);
                        uu5Var4.r(false);
                    }
                    sr9 sr9VarD = cg5.d(pr9Var, 24.0f, uu5Var4, pr9Var, 1.0f);
                    xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var4, 6);
                    int iHashCode3 = Long.hashCode(uu5Var4.U);
                    scb scbVarM3 = uu5Var4.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarD);
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(e00Var, uu5Var4, xhdVarA);
                    tl8.P(e00Var2, uu5Var4, scbVarM3);
                    tb2.x(iHashCode3, uu5Var4, e00Var3, uu5Var4);
                    tl8.P(e00Var4, uu5Var4, sr9VarF2);
                    boolean zI = uu5Var4.i(hc3Var) | uu5Var4.g(xqeVar);
                    Object objT = uu5Var4.T();
                    if (zI || objT == jy1Var) {
                        objT = new u01((byte) 5, e4aVar, hc3Var, xqeVar);
                        uu5Var4.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    sr9 sr9VarJ = ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2);
                    boolean z3 = !z2;
                    z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                    s1b s1bVar = qr1.a;
                    rpe.j(et5Var2, sr9VarJ, z3, z3gVar, qr1.b(qf2.g(akd.n(uu5Var4).r, uu5Var4), akd.n(uu5Var4).q, 0L, 0L, uu5Var4, 12), null, null, null, null, pyk.l, uu5Var4, 805306368, 480);
                    et5 et5VarZ = qgl.Z(17, et5Var, uu5Var4, 0);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    rpe.j(et5VarZ, ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2), z3, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qr1.b(akd.n(uu5Var4).a, akd.n(uu5Var4).b, 0L, 0L, uu5Var4, 12), null, null, null, null, ul8.N(1697107378, new u10((byte) 2, z2), uu5Var4), uu5Var4, 805306368, 480);
                    uu5Var4.r(true);
                    uu5Var4.r(true);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 1:
                String str3 = (String) obj9;
                h38 h38Var = (h38) obj8;
                et5 et5Var3 = (et5) obj6;
                List list = (List) obj7;
                gt5 gt5Var = (gt5) obj5;
                e4a e4aVar2 = (e4a) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var5.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    u56 u56Var = new u56(85.0f);
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    ee0 ee0Var = new ee0(8.0f, true, new ds());
                    ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                    s1b s1bVarM = leg.M(20.0f, 0.0f, 20.0f, 32.0f, 2);
                    boolean z4 = this.t;
                    boolean zH = uu5Var5.h(z4) | uu5Var5.g(str3) | uu5Var5.i(h38Var) | uu5Var5.g(et5Var3) | uu5Var5.i(list) | uu5Var5.g(gt5Var);
                    Object objT2 = uu5Var5.T();
                    if (zH || objT2 == jy1Var) {
                        rh1 rh1Var = new rh1(et5Var3, gt5Var, h38Var, e4aVar2, str3, list, z4);
                        uu5Var5.t0(rh1Var);
                        objT2 = rh1Var;
                    }
                    jn4.n(u56Var, sr9VarF, null, s1bVarM, ee0Var2, ee0Var, null, false, null, null, (gt5) objT2, uu5Var5, 1772592, 1940);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 2:
                v2 v2Var = (v2) obj9;
                v2 v2Var2 = (v2) obj8;
                v2 v2Var3 = (v2) obj7;
                gt5 gt5Var2 = (gt5) obj5;
                et5 et5Var4 = (et5) obj6;
                gt5 gt5Var3 = (gt5) obj4;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var6.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ry1.i(v2Var, v2Var2, v2Var3, this.t, null, null, gt5Var2, null, et5Var4, gt5Var3, uu5Var6, 0, 176);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 3:
                ue6 ue6Var = (ue6) obj9;
                cz2 cz2Var = (cz2) obj8;
                et5 et5Var5 = (et5) obj6;
                d5d d5dVar = (d5d) obj7;
                e4a e4aVar3 = (e4a) obj4;
                et5 et5Var6 = (et5) obj5;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var7.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    uu5Var7.b0();
                    return woiVar;
                }
                sr9 sr9VarJ1 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var7), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var7, 48);
                int iHashCode4 = Long.hashCode(uu5Var7.U);
                scb scbVarM4 = uu5Var7.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var7, sr9VarJ1);
                u03.d.getClass();
                uu5Var7.m0();
                if (uu5Var7.T) {
                    uu5Var7.l(za7Var);
                } else {
                    uu5Var7.w0();
                }
                e00 e00Var5 = akd.y;
                tl8.P(e00Var5, uu5Var7, bo2VarA3);
                e00 e00Var6 = akd.x;
                tl8.P(e00Var6, uu5Var7, scbVarM4);
                Integer numValueOf3 = Integer.valueOf(iHashCode4);
                e00 e00Var7 = akd.z;
                tl8.P(e00Var7, uu5Var7, numValueOf3);
                tl8.K(uu5Var7);
                e00 e00Var8 = akd.w;
                tl8.P(e00Var8, uu5Var7, sr9VarF3);
                r4h.b(ual.d0(R.string.remove_from_history, uu5Var7), null, 0L, null, 0L, null, po5.A, 0L, null, new xyg(5), 0L, 0, false, 0, 0, null, akd.o(uu5Var7).g, uu5Var7, 1572864, 0, 129982);
                ayc.k(uu5Var7, ttf.h(pr9Var, 8.0f));
                if (ue6Var != ue6.q) {
                    uu5Var7.i0(472930509);
                    r4h.b(ual.d0(ue6Var == ue6.u ? R.string.remove_history_gated_unresolved : R.string.remove_history_gated_original, uu5Var7), null, akd.n(uu5Var7).s, null, 0L, null, null, 0L, null, new xyg(5), 0L, 0, false, 0, 0, null, akd.o(uu5Var7).k, uu5Var7, 0, 0, 130042);
                    ayc.k(uu5Var7, ttf.h(pr9Var, 16.0f));
                    cz2Var.p(uu5Var7, 0);
                    sr9 sr9VarJ2 = ttf.j(cg5.d(pr9Var, 24.0f, uu5Var7, pr9Var, 1.0f), 48.0f, 0.0f, 2);
                    z3g z3gVar2 = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                    s1b s1bVar2 = qr1.a;
                    rpe.j(et5Var5, sr9VarJ2, false, z3gVar2, qr1.b(qf2.g(akd.n(uu5Var7).r, uu5Var7), akd.n(uu5Var7).q, 0L, 0L, uu5Var7, 12), null, null, null, null, f81.R, uu5Var7, 805306368, 484);
                    uu5Var = uu5Var7;
                    uu5Var.r(false);
                    z = true;
                } else {
                    uu5Var7.i0(474494738);
                    r4h.b(ual.d0(R.string.remove_history_description, uu5Var7), null, akd.n(uu5Var7).s, null, 0L, null, null, 0L, null, new xyg(5), 0L, 0, false, 0, 0, null, akd.o(uu5Var7).k, uu5Var7, 0, 0, 130042);
                    e5d e5dVar = d5dVar.a;
                    boolean zBooleanValue = ((Boolean) e4aVar3.getValue()).booleanValue();
                    boolean zG = uu5Var7.g(e4aVar3);
                    Object objT3 = uu5Var7.T();
                    if (zG || objT3 == jy1Var) {
                        objT3 = new ixa(e4aVar3, (byte) 13);
                        uu5Var7.t0(objT3);
                    }
                    f5d.a(e5dVar, zBooleanValue, (gt5) objT3, uu5Var7, 0);
                    ayc.k(uu5Var7, ttf.h(pr9Var, 16.0f));
                    cz2Var.p(uu5Var7, 0);
                    sr9 sr9VarD2 = cg5.d(pr9Var, 24.0f, uu5Var7, pr9Var, 1.0f);
                    xhd xhdVarA2 = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var7, 6);
                    int iHashCode5 = Long.hashCode(uu5Var7.U);
                    scb scbVarM5 = uu5Var7.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var7, sr9VarD2);
                    uu5Var7.m0();
                    if (uu5Var7.T) {
                        uu5Var7.l(za7Var);
                    } else {
                        uu5Var7.w0();
                    }
                    tl8.P(e00Var5, uu5Var7, xhdVarA2);
                    tl8.P(e00Var6, uu5Var7, scbVarM5);
                    tb2.x(iHashCode5, uu5Var7, e00Var7, uu5Var7);
                    tl8.P(e00Var8, uu5Var7, sr9VarF4);
                    boolean z5 = !z2;
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    sr9 sr9VarJ3 = ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2);
                    z3g z3gVar3 = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                    s1b s1bVar3 = qr1.a;
                    rpe.j(et5Var5, sr9VarJ3, z5, z3gVar3, qr1.b(qf2.g(akd.n(uu5Var7).r, uu5Var7), akd.n(uu5Var7).q, 0L, 0L, uu5Var7, 12), null, null, null, null, f81.S, uu5Var7, 805306368, 480);
                    uu5Var = uu5Var7;
                    et5 et5VarZ2 = qgl.Z(17, et5Var6, uu5Var, 0);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    rpe.j(et5VarZ2, ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2), z5, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qr1.b(akd.n(uu5Var).a, akd.n(uu5Var).b, 0L, 0L, uu5Var, 12), null, null, null, null, ul8.N(-77704556, new u10((byte) 15, z2), uu5Var), uu5Var, 805306368, 480);
                    z = true;
                    uu5Var.r(true);
                    uu5Var.r(false);
                }
                uu5Var.r(z);
                return woiVar;
            case 4:
                List<i4> list2 = (List) obj9;
                i4 i4Var2 = (i4) obj8;
                ut5 ut5Var = (ut5) obj7;
                e4a e4aVar4 = (e4a) obj4;
                gt5 gt5Var4 = (gt5) obj5;
                e4a e4aVar5 = (e4a) obj6;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var8.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    for (i4 i4Var3 : list2) {
                        boolean z6 = i4Var2 == i4Var3;
                        wv0 wv0Var = (wv0) e4aVar4.getValue();
                        boolean z7 = this.t;
                        if (!z7) {
                            wv0Var = null;
                        }
                        boolean zH2 = uu5Var8.h(z7) | uu5Var8.g(ut5Var) | uu5Var8.g(e4aVar4) | uu5Var8.e(i4Var3.ordinal()) | uu5Var8.g(gt5Var4);
                        Object objT4 = uu5Var8.T();
                        if (zH2 || objT4 == jy1Var) {
                            objT4 = new es3(z7, ut5Var, i4Var3, gt5Var4, e4aVar4, e4aVar5, (byte) 2);
                            i4Var = i4Var3;
                            uu5Var8.t0(objT4);
                        } else {
                            i4Var = i4Var3;
                        }
                        a7e.c(i4Var, z6, wv0Var, (et5) objT4, uu5Var8, 0);
                    }
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 5:
                bqe bqeVar = (bqe) obj9;
                qgi qgiVar = (qgi) obj8;
                gt5 gt5Var5 = (gt5) obj7;
                eqe eqeVar = (eqe) obj5;
                ype ypeVar = (ype) obj6;
                c00 c00Var = (c00) obj4;
                sr9 sr9Var = (sr9) obj;
                uu5 uu5Var9 = (uu5) obj2;
                ((Integer) obj3).getClass();
                uu5Var9.i0(-1539505585);
                Object obj10 = bqeVar.a;
                uu5Var9.f0(-1996110823, obj10);
                Object objT5 = uu5Var9.T();
                if (objT5 == jy1Var) {
                    y3a y3aVar = eqeVar.A;
                    Object objG = y3aVar.g(obj10);
                    if (objG == null) {
                        objG = new loe(obj10, eqeVar);
                        y3aVar.m(obj10, objG);
                    }
                    objT5 = (loe) objG;
                    uu5Var9.t0(objT5);
                }
                loe loeVar = (loe) objT5;
                uu5Var9.f0(-1996107042, qgiVar);
                if (qgiVar != null) {
                    znk znkVar = qgiVar.a;
                    uu5Var9.i0(-1749734647);
                    obj10.toString();
                    boolean zG2 = uu5Var9.g(qgiVar);
                    Object objT6 = uu5Var9.T();
                    if (zG2 || objT6 == jy1Var) {
                        objT6 = znkVar.q();
                        uu5Var9.t0(objT6);
                    }
                    if (qgiVar.h()) {
                        objT6 = znkVar.q();
                    }
                    uu5Var9.i0(-350681326);
                    Boolean bool2 = (Boolean) gt5Var5.j(objT6);
                    bool2.getClass();
                    uu5Var9.r(false);
                    Object value = qgiVar.c.getValue();
                    uu5Var9.i0(-350681326);
                    Boolean bool3 = (Boolean) gt5Var5.j(value);
                    bool3.getClass();
                    uu5Var9.r(false);
                    qgiVarV = bki.m(qgiVar, bool2, bool3, uu5Var9, 0);
                    if (qgiVar.h()) {
                        uu5Var9.i0(782538635);
                        uu5Var9.r(false);
                    } else {
                        uu5Var9.i0(782386797);
                        Object value2 = qgiVar.d.getValue();
                        if (value2 == null) {
                            uu5Var9.i0(782437481);
                            uu5Var9.r(false);
                            bool = null;
                        } else {
                            uu5Var9.i0(782437482);
                            uu5Var9.i0(-350681326);
                            bool = (Boolean) gt5Var5.j(value2);
                            bool.getClass();
                            uu5Var9.r(false);
                            uu5Var9.r(false);
                        }
                        qgiVarV.r(bool);
                        uu5Var9.r(false);
                    }
                    uu5Var9.r(false);
                } else {
                    uu5Var9.i0(-1749488135);
                    bki.h(1, gt5Var5);
                    Boolean bool4 = (Boolean) gt5Var5.j(woiVar);
                    boolean zBooleanValue2 = bool4.booleanValue();
                    Object objT7 = uu5Var9.T();
                    if (objT7 == jy1Var) {
                        if (!loeVar.b().isEmpty()) {
                            zBooleanValue2 = !zBooleanValue2;
                        }
                        objT7 = new f4a(Boolean.valueOf(zBooleanValue2));
                        uu5Var9.t0(objT7);
                    }
                    f4a f4aVar = (f4a) objT7;
                    f4aVar.b0(bool4);
                    qgiVarV = bki.V(f4aVar, null, uu5Var9, 0, 2);
                    uu5Var9.r(false);
                }
                qgi qgiVar2 = qgiVarV;
                uu5Var9.f0(-1996048955, Boolean.valueOf(eqeVar.b()));
                jgi jgiVarN = bki.n(qgiVar2, ick.q, null, uu5Var9, 0, 2);
                uu5Var9.r(false);
                boolean zG3 = uu5Var9.g(qgiVar2);
                Object objT8 = uu5Var9.T();
                if (zG3 || objT8 == jy1Var) {
                    objT8 = new fn1(eqeVar, qgiVar2, jgiVarN, c00Var, loeVar.h);
                    uu5Var9.t0(objT8);
                }
                fn1 fn1Var = (fn1) objT8;
                f4b f4bVar = fn1Var.d;
                if (!e77.i((jgi) f4bVar.getValue(), jgiVarN)) {
                    f4bVar.setValue(jgiVarN);
                    fn1Var.h.setValue(null);
                    fn1Var.f = hn1.a;
                }
                fn1Var.e.setValue(c00Var);
                uu5Var9.r(false);
                Object objT9 = uu5Var9.T();
                boolean z8 = this.t;
                if (objT9 == jy1Var) {
                    moe moeVar = new moe(loeVar, fn1Var, z8, ypeVar, bqeVar);
                    uu5Var9.t0(moeVar);
                    objT9 = moeVar;
                }
                moe moeVar2 = (moe) objT9;
                bqeVar.c.setValue(moeVar2);
                moeVar2.w.setValue(loeVar);
                moeVar2.z.setValue(Boolean.valueOf(z8));
                moeVar2.x.setValue(fn1Var);
                moeVar2.y.setValue(zpe.b);
                moeVar2.A.setValue(ypeVar);
                b4b b4bVar = moeVar2.u;
                if (b4bVar.h() != 0.0f) {
                    b4bVar.i(0.0f);
                    c4b c4bVar = moeVar2.h().b.y;
                    c4bVar.i(c4bVar.h() + 1);
                }
                moeVar2.v.setValue(Boolean.TRUE);
                moeVar2.B.setValue(bqeVar);
                uu5Var9.r(false);
                sr9 sr9VarK = sr9Var.K(new goe(moeVar2));
                uu5Var9.r(false);
                return sr9VarK;
            case 6:
                cte cteVar = (cte) obj9;
                v2 v2Var4 = (v2) obj8;
                tdb tdbVar = (tdb) obj7;
                tdb tdbVar2 = (tdb) obj5;
                wv0 wv0Var2 = (wv0) obj6;
                gt5 gt5Var6 = (gt5) obj4;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var10.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    String str4 = cteVar.a;
                    Integer numW = h7e.W(cteVar);
                    String strP = h7e.P(cteVar);
                    sr9 sr9VarJ4 = leg.J0(pr9.q, 0.0f, 12.0f, 0.0f, 0.0f, 13);
                    boolean zG4 = uu5Var10.g(gt5Var6);
                    Object objT10 = uu5Var10.T();
                    if (zG4 || objT10 == jy1Var) {
                        objT10 = new n9c(gt5Var6, b2);
                        uu5Var10.t0(objT10);
                    }
                    c6e.t(v2Var4, tdbVar, tdbVar2, wv0Var2, str4, numW, strP, this.t, (gt5) objT10, sr9VarJ4, uu5Var10, 0);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 7:
                ecb ecbVar = (ecb) obj8;
                String str5 = (String) obj9;
                ryg rygVar = (ryg) obj7;
                t8g t8gVar = (t8g) obj5;
                k9g k9gVar = (k9g) obj4;
                et5 et5Var7 = (et5) obj6;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var11.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    boolean zG0 = c6e.g0(ecbVar);
                    mx6 mx6Var = ecbVar.l;
                    mx6 mx6Var2 = ecbVar.k;
                    if (zG0) {
                        uu5Var11.i0(1752200617);
                        z6e.f(0, uu5Var11, str5);
                        uu5Var11.r(false);
                        uu5Var2 = uu5Var11;
                    } else {
                        if (rygVar == ryg.t) {
                            uu5Var11.i0(-1516276173);
                            Iterator<E> it = mx6Var2.iterator();
                            if (it.hasNext()) {
                                numValueOf = Integer.valueOf(((gw5) it.next()).c);
                                while (it.hasNext()) {
                                    Integer numValueOf4 = Integer.valueOf(((gw5) it.next()).c);
                                    if (numValueOf.compareTo(numValueOf4) < 0) {
                                        numValueOf = numValueOf4;
                                    }
                                }
                            } else {
                                numValueOf = null;
                            }
                            int iIntValue8 = numValueOf != null ? numValueOf.intValue() : 0;
                            Iterator<E> it2 = mx6Var.iterator();
                            if (it2.hasNext()) {
                                Integer numValueOf5 = Integer.valueOf(((gw5) it2.next()).c);
                                while (it2.hasNext()) {
                                    Integer numValueOf6 = Integer.valueOf(((gw5) it2.next()).c);
                                    if (numValueOf5.compareTo(numValueOf6) < 0) {
                                        numValueOf5 = numValueOf6;
                                    }
                                }
                                num = numValueOf5;
                            } else {
                                num = null;
                            }
                            int iMax = Math.max(iIntValue8, num != null ? num.intValue() : 0);
                            if (iMax < 1) {
                                iMax = 1;
                            }
                            z6e.h(z6e.m0(iMax, uu5Var11, mx6Var2), z6e.m0(iMax, uu5Var11, mx6Var), t8gVar, k9gVar, et5Var7, uu5Var11, 0);
                            uu5Var2 = uu5Var11;
                            uu5Var2.r(false);
                        } else {
                            uu5Var2 = uu5Var11;
                            if (rygVar == ryg.u) {
                                uu5Var2.i0(-1515649601);
                                z6e.h(z6e.f0(ecbVar.m, uu5Var2), z6e.f0(ecbVar.n, uu5Var2), t8gVar, k9gVar, et5Var7, uu5Var2, 0);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(-1515378289);
                                uu5Var2.r(false);
                            }
                        }
                        if (c6e.l0(ecbVar, z2)) {
                            uu5Var2.i0(-1515325124);
                            if (rygVar == null || c6e.g0(ecbVar)) {
                                uu5Var2.i0(-1515277601);
                                jz1.l(leg.H0(pr9Var, 16.0f, 0.0f, 2), 1.0f, t8gVar.b, uu5Var2, 48, 0);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(-1515046961);
                                uu5Var2.r(false);
                            }
                            z6e.c(ecbVar.y, t8gVar, k9gVar, et5Var7, uu5Var2, 0);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-1514968593);
                            uu5Var2.r(false);
                        }
                    }
                    if (c6e.l0(ecbVar, z2)) {
                        uu5Var2.i0(-1515325124);
                        if (rygVar == null) {
                            uu5Var2.i0(-1515277601);
                            jz1.l(leg.H0(pr9Var, 16.0f, 0.0f, 2), 1.0f, t8gVar.b, uu5Var2, 48, 0);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-1515277601);
                            jz1.l(leg.H0(pr9Var, 16.0f, 0.0f, 2), 1.0f, t8gVar.b, uu5Var2, 48, 0);
                            uu5Var2.r(false);
                        }
                        z6e.c(ecbVar.y, t8gVar, k9gVar, et5Var7, uu5Var2, 0);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-1514968593);
                        uu5Var2.r(false);
                    }
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            default:
                String str6 = (String) obj9;
                v2 v2Var5 = (v2) obj8;
                List list3 = (List) obj7;
                et5 et5Var8 = (et5) obj6;
                t8g t8gVar2 = (t8g) obj5;
                l8g l8gVar = (l8g) obj4;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var12.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    a7e.I(str6, v2Var5 != null ? Integer.valueOf(v2Var5.b()) : null, uu5Var12, 0);
                    ayc.k(uu5Var12, ttf.h(pr9Var, 12.0f));
                    if (z2) {
                        uu5Var12.i0(1260179620);
                        a7e.w(3, ul8.N(-1036613600, new ue2(t8gVar2, (byte) 7), uu5Var12), uu5Var12, 54);
                        uu5Var12.r(false);
                    } else if (list3.isEmpty()) {
                        uu5Var12.i0(1260665731);
                        uu5Var12.r(false);
                    } else {
                        uu5Var12.i0(1260520620);
                        a7e.w(list3.size(), ul8.N(-240632617, new b6(list3, l8gVar, (byte) 12), uu5Var12), uu5Var12, 48);
                        uu5Var12.r(false);
                    }
                    if (et5Var8 != null) {
                        uu5Var12.i0(1260713626);
                        int iB = (v2Var5 != null ? v2Var5.b() : 0) - 9;
                        sr9 sr9VarF5 = ttf.f(pr9Var, 1.0f);
                        xhd xhdVarA3 = uhd.a(jn4.a, xe8.D, uu5Var12, 0);
                        int iHashCode6 = Long.hashCode(uu5Var12.U);
                        scb scbVarM6 = uu5Var12.m();
                        sr9 sr9VarF6 = v7h.f0(uu5Var12, sr9VarF5);
                        u03.d.getClass();
                        uu5Var12.m0();
                        if (uu5Var12.T) {
                            uu5Var12.l(za7Var);
                        } else {
                            uu5Var12.w0();
                        }
                        tl8.P(akd.y, uu5Var12, xhdVarA3);
                        tl8.P(akd.x, uu5Var12, scbVarM6);
                        tl8.P(akd.z, uu5Var12, Integer.valueOf(iHashCode6));
                        tl8.K(uu5Var12);
                        tl8.P(akd.w, uu5Var12, sr9VarF6);
                        if (iB > 0) {
                            uu5Var12.i0(87412504);
                            h9g.m(ual.e0(R.string.stats_more_count, new Object[]{Integer.valueOf(iB)}, uu5Var12), et5Var8, null, null, null, uu5Var12, 0, 28);
                            uu5Var3 = uu5Var12;
                        } else {
                            uu5Var3 = uu5Var12;
                            uu5Var3.i0(-1585103751);
                        }
                        uu5Var3.r(false);
                        ayc.k(uu5Var3, new xj7(1.0f, true));
                        h9g.m(ual.d0(R.string.stats_view_profile, uu5Var3), et5Var8, null, "›", null, uu5Var3, 3072, 20);
                        uu5Var3.r(true);
                        uu5Var3.r(false);
                    } else {
                        uu5Var12.i0(1261091299);
                        uu5Var12.r(false);
                    }
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ tx1(et5 et5Var, gt5 gt5Var, h38 h38Var, e4a e4aVar, String str, List list, boolean z) {
        this.q = (byte) 1;
        this.t = z;
        this.u = str;
        this.x = h38Var;
        this.v = et5Var;
        this.y = list;
        this.z = gt5Var;
        this.w = e4aVar;
    }

    public /* synthetic */ tx1(ue6 ue6Var, cz2 cz2Var, et5 et5Var, d5d d5dVar, e4a e4aVar, boolean z, et5 et5Var2) {
        this.q = (byte) 3;
        this.u = ue6Var;
        this.x = cz2Var;
        this.v = et5Var;
        this.y = d5dVar;
        this.w = e4aVar;
        this.t = z;
        this.z = et5Var2;
    }

    public /* synthetic */ tx1(ecb ecbVar, String str, ryg rygVar, t8g t8gVar, k9g k9gVar, et5 et5Var, boolean z) {
        this.q = (byte) 7;
        this.x = ecbVar;
        this.u = str;
        this.y = rygVar;
        this.z = t8gVar;
        this.w = k9gVar;
        this.v = et5Var;
        this.t = z;
    }

    public /* synthetic */ tx1(cte cteVar, v2 v2Var, tdb tdbVar, tdb tdbVar2, wv0 wv0Var, boolean z, gt5 gt5Var) {
        this.q = (byte) 6;
        this.u = cteVar;
        this.x = v2Var;
        this.y = tdbVar;
        this.z = tdbVar2;
        this.v = wv0Var;
        this.t = z;
        this.w = gt5Var;
    }

    public /* synthetic */ tx1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, Object obj6, byte b) {
        this.q = b;
        this.u = obj;
        this.x = obj2;
        this.y = obj3;
        this.z = obj4;
        this.t = z;
        this.v = obj5;
        this.w = obj6;
    }

    public /* synthetic */ tx1(v2 v2Var, v2 v2Var2, v2 v2Var3, boolean z, gt5 gt5Var, et5 et5Var, gt5 gt5Var2) {
        this.q = (byte) 2;
        this.u = v2Var;
        this.x = v2Var2;
        this.y = v2Var3;
        this.t = z;
        this.z = gt5Var;
        this.v = et5Var;
        this.w = gt5Var2;
    }

    public /* synthetic */ tx1(List list, i4 i4Var, ut5 ut5Var, boolean z, e4a e4aVar, gt5 gt5Var, e4a e4aVar2) {
        this.q = (byte) 4;
        this.u = list;
        this.x = i4Var;
        this.y = ut5Var;
        this.t = z;
        this.w = e4aVar;
        this.z = gt5Var;
        this.v = e4aVar2;
    }
}
