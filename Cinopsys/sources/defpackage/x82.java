package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x82 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x82(String str, boolean z, boolean z2, et5 et5Var, int i, int i2) {
        this.w = str;
        this.t = z;
        this.u = z2;
        this.x = et5Var;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(49);
                hz1.d(this.t, (sr9) obj4, this.u, (w82) obj3, (uu5) obj, iK, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                c2i.e((String) obj4, this.t, this.u, (et5) obj3, (uu5) obj, iK2, this.v);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x82(boolean z, sr9 sr9Var, boolean z2, w82 w82Var, int i, int i2) {
        this.t = z;
        this.w = sr9Var;
        this.u = z2;
        this.x = w82Var;
        this.v = i2;
    }
}
