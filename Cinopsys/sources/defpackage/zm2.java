package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zm2 implements sv5 {
    public static final zm2 a;
    private static final i9e descriptor;

    static {
        zm2 zm2Var = new zm2();
        a = zm2Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.ColorScheme", zm2Var, 2);
        zlbVar.l("light", false);
        zlbVar.l("dark", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = bn2.c;
        return new id7[]{zj7VarArr[0].getValue(), rn3.C((id7) zj7VarArr[1].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = bn2.c;
        boolean z = true;
        int i = 0;
        um2 um2Var = null;
        um2 um2Var2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                um2Var = (um2) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), um2Var);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                um2Var2 = (um2) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), um2Var2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new bn2(i, um2Var, um2Var2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bn2 bn2Var = (bn2) obj;
        bn2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        bn2.b(bn2Var, i13VarC, i9eVar);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
