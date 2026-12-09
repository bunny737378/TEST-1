package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class du2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ du2(int i, int i2, et5 et5Var, boolean z) {
        this.q = (byte) 2;
        this.u = z;
        this.t = i;
        this.v = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        int i = this.t;
        boolean z = this.u;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                cz1.p(i, nal.K(1), et5Var, uu5Var, z);
                break;
            case 1:
                n7b.x(i, nal.K(1), et5Var, uu5Var, z);
                break;
            default:
                a7e.p(i, nal.K(385), et5Var, uu5Var, z);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ du2(int i, boolean z, et5 et5Var, int i2, byte b) {
        this.q = b;
        this.t = i;
        this.u = z;
        this.v = et5Var;
    }
}
