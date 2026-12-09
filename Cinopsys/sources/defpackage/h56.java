package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h56 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ j56 t;

    public /* synthetic */ h56(j56 j56Var, byte b) {
        this.q = b;
        this.t = j56Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        j56 j56Var = this.t;
        ph4 ph4Var = (ph4) obj;
        switch (b) {
            case 0:
                ew ewVar = j56Var.l;
                if (j56Var.n && j56Var.A && ewVar != null) {
                    ai2 ai2VarE0 = ph4Var.E0();
                    long jO = ai2VarE0.O();
                    ai2VarE0.H().j();
                    try {
                        ((p26) ai2VarE0.t).g(ewVar, 1);
                        j56Var.d(ph4Var);
                    } finally {
                        lra.v(ai2VarE0, jO);
                    }
                } else {
                    j56Var.d(ph4Var);
                }
                return woiVar;
            default:
                ph4Var.getClass();
                qt.t(ph4Var, j56Var);
                return woiVar;
        }
    }
}
