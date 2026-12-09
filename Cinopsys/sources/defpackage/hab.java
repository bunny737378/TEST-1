package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hab implements sv5 {
    public static final hab a;
    private static final i9e descriptor;

    static {
        hab habVar = new hab();
        a = habVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.events.PaywallStoredEvent", habVar, 2);
        zlbVar.l("event", false);
        zlbVar.l("userID", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{r9b.a, ocg.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        y9b y9bVar = null;
        String strO = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                y9bVar = (y9b) h13VarC.s(i9eVar, 0, r9b.a, y9bVar);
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
        return new jab(i, y9bVar, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        jab jabVar = (jab) obj;
        jabVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, r9b.a, jabVar.a);
        i13VarC.w(i9eVar, 1, jabVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
