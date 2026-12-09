package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oj3 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ int v;

    public /* synthetic */ oj3(int i, et5 et5Var, sr9 sr9Var, int i2, byte b) {
        this.q = b;
        this.v = i;
        this.t = et5Var;
        this.u = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        sr9 sr9Var = this.u;
        et5 et5Var = this.t;
        int i = this.v;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                yy1.n(et5Var, sr9Var, uu5Var, nal.K(i | 1));
                break;
            case 1:
                aab.M(et5Var, sr9Var, uu5Var, nal.K(i | 1));
                break;
            case 2:
                aab.o(i, et5Var, sr9Var, uu5Var, nal.K(1));
                break;
            default:
                q6e.d(i, et5Var, sr9Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ oj3(et5 et5Var, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = sr9Var;
        this.v = i;
    }
}
