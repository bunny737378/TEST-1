package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xge implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ int v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ qt5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xge(et5 et5Var, sr9 sr9Var, boolean z, cz2 cz2Var, int i, int i2) {
        this.x = et5Var;
        this.t = sr9Var;
        this.u = z;
        this.y = cz2Var;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        qt5 qt5Var = this.y;
        Object obj3 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                a7e.x((String) obj3, this.u, (gt5) qt5Var, this.t, (uu5) obj, iK, this.w);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                mhg.m((et5) obj3, this.t, this.u, (cz2) qt5Var, (uu5) obj, iK2, this.w);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xge(String str, boolean z, gt5 gt5Var, sr9 sr9Var, int i, int i2) {
        this.x = str;
        this.u = z;
        this.y = gt5Var;
        this.t = sr9Var;
        this.v = i;
        this.w = i2;
    }
}
