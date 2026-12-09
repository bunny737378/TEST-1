package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dyf implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ cz2 v;
    public final /* synthetic */ t5h w;
    public final /* synthetic */ long x;
    public final /* synthetic */ long y;

    public /* synthetic */ dyf(cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, t5h t5hVar, long j, long j2) {
        this.t = cz2Var;
        this.u = cz2Var2;
        this.v = cz2Var3;
        this.w = t5hVar;
        this.x = j;
        this.y = j2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    uu5Var.i0(-168956728);
                    uu5Var.i0(-942207887);
                    h7e.j(this.u, this.t, this.v, this.w, this.x, this.y, uu5Var, 0);
                    uu5Var.r(false);
                    uu5Var.r(false);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                h7e.j(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ dyf(cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, t5h t5hVar, long j, long j2, int i) {
        this.t = cz2Var;
        this.u = cz2Var2;
        this.v = cz2Var3;
        this.w = t5hVar;
        this.x = j;
        this.y = j2;
    }
}
