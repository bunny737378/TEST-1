package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h8c implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ h8c(String str, int i, int i2, boolean z, et5 et5Var, sr9 sr9Var, poh pohVar, int i3) {
        this.t = str;
        this.u = i;
        this.v = i2;
        this.w = z;
        this.x = et5Var;
        this.y = sr9Var;
        this.z = pohVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.z;
        Object obj4 = this.y;
        Object obj5 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(this.v | 1);
                h9c.l(this.t, this.u, this.w, (t5h) obj5, (b4b) obj4, (gt5) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                o2e.i(this.t, this.u, this.v, this.w, (et5) obj5, (sr9) obj4, (poh) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ h8c(String str, int i, boolean z, t5h t5hVar, b4b b4bVar, gt5 gt5Var, int i2) {
        this.t = str;
        this.u = i;
        this.w = z;
        this.x = t5hVar;
        this.y = b4bVar;
        this.z = gt5Var;
        this.v = i2;
    }
}
