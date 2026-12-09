package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class le5 implements kgc {
    public final /* synthetic */ byte q;
    public final gy0 t;

    public /* synthetic */ le5(gy0 gy0Var, byte b) {
        this.q = b;
        this.t = gy0Var;
    }

    @Override // defpackage.kgc
    public final Object get() {
        byte b = this.q;
        gy0 gy0Var = this.t;
        switch (b) {
            case 0:
                nd5 nd5Var = (nd5) gy0Var.t;
                s06.r(nd5Var);
                return nd5Var;
            default:
                hgc hgcVar = (hgc) gy0Var.w;
                s06.r(hgcVar);
                return hgcVar;
        }
    }
}
