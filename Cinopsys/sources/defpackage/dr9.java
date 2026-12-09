package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dr9 implements sv5 {
    public static final dr9 a;
    private static final i9e descriptor;

    static {
        dr9 dr9Var = new dr9();
        a = dr9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.moderation.ModerationReportBody", dr9Var, 8);
        zlbVar.l("kind", false);
        zlbVar.l("service", false);
        zlbVar.l("platform", false);
        zlbVar.l("appVersion", false);
        zlbVar.l("osVersion", true);
        zlbVar.l("region", true);
        zlbVar.l("commentBy", true);
        zlbVar.l("comment", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, ocgVar, ocgVar, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ar9.a), rn3.C(gr9.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        String str = null;
        String str2 = null;
        cr9 cr9Var = null;
        ir9 ir9Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strO3 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strO4 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) h13VarC.y(i9eVar, 4, ocg.a, str);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) h13VarC.y(i9eVar, 5, ocg.a, str2);
                    i |= 32;
                    break;
                case 6:
                    cr9Var = (cr9) h13VarC.y(i9eVar, 6, ar9.a, cr9Var);
                    i |= 64;
                    break;
                case 7:
                    ir9Var = (ir9) h13VarC.y(i9eVar, 7, gr9.a, ir9Var);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new fr9(i, strO, strO2, strO3, strO4, str, str2, cr9Var, ir9Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fr9 fr9Var = (fr9) obj;
        fr9Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = fr9Var.a;
        ir9 ir9Var = fr9Var.h;
        cr9 cr9Var = fr9Var.g;
        String str2 = fr9Var.f;
        String str3 = fr9Var.e;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, fr9Var.b);
        i13VarC.w(i9eVar, 2, fr9Var.c);
        i13VarC.w(i9eVar, 3, fr9Var.d);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || cr9Var != null) {
            i13VarC.z(i9eVar, 6, ar9.a, cr9Var);
        }
        if (i13VarC.f(i9eVar) || ir9Var != null) {
            i13VarC.z(i9eVar, 7, gr9.a, ir9Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
