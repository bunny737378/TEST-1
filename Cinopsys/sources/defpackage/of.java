package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class of implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ of(byte b, int i, et5 et5Var, et5 et5Var2) {
        this.q = b;
        this.t = et5Var;
        this.u = i;
        this.v = et5Var2;
    }

    @Override // defpackage.et5
    public final Object b() {
        float fN;
        float fL;
        byte b = this.q;
        et5 et5Var = this.v;
        int i = this.u;
        et5 et5Var2 = this.t;
        switch (b) {
            case 0:
                fN = dg.n(((Number) et5Var2.b()).floatValue(), ((Number) dg.d.get(i)).floatValue(), 0.04f);
                fL = dg.l(((Number) et5Var.b()).floatValue());
                break;
            default:
                fN = jlg.l(((Number) et5Var2.b()).floatValue(), (i == 0 ? 0.06f : 0.12f) + 0.17f);
                fL = ((Number) et5Var.b()).floatValue();
                break;
        }
        return Float.valueOf(fL * fN);
    }
}
