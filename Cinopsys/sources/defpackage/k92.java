package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k92 implements sv5 {
    public static final k92 a;
    private static final i9e descriptor;

    static {
        k92 k92Var = new k92();
        a = k92Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.checkpoints.CheckpointRule", k92Var, 3);
        zlbVar.l("id", true);
        zlbVar.l("audience_id", false);
        zlbVar.l("workflow_id", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), ocgVar, ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String strO = null;
        String strO2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                strO = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                strO2 = h13VarC.o(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new m92(i, str, strO, strO2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        m92 m92Var = (m92) obj;
        m92Var.getClass();
        String str = m92Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        i13VarC.w(i9eVar, 1, m92Var.b);
        i13VarC.w(i9eVar, 2, m92Var.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
