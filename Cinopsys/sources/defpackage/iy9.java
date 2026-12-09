package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iy9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ r14 t;

    public /* synthetic */ iy9(r14 r14Var, byte b) {
        this.q = b;
        this.t = r14Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        float fFloatValue;
        byte b = this.q;
        r14 r14Var = this.t;
        switch (b) {
            case 0:
                fFloatValue = ((Number) r14Var.a.getValue()).floatValue();
                break;
            default:
                fFloatValue = ((Number) r14Var.a.getValue()).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
