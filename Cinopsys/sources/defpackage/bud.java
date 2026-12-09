package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bud implements sv5 {
    public static final bud a;
    private static final i9e descriptor;

    static {
        bud budVar = new bud();
        a = budVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.SeasonBackup", budVar, 15);
        zlbVar.l("showBackendId", true);
        zlbVar.l("showTraktId", true);
        zlbVar.l("seasonNumber", false);
        zlbVar.l("backendId", true);
        zlbVar.l("traktId", true);
        zlbVar.l("tmdbId", true);
        zlbVar.l("completedEpisodes", true);
        zlbVar.l("isInWatchlist", true);
        zlbVar.l("watchlistedAt", true);
        zlbVar.l("lastWatchedAt", true);
        zlbVar.l("userRating", true);
        zlbVar.l("userRatingPrecise", true);
        zlbVar.l("ratedAt", true);
        zlbVar.l("ratingRemoteConfirmed", true);
        zlbVar.l("airedEpisodes", true);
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
        id7 id7VarC6 = rn3.C(y47Var);
        id7 id7VarC7 = rn3.C(ocgVar);
        id7 id7VarC8 = rn3.C(ocgVar);
        id7 id7VarC9 = rn3.C(y47Var);
        id7 id7VarC10 = rn3.C(te4.a);
        id7 id7VarC11 = rn3.C(ocgVar);
        id7 id7VarC12 = rn3.C(y47Var);
        al1 al1Var = al1.a;
        return new id7[]{id7VarC, id7VarC2, y47Var, id7VarC3, id7VarC4, id7VarC5, id7VarC6, al1Var, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, al1Var, id7VarC12};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Double d = null;
        Integer num = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        int i = 0;
        String str4 = null;
        Integer num2 = null;
        Integer num3 = null;
        String str5 = null;
        Integer num4 = null;
        Integer num5 = null;
        Integer num6 = null;
        boolean z = false;
        boolean z2 = true;
        int iT = 0;
        boolean z3 = false;
        while (z2) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z2 = false;
                    z = z;
                    d = d;
                    break;
                case 0:
                    str4 = (String) h13VarC.y(i9eVar, 0, ocg.a, str4);
                    i |= 1;
                    z = z;
                    d = d;
                    break;
                case 1:
                    num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                    i |= 2;
                    z = z;
                    str4 = str4;
                    break;
                case 2:
                    str4 = str4;
                    iT = h13VarC.t(i9eVar, 2);
                    i |= 4;
                    str4 = str4;
                    break;
                case 3:
                    str5 = (String) h13VarC.y(i9eVar, 3, ocg.a, str5);
                    i |= 8;
                    z = z;
                    str4 = str4;
                    break;
                case 4:
                    num4 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num4);
                    i |= 16;
                    z = z;
                    str4 = str4;
                    break;
                case 5:
                    num5 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num5);
                    i |= 32;
                    z = z;
                    str4 = str4;
                    break;
                case 6:
                    num6 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num6);
                    i |= 64;
                    z = z;
                    str4 = str4;
                    break;
                case 7:
                    str4 = str4;
                    z = h13VarC.z(i9eVar, 7);
                    i |= 128;
                    str4 = str4;
                    break;
                case 8:
                    str3 = (String) h13VarC.y(i9eVar, 8, ocg.a, str3);
                    i |= 256;
                    z = z;
                    str4 = str4;
                    break;
                case 9:
                    str = (String) h13VarC.y(i9eVar, 9, ocg.a, str);
                    i |= 512;
                    z = z;
                    str4 = str4;
                    break;
                case 10:
                    num = (Integer) h13VarC.y(i9eVar, 10, y47.a, num);
                    i |= 1024;
                    z = z;
                    str4 = str4;
                    break;
                case 11:
                    d = (Double) h13VarC.y(i9eVar, 11, te4.a, d);
                    i |= 2048;
                    z = z;
                    str4 = str4;
                    break;
                case 12:
                    str2 = (String) h13VarC.y(i9eVar, 12, ocg.a, str2);
                    i |= 4096;
                    z = z;
                    str4 = str4;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str4 = str4;
                    z3 = h13VarC.z(i9eVar, 13);
                    i |= 8192;
                    str4 = str4;
                    break;
                case 14:
                    num3 = (Integer) h13VarC.y(i9eVar, 14, y47.a, num3);
                    i |= 16384;
                    z = z;
                    str4 = str4;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        boolean z4 = z;
        h13VarC.a(i9eVar);
        return new dud(i, str4, num2, iT, str5, num4, num5, num6, z4, str3, str, num, d, str2, z3, num3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dud dudVar = (dud) obj;
        dudVar.getClass();
        Integer num = dudVar.o;
        boolean z = dudVar.n;
        Integer num2 = dudVar.b;
        String str = dudVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num2);
        }
        int i = dudVar.c;
        String str2 = dudVar.m;
        Double d = dudVar.l;
        Integer num3 = dudVar.k;
        String str3 = dudVar.j;
        String str4 = dudVar.i;
        boolean z2 = dudVar.h;
        Integer num4 = dudVar.g;
        Integer num5 = dudVar.f;
        Integer num6 = dudVar.e;
        String str5 = dudVar.d;
        i13VarC.v(2, i, i9eVar);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || num6 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num6);
        }
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 7, z2);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 10, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 11, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 13, z);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 14, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
