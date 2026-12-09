package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gx implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ long u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ gx(et5 et5Var, boolean z, long j, ea6 ea6Var, gt5 gt5Var, int i) {
        this.v = et5Var;
        this.t = z;
        this.u = j;
        this.w = ea6Var;
        this.x = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        switch (b) {
            case 0:
                fzi fziVar = (fzi) obj5;
                sr9 sr9Var = (sr9) obj4;
                cna cnaVar = (cna) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    ick.c(x13.p.a(fziVar), ul8.N(1260045569, new ix(this.u, this.t, sr9Var, cnaVar), uu5Var), uu5Var, 48);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                as4.a((et5) obj5, this.t, this.u, (ea6) obj4, (gt5) obj3, (uu5) obj, nal.K(24583));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ gx(fzi fziVar, long j, boolean z, sr9 sr9Var, cna cnaVar) {
        this.v = fziVar;
        this.u = j;
        this.t = z;
        this.w = sr9Var;
        this.x = cnaVar;
    }
}
