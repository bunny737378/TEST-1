package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class le1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ued t;
    public final /* synthetic */ di0 u;
    public final /* synthetic */ int v;

    public /* synthetic */ le1(ued uedVar, di0 di0Var, int i, byte b) {
        this.q = b;
        this.t = uedVar;
        this.u = di0Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        di0 di0Var = this.u;
        ued uedVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                lyb.a(uedVar, di0Var, uu5Var, nal.K(i2));
                break;
            case 1:
                lyb.q(uedVar, di0Var, uu5Var, nal.K(i2));
                break;
            case 2:
                lyb.q(uedVar, di0Var, uu5Var, nal.K(i2));
                break;
            case 3:
                lyb.y(uedVar, di0Var, uu5Var, nal.K(i2));
                break;
            default:
                p7b.p(uedVar, di0Var, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
