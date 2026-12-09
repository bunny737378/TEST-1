package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jme implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hc3 t;
    public final /* synthetic */ cyf u;
    public final /* synthetic */ String v;

    public /* synthetic */ jme(hc3 hc3Var, cyf cyfVar, String str, byte b) {
        this.q = b;
        this.t = hc3Var;
        this.u = cyfVar;
        this.v = str;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.v;
        cyf cyfVar = this.u;
        hc3 hc3Var = this.t;
        switch (b) {
            case 0:
                i53.A(hc3Var, null, null, new g93(cyfVar, str, null, (byte) 8), 3);
                break;
            default:
                i53.A(hc3Var, null, null, new g93(cyfVar, str, null, (byte) 9), 3);
                break;
        }
        return woiVar;
    }
}
