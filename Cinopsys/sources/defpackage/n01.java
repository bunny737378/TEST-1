package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n01 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ wv0 t;
    public final /* synthetic */ sr9 u;

    public /* synthetic */ n01(wv0 wv0Var, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = wv0Var;
        this.u = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        sr9 sr9Var = this.u;
        wv0 wv0Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                r01.d(wv0Var, sr9Var, uu5Var, nal.K(1));
                break;
            default:
                p7b.v(wv0Var, sr9Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
