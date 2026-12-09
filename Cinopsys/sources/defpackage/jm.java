package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jm implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ long B;
    public final /* synthetic */ long C;
    public final /* synthetic */ long D;
    public final /* synthetic */ v64 E;
    public final /* synthetic */ int F;
    public final /* synthetic */ int G;
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ cz2 w;
    public final /* synthetic */ cz2 x;
    public final /* synthetic */ cz2 y;
    public final /* synthetic */ fje z;

    public /* synthetic */ jm(et5 et5Var, cz2 cz2Var, sr9 sr9Var, cz2 cz2Var2, cz2 cz2Var3, cz2 cz2Var4, fje fjeVar, long j, long j2, long j3, long j4, v64 v64Var, int i, int i2, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = cz2Var;
        this.v = sr9Var;
        this.w = cz2Var2;
        this.x = cz2Var3;
        this.y = cz2Var4;
        this.z = fjeVar;
        this.A = j;
        this.B = j2;
        this.C = j3;
        this.D = j4;
        this.E = v64Var;
        this.F = i;
        this.G = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.G;
        int i2 = this.F;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i2 | 1);
                int iK2 = nal.K(i);
                pm.c(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, (uu5) obj, iK, iK2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i2 | 1);
                int iK4 = nal.K(i);
                rpe.c(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, (uu5) obj, iK3, iK4);
                break;
        }
        return woiVar;
    }
}
