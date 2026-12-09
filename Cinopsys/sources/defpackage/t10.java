package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t10 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c30 t;

    public /* synthetic */ t10(c30 c30Var, byte b) {
        this.q = b;
        this.t = c30Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        c30 c30Var = this.t;
        switch (b) {
            case 0:
                return Float.valueOf(((Number) c30Var.t.getValue()).floatValue());
            case 1:
                return Float.valueOf(((Number) c30Var.t.getValue()).floatValue());
            default:
                rma rmaVar = (rma) c30Var.t.getValue();
                long j = rmaVar.a;
                return rmaVar;
        }
    }
}
