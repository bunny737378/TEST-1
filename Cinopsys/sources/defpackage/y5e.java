package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y5e implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ cz2 v;

    public /* synthetic */ y5e(sr9 sr9Var, float f, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = sr9Var;
        this.u = f;
        this.v = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.v;
        float f = this.u;
        sr9 sr9Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                c6e.M(sr9Var, f, cz2Var, uu5Var, nal.K(385));
                break;
            default:
                oah.a(sr9Var, f, cz2Var, uu5Var, nal.K(385));
                break;
        }
        return woiVar;
    }
}
