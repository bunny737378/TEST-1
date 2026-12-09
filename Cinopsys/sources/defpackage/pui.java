package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pui implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ pui(et5 et5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                e4aVar.setValue(Boolean.FALSE);
                et5Var.b();
                break;
            default:
                if (!((Boolean) e4aVar.getValue()).booleanValue()) {
                    et5Var.b();
                }
                break;
        }
        return woiVar;
    }
}
