package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vt7 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ ka4 u;

    public /* synthetic */ vt7(gt5 gt5Var, ka4 ka4Var, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = ka4Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        ka4 ka4Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(new sz7((String) null, ka4Var.a, ka4Var.i, 1));
                break;
            case 1:
                gt5Var.j(ka4Var);
                break;
            case 2:
                gt5Var.j(ka4Var);
                break;
            case 3:
                gt5Var.j(ka4Var.a);
                break;
            default:
                gt5Var.j(ka4Var.a);
                break;
        }
        return woiVar;
    }
}
