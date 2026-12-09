package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ag implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ ag(c30 c30Var, boolean z, ea6 ea6Var, et5 et5Var, c3a c3aVar, cz2 cz2Var) {
        this.q = (byte) 9;
        this.w = c30Var;
        this.t = z;
        this.x = ea6Var;
        this.u = et5Var;
        this.y = c3aVar;
        this.v = cz2Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00e6  */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        int i;
        int i2;
        Object objT;
        byte b = this.q;
        jy1 jy1Var = a13.a;
        boolean z = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.y;
        Object obj5 = this.x;
        Object obj6 = this.u;
        Object obj7 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                dg.b((gri) obj7, (wv0) obj5, (wv0) obj4, this.t, (et5) obj6, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                o7g.A((ome) obj7, (String) obj5, this.t, (gt5) obj4, (et5) obj6, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                cz1.b((String) obj7, this.t, (String) obj5, (et5) obj6, (et5) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ry1.c((String) obj7, (String) obj5, this.t, (et5) obj6, (et5) obj3, (String) obj4, (uu5) obj, nal.K(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                yy1.w((za8) obj7, (List) obj5, this.t, (et5) obj6, (et5) obj3, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 5:
                vt5 vt5Var = (vt5) obj7;
                e4a e4aVar = (e4a) obj5;
                e4a e4aVar2 = (e4a) obj4;
                e4a e4aVar3 = (e4a) obj3;
                et5 et5Var = (et5) obj6;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    boolean z2 = this.t;
                    String strD0 = ual.d0(z2 ? R.string.save : R.string.close, uu5Var);
                    boolean zH = uu5Var.h(z2) | uu5Var.g(vt5Var) | uu5Var.g(e4aVar) | uu5Var.g(e4aVar2) | uu5Var.g(e4aVar3) | uu5Var.g(et5Var);
                    Object objT2 = uu5Var.T();
                    if (zH || objT2 == jy1Var) {
                        es3 es3Var = new es3(z2, vt5Var, et5Var, e4aVar, e4aVar2, e4aVar3, (byte) 1);
                        uu5Var.t0(es3Var);
                        objT2 = es3Var;
                    }
                    in4.d(432, 16, (et5) objT2, uu5Var, null, strD0, true, false);
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                gq4.d((zfh) obj7, this.t, (et5) obj6, (gt5) obj5, (et5) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 7:
                ea6 ea6Var = (ea6) obj7;
                ArrayList arrayList = (ArrayList) obj5;
                qx3 qx3Var = (qx3) obj4;
                cz2 cz2Var = (cz2) obj3;
                et5 et5Var2 = (et5) obj6;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    m26.e(ea6Var, (yqd) arrayList.get(((c4b) qx3Var.e.u).h()), ul8.N(-81954854, new jd0(cz2Var, et5Var2, z), uu5Var2), uu5Var2, 384);
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                hw7.c((gri) obj7, (List) obj5, (xqe) obj4, this.t, (et5) obj6, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 9:
                c30 c30Var = (c30) obj7;
                ea6 ea6Var2 = (ea6) obj5;
                et5 et5Var3 = (et5) obj6;
                c3a c3aVar = (c3a) obj4;
                cz2 cz2Var2 = (cz2) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    boolean zG = uu5Var3.g(c30Var);
                    Object objT3 = uu5Var3.T();
                    if (zG || objT3 == jy1Var) {
                        objT3 = new b24(c30Var, (byte) 4);
                        uu5Var3.t0(objT3);
                    }
                    sr9 sr9VarI = pr9.q;
                    sr9 sr9VarZ = ick.Z(sr9VarI, (gt5) objT3);
                    if (z) {
                        uu5Var3.i0(2066491183);
                        sr9VarI = n86.i(ttf.p(sr9VarI, 48.0f), ea6Var2, 1.0f, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), null, false, uu5Var3, 3456, 24);
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(2066687227);
                        uu5Var3.r(false);
                    }
                    ick.g(et5Var3, sr9VarZ.K(sr9VarI), false, null, c3aVar, null, ul8.N(-1691509715, new gm(cz2Var2, (byte) 19), uu5Var3), uu5Var3, 1597440, 44);
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                vbb.a((String) obj7, (List) obj5, this.t, (et5) obj6, (gt5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                o2e.d((ol2) obj7, (c1e) obj5, this.t, (i1g) obj4, (et5) obj6, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                a7e.b0(this.t, (String) obj7, (gt5) obj5, (et5) obj6, (et5) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                s6e.f((mx6) obj7, (mx6) obj5, this.t, (t8g) obj4, (l8g) obj6, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            default:
                String str = (String) obj7;
                et5 et5Var4 = (et5) obj6;
                euh euhVar = (euh) obj5;
                e4a e4aVar4 = (e4a) obj4;
                e4a e4aVar5 = (e4a) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarF);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(ci7.l0);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, bo2VarA);
                    tl8.P(akd.x, uu5Var4, scbVarM);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF0);
                    if (xcg.X0(str)) {
                        uu5Var4.i0(-1414400595);
                        uu5Var4.r(false);
                    } else {
                        uu5Var4.i0(-1414997810);
                        b40 b40VarB = op2.b(str, uu5Var4);
                        zk4 zk4Var = sl8.a;
                        t5h t5hVar = ((pl8) uu5Var4.k(zk4Var)).b.k;
                        long j = ((pl8) uu5Var4.k(zk4Var)).a.q;
                        if (z) {
                            i2 = 3;
                        } else {
                            if (((Boolean) e4aVar4.getValue()).booleanValue()) {
                                i2 = Integer.MAX_VALUE;
                            } else {
                                i = 4;
                            }
                            sr9 sr9VarQ = ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var4, 15);
                            objT = uu5Var4.T();
                            if (objT == jy1Var) {
                                objT = new j15(e4aVar4, e4aVar5, (byte) 17);
                                uu5Var4.t0(objT);
                            }
                            r4h.c(b40VarB, sr9VarQ, j, 0L, null, 0L, null, 0L, 2, false, i, 0, null, (gt5) objT, t5hVar, uu5Var4, 0, 12583296, 110584);
                            uu5Var4.r(false);
                        }
                        i = i2;
                        sr9 sr9VarQ2 = ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var4, 15);
                        objT = uu5Var4.T();
                        if (objT == jy1Var) {
                            objT = new j15(e4aVar4, e4aVar5, (byte) 17);
                            uu5Var4.t0(objT);
                        }
                        r4h.c(b40VarB, sr9VarQ2, j, 0L, null, 0L, null, 0L, 2, false, i, 0, null, (gt5) objT, t5hVar, uu5Var4, 0, 12583296, 110584);
                        uu5Var4.r(false);
                    }
                    if (euhVar == null || (z && !xcg.X0(str))) {
                        uu5Var4.i0(-1413871859);
                        uu5Var4.r(false);
                    } else {
                        uu5Var4.i0(-1414214409);
                        hz1.i(euhVar, false, ayc.q(leg.J0(pr9Var, 0.0f, !xcg.X0(str) ? 8.0f : 0.0f, 0.0f, 0.0f, 13), false, null, null, et5Var4, 15), 0.0f, z ? 96.0f : 200.0f, uu5Var4, 48, 8);
                        uu5Var4.r(false);
                    }
                    if (z || !((Boolean) e4aVar5.getValue()).booleanValue()) {
                        uu5Var4.i0(-1413346099);
                        uu5Var4.r(false);
                    } else {
                        uu5Var4.i0(-1413796281);
                        String strD1 = ual.d0(((Boolean) e4aVar4.getValue()).booleanValue() ? R.string.show_less : R.string.read_more, uu5Var4);
                        t5h t5hVar2 = ((pl8) uu5Var4.k(sl8.a)).b.o;
                        po5 po5Var = po5.z;
                        long j2 = ((hc2) uu5Var4.k(p6h.g)).i;
                        sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13);
                        Object objT4 = uu5Var4.T();
                        if (objT4 == jy1Var) {
                            objT4 = new t7g(e4aVar4, (byte) 10);
                            uu5Var4.t0(objT4);
                        }
                        r4h.b(strD1, ayc.q(sr9VarJ0, false, null, null, (et5) objT4, 15), j2, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var4, 1572864, 0, 131000);
                        uu5Var4.r(false);
                    }
                    uu5Var4.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ag(ea6 ea6Var, ArrayList arrayList, qx3 qx3Var, boolean z, cz2 cz2Var, et5 et5Var) {
        this.q = (byte) 7;
        this.w = ea6Var;
        this.x = arrayList;
        this.y = qx3Var;
        this.t = z;
        this.v = cz2Var;
        this.u = et5Var;
    }

    public /* synthetic */ ag(zfh zfhVar, boolean z, et5 et5Var, gt5 gt5Var, et5 et5Var2, gt5 gt5Var2, int i) {
        this.q = (byte) 6;
        this.w = zfhVar;
        this.t = z;
        this.u = et5Var;
        this.x = gt5Var;
        this.v = et5Var2;
        this.y = gt5Var2;
    }

    public /* synthetic */ ag(gri griVar, Object obj, Object obj2, boolean z, et5 et5Var, et5 et5Var2, int i, byte b) {
        this.q = b;
        this.w = griVar;
        this.x = obj;
        this.y = obj2;
        this.t = z;
        this.u = et5Var;
        this.v = et5Var2;
    }

    public /* synthetic */ ag(Object obj, Object obj2, boolean z, et5 et5Var, et5 et5Var2, Object obj3, int i, byte b) {
        this.q = b;
        this.w = obj;
        this.x = obj2;
        this.t = z;
        this.u = et5Var;
        this.v = et5Var2;
        this.y = obj3;
    }

    public /* synthetic */ ag(Object obj, Object obj2, boolean z, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.q = b;
        this.w = obj;
        this.x = obj2;
        this.t = z;
        this.y = obj3;
        this.u = obj4;
        this.v = obj5;
    }

    public /* synthetic */ ag(String str, List list, boolean z, et5 et5Var, gt5 gt5Var, sr9 sr9Var, int i) {
        this.q = (byte) 10;
        this.w = str;
        this.x = list;
        this.t = z;
        this.u = et5Var;
        this.y = gt5Var;
        this.v = sr9Var;
    }

    public /* synthetic */ ag(String str, boolean z, et5 et5Var, euh euhVar, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 14;
        this.w = str;
        this.t = z;
        this.u = et5Var;
        this.x = euhVar;
        this.y = e4aVar;
        this.v = e4aVar2;
    }

    public /* synthetic */ ag(String str, boolean z, String str2, et5 et5Var, et5 et5Var2, gt5 gt5Var, int i) {
        this.q = (byte) 2;
        this.w = str;
        this.t = z;
        this.x = str2;
        this.u = et5Var;
        this.v = et5Var2;
        this.y = gt5Var;
    }

    public /* synthetic */ ag(boolean z, vt5 vt5Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, et5 et5Var) {
        this.q = (byte) 5;
        this.t = z;
        this.w = vt5Var;
        this.x = e4aVar;
        this.y = e4aVar2;
        this.v = e4aVar3;
        this.u = et5Var;
    }

    public /* synthetic */ ag(boolean z, String str, gt5 gt5Var, et5 et5Var, et5 et5Var2, et5 et5Var3, int i) {
        this.q = (byte) 12;
        this.t = z;
        this.w = str;
        this.x = gt5Var;
        this.u = et5Var;
        this.v = et5Var2;
        this.y = et5Var3;
    }
}
