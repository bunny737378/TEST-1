package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dt4 implements sv5 {
    public static final dt4 a;
    private static final i9e descriptor;

    static {
        dt4 dt4Var = new dt4();
        a = dt4Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.EpisodeBackup", dt4Var, 20);
        zlbVar.l("showBackendId", true);
        zlbVar.l("showTraktId", true);
        zlbVar.l("seasonNumber", false);
        zlbVar.l("episodeNumber", false);
        zlbVar.l("backendId", true);
        zlbVar.l("traktId", true);
        zlbVar.l("tmdbId", true);
        zlbVar.l("imdbId", true);
        zlbVar.l("isWatched", true);
        zlbVar.l("watchedAt", true);
        zlbVar.l("userRating", true);
        zlbVar.l("userRatingPrecise", true);
        zlbVar.l("ratedAt", true);
        zlbVar.l("ratingRemoteConfirmed", true);
        zlbVar.l("plays", true);
        zlbVar.l("title", true);
        zlbVar.l("firstAired", true);
        zlbVar.l("runtime", true);
        zlbVar.l("rating", true);
        zlbVar.l("episodeType", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        id7 id7VarC2 = rn3.C(y47Var);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(y47Var);
        id7 id7VarC5 = rn3.C(y47Var);
        id7 id7VarC6 = rn3.C(ocgVar);
        id7 id7VarC7 = rn3.C(ocgVar);
        id7 id7VarC8 = rn3.C(y47Var);
        te4 te4Var = te4.a;
        id7 id7VarC9 = rn3.C(te4Var);
        id7 id7VarC10 = rn3.C(ocgVar);
        id7 id7VarC11 = rn3.C(ocgVar);
        id7 id7VarC12 = rn3.C(ocgVar);
        id7 id7VarC13 = rn3.C(y47Var);
        id7 id7VarC14 = rn3.C(te4Var);
        id7 id7VarC15 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{id7VarC, id7VarC2, y47Var, y47Var, id7VarC3, id7VarC4, id7VarC5, id7VarC6, al1Var, id7VarC7, id7VarC8, id7VarC9, id7VarC10, al1Var, y47Var, id7VarC11, id7VarC12, id7VarC13, id7VarC14, id7VarC15};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        Integer num;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str2 = null;
        Double d = null;
        Integer num2 = null;
        String str3 = null;
        String str4 = null;
        int i2 = 0;
        Double d2 = null;
        String str5 = null;
        String str6 = null;
        Integer num3 = null;
        String str7 = null;
        Integer num4 = null;
        Integer num5 = null;
        String str8 = null;
        boolean z = false;
        boolean z2 = true;
        int iT = 0;
        int iT2 = 0;
        boolean z3 = false;
        int iT3 = 0;
        String str9 = null;
        Integer num6 = null;
        while (z2) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str9;
                    z2 = false;
                    d = d;
                    num4 = num4;
                    str9 = str;
                    str2 = str2;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str9);
                    i2 |= 1;
                    d = d;
                    str7 = str7;
                    num4 = num4;
                    str9 = str;
                    str2 = str2;
                    break;
                case 1:
                    num = num4;
                    num6 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num6);
                    i2 |= 2;
                    str7 = str7;
                    num4 = num;
                    str2 = str2;
                    break;
                case 2:
                    iT = h13VarC.t(i9eVar, 2);
                    i2 |= 4;
                    str7 = str7;
                    str2 = str2;
                    break;
                case 3:
                    iT2 = h13VarC.t(i9eVar, 3);
                    i2 |= 8;
                    str7 = str7;
                    str2 = str2;
                    break;
                case 4:
                    num = num4;
                    str7 = (String) h13VarC.y(i9eVar, 4, ocg.a, str7);
                    i2 |= 16;
                    num4 = num;
                    str2 = str2;
                    break;
                case 5:
                    str2 = str2;
                    num4 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num4);
                    i2 |= 32;
                    str7 = str7;
                    str2 = str2;
                    break;
                case 6:
                    str7 = str7;
                    num4 = num4;
                    num5 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num5);
                    i2 |= 64;
                    str7 = str7;
                    num4 = num4;
                    break;
                case 7:
                    str7 = str7;
                    num4 = num4;
                    str8 = (String) h13VarC.y(i9eVar, 7, ocg.a, str8);
                    i2 |= 128;
                    str7 = str7;
                    num4 = num4;
                    break;
                case 8:
                    z = h13VarC.z(i9eVar, 8);
                    i2 |= 256;
                    str7 = str7;
                    break;
                case 9:
                    str7 = str7;
                    num4 = num4;
                    str4 = (String) h13VarC.y(i9eVar, 9, ocg.a, str4);
                    i2 |= 512;
                    str7 = str7;
                    num4 = num4;
                    break;
                case 10:
                    str7 = str7;
                    num4 = num4;
                    num2 = (Integer) h13VarC.y(i9eVar, 10, y47.a, num2);
                    i2 |= 1024;
                    str7 = str7;
                    num4 = num4;
                    break;
                case 11:
                    str7 = str7;
                    num4 = num4;
                    d = (Double) h13VarC.y(i9eVar, 11, te4.a, d);
                    i2 |= 2048;
                    str7 = str7;
                    num4 = num4;
                    break;
                case 12:
                    str7 = str7;
                    num4 = num4;
                    str2 = (String) h13VarC.y(i9eVar, 12, ocg.a, str2);
                    i2 |= 4096;
                    str7 = str7;
                    num4 = num4;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    z3 = h13VarC.z(i9eVar, 13);
                    i2 |= 8192;
                    str7 = str7;
                    break;
                case 14:
                    iT3 = h13VarC.t(i9eVar, 14);
                    i2 |= 16384;
                    str7 = str7;
                    break;
                case 15:
                    str3 = (String) h13VarC.y(i9eVar, 15, ocg.a, str3);
                    i = 32768;
                    i2 |= i;
                    str7 = str7;
                    num4 = num4;
                    break;
                case 16:
                    str6 = (String) h13VarC.y(i9eVar, 16, ocg.a, str6);
                    i = 65536;
                    i2 |= i;
                    str7 = str7;
                    num4 = num4;
                    break;
                case 17:
                    num3 = (Integer) h13VarC.y(i9eVar, 17, y47.a, num3);
                    i = 131072;
                    i2 |= i;
                    str7 = str7;
                    num4 = num4;
                    break;
                case 18:
                    d2 = (Double) h13VarC.y(i9eVar, 18, te4.a, d2);
                    i = 262144;
                    i2 |= i;
                    str7 = str7;
                    num4 = num4;
                    break;
                case 19:
                    str5 = (String) h13VarC.y(i9eVar, 19, ocg.a, str5);
                    i = 524288;
                    i2 |= i;
                    str7 = str7;
                    num4 = num4;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str10 = str2;
        Integer num7 = num4;
        h13VarC.a(i9eVar);
        return new ft4(i2, str9, num6, iT, iT2, str7, num7, num5, str8, z, str4, num2, d, str10, z3, iT3, str3, str6, num3, d2, str5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ft4 ft4Var = (ft4) obj;
        ft4Var.getClass();
        String str = ft4Var.t;
        Double d = ft4Var.s;
        Integer num = ft4Var.r;
        String str2 = ft4Var.q;
        String str3 = ft4Var.p;
        int i = ft4Var.o;
        Integer num2 = ft4Var.b;
        String str4 = ft4Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num2);
        }
        int i2 = ft4Var.c;
        boolean z = ft4Var.n;
        String str5 = ft4Var.m;
        Double d2 = ft4Var.l;
        Integer num3 = ft4Var.k;
        String str6 = ft4Var.j;
        boolean z2 = ft4Var.i;
        String str7 = ft4Var.h;
        Integer num4 = ft4Var.g;
        Integer num5 = ft4Var.f;
        String str8 = ft4Var.e;
        i13VarC.v(2, i2, i9eVar);
        i13VarC.v(3, ft4Var.d, i9eVar);
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 8, z2);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 10, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || d2 != null) {
            i13VarC.z(i9eVar, 11, te4.a, d2);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 13, z);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(14, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 15, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 16, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 17, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 18, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 19, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
