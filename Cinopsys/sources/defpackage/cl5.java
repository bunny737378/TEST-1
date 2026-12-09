package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cl5 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ml5 t;

    public /* synthetic */ cl5(ml5 ml5Var, byte b) {
        this.q = b;
        this.t = ml5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        ml5 ml5Var = this.t;
        switch (b) {
            case 0:
                il5 il5Var = (il5) obj;
                il5Var.getClass();
                ml5Var.f(new zk5(il5Var));
                break;
            case 1:
                ml5Var.f(new uk5(((Long) obj).longValue()));
                break;
            case 2:
                ml5Var.f(new wk5(((Long) obj).longValue()));
                break;
            default:
                il5 il5Var2 = (il5) obj;
                il5Var2.getClass();
                ml5Var.f(new zk5(il5Var2));
                break;
        }
        return woiVar;
    }
}
