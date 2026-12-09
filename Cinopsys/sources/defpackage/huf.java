package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class huf implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ kuf t;
    public final /* synthetic */ c3a u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ guf w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ long y;
    public final /* synthetic */ int z;

    public /* synthetic */ huf(kuf kufVar, c3a c3aVar, sr9 sr9Var, guf gufVar, boolean z, long j, int i, byte b) {
        this.q = b;
        this.t = kufVar;
        this.u = c3aVar;
        this.v = sr9Var;
        this.w = gufVar;
        this.x = z;
        this.y = j;
        this.z = i;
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
                this.t.a(this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                this.t.b(this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
