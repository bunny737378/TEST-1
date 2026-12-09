package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ l76 u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ vm1(l76 l76Var, boolean z, et5 et5Var) {
        this.q = (byte) 0;
        this.u = l76Var;
        this.t = z;
        this.v = et5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        l76 l76Var = this.u;
        boolean z = this.t;
        switch (b) {
            case 0:
                l76Var.a(z ? 22 : 21);
                et5Var.b();
                break;
            case 1:
                if (!z) {
                    l76Var.a(0);
                    et5Var.b();
                }
                break;
            default:
                if (!z) {
                    l76Var.a(0);
                    et5Var.b();
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ vm1(boolean z, l76 l76Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = z;
        this.u = l76Var;
        this.v = et5Var;
    }
}
