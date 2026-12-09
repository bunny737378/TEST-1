package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wjh implements sv5 {
    public static final wjh a;
    private static final i9e descriptor;

    static {
        wjh wjhVar = new wjh();
        a = wjhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbMovieResult", wjhVar, 9);
        zlbVar.l("id", false);
        zlbVar.l("title", true);
        zlbVar.l("original_title", true);
        zlbVar.l("overview", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("backdrop_path", true);
        zlbVar.l("release_date", true);
        zlbVar.l("vote_average", true);
        zlbVar.l("genre_ids", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = yjh.j;
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(te4.a), zj7VarArr[8].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = yjh.j;
        List list = null;
        boolean z = true;
        Double d = null;
        int i = 0;
        int iT = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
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
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    break;
                case 4:
                    str4 = (String) h13VarC.y(i9eVar, 4, ocg.a, str4);
                    i |= 16;
                    break;
                case 5:
                    str5 = (String) h13VarC.y(i9eVar, 5, ocg.a, str5);
                    i |= 32;
                    break;
                case 6:
                    str6 = (String) h13VarC.y(i9eVar, 6, ocg.a, str6);
                    i |= 64;
                    break;
                case 7:
                    d = (Double) h13VarC.y(i9eVar, 7, te4.a, d);
                    i |= 128;
                    break;
                case 8:
                    list = (List) h13VarC.s(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new yjh(i, iT, str, str2, str3, str4, str5, str6, d, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yjh yjhVar = (yjh) obj;
        yjhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = yjh.j;
        int i = yjhVar.a;
        List list = yjhVar.i;
        Double d = yjhVar.h;
        String str = yjhVar.g;
        String str2 = yjhVar.f;
        String str3 = yjhVar.e;
        String str4 = yjhVar.d;
        String str5 = yjhVar.c;
        String str6 = yjhVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str5);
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
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 7, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
