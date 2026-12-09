package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pc2 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ cz2 w;
    public final /* synthetic */ int x;

    public /* synthetic */ pc2(boolean z, et5 et5Var, sr9 sr9Var, long j, cz2 cz2Var, int i) {
        this.t = z;
        this.u = et5Var;
        this.v = sr9Var;
        this.x = (int) j;
        this.w = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cz1.e(this.t, this.u, this.v, i, this.w, (uu5) obj, nal.K(24625));
                break;
            default:
                ((Integer) obj2).getClass();
                cz1.L(nal.K(i | 1), this.w, this.u, (uu5) obj, this.v, this.t);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ pc2(boolean z, et5 et5Var, sr9 sr9Var, cz2 cz2Var, int i) {
        this.t = z;
        this.u = et5Var;
        this.v = sr9Var;
        this.w = cz2Var;
        this.x = i;
    }
}
