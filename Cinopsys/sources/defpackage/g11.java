package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g11 implements sv5 {
    public static final g11 a;
    private static final i9e descriptor;

    static {
        g11 g11Var = new g11();
        a = g11Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.Background.Color", g11Var, 1);
        zlbVar.l("value", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{zm2.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        bn2 bn2Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                bn2Var = (bn2) h13VarC.s(i9eVar, 0, zm2.a, bn2Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new i11(i, bn2Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        i11 i11Var = (i11) obj;
        i11Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, zm2.a, i11Var.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
