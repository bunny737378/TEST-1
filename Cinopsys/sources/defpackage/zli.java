package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zli implements sv5 {
    public static final zli a;
    private static final i9e descriptor;

    static {
        zli zliVar = new zli();
        a = zliVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.UiConfig.AppConfig", zliVar, 2);
        zlbVar.l("colors", false);
        zlbVar.l("fonts", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = mmi.c;
        return new id7[]{zj7VarArr[0].getValue(), zj7VarArr[1].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = mmi.c;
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
        return new mmi(i, map, map2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mmi mmiVar = (mmi) obj;
        mmiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = mmi.c;
        i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), mmiVar.a);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), mmiVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
