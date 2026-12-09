package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n12 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ ah3 u;

    public /* synthetic */ n12(gt5 gt5Var, ah3 ah3Var, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = ah3Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        ah3 ah3Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(Integer.valueOf(ah3Var.a));
                break;
            default:
                gt5Var.j(new pgb(ah3Var.b, ah3Var.d, null, Integer.valueOf(ah3Var.a)));
                break;
        }
        return woiVar;
    }
}
