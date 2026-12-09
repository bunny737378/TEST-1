package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v10 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ zm1 t;
    public final /* synthetic */ c30 u;

    public /* synthetic */ v10(zm1 zm1Var, c30 c30Var, byte b) {
        this.q = b;
        this.t = zm1Var;
        this.u = c30Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        float f;
        float fFloatValue;
        byte b = this.q;
        c30 c30Var = this.u;
        zm1 zm1Var = this.t;
        switch (b) {
            case 0:
                f = zm1Var.b;
                fFloatValue = ((Number) c30Var.t.getValue()).floatValue();
                break;
            case 1:
                f = zm1Var.b;
                fFloatValue = ((Number) c30Var.t.getValue()).floatValue();
                break;
            case 2:
                f = zm1Var.b;
                fFloatValue = ((Number) c30Var.t.getValue()).floatValue();
                break;
            default:
                f = zm1Var.b;
                fFloatValue = ((Number) c30Var.t.getValue()).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue * f);
    }
}
