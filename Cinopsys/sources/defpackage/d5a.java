package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d5a implements jgc {
    public final /* synthetic */ byte q;
    public final da0 t;
    public final ne4 u;
    public final ne4 v;

    public /* synthetic */ d5a(da0 da0Var, ne4 ne4Var, ne4 ne4Var2, byte b) {
        this.q = b;
        this.t = da0Var;
        this.u = ne4Var;
        this.v = ne4Var2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ne4 ne4Var = this.v;
        ne4 ne4Var2 = this.u;
        da0 da0Var = this.t;
        switch (b) {
            case 0:
                pti ptiVar = (pti) da0Var.b();
                gr2 gr2Var = (gr2) ne4Var2.getValue();
                ixb ixbVar = (ixb) ne4Var.getValue();
                ptiVar.getClass();
                gr2Var.getClass();
                ixbVar.getClass();
                return new f5a(ptiVar, gr2Var, ixbVar);
            default:
                fy6 fy6Var = (fy6) da0Var.b();
                fpc fpcVar = (fpc) ne4Var2.getValue();
                ce5 ce5Var = (ce5) ne4Var.getValue();
                fy6Var.getClass();
                fpcVar.getClass();
                ce5Var.getClass();
                return new bxd(fy6Var, fpcVar, ce5Var);
        }
    }
}
