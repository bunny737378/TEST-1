package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rx2 implements sv5 {
    public static final rx2 a;
    private static final i9e descriptor;

    static {
        rx2 rx2Var = new rx2();
        a = rx2Var;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.ComponentOverride.Condition.SelectedPackage", rx2Var, 2);
        zlbVar.l("operator", false);
        zlbVar.l("packages", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = tx2.c;
        return new id7[]{zj7VarArr[0].getValue(), zj7VarArr[1].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = tx2.c;
        boolean z = true;
        int i = 0;
        ax2 ax2Var = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                ax2Var = (ax2) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), ax2Var);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new tx2(i, ax2Var, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tx2 tx2Var = (tx2) obj;
        tx2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = tx2.c;
        i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), tx2Var.a);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), tx2Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
