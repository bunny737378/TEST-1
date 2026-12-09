package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e2e implements ut5 {
    public final /* synthetic */ float A;
    public final /* synthetic */ int B;
    public final /* synthetic */ yqd C;
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ tdb u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ et5 y;
    public final /* synthetic */ sr9 z;

    public /* synthetic */ e2e(mx6 mx6Var, tdb tdbVar, boolean z, boolean z2, gt5 gt5Var, et5 et5Var, sr9 sr9Var, yqd yqdVar, float f, int i, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = tdbVar;
        this.v = z;
        this.w = z2;
        this.x = gt5Var;
        this.y = et5Var;
        this.z = sr9Var;
        this.C = yqdVar;
        this.A = f;
        this.B = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.B;
        yqd yqdVar = this.C;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                o2e.o(this.t, this.u, this.v, this.w, this.x, this.y, this.z, (do7) yqdVar, this.A, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                o2e.p(this.t, this.u, this.v, this.w, this.x, this.y, this.z, (ml7) yqdVar, this.A, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
