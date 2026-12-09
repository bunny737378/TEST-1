package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gy implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ int v;

    public /* synthetic */ gy(sr9 sr9Var, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = sr9Var;
        this.u = cz2Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        cz2 cz2Var = this.u;
        sr9 sr9Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                o7g.y(sr9Var, cz2Var, uu5Var, nal.K(i2));
                break;
            case 1:
                o7g.z(sr9Var, cz2Var, uu5Var, nal.K(i2));
                break;
            case 2:
                oy3.d(sr9Var, cz2Var, uu5Var, nal.K(i2));
                break;
            case 3:
                n7b.u(sr9Var, cz2Var, uu5Var, nal.K(i2));
                break;
            default:
                n7b.t(sr9Var, cz2Var, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
