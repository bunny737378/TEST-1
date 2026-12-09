package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ntf implements sv5 {
    public static final ntf a;
    private static final i9e descriptor;

    static {
        ntf ntfVar = new ntf();
        a = ntfVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.properties.SizeConstraint.Fixed", ntfVar, 1);
        zlbVar.l("value", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{hli.a};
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
                dliVar = (dli) h13VarC.s(i9eVar, 0, hli.a, dliVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new ptf(i, dliVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ptf ptfVar = (ptf) obj;
        ptfVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, hli.a, new dli(ptfVar.a));
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
