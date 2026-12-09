package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qnh implements sv5 {
    public static final qnh a;
    private static final i9e descriptor;

    static {
        qnh qnhVar = new qnh();
        a = qnhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbVideo", qnhVar, 10);
        zlbVar.l("id", false);
        zlbVar.l("name", true);
        zlbVar.l("key", false);
        zlbVar.l("site", true);
        zlbVar.l("type", true);
        zlbVar.l("official", true);
        zlbVar.l("size", true);
        zlbVar.l("iso_639_1", true);
        zlbVar.l("iso_3166_1", true);
        zlbVar.l("published_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), ocgVar, rn3.C(ocgVar), rn3.C(ocgVar), al1.a, rn3.C(y47.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str = null;
        boolean z = true;
        String str2 = null;
        int i = 0;
        String strO = null;
        String str3 = null;
        String strO2 = null;
        String str4 = null;
        String str5 = null;
        boolean z2 = false;
        Integer num = null;
        String str6 = null;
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
                    str3 = (String) h13VarC.y(i9eVar, 1, ocg.a, str3);
                    i |= 2;
                    break;
                case 2:
                    strO2 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) h13VarC.y(i9eVar, 3, ocg.a, str4);
                    i |= 8;
                    break;
                case 4:
                    str5 = (String) h13VarC.y(i9eVar, 4, ocg.a, str5);
                    i |= 16;
                    break;
                case 5:
                    z2 = h13VarC.z(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    num = (Integer) h13VarC.y(i9eVar, 6, y47.a, num);
                    i |= 64;
                    break;
                case 7:
                    str6 = (String) h13VarC.y(i9eVar, 7, ocg.a, str6);
                    i |= 128;
                    break;
                case 8:
                    str2 = (String) h13VarC.y(i9eVar, 8, ocg.a, str2);
                    i |= 256;
                    break;
                case 9:
                    str = (String) h13VarC.y(i9eVar, 9, ocg.a, str);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new snh(i, strO, str3, strO2, str4, str5, z2, num, str6, str2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        snh snhVar = (snh) obj;
        snhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = snhVar.a;
        String str2 = snhVar.j;
        String str3 = snhVar.i;
        String str4 = snhVar.h;
        Integer num = snhVar.g;
        boolean z = snhVar.f;
        String str5 = snhVar.e;
        String str6 = snhVar.d;
        String str7 = snhVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str7);
        }
        i13VarC.w(i9eVar, 2, snhVar.c);
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 5, z);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 6, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
