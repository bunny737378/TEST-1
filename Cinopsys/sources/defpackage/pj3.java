package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pj3 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Enum w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ qt5 y;
    public final /* synthetic */ Object z;

    public /* synthetic */ pj3(t48 t48Var, gt5 gt5Var, int i, String str, gt5 gt5Var2, r58 r58Var, gt5 gt5Var3, et5 et5Var, sr9 sr9Var, int i2) {
        this.w = t48Var;
        this.u = gt5Var;
        this.v = i;
        this.z = str;
        this.x = gt5Var2;
        this.A = r58Var;
        this.y = gt5Var3;
        this.t = et5Var;
        this.B = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.z;
        qt5 qt5Var = this.y;
        Object obj6 = this.x;
        Enum r8 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(14180401);
                yy1.u((t48) r8, this.u, this.v, (String) obj5, (gt5) obj6, (r58) obj4, (gt5) qt5Var, this.t, (sr9) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.v | 1);
                h9c.j((v58) r8, (lcc) obj6, (cz2) qt5Var, this.t, (et5) obj5, (et5) obj4, this.u, (et5) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ pj3(v58 v58Var, lcc lccVar, cz2 cz2Var, et5 et5Var, et5 et5Var2, et5 et5Var3, gt5 gt5Var, et5 et5Var4, int i) {
        this.w = v58Var;
        this.x = lccVar;
        this.y = cz2Var;
        this.t = et5Var;
        this.z = et5Var2;
        this.A = et5Var3;
        this.u = gt5Var;
        this.B = et5Var4;
        this.v = i;
    }
}
