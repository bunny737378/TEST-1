package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uj1 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ v2 t;
    public final /* synthetic */ yj1 u;

    public /* synthetic */ uj1(v2 v2Var, yj1 yj1Var, byte b) {
        this.q = b;
        this.t = v2Var;
        this.u = yj1Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        v2 v2Var = this.t;
        yj1 yj1Var = this.u;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    zb6 zb6Var = (zb6) v2Var.get(iIntValue);
                    uu5Var.i0(-2118744576);
                    boolean zI = uu5Var.i(yj1Var) | uu5Var.i(zb6Var);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new zh(yj1Var, zb6Var, (byte) 8);
                        uu5Var.t0(objT);
                    }
                    rpe.m(zb6Var, (et5) objT, uu5Var, 0);
                    uu5Var.r(false);
                }
                break;
            default:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var2.g(rl7Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    mj1 mj1Var = (mj1) v2Var.get(iIntValue3);
                    uu5Var2.i0(1991510961);
                    boolean zI2 = uu5Var2.i(yj1Var) | uu5Var2.i(mj1Var);
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new zh(yj1Var, mj1Var, (byte) 9);
                        uu5Var2.t0(objT2);
                    }
                    rpe.f(mj1Var, (et5) objT2, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
