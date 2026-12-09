package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uc5 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ Double u;
    public final /* synthetic */ Double v;
    public final /* synthetic */ ut5 w;

    public /* synthetic */ uc5(String str, Double d, Double d2, ut5 ut5Var, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = d;
        this.v = d2;
        this.w = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                gq4.c(this.t, this.u, this.v, this.w, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                aab.i(this.t, this.u, this.v, this.w, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
