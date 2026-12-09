package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pa1 implements et5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;
    public final /* synthetic */ Object v;

    public /* synthetic */ pa1(float f, float f2, d5g d5gVar) {
        this.t = f;
        this.u = f2;
        this.v = d5gVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        float fT;
        byte b = this.q;
        float f = this.u;
        Object obj = this.v;
        float f2 = this.t;
        switch (b) {
            case 0:
                ib1 ib1Var = (ib1) ((d5g) obj).getValue();
                if (ib1Var != null) {
                    return Float.valueOf((f2 + ib1Var.f) * f);
                }
                return null;
            case 1:
                fT = zsk.t((((Number) ((d5g) obj).getValue()).floatValue() - f2) / f, 0.0f, 1.0f);
                break;
            default:
                fT = zsk.t((f2 - ((Number) ((et5) obj).b()).floatValue()) / f, 0.0f, 1.0f);
                break;
        }
        return Float.valueOf(fT);
    }

    public /* synthetic */ pa1(float f, et5 et5Var, float f2) {
        this.t = f;
        this.v = et5Var;
        this.u = f2;
    }

    public /* synthetic */ pa1(d5g d5gVar, float f, float f2) {
        this.v = d5gVar;
        this.t = f;
        this.u = f2;
    }
}
