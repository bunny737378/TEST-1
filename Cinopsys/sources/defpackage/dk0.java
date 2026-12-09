package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dk0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ dk0(Object obj, int i, boolean z, Object obj2, int i2, byte b) {
        this.q = b;
        this.w = obj;
        this.t = i;
        this.u = z;
        this.x = obj2;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        Object obj3 = this.x;
        Object obj4 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                int iK = nal.K(i | 1);
                ok0.e((String) obj4, this.t, this.u, (sbk) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).intValue();
                int iK2 = nal.K(i | 1);
                ez1.g((jw6) obj4, this.t, this.u, (et5) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
