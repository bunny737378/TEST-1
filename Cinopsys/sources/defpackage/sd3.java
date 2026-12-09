package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sd3 implements jgc {
    public final /* synthetic */ byte q;
    public final da0 t;
    public final ne4 u;

    public sd3(da0 da0Var, ne4 ne4Var) {
        this.q = (byte) 3;
        this.u = ne4Var;
        this.t = da0Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        da0 da0Var = this.t;
        ne4 ne4Var = this.u;
        switch (b) {
            case 0:
                cme cmeVar = (cme) da0Var.b();
                hg7 hg7Var = (hg7) ne4Var.getValue();
                cmeVar.getClass();
                hg7Var.getClass();
                return new wd3(cmeVar, hg7Var);
            case 1:
                obi obiVar = (obi) da0Var.b();
                nuc nucVar = (nuc) ne4Var.getValue();
                obiVar.getClass();
                nucVar.getClass();
                return new uw4(obiVar, nucVar);
            case 2:
                ui9 ui9Var = (ui9) da0Var.b();
                l0f l0fVar = (l0f) ne4Var.getValue();
                ui9Var.getClass();
                l0fVar.getClass();
                return new fj9(ui9Var, l0fVar);
            default:
                i3g i3gVar = (i3g) ne4Var.getValue();
                qz qzVar = (qz) da0Var.b();
                i3gVar.getClass();
                qzVar.getClass();
                return new u3g(i3gVar, qzVar);
        }
    }

    public /* synthetic */ sd3(da0 da0Var, ne4 ne4Var, byte b) {
        this.q = b;
        this.t = da0Var;
        this.u = ne4Var;
    }
}
