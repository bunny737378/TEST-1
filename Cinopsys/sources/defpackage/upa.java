package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class upa implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ short u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ wt5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ upa(ypa ypaVar, String str, wt5 wt5Var, boolean z, int i, int i2) {
        this.w = ypaVar;
        this.x = str;
        this.y = wt5Var;
        this.t = z;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        short s = this.u;
        Object obj3 = this.x;
        Object obj4 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(s | 1);
                k2a.n((ypa) obj4, (String) obj3, this.y, this.t, (uu5) obj, iK, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(s | 1);
                g9h.e((vub) obj4, (jq) obj3, this.t, (cz2) this.y, (uu5) obj, iK2, this.v);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ upa(vub vubVar, jq jqVar, boolean z, cz2 cz2Var, int i, int i2) {
        this.w = vubVar;
        this.x = jqVar;
        this.t = z;
        this.y = cz2Var;
        this.u = i;
        this.v = i2;
    }
}
