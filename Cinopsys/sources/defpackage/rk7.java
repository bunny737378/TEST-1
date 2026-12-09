package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rk7 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ml7 t;

    public /* synthetic */ rk7(ml7 ml7Var, byte b) {
        this.q = b;
        this.t = ml7Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ml7 ml7Var = this.t;
        switch (b) {
            case 0:
                return Integer.valueOf(((xk7) ml7Var.d.getValue()).m);
            case 1:
                return new il7(ml7Var);
            default:
                return Boolean.valueOf(((c4b) ml7Var.c.b).h() > 0);
        }
    }
}
