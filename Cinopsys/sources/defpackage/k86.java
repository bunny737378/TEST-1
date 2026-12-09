package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k86 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ qt5 v;

    public /* synthetic */ k86(int i, int i2, et5 et5Var, boolean z) {
        this.t = i;
        this.u = z;
        this.v = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        qt5 qt5Var = this.v;
        boolean z = this.u;
        int i = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                n86.a(nal.K(i | 1), (cz2) qt5Var, (uu5) obj, z);
                break;
            default:
                ((Integer) obj2).getClass();
                sj6.a(i, nal.K(1), (et5) qt5Var, (uu5) obj, z);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ k86(boolean z, cz2 cz2Var, int i) {
        this.u = z;
        this.v = cz2Var;
        this.t = i;
    }
}
