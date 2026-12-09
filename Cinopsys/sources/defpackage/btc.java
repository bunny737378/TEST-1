package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class btc implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ double t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ long v;
    public final /* synthetic */ long w;
    public final /* synthetic */ boolean x;

    public /* synthetic */ btc(double d, gt5 gt5Var, long j, long j2, boolean z, int i, byte b) {
        this.q = b;
        this.t = d;
        this.u = gt5Var;
        this.v = j;
        this.w = j2;
        this.x = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(49);
                ktc.g(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(49);
                ktc.a(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
