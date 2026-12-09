package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kt9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rp1 t;

    public /* synthetic */ kt9(rp1 rp1Var, byte b) {
        this.q = b;
        this.t = rp1Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        rp1 rp1Var = this.t;
        switch (b) {
            case 0:
                return (lt9) j42.a(rp1Var.q());
            default:
                return (ksh) j42.a(rp1Var.q());
        }
    }
}
