package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jh3 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ qt5 z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jh3(yqd yqdVar, Object[] objArr, int i, et5 et5Var, et5 et5Var2, et5 et5Var3, int i2) {
        this.v = yqdVar;
        this.w = objArr;
        this.t = i;
        this.x = et5Var;
        this.y = et5Var2;
        this.z = et5Var3;
        this.u = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        qt5 qt5Var = this.z;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                v76.d(this.v, (sr9) obj5, (id5) obj4, (String) obj3, (cz2) qt5Var, (uu5) obj, iK, this.t);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                v76.i((yqd) this.v, (Object[]) obj5, this.t, (et5) obj4, (et5) obj3, (et5) qt5Var, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jh3(Object obj, sr9 sr9Var, id5 id5Var, String str, cz2 cz2Var, int i, int i2) {
        this.v = obj;
        this.w = sr9Var;
        this.x = id5Var;
        this.y = str;
        this.z = cz2Var;
        this.u = i;
        this.t = i2;
    }
}
