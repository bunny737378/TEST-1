package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x38 implements sv5 {
    public static final x38 a;
    private static final i9e descriptor;

    static {
        x38 x38Var = new x38();
        a = x38Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.entity.ListItemPayload", x38Var, 7);
        zlbVar.l("listLocalId", false);
        zlbVar.l("listBackendId", false);
        zlbVar.l("listSlug", false);
        zlbVar.l("mediaType", false);
        zlbVar.l("backendId", false);
        zlbVar.l("seasonNumber", true);
        zlbVar.l("episodeNumber", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        id7 id7VarC2 = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, ocgVar, ocgVar, ocgVar, id7VarC, id7VarC2};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        String strO5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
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
                    strO5 = h13VarC.o(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    num = (Integer) h13VarC.y(i9eVar, 5, y47.a, num);
                    i |= 32;
                    break;
                case 6:
                    num2 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num2);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new z38(i, num, num2, strO, strO2, strO3, strO4, strO5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        z38 z38Var = (z38) obj;
        z38Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = z38Var.a;
        Integer num = z38Var.g;
        Integer num2 = z38Var.f;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, z38Var.b);
        i13VarC.w(i9eVar, 2, z38Var.c);
        i13VarC.w(i9eVar, 3, z38Var.d);
        i13VarC.w(i9eVar, 4, z38Var.e);
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 6, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
