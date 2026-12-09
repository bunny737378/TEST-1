package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b58 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ sr9 u;

    public /* synthetic */ b58(byte b, int i, int i2, sr9 sr9Var) {
        this.q = b;
        this.t = i;
        this.u = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        sr9 sr9Var = this.u;
        int i = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                wj7.k(i, nal.K(1), uu5Var, sr9Var);
                break;
            case 1:
                d8g.g(i, nal.K(1), uu5Var, sr9Var);
                break;
            default:
                d8g.g(i, nal.K(1), uu5Var, sr9Var);
                break;
        }
        return woiVar;
    }
}
