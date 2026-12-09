package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eac implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ List u;
    public final /* synthetic */ lcc v;
    public final /* synthetic */ gt5 w;

    public /* synthetic */ eac(String str, List list, lcc lccVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = str;
        this.u = list;
        this.v = lccVar;
        this.w = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        y0e y0eVar = y0e.A;
        gt5 gt5Var = this.w;
        lcc lccVar = this.v;
        List list = this.u;
        String str = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    String strM = fk2.m(list.size(), str, " (", ")");
                    Boolean boolValueOf = Boolean.valueOf(!lccVar.k1.contains(y0eVar));
                    boolean zG = uu5Var.g(gt5Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new py9(gt5Var, (byte) 25);
                        uu5Var.t0(objT);
                    }
                    x0e.b(strM, null, null, null, null, null, null, boolValueOf, (et5) objT, 0.0f, uu5Var, 0, 0, 1278);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    String strM2 = fk2.m(list.size(), str, " (", ")");
                    Boolean boolValueOf2 = Boolean.valueOf(!lccVar.k1.contains(y0eVar));
                    boolean zG2 = uu5Var2.g(gt5Var);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new t9c(gt5Var, (byte) 7);
                        uu5Var2.t0(objT2);
                    }
                    x0e.b(strM2, null, null, null, null, null, null, boolValueOf2, (et5) objT2, 0.0f, uu5Var2, 0, 6, 254);
                }
                break;
        }
        return woiVar;
    }
}
