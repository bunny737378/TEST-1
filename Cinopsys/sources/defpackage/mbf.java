package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mbf implements sv5 {
    public static final mbf a;
    private static final i9e descriptor;

    static {
        mbf mbfVar = new mbf();
        a = mbfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklListIds", mbfVar, 10);
        zlbVar.l("simkl", true);
        zlbVar.l("slug", true);
        zlbVar.l("imdb", true);
        zlbVar.l("tmdb", true);
        zlbVar.l("tvdb", true);
        zlbVar.l("mal", true);
        zlbVar.l("anidb", true);
        zlbVar.l("anilist", true);
        zlbVar.l("kitsu", true);
        zlbVar.l("crunchyroll", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        yf5 yf5Var = yf5.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, rn3.C(yf5Var), rn3.C(yf5Var), rn3.C(yf5Var), rn3.C(yf5Var), rn3.C(yf5Var), rn3.C(yf5Var), rn3.C(yf5Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str = null;
        boolean z = true;
        String str2 = null;
        int i = 0;
        Long l = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                    i |= 1;
                    break;
                case 1:
                    str3 = (String) h13VarC.y(i9eVar, 1, ocg.a, str3);
                    i |= 2;
                    break;
                case 2:
                    str4 = (String) h13VarC.y(i9eVar, 2, ocg.a, str4);
                    i |= 4;
                    break;
                case 3:
                    str5 = (String) h13VarC.y(i9eVar, 3, yf5.a, str5);
                    i |= 8;
                    break;
                case 4:
                    str6 = (String) h13VarC.y(i9eVar, 4, yf5.a, str6);
                    i |= 16;
                    break;
                case 5:
                    str7 = (String) h13VarC.y(i9eVar, 5, yf5.a, str7);
                    i |= 32;
                    break;
                case 6:
                    str8 = (String) h13VarC.y(i9eVar, 6, yf5.a, str8);
                    i |= 64;
                    break;
                case 7:
                    str9 = (String) h13VarC.y(i9eVar, 7, yf5.a, str9);
                    i |= 128;
                    break;
                case 8:
                    str2 = (String) h13VarC.y(i9eVar, 8, yf5.a, str2);
                    i |= 256;
                    break;
                case 9:
                    str = (String) h13VarC.y(i9eVar, 9, yf5.a, str);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new obf(i, l, str3, str4, str5, str6, str7, str8, str9, str2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        obf obfVar = (obf) obj;
        obfVar.getClass();
        String str = obfVar.j;
        String str2 = obfVar.i;
        String str3 = obfVar.h;
        String str4 = obfVar.g;
        String str5 = obfVar.f;
        String str6 = obfVar.e;
        String str7 = obfVar.d;
        String str8 = obfVar.c;
        String str9 = obfVar.b;
        Long l = obfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, yf5.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 4, yf5.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 5, yf5.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 6, yf5.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 7, yf5.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 8, yf5.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 9, yf5.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
