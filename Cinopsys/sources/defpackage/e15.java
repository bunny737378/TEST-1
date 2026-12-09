package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e15 implements sv5 {
    public static final e15 a;
    private static final i9e descriptor;

    static {
        e15 e15Var = new e15();
        a = e15Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.ExitOffers", e15Var, 1);
        zlbVar.l("dismiss", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(z05.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        b15 b15Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                b15Var = (b15) h13VarC.y(i9eVar, 0, z05.a, b15Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new g15(i, b15Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        g15 g15Var = (g15) obj;
        g15Var.getClass();
        b15 b15Var = g15Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || b15Var != null) {
            i13VarC.z(i9eVar, 0, z05.a, b15Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
