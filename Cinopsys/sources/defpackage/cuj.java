package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cuj implements sv5 {
    public static final cuj a;
    private static final i9e descriptor;

    static {
        cuj cujVar = new cuj();
        a = cujVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrPlanFeature", cujVar, 4);
        zlbVar.l("key", true);
        zlbVar.l("type", true);
        zlbVar.l("used", true);
        zlbVar.l("limit", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                i |= 2;
            } else if (iK == 2) {
                num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                num2 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num2);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new euj(i, num, num2, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        euj eujVar = (euj) obj;
        eujVar.getClass();
        Integer num = eujVar.d;
        Integer num2 = eujVar.c;
        String str = eujVar.b;
        String str2 = eujVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 3, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
