package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class az4 implements igc {
    public final /* synthetic */ byte q;
    public final w25 t;

    public /* synthetic */ az4(w25 w25Var, byte b) {
        this.q = b;
        this.t = w25Var;
    }

    @Override // defpackage.kgc
    public final Object get() {
        byte b = this.q;
        w25 w25Var = this.t;
        switch (b) {
            case 0:
                return new zy4((hgc) w25Var.q);
            default:
                nd5 nd5Var = (nd5) w25Var.q;
                nd5Var.getClass();
                nae naeVar = nae.a;
                return nae.a(nd5Var);
        }
    }
}
