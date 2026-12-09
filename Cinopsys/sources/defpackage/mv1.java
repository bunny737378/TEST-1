package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mv1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ mv1(int i, et5 et5Var, String str, boolean z) {
        this.q = (byte) 3;
        this.u = z;
        this.t = str;
        this.v = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        boolean z = this.u;
        String str = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                h8e.g(nal.K(1), et5Var, uu5Var, str, z);
                break;
            case 1:
                ick.q(nal.K(1), et5Var, uu5Var, str, z);
                break;
            case 2:
                ick.s(nal.K(1), et5Var, uu5Var, str, z);
                break;
            case 3:
                hi9.b(nal.K(1), et5Var, uu5Var, str, z);
                break;
            case 4:
                k2a.r(nal.K(1), et5Var, uu5Var, str, z);
                break;
            default:
                dbb.k(nal.K(1), et5Var, uu5Var, str, z);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ mv1(byte b, int i, et5 et5Var, String str, boolean z) {
        this.q = b;
        this.t = str;
        this.u = z;
        this.v = et5Var;
    }
}
