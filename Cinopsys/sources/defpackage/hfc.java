package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hfc implements sv5 {
    public static final hfc a;
    private static final i9e descriptor;

    static {
        hfc hfcVar = new hfc();
        a = hfcVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.PromoOfferConfig", hfcVar, 1);
        zlbVar.l("offer_id", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                strO = h13VarC.o(i9eVar, 0);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new jfc(i, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        jfc jfcVar = (jfc) obj;
        jfcVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, jfcVar.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
