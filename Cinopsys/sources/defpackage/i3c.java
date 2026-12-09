package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i3c implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ i1g t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ i3c(i1g i1gVar, et5 et5Var, byte b) {
        this.q = b;
        this.t = i1gVar;
        this.u = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        i1g i1gVar = i1g.q;
        et5 et5Var = this.u;
        i1g i1gVar2 = this.t;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    p7e.d(0, et5Var, uu5Var, i1gVar2 == i1gVar);
                }
                break;
            default:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    p7e.d(0, et5Var, uu5Var, i1gVar2 == i1gVar);
                }
                break;
        }
        return woiVar;
    }
}
