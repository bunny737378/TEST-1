package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v27 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ w27 t;

    public /* synthetic */ v27(w27 w27Var, byte b) {
        this.q = b;
        this.t = w27Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        w27 w27Var = this.t;
        uhi uhiVar = (uhi) obj;
        switch (b) {
            case 0:
                uhiVar.getClass();
                w27 w27Var2 = (w27) uhiVar;
                e9k e9kVar = w27Var.H;
                if (!e77.i(w27Var2.G, e9kVar)) {
                    w27Var2.G = e9kVar;
                    w27Var2.u1();
                }
                return thi.t;
            default:
                uhiVar.getClass();
                w27Var.G = ((w27) uhiVar).H;
                return Boolean.FALSE;
        }
    }
}
