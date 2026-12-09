package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ud implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ int u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ sr9 w;

    public /* synthetic */ ud(boolean z, int i, et5 et5Var, sr9 sr9Var, int i2) {
        this.t = z;
        this.u = i;
        this.v = et5Var;
        this.w = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                rpe.q(this.u, iK, this.v, (uu5) obj, this.w, this.t);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                h9g.i(this.u, iK2, this.v, (uu5) obj, this.w, this.t);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ud(boolean z, et5 et5Var, sr9 sr9Var, int i, int i2) {
        this.t = z;
        this.v = et5Var;
        this.w = sr9Var;
        this.u = i;
    }
}
