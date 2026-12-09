package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zeg implements sv5 {
    public static final zeg a;
    private static final i9e descriptor;

    static {
        zeg zegVar = new zeg();
        a = zegVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.responses.SubscriptionInfoResponse.PriceResponse", zegVar, 2);
        zlbVar.l("amount", false);
        zlbVar.l("currency", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{te4.a, ocg.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        double dB = 0.0d;
        boolean z = true;
        int i = 0;
        String strO = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                dB = h13VarC.B(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                strO = h13VarC.o(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new bfg(i, dB, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bfg bfgVar = (bfg) obj;
        bfgVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.q(i9eVar, 0, bfgVar.a);
        i13VarC.w(i9eVar, 1, bfgVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
