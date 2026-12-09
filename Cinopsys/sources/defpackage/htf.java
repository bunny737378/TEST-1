package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class htf implements sv5 {
    public static final htf a;
    private static final i9e descriptor;

    static {
        htf htfVar = new htf();
        a = htfVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.SizeConstraint.Fill", htfVar, 2);
        zlbVar.l("min", true);
        zlbVar.l("max", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        hli hliVar = hli.a;
        return new id7[]{rn3.C(hliVar), rn3.C(hliVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        dli dliVar = null;
        dli dliVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                dliVar = (dli) h13VarC.y(i9eVar, 0, hli.a, dliVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                dliVar2 = (dli) h13VarC.y(i9eVar, 1, hli.a, dliVar2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new jtf(i, dliVar, dliVar2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        jtf jtfVar = (jtf) obj;
        jtfVar.getClass();
        dli dliVar = jtfVar.b;
        dli dliVar2 = jtfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || dliVar2 != null) {
            i13VarC.z(i9eVar, 0, hli.a, dliVar2);
        }
        if (i13VarC.f(i9eVar) || dliVar != null) {
            i13VarC.z(i9eVar, 1, hli.a, dliVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
