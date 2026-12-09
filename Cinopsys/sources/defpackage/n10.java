package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n10 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ et5 w;
    public final /* synthetic */ et5 x;
    public final /* synthetic */ et5 y;
    public final /* synthetic */ int z;

    public /* synthetic */ n10(qt7 qt7Var, boolean z, boolean z2, boolean z3, et5 et5Var, et5 et5Var2, gt5 gt5Var, et5 et5Var3, sr9 sr9Var, cz2 cz2Var, int i) {
        this.A = qt7Var;
        this.t = z;
        this.u = z2;
        this.v = z3;
        this.w = et5Var;
        this.x = et5Var2;
        this.B = gt5Var;
        this.y = et5Var3;
        this.C = sr9Var;
        this.D = cz2Var;
        this.z = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.D;
        Object obj4 = this.C;
        Object obj5 = this.B;
        Object obj6 = this.A;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                m20.p((String) obj6, this.z, this.t, this.w, this.x, this.y, (et5) obj4, this.u, (Float) obj3, (String) obj5, this.v, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.z | 1);
                aab.r((qt7) obj6, this.t, this.u, this.v, this.w, this.x, (gt5) obj5, this.y, (sr9) obj4, (cz2) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ n10(String str, int i, boolean z, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, boolean z2, Float f, String str2, boolean z3, int i2) {
        this.A = str;
        this.z = i;
        this.t = z;
        this.w = et5Var;
        this.x = et5Var2;
        this.y = et5Var3;
        this.C = et5Var4;
        this.u = z2;
        this.D = f;
        this.B = str2;
        this.v = z3;
    }
}
