package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ff implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ short w;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ff(wv0 wv0Var, wv0 wv0Var2, boolean z, sr9 sr9Var, boolean z2, int i, int i2) {
        this.y = wv0Var;
        this.z = wv0Var2;
        this.t = z;
        this.v = sr9Var;
        this.u = z2;
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        short s = this.w;
        Object obj3 = this.z;
        Object obj4 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(s | 1);
                dg.c((wv0) obj4, (wv0) obj3, this.t, this.v, this.u, (uu5) obj, iK, this.x);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(s | 1);
                byte b2 = this.x;
                in4.d(iK2, b2, (et5) obj3, (uu5) obj, this.v, (String) obj4, this.t, this.u);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(s | 1);
                aab.y(this.t, (et5) obj4, this.v, this.u, (ypc) obj3, (uu5) obj, iK3, this.x);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ff(String str, boolean z, boolean z2, et5 et5Var, sr9 sr9Var, int i, int i2) {
        this.y = str;
        this.t = z;
        this.u = z2;
        this.z = et5Var;
        this.v = sr9Var;
        this.w = i;
        this.x = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ff(boolean z, et5 et5Var, sr9 sr9Var, boolean z2, ypc ypcVar, int i, int i2) {
        this.t = z;
        this.y = et5Var;
        this.v = sr9Var;
        this.u = z2;
        this.z = ypcVar;
        this.w = i;
        this.x = i2;
    }
}
