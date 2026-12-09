package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class eh4 extends qf7 implements et5 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ hc3 w;
    public final /* synthetic */ e4a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh4(et5 et5Var, e4a e4aVar, hc3 hc3Var, e4a e4aVar2, byte b) {
        super(0);
        this.t = b;
        this.u = et5Var;
        this.v = e4aVar;
        this.w = hc3Var;
        this.x = e4aVar2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.t;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        hc3 hc3Var = this.w;
        e4a e4aVar = this.v;
        e4a e4aVar2 = this.x;
        switch (b) {
            case 0:
                sg4 sg4Var = (sg4) e4aVar.getValue();
                if (sg4Var != null) {
                    i53.A(hc3Var, null, null, new bh4(sg4Var, null, (byte) 2), 3);
                }
                if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                    et5Var.b();
                }
                e4aVar2.setValue(Boolean.FALSE);
                break;
            default:
                sg4 sg4Var2 = (sg4) e4aVar.getValue();
                if (sg4Var2 != null) {
                    i53.A(hc3Var, null, null, new bh4(sg4Var2, null, (byte) 3), 3);
                }
                if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                    et5Var.b();
                }
                e4aVar2.setValue(Boolean.FALSE);
                break;
        }
        return woiVar;
    }
}
