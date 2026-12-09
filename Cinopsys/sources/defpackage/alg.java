package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class alg implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ wv0 t;

    public /* synthetic */ alg(wv0 wv0Var) {
        this.t = wv0Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    jlg.g(wv0Var, uu5Var, 0);
                }
                break;
            default:
                num.getClass();
                jlg.g(wv0Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ alg(wv0 wv0Var, int i) {
        this.t = wv0Var;
    }
}
