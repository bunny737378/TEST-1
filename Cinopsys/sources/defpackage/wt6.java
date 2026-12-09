package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wt6 implements sv5 {
    public static final wt6 a;
    private static final i9e descriptor;

    static {
        wt6 wt6Var = new wt6();
        a = wt6Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.ImageDetailKey", wt6Var, 7);
        zlbVar.l("tmdbId", false);
        zlbVar.l("mediaType", false);
        zlbVar.l("imageType", false);
        zlbVar.l("startIndex", true);
        zlbVar.l("entityBackendId", true);
        zlbVar.l("imageUrl", true);
        zlbVar.l("seedUrl", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = yt6.h;
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, zj7VarArr[1].getValue(), zj7VarArr[2].getValue(), y47Var, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = yt6.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        wh9 wh9Var = null;
        dw6 dw6Var = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    wh9Var = (wh9) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), wh9Var);
                    i |= 2;
                    break;
                case 2:
                    dw6Var = (dw6) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), dw6Var);
                    i |= 4;
                    break;
                case 3:
                    iT2 = h13VarC.t(i9eVar, 3);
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
                    str3 = (String) h13VarC.y(i9eVar, 6, ocg.a, str3);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new yt6(i, iT, wh9Var, dw6Var, iT2, str, str2, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yt6 yt6Var = (yt6) obj;
        yt6Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = yt6.h;
        int i = yt6Var.a;
        String str = yt6Var.g;
        String str2 = yt6Var.f;
        String str3 = yt6Var.e;
        int i2 = yt6Var.d;
        i13VarC.v(0, i, i9eVar);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), yt6Var.b);
        i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), yt6Var.c);
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(3, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
