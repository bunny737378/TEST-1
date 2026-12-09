package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g00 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ qgi t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ cz2 w;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ g00(qgi qgiVar, gt5 gt5Var, sr9 sr9Var, wr4 wr4Var, h15 h15Var, cz2 cz2Var, int i) {
        this.t = qgiVar;
        this.u = gt5Var;
        this.v = sr9Var;
        this.y = wr4Var;
        this.z = h15Var;
        this.w = cz2Var;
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
                rn3.a(this.t, this.v, this.u, (rg1) obj3, (gt5) obj4, this.w, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                ul8.g(this.t, this.u, this.v, (wr4) obj4, (h15) obj3, this.w, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ g00(qgi qgiVar, sr9 sr9Var, gt5 gt5Var, rg1 rg1Var, gt5 gt5Var2, cz2 cz2Var, int i) {
        this.t = qgiVar;
        this.v = sr9Var;
        this.u = gt5Var;
        this.z = rg1Var;
        this.y = gt5Var2;
        this.w = cz2Var;
        this.x = i;
    }
}
