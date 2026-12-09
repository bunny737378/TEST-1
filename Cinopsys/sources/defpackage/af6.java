package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class af6 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ne6 t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ int v;

    public /* synthetic */ af6(ne6 ne6Var, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = ne6Var;
        this.u = sr9Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        sr9 sr9Var = this.u;
        ne6 ne6Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                zr4.l(ne6Var, sr9Var, uu5Var, nal.K(i2));
                break;
            default:
                zr4.k(ne6Var, sr9Var, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
