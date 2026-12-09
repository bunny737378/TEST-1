package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cy2 implements sv5 {
    public static final cy2 a;
    private static final i9e descriptor;

    static {
        cy2 cy2Var = new cy2();
        a = cy2Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.WindowAspectRatioRule", cy2Var, 2);
        zlbVar.l("operator", false);
        zlbVar.l("value", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ey2.c[0].getValue(), te4.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ey2.c;
        double dB = 0.0d;
        boolean z = true;
        int i = 0;
        dx2 dx2Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                dx2Var = (dx2) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), dx2Var);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                dB = h13VarC.B(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new ey2(i, dx2Var, dB);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ey2 ey2Var = (ey2) obj;
        ey2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, (id7) ey2.c[0].getValue(), ey2Var.a);
        i13VarC.q(i9eVar, 1, ey2Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
