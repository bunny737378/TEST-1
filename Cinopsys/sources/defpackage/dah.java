package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dah implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ go u;
    public final /* synthetic */ u9h v;
    public final /* synthetic */ int w;

    public /* synthetic */ dah(sr9 sr9Var, go goVar, u9h u9hVar, int i, byte b) {
        this.q = b;
        this.t = sr9Var;
        this.u = goVar;
        this.v = u9hVar;
        this.w = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        u9h u9hVar = this.v;
        go goVar = this.u;
        sr9 sr9Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                oah.o(sr9Var, goVar, u9hVar, uu5Var, nal.K(i2));
                break;
            default:
                oah.g(sr9Var, goVar, u9hVar, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
