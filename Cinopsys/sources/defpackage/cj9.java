package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cj9 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ String t;
    public final /* synthetic */ byte u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cj9(int i, int i2, cz2 cz2Var, cz2 cz2Var2, sr9 sr9Var, String str) {
        this.v = sr9Var;
        this.w = cz2Var;
        this.t = str;
        this.x = cz2Var2;
        this.u = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(3073);
                byte b2 = this.u;
                xg7.s(iK, b2, (cz2) obj3, (cz2) obj5, (uu5) obj, (sr9) obj4, this.t);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                xg7.G(this.t, (String) obj4, (String) obj3, (et5) obj5, (uu5) obj, iK2, this.u);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(1);
                h9g.d(this.t, (t8g) obj3, (sr9) obj4, (jw6) obj5, (uu5) obj, iK3, this.u);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(3073);
                h7e.A(this.t, (d17) obj5, (sr9) obj4, (cz2) obj3, (uu5) obj, iK4, this.u);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cj9(String str, d17 d17Var, sr9 sr9Var, cz2 cz2Var, int i, int i2) {
        this.t = str;
        this.x = d17Var;
        this.v = sr9Var;
        this.w = cz2Var;
        this.u = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cj9(String str, t8g t8gVar, sr9 sr9Var, jw6 jw6Var, int i, int i2) {
        this.t = str;
        this.w = t8gVar;
        this.v = sr9Var;
        this.x = jw6Var;
        this.u = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cj9(String str, String str2, String str3, et5 et5Var, int i, int i2) {
        this.t = str;
        this.v = str2;
        this.w = str3;
        this.x = et5Var;
        this.u = i2;
    }
}
