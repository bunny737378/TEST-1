package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gti implements sv5 {
    public static final gti a;
    private static final i9e descriptor;

    static {
        gti gtiVar = new gti();
        a = gtiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.UserCommentBackup", gtiVar, 24);
        zlbVar.l("commentId", false);
        zlbVar.l("parentId", true);
        zlbVar.l("commentText", false);
        zlbVar.l("spoiler", true);
        zlbVar.l("review", true);
        zlbVar.l("userRating", true);
        zlbVar.l("likes", true);
        zlbVar.l("replyCount", true);
        zlbVar.l("language", true);
        zlbVar.l("createdAt", false);
        zlbVar.l("updatedAt", false);
        zlbVar.l("itemType", false);
        zlbVar.l("itemTraktId", false);
        zlbVar.l("itemTitle", true);
        zlbVar.l("itemYear", true);
        zlbVar.l("tmdbId", true);
        zlbVar.l("showTraktId", true);
        zlbVar.l("showTitle", true);
        zlbVar.l("seasonNumber", true);
        zlbVar.l("episodeNumber", true);
        zlbVar.l("episodeTitle", true);
        zlbVar.l("listSlug", true);
        zlbVar.l("listOwnerSlug", true);
        zlbVar.l("posterUrl", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        hg8 hg8Var = hg8.a;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(y47Var);
        id7 id7VarC5 = rn3.C(y47Var);
        id7 id7VarC6 = rn3.C(hg8Var);
        id7 id7VarC7 = rn3.C(ocgVar);
        id7 id7VarC8 = rn3.C(y47Var);
        id7 id7VarC9 = rn3.C(y47Var);
        id7 id7VarC10 = rn3.C(ocgVar);
        id7 id7VarC11 = rn3.C(ocgVar);
        id7 id7VarC12 = rn3.C(ocgVar);
        id7 id7VarC13 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{hg8Var, hg8Var, ocgVar, al1Var, al1Var, id7VarC, y47Var, y47Var, id7VarC2, ocgVar, ocgVar, ocgVar, hg8Var, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, id7VarC12, id7VarC13};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        long jE2 = 0;
        long jE3 = 0;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        Integer num3 = null;
        String str2 = null;
        String str3 = null;
        int i2 = 0;
        String str4 = null;
        Integer num4 = null;
        Integer num5 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        int iT = 0;
        int iT2 = 0;
        boolean z = true;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        boolean z2 = false;
        boolean z3 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str3;
                    z = false;
                    str3 = str;
                    num = num;
                    break;
                case 0:
                    str = str3;
                    jE2 = h13VarC.E(i9eVar, 0);
                    i2 |= 1;
                    num3 = num3;
                    str3 = str;
                    num = num;
                    break;
                case 1:
                    jE3 = h13VarC.E(i9eVar, 1);
                    i2 |= 2;
                    num3 = num3;
                    num = num;
                    break;
                case 2:
                    strO4 = h13VarC.o(i9eVar, 2);
                    i2 |= 4;
                    num3 = num3;
                    num = num;
                    break;
                case 3:
                    z2 = h13VarC.z(i9eVar, 3);
                    i2 |= 8;
                    num3 = num3;
                    num = num;
                    break;
                case 4:
                    z3 = h13VarC.z(i9eVar, 4);
                    i2 |= 16;
                    num3 = num3;
                    num = num;
                    break;
                case 5:
                    str = str3;
                    num3 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num3);
                    i2 |= 32;
                    str3 = str;
                    num = num;
                    break;
                case 6:
                    iT = h13VarC.t(i9eVar, 6);
                    i2 |= 64;
                    num3 = num3;
                    num = num;
                    break;
                case 7:
                    iT2 = h13VarC.t(i9eVar, 7);
                    i2 |= 128;
                    num3 = num3;
                    num = num;
                    break;
                case 8:
                    str3 = (String) h13VarC.y(i9eVar, 8, ocg.a, str3);
                    i2 |= 256;
                    num3 = num3;
                    num = num;
                    break;
                case 9:
                    strO = h13VarC.o(i9eVar, 9);
                    i2 |= 512;
                    num3 = num3;
                    break;
                case 10:
                    strO2 = h13VarC.o(i9eVar, 10);
                    i2 |= 1024;
                    num3 = num3;
                    break;
                case 11:
                    strO3 = h13VarC.o(i9eVar, 11);
                    i2 |= 2048;
                    num3 = num3;
                    break;
                case 12:
                    jE = h13VarC.E(i9eVar, 12);
                    i2 |= 4096;
                    num3 = num3;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    num3 = num3;
                    str3 = str3;
                    str2 = (String) h13VarC.y(i9eVar, 13, ocg.a, str2);
                    i2 |= 8192;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 14:
                    num3 = num3;
                    str3 = str3;
                    num2 = (Integer) h13VarC.y(i9eVar, 14, y47.a, num2);
                    i2 |= 16384;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 15:
                    num = (Integer) h13VarC.y(i9eVar, 15, y47.a, num);
                    i = 32768;
                    i2 |= i;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 16:
                    l = (Long) h13VarC.y(i9eVar, 16, hg8.a, l);
                    i = 65536;
                    i2 |= i;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 17:
                    str4 = (String) h13VarC.y(i9eVar, 17, ocg.a, str4);
                    i = 131072;
                    i2 |= i;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 18:
                    num4 = (Integer) h13VarC.y(i9eVar, 18, y47.a, num4);
                    i = 262144;
                    i2 |= i;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 19:
                    num5 = (Integer) h13VarC.y(i9eVar, 19, y47.a, num5);
                    i = 524288;
                    i2 |= i;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 20:
                    str5 = (String) h13VarC.y(i9eVar, 20, ocg.a, str5);
                    i = 1048576;
                    i2 |= i;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 21:
                    str6 = (String) h13VarC.y(i9eVar, 21, ocg.a, str6);
                    i = 2097152;
                    i2 |= i;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 22:
                    str7 = (String) h13VarC.y(i9eVar, 22, ocg.a, str7);
                    i = 4194304;
                    i2 |= i;
                    num3 = num3;
                    str3 = str3;
                    break;
                case 23:
                    str8 = (String) h13VarC.y(i9eVar, 23, ocg.a, str8);
                    i = 8388608;
                    i2 |= i;
                    num3 = num3;
                    str3 = str3;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Integer num6 = num;
        h13VarC.a(i9eVar);
        String str9 = str8;
        String str10 = str6;
        return new iti(i2, jE2, jE3, strO4, z2, z3, num3, iT, iT2, str3, strO, strO2, strO3, jE, str2, num2, num6, l, str4, num4, num5, str5, str10, str7, str9);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        iti itiVar = (iti) obj;
        itiVar.getClass();
        String str = itiVar.x;
        String str2 = itiVar.w;
        String str3 = itiVar.v;
        String str4 = itiVar.u;
        Integer num = itiVar.t;
        Integer num2 = itiVar.s;
        String str5 = itiVar.r;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        long j = itiVar.a;
        Long l = itiVar.q;
        Integer num3 = itiVar.p;
        Integer num4 = itiVar.o;
        String str6 = itiVar.n;
        String str7 = itiVar.i;
        int i = itiVar.h;
        int i2 = itiVar.g;
        Integer num5 = itiVar.f;
        boolean z = itiVar.e;
        boolean z2 = itiVar.d;
        long j2 = itiVar.b;
        i13VarC.j(i9eVar, 0, j);
        if (i13VarC.f(i9eVar) || j2 != 0) {
            i13VarC.j(i9eVar, 1, j2);
        }
        i13VarC.w(i9eVar, 2, itiVar.c);
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 3, z2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 4, z);
        }
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(6, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(7, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str7);
        }
        i13VarC.w(i9eVar, 9, itiVar.j);
        i13VarC.w(i9eVar, 10, itiVar.k);
        i13VarC.w(i9eVar, 11, itiVar.l);
        i13VarC.j(i9eVar, 12, itiVar.m);
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 14, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 15, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 16, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 17, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 18, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 19, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 20, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 21, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 22, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 23, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
