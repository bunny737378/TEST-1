package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gi9 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ long u;
    public final /* synthetic */ long v;
    public final /* synthetic */ Object w;

    public /* synthetic */ gi9(int i, long j, long j2, sr9 sr9Var, int i2) {
        this.t = i;
        this.u = j;
        this.v = j2;
        this.w = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                int iK = nal.K(this.t | 1);
                ck7.j((di9) obj3, this.u, this.v, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                q7b.w(this.t, this.u, this.v, (sr9) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ gi9(di9 di9Var, long j, long j2, int i) {
        this.w = di9Var;
        this.u = j;
        this.v = j2;
        this.t = i;
    }
}
