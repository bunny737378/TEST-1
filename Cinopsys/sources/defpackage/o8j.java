package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o8j implements sv5 {
    public static final o8j a;
    private static final i9e descriptor;

    static {
        o8j o8jVar = new o8j();
        a = o8jVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.networking.WebBillingPrice", o8jVar, 2);
        zlbVar.l("amount_micros", false);
        zlbVar.l("currency", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{hg8.a, ocg.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        boolean z = true;
        int i = 0;
        String strO = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                jE = h13VarC.E(i9eVar, 0);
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
        return new q8j(i, jE, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        q8j q8jVar = (q8j) obj;
        q8jVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.j(i9eVar, 0, q8jVar.a);
        i13VarC.w(i9eVar, 1, q8jVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
