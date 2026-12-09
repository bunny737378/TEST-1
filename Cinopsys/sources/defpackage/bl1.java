package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bl1 implements sv5 {
    public static final bl1 a;
    private static final i9e descriptor;

    static {
        bl1 bl1Var = new bl1();
        a = bl1Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.Border", bl1Var, 2);
        zlbVar.l("color", false);
        zlbVar.l("width", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{zm2.a, te4.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        double dB = 0.0d;
        boolean z = true;
        int i = 0;
        bn2 bn2Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                bn2Var = (bn2) h13VarC.s(i9eVar, 0, zm2.a, bn2Var);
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
        return new dl1(i, bn2Var, dB);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dl1 dl1Var = (dl1) obj;
        dl1Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, zm2.a, dl1Var.a);
        i13VarC.q(i9eVar, 1, dl1Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
