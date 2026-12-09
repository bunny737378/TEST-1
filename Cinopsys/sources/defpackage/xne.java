package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xne implements sv5 {
    public static final xne a;
    private static final i9e descriptor;

    static {
        xne xneVar = new xne();
        a = xneVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.data.repository.ShareTitleItem", xneVar, 6);
        zlbVar.l("type", false);
        zlbVar.l("backendId", false);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("tmdbId", true);
        zlbVar.l("imdbId", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, ocgVar, rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        String str = null;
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
                    num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                    i |= 4;
                    break;
                case 3:
                    num2 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num2);
                    i |= 8;
                    break;
                case 4:
                    num3 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num3);
                    i |= 16;
                    break;
                case 5:
                    str = (String) h13VarC.y(i9eVar, 5, ocg.a, str);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new zne(i, strO, strO2, num, num2, num3, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zne zneVar = (zne) obj;
        zneVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = zneVar.a;
        String str2 = zneVar.f;
        Integer num = zneVar.e;
        Integer num2 = zneVar.d;
        Integer num3 = zneVar.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, zneVar.b);
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
