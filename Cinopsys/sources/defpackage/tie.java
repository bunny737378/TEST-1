package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tie implements sv5 {
    public static final tie a;
    private static final i9e descriptor;

    static {
        tie tieVar = new tie();
        a = tieVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.Shadow", tieVar, 4);
        zlbVar.l("color", false);
        zlbVar.l("radius", false);
        zlbVar.l("x", false);
        zlbVar.l("y", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        te4 te4Var = te4.a;
        return new id7[]{zm2.a, te4Var, te4Var, te4Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        int i = 0;
        bn2 bn2Var = null;
        double dB = 0.0d;
        double dB2 = 0.0d;
        double dB3 = 0.0d;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                bn2Var = (bn2) h13VarC.s(i9eVar, 0, zm2.a, bn2Var);
                i |= 1;
            } else if (iK == 1) {
                dB = h13VarC.B(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                dB2 = h13VarC.B(i9eVar, 2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                dB3 = h13VarC.B(i9eVar, 3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new vie(i, bn2Var, dB, dB2, dB3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vie vieVar = (vie) obj;
        vieVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, zm2.a, vieVar.a);
        i13VarC.q(i9eVar, 1, vieVar.b);
        i13VarC.q(i9eVar, 2, vieVar.c);
        i13VarC.q(i9eVar, 3, vieVar.d);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
