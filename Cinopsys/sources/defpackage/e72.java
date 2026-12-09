package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e72 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ e4a w;

    public /* synthetic */ e72(boolean z, et5 et5Var, et5 et5Var2, e4a e4aVar, byte b) {
        this.q = b;
        this.t = z;
        this.u = et5Var;
        this.v = et5Var2;
        this.w = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.w;
        et5 et5Var = this.v;
        et5 et5Var2 = this.u;
        boolean z = this.t;
        switch (b) {
            case 0:
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    e4aVar.setValue(Boolean.FALSE);
                } else if (!z) {
                    et5Var.b();
                } else {
                    et5Var2.b();
                }
                break;
            default:
                e4aVar.setValue(Boolean.FALSE);
                if (!z) {
                    et5Var.b();
                } else {
                    et5Var2.b();
                }
                break;
        }
        return woiVar;
    }
}
