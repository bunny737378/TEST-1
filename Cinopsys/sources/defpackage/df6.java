package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class df6 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ et5 w;
    public final /* synthetic */ sr9 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    public /* synthetic */ df6(mui muiVar, et5 et5Var, et5 et5Var2, wv0 wv0Var, v30 v30Var, boolean z, sr9 sr9Var, Boolean bool, String str, int i) {
        this.z = muiVar;
        this.v = et5Var;
        this.w = et5Var2;
        this.A = wv0Var;
        this.B = v30Var;
        this.u = z;
        this.x = sr9Var;
        this.C = bool;
        this.t = str;
        this.y = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.y;
        Object obj3 = this.C;
        Object obj4 = this.B;
        Object obj5 = this.A;
        Object obj6 = this.z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                zr4.j((mui) obj6, this.v, this.w, (wv0) obj5, (v30) obj4, this.u, this.x, (Boolean) obj3, this.t, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                vbb.M(this.t, (zs6) obj6, this.u, (gt5) obj5, this.v, this.w, (et5) obj4, (ck5) obj3, this.x, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ df6(String str, zs6 zs6Var, boolean z, gt5 gt5Var, et5 et5Var, et5 et5Var2, et5 et5Var3, ck5 ck5Var, sr9 sr9Var, int i) {
        this.t = str;
        this.z = zs6Var;
        this.u = z;
        this.A = gt5Var;
        this.v = et5Var;
        this.w = et5Var2;
        this.B = et5Var3;
        this.C = ck5Var;
        this.x = sr9Var;
        this.y = i;
    }
}
