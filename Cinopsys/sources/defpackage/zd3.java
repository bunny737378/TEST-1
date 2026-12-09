package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zd3 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ String u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ zd3(List list, String str, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = str;
        this.v = gt5Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.u;
        List list = this.t;
        gt5 gt5Var = this.v;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (uu5Var.g(qk7Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    hf0 hf0Var = (hf0) list.get(iIntValue);
                    uu5Var.i0(-55882919);
                    yy1.a(hf0Var, e77.i(hf0Var.b, str), gt5Var, uu5Var, 0);
                    uu5Var.r(false);
                }
                break;
            default:
                rl7 rl7Var = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var2.g(rl7Var) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    nfh nfhVar = (nfh) list.get(iIntValue3);
                    uu5Var2.i0(515592715);
                    String strU = dbb.U(nfhVar.a, nfhVar.b);
                    boolean zI = e77.i(str, nfhVar.a);
                    boolean zG = uu5Var2.g(gt5Var) | uu5Var2.i(nfhVar);
                    Object objT = uu5Var2.T();
                    if (zG || objT == a13.a) {
                        objT = new rkc(gt5Var, nfhVar, (byte) 3);
                        uu5Var2.t0(objT);
                    }
                    dbb.k(0, (et5) objT, uu5Var2, strU, zI);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
