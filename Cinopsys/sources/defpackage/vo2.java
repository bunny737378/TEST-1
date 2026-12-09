package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vo2 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ qt5 B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ short v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ qt5 y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vo2(bea beaVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, boolean z, et5 et5Var3, et5 et5Var4, int i, int i2) {
        this.x = beaVar;
        this.y = et5Var;
        this.z = et5Var2;
        this.t = sr9Var;
        this.u = z;
        this.A = et5Var3;
        this.B = et5Var4;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        short s = this.v;
        qt5 qt5Var = this.B;
        Object obj3 = this.A;
        Object obj4 = this.z;
        qt5 qt5Var2 = this.y;
        Object obj5 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(s | 1);
                ez1.a((String) obj5, (gt5) qt5Var2, this.u, this.t, (sr9) obj4, (s0h) obj3, (cz2) qt5Var, (uu5) obj, iK, this.w);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(s | 1);
                k2a.g((bea) obj5, (et5) qt5Var2, (et5) obj4, this.t, this.u, (et5) obj3, (et5) qt5Var, (uu5) obj, iK2, this.w);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vo2(String str, gt5 gt5Var, boolean z, sr9 sr9Var, sr9 sr9Var2, s0h s0hVar, cz2 cz2Var, int i, int i2) {
        this.x = str;
        this.y = gt5Var;
        this.u = z;
        this.t = sr9Var;
        this.z = sr9Var2;
        this.A = s0hVar;
        this.B = cz2Var;
        this.v = i;
        this.w = i2;
    }
}
