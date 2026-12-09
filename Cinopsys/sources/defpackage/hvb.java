package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hvb implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ int w;

    public /* synthetic */ hvb(String str, String str2, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = sr9Var;
        this.w = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        sr9 sr9Var = this.v;
        String str = this.u;
        String str2 = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                p7b.e(str2, str, sr9Var, uu5Var, nal.K(i2));
                break;
            case 1:
                p7b.e(str2, str, sr9Var, uu5Var, nal.K(i2));
                break;
            default:
                h6e.J(str2, str, sr9Var, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
