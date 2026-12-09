package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xsb implements sv5 {
    public static final xsb a;
    private static final i9e descriptor;

    static {
        xsb xsbVar = new xsb();
        a = xsbVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.ProductChangeConfig", xsbVar, 2);
        zlbVar.l("upgrade_replacement_mode", true);
        zlbVar.l("downgrade_replacement_mode", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{gsi.e, ve4.e};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        rag ragVar = null;
        rag ragVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                ragVar = (rag) h13VarC.s(i9eVar, 0, gsi.e, ragVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                ragVar2 = (rag) h13VarC.s(i9eVar, 1, ve4.e, ragVar2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new zsb(i, ragVar, ragVar2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zsb zsbVar = (zsb) obj;
        zsbVar.getClass();
        rag ragVar = zsbVar.b;
        rag ragVar2 = zsbVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(ragVar2, rag.w)) {
            i13VarC.o(i9eVar, 0, gsi.e, ragVar2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(ragVar, rag.x)) {
            i13VarC.o(i9eVar, 1, ve4.e, ragVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
