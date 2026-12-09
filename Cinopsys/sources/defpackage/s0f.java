package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s0f implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ int v;

    public /* synthetic */ s0f(et5 et5Var, gt5 gt5Var, int i, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = gt5Var;
        this.v = i;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        int i = this.v;
        gt5 gt5Var = this.u;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                et5Var.b();
                gt5Var.j(new tte(i));
                return woi.a;
            default:
                return Float.valueOf((1.0f - jlg.n(((Number) et5Var.b()).floatValue(), 0.66f, 0.04f)) * jlg.l(((Number) et5Var.b()).floatValue(), ((Number) gt5Var.j(Integer.valueOf(i))).floatValue()));
        }
    }
}
