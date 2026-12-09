package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iw4 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ byte u;
    public final /* synthetic */ Object v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iw4(int i, int i2, int i3, sr9 sr9Var) {
        this.v = sr9Var;
        this.t = i;
        this.u = i3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.u;
        Object obj3 = this.v;
        int i = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                qw4.t(i, (et5) obj3, (uu5) obj, nal.K(1), b2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                o2e.n(i, iK, b2, (uu5) obj, (sr9) obj3);
                break;
            default:
                ((Integer) obj2).getClass();
                a7e.w(i, (cz2) obj3, (uu5) obj, nal.K(b2 | 1));
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iw4(int i, cz2 cz2Var, int i2) {
        this.t = i;
        this.v = cz2Var;
        this.u = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iw4(int i, et5 et5Var, int i2, int i3) {
        this.t = i;
        this.v = et5Var;
        this.u = i3;
    }
}
