package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qr3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hc3 t;
    public final /* synthetic */ do7 u;

    public /* synthetic */ qr3(hc3 hc3Var, do7 do7Var, byte b) {
        this.q = b;
        this.t = hc3Var;
        this.u = do7Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        do7 do7Var = this.u;
        hc3 hc3Var = this.t;
        switch (b) {
            case 0:
                i53.A(hc3Var, null, null, new os3(do7Var, null, (byte) 0), 3);
                break;
            case 1:
                i53.A(hc3Var, null, null, new os3(do7Var, null, (byte) 1), 3);
                break;
            case 2:
                i53.A(hc3Var, null, null, new os3(do7Var, null, (byte) 3), 3);
                break;
            case 3:
                i53.A(hc3Var, null, null, new os3(do7Var, null, (byte) 5), 3);
                break;
            case 4:
                i53.A(hc3Var, null, null, new os3(do7Var, null, (byte) 9), 3);
                break;
            default:
                i53.A(hc3Var, null, null, new os3(do7Var, null, (byte) 10), 3);
                break;
        }
        return woiVar;
    }
}
