package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lm2 implements sv5 {
    public static final lm2 a;
    private static final i9e descriptor;

    static {
        lm2 lm2Var = new lm2();
        a = lm2Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.ColorInfo.Gradient.Point", lm2Var, 2);
        zlbVar.l("color", false);
        zlbVar.l("percent", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{oed.a, mg5.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        float fJ = 0.0f;
        boolean z = true;
        int i = 0;
        int iIntValue = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iIntValue = ((Number) h13VarC.s(i9eVar, 0, oed.a, Integer.valueOf(iIntValue))).intValue();
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                fJ = h13VarC.j(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new nm2(fJ, i, iIntValue);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nm2 nm2Var = (nm2) obj;
        nm2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, oed.a, Integer.valueOf(nm2Var.a));
        i13VarC.E(i9eVar, 1, nm2Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
