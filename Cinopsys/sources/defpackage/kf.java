package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kf implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ int u;

    public /* synthetic */ kf(et5 et5Var, int i, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = i;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        int i = this.u;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                return Float.valueOf(dg.l(((Number) et5Var.b()).floatValue()) * nl4.g.b(ee6.b(((Number) et5Var.b()).floatValue(), (i * 0.06f) + 0.05f + 0.17f, 0.08f, 0.0f, 1.0f)));
            case 1:
                return Float.valueOf(1.0f - dg.n(((Number) et5Var.b()).floatValue(), ((Number) dg.c.get(i)).floatValue(), 0.07f));
            case 2:
                return Float.valueOf(dg.n(((Number) et5Var.b()).floatValue(), ((Number) dg.e.get(i)).floatValue(), 0.05f));
            default:
                return Boolean.valueOf(((Number) et5Var.b()).floatValue() >= (((float) i) * 90.0f) + 3000.0f || Math.sin(lri.h(i, ((Number) et5Var.b()).floatValue())) < 0.0d);
        }
    }
}
