package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class twg implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ vt5 u;

    public /* synthetic */ twg(sr9 sr9Var, vt5 vt5Var, byte b) {
        this.q = b;
        this.t = sr9Var;
        this.u = vt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    k2g.i(this.t, null, this.u, uu5Var, 0, 2);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    k2g.i(this.t, null, this.u, uu5Var2, 0, 2);
                }
                break;
        }
        return woiVar;
    }
}
