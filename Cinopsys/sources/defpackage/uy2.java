package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uy2 implements sv5 {
    public static final uy2 a;
    private static final i9e descriptor;

    static {
        uy2 uy2Var = new uy2();
        a = uy2Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.ComponentsConfig", uy2Var, 1);
        zlbVar.l("base", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{n8b.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        p8b p8bVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                p8bVar = (p8b) h13VarC.s(i9eVar, 0, n8b.a, p8bVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new wy2(i, p8bVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wy2 wy2Var = (wy2) obj;
        wy2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, n8b.a, wy2Var.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
