package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mk7 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vt5 t;

    public /* synthetic */ mk7(vt5 vt5Var, byte b) {
        this.q = b;
        this.t = vt5Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        vt5 vt5Var = this.t;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                ((Integer) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(qk7Var) ? 4 : 2;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 131) != 130)) {
                    uu5Var.b0();
                } else {
                    vt5Var.g(qk7Var, uu5Var, Integer.valueOf(iIntValue & 14));
                }
                break;
            default:
                rl7 rl7Var = (rl7) obj;
                ((Integer) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var2.g(rl7Var) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 131) != 130)) {
                    uu5Var2.b0();
                } else {
                    vt5Var.g(rl7Var, uu5Var2, Integer.valueOf(iIntValue2 & 14));
                }
                break;
        }
        return woiVar;
    }
}
