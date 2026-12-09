package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m6d implements jgc {
    public final /* synthetic */ byte q;
    public final n37 t;
    public final ne4 u;
    public final ne4 v;

    public /* synthetic */ m6d(n37 n37Var, ne4 ne4Var, ne4 ne4Var2, byte b) {
        this.q = b;
        this.t = n37Var;
        this.u = ne4Var;
        this.v = ne4Var2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ne4 ne4Var = this.v;
        ne4 ne4Var2 = this.u;
        n37 n37Var = this.t;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) n37Var.q;
                id idVar = (id) ne4Var2.getValue();
                gw0 gw0Var = (gw0) ne4Var.getValue();
                wv0Var.getClass();
                idVar.getClass();
                gw0Var.getClass();
                return new n6d(wv0Var, idVar, gw0Var);
            default:
                wv0 wv0Var2 = (wv0) n37Var.q;
                jcc jccVar = (jcc) ne4Var2.getValue();
                gw0 gw0Var2 = (gw0) ne4Var.getValue();
                wv0Var2.getClass();
                jccVar.getClass();
                gw0Var2.getClass();
                return new b8d(wv0Var2, jccVar, gw0Var2);
        }
    }
}
