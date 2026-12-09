package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x52 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ short w;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ qt5 z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x52(ze zeVar, et5 et5Var, et5 et5Var2, boolean z, sr9 sr9Var, int i, int i2) {
        this.y = zeVar;
        this.u = et5Var;
        this.z = et5Var2;
        this.t = z;
        this.v = sr9Var;
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        short s = this.w;
        qt5 qt5Var = this.z;
        Object obj3 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(s | 1);
                hz1.b((ze) obj3, this.u, (et5) qt5Var, this.t, this.v, (uu5) obj, iK, this.x);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(s | 1);
                p7e.c((String) obj3, this.t, this.u, this.v, (cz2) qt5Var, (uu5) obj, iK2, this.x);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x52(String str, boolean z, et5 et5Var, sr9 sr9Var, cz2 cz2Var, int i, int i2) {
        this.y = str;
        this.t = z;
        this.u = et5Var;
        this.v = sr9Var;
        this.z = cz2Var;
        this.w = i;
        this.x = i2;
    }
}
