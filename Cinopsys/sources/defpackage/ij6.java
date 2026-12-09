package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ij6 implements ut5 {
    public final /* synthetic */ et5 A;
    public final /* synthetic */ et5 B;
    public final /* synthetic */ et5 C;
    public final /* synthetic */ byte q;
    public final /* synthetic */ a3b t;
    public final /* synthetic */ mx6 u;
    public final /* synthetic */ ml7 v;
    public final /* synthetic */ int w;
    public final /* synthetic */ float x;
    public final /* synthetic */ gt5 y;
    public final /* synthetic */ gt5 z;

    public /* synthetic */ ij6(a3b a3bVar, mx6 mx6Var, ml7 ml7Var, int i, float f, gt5 gt5Var, gt5 gt5Var2, et5 et5Var, et5 et5Var2, et5 et5Var3, int i2, byte b) {
        this.q = b;
        this.t = a3bVar;
        this.u = mx6Var;
        this.v = ml7Var;
        this.w = i;
        this.x = f;
        this.y = gt5Var;
        this.z = gt5Var2;
        this.A = et5Var;
        this.B = et5Var2;
        this.C = et5Var3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1572865);
                sj6.p(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1572865);
                sj6.q(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
