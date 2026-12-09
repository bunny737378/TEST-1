package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rr3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ck5 t;
    public final /* synthetic */ sj5 u;

    public /* synthetic */ rr3(ck5 ck5Var, sj5 sj5Var, byte b) {
        this.q = b;
        this.t = ck5Var;
        this.u = sj5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        sj5 sj5Var = this.u;
        ck5 ck5Var = this.t;
        switch (b) {
            case 0:
                if (!ck5.b(ck5Var)) {
                    ((uj5) sj5Var).h(6, true);
                }
                break;
            default:
                ck5.b(ck5Var);
                ((uj5) sj5Var).h(1, true);
                break;
        }
        return woiVar;
    }
}
