package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r7c implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yj2 t;

    public /* synthetic */ r7c(yj2 yj2Var, byte b) {
        this.q = b;
        this.t = yj2Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        yj2 yj2Var = this.t;
        switch (b) {
            case 0:
                return Float.valueOf(1.0f - yj2Var.c());
            case 1:
                return Float.valueOf(yj2Var.c());
            default:
                return Boolean.valueOf(yj2Var.c() < 1.0f);
        }
    }
}
