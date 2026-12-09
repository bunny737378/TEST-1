package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qmi implements sv5 {
    public static final qmi a;
    private static final i9e descriptor;

    static {
        qmi qmiVar = new qmi();
        a = qmiVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.UiConfig.VariableConfig", qmiVar, 2);
        zlbVar.l("variable_compatibility_map", false);
        zlbVar.l("function_compatibility_map", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = smi.c;
        return new id7[]{zj7VarArr[0].getValue(), zj7VarArr[1].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = smi.c;
        boolean z = true;
        int i = 0;
        Map map = null;
        Map map2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                map = (Map) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), map);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                map2 = (Map) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), map2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new smi(i, map, map2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        smi smiVar = (smi) obj;
        smiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = smi.c;
        i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), smiVar.a);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), smiVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
