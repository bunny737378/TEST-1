package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jr1 implements sv5 {
    public static final jr1 a;
    private static final i9e descriptor;

    static {
        jr1 jr1Var = new jr1();
        a = jr1Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Url", jr1Var, 2);
        zlbVar.l("urlLid", false);
        zlbVar.l("method", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{be8.a, usi.e};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        or1 or1Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                de8 de8Var = (de8) h13VarC.s(i9eVar, 0, be8.a, str != null ? new de8(str) : null);
                str = de8Var != null ? de8Var.a : null;
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                or1Var = (or1) h13VarC.s(i9eVar, 1, usi.e, or1Var);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new lr1(i, str, or1Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lr1 lr1Var = (lr1) obj;
        lr1Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, be8.a, new de8(lr1Var.a));
        i13VarC.o(i9eVar, 1, usi.e, lr1Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
