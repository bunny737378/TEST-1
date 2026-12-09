package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ufa implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ float t;
    public final /* synthetic */ String u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ et5 w;
    public final /* synthetic */ et5 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ufa(ea6 ea6Var, do7 do7Var, float f, String str, String str2, boolean z, et5 et5Var, et5 et5Var2, int i) {
        this.z = ea6Var;
        this.A = do7Var;
        this.t = f;
        this.u = str;
        this.B = str2;
        this.v = z;
        this.w = et5Var;
        this.x = et5Var2;
        this.y = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                yfa.a((wh9) obj5, this.y, this.t, this.v, this.u, (gt5) obj4, this.w, (gt5) obj3, this.x, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.y | 1);
                syd.q((ea6) obj5, (do7) obj4, this.t, this.u, (String) obj3, this.v, this.w, this.x, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ufa(wh9 wh9Var, int i, float f, boolean z, String str, gt5 gt5Var, et5 et5Var, gt5 gt5Var2, et5 et5Var2, int i2) {
        this.z = wh9Var;
        this.y = i;
        this.t = f;
        this.v = z;
        this.u = str;
        this.A = gt5Var;
        this.w = et5Var;
        this.B = gt5Var2;
        this.x = et5Var2;
    }
}
