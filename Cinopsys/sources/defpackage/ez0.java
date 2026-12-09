package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ez0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ qt5 y;
    public final /* synthetic */ qt5 z;

    public /* synthetic */ ez0(Object obj, boolean z, boolean z2, boolean z3, boolean z4, qt5 qt5Var, qt5 qt5Var2, int i, byte b) {
        this.q = b;
        this.x = obj;
        this.t = z;
        this.u = z2;
        this.v = z3;
        this.w = z4;
        this.y = qt5Var;
        this.z = qt5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        qt5 qt5Var = this.z;
        qt5 qt5Var2 = this.y;
        Object obj3 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                dbg.t((String) obj3, this.t, this.u, this.v, this.w, (gt5) qt5Var2, (gt5) qt5Var, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                hoe.v((hw0) obj3, this.t, this.u, this.v, this.w, (et5) qt5Var2, (et5) qt5Var, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
