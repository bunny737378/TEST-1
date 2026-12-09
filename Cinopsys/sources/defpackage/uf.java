package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uf implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ uf(et5 et5Var, et5 et5Var2, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.u = et5Var;
        this.v = et5Var2;
        this.t = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        sr9 sr9Var = this.t;
        et5 et5Var = this.v;
        et5 et5Var2 = this.u;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                dg.f(nal.K(1), et5Var2, et5Var, uu5Var, sr9Var);
                break;
            case 1:
                dr4.f(nal.K(1), et5Var2, et5Var, uu5Var, sr9Var);
                break;
            case 2:
                dr4.f(nal.K(1), et5Var2, et5Var, uu5Var, sr9Var);
                break;
            default:
                jlg.e(nal.K(1), et5Var2, et5Var, uu5Var, sr9Var);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ uf(sr9 sr9Var, et5 et5Var, et5 et5Var2, int i, byte b) {
        this.q = b;
        this.t = sr9Var;
        this.u = et5Var;
        this.v = et5Var2;
    }
}
