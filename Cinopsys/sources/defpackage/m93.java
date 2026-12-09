package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m93 implements jgc {
    public final /* synthetic */ byte q;
    public final n37 t;
    public final ne4 u;

    public /* synthetic */ m93(n37 n37Var, ne4 ne4Var, byte b) {
        this.q = b;
        this.t = n37Var;
        this.u = ne4Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ne4 ne4Var = this.u;
        n37 n37Var = this.t;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) n37Var.q;
                i83 i83Var = (i83) ne4Var.getValue();
                wv0Var.getClass();
                i83Var.getClass();
                return new p93(wv0Var, i83Var);
            default:
                wv0 wv0Var2 = (wv0) n37Var.q;
                nuc nucVar = (nuc) ne4Var.getValue();
                wv0Var2.getClass();
                nucVar.getClass();
                return new e8d(wv0Var2, nucVar);
        }
    }
}
