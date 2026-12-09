package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vaf implements sv5 {
    public static final vaf a;
    private static final i9e descriptor;

    static {
        vaf vafVar = new vaf();
        a = vafVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklIds", vafVar, 8);
        zlbVar.l("simkl", true);
        zlbVar.m(new l9f(new String[]{"simkl_id"}, (byte) 1));
        zlbVar.l("slug", true);
        zlbVar.l("imdb", true);
        zlbVar.l("tmdb", true);
        zlbVar.l("tvdb", true);
        zlbVar.l("mal", true);
        zlbVar.l("anidb", true);
        zlbVar.l("anilist", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        yf5 yf5Var = yf5.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, rn3.C(yf5Var), rn3.C(yf5Var), rn3.C(yf5Var), rn3.C(yf5Var), rn3.C(yf5Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Long l = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) h13VarC.y(i9eVar, 3, yf5.a, str3);
                    i |= 8;
                    break;
                case 4:
                    str4 = (String) h13VarC.y(i9eVar, 4, yf5.a, str4);
                    i |= 16;
                    break;
                case 5:
                    str5 = (String) h13VarC.y(i9eVar, 5, yf5.a, str5);
                    i |= 32;
                    break;
                case 6:
                    str6 = (String) h13VarC.y(i9eVar, 6, yf5.a, str6);
                    i |= 64;
                    break;
                case 7:
                    str7 = (String) h13VarC.y(i9eVar, 7, yf5.a, str7);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new xaf(i, l, str, str2, str3, str4, str5, str6, str7);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xaf xafVar = (xaf) obj;
        xafVar.getClass();
        String str = xafVar.h;
        String str2 = xafVar.g;
        String str3 = xafVar.f;
        String str4 = xafVar.e;
        String str5 = xafVar.d;
        String str6 = xafVar.c;
        String str7 = xafVar.b;
        Long l = xafVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 3, yf5.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 4, yf5.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 5, yf5.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 6, yf5.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 7, yf5.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
