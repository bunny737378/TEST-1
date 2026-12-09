package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gxe implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ int t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ gt5 z;

    public /* synthetic */ gxe(wv0 wv0Var, int i, e5d e5dVar, boolean z, boolean z2, Integer num, boolean z3, boolean z4, boolean z5, gt5 gt5Var, int i2) {
        this.B = wv0Var;
        this.t = i;
        this.C = e5dVar;
        this.u = z;
        this.v = z2;
        this.D = num;
        this.w = z3;
        this.x = z4;
        this.y = z5;
        this.z = gt5Var;
        this.A = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.A;
        Object obj3 = this.D;
        Object obj4 = this.C;
        Object obj5 = this.B;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                c6e.D((nx4) obj5, this.u, (nk8) obj4, this.v, this.w, (String) obj3, this.x, this.y, this.t, this.z, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                c6e.I((wv0) obj5, this.t, (e5d) obj4, this.u, this.v, (Integer) obj3, this.w, this.x, this.y, this.z, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ gxe(nx4 nx4Var, boolean z, nk8 nk8Var, boolean z2, boolean z3, String str, boolean z4, boolean z5, int i, gt5 gt5Var, int i2) {
        this.B = nx4Var;
        this.u = z;
        this.C = nk8Var;
        this.v = z2;
        this.w = z3;
        this.D = str;
        this.x = z4;
        this.y = z5;
        this.t = i;
        this.z = gt5Var;
        this.A = i2;
    }
}
