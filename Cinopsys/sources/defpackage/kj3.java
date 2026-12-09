package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kj3 implements sv5 {
    public static final kj3 a;
    private static final i9e descriptor;

    static {
        kj3 kj3Var = new kj3();
        a = kj3Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.CustomListItemBackup", kj3Var, 20);
        zlbVar.l("listLocalId", false);
        zlbVar.l("mediaType", false);
        zlbVar.l("backendId", true);
        zlbVar.l("traktId", true);
        zlbVar.l("tmdbId", true);
        zlbVar.l("imdbId", true);
        zlbVar.l("tvdbId", true);
        zlbVar.l("slug", true);
        zlbVar.l("title", false);
        zlbVar.l("posterUrl", true);
        zlbVar.l("year", true);
        zlbVar.l("overview", true);
        zlbVar.l("rating", true);
        zlbVar.l("releaseDate", true);
        zlbVar.l("seasonNumber", true);
        zlbVar.l("episodeNumber", true);
        zlbVar.l("listedAt", false);
        zlbVar.l("rank", true);
        zlbVar.l("listItemId", true);
        zlbVar.l("isAnime", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = mj3.u;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, zj7VarArr[1].getValue(), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), ocgVar, rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(te4.a), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), ocgVar, hg8.a, rn3.C(v38.a), al1.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        int i2;
        Integer num;
        int i3;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = mj3.u;
        long jE = 0;
        Double d = null;
        String str = null;
        Integer num2 = null;
        String str2 = null;
        String str3 = null;
        Integer num3 = null;
        String str4 = null;
        int i4 = 0;
        Integer num4 = null;
        Integer num5 = null;
        String str5 = null;
        Integer num6 = null;
        Integer num7 = null;
        String str6 = null;
        int i5 = 1;
        String strO = null;
        boolean z = true;
        String strO2 = null;
        wh9 wh9Var = null;
        String str7 = null;
        String strO3 = null;
        boolean z2 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    i2 = i5;
                    z = false;
                    num6 = num6;
                    num7 = num7;
                    i5 = i2;
                    d = d;
                    break;
                case 0:
                    i2 = i5;
                    strO2 = h13VarC.o(i9eVar, 0);
                    i4 |= 1;
                    num6 = num6;
                    num7 = num7;
                    i5 = i2;
                    d = d;
                    break;
                case 1:
                    id7 id7Var = (id7) zj7VarArr[i5].getValue();
                    i2 = i5;
                    wh9Var = (wh9) h13VarC.s(i9eVar, i2, id7Var, wh9Var);
                    i4 |= 2;
                    str7 = str7;
                    num6 = num6;
                    num7 = num7;
                    i5 = i2;
                    d = d;
                    break;
                case 2:
                    num = num7;
                    str7 = (String) h13VarC.y(i9eVar, 2, ocg.a, str7);
                    i4 |= 4;
                    num6 = num6;
                    num7 = num;
                    d = d;
                    break;
                case 3:
                    num = num7;
                    num6 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num6);
                    i4 |= 8;
                    num7 = num;
                    d = d;
                    break;
                case 4:
                    d = d;
                    num7 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num7);
                    i4 |= 16;
                    num6 = num6;
                    d = d;
                    break;
                case 5:
                    num6 = num6;
                    num7 = num7;
                    str6 = (String) h13VarC.y(i9eVar, 5, ocg.a, str6);
                    i4 |= 32;
                    num6 = num6;
                    num7 = num7;
                    break;
                case 6:
                    num6 = num6;
                    num7 = num7;
                    num3 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num3);
                    i4 |= 64;
                    num6 = num6;
                    num7 = num7;
                    break;
                case 7:
                    num6 = num6;
                    num7 = num7;
                    str4 = (String) h13VarC.y(i9eVar, 7, ocg.a, str4);
                    i4 |= 128;
                    num6 = num6;
                    num7 = num7;
                    break;
                case 8:
                    num6 = num6;
                    strO = h13VarC.o(i9eVar, 8);
                    i4 |= 256;
                    num6 = num6;
                    break;
                case 9:
                    num6 = num6;
                    num7 = num7;
                    str2 = (String) h13VarC.y(i9eVar, 9, ocg.a, str2);
                    i4 |= 512;
                    num6 = num6;
                    num7 = num7;
                    break;
                case 10:
                    num6 = num6;
                    num7 = num7;
                    num2 = (Integer) h13VarC.y(i9eVar, 10, y47.a, num2);
                    i4 |= 1024;
                    num6 = num6;
                    num7 = num7;
                    break;
                case 11:
                    num6 = num6;
                    num7 = num7;
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i4 |= 2048;
                    num6 = num6;
                    num7 = num7;
                    break;
                case 12:
                    num6 = num6;
                    num7 = num7;
                    d = (Double) h13VarC.y(i9eVar, 12, te4.a, d);
                    i4 |= 4096;
                    num6 = num6;
                    num7 = num7;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    num6 = num6;
                    num7 = num7;
                    str3 = (String) h13VarC.y(i9eVar, 13, ocg.a, str3);
                    i4 |= 8192;
                    num6 = num6;
                    num7 = num7;
                    break;
                case 14:
                    num6 = num6;
                    num7 = num7;
                    num4 = (Integer) h13VarC.y(i9eVar, 14, y47.a, num4);
                    i4 |= 16384;
                    num6 = num6;
                    num7 = num7;
                    break;
                case 15:
                    num5 = (Integer) h13VarC.y(i9eVar, 15, y47.a, num5);
                    i3 = 32768;
                    i4 |= i3;
                    num6 = num6;
                    num7 = num7;
                    break;
                case 16:
                    strO3 = h13VarC.o(i9eVar, 16);
                    i = 65536;
                    i4 |= i;
                    num6 = num6;
                    break;
                case 17:
                    jE = h13VarC.E(i9eVar, 17);
                    i = 131072;
                    i4 |= i;
                    num6 = num6;
                    break;
                case 18:
                    str5 = (String) h13VarC.y(i9eVar, 18, v38.a, str5);
                    i3 = 262144;
                    i4 |= i3;
                    num6 = num6;
                    num7 = num7;
                    break;
                case 19:
                    z2 = h13VarC.z(i9eVar, 19);
                    i = 524288;
                    i4 |= i;
                    num6 = num6;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Integer num8 = num7;
        wh9 wh9Var2 = wh9Var;
        String str8 = str7;
        h13VarC.a(i9eVar);
        return new mj3(i4, strO2, wh9Var2, str8, num6, num8, str6, num3, str4, strO, str2, num2, str, d, str3, num4, num5, strO3, jE, str5, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mj3 mj3Var = (mj3) obj;
        mj3Var.getClass();
        boolean z = mj3Var.t;
        String str = mj3Var.s;
        long j = mj3Var.r;
        Integer num = mj3Var.p;
        Integer num2 = mj3Var.o;
        String str2 = mj3Var.n;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = mj3.u;
        String str3 = mj3Var.a;
        Double d = mj3Var.m;
        String str4 = mj3Var.l;
        Integer num3 = mj3Var.k;
        String str5 = mj3Var.j;
        String str6 = mj3Var.h;
        Integer num4 = mj3Var.g;
        String str7 = mj3Var.f;
        Integer num5 = mj3Var.e;
        Integer num6 = mj3Var.d;
        String str8 = mj3Var.c;
        i13VarC.w(i9eVar, 0, str3);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), mj3Var.b);
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || num6 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num6);
        }
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str6);
        }
        i13VarC.w(i9eVar, 8, mj3Var.i);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 10, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 12, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 14, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 15, y47.a, num);
        }
        i13VarC.w(i9eVar, 16, mj3Var.q);
        if (i13VarC.f(i9eVar) || j != 0) {
            i13VarC.j(i9eVar, 17, j);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 18, v38.a, str);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 19, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
