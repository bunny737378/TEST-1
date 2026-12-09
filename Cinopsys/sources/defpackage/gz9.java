package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gz9 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ gz9(List list, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = list;
        this.u = gt5Var;
        this.v = gt5Var2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        byte b2 = 2;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        gt5 gt5Var = this.v;
        gt5 gt5Var2 = this.u;
        List list = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    ee0 ee0Var = new ee0(12.0f, true, new ds());
                    boolean zI = uu5Var.i(list) | uu5Var.g(gt5Var2) | uu5Var.g(gt5Var);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new k12(list, gt5Var2, gt5Var, b2);
                        uu5Var.t0(objT);
                    }
                    gk7.d(null, null, null, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24576, 0, 1007);
                }
                break;
            case 1:
                vg8 vg8Var = (vg8) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                vg8Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? uu5Var2.g(vg8Var) : uu5Var2.i(vg8Var) ? (byte) 4 : (byte) 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var2.b0();
                } else {
                    dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(-526223282, new vsd(list, vg8Var, gt5Var2, gt5Var), uu5Var2), uu5Var2, 1573296, 57);
                }
                break;
            default:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                    boolean zI2 = uu5Var3.i(list) | uu5Var3.g(gt5Var2) | uu5Var3.g(gt5Var);
                    Object objT2 = uu5Var3.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new k12(list, gt5Var2, gt5Var, (byte) 3);
                        uu5Var3.t0(objT2);
                    }
                    gk7.d(null, null, null, ee0Var2, null, null, false, null, null, (gt5) objT2, uu5Var3, 24576, 0, 1007);
                }
                break;
        }
        return woiVar;
    }
}
