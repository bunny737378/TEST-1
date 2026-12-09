package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s20 implements ut5 {
    public final /* synthetic */ byte A;
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ wr4 v;
    public final /* synthetic */ h15 w;
    public final /* synthetic */ String x;
    public final /* synthetic */ cz2 y;
    public final /* synthetic */ int z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s20(boolean z, sr9 sr9Var, wr4 wr4Var, h15 h15Var, String str, cz2 cz2Var, int i, int i2, byte b) {
        this.q = b;
        this.t = z;
        this.u = sr9Var;
        this.v = wr4Var;
        this.w = h15Var;
        this.x = str;
        this.y = cz2Var;
        this.z = i;
        this.A = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                ul8.f(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK, this.A);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                ul8.e(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK2, this.A);
                break;
        }
        return woiVar;
    }
}
