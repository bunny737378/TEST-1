package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oc2 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ cz2 w;

    public /* synthetic */ oc2(et5 et5Var, boolean z, sr9 sr9Var, cz2 cz2Var, int i) {
        this.t = et5Var;
        this.u = z;
        this.v = sr9Var;
        this.w = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(24625);
                cz1.e(this.u, this.t, this.v, 1082130432L, this.w, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                us3.o(nal.K(3073), this.w, this.t, (uu5) obj, this.v, this.u);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ oc2(boolean z, et5 et5Var, sr9 sr9Var, cz2 cz2Var, int i) {
        this.u = z;
        this.t = et5Var;
        this.v = sr9Var;
        this.w = cz2Var;
    }
}
