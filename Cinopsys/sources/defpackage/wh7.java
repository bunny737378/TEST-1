package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wh7 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ci7 t;

    public /* synthetic */ wh7(ci7 ci7Var, byte b) {
        this.q = b;
        this.t = ci7Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ci7 ci7Var = this.t;
        switch (b) {
            case 0:
                gi7 gi7Var = ci7Var.Z;
                gi7Var.p.S = true;
                ug8 ug8Var = gi7Var.q;
                if (ug8Var != null) {
                    ug8Var.M = true;
                }
                return woi.a;
            default:
                ci7 ci7VarV = ci7Var.v();
                ci7VarV.getClass();
                return (b27) ci7VarV.Y.d;
        }
    }
}
