package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xfa implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ gt5 w;

    public /* synthetic */ xfa(List list, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, byte b) {
        this.q = b;
        this.t = list;
        this.u = gt5Var;
        this.v = gt5Var2;
        this.w = gt5Var3;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        List list = this.t;
        gt5 gt5Var = this.u;
        jy1 jy1Var = a13.a;
        gt5 gt5Var2 = this.v;
        gt5 gt5Var3 = this.w;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? iIntValue2 | (uu5Var.g(rl7Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    bea beaVar = (bea) list.get(iIntValue);
                    uu5Var.i0(1936315971);
                    sr9 sr9VarB = et9.b(rl7Var, true);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.g(beaVar);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new wfa(gt5Var, beaVar, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    boolean zG2 = uu5Var.g(gt5Var2) | uu5Var.g(beaVar);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new wfa(gt5Var2, beaVar, (byte) 1);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var2 = (et5) objT2;
                    boolean zG3 = uu5Var.g(gt5Var) | uu5Var.g(beaVar);
                    Object objT3 = uu5Var.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new wfa(gt5Var, beaVar, (byte) 2);
                        uu5Var.t0(objT3);
                    }
                    et5 et5Var3 = (et5) objT3;
                    boolean zG4 = uu5Var.g(gt5Var3) | uu5Var.g(beaVar);
                    Object objT4 = uu5Var.T();
                    if (zG4 || objT4 == jy1Var) {
                        objT4 = new wfa(gt5Var3, beaVar, (byte) 3);
                        uu5Var.t0(objT4);
                    }
                    k2a.g(beaVar, et5Var, et5Var2, null, true, et5Var3, (et5) objT4, uu5Var, 24576, 8);
                    uu5Var.r(true);
                    uu5Var.r(false);
                }
                break;
            default:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (uu5Var2.g(rl7Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    qti qtiVar = (qti) list.get(iIntValue3);
                    uu5Var2.i0(291949861);
                    boolean zG5 = uu5Var2.g(qtiVar) | uu5Var2.g(gt5Var);
                    Object objT5 = uu5Var2.T();
                    if (zG5 || objT5 == jy1Var) {
                        objT5 = new z4a(qtiVar, gt5Var, (byte) 4);
                        uu5Var2.t0(objT5);
                    }
                    et5 et5Var4 = (et5) objT5;
                    boolean zG6 = uu5Var2.g(qtiVar) | uu5Var2.g(gt5Var);
                    Object objT6 = uu5Var2.T();
                    if (zG6 || objT6 == jy1Var) {
                        objT6 = new z4a(qtiVar, gt5Var, (byte) 5);
                        uu5Var2.t0(objT6);
                    }
                    et5 et5Var5 = (et5) objT6;
                    boolean zG7 = uu5Var2.g(gt5Var2) | uu5Var2.g(qtiVar);
                    Object objT7 = uu5Var2.T();
                    if (zG7 || objT7 == jy1Var) {
                        objT7 = new z4a(gt5Var2, qtiVar, (byte) 6);
                        uu5Var2.t0(objT7);
                    }
                    et5 et5Var6 = (et5) objT7;
                    boolean zG8 = uu5Var2.g(gt5Var3) | uu5Var2.g(qtiVar);
                    Object objT8 = uu5Var2.T();
                    if (zG8 || objT8 == jy1Var) {
                        objT8 = new z4a(gt5Var3, qtiVar, (byte) 7);
                        uu5Var2.t0(objT8);
                    }
                    rqh.n(qtiVar, et5Var4, et5Var5, null, true, null, null, null, false, false, null, et5Var6, (et5) objT8, uu5Var2, 24576, 2024);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
