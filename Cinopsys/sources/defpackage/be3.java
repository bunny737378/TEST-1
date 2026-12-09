package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class be3 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ce3 t;
    public final /* synthetic */ qbh u;

    public /* synthetic */ be3(ce3 ce3Var, qbh qbhVar, byte b) {
        this.q = b;
        this.t = ce3Var;
        this.u = qbhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        qbh qbhVar = this.u;
        ce3 ce3Var = this.t;
        switch (b) {
            case 0:
                ee3 ee3VarF = ce3Var.f(qbhVar);
                if (ee3VarF != null) {
                    ce3Var.a.add(ee3VarF);
                }
                break;
            default:
                ee3 ee3VarF2 = ce3Var.f(qbhVar);
                if (ee3VarF2 != null) {
                    ce3Var.a.add(ee3VarF2);
                }
                break;
        }
    }
}
