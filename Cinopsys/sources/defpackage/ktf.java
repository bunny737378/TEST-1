package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ktf implements sv5 {
    public static final ktf a;
    private static final i9e descriptor;

    static {
        ktf ktfVar = new ktf();
        a = ktfVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.SizeConstraint.Fit", ktfVar, 1);
        zlbVar.l("default", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(hli.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        dli dliVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                dliVar = (dli) h13VarC.y(i9eVar, 0, hli.a, dliVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new mtf(i, dliVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mtf mtfVar = (mtf) obj;
        mtfVar.getClass();
        dli dliVar = mtfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || dliVar != null) {
            i13VarC.z(i9eVar, 0, hli.a, dliVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
