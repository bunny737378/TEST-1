package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class aga implements jgc {
    public final /* synthetic */ byte q;
    public final n37 t;
    public final ne4 u;
    public final ne4 v;
    public final ne4 w;

    public /* synthetic */ aga(n37 n37Var, ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, byte b) {
        this.q = b;
        this.t = n37Var;
        this.u = ne4Var;
        this.v = ne4Var2;
        this.w = ne4Var3;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ne4 ne4Var = this.w;
        ne4 ne4Var2 = this.v;
        ne4 ne4Var3 = this.u;
        n37 n37Var = this.t;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) n37Var.q;
                kfa kfaVar = (kfa) ne4Var3.getValue();
                ew0 ew0Var = (ew0) ne4Var2.getValue();
                l0f l0fVar = (l0f) ne4Var.getValue();
                wv0Var.getClass();
                kfaVar.getClass();
                ew0Var.getClass();
                l0fVar.getClass();
                return new ega(wv0Var, kfaVar, ew0Var, l0fVar);
            default:
                wv0 wv0Var2 = (wv0) n37Var.q;
                jwb jwbVar = (jwb) ne4Var3.getValue();
                ew0 ew0Var2 = (ew0) ne4Var2.getValue();
                gw0 gw0Var = (gw0) ne4Var.getValue();
                wv0Var2.getClass();
                jwbVar.getClass();
                ew0Var2.getClass();
                gw0Var.getClass();
                return new i7d(wv0Var2, jwbVar, ew0Var2, gw0Var);
        }
    }
}
