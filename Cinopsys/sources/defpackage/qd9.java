package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qd9 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ v2 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ ut5 v;

    public /* synthetic */ qd9(boolean z, v2 v2Var, ut5 ut5Var) {
        this.q = (byte) 0;
        this.u = z;
        this.t = v2Var;
        this.v = ut5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        ut5 ut5Var = this.v;
        boolean z = this.u;
        v2 v2Var = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    Boolean boolValueOf = Boolean.valueOf(z);
                    Object objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new md9((byte) 2);
                        uu5Var.t0(objT);
                    }
                    rn3.b(boolValueOf, null, (gt5) objT, null, "collectionsTransition", null, ul8.N(1292158639, new b6(v2Var, ut5Var, (byte) 4), uu5Var), uu5Var, 1597824, 42);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    wj7.c(v2Var, z, ut5Var, uu5Var2, 0);
                }
                break;
            default:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    wj7.c(v2Var, z, ut5Var, uu5Var3, 0);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ qd9(v2 v2Var, boolean z, ut5 ut5Var, byte b) {
        this.q = b;
        this.t = v2Var;
        this.u = z;
        this.v = ut5Var;
    }
}
