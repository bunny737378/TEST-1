package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bcg implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ dcg u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ e4a w;

    public /* synthetic */ bcg(List list, dcg dcgVar, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = list;
        this.u = dcgVar;
        this.v = e4aVar;
        this.w = e4aVar2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.w;
        jy1 jy1Var = a13.a;
        e4a e4aVar2 = this.v;
        List list = this.t;
        dcg dcgVar = this.u;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? iIntValue2 | (uu5Var.g(qk7Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    qgc qgcVar = (qgc) list.get(iIntValue);
                    uu5Var.i0(-1770422266);
                    boolean zContains = ((ccg) e4aVar2.getValue()).d.contains(Integer.valueOf(qgcVar.a));
                    boolean zI = uu5Var.i(dcgVar) | uu5Var.i(qgcVar);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new acg(dcgVar, qgcVar, e4aVar, (byte) 1);
                        uu5Var.t0(objT);
                    }
                    q7b.h(qgcVar, zContains, (et5) objT, uu5Var, 0);
                    uu5Var.r(false);
                }
                break;
            default:
                qk7 qk7Var2 = (qk7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (uu5Var2.g(qk7Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    qgc qgcVar2 = (qgc) list.get(iIntValue3);
                    uu5Var2.i0(-833747281);
                    boolean zContains2 = ((ccg) e4aVar2.getValue()).d.contains(Integer.valueOf(qgcVar2.a));
                    boolean zI2 = uu5Var2.i(dcgVar) | uu5Var2.i(qgcVar2);
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new acg(dcgVar, qgcVar2, e4aVar, (byte) 0);
                        uu5Var2.t0(objT2);
                    }
                    q7b.h(qgcVar2, zContains2, (et5) objT2, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
