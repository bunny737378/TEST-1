package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zj3 implements sv5 {
    public static final zj3 a;
    private static final i9e descriptor;

    static {
        zj3 zj3Var = new zj3();
        a = zj3Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.CustomMediaImageBackup", zj3Var, 6);
        zlbVar.l("mediaType", false);
        zlbVar.l("tmdbId", false);
        zlbVar.l("customPosterUrl", true);
        zlbVar.l("customBackdropUrl", true);
        zlbVar.l("updatedAt", false);
        zlbVar.l("entityBackendId", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{bk3.g[0].getValue(), y47.a, rn3.C(ocgVar), rn3.C(ocgVar), hg8.a, ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = bk3.g;
        int i = 0;
        int iT = 0;
        wh9 wh9Var = null;
        String str = null;
        String str2 = null;
        String strO = null;
        long jE = 0;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    wh9Var = (wh9) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), wh9Var);
                    i |= 1;
                    break;
                case 1:
                    iT = h13VarC.t(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                    i |= 8;
                    break;
                case 4:
                    jE = h13VarC.E(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strO = h13VarC.o(i9eVar, 5);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new bk3(i, wh9Var, iT, str, str2, jE, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bk3 bk3Var = (bk3) obj;
        bk3Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        id7 id7Var = (id7) bk3.g[0].getValue();
        wh9 wh9Var = bk3Var.a;
        String str = bk3Var.f;
        String str2 = bk3Var.d;
        String str3 = bk3Var.c;
        i13VarC.o(i9eVar, 0, id7Var, wh9Var);
        i13VarC.v(1, bk3Var.b, i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        i13VarC.j(i9eVar, 4, bk3Var.e);
        if (i13VarC.f(i9eVar) || !e77.i(str, "")) {
            i13VarC.w(i9eVar, 5, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
