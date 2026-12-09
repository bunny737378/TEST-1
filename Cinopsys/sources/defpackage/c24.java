package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c24 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ int v;

    public /* synthetic */ c24(String str, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = sr9Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        sr9 sr9Var = this.u;
        String str = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                sy1.l(nal.K(i2), uu5Var, sr9Var, str);
                break;
            case 1:
                lt4.a(nal.K(i2), uu5Var, sr9Var, str);
                break;
            default:
                fcb.e(nal.K(i2), uu5Var, sr9Var, str);
                break;
        }
        return woiVar;
    }
}
