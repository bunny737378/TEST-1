package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iuf implements ut5 {
    public final /* synthetic */ float A;
    public final /* synthetic */ float B;
    public final /* synthetic */ int C;
    public final /* synthetic */ byte q;
    public final /* synthetic */ kuf t;
    public final /* synthetic */ hqc u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ guf x;
    public final /* synthetic */ ut5 y;
    public final /* synthetic */ vt5 z;

    public /* synthetic */ iuf(kuf kufVar, hqc hqcVar, sr9 sr9Var, boolean z, guf gufVar, ut5 ut5Var, vt5 vt5Var, float f, float f2, int i, byte b) {
        this.q = b;
        this.t = kufVar;
        this.u = hqcVar;
        this.v = sr9Var;
        this.w = z;
        this.x = gufVar;
        this.y = ut5Var;
        this.z = vt5Var;
        this.A = f;
        this.B = f2;
        this.C = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.C;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                this.t.c(this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                this.t.d(this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
