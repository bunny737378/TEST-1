package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pg0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ pg0(et5 et5Var, d5g d5gVar, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, e4a e4aVar4) {
        this.q = (byte) 22;
        this.t = et5Var;
        this.u = d5gVar;
        this.w = e4aVar;
        this.v = e4aVar2;
        this.x = e4aVar3;
        this.y = e4aVar4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        mx6 mx6Var;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        byte b2 = 2;
        woi woiVar = woi.a;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.v;
        Object obj7 = this.u;
        Object obj8 = this.t;
        switch (b) {
            case 0:
                kf0 kf0Var = (kf0) obj8;
                String str = (String) obj7;
                String str2 = (String) obj6;
                e4a e4aVar = (e4a) obj5;
                tme tmeVar = (tme) obj4;
                mx6 mx6Var2 = (mx6) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    v56 v56Var = new v56(kf0Var == kf0.q ? (byte) 3 : (byte) 2);
                    s1b s1bVar = new s1b(16.0f, 12.0f, 16.0f, 12.0f);
                    ee0 ee0Var = new ee0(10.0f, true, new ds());
                    ee0 ee0Var2 = new ee0(10.0f, true, new ds());
                    boolean zG = uu5Var.g(str) | uu5Var.e(kf0Var.ordinal()) | uu5Var.g(str2) | uu5Var.g(e4aVar) | uu5Var.i(tmeVar) | uu5Var.g(mx6Var2);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        t9 t9Var = new t9(str, mx6Var2, kf0Var, str2, e4aVar, tmeVar);
                        uu5Var.t0(t9Var);
                        objT = t9Var;
                    }
                    jn4.n(v56Var, null, null, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT, uu5Var, 1772544, 1942);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                ((Integer) obj2).getClass();
                rpe.e((rkg) obj8, (Set) obj7, (gt5) obj6, (gt5) obj5, (gt5) obj4, (sr9) obj3, (uu5) obj, nal.K(196609));
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                dbg.k((lhe) obj8, (gt5) obj7, (gt5) obj6, (gt5) obj5, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 3:
                rc5 rc5Var = (rc5) obj8;
                e4a e4aVar2 = (e4a) obj5;
                ea4 ea4Var = (ea4) obj7;
                gt5 gt5Var = (gt5) obj6;
                qx3 qx3Var = (qx3) obj4;
                e4a e4aVar3 = (e4a) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    tv1 tv1Var = ((u94) e4aVar2.getValue()).a;
                    bx1 bx1Var = ((u94) e4aVar2.getValue()).b;
                    bx1 bx1Var2 = ((u94) e4aVar2.getValue()).c;
                    ew1 ew1Var = ((u94) e4aVar2.getValue()).d;
                    int iOrdinal = ((u94) e4aVar2.getValue()).a.ordinal();
                    if (iOrdinal == 0 || iOrdinal == 1) {
                        mx6Var = ((u94) e4aVar2.getValue()).w;
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        mx6Var = ((u94) e4aVar2.getValue()).v;
                    }
                    mx6 mx6Var3 = mx6Var;
                    boolean z = !((u94) e4aVar2.getValue()).x.isEmpty();
                    boolean z2 = ((u94) e4aVar2.getValue()).t;
                    boolean z3 = ((u94) e4aVar2.getValue()).u;
                    Object objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = new kt2(e4aVar3, (byte) 24);
                        uu5Var2.t0(objT2);
                    }
                    et5 et5Var = (et5) objT2;
                    boolean zG2 = uu5Var2.g(e4aVar2);
                    Object objT3 = uu5Var2.T();
                    if (zG2 || objT3 == jy1Var) {
                        objT3 = new nl1(e4aVar2, e4aVar3, b2);
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var2 = (et5) objT3;
                    Object objT4 = uu5Var2.T();
                    if (objT4 == jy1Var) {
                        objT4 = new kt2(e4aVar3, (byte) 25);
                        uu5Var2.t0(objT4);
                    }
                    et5 et5Var3 = (et5) objT4;
                    boolean zI = uu5Var2.i(ea4Var);
                    Object objT5 = uu5Var2.T();
                    if (zI || objT5 == jy1Var) {
                        objT5 = new d94(ea4Var, e4aVar3, (byte) 0);
                        uu5Var2.t0(objT5);
                    }
                    et5 et5Var4 = (et5) objT5;
                    Object objT6 = uu5Var2.T();
                    if (objT6 == jy1Var) {
                        objT6 = new kt2(e4aVar3, (byte) 26);
                        uu5Var2.t0(objT6);
                    }
                    t94.d(tv1Var, bx1Var, bx1Var2, ew1Var, rc5Var, mx6Var3, z, et5Var, et5Var2, et5Var3, et5Var4, (et5) objT6, z2, z3, uu5Var2, 817889280);
                    t94.a(((u94) e4aVar2.getValue()).C, gt5Var, ((c4b) qx3Var.e.u).h(), ((b4b) qx3Var.e.v).h(), uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 4:
                ((Integer) obj2).getClass();
                sy1.k((lk4) obj8, (et5) obj7, (et5) obj6, (et5) obj5, (sr9) obj4, (wv0) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 5:
                mxc mxcVar = (mxc) obj8;
                v2 v2Var = (v2) obj7;
                tdb tdbVar = (tdb) obj6;
                e4a e4aVar4 = (e4a) obj5;
                b4b b4bVar = (b4b) obj4;
                ut5 ut5Var = (ut5) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k3b k3bVar = (k3b) e4aVar4.getValue();
                    boolean zG3 = uu5Var3.g(e4aVar4);
                    Object objT7 = uu5Var3.T();
                    if (zG3 || objT7 == jy1Var) {
                        objT7 = new vj3(e4aVar4, (byte) 10);
                        uu5Var3.t0(objT7);
                    }
                    qw4.n(mxcVar, v2Var, tdbVar, k3bVar, (gt5) objT7, b4bVar, ut5Var, uu5Var3, 196608);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 6:
                ((Integer) obj2).getClass();
                cs4.m((et5) obj8, (ut5) obj7, (ut5) obj6, (gt5) obj5, (gt5) obj4, (x75) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 7:
                ((Integer) obj2).getClass();
                as4.l((db6) obj8, (mx6) obj3, (mx6) obj7, (mx6) obj6, (Integer) obj5, (gt5) obj4, (uu5) obj, nal.K(1));
                return woiVar;
            case 8:
                ((Integer) obj2).getClass();
                as4.r((String) obj7, (String) obj6, (String) obj8, (et5) obj5, (gt5) obj4, (sr9) obj3, (uu5) obj, nal.K(221185));
                return woiVar;
            case 9:
                ((Integer) obj2).getClass();
                a18.v((c18) obj8, (b18) obj7, (mx6) obj3, (gt5) obj6, (et5) obj5, (et5) obj4, (uu5) obj, nal.K(196609));
                return woiVar;
            case 10:
                ((Integer) obj2).getClass();
                xg7.V((yk0) obj8, (qfg) obj7, (wv0) obj6, (et5) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 11:
                fta ftaVar = (fta) obj8;
                et5 et5Var5 = (et5) obj7;
                ut5 ut5Var2 = (ut5) obj6;
                ut5 ut5Var3 = (ut5) obj4;
                e4a e4aVar5 = (e4a) obj5;
                e4a e4aVar6 = (e4a) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    boolean z4 = ftaVar.q;
                    yd9 yd9Var = ftaVar.r;
                    List list = ftaVar.p;
                    if (z4) {
                        uu5Var4.i0(394391166);
                        lyb.i(0, uu5Var4, null);
                        uu5Var4.r(false);
                    } else if (yd9Var == null || !list.isEmpty()) {
                        uu5Var4.i0(-658358635);
                        List listQ1 = ql2.q1(list, 6);
                        Object objT8 = uu5Var4.T();
                        if (objT8 == jy1Var) {
                            objT8 = new j15(e4aVar5, e4aVar6, (byte) 7);
                            uu5Var4.t0(objT8);
                        }
                        lyb.f(listQ1, ut5Var2, ut5Var3, null, (gt5) objT8, uu5Var4, 221184);
                        uu5Var4.r(false);
                    } else {
                        uu5Var4.i0(-658656545);
                        dr4.k(yd9Var, et5Var5, null, uu5Var4, 0);
                        uu5Var4.r(false);
                    }
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 12:
                ((Integer) obj2).getClass();
                fcb.n((List) obj8, (ut5) obj7, (ut5) obj6, (vt5) obj5, (wt5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                lyb.c((List) obj8, (Map) obj7, (Map) obj6, (gt5) obj5, (sr9) obj4, (gt5) obj3, (uu5) obj, nal.K(196609));
                return woiVar;
            case 14:
                ((Integer) obj2).getClass();
                n7b.l((List) obj8, (ut5) obj7, (wt5) obj6, (gt5) obj5, (v30) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 15:
                ((Integer) obj2).getClass();
                p7b.g((List) obj8, (z78) obj7, (i1g) obj6, (gt5) obj5, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(196609));
                return woiVar;
            case 16:
                ((Integer) obj2).getClass();
                h9c.d((List) obj8, (qx3) obj7, (ArrayList) obj6, (ArrayList) obj5, (s4c) obj4, (hc3) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 17:
                ((Integer) obj2).getClass();
                aab.E((evc) obj8, (mx6) obj3, (Integer) obj7, (gt5) obj6, (gt5) obj5, (sr9) obj4, (uu5) obj, nal.K(1));
                return woiVar;
            case 18:
                sr9 sr9Var = (sr9) obj8;
                p7i p7iVar = (p7i) obj7;
                iyc iycVar = (iyc) obj6;
                et5 et5Var6 = (et5) obj5;
                l76 l76Var = (l76) obj4;
                gt5 gt5Var2 = (gt5) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                    return woiVar;
                }
                sr9 sr9VarT = ttf.t(sr9Var, 300.0f);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var5, 48);
                int iHashCode = Long.hashCode(uu5Var5.U);
                scb scbVarM = uu5Var5.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarT);
                u03.d.getClass();
                uu5Var5.m0();
                if (uu5Var5.T) {
                    uu5Var5.l(ci7.l0);
                } else {
                    uu5Var5.w0();
                }
                tl8.P(akd.y, uu5Var5, bo2VarA);
                tl8.P(akd.x, uu5Var5, scbVarM);
                tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode));
                tl8.K(uu5Var5);
                tl8.P(akd.w, uu5Var5, sr9VarF0);
                if ((p7iVar != null ? p7iVar.a : 0) > 0) {
                    uu5Var5.i0(-1631356268);
                    hyc.d(p7iVar, iycVar, et5Var6, uu5Var5, 0);
                    bvc.s(pr9Var, 4.0f, uu5Var5, false);
                } else {
                    uu5Var5.i0(-1631099681);
                    uu5Var5.r(false);
                }
                boolean zI2 = uu5Var5.i(l76Var) | uu5Var5.g(gt5Var2);
                Object objT9 = uu5Var5.T();
                if (zI2 || objT9 == jy1Var) {
                    objT9 = new xva(l76Var, gt5Var2, (byte) 22);
                    uu5Var5.t0(objT9);
                }
                hyc.c(iycVar, (gt5) objT9, et5Var6, uu5Var5, 0);
                uu5Var5.r(true);
                return woiVar;
            case 19:
                sr9 sr9Var2 = (sr9) obj8;
                c30 c30Var = (c30) obj7;
                ea6 ea6Var = (ea6) obj6;
                et5 et5Var7 = (et5) obj5;
                c3a c3aVar = (c3a) obj4;
                cz2 cz2Var = (cz2) obj3;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    jhd jhdVar = khd.a;
                    zk4 zk4Var = sl8.a;
                    long j = ((pl8) uu5Var6.k(zk4Var)).a.q;
                    sr9 sr9VarP = ttf.p(sr9Var2, 48.0f);
                    boolean zG4 = uu5Var6.g(c30Var);
                    Object objT10 = uu5Var6.T();
                    if (zG4 || objT10 == jy1Var) {
                        objT10 = new b24(c30Var, (byte) 8);
                        uu5Var6.t0(objT10);
                    }
                    gjg.c(et5Var7, n86.i(ick.Z(sr9VarP, (gt5) objT10), ea6Var, 1.0f, ((pl8) uu5Var6.k(zk4Var)).a.p, null, false, uu5Var6, 384, 24), false, jhdVar, 0L, j, 0.0f, 0.0f, null, c3aVar, ul8.N(1107847575, new gm(cz2Var, (byte) 23), uu5Var6), uu5Var6, 805330944, 452);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 20:
                ((Integer) obj2).getClass();
                c6e.r((fge) obj8, (et5) obj7, (qge) obj6, (gce) obj5, (kie) obj4, (gl) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 21:
                ((Integer) obj2).getClass();
                a7e.f0((boe) obj8, (ome) obj7, (tme) obj4, (et5) obj6, (sr9) obj5, (et5) obj3, (uu5) obj, nal.K(27649));
                return woiVar;
            case 22:
                et5 et5Var8 = (et5) obj8;
                d5g d5gVar = (d5g) obj7;
                e4a e4aVar7 = (e4a) obj5;
                e4a e4aVar8 = (e4a) obj6;
                e4a e4aVar9 = (e4a) obj4;
                e4a e4aVar10 = (e4a) obj3;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    boolean zBooleanValue = ((Boolean) d5gVar.getValue()).booleanValue();
                    String str3 = ((bwf) e4aVar7.getValue()).b;
                    String strS0 = c6e.s0(((bwf) e4aVar7.getValue()).e, uu5Var7, 0);
                    boolean z5 = ((bwf) e4aVar7.getValue()).c;
                    boolean z6 = ((bwf) e4aVar7.getValue()).g != null;
                    boolean z7 = !((bwf) e4aVar7.getValue()).q.isEmpty();
                    Object objT11 = uu5Var7.T();
                    if (objT11 == jy1Var) {
                        objT11 = new fme(e4aVar8, (byte) 18);
                        uu5Var7.t0(objT11);
                    }
                    et5 et5Var9 = (et5) objT11;
                    Object objT12 = uu5Var7.T();
                    if (objT12 == jy1Var) {
                        objT12 = new fme(e4aVar9, (byte) 19);
                        uu5Var7.t0(objT12);
                    }
                    et5 et5Var10 = (et5) objT12;
                    Object objT13 = uu5Var7.T();
                    if (objT13 == jy1Var) {
                        objT13 = new fme(e4aVar10, (byte) 20);
                        uu5Var7.t0(objT13);
                    }
                    h6e.F(zBooleanValue, str3, strS0, z5, z6, z7, et5Var9, et5Var10, et5Var8, (et5) objT13, null, uu5Var7, 819462144);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 23:
                ((Integer) obj2).getClass();
                h6e.i((ecb) obj8, (y9h) obj7, (t8g) obj6, (k9g) obj5, (l8g) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 24:
                ((Integer) obj2).getClass();
                o7g.m((ArrayList) obj8, (y9h) obj7, (t8g) obj6, (ea8) obj5, (zd9) obj4, (gt5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 25:
                ((Integer) obj2).getClass();
                s6e.d((mx6) obj3, (mx6) obj8, (t8g) obj7, (l8g) obj6, (et5) obj5, (sr9) obj4, (uu5) obj, nal.K(1));
                return woiVar;
            case 26:
                ((Integer) obj2).getClass();
                s6e.q((mx6) obj3, (n15) obj8, (gt5) obj7, (t8g) obj6, (l8g) obj5, (sr9) obj4, (uu5) obj, nal.K(1));
                return woiVar;
            case 27:
                ((Integer) obj2).getClass();
                a7e.v0((mx6) obj3, (n15) obj8, (xs9) obj7, (gt5) obj6, (t8g) obj5, (l8g) obj4, (uu5) obj, nal.K(1));
                return woiVar;
            case 28:
                String str4 = (String) obj7;
                String str5 = (String) obj6;
                Integer num = (Integer) obj8;
                gfg gfgVar = (gfg) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    mhg.i(54, ul8.N(1451250598, new dne(str4, str5, num, (byte) 12), uu5Var8), ul8.N(-1268892674, new ybg(gfgVar, str6, str7, b2), uu5Var8), uu5Var8, leg.F0(ttf.f(pr9Var, 1.0f), 16.0f));
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                p6h.a((q6h) obj8, (i4) obj7, (wv0) obj6, (j7a) obj5, (y95) obj4, (cz2) obj3, (uu5) obj, nal.K(196609));
                return woiVar;
        }
    }

    public /* synthetic */ pg0(rc5 rc5Var, e4a e4aVar, ea4 ea4Var, gt5 gt5Var, qx3 qx3Var, e4a e4aVar2) {
        this.q = (byte) 3;
        this.t = rc5Var;
        this.w = e4aVar;
        this.u = ea4Var;
        this.v = gt5Var;
        this.x = qx3Var;
        this.y = e4aVar2;
    }

    public /* synthetic */ pg0(mx6 mx6Var, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.q = b;
        this.y = mx6Var;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
    }

    public /* synthetic */ pg0(c18 c18Var, b18 b18Var, mx6 mx6Var, gt5 gt5Var, et5 et5Var, et5 et5Var2, int i) {
        this.q = (byte) 9;
        this.t = c18Var;
        this.u = b18Var;
        this.y = mx6Var;
        this.v = gt5Var;
        this.w = et5Var;
        this.x = et5Var2;
    }

    public /* synthetic */ pg0(fta ftaVar, et5 et5Var, ut5 ut5Var, ut5 ut5Var2, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 11;
        this.t = ftaVar;
        this.u = et5Var;
        this.v = ut5Var;
        this.x = ut5Var2;
        this.w = e4aVar;
        this.y = e4aVar2;
    }

    public /* synthetic */ pg0(boe boeVar, ome omeVar, tme tmeVar, et5 et5Var, sr9 sr9Var, et5 et5Var2, int i) {
        this.q = (byte) 21;
        this.t = boeVar;
        this.u = omeVar;
        this.x = tmeVar;
        this.v = et5Var;
        this.w = sr9Var;
        this.y = et5Var2;
    }

    public /* synthetic */ pg0(Object obj, mx6 mx6Var, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.y = mx6Var;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
    }

    public /* synthetic */ pg0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
    }

    public /* synthetic */ pg0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
    }

    public /* synthetic */ pg0(String str, String str2, Integer num, gfg gfgVar, String str3, String str4) {
        this.q = (byte) 28;
        this.u = str;
        this.v = str2;
        this.t = num;
        this.w = gfgVar;
        this.x = str3;
        this.y = str4;
    }

    public /* synthetic */ pg0(String str, String str2, String str3, et5 et5Var, gt5 gt5Var, sr9 sr9Var, int i) {
        this.q = (byte) 8;
        this.u = str;
        this.v = str2;
        this.t = str3;
        this.w = et5Var;
        this.x = gt5Var;
        this.y = sr9Var;
    }
}
