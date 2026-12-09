package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pq implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ w04 t;

    public /* synthetic */ pq(w04 w04Var, byte b) {
        this.q = b;
        this.t = w04Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        w04 w04Var = this.t;
        switch (b) {
            case 0:
                return Float.valueOf(w04Var.y0(125.0f));
            case 1:
                return new rma(((long) Float.floatToRawIntBits((w04Var.N0(80.0f) - w04Var.N0(56.0f)) / 2.0f)) << 32);
            default:
                return Float.valueOf(w04Var.y0(125.0f));
        }
    }
}
