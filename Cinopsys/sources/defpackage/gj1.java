package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gj1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ued t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ int v;

    public /* synthetic */ gj1(ued uedVar, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = uedVar;
        this.u = cz2Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        cz2 cz2Var = this.u;
        ued uedVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                ij1.a(uedVar, cz2Var, uu5Var, nal.K(i2));
                break;
            default:
                aj2.a(uedVar, cz2Var, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
