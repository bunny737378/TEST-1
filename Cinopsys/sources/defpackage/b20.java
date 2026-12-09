package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b20 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ int y;
    public final /* synthetic */ byte z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b20(String str, int i, boolean z, et5 et5Var, boolean z2, sr9 sr9Var, int i2, int i3) {
        this.A = str;
        this.t = i;
        this.u = z;
        this.v = et5Var;
        this.w = z2;
        this.x = sr9Var;
        this.y = i2;
        this.z = i3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.y;
        Object obj3 = this.x;
        Object obj4 = this.A;
        Object obj5 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                m20.a(this.u, (et5) obj5, (sr9) obj3, (et5) obj4, this.t, this.w, (uu5) obj, iK, this.z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                m20.j((String) obj4, this.t, this.u, (et5) obj5, this.w, (sr9) obj3, (uu5) obj, iK2, this.z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                ch2.l((String) obj5, (d17) obj4, this.z, this.t, (bz1) obj3, this.u, this.w, (uu5) obj, iK3);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b20(String str, d17 d17Var, int i, int i2, bz1 bz1Var, boolean z, boolean z2, int i3) {
        this.v = str;
        this.A = d17Var;
        this.z = i;
        this.t = i2;
        this.x = bz1Var;
        this.u = z;
        this.w = z2;
        this.y = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b20(boolean z, et5 et5Var, sr9 sr9Var, et5 et5Var2, int i, boolean z2, int i2, int i3) {
        this.u = z;
        this.v = et5Var;
        this.x = sr9Var;
        this.A = et5Var2;
        this.t = i;
        this.w = z2;
        this.y = i2;
        this.z = i3;
    }
}
