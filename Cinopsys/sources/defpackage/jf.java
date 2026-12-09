package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jf implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ jf(et5 et5Var, et5 et5Var2, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = et5Var2;
    }

    @Override // defpackage.et5
    public final Object b() {
        float fN;
        float fL;
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        et5 et5Var2 = this.t;
        switch (b) {
            case 0:
                fN = dg.n(((Number) et5Var2.b()).floatValue(), 0.94f, 0.06f);
                fL = dg.l(((Number) et5Var.b()).floatValue());
                break;
            case 1:
                et5Var2.b();
                et5Var.b();
                return woiVar;
            case 2:
                et5Var2.b();
                et5Var.b();
                return woiVar;
            case 3:
                et5Var2.b();
                et5Var.b();
                return woiVar;
            case 4:
                fN = jlg.l(((Number) et5Var2.b()).floatValue(), 0.66f);
                fL = ((Number) et5Var.b()).floatValue();
                break;
            default:
                fN = jlg.l(((Number) et5Var2.b()).floatValue(), 0.03f);
                fL = ((Number) et5Var.b()).floatValue();
                break;
        }
        return Float.valueOf(fL * fN);
    }
}
