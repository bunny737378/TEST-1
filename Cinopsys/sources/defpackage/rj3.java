package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rj3 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ rj3(List list, gt5 gt5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = list;
        this.u = gt5Var;
        this.v = e4aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        byte b2 = 10;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        e4a e4aVar = this.v;
        gt5 gt5Var = this.u;
        List<k3b> list = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    for (k3b k3bVar : list) {
                        t48 t48Var = (t48) k3bVar.q;
                        cz2 cz2VarN = ul8.N(-1541875004, new yk((String) k3bVar.t, (byte) 9), uu5Var);
                        boolean zG = uu5Var.g(gt5Var) | uu5Var.e(t48Var.ordinal());
                        Object objT = uu5Var.T();
                        if (zG || objT == jy1Var) {
                            objT = new u01(gt5Var, t48Var, e4aVar, (byte) 11);
                            uu5Var.t0(objT);
                        }
                        o7g.o(cz2VarN, (et5) objT, null, null, null, false, null, null, uu5Var, 6, 508);
                    }
                } else {
                    uu5Var.b0();
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    for (k3b k3bVar2 : list) {
                        String str = (String) k3bVar2.q;
                        cz2 cz2VarN2 = ul8.N(1088781480, new yk((String) k3bVar2.t, b2), uu5Var2);
                        boolean zG2 = uu5Var2.g(gt5Var) | uu5Var2.g(str);
                        Object objT2 = uu5Var2.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new tj3(gt5Var, str, e4aVar, (byte) 0);
                            uu5Var2.t0(objT2);
                        }
                        uu5 uu5Var3 = uu5Var2;
                        o7g.o(cz2VarN2, (et5) objT2, null, null, null, false, null, null, uu5Var3, 6, 508);
                        uu5Var2 = uu5Var3;
                    }
                } else {
                    uu5Var2.b0();
                }
                break;
            default:
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    for (k3b k3bVar3 : list) {
                        r58 r58Var = (r58) k3bVar3.q;
                        cz2 cz2VarN3 = ul8.N(1545844138, new yk((String) k3bVar3.t, (byte) 8), uu5Var4);
                        boolean zG3 = uu5Var4.g(gt5Var) | uu5Var4.e(r58Var.ordinal());
                        Object objT3 = uu5Var4.T();
                        if (zG3 || objT3 == jy1Var) {
                            objT3 = new u01(gt5Var, r58Var, e4aVar, (byte) 10);
                            uu5Var4.t0(objT3);
                        }
                        uu5 uu5Var5 = uu5Var4;
                        o7g.o(cz2VarN3, (et5) objT3, null, null, null, false, null, null, uu5Var5, 6, 508);
                        uu5Var4 = uu5Var5;
                    }
                } else {
                    uu5Var4.b0();
                }
                break;
        }
        return woiVar;
    }
}
