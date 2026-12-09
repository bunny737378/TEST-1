package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class im4 implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ short B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ qt5 D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ et5 x;
    public final /* synthetic */ et5 y;
    public final /* synthetic */ sr9 z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ im4(pz7 pz7Var, boolean z, boolean z2, boolean z3, boolean z4, et5 et5Var, et5 et5Var2, et5 et5Var3, sr9 sr9Var, Integer num, int i, int i2) {
        this.C = pz7Var;
        this.t = z;
        this.u = z2;
        this.v = z3;
        this.w = z4;
        this.x = et5Var;
        this.y = et5Var2;
        this.D = et5Var3;
        this.z = sr9Var;
        this.E = num;
        this.A = i;
        this.B = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.A;
        Object obj3 = this.E;
        qt5 qt5Var = this.D;
        Object obj4 = this.C;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                ry1.j((String) obj4, this.t, this.u, (gt5) qt5Var, (gt5) obj3, this.x, this.y, this.z, this.v, this.w, (uu5) obj, iK, this.B);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                a18.d((pz7) obj4, this.t, this.u, this.v, this.w, this.x, this.y, (et5) qt5Var, this.z, (Integer) obj3, (uu5) obj, iK2, this.B);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ im4(String str, boolean z, boolean z2, gt5 gt5Var, gt5 gt5Var2, et5 et5Var, et5 et5Var2, sr9 sr9Var, boolean z3, boolean z4, int i, int i2) {
        this.C = str;
        this.t = z;
        this.u = z2;
        this.D = gt5Var;
        this.E = gt5Var2;
        this.x = et5Var;
        this.y = et5Var2;
        this.z = sr9Var;
        this.v = z3;
        this.w = z4;
        this.A = i;
        this.B = i2;
    }
}
