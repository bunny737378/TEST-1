package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l2e implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ tdb u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ l2e(mx6 mx6Var, tdb tdbVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = tdbVar;
        this.v = gt5Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        mp4 mp4Var = mp4.q;
        tdb tdbVar = this.u;
        mx6 mx6Var = this.t;
        gt5 gt5Var = this.v;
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
                    ka4 ka4Var = (ka4) mx6Var.get(iIntValue);
                    uu5Var.i0(799537504);
                    String str = ka4Var.c;
                    int i2 = ka4Var.f;
                    String str2 = ka4Var.d;
                    String str3 = ka4Var.e;
                    List list = (List) tdbVar.get(ka4Var.a);
                    List list2 = list == null ? mp4Var : list;
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.i(ka4Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new vt7(gt5Var, ka4Var, (byte) 3);
                        uu5Var.t0(objT);
                    }
                    o2e.r(str, i2, str2, str3, list2, (et5) objT, null, null, null, null, uu5Var, 0, 960);
                    uu5Var.r(false);
                }
                break;
            default:
                qk7 qk7Var = (qk7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i3 = (iIntValue4 & 6) == 0 ? iIntValue4 | (uu5Var2.g(qk7Var) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i3 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    ka4 ka4Var2 = (ka4) mx6Var.get(iIntValue3);
                    uu5Var2.i0(-358449756);
                    String str4 = ka4Var2.c;
                    int i4 = ka4Var2.f;
                    String str5 = ka4Var2.e;
                    List list3 = (List) tdbVar.get(ka4Var2.a);
                    List list4 = list3 == null ? mp4Var : list3;
                    boolean zG2 = uu5Var2.g(gt5Var) | uu5Var2.i(ka4Var2);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new vt7(gt5Var, ka4Var2, (byte) 4);
                        uu5Var2.t0(objT2);
                    }
                    o2e.q(str4, i4, str5, list4, (et5) objT2, null, null, null, uu5Var2, 0, 224);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
