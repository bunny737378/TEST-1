package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l71 implements jgc {
    public final /* synthetic */ byte q;
    public final ne4 t;
    public final ne4 u;

    public /* synthetic */ l71(ne4 ne4Var, ne4 ne4Var2, byte b) {
        this.q = b;
        this.t = ne4Var;
        this.u = ne4Var2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ne4 ne4Var = this.u;
        ne4 ne4Var2 = this.t;
        switch (b) {
            case 0:
                p41 p41Var = (p41) ne4Var2.getValue();
                c46 c46Var = (c46) ne4Var.getValue();
                p41Var.getClass();
                c46Var.getClass();
                return new pe8(p41Var, c46Var);
            default:
                fpc fpcVar = (fpc) ne4Var2.getValue();
                lxc lxcVar = (lxc) ne4Var.getValue();
                fpcVar.getClass();
                lxcVar.getClass();
                return new hpc(fpcVar, lxcVar);
        }
    }
}
