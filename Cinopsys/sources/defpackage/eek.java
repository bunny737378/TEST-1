package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eek implements sv5 {
    public static final eek a;
    private static final i9e descriptor;

    static {
        eek eekVar = new eek();
        a = eekVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.caching.WorkflowMetadata", eekVar, 2);
        zlbVar.l("workflow_id", false);
        zlbVar.l("step_id", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                strO2 = h13VarC.o(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new gek(i, strO, strO2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gek gekVar = (gek) obj;
        gekVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, gekVar.a);
        i13VarC.w(i9eVar, 1, gekVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
