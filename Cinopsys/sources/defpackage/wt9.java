package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wt9 implements sv5 {
    public static final wt9 a;
    private static final i9e descriptor;

    static {
        wt9 wt9Var = new wt9();
        a = wt9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.MovieBackup", wt9Var, 21);
        zlbVar.l("backendId", true);
        zlbVar.l("traktId", true);
        zlbVar.l("tmdbId", true);
        zlbVar.l("imdbId", true);
        zlbVar.l("slug", true);
        zlbVar.l("title", false);
        zlbVar.l("year", true);
        zlbVar.l("watchState", true);
        zlbVar.l("userRating", true);
        zlbVar.l("userRatingPrecise", true);
        zlbVar.l("watchedAt", true);
        zlbVar.l("watchlistedAt", true);
        zlbVar.l("ratedAt", true);
        zlbVar.l("watchlistRemoteConfirmed", true);
        zlbVar.l("ratingRemoteConfirmed", true);
        zlbVar.l("plays", true);
        zlbVar.l("runtime", true);
        zlbVar.l("rating", true);
        zlbVar.l("releaseDate", true);
        zlbVar.l("updatedAt", true);
        zlbVar.l("metadataRefreshedAt", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = yt9.v;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        te4 te4Var = te4.a;
        al1 al1Var = al1.a;
        hg8 hg8Var = hg8.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), ocgVar, rn3.C(y47Var), zj7VarArr[7].getValue(), rn3.C(y47Var), rn3.C(te4Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), al1Var, al1Var, y47Var, rn3.C(y47Var), rn3.C(te4Var), rn3.C(ocgVar), rn3.C(hg8Var), rn3.C(hg8Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        String str2;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = yt9.v;
        String str3 = null;
        String str4 = null;
        Double d = null;
        Integer num = null;
        String str5 = null;
        d3j d3jVar = null;
        int i2 = 0;
        Double d2 = null;
        String str6 = null;
        Long l = null;
        Long l2 = null;
        String str7 = null;
        Integer num2 = null;
        Integer num3 = null;
        boolean z = true;
        String strO = null;
        String str8 = null;
        Integer num4 = null;
        boolean z2 = false;
        boolean z3 = false;
        int iT = 0;
        Integer num5 = null;
        String str9 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str8;
                    z = false;
                    str4 = str4;
                    num3 = num3;
                    str8 = str;
                    str3 = str3;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str8);
                    i2 |= 1;
                    str4 = str4;
                    str7 = str7;
                    num3 = num3;
                    str8 = str;
                    str3 = str3;
                    break;
                case 1:
                    str2 = str7;
                    num4 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num4);
                    i2 |= 2;
                    num5 = num5;
                    str7 = str2;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 2:
                    str2 = str7;
                    num5 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num5);
                    i2 |= 4;
                    str7 = str2;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 3:
                    str2 = str7;
                    str9 = (String) h13VarC.y(i9eVar, 3, ocg.a, str9);
                    i2 |= 8;
                    str7 = str2;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 4:
                    str3 = str3;
                    num3 = num3;
                    str7 = (String) h13VarC.y(i9eVar, 4, ocg.a, str7);
                    i2 |= 16;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 5:
                    strO = h13VarC.o(i9eVar, 5);
                    i2 |= 32;
                    str7 = str7;
                    str3 = str3;
                    break;
                case 6:
                    num3 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num3);
                    i2 |= 64;
                    str7 = str7;
                    str3 = str3;
                    break;
                case 7:
                    str7 = str7;
                    num3 = num3;
                    d3jVar = (d3j) h13VarC.s(i9eVar, 7, (id7) zj7VarArr[7].getValue(), d3jVar);
                    i2 |= 128;
                    str7 = str7;
                    num3 = num3;
                    break;
                case 8:
                    str7 = str7;
                    num3 = num3;
                    num = (Integer) h13VarC.y(i9eVar, 8, y47.a, num);
                    i2 |= 256;
                    str7 = str7;
                    num3 = num3;
                    break;
                case 9:
                    str7 = str7;
                    num3 = num3;
                    d = (Double) h13VarC.y(i9eVar, 9, te4.a, d);
                    i2 |= 512;
                    str7 = str7;
                    num3 = num3;
                    break;
                case 10:
                    str7 = str7;
                    num3 = num3;
                    str4 = (String) h13VarC.y(i9eVar, 10, ocg.a, str4);
                    i2 |= 1024;
                    str7 = str7;
                    num3 = num3;
                    break;
                case 11:
                    str7 = str7;
                    num3 = num3;
                    str3 = (String) h13VarC.y(i9eVar, 11, ocg.a, str3);
                    i2 |= 2048;
                    str7 = str7;
                    num3 = num3;
                    break;
                case 12:
                    str7 = str7;
                    num3 = num3;
                    str5 = (String) h13VarC.y(i9eVar, 12, ocg.a, str5);
                    i2 |= 4096;
                    str7 = str7;
                    num3 = num3;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    z2 = h13VarC.z(i9eVar, 13);
                    i2 |= 8192;
                    str7 = str7;
                    break;
                case 14:
                    z3 = h13VarC.z(i9eVar, 14);
                    i2 |= 16384;
                    str7 = str7;
                    break;
                case 15:
                    iT = h13VarC.t(i9eVar, 15);
                    i2 |= 32768;
                    str7 = str7;
                    break;
                case 16:
                    num2 = (Integer) h13VarC.y(i9eVar, 16, y47.a, num2);
                    i = 65536;
                    i2 |= i;
                    str7 = str7;
                    num3 = num3;
                    break;
                case 17:
                    d2 = (Double) h13VarC.y(i9eVar, 17, te4.a, d2);
                    i = 131072;
                    i2 |= i;
                    str7 = str7;
                    num3 = num3;
                    break;
                case 18:
                    str6 = (String) h13VarC.y(i9eVar, 18, ocg.a, str6);
                    i = 262144;
                    i2 |= i;
                    str7 = str7;
                    num3 = num3;
                    break;
                case 19:
                    l = (Long) h13VarC.y(i9eVar, 19, hg8.a, l);
                    i = 524288;
                    i2 |= i;
                    str7 = str7;
                    num3 = num3;
                    break;
                case 20:
                    l2 = (Long) h13VarC.y(i9eVar, 20, hg8.a, l2);
                    i = 1048576;
                    i2 |= i;
                    str7 = str7;
                    num3 = num3;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str10 = str3;
        Integer num6 = num3;
        h13VarC.a(i9eVar);
        return new yt9(i2, str8, num4, num5, str9, str7, strO, num6, d3jVar, num, d, str4, str10, str5, z2, z3, iT, num2, d2, str6, l, l2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yt9 yt9Var = (yt9) obj;
        yt9Var.getClass();
        Long l = yt9Var.u;
        Long l2 = yt9Var.t;
        String str = yt9Var.s;
        Double d = yt9Var.r;
        Integer num = yt9Var.q;
        int i = yt9Var.p;
        boolean z = yt9Var.o;
        String str2 = yt9Var.e;
        String str3 = yt9Var.d;
        Integer num2 = yt9Var.c;
        Integer num3 = yt9Var.b;
        String str4 = yt9Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = yt9.v;
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        String str5 = yt9Var.f;
        boolean z2 = yt9Var.n;
        String str6 = yt9Var.m;
        String str7 = yt9Var.l;
        String str8 = yt9Var.k;
        Double d2 = yt9Var.j;
        Integer num4 = yt9Var.i;
        d3j d3jVar = yt9Var.h;
        Integer num5 = yt9Var.g;
        i13VarC.w(i9eVar, 5, str5);
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || d3jVar != d3j.q) {
            i13VarC.o(i9eVar, 7, (id7) zj7VarArr[7].getValue(), d3jVar);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 8, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || d2 != null) {
            i13VarC.z(i9eVar, 9, te4.a, d2);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 13, z2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 14, z);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(15, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 16, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 17, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 18, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 19, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != 0) {
            i13VarC.z(i9eVar, 20, hg8.a, l);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
