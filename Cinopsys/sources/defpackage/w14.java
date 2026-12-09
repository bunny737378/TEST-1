package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w14 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ if9 u;

    public /* synthetic */ w14(gt5 gt5Var, if9 if9Var, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = if9Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        if9 if9Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                Integer num = if9Var.f;
                num.getClass();
                gt5Var.j(num);
                break;
            case 1:
                gt5Var.j(if9Var);
                break;
            case 2:
                gt5Var.j(if9Var);
                break;
            default:
                gt5Var.j(if9Var);
                break;
        }
        return woiVar;
    }
}
