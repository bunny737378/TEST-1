package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vj2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ cz2 v;
    public final /* synthetic */ int w;

    public /* synthetic */ vj2(boolean z, sr9 sr9Var, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = z;
        this.u = sr9Var;
        this.v = cz2Var;
        this.w = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        cz2 cz2Var = this.v;
        sr9 sr9Var = this.u;
        boolean z = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                hz1.h(z, sr9Var, cz2Var, uu5Var, nal.K(i2));
                break;
            default:
                f8d.a(z, sr9Var, cz2Var, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
