package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tjh implements sv5 {
    public static final tjh a;
    private static final i9e descriptor;

    static {
        tjh tjhVar = new tjh();
        a = tjhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbMovieDetails", tjhVar, 27);
        zlbVar.l("id", false);
        zlbVar.l("imdb_id", true);
        zlbVar.l("title", false);
        zlbVar.l("original_title", true);
        zlbVar.l("overview", true);
        zlbVar.l("runtime", true);
        zlbVar.l("release_date", true);
        zlbVar.l("vote_average", true);
        zlbVar.l("vote_count", true);
        zlbVar.l("genres", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("backdrop_path", true);
        zlbVar.l("tagline", true);
        zlbVar.l("status", true);
        zlbVar.l("release_dates", true);
        zlbVar.l("credits", true);
        zlbVar.l("images", true);
        zlbVar.l("watch/providers", true);
        zlbVar.l("keywords", true);
        zlbVar.l("production_companies", true);
        zlbVar.l("original_language", true);
        zlbVar.l("origin_country", true);
        zlbVar.l("production_countries", true);
        zlbVar.l("spoken_languages", true);
        zlbVar.l("homepage", true);
        zlbVar.l("budget", true);
        zlbVar.l("revenue", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = vjh.B;
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(y47Var);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(te4.a);
        id7 id7VarC7 = rn3.C(y47Var);
        id7 id7VarC8 = rn3.C((id7) zj7VarArr[9].getValue());
        id7 id7VarC9 = rn3.C(ocgVar);
        id7 id7VarC10 = rn3.C(ocgVar);
        id7 id7VarC11 = rn3.C(ocgVar);
        id7 id7VarC12 = rn3.C(ocgVar);
        id7 id7VarC13 = rn3.C(ylh.a);
        id7 id7VarC14 = rn3.C(xfh.a);
        id7 id7VarC15 = rn3.C(gjh.a);
        id7 id7VarC16 = rn3.C(znh.a);
        id7 id7VarC17 = rn3.C(mjh.a);
        id7 id7VarC18 = rn3.C((id7) zj7VarArr[19].getValue());
        id7 id7VarC19 = rn3.C(ocgVar);
        id7 id7VarC20 = rn3.C((id7) zj7VarArr[21].getValue());
        id7 id7VarC21 = rn3.C((id7) zj7VarArr[22].getValue());
        id7 id7VarC22 = rn3.C((id7) zj7VarArr[23].getValue());
        id7 id7VarC23 = rn3.C(ocgVar);
        hg8 hg8Var = hg8.a;
        return new id7[]{y47Var, id7VarC, ocgVar, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, id7VarC12, id7VarC13, id7VarC14, id7VarC15, id7VarC16, id7VarC17, id7VarC18, id7VarC19, id7VarC20, id7VarC21, id7VarC22, id7VarC23, rn3.C(hg8Var), rn3.C(hg8Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        List list;
        int i;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = vjh.B;
        String str2 = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        Long l = null;
        String str3 = null;
        int i2 = 0;
        Long l2 = null;
        zfh zfhVar = null;
        amh amhVar = null;
        ijh ijhVar = null;
        boh bohVar = null;
        ojh ojhVar = null;
        List list5 = null;
        boolean z = true;
        int iT = 0;
        String strO = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Integer num = null;
        String str7 = null;
        Double d = null;
        Integer num2 = null;
        List list6 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    z = false;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 0:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    iT = h13VarC.t(i9eVar, 0);
                    i2 |= 1;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 1:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 2;
                    str4 = (String) h13VarC.y(i9eVar, 1, ocg.a, str4);
                    str5 = str5;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 2:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 4;
                    strO = h13VarC.o(i9eVar, 2);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 3:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 8;
                    str5 = (String) h13VarC.y(i9eVar, 3, ocg.a, str5);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 4:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 16;
                    str6 = (String) h13VarC.y(i9eVar, 4, ocg.a, str6);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 5:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 32;
                    num = (Integer) h13VarC.y(i9eVar, 5, y47.a, num);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 6:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 64;
                    str7 = (String) h13VarC.y(i9eVar, 6, ocg.a, str7);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 7:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 128;
                    d = (Double) h13VarC.y(i9eVar, 7, te4.a, d);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 8:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 256;
                    num2 = (Integer) h13VarC.y(i9eVar, 8, y47.a, num2);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 9:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 512;
                    list6 = (List) h13VarC.y(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list6);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 10:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 1024;
                    str8 = (String) h13VarC.y(i9eVar, 10, ocg.a, str8);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 11:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 2048;
                    str9 = (String) h13VarC.y(i9eVar, 11, ocg.a, str9);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 12:
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    i2 |= 4096;
                    str10 = (String) h13VarC.y(i9eVar, 12, ocg.a, str10);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str = str2;
                    amhVar = amhVar;
                    list = list2;
                    i2 |= 8192;
                    str11 = (String) h13VarC.y(i9eVar, 13, ocg.a, str11);
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 14:
                    str = str2;
                    amhVar = (amh) h13VarC.y(i9eVar, 14, ylh.a, amhVar);
                    i2 |= 16384;
                    list = list2;
                    list2 = list;
                    str2 = str;
                    break;
                case 15:
                    zfhVar = (zfh) h13VarC.y(i9eVar, 15, xfh.a, zfhVar);
                    i = 32768;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 16:
                    ijhVar = (ijh) h13VarC.y(i9eVar, 16, gjh.a, ijhVar);
                    i = 65536;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 17:
                    bohVar = (boh) h13VarC.y(i9eVar, 17, znh.a, bohVar);
                    i = 131072;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 18:
                    ojhVar = (ojh) h13VarC.y(i9eVar, 18, mjh.a, ojhVar);
                    i = 262144;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 19:
                    list5 = (List) h13VarC.y(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list5);
                    i = 524288;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 20:
                    str3 = (String) h13VarC.y(i9eVar, 20, ocg.a, str3);
                    i = 1048576;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 21:
                    list4 = (List) h13VarC.y(i9eVar, 21, (id7) zj7VarArr[21].getValue(), list4);
                    i = 2097152;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 22:
                    list3 = (List) h13VarC.y(i9eVar, 22, (id7) zj7VarArr[22].getValue(), list3);
                    i = 4194304;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 23:
                    list2 = (List) h13VarC.y(i9eVar, 23, (id7) zj7VarArr[23].getValue(), list2);
                    i = 8388608;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 24:
                    str2 = (String) h13VarC.y(i9eVar, 24, ocg.a, str2);
                    i = 16777216;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 25:
                    l = (Long) h13VarC.y(i9eVar, 25, hg8.a, l);
                    i = 33554432;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                case 26:
                    l2 = (Long) h13VarC.y(i9eVar, 26, hg8.a, l2);
                    i = 67108864;
                    i2 |= i;
                    str = str2;
                    list = list2;
                    amhVar = amhVar;
                    list2 = list;
                    str2 = str;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        List list7 = list2;
        amh amhVar2 = amhVar;
        String str12 = str4;
        String str13 = str5;
        h13VarC.a(i9eVar);
        return new vjh(i2, iT, str12, strO, str13, str6, num, str7, d, num2, list6, str8, str9, str10, str11, amhVar2, zfhVar, ijhVar, bohVar, ojhVar, list5, str3, list4, list3, list7, str2, l, l2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vjh vjhVar = (vjh) obj;
        vjhVar.getClass();
        Long l = vjhVar.A;
        Long l2 = vjhVar.z;
        String str = vjhVar.y;
        List list = vjhVar.x;
        List list2 = vjhVar.w;
        List list3 = vjhVar.v;
        String str2 = vjhVar.u;
        List list4 = vjhVar.t;
        ojh ojhVar = vjhVar.s;
        boh bohVar = vjhVar.r;
        ijh ijhVar = vjhVar.q;
        zfh zfhVar = vjhVar.p;
        amh amhVar = vjhVar.o;
        String str3 = vjhVar.n;
        String str4 = vjhVar.m;
        String str5 = vjhVar.l;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = vjh.B;
        int i = vjhVar.a;
        String str6 = vjhVar.k;
        List list5 = vjhVar.j;
        Integer num = vjhVar.i;
        Double d = vjhVar.h;
        String str7 = vjhVar.g;
        Integer num2 = vjhVar.f;
        String str8 = vjhVar.e;
        String str9 = vjhVar.d;
        String str10 = vjhVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str10);
        }
        i13VarC.w(i9eVar, 2, vjhVar.c);
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 7, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 8, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || list5 != null) {
            i13VarC.z(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list5);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || amhVar != null) {
            i13VarC.z(i9eVar, 14, ylh.a, amhVar);
        }
        if (i13VarC.f(i9eVar) || zfhVar != null) {
            i13VarC.z(i9eVar, 15, xfh.a, zfhVar);
        }
        if (i13VarC.f(i9eVar) || ijhVar != null) {
            i13VarC.z(i9eVar, 16, gjh.a, ijhVar);
        }
        if (i13VarC.f(i9eVar) || bohVar != null) {
            i13VarC.z(i9eVar, 17, znh.a, bohVar);
        }
        if (i13VarC.f(i9eVar) || ojhVar != null) {
            i13VarC.z(i9eVar, 18, mjh.a, ojhVar);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 20, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 21, (id7) zj7VarArr[21].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 22, (id7) zj7VarArr[22].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 23, (id7) zj7VarArr[23].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 24, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 25, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 26, hg8.a, l);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
