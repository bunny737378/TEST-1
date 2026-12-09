package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cxa implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ pxa t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ cxa(pxa pxaVar, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = pxaVar;
        this.u = gt5Var;
        this.v = gt5Var2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        pxa pxaVar = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    v76.d(Boolean.valueOf(pxaVar.P), null, ayc.o0(300, 0, null, 6), "ratingsLoading", ul8.N(-129168997, new cxa(pxaVar, gt5Var, this.v, b2), uu5Var), uu5Var, 27648, 2);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var2.h(zBooleanValue) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var2.b0();
                } else if (!zBooleanValue) {
                    uu5Var2.i0(217308192);
                    stc stcVar = pxaVar.O;
                    Integer num = pxaVar.R;
                    boolean zG = uu5Var2.g(gt5Var);
                    Object objT = uu5Var2.T();
                    if (zG || objT == a13.a) {
                        objT = new py9(gt5Var, (byte) 18);
                        uu5Var2.t0(objT);
                    }
                    lyb.p(stcVar, null, false, num, (et5) objT, this.v, uu5Var2, 384);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(217168878);
                    lyb.o(48, uu5Var2, null, false);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
