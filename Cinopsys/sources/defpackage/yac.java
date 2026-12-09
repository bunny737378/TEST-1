package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yac implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vt5 t;
    public final /* synthetic */ lk4 u;

    public /* synthetic */ yac(vt5 vt5Var, lk4 lk4Var, byte b) {
        this.q = b;
        this.t = vt5Var;
        this.u = lk4Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        lk4 lk4Var = this.u;
        vt5 vt5Var = this.t;
        switch (b) {
            case 0:
                vt5Var.g(lk4Var.a, Integer.valueOf(lk4Var.h), lk4Var.b);
                break;
            default:
                vt5Var.g(lk4Var.a, Integer.valueOf(lk4Var.h), lk4Var.b);
                break;
        }
        return woiVar;
    }
}
