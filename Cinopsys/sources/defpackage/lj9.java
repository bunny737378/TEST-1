package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lj9 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mj9 t;
    public final /* synthetic */ qbh u;

    public /* synthetic */ lj9(mj9 mj9Var, qbh qbhVar, byte b) {
        this.q = b;
        this.t = mj9Var;
        this.u = qbhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        qbh qbhVar = this.u;
        mj9 mj9Var = this.t;
        switch (b) {
            case 0:
                rv rvVarF = mj9Var.f(qbhVar);
                if (rvVarF != null) {
                    mj9Var.b.add(rvVarF);
                }
                break;
            default:
                rv rvVarF2 = mj9Var.f(qbhVar);
                if (rvVarF2 != null) {
                    mj9Var.b.add(rvVarF2);
                }
                break;
        }
    }
}
