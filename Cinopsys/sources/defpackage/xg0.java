package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xg0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;

    public /* synthetic */ xg0(boolean z, boolean z2, int i, byte b) {
        this.q = b;
        this.t = z;
        this.u = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.u;
        boolean z2 = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                o7g.C(z2, z, uu5Var, nal.K(7));
                break;
            default:
                qw4.m(z2, z, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
