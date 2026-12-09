package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zy2 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ zy2(cz2 cz2Var, Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.t = cz2Var;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
        this.y = obj4;
        this.u = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i) | 1;
                this.t.h(this.v, this.w, this.x, this.y, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                v76.c((rgi) this.v, (sr9) this.w, (id5) this.x, (gt5) this.y, this.t, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ zy2(rgi rgiVar, sr9 sr9Var, id5 id5Var, gt5 gt5Var, cz2 cz2Var, int i) {
        this.v = rgiVar;
        this.w = sr9Var;
        this.x = id5Var;
        this.y = gt5Var;
        this.t = cz2Var;
        this.u = i;
    }
}
