package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sm5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ an5 u;

    public /* synthetic */ sm5(gt5 gt5Var, an5 an5Var, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = an5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        an5 an5Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(Integer.valueOf(an5Var.a));
                break;
            default:
                gt5Var.j(new jfb((String) null, Integer.valueOf(an5Var.a), 1));
                break;
        }
        return woiVar;
    }
}
