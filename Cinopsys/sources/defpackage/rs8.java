package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rs8 implements sv5 {
    public static final rs8 a;
    private static final i9e descriptor;

    static {
        rs8 rs8Var = new rs8();
        a = rs8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistFollowingActivityTarget", rs8Var, 13);
        zlbVar.l("tmdb_id", true);
        zlbVar.l("title", true);
        zlbVar.l("year", true);
        zlbVar.l("poster", true);
        zlbVar.l("backdrop", true);
        zlbVar.l("media_type", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("episode_name", true);
        zlbVar.l("episode_tmdb_id", true);
        zlbVar.l("episode_still", true);
        zlbVar.l("imdb_id", true);
        zlbVar.l("slug", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        int i = 0;
        Integer num2 = null;
        String str5 = null;
        Integer num3 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        Integer num4 = null;
        Integer num5 = null;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    str2 = str2;
                    str = str;
                    break;
                case 0:
                    num2 = (Integer) h13VarC.y(i9eVar, 0, y47.a, num2);
                    i |= 1;
                    str2 = str2;
                    str = str;
                    break;
                case 1:
                    str = str;
                    str5 = (String) h13VarC.y(i9eVar, 1, ocg.a, str5);
                    i |= 2;
                    num2 = num2;
                    str = str;
                    break;
                case 2:
                    num3 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num3);
                    i |= 4;
                    num2 = num2;
                    str5 = str5;
                    break;
                case 3:
                    str6 = (String) h13VarC.y(i9eVar, 3, ocg.a, str6);
                    i |= 8;
                    num2 = num2;
                    str5 = str5;
                    break;
                case 4:
                    str7 = (String) h13VarC.y(i9eVar, 4, ocg.a, str7);
                    i |= 16;
                    num2 = num2;
                    str5 = str5;
                    break;
                case 5:
                    str8 = (String) h13VarC.y(i9eVar, 5, ocg.a, str8);
                    i |= 32;
                    num2 = num2;
                    str5 = str5;
                    break;
                case 6:
                    num4 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num4);
                    i |= 64;
                    num2 = num2;
                    str5 = str5;
                    break;
                case 7:
                    num5 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num5);
                    i |= 128;
                    num2 = num2;
                    str5 = str5;
                    break;
                case 8:
                    str4 = (String) h13VarC.y(i9eVar, 8, ocg.a, str4);
                    i |= 256;
                    num2 = num2;
                    str5 = str5;
                    break;
                case 9:
                    num = (Integer) h13VarC.y(i9eVar, 9, y47.a, num);
                    i |= 512;
                    num2 = num2;
                    str5 = str5;
                    break;
                case 10:
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i |= 1024;
                    num2 = num2;
                    str5 = str5;
                    break;
                case 11:
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i |= 2048;
                    num2 = num2;
                    str5 = str5;
                    break;
                case 12:
                    str3 = (String) h13VarC.y(i9eVar, 12, ocg.a, str3);
                    i |= 4096;
                    num2 = num2;
                    str5 = str5;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str9 = str2;
        h13VarC.a(i9eVar);
        return new ts8(i, num2, str5, num3, str6, str7, str8, num4, num5, str4, num, str9, str, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ts8 ts8Var = (ts8) obj;
        ts8Var.getClass();
        String str = ts8Var.m;
        String str2 = ts8Var.l;
        String str3 = ts8Var.k;
        Integer num = ts8Var.j;
        String str4 = ts8Var.i;
        Integer num2 = ts8Var.h;
        Integer num3 = ts8Var.g;
        String str5 = ts8Var.f;
        String str6 = ts8Var.e;
        String str7 = ts8Var.d;
        Integer num4 = ts8Var.c;
        String str8 = ts8Var.b;
        Integer num5 = ts8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 9, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != 0) {
            i13VarC.z(i9eVar, 12, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
