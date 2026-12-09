package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q65 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ wj2 t;

    public /* synthetic */ q65(wj2 wj2Var, byte b) {
        this.q = b;
        this.t = wj2Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        wj2 wj2Var = this.t;
        switch (b) {
            case 0:
                return Float.valueOf(wj2Var.a());
            case 1:
                return Float.valueOf(wj2Var.a());
            case 2:
                wj2Var.t.i(0.0f);
                return woi.a;
            default:
                return Float.valueOf(wj2Var.a());
        }
    }
}
