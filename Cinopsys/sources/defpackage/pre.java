package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pre implements sv5 {
    public static final pre a;
    private static final i9e descriptor;

    static {
        pre preVar = new pre();
        a = preVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.ShowBackup", preVar, 29);
        zlbVar.l("backendId", true);
        zlbVar.l("traktId", true);
        zlbVar.l("tmdbId", true);
        zlbVar.l("imdbId", true);
        zlbVar.l("tvdbId", true);
        zlbVar.l("slug", true);
        zlbVar.l("title", false);
        zlbVar.l("year", true);
        zlbVar.l("isInWatchlist", true);
        zlbVar.l("userRating", true);
        zlbVar.l("userRatingPrecise", true);
        zlbVar.l("completedEpisodes", true);
        zlbVar.l("specialsCompleted", true);
        zlbVar.l("lastWatchedAt", true);
        zlbVar.l("watchlistedAt", true);
        zlbVar.l("ratedAt", true);
        zlbVar.l("watchlistRemoteConfirmed", true);
        zlbVar.l("ratingRemoteConfirmed", true);
        zlbVar.l("plays", true);
        zlbVar.l("firstAired", true);
        zlbVar.l("airedEpisodes", true);
        zlbVar.l("runtime", true);
        zlbVar.l("rating", true);
        zlbVar.l("updatedAt", true);
        zlbVar.l("metadataRefreshedAt", true);
        zlbVar.l("backendLastUpdatedAt", true);
        zlbVar.l("traktLastUpdatedAt", true);
        zlbVar.l("isAnime", true);
        zlbVar.l("animeType", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        id7 id7VarC2 = rn3.C(y47Var);
        id7 id7VarC3 = rn3.C(y47Var);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(y47Var);
        id7 id7VarC6 = rn3.C(ocgVar);
        id7 id7VarC7 = rn3.C(y47Var);
        id7 id7VarC8 = rn3.C(y47Var);
        te4 te4Var = te4.a;
        id7 id7VarC9 = rn3.C(te4Var);
        id7 id7VarC10 = rn3.C(y47Var);
        id7 id7VarC11 = rn3.C(ocgVar);
        id7 id7VarC12 = rn3.C(ocgVar);
        id7 id7VarC13 = rn3.C(ocgVar);
        id7 id7VarC14 = rn3.C(ocgVar);
        id7 id7VarC15 = rn3.C(y47Var);
        id7 id7VarC16 = rn3.C(y47Var);
        id7 id7VarC17 = rn3.C(te4Var);
        hg8 hg8Var = hg8.a;
        id7 id7VarC18 = rn3.C(hg8Var);
        id7 id7VarC19 = rn3.C(hg8Var);
        id7 id7VarC20 = rn3.C(ocgVar);
        id7 id7VarC21 = rn3.C(ocgVar);
        id7 id7VarC22 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, ocgVar, id7VarC7, al1Var, id7VarC8, id7VarC9, id7VarC10, y47Var, id7VarC11, id7VarC12, id7VarC13, al1Var, al1Var, y47Var, id7VarC14, id7VarC15, id7VarC16, id7VarC17, id7VarC18, id7VarC19, id7VarC20, id7VarC21, al1Var, id7VarC22};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        Integer num;
        String str;
        int i;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str2 = null;
        Integer num2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i2 = 0;
        String str6 = null;
        Integer num3 = null;
        Integer num4 = null;
        Double d = null;
        Long l = null;
        Long l2 = null;
        String str7 = null;
        String str8 = null;
        boolean z = false;
        boolean z2 = true;
        String strO = null;
        int iT = 0;
        String str9 = null;
        Integer num5 = null;
        Integer num6 = null;
        boolean z3 = false;
        boolean z4 = false;
        int iT2 = 0;
        String str10 = null;
        Integer num7 = null;
        String str11 = null;
        Integer num8 = null;
        Integer num9 = null;
        Double d2 = null;
        boolean z5 = false;
        while (z2) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    num2 = num2;
                    str3 = str3;
                    z2 = false;
                    num = num5;
                    str9 = str9;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 0:
                    str2 = str2;
                    num2 = num2;
                    i2 |= 1;
                    num = num5;
                    str3 = str3;
                    str9 = (String) h13VarC.y(i9eVar, 0, ocg.a, str9);
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 1:
                    str2 = str2;
                    num2 = num2;
                    i2 |= 2;
                    num6 = num6;
                    str3 = str3;
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num5);
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 2:
                    str = str2;
                    num2 = num2;
                    i2 |= 4;
                    num6 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num6);
                    num = num5;
                    str2 = str;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 3:
                    str = str2;
                    num2 = num2;
                    i2 |= 8;
                    str10 = (String) h13VarC.y(i9eVar, 3, ocg.a, str10);
                    num = num5;
                    str2 = str;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 4:
                    str = str2;
                    num2 = num2;
                    i2 |= 16;
                    num7 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num7);
                    num = num5;
                    str2 = str;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 5:
                    str = str2;
                    num2 = num2;
                    i2 |= 32;
                    str11 = (String) h13VarC.y(i9eVar, 5, ocg.a, str11);
                    num = num5;
                    str2 = str;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 6:
                    str = str2;
                    num2 = num2;
                    i2 |= 64;
                    strO = h13VarC.o(i9eVar, 6);
                    num = num5;
                    str2 = str;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 7:
                    str = str2;
                    num2 = num2;
                    i2 |= 128;
                    num8 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num8);
                    num = num5;
                    str2 = str;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 8:
                    str = str2;
                    num2 = num2;
                    z = h13VarC.z(i9eVar, 8);
                    i2 |= 256;
                    num = num5;
                    str2 = str;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 9:
                    str = str2;
                    num2 = num2;
                    i2 |= 512;
                    num9 = (Integer) h13VarC.y(i9eVar, 9, y47.a, num9);
                    num = num5;
                    str2 = str;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 10:
                    str = str2;
                    num2 = num2;
                    i2 |= 1024;
                    d2 = (Double) h13VarC.y(i9eVar, 10, te4.a, d2);
                    num = num5;
                    str2 = str;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 11:
                    str = str2;
                    i2 |= 2048;
                    num2 = (Integer) h13VarC.y(i9eVar, 11, y47.a, num2);
                    num = num5;
                    str2 = str;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 12:
                    iT = h13VarC.t(i9eVar, 12);
                    i2 |= 4096;
                    str2 = str2;
                    num = num5;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str2 = (String) h13VarC.y(i9eVar, 13, ocg.a, str2);
                    i2 |= 8192;
                    num = num5;
                    str3 = str3;
                    num5 = num;
                    num2 = num2;
                    break;
                case 14:
                    str2 = str2;
                    num2 = num2;
                    str4 = (String) h13VarC.y(i9eVar, 14, ocg.a, str4);
                    i2 |= 16384;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 15:
                    str7 = (String) h13VarC.y(i9eVar, 15, ocg.a, str7);
                    i = 32768;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 16:
                    z3 = h13VarC.z(i9eVar, 16);
                    i = 65536;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 17:
                    z4 = h13VarC.z(i9eVar, 17);
                    i = 131072;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 18:
                    iT2 = h13VarC.t(i9eVar, 18);
                    i = 262144;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 19:
                    str6 = (String) h13VarC.y(i9eVar, 19, ocg.a, str6);
                    i = 524288;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 20:
                    num3 = (Integer) h13VarC.y(i9eVar, 20, y47.a, num3);
                    i = 1048576;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 21:
                    num4 = (Integer) h13VarC.y(i9eVar, 21, y47.a, num4);
                    i = 2097152;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 22:
                    d = (Double) h13VarC.y(i9eVar, 22, te4.a, d);
                    i = 4194304;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 23:
                    l = (Long) h13VarC.y(i9eVar, 23, hg8.a, l);
                    i = 8388608;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 24:
                    l2 = (Long) h13VarC.y(i9eVar, 24, hg8.a, l2);
                    i = 16777216;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 25:
                    str8 = (String) h13VarC.y(i9eVar, 25, ocg.a, str8);
                    i = 33554432;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 26:
                    str5 = (String) h13VarC.y(i9eVar, 26, ocg.a, str5);
                    i = 67108864;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 27:
                    z5 = h13VarC.z(i9eVar, 27);
                    i = 134217728;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                case 28:
                    str3 = (String) h13VarC.y(i9eVar, 28, ocg.a, str3);
                    i = 268435456;
                    i2 |= i;
                    num = num5;
                    str2 = str2;
                    num5 = num;
                    num2 = num2;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Integer num10 = num2;
        String str12 = str3;
        String str13 = str9;
        Integer num11 = num5;
        Integer num12 = num6;
        h13VarC.a(i9eVar);
        String str14 = str8;
        return new rre(i2, str13, num11, num12, str10, num7, str11, strO, num8, z, num9, d2, num10, iT, str2, str4, str7, z3, z4, iT2, str6, num3, num4, d, l, l2, str14, str5, z5, str12);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        rre rreVar = (rre) obj;
        rreVar.getClass();
        String str = rreVar.C;
        boolean z = rreVar.B;
        String str2 = rreVar.A;
        String str3 = rreVar.z;
        Long l = rreVar.y;
        Long l2 = rreVar.x;
        Double d = rreVar.w;
        Integer num = rreVar.v;
        Integer num2 = rreVar.u;
        String str4 = rreVar.t;
        int i = rreVar.s;
        boolean z2 = rreVar.r;
        boolean z3 = rreVar.q;
        String str5 = rreVar.p;
        String str6 = rreVar.f;
        Integer num3 = rreVar.e;
        String str7 = rreVar.d;
        Integer num4 = rreVar.c;
        Integer num5 = rreVar.b;
        String str8 = rreVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str6);
        }
        String str9 = rreVar.g;
        String str10 = rreVar.o;
        String str11 = rreVar.n;
        int i2 = rreVar.m;
        Integer num6 = rreVar.l;
        Double d2 = rreVar.k;
        Integer num7 = rreVar.j;
        boolean z4 = rreVar.i;
        Integer num8 = rreVar.h;
        i13VarC.w(i9eVar, 6, str9);
        if (i13VarC.f(i9eVar) || num8 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num8);
        }
        if (i13VarC.f(i9eVar) || z4) {
            i13VarC.n(i9eVar, 8, z4);
        }
        if (i13VarC.f(i9eVar) || num7 != null) {
            i13VarC.z(i9eVar, 9, y47.a, num7);
        }
        if (i13VarC.f(i9eVar) || d2 != null) {
            i13VarC.z(i9eVar, 10, te4.a, d2);
        }
        if (i13VarC.f(i9eVar) || num6 != null) {
            i13VarC.z(i9eVar, 11, y47.a, num6);
        }
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(12, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 15, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || z3) {
            i13VarC.n(i9eVar, 16, z3);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 17, z2);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(18, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 19, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num2 != 0) {
            i13VarC.z(i9eVar, 20, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != 0) {
            i13VarC.z(i9eVar, 21, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 22, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 23, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 24, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 25, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 26, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 27, z);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 28, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
