package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ir4 implements jgc {
    public final /* synthetic */ byte q = 1;
    public final da0 t;
    public final ne4 u;
    public final da0 v;

    public ir4(da0 da0Var, ne4 ne4Var, da0 da0Var2) {
        this.t = da0Var;
        this.u = ne4Var;
        this.v = da0Var2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        da0 da0Var = this.v;
        ne4 ne4Var = this.u;
        da0 da0Var2 = this.t;
        switch (b) {
            case 0:
                lxc lxcVar = (lxc) ne4Var.getValue();
                rud rudVar = (rud) da0Var2.b();
                wu4 wu4Var = (wu4) da0Var.b();
                lxcVar.getClass();
                rudVar.getClass();
                wu4Var.getClass();
                return new w1(lxcVar, rudVar, wu4Var, (byte) 5);
            default:
                w1j w1jVar = (w1j) da0Var2.b();
                l0f l0fVar = (l0f) ne4Var.getValue();
                ac3 ac3Var = (ac3) da0Var.b();
                w1jVar.getClass();
                l0fVar.getClass();
                ac3Var.getClass();
                return new w1(w1jVar, l0fVar, ac3Var, (byte) 23);
        }
    }

    public ir4(ne4 ne4Var, da0 da0Var, da0 da0Var2) {
        this.u = ne4Var;
        this.t = da0Var;
        this.v = da0Var2;
    }
}
