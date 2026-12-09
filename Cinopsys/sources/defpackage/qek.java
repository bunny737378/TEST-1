package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qek implements sv5 {
    public static final qek a;
    private static final i9e descriptor;

    static {
        qek qekVar = new qek();
        a = qekVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.common.workflows.WorkflowTriggerAction.Branch", qekVar, 2);
        zlbVar.l("routes", false);
        zlbVar.l("fallback_step_id", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{vek.c[0].getValue(), ocg.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = vek.c;
        boolean z = true;
        int i = 0;
        List list = null;
        String strO = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                strO = h13VarC.o(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new vek(i, strO, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vek vekVar = (vek) obj;
        vekVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, (id7) vek.c[0].getValue(), vekVar.a);
        i13VarC.w(i9eVar, 1, vekVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
