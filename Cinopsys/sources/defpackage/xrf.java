package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xrf implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yrf t;

    public /* synthetic */ xrf(yrf yrfVar, byte b) {
        this.q = b;
        this.t = yrfVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        yrf yrfVar = this.t;
        switch (b) {
            case 0:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    q8k.i(se8Var, new StringBuilder("[Purchases] - "), "[Test store] Purchase failure simulated successfully in Test Store.");
                }
                p26 p26VarK = yrfVar.k();
                if (p26VarK != null) {
                    p26VarK.t(new ujc(wjc.TestStoreSimulatedPurchaseError, "Simulated error successfully."));
                }
                break;
            default:
                p26 p26VarK2 = yrfVar.k();
                if (p26VarK2 != null) {
                    p26VarK2.t(new ujc(wjc.PurchaseCancelledError, "Purchase cancelled by user"));
                }
                break;
        }
        return woiVar;
    }
}
