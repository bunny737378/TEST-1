package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nek implements sv5 {
    public static final nek a;
    private static final i9e descriptor;

    static {
        nek nekVar = new nek();
        a = nekVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.workflows.WorkflowTrigger", nekVar, 4);
        zlbVar.l("name", false);
        zlbVar.l("type", false);
        zlbVar.l("action_id", false);
        zlbVar.l("component_id", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ffk.e, ocgVar, ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        efk efkVar = null;
        String strO2 = null;
        String strO3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                efkVar = (efk) h13VarC.s(i9eVar, 1, ffk.e, efkVar);
                i |= 2;
            } else if (iK == 2) {
                strO2 = h13VarC.o(i9eVar, 2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                strO3 = h13VarC.o(i9eVar, 3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new pek(i, strO, efkVar, strO2, strO3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pek pekVar = (pek) obj;
        pekVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, pekVar.a);
        i13VarC.o(i9eVar, 1, ffk.e, pekVar.b);
        i13VarC.w(i9eVar, 2, pekVar.c);
        i13VarC.w(i9eVar, 3, pekVar.d);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
