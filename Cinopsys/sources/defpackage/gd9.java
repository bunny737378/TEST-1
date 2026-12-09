package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gd9 implements ut5 {
    public final /* synthetic */ jsh A;
    public final /* synthetic */ String B;
    public final /* synthetic */ boolean C;
    public final /* synthetic */ wh9 D;
    public final /* synthetic */ Integer E;
    public final /* synthetic */ int F;
    public final /* synthetic */ int G;
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;
    public final /* synthetic */ et5 w;
    public final /* synthetic */ sr9 x;
    public final /* synthetic */ et5 y;
    public final /* synthetic */ float z;

    public /* synthetic */ gd9(String str, String str2, String str3, et5 et5Var, sr9 sr9Var, et5 et5Var2, float f, jsh jshVar, String str4, boolean z, wh9 wh9Var, Integer num, int i, int i2, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = str3;
        this.w = et5Var;
        this.x = sr9Var;
        this.y = et5Var2;
        this.z = f;
        this.A = jshVar;
        this.B = str4;
        this.C = z;
        this.D = wh9Var;
        this.E = num;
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
                hd9.b(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, (uu5) obj, iK, iK2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i2 | 1);
                int iK4 = nal.K(i);
                hd9.c(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, (uu5) obj, iK3, iK4);
                break;
        }
        return woiVar;
    }
}
