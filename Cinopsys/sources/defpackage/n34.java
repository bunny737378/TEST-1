package defpackage;

import com.cinopsys.movieshows.R;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n34 implements wt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ ArrayList t;
    public final /* synthetic */ float u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ List w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ n34(ws4 ws4Var, x44 x44Var, gt5 gt5Var, float f, l8g l8gVar, ArrayList arrayList, ea6 ea6Var, ArrayList arrayList2, e4a e4aVar) {
        this.w = ws4Var;
        this.x = x44Var;
        this.y = gt5Var;
        this.u = f;
        this.z = l8gVar;
        this.t = arrayList;
        this.B = ea6Var;
        this.A = arrayList2;
        this.v = e4aVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        x44 x44Var;
        x44 x44VarA;
        uu5 uu5Var;
        boolean z;
        boolean z2;
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        e4a e4aVar = this.v;
        ArrayList arrayList = this.t;
        Object obj5 = this.B;
        Object obj6 = this.A;
        Object obj7 = this.z;
        Object obj8 = this.y;
        Object obj9 = this.x;
        List list = this.w;
        pr9 pr9Var = pr9.q;
        switch (b) {
            case 0:
                ws4 ws4Var = (ws4) list;
                x44 x44Var2 = (x44) obj9;
                gt5 gt5Var = (gt5) obj8;
                l8g l8gVar = (l8g) obj7;
                ea6 ea6Var = (ea6) obj5;
                ArrayList arrayList2 = (ArrayList) obj6;
                int iIntValue = ((Integer) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var2.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    uu5Var2.b0();
                } else {
                    z9h z9hVar = (z9h) ws4Var.get(iIntValue);
                    ccb ccbVar = (ccb) jk8.R(z9hVar, x44Var2.d);
                    if (ccbVar.d == null) {
                        ecb ecbVar = ccbVar.b;
                        float f = this.u;
                        if (ecbVar != null) {
                            uu5Var2.i0(-60725468);
                            z9hVar.getClass();
                            if (z9hVar == x44Var2.c) {
                                x44Var = x44Var2;
                                x44VarA = x44Var;
                            } else {
                                x44Var = x44Var2;
                                x44VarA = x44.a(x44Var2, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 62915583);
                            }
                            x44 x44VarA2 = x44.a(x44VarA, false, null, z9hVar, ayc.X(new k3b(z9hVar, jk8.R(z9hVar, x44Var.d))), null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108083);
                            do7 do7Var = (do7) arrayList.get(iIntValue);
                            s7g s7gVar = (s7g) arrayList2.get(iIntValue);
                            boolean zG = uu5Var2.g(e4aVar);
                            Object objT = uu5Var2.T();
                            if (zG || objT == jy1Var) {
                                objT = new kt2(e4aVar, (byte) 16);
                                uu5Var2.t0(objT);
                            }
                            c44.h(x44VarA2, gt5Var, l8gVar, do7Var, ea6Var, s7gVar, f, (et5) objT, uu5Var2, 0);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-60727810);
                            s8g.e(f, 0, uu5Var2, null);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.i0(-60739631);
                        yd9 yd9Var = ccbVar.d;
                        boolean zG2 = uu5Var2.g(gt5Var);
                        Object objT2 = uu5Var2.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new hu2(gt5Var, (byte) 3);
                            uu5Var2.t0(objT2);
                        }
                        dr4.c(yd9Var, (et5) objT2, ttf.d(pr9Var, 1.0f), null, false, null, null, uu5Var2, 384, 248);
                        uu5Var2.r(false);
                    }
                }
                break;
            default:
                cf4 cf4Var = (cf4) obj9;
                z3e z3eVar = (z3e) obj8;
                ut5 ut5Var = (ut5) obj7;
                ut5 ut5Var2 = (ut5) obj6;
                wt5 wt5Var = (wt5) obj5;
                int iIntValue3 = ((Integer) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= uu5Var3.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var3.Y(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    uu5Var3.b0();
                } else {
                    ef6 ef6Var = (ef6) ((p2e) e4aVar.getValue()).u.get(list.get(iIntValue3));
                    if (ef6Var != null) {
                        Collection collection = ef6Var.b;
                        if (!ef6Var.e || !((k0) collection).isEmpty()) {
                            if (!((k0) collection).isEmpty()) {
                                uu5Var3.i0(61664612);
                                mx6 mx6Var = ef6Var.b;
                                deb debVar = ((p2e) e4aVar.getValue()).E;
                                boolean zI = uu5Var3.i(z3eVar);
                                Object objT3 = uu5Var3.T();
                                if (zI || objT3 == jy1Var) {
                                    objT3 = new g1e(z3eVar, (byte) 6);
                                    uu5Var3.t0(objT3);
                                }
                                gt5 gt5Var2 = (gt5) objT3;
                                boolean z3 = ef6Var.e;
                                boolean z4 = ef6Var.d && list.get(iIntValue3) == ((p2e) e4aVar.getValue()).C;
                                boolean zI2 = uu5Var3.i(z3eVar);
                                Object objT4 = uu5Var3.T();
                                if (zI2 || objT4 == jy1Var) {
                                    objT4 = new r1e(z3eVar, (byte) 23);
                                    uu5Var3.t0(objT4);
                                }
                                et5 et5Var = (et5) objT4;
                                boolean z5 = z3eVar.w;
                                boolean zI3 = uu5Var3.i(z3eVar);
                                Object objT5 = uu5Var3.T();
                                if (zI3 || objT5 == jy1Var) {
                                    objT5 = new g1e(z3eVar, (byte) 7);
                                    uu5Var3.t0(objT5);
                                }
                                gt5 gt5Var3 = (gt5) objT5;
                                mx6 mx6Var2 = ((p2e) e4aVar.getValue()).v;
                                wv0 wv0Var = ((p2e) e4aVar.getValue()).S;
                                boolean z6 = ((p2e) e4aVar.getValue()).M;
                                boolean z7 = ((p2e) e4aVar.getValue()).P;
                                deb debVar2 = ((p2e) e4aVar.getValue()).Q;
                                deb debVar3 = ((p2e) e4aVar.getValue()).R;
                                boolean zI4 = uu5Var3.i(z3eVar);
                                Object objT6 = uu5Var3.T();
                                if (zI4 || objT6 == jy1Var) {
                                    objT6 = new g1e(z3eVar, (byte) 0);
                                    uu5Var3.t0(objT6);
                                }
                                gt5 gt5Var4 = (gt5) objT6;
                                boolean zI5 = uu5Var3.i(z3eVar);
                                Object objT7 = uu5Var3.T();
                                if (zI5 || objT7 == jy1Var) {
                                    objT7 = new g1e(z3eVar, (byte) 1);
                                    uu5Var3.t0(objT7);
                                }
                                o2e.f(mx6Var, debVar, gt5Var2, z3, z4, ut5Var, ut5Var2, wt5Var, et5Var, z5, gt5Var3, mx6Var2, wv0Var, z6, z7, debVar2, debVar3, gt5Var4, (gt5) objT7, ((p2e) e4aVar.getValue()).I, ttf.d(pr9Var, 1.0f), (do7) arrayList.get(iIntValue3), cf4Var.q, this.u, !xcg.X0(((p2e) e4aVar.getValue()).s), uu5Var3, 0);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(61613924);
                                if (xcg.X0(((p2e) e4aVar.getValue()).s)) {
                                    if (((pe6) list.get(iIntValue3)).c()) {
                                        uu5Var3.i0(1910211012);
                                        z2 = false;
                                        o2e.n(R.string.no_items_available, 0, 0, uu5Var3, leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, cf4Var.q, 0.0f, 0.0f, 13));
                                        uu5Var3.r(false);
                                    } else if (!z3eVar.w || z3eVar.F) {
                                        uu5Var = uu5Var3;
                                        uu5Var.i0(1911185807);
                                        z = false;
                                        o2e.n(R.string.no_items_available, 0, 0, uu5Var, leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, cf4Var.q, 0.0f, 0.0f, 13));
                                        uu5Var.r(false);
                                    } else {
                                        uu5Var3.i0(1910694364);
                                        up4.a(ual.d0(R.string.empty_history_hint, uu5Var3), cf4Var.q, null, ihk.H, uu5Var3, 3072, 4);
                                        uu5Var = uu5Var3;
                                        uu5Var.r(false);
                                        z = false;
                                    }
                                    uu5Var.r(z);
                                } else {
                                    uu5Var3.i0(1910024547);
                                    z2 = false;
                                    o2e.n(0, 0, 2, uu5Var3, leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, cf4Var.q, 0.0f, 0.0f, 13));
                                    uu5Var3.r(false);
                                }
                                z = z2;
                                uu5Var = uu5Var3;
                                uu5Var.r(z);
                            }
                        }
                    }
                    uu5Var3.i0(61602767);
                    sr9 sr9VarJ0 = leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, cf4Var.q, 0.0f, 0.0f, 13);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(ci7.l0);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, wa9VarC);
                    tl8.P(akd.x, uu5Var3, scbVarM);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var3, 0, 63);
                    uu5Var3.r(true);
                    uu5Var3.r(false);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ n34(List list, cf4 cf4Var, z3e z3eVar, ut5 ut5Var, ut5 ut5Var2, wt5 wt5Var, ArrayList arrayList, float f, e4a e4aVar) {
        this.w = list;
        this.x = cf4Var;
        this.y = z3eVar;
        this.z = ut5Var;
        this.A = ut5Var2;
        this.B = wt5Var;
        this.t = arrayList;
        this.u = f;
        this.v = e4aVar;
    }
}
