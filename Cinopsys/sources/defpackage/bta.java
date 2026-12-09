package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bta implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ fta u;

    public /* synthetic */ bta(gt5 gt5Var, fta ftaVar) {
        this.t = gt5Var;
        this.u = ftaVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        fta ftaVar = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean z = ftaVar.i;
                    List<ka4> list = ftaVar.x;
                    if (z) {
                        uu5Var.i0(1404744700);
                        lyb.g(0, uu5Var, null);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1404839529);
                        boolean zG = uu5Var.g(list);
                        Object objT = uu5Var.T();
                        Object obj3 = objT;
                        if (zG || objT == jy1Var) {
                            int iQ = kk8.Q(rl2.t0(list, 10));
                            if (iQ < 16) {
                                iQ = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                            for (ka4 ka4Var : list) {
                                linkedHashMap.put(ka4Var.a, k2a.N(ka4Var));
                            }
                            uu5Var.t0(linkedHashMap);
                            obj3 = linkedHashMap;
                        }
                        Map map = (Map) obj3;
                        boolean zG2 = uu5Var.g(gt5Var);
                        Object objT2 = uu5Var.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new u65(gt5Var, (byte) 10);
                            uu5Var.t0(objT2);
                        }
                        lyb.k(list, map, (gt5) objT2, null, uu5Var, 0);
                        uu5Var.r(false);
                    }
                } else {
                    uu5Var.b0();
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    s1b s1bVarL = leg.L(2, 16.0f);
                    ee0 ee0Var = new ee0(12.0f, true, new ds());
                    boolean zG3 = uu5Var2.g(ftaVar) | uu5Var2.g(gt5Var);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new fu6(ftaVar, gt5Var, (byte) 29);
                        uu5Var2.t0(objT3);
                    }
                    gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT3, uu5Var2, 24960, 0, 1003);
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ bta(fta ftaVar, gt5 gt5Var) {
        this.u = ftaVar;
        this.t = gt5Var;
    }
}
