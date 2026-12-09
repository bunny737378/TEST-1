package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z82 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ poh t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ w82 w;
    public final /* synthetic */ int x;

    public /* synthetic */ z82(sr9 sr9Var, boolean z, poh pohVar, w82 w82Var, y82 y82Var, int i) {
        this.u = sr9Var;
        this.v = z;
        this.t = pohVar;
        this.w = w82Var;
        this.x = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                hz1.e(this.u, this.v, this.t, this.w, null, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                hz1.x(this.t, this.u, this.v, this.w, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ z82(poh pohVar, sr9 sr9Var, boolean z, w82 w82Var, int i) {
        this.t = pohVar;
        this.u = sr9Var;
        this.v = z;
        this.w = w82Var;
        this.x = i;
    }
}
