package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ebc implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ lcc u;
    public final /* synthetic */ ut5 v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ gt5 x;

    public /* synthetic */ ebc(mx6 mx6Var, lcc lccVar, ut5 ut5Var, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = lccVar;
        this.v = ut5Var;
        this.w = gt5Var;
        this.x = gt5Var2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        mx6 mx6Var = this.t;
        lcc lccVar = this.u;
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
                    ev1 ev1Var = (ev1) mx6Var.get(iIntValue);
                    uu5Var.i0(-667016632);
                    f4c.a(ev1Var, this.v, this.w, this.x, et9.a(qk7Var, true), lccVar.g0.contains(q7b.I(ev1Var)), true, uu5Var, 1572864, 0);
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
                    ev1 ev1Var2 = (ev1) mx6Var.get(iIntValue3);
                    uu5Var2.i0(-1380224550);
                    boolean zContains = lccVar.g0.contains(q7b.I(ev1Var2));
                    wv0 wv0Var = lccVar.z0;
                    sr9 sr9VarB = et9.b(rl7Var, true);
                    ut5 ut5Var = this.v;
                    boolean zG = uu5Var2.g(ut5Var) | uu5Var2.g(ev1Var2);
                    Object objT = uu5Var2.T();
                    jy1 jy1Var = a13.a;
                    if (zG || objT == jy1Var) {
                        objT = new n94(ut5Var, ev1Var2, (byte) 1);
                        uu5Var2.t0(objT);
                    }
                    gt5 gt5Var = (gt5) objT;
                    gt5 gt5Var2 = this.w;
                    boolean zG2 = uu5Var2.g(gt5Var2) | uu5Var2.g(ev1Var2);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new abc(gt5Var2, ev1Var2, (byte) 0);
                        uu5Var2.t0(objT2);
                    }
                    gt5 gt5Var3 = (gt5) objT2;
                    gt5 gt5Var4 = this.x;
                    boolean zG3 = uu5Var2.g(gt5Var4) | uu5Var2.g(ev1Var2);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new abc(gt5Var4, ev1Var2, (byte) 1);
                        uu5Var2.t0(objT3);
                    }
                    u6e.e(ev1Var2, gt5Var, gt5Var3, (gt5) objT3, sr9VarB, zContains, wv0Var, true, uu5Var2, 12582912, 0);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
