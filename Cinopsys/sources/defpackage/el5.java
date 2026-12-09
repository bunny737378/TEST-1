package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class el5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ sk5 u;

    public /* synthetic */ el5(gt5 gt5Var, sk5 sk5Var, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = sk5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        sk5 sk5Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(sk5Var.c.d);
                break;
            case 1:
                gt5Var.j(Long.valueOf(sk5Var.a));
                break;
            case 2:
                gt5Var.j(Long.valueOf(sk5Var.a));
                break;
            default:
                gt5Var.j(sk5Var.c.d);
                break;
        }
        return woiVar;
    }
}
