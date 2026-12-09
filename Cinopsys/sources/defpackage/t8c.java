package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t8c implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ w48 t;
    public final /* synthetic */ kld u;

    public /* synthetic */ t8c(w48 w48Var, kld kldVar, byte b) {
        this.q = b;
        this.t = w48Var;
        this.u = kldVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        kld kldVar = this.u;
        w48 w48Var = this.t;
        switch (b) {
            case 0:
                w48Var.f.setValue(kldVar);
                break;
            default:
                w48Var.f.setValue(kldVar);
                break;
        }
        return woiVar;
    }
}
