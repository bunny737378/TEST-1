package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zz5 implements ut5 {
    public final /* synthetic */ et5 A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ boolean C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ jw6 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;
    public final /* synthetic */ et5 w;
    public final /* synthetic */ String x;
    public final /* synthetic */ et5 y;
    public final /* synthetic */ String z;

    public /* synthetic */ zz5(jw6 jw6Var, String str, String str2, et5 et5Var, String str3, et5 et5Var2, String str4, et5 et5Var3, boolean z, boolean z2, boolean z3) {
        this.t = jw6Var;
        this.u = str;
        this.v = str2;
        this.w = et5Var;
        this.x = str3;
        this.y = et5Var2;
        this.z = str4;
        this.A = et5Var3;
        this.B = z;
        this.C = z2;
        this.D = z3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                g06.d(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, (uu5) obj, nal.K(1));
                break;
            default:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    g06.d(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, uu5Var, 0);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ zz5(jw6 jw6Var, String str, String str2, et5 et5Var, String str3, et5 et5Var2, String str4, et5 et5Var3, boolean z, boolean z2, boolean z3, int i) {
        this.t = jw6Var;
        this.u = str;
        this.v = str2;
        this.w = et5Var;
        this.x = str3;
        this.y = et5Var2;
        this.z = str4;
        this.A = et5Var3;
        this.B = z;
        this.C = z2;
        this.D = z3;
    }
}
