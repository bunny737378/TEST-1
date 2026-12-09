package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xhg implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ eu0 t;

    public /* synthetic */ xhg(eu0 eu0Var, byte b) {
        this.q = b;
        this.t = eu0Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = false;
        eu0 eu0Var = this.t;
        switch (b) {
            case 0:
                eu0Var.e(false);
                return Boolean.TRUE;
            default:
                yz yzVar = eu0Var.b;
                if (!yzVar.e() && ((Number) yzVar.d()).floatValue() == 1.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
