package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u81 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ sr9 v;

    public /* synthetic */ u81(cz2 cz2Var, sr9 sr9Var, cz2 cz2Var2, int i) {
        this.q = (byte) 0;
        this.t = cz2Var;
        this.v = sr9Var;
        this.u = cz2Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        sr9 sr9Var = this.v;
        cz2 cz2Var = this.u;
        cz2 cz2Var2 = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                wpa.d(nal.K(391), cz2Var2, cz2Var, uu5Var, sr9Var);
                break;
            case 1:
                g06.c(nal.K(49), cz2Var2, cz2Var, uu5Var, sr9Var);
                break;
            default:
                mhg.i(nal.K(55), cz2Var2, cz2Var, uu5Var, sr9Var);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ u81(cz2 cz2Var, cz2 cz2Var2, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = cz2Var;
        this.u = cz2Var2;
        this.v = sr9Var;
    }
}
