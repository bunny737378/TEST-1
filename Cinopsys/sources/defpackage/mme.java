package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mme implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ short v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ qt5 z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mme(jw6 jw6Var, String str, ea6 ea6Var, et5 et5Var, sr9 sr9Var, int i, int i2) {
        this.x = jw6Var;
        this.t = str;
        this.y = ea6Var;
        this.z = et5Var;
        this.u = sr9Var;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        short s = this.v;
        qt5 qt5Var = this.z;
        Object obj3 = this.y;
        Object obj4 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(s | 1);
                h6e.h((jw6) obj4, this.t, (ea6) obj3, (et5) qt5Var, this.u, (uu5) obj, iK, this.w);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(s | 1);
                a7e.D(this.t, this.u, (String) obj4, (cz2) obj3, (cz2) qt5Var, (uu5) obj, iK2, this.w);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mme(String str, sr9 sr9Var, String str2, cz2 cz2Var, cz2 cz2Var2, int i, int i2) {
        this.t = str;
        this.u = sr9Var;
        this.x = str2;
        this.y = cz2Var;
        this.z = cz2Var2;
        this.v = i;
        this.w = i2;
    }
}
