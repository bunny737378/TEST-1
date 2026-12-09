package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yli implements sv5 {
    public static final yli a;
    private static final i9e descriptor;

    static {
        yli yliVar = new yli();
        a = yliVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.UiConfig", yliVar, 4);
        zlbVar.l("app", false);
        zlbVar.l("localizations", false);
        zlbVar.l("variable_config", false);
        zlbVar.l("custom_variables", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{zli.a, ee8.a, qmi.a, tmi.e[3].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = tmi.e;
        boolean z = true;
        int i = 0;
        mmi mmiVar = null;
        Map map = null;
        smi smiVar = null;
        Map map2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                mmiVar = (mmi) h13VarC.s(i9eVar, 0, zli.a, mmiVar);
                i |= 1;
            } else if (iK == 1) {
                map = (Map) h13VarC.s(i9eVar, 1, ee8.a, map);
                i |= 2;
            } else if (iK == 2) {
                smiVar = (smi) h13VarC.s(i9eVar, 2, qmi.a, smiVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                map2 = (Map) h13VarC.s(i9eVar, 3, (id7) zj7VarArr[3].getValue(), map2);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new tmi(i, mmiVar, map, smiVar, map2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tmi tmiVar = (tmi) obj;
        tmiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = tmi.e;
        zli zliVar = zli.a;
        mmi mmiVar = tmiVar.a;
        Map map = tmiVar.d;
        i13VarC.o(i9eVar, 0, zliVar, mmiVar);
        i13VarC.o(i9eVar, 1, ee8.a, tmiVar.b);
        i13VarC.o(i9eVar, 2, qmi.a, tmiVar.c);
        if (i13VarC.f(i9eVar) || !e77.i(map, np4.q)) {
            i13VarC.o(i9eVar, 3, (id7) zj7VarArr[3].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
