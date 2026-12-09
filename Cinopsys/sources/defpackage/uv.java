package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uv implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ s1b w;
    public final /* synthetic */ cz2 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ short z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uv(et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, jq1 jq1Var, ur1 ur1Var, s1b s1bVar, cz2 cz2Var, int i, int i2) {
        this.t = et5Var;
        this.u = sr9Var;
        this.v = z;
        this.A = fjeVar;
        this.B = jq1Var;
        this.C = ur1Var;
        this.w = s1bVar;
        this.x = cz2Var;
        this.y = i;
        this.z = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.y;
        Object obj3 = this.C;
        Object obj4 = this.B;
        Object obj5 = this.A;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                o7g.o((ut5) obj5, this.t, this.u, (ut5) obj4, this.x, this.v, (xj9) obj3, this.w, (uu5) obj, iK, this.z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                rpe.l(this.t, this.u, this.v, (fje) obj5, (jq1) obj4, (ur1) obj3, this.w, this.x, (uu5) obj, iK2, this.z);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uv(ut5 ut5Var, et5 et5Var, sr9 sr9Var, ut5 ut5Var2, cz2 cz2Var, boolean z, xj9 xj9Var, s1b s1bVar, int i, int i2) {
        this.A = ut5Var;
        this.t = et5Var;
        this.u = sr9Var;
        this.B = ut5Var2;
        this.x = cz2Var;
        this.v = z;
        this.C = xj9Var;
        this.w = s1bVar;
        this.y = i;
        this.z = i2;
    }
}
