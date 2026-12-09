package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i1j implements sv5 {
    public static final i1j a;
    private static final i9e descriptor;

    static {
        i1j i1jVar = new i1j();
        a = i1jVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.WatchHistoryBackup", i1jVar, 22);
        zlbVar.l("backendHistoryId", true);
        zlbVar.l("traktHistoryId", true);
        zlbVar.l("watchedAt", false);
        zlbVar.l("action", false);
        zlbVar.l("mediaType", false);
        zlbVar.l("mediaBackendId", true);
        zlbVar.l("mediaTraktId", true);
        zlbVar.l("mediaTmdbId", true);
        zlbVar.l("mediaTitle", true);
        zlbVar.l("mediaYear", true);
        zlbVar.l("showBackendId", true);
        zlbVar.l("showTraktId", true);
        zlbVar.l("showTmdbId", true);
        zlbVar.l("showTitle", true);
        zlbVar.l("seasonNumber", true);
        zlbVar.l("episodeNumber", true);
        zlbVar.l("runtime", true);
        zlbVar.l("watchedHour", true);
        zlbVar.l("watchedDayOfWeek", true);
        zlbVar.l("stillUrl", true);
        zlbVar.l("provenance", true);
        zlbVar.l("kind", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(hg8.a);
        id7 id7VarC3 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, ocgVar, ocgVar, ocgVar, id7VarC3, rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        Integer num;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Integer num2 = null;
        String str2 = null;
        Integer num3 = null;
        Integer num4 = null;
        String str3 = null;
        int i2 = 0;
        Integer num5 = null;
        Integer num6 = null;
        String str4 = null;
        Integer num7 = null;
        Integer num8 = null;
        Integer num9 = null;
        String str5 = null;
        String str6 = null;
        boolean z = true;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String str7 = null;
        Long l = null;
        String str8 = null;
        Integer num10 = null;
        Integer num11 = null;
        String str9 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str7;
                    z = false;
                    num3 = num3;
                    str7 = str;
                    num2 = num2;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str7);
                    i2 |= 1;
                    l = l;
                    num3 = num3;
                    str2 = str2;
                    str7 = str;
                    num2 = num2;
                    break;
                case 1:
                    num = num3;
                    l = (Long) h13VarC.y(i9eVar, 1, hg8.a, l);
                    i2 |= 2;
                    str8 = str8;
                    num3 = num;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 2:
                    num2 = num2;
                    str2 = str2;
                    strO = h13VarC.o(i9eVar, 2);
                    i2 |= 4;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 3:
                    num2 = num2;
                    str2 = str2;
                    strO2 = h13VarC.o(i9eVar, 3);
                    i2 |= 8;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 4:
                    num2 = num2;
                    str2 = str2;
                    strO3 = h13VarC.o(i9eVar, 4);
                    i2 |= 16;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 5:
                    num = num3;
                    str8 = (String) h13VarC.y(i9eVar, 5, ocg.a, str8);
                    i2 |= 32;
                    num3 = num;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 6:
                    num = num3;
                    num10 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num10);
                    i2 |= 64;
                    num3 = num;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 7:
                    num = num3;
                    num11 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num11);
                    i2 |= 128;
                    num3 = num;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 8:
                    num = num3;
                    str9 = (String) h13VarC.y(i9eVar, 8, ocg.a, str9);
                    i2 |= 256;
                    num3 = num;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 9:
                    num2 = num2;
                    str2 = str2;
                    num3 = (Integer) h13VarC.y(i9eVar, 9, y47.a, num3);
                    i2 |= 512;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 10:
                    num2 = num2;
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i2 |= 1024;
                    num3 = num3;
                    num2 = num2;
                    break;
                case 11:
                    str2 = str2;
                    num3 = num3;
                    num2 = (Integer) h13VarC.y(i9eVar, 11, y47.a, num2);
                    i2 |= 2048;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 12:
                    str2 = str2;
                    num3 = num3;
                    num4 = (Integer) h13VarC.y(i9eVar, 12, y47.a, num4);
                    i2 |= 4096;
                    num3 = num3;
                    str2 = str2;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str2 = str2;
                    num3 = num3;
                    str4 = (String) h13VarC.y(i9eVar, 13, ocg.a, str4);
                    i2 |= 8192;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 14:
                    str2 = str2;
                    num3 = num3;
                    num7 = (Integer) h13VarC.y(i9eVar, 14, y47.a, num7);
                    i2 |= 16384;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 15:
                    num8 = (Integer) h13VarC.y(i9eVar, 15, y47.a, num8);
                    i = 32768;
                    i2 |= i;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 16:
                    num5 = (Integer) h13VarC.y(i9eVar, 16, y47.a, num5);
                    i = 65536;
                    i2 |= i;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 17:
                    num6 = (Integer) h13VarC.y(i9eVar, 17, y47.a, num6);
                    i = 131072;
                    i2 |= i;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 18:
                    num9 = (Integer) h13VarC.y(i9eVar, 18, y47.a, num9);
                    i = 262144;
                    i2 |= i;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 19:
                    str5 = (String) h13VarC.y(i9eVar, 19, ocg.a, str5);
                    i = 524288;
                    i2 |= i;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 20:
                    str6 = (String) h13VarC.y(i9eVar, 20, ocg.a, str6);
                    i = 1048576;
                    i2 |= i;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 21:
                    str3 = (String) h13VarC.y(i9eVar, 21, ocg.a, str3);
                    i = 2097152;
                    i2 |= i;
                    num3 = num3;
                    str2 = str2;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Integer num12 = num2;
        Integer num13 = num3;
        String str10 = str7;
        Long l2 = l;
        String str11 = str8;
        h13VarC.a(i9eVar);
        return new k1j(i2, str10, l2, strO, strO2, strO3, str11, num10, num11, str9, num13, str2, num12, num4, str4, num7, num8, num5, num6, num9, str5, str6, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        k1j k1jVar = (k1j) obj;
        k1jVar.getClass();
        String str = k1jVar.v;
        String str2 = k1jVar.u;
        String str3 = k1jVar.t;
        Integer num = k1jVar.s;
        Integer num2 = k1jVar.r;
        Integer num3 = k1jVar.q;
        Integer num4 = k1jVar.p;
        Long l = k1jVar.b;
        String str4 = k1jVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l);
        }
        String str5 = k1jVar.c;
        Integer num5 = k1jVar.o;
        String str6 = k1jVar.n;
        Integer num6 = k1jVar.m;
        Integer num7 = k1jVar.l;
        String str7 = k1jVar.k;
        Integer num8 = k1jVar.j;
        String str8 = k1jVar.i;
        Integer num9 = k1jVar.h;
        Integer num10 = k1jVar.g;
        String str9 = k1jVar.f;
        i13VarC.w(i9eVar, 2, str5);
        i13VarC.w(i9eVar, 3, k1jVar.d);
        i13VarC.w(i9eVar, 4, k1jVar.e);
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || num10 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num10);
        }
        if (i13VarC.f(i9eVar) || num9 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || num8 != null) {
            i13VarC.z(i9eVar, 9, y47.a, num8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || num7 != null) {
            i13VarC.z(i9eVar, 11, y47.a, num7);
        }
        if (i13VarC.f(i9eVar) || num6 != null) {
            i13VarC.z(i9eVar, 12, y47.a, num6);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 14, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 15, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 16, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 17, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 18, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 19, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 20, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 21, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
