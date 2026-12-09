package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n38 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ qw7 t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ et5 w;
    public final /* synthetic */ int x;
    public final /* synthetic */ byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n38(qw7 qw7Var, et5 et5Var, et5 et5Var2, sr9 sr9Var, int i, int i2) {
        this.t = qw7Var;
        this.u = et5Var;
        this.w = et5Var2;
        this.v = sr9Var;
        this.x = i;
        this.y = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                yg7.f(nal.K(i | 1), this.y, this.u, this.w, (uu5) obj, this.t, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                yg7.e(nal.K(i | 1), this.y, this.u, this.w, (uu5) obj, this.t, this.v);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n38(qw7 qw7Var, et5 et5Var, sr9 sr9Var, et5 et5Var2, int i, int i2) {
        this.t = qw7Var;
        this.u = et5Var;
        this.v = sr9Var;
        this.w = et5Var2;
        this.x = i;
        this.y = i2;
    }
}
