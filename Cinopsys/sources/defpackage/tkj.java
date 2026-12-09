package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tkj implements sv5 {
    public static final tkj a;
    private static final i9e descriptor;

    static {
        tkj tkjVar = new tkj();
        a = tkjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrIds", tkjVar, 7);
        zlbVar.l("tmdb", true);
        zlbVar.l("imdb", true);
        zlbVar.l("tvdb", true);
        zlbVar.l("wikidata", true);
        zlbVar.l("facebook", true);
        zlbVar.l("instagram", true);
        zlbVar.l("twitter", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(y47.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(hg8.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        String str = null;
        Long l = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    l = (Long) h13VarC.y(i9eVar, 2, hg8.a, l);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) h13VarC.y(i9eVar, 5, ocg.a, str4);
                    i |= 32;
                    break;
                case 6:
                    str5 = (String) h13VarC.y(i9eVar, 6, ocg.a, str5);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new vkj(i, num, str, l, str2, str3, str4, str5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vkj vkjVar = (vkj) obj;
        vkjVar.getClass();
        String str = vkjVar.g;
        String str2 = vkjVar.f;
        String str3 = vkjVar.e;
        String str4 = vkjVar.d;
        Long l = vkjVar.c;
        String str5 = vkjVar.b;
        Integer num = vkjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 0, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 2, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str4);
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
