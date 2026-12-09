package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p21 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ j31 t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ p21(j31 j31Var, et5 et5Var, int i, byte b) {
        this.q = b;
        this.t = j31Var;
        this.u = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        j31 j31Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                o7g.F(j31Var, et5Var, uu5Var, nal.K(1));
                break;
            default:
                yy1.D(j31Var, et5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
