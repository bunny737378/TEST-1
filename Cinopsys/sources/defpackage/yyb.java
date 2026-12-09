package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yyb implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yyb(t8g t8gVar, zd9 zd9Var, boolean z, sr9 sr9Var, int i, int i2) {
        this.w = t8gVar;
        this.x = zd9Var;
        this.t = z;
        this.u = sr9Var;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                vbb.A((h3j) obj4, this.u, this.t, (et5) obj3, (uu5) obj, iK, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                o7g.l((t8g) obj4, (zd9) obj3, this.t, this.u, (uu5) obj, iK2, this.v);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yyb(h3j h3jVar, sr9 sr9Var, boolean z, et5 et5Var, int i, int i2) {
        this.w = h3jVar;
        this.u = sr9Var;
        this.t = z;
        this.x = et5Var;
        this.v = i2;
    }
}
