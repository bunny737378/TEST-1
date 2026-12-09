package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ql8 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vki t;
    public final /* synthetic */ cz2 u;

    public /* synthetic */ ql8(vki vkiVar, cz2 cz2Var, byte b) {
        this.q = b;
        this.t = vkiVar;
        this.u = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.u;
        vki vkiVar = this.t;
        byte b2 = 1;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    dpb.a(ul8.N(-241536773, new ql8(vkiVar, cz2Var, b2), uu5Var), uu5Var, 6);
                }
                break;
            default:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    r4h.a(vkiVar.j, cz2Var, uu5Var, 0);
                }
                break;
        }
        return woiVar;
    }
}
