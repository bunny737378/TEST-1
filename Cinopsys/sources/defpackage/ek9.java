package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ek9 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ cz2 w;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ qt5 z;

    public /* synthetic */ ek9(ik4 ik4Var, boolean z, et5 et5Var, et5 et5Var2, gt5 gt5Var, et5 et5Var3, sr9 sr9Var, cz2 cz2Var, int i) {
        this.y = ik4Var;
        this.t = z;
        this.u = et5Var;
        this.z = et5Var2;
        this.A = gt5Var;
        this.B = et5Var3;
        this.v = sr9Var;
        this.w = cz2Var;
        this.x = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.x;
        Object obj3 = this.B;
        Object obj4 = this.A;
        qt5 qt5Var = this.z;
        Object obj5 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                ik9.b((ut5) obj5, this.u, this.v, (ut5) qt5Var, this.w, this.t, (xj9) obj4, (s1b) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                aab.j((ik4) obj5, this.t, this.u, (et5) qt5Var, (gt5) obj4, (et5) obj3, this.v, this.w, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ek9(ut5 ut5Var, et5 et5Var, sr9 sr9Var, ut5 ut5Var2, cz2 cz2Var, boolean z, xj9 xj9Var, s1b s1bVar, int i) {
        this.y = ut5Var;
        this.u = et5Var;
        this.v = sr9Var;
        this.z = ut5Var2;
        this.w = cz2Var;
        this.t = z;
        this.A = xj9Var;
        this.B = s1bVar;
        this.x = i;
    }
}
