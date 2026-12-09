package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y89 implements sv5 {
    public static final y89 a;
    private static final i9e descriptor;

    static {
        y89 y89Var = new y89();
        a = y89Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWatchlistItem", y89Var, 7);
        zlbVar.l("watchlist_at", true);
        zlbVar.l("mediatype", true);
        zlbVar.l("title", true);
        zlbVar.l("release_year", true);
        zlbVar.l("runtime", true);
        zlbVar.l("status", true);
        zlbVar.l("ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(xs8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        zs8 zs8Var = null;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) h13VarC.y(i9eVar, 3, y47.a, num);
                    i |= 8;
                    break;
                case 4:
                    num2 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num2);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) h13VarC.y(i9eVar, 5, ocg.a, str4);
                    i |= 32;
                    break;
                case 6:
                    zs8Var = (zs8) h13VarC.y(i9eVar, 6, xs8.a, zs8Var);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new a99(i, zs8Var, num, num2, str, str2, str3, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        a99 a99Var = (a99) obj;
        a99Var.getClass();
        zs8 zs8Var = a99Var.g;
        String str = a99Var.f;
        Integer num = a99Var.e;
        Integer num2 = a99Var.d;
        String str2 = a99Var.c;
        String str3 = a99Var.b;
        String str4 = a99Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || zs8Var != null) {
            i13VarC.z(i9eVar, 6, xs8.a, zs8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
