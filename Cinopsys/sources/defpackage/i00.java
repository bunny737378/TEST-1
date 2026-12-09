package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i00 implements ut5 {
    public final /* synthetic */ ut5 A;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ rg1 u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ i00(lod lodVar, n6a n6aVar, sr9 sr9Var, rg1 rg1Var, gt5 gt5Var, gt5 gt5Var2, ut5 ut5Var, int i) {
        this.y = lodVar;
        this.z = n6aVar;
        this.t = sr9Var;
        this.u = rg1Var;
        this.v = gt5Var;
        this.w = gt5Var2;
        this.A = ut5Var;
        this.x = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.x;
        Object obj3 = this.z;
        Object obj4 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                rn3.c((qgi) obj4, this.t, this.v, this.u, this.w, (gt5) obj3, (cz2) this.A, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                v76.k((lod) obj4, (n6a) obj3, this.t, this.u, this.v, this.w, this.A, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ i00(qgi qgiVar, sr9 sr9Var, gt5 gt5Var, rg1 rg1Var, gt5 gt5Var2, gt5 gt5Var3, cz2 cz2Var, int i) {
        this.y = qgiVar;
        this.t = sr9Var;
        this.v = gt5Var;
        this.u = rg1Var;
        this.w = gt5Var2;
        this.z = gt5Var3;
        this.A = cz2Var;
        this.x = i;
    }
}
