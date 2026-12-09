package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lj6 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ qt5 z;

    public /* synthetic */ lj6(mx6 mx6Var, gt5 gt5Var, sr9 sr9Var, float f, Integer num, cz2 cz2Var, int i) {
        this.w = mx6Var;
        this.t = gt5Var;
        this.x = sr9Var;
        this.u = f;
        this.y = num;
        this.z = cz2Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        qt5 qt5Var = this.z;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                sj6.n((a3b) obj5, (ml7) obj4, this.v, this.u, this.t, (et5) obj3, (et5) qt5Var, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.v | 1);
                h9g.h((mx6) obj5, this.t, (sr9) obj4, this.u, (Integer) obj3, (cz2) qt5Var, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ lj6(a3b a3bVar, ml7 ml7Var, int i, float f, gt5 gt5Var, et5 et5Var, et5 et5Var2, int i2) {
        this.w = a3bVar;
        this.x = ml7Var;
        this.v = i;
        this.u = f;
        this.t = gt5Var;
        this.y = et5Var;
        this.z = et5Var2;
    }
}
