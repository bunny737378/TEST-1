package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sj1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hc3 t;
    public final /* synthetic */ qx3 u;

    public /* synthetic */ sj1(hc3 hc3Var, qx3 qx3Var, byte b) {
        this.q = b;
        this.t = hc3Var;
        this.u = qx3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        qx3 qx3Var = this.u;
        hc3 hc3Var = this.t;
        switch (b) {
            case 0:
                i53.A(hc3Var, null, null, new tj1(qx3Var, ((Boolean) obj).booleanValue(), (ja3) null, (byte) 0), 3);
                break;
            default:
                z9h z9hVar = (z9h) obj;
                z9hVar.getClass();
                i53.A(hc3Var, null, null, new x34(qx3Var, z9hVar, null, (byte) 0), 3);
                break;
        }
        return woiVar;
    }
}
