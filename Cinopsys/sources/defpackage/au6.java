package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class au6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hc3 t;
    public final /* synthetic */ do7 u;

    public /* synthetic */ au6(hc3 hc3Var, do7 do7Var, byte b) {
        this.q = b;
        this.t = hc3Var;
        this.u = do7Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        do7 do7Var = this.u;
        hc3 hc3Var = this.t;
        int iIntValue = ((Integer) obj).intValue();
        switch (b) {
            case 0:
                i53.A(hc3Var, null, null, new ns3(do7Var, iIntValue, null, (byte) 1), 3);
                break;
            default:
                i53.A(hc3Var, null, null, new ns3(do7Var, iIntValue, null, (byte) 2), 3);
                break;
        }
        return woiVar;
    }
}
