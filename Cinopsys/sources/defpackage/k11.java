package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k11 implements sv5 {
    public static final k11 a;
    private static final i9e descriptor;

    static {
        k11 k11Var = new k11();
        a = k11Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.Background.Image", k11Var, 3);
        zlbVar.l("value", false);
        zlbVar.l("fit_mode", true);
        zlbVar.l("color_overlay", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{l6h.a, kf5.e, rn3.C(zm2.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        n6h n6hVar = null;
        jf5 jf5Var = null;
        bn2 bn2Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                n6hVar = (n6h) h13VarC.s(i9eVar, 0, l6h.a, n6hVar);
                i |= 1;
            } else if (iK == 1) {
                jf5Var = (jf5) h13VarC.s(i9eVar, 1, kf5.e, jf5Var);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                bn2Var = (bn2) h13VarC.y(i9eVar, 2, zm2.a, bn2Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new m11(i, n6hVar, jf5Var, bn2Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        m11 m11Var = (m11) obj;
        m11Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        l6h l6hVar = l6h.a;
        n6h n6hVar = m11Var.a;
        bn2 bn2Var = m11Var.c;
        jf5 jf5Var = m11Var.b;
        i13VarC.o(i9eVar, 0, l6hVar, n6hVar);
        if (i13VarC.f(i9eVar) || jf5Var != jf5.FILL) {
            i13VarC.o(i9eVar, 1, kf5.e, jf5Var);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 2, zm2.a, bn2Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
