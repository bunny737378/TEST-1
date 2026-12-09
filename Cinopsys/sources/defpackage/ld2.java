package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ld2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ ld2(List list, qx3 qx3Var, rk6 rk6Var, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 1;
        this.t = list;
        this.u = qx3Var;
        this.v = rk6Var;
        this.w = e4aVar;
        this.x = e4aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x013f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0141  */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        mx6 mx6Var;
        rc5 rc5Var;
        boolean z3;
        byte b = this.q;
        Object obj3 = this.w;
        Object obj4 = this.v;
        woi woiVar = woi.a;
        Object obj5 = this.x;
        Object obj6 = this.u;
        Object obj7 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                bki.a((m7a) obj7, (a6a) obj6, (epa) obj4, (et5) obj3, (gt5) obj5, (uu5) obj, nal.K(1));
                return woiVar;
            case 1:
                List list = (List) obj7;
                qx3 qx3Var = (qx3) obj6;
                rk6 rk6Var = (rk6) obj4;
                e4a e4aVar = (e4a) obj3;
                e4a e4aVar2 = (e4a) obj5;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    tj6 tj6Var = (tj6) ql2.N0(((c4b) qx3Var.e.u).h(), list);
                    int i = tj6Var == null ? -1 : rj6.a[tj6Var.ordinal()];
                    if (i != -1) {
                        jy1 jy1Var = a13.a;
                        if (i == 1 || i == 2 || i == 3) {
                            uu5Var.i0(-368671073);
                            int iOrdinal = tj6Var.ordinal();
                            if (iOrdinal == 0) {
                                uj6 uj6Var = (uj6) e4aVar.getValue();
                                na4 na4Var = uj6Var.e;
                                if (na4Var == na4.z || (uj6Var.t != wv0.v && na4Var == na4.y)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                z2 = z;
                            } else if (iOrdinal != 1) {
                                z2 = false;
                            } else {
                                if (((uj6) e4aVar.getValue()).f == zb4.y) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                z2 = z;
                            }
                            wv0 wv0Var = ((uj6) e4aVar.getValue()).t;
                            na4 na4Var2 = ((uj6) e4aVar.getValue()).e;
                            zb4 zb4Var = ((uj6) e4aVar.getValue()).f;
                            e84 e84Var = ((uj6) e4aVar.getValue()).g;
                            jqf jqfVar = ((uj6) e4aVar.getValue()).h;
                            jqf jqfVar2 = ((uj6) e4aVar.getValue()).i;
                            jqf jqfVar3 = ((uj6) e4aVar.getValue()).j;
                            mx6 mx6Var2 = ((uj6) e4aVar.getValue()).m;
                            mx6 mx6Var3 = ((uj6) e4aVar.getValue()).n;
                            mx6 mx6Var4 = ((uj6) e4aVar.getValue()).o;
                            mx6 mx6Var5 = ((uj6) e4aVar.getValue()).G;
                            mx6 mx6Var6 = ((uj6) e4aVar.getValue()).H;
                            mx6 mx6Var7 = ((uj6) e4aVar.getValue()).K;
                            mx6 mx6Var8 = ((uj6) e4aVar.getValue()).p;
                            mx6 mx6Var9 = ((uj6) e4aVar.getValue()).q;
                            mx6 mx6Var10 = ((uj6) e4aVar.getValue()).L;
                            mx6 mx6Var11 = ((uj6) e4aVar.getValue()).M;
                            if (tj6Var == tj6.q) {
                                mx6Var = ((uj6) e4aVar.getValue()).I;
                                rc5Var = ((uj6) e4aVar.getValue()).m0;
                            } else {
                                mx6Var = ((uj6) e4aVar.getValue()).J;
                                rc5Var = ((uj6) e4aVar.getValue()).n0;
                            }
                            mx6 mx6Var12 = rc5Var.k;
                            int iB = ((uj6) e4aVar.getValue()).m0.b();
                            int iB2 = ((uj6) e4aVar.getValue()).n0.b();
                            boolean z4 = ((uj6) e4aVar.getValue()).x;
                            boolean z5 = ((uj6) e4aVar.getValue()).y;
                            boolean z6 = ((uj6) e4aVar.getValue()).z;
                            boolean zE = uu5Var.e(tj6Var.ordinal()) | uu5Var.i(rk6Var);
                            Object objT = uu5Var.T();
                            if (zE || objT == jy1Var) {
                                objT = new li6(tj6Var, rk6Var, e4aVar2, (byte) 0);
                                uu5Var.t0(objT);
                            }
                            et5 et5Var = (et5) objT;
                            boolean zE2 = uu5Var.e(tj6Var.ordinal());
                            Object objT2 = uu5Var.T();
                            if (zE2 || objT2 == jy1Var) {
                                objT2 = new tt(tj6Var, e4aVar2, (byte) 17);
                                uu5Var.t0(objT2);
                            }
                            et5 et5Var2 = (et5) objT2;
                            boolean zE3 = uu5Var.e(tj6Var.ordinal()) | uu5Var.i(rk6Var);
                            Object objT3 = uu5Var.T();
                            if (zE3 || objT3 == jy1Var) {
                                objT3 = new li6(tj6Var, rk6Var, e4aVar2, (byte) 1);
                                uu5Var.t0(objT3);
                            }
                            et5 et5Var3 = (et5) objT3;
                            boolean zI = uu5Var.i(rk6Var) | uu5Var.e(tj6Var.ordinal());
                            Object objT4 = uu5Var.T();
                            if (zI || objT4 == jy1Var) {
                                objT4 = new li6(rk6Var, tj6Var, e4aVar2);
                                uu5Var.t0(objT4);
                            }
                            et5 et5Var4 = (et5) objT4;
                            boolean zI2 = uu5Var.i(rk6Var);
                            Object objT5 = uu5Var.T();
                            if (zI2 || objT5 == jy1Var) {
                                objT5 = new tt(rk6Var, e4aVar2, (byte) 18);
                                uu5Var.t0(objT5);
                            }
                            et5 et5Var5 = (et5) objT5;
                            boolean zE4 = uu5Var.e(tj6Var.ordinal()) | uu5Var.i(rk6Var);
                            Object objT6 = uu5Var.T();
                            if (zE4 || objT6 == jy1Var) {
                                objT6 = new li6(tj6Var, rk6Var, e4aVar2, (byte) 3);
                                uu5Var.t0(objT6);
                            }
                            sj6.f(tj6Var, z2, wv0Var, na4Var2, zb4Var, e84Var, jqfVar, jqfVar2, jqfVar3, mx6Var2, mx6Var3, mx6Var4, mx6Var5, mx6Var6, mx6Var7, mx6Var8, mx6Var9, mx6Var10, mx6Var11, mx6Var, mx6Var12, iB, iB2, z4, z5, z6, et5Var, et5Var2, et5Var3, et5Var4, et5Var5, (et5) objT6, uu5Var, 0);
                            uu5Var.r(false);
                        } else {
                            if (i != 4) {
                                throw q8k.g(-1813009884, uu5Var, false);
                            }
                            uu5Var.i0(-1812778187);
                            if (((uj6) e4aVar.getValue()).C || ((uj6) e4aVar.getValue()).D) {
                                uu5Var.i0(-361495131);
                                ma4 ma4Var = ((uj6) e4aVar.getValue()).k;
                                la4 la4Var = ((uj6) e4aVar.getValue()).l;
                                Object objT7 = uu5Var.T();
                                if (objT7 == jy1Var) {
                                    objT7 = new sl1(e4aVar2, (byte) 4);
                                    uu5Var.t0(objT7);
                                }
                                et5 et5Var6 = (et5) objT7;
                                Object objT8 = uu5Var.T();
                                if (objT8 == jy1Var) {
                                    objT8 = new sl1(e4aVar2, (byte) 5);
                                    uu5Var.t0(objT8);
                                }
                                z3 = false;
                                sj6.o(ma4Var, la4Var, et5Var6, (et5) objT8, ((uj6) e4aVar.getValue()).C, ((uj6) e4aVar.getValue()).D, uu5Var, 3456);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-360897389);
                                uu5Var.r(false);
                                z3 = false;
                            }
                            uu5Var.r(z3);
                        }
                    } else {
                        uu5Var.i0(-1812756109);
                        uu5Var.r(false);
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                bki.c((qgi) obj7, (ngi) obj6, this.v, this.w, (id5) obj5, (uu5) obj, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ ld2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
    }
}
