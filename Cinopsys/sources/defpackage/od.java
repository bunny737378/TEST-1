package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class od implements ut5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ long t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ od(c3a c3aVar, sr9 sr9Var, guf gufVar, boolean z, long j, int i) {
        this.w = c3aVar;
        this.x = sr9Var;
        this.y = gufVar;
        this.u = z;
        this.t = j;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                hoe.d(this.u, (String) obj5, (jw6) obj3, (String) obj4, this.t, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                f4c.j((l1f) obj5, this.t, (et5) obj4, (et5) obj3, this.u, (uu5) obj, iK2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                uuf.e((c3a) obj5, (sr9) obj4, (guf) obj3, this.u, this.t, (uu5) obj, iK3);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ od(l1f l1fVar, long j, et5 et5Var, et5 et5Var2, boolean z, int i) {
        this.w = l1fVar;
        this.t = j;
        this.x = et5Var;
        this.y = et5Var2;
        this.u = z;
        this.v = i;
    }

    public /* synthetic */ od(boolean z, String str, jw6 jw6Var, String str2, long j, int i) {
        this.u = z;
        this.w = str;
        this.y = jw6Var;
        this.x = str2;
        this.t = j;
        this.v = i;
    }
}
