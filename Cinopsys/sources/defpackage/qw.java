package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qw implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ int v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qw(int i, int i2, cz2 cz2Var, cz2 cz2Var2, sr9 sr9Var, String str) {
        this.q = (byte) 7;
        this.x = str;
        this.t = sr9Var;
        this.u = cz2Var;
        this.y = cz2Var2;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        Object obj3 = this.y;
        Object obj4 = this.u;
        Object obj5 = this.t;
        Object obj6 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ww.a((qnb) obj6, (et5) obj5, (rnb) obj3, (cz2) obj4, (uu5) obj, nal.K(i | 1), this.w);
                break;
            case 1:
                ((Integer) obj2).getClass();
                rpe.k((zkg) obj6, (et5) obj5, (String) obj3, (cz2) obj4, (uu5) obj, nal.K(i | 1), this.w);
                break;
            case 2:
                ((Integer) obj2).getClass();
                aab.O((String) obj6, (Boolean) obj3, (et5) obj5, (sr9) obj4, (uu5) obj, nal.K(i | 1), this.w);
                break;
            case 3:
                ((Integer) obj2).getClass();
                syd.r((et5) obj5, (ea6) obj6, (sr9) obj3, (cz2) obj4, (uu5) obj, nal.K(i | 1), this.w);
                break;
            case 4:
                ((Integer) obj2).getClass();
                h9g.b((String) obj6, (k9g) obj5, (sr9) obj3, (String) obj4, (uu5) obj, nal.K(i | 1), this.w);
                break;
            case 5:
                ((Integer) obj2).getClass();
                h9g.l((e9g) obj6, (t8g) obj5, (gt5) obj3, (sr9) obj4, (uu5) obj, nal.K(i | 1), this.w);
                break;
            case 6:
                ((Integer) obj2).getClass();
                h9g.g((sr9) obj6, (et5) obj5, (String) obj3, (cz2) obj4, (uu5) obj, nal.K(i | 1), this.w);
                break;
            default:
                cz2 cz2Var = (cz2) obj4;
                cz2 cz2Var2 = (cz2) obj3;
                uu5 uu5Var = (uu5) obj;
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                byte b2 = this.w;
                h9g.f(iK, b2, cz2Var, cz2Var2, uu5Var, (sr9) obj5, (String) obj6);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qw(et5 et5Var, ea6 ea6Var, sr9 sr9Var, cz2 cz2Var, int i, int i2) {
        this.q = (byte) 3;
        this.t = et5Var;
        this.x = ea6Var;
        this.y = sr9Var;
        this.u = cz2Var;
        this.v = i;
        this.w = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qw(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, byte b) {
        this.q = b;
        this.x = obj;
        this.t = obj2;
        this.y = obj3;
        this.u = obj4;
        this.v = i;
        this.w = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qw(String str, Boolean bool, et5 et5Var, sr9 sr9Var, int i, int i2) {
        this.q = (byte) 2;
        this.x = str;
        this.y = bool;
        this.t = et5Var;
        this.u = sr9Var;
        this.v = i;
        this.w = i2;
    }
}
