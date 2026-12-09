package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p10 implements ut5 {
    public final /* synthetic */ qt5 A;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ int w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ qt5 z;

    public /* synthetic */ p10(xjg xjgVar, sr9 sr9Var, boolean z, boolean z2, boolean z3, gt5 gt5Var, cz2 cz2Var, int i) {
        this.x = xjgVar;
        this.y = sr9Var;
        this.t = z;
        this.u = z2;
        this.v = z3;
        this.z = gt5Var;
        this.A = cz2Var;
        this.w = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        qt5 qt5Var = this.A;
        qt5 qt5Var2 = this.z;
        Object obj3 = this.y;
        Object obj4 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                m20.o((String) obj4, this.w, this.t, this.u, this.v, (et5) obj3, (et5) qt5Var2, (et5) qt5Var, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.w | 1);
                a7e.m0((xjg) obj4, (sr9) obj3, this.t, this.u, this.v, (gt5) qt5Var2, (cz2) qt5Var, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ p10(String str, int i, boolean z, boolean z2, boolean z3, et5 et5Var, et5 et5Var2, et5 et5Var3, int i2) {
        this.x = str;
        this.w = i;
        this.t = z;
        this.u = z2;
        this.v = z3;
        this.y = et5Var;
        this.z = et5Var2;
        this.A = et5Var3;
    }
}
