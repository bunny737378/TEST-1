package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j93 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ j93(List list, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.q = b;
        this.t = list;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
        this.y = obj5;
        this.z = obj6;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        et5 et5Var;
        byte b = this.q;
        byte b2 = 14;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        List list = this.t;
        Object obj5 = this.z;
        Object obj6 = this.u;
        Object obj7 = this.y;
        Object obj8 = this.x;
        Object obj9 = this.w;
        Object obj10 = this.v;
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
                int i2 = i;
                if (!uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    x73 x73Var = (x73) ((mx6) list).get(iIntValue);
                    uu5Var.i0(-637988432);
                    q7b.q(rl7Var, (h9d) obj6, x73Var.name(), null, false, null, ul8.N(-1405946437, new ag0(x73Var, (e4a) obj10, (p93) obj9, (hc3) obj8, (String) obj7, (cyf) obj5), uu5Var), uu5Var, (i2 & 14) | 1572864);
                    uu5Var.r(false);
                }
                break;
            case 1:
                qk7 qk7Var = (qk7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                gt5 gt5Var = (gt5) obj5;
                int i3 = (iIntValue4 & 6) == 0 ? iIntValue4 | (uu5Var2.g(qk7Var) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i3 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                int i4 = i3;
                if (!uu5Var2.Y(i4 & 1, (i4 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    w35 w35Var = (w35) list.get(iIntValue3);
                    uu5Var2.i0(230659463);
                    boolean zI = uu5Var2.i(w35Var) | uu5Var2.i((a6a) obj6) | uu5Var2.g((ut5) obj10) | uu5Var2.g((ut5) obj9) | uu5Var2.g((gt5) obj8) | uu5Var2.g((gt5) obj7);
                    Object objT = uu5Var2.T();
                    if (zI || objT == jy1Var) {
                        objT = new y65(w35Var, (a6a) obj6, (ut5) obj10, (ut5) obj9, (gt5) obj8, (gt5) obj7, (byte) 0);
                        uu5Var2.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    boolean zG = uu5Var2.g(gt5Var) | uu5Var2.i(w35Var);
                    Object objT2 = uu5Var2.T();
                    if (zG || objT2 == jy1Var) {
                        objT2 = new zh(gt5Var, w35Var, b2);
                        uu5Var2.t0(objT2);
                    }
                    cs4.e(w35Var, et5Var2, (et5) objT2, et9.a(qk7Var, true), uu5Var2, 0);
                    uu5Var2.r(false);
                }
                break;
            default:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                gt5 gt5Var2 = (gt5) obj5;
                gt5 gt5Var3 = (gt5) obj6;
                int i5 = (iIntValue6 & 6) == 0 ? iIntValue6 | (uu5Var3.g(rl7Var2) ? 4 : 2) : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i5 |= uu5Var3.e(iIntValue5) ? 32 : 16;
                }
                int i6 = i5;
                if (!uu5Var3.Y(i6 & 1, (i6 & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    eg egVar = (eg) list.get(iIntValue5);
                    uu5Var3.i0(-1803668744);
                    if (gt5Var3 == null) {
                        uu5Var3.i0(-1803632290);
                        uu5Var3.r(false);
                        et5Var = null;
                    } else {
                        uu5Var3.i0(-1803632289);
                        boolean zG2 = uu5Var3.g(gt5Var3) | uu5Var3.g(egVar);
                        Object objT3 = uu5Var3.T();
                        if (zG2 || objT3 == jy1Var) {
                            objT3 = new ds5(gt5Var3, egVar, (byte) 0);
                            uu5Var3.t0(objT3);
                        }
                        et5Var = (et5) objT3;
                        uu5Var3.r(false);
                    }
                    boolean zG3 = uu5Var3.g(egVar) | uu5Var3.i((a6a) obj10) | uu5Var3.g((gt5) obj9) | uu5Var3.g((wt5) obj8) | uu5Var3.g((gt5) obj7);
                    Object objT4 = uu5Var3.T();
                    if (zG3 || objT4 == jy1Var) {
                        objT4 = new es5(egVar, (a6a) obj10, (gt5) obj9, (wt5) obj8, (gt5) obj7);
                        uu5Var3.t0(objT4);
                    }
                    et5 et5Var3 = (et5) objT4;
                    boolean zG4 = uu5Var3.g(gt5Var2) | uu5Var3.g(egVar);
                    Object objT5 = uu5Var3.T();
                    if (zG4 || objT5 == jy1Var) {
                        objT5 = new ds5(gt5Var2, egVar, (byte) 1);
                        uu5Var3.t0(objT5);
                    }
                    lt4.d(egVar, et5Var3, (et5) objT5, et5Var, uu5Var3, 0);
                    uu5Var3.r(false);
                }
                break;
        }
        return woiVar;
    }
}
