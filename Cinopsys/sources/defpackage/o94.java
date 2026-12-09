package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o94 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ wt5 t;

    public /* synthetic */ o94(wt5 wt5Var, byte b) {
        this.q = b;
        this.t = wt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        wt5 wt5Var = this.t;
        switch (b) {
            case 0:
                ev1 ev1Var = (ev1) obj;
                ev1Var.getClass();
                wt5Var.n(ev1Var.a, Integer.valueOf(ev1Var.i), Integer.valueOf(ev1Var.j), ev1Var.b);
                break;
            default:
                ev1 ev1Var2 = (ev1) obj;
                ev1Var2.getClass();
                wt5Var.n(ev1Var2.a, Integer.valueOf(ev1Var2.i), Integer.valueOf(ev1Var2.j), ev1Var2.b);
                break;
        }
        return woiVar;
    }
}
