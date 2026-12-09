package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cb0 implements jgc {
    public final /* synthetic */ byte q;
    public final ne4 t;
    public final ne4 u;
    public final ne4 v;
    public final ne4 w;

    public /* synthetic */ cb0(ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, ne4 ne4Var4, byte b) {
        this.q = b;
        this.t = ne4Var;
        this.u = ne4Var2;
        this.v = ne4Var3;
        this.w = ne4Var4;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ne4 ne4Var = this.w;
        ne4 ne4Var2 = this.v;
        ne4 ne4Var3 = this.u;
        ne4 ne4Var4 = this.t;
        switch (b) {
            case 0:
                vr vrVar = (vr) ne4Var4.getValue();
                bjg bjgVar = (bjg) ne4Var3.getValue();
                ya0 ya0Var = (ya0) ne4Var2.getValue();
                hc3 hc3Var = (hc3) ne4Var.getValue();
                vrVar.getClass();
                bjgVar.getClass();
                ya0Var.getClass();
                hc3Var.getClass();
                return new eb0(vrVar, bjgVar, ya0Var, hc3Var);
            default:
                pgc pgcVar = (pgc) ne4Var4.getValue();
                yia yiaVar = (yia) ne4Var3.getValue();
                pd3 pd3Var = (pd3) ne4Var2.getValue();
                jhh jhhVar = (jhh) ne4Var.getValue();
                pgcVar.getClass();
                yiaVar.getClass();
                pd3Var.getClass();
                jhhVar.getClass();
                return new dcg(pgcVar, yiaVar, pd3Var, jhhVar);
        }
    }
}
