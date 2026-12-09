package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a9 implements jgc {
    public final /* synthetic */ byte q;
    public final jgc t;

    public /* synthetic */ a9(jgc jgcVar, byte b) {
        this.q = b;
        this.t = jgcVar;
    }

    public static final a9 a(g81 g81Var) {
        return new a9(g81Var, (byte) 3);
    }

    public static final a9 c(ne4 ne4Var) {
        ne4Var.getClass();
        return new a9(ne4Var, (byte) 0);
    }

    public static final a9 e(ne4 ne4Var) {
        ne4Var.getClass();
        return new a9(ne4Var, (byte) 1);
    }

    public static final a9 f(ne4 ne4Var) {
        ne4Var.getClass();
        return new a9(ne4Var, (byte) 2);
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        jgc jgcVar = this.t;
        switch (b) {
            case 0:
                w7 w7Var = (w7) ((ne4) jgcVar).getValue();
                w7Var.getClass();
                return new ztk(w7Var);
            case 1:
                w7 w7Var2 = (w7) ((ne4) jgcVar).getValue();
                w7Var2.getClass();
                return new j9(w7Var2);
            case 2:
                bq2 bq2Var = (bq2) ((ne4) jgcVar).getValue();
                bq2Var.getClass();
                return new yj1(bq2Var);
            default:
                return new e81((m81) ((g81) jgcVar).b());
        }
    }
}
