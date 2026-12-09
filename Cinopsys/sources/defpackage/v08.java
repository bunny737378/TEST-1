package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v08 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ v08(String str, et5 et5Var, et5 et5Var2, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = et5Var;
        this.v = et5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        et5 et5Var2 = this.u;
        String str = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                a18.D(str, et5Var2, et5Var, uu5Var, nal.K(1));
                break;
            case 1:
                vbb.T(str, et5Var2, et5Var, uu5Var, nal.K(1));
                break;
            default:
                h7e.n(str, et5Var2, et5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
