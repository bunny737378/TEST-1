package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fu8 implements sv5 {
    public static final fu8 a;
    private static final i9e descriptor;

    static {
        fu8 fu8Var = new fu8();
        a = fu8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistJournalRow", fu8Var, 12);
        zlbVar.l("category", true);
        zlbVar.l("item_type", true);
        zlbVar.l("ids", true);
        zlbVar.l("status", true);
        zlbVar.l("action_at", true);
        zlbVar.l("value_at", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("episode_tmdb_id", true);
        zlbVar.l("episode_tvdb_id", true);
        zlbVar.l("rating", true);
        zlbVar.l("rating_precise", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(xs8.a);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(te4.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        boolean z = true;
        Integer num3 = null;
        int i = 0;
        String str = null;
        String str2 = null;
        zs8 zs8Var = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Integer num4 = null;
        Integer num5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    d = d;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    z = z;
                    d = d;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    z = z;
                    str = str;
                    break;
                case 2:
                    zs8Var = (zs8) h13VarC.y(i9eVar, 2, xs8.a, zs8Var);
                    i |= 4;
                    z = z;
                    str = str;
                    break;
                case 3:
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    z = z;
                    str = str;
                    break;
                case 4:
                    str4 = (String) h13VarC.y(i9eVar, 4, ocg.a, str4);
                    i |= 16;
                    z = z;
                    str = str;
                    break;
                case 5:
                    str5 = (String) h13VarC.y(i9eVar, 5, ocg.a, str5);
                    i |= 32;
                    z = z;
                    str = str;
                    break;
                case 6:
                    num4 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num4);
                    i |= 64;
                    z = z;
                    str = str;
                    break;
                case 7:
                    num5 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num5);
                    i |= 128;
                    z = z;
                    str = str;
                    break;
                case 8:
                    num3 = (Integer) h13VarC.y(i9eVar, 8, y47.a, num3);
                    i |= 256;
                    z = z;
                    str = str;
                    break;
                case 9:
                    num2 = (Integer) h13VarC.y(i9eVar, 9, y47.a, num2);
                    i |= 512;
                    z = z;
                    str = str;
                    break;
                case 10:
                    num = (Integer) h13VarC.y(i9eVar, 10, y47.a, num);
                    i |= 1024;
                    z = z;
                    str = str;
                    break;
                case 11:
                    d = (Double) h13VarC.y(i9eVar, 11, te4.a, d);
                    i |= 2048;
                    z = z;
                    str = str;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new hu8(i, str, str2, zs8Var, str3, str4, str5, num4, num5, num3, num2, num, d);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        hu8 hu8Var = (hu8) obj;
        hu8Var.getClass();
        Double d = hu8Var.l;
        Integer num = hu8Var.k;
        Integer num2 = hu8Var.j;
        Integer num3 = hu8Var.i;
        Integer num4 = hu8Var.h;
        Integer num5 = hu8Var.g;
        String str = hu8Var.f;
        String str2 = hu8Var.e;
        String str3 = hu8Var.d;
        zs8 zs8Var = hu8Var.c;
        String str4 = hu8Var.b;
        String str5 = hu8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || zs8Var != null) {
            i13VarC.z(i9eVar, 2, xs8.a, zs8Var);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 8, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 9, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 10, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 11, te4.a, d);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
