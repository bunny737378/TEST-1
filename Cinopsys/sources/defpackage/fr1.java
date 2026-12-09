package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fr1 implements sv5 {
    public static final fr1 a;
    private static final i9e descriptor;

    static {
        fr1 fr1Var = new fr1();
        a = fr1Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Terms", fr1Var, 2);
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
        return new hr1(i, str, or1Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        hr1 hr1Var = (hr1) obj;
        hr1Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, be8.a, new de8(hr1Var.a));
        i13VarC.o(i9eVar, 1, usi.e, hr1Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
