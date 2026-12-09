package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zwd implements jgc {
    public final /* synthetic */ byte q;
    public final ne4 t;
    public final ne4 u;
    public final ne4 v;

    public /* synthetic */ zwd(ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, byte b) {
        this.q = b;
        this.t = ne4Var;
        this.u = ne4Var2;
        this.v = ne4Var3;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ne4 ne4Var = this.v;
        ne4 ne4Var2 = this.u;
        ne4 ne4Var3 = this.t;
        switch (b) {
            case 0:
                ew0 ew0Var = (ew0) ne4Var3.getValue();
                gw0 gw0Var = (gw0) ne4Var2.getValue();
                rpf rpfVar = (rpf) ne4Var.getValue();
                ew0Var.getClass();
                gw0Var.getClass();
                rpfVar.getClass();
                return new axd(ew0Var, gw0Var, rpfVar);
            default:
                zsg zsgVar = (zsg) ne4Var3.getValue();
                p57 p57Var = (p57) ne4Var2.getValue();
                l0f l0fVar = (l0f) ne4Var.getValue();
                zsgVar.getClass();
                p57Var.getClass();
                l0fVar.getClass();
                return new fxd(zsgVar, p57Var, l0fVar);
        }
    }
}
