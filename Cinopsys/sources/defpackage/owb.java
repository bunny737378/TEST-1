package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class owb implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Double u;

    public /* synthetic */ owb(int i, Double d, int i2, byte b) {
        this.q = b;
        this.t = i;
        this.u = d;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Double d = this.u;
        int i = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                fcb.h(i, d, uu5Var, nal.K(1));
                break;
            default:
                avc.e(i, d, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
