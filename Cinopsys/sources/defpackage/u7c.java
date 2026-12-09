package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u7c implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ w48 t;

    public /* synthetic */ u7c(w48 w48Var, byte b) {
        this.q = b;
        this.t = w48Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        w48 w48Var = this.t;
        switch (b) {
            case 0:
                w48Var.b.setValue(null);
                break;
            case 1:
                w48Var.f.setValue(null);
                break;
            case 2:
                w48Var.g.setValue(null);
                break;
            case 3:
                w48Var.d.setValue(null);
                break;
            case 4:
                w48Var.e.setValue(null);
                break;
            case 5:
                w48Var.a(null);
                break;
            default:
                w48Var.c.setValue(null);
                break;
        }
        return woiVar;
    }
}
