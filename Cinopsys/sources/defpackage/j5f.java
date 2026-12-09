package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j5f implements sv5 {
    public static final j5f a;
    private static final i9e descriptor;

    static {
        j5f j5fVar = new j5f();
        a = j5fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.cdn.SimklCalendarV2Metadata", j5fVar, 21);
        zlbVar.l("title", true);
        zlbVar.l("title_romaji", true);
        zlbVar.l("url", true);
        zlbVar.l("poster", true);
        zlbVar.l("fanart", true);
        zlbVar.l("ids", true);
        zlbVar.l("release_date", true);
        zlbVar.l("rank", true);
        zlbVar.l("watched", true);
        zlbVar.l("plan_to_watch", true);
        zlbVar.l("ratings", true);
        zlbVar.l("country", true);
        zlbVar.l("original_language", true);
        zlbVar.l("runtime", true);
        zlbVar.l("status", true);
        zlbVar.l("total_episodes", true);
        zlbVar.l("anime_type", true);
        zlbVar.l("network", true);
        zlbVar.l("dvd_date", true);
        zlbVar.l("genres", true);
        zlbVar.l("trailer", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = l5f.v;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(vaf.a);
        id7 id7VarC7 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(gqf.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[19].getValue()), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        Integer num;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = l5f.v;
        String str2 = null;
        iqf iqfVar = null;
        Integer num2 = null;
        Integer num3 = null;
        String str3 = null;
        String str4 = null;
        int i2 = 0;
        String str5 = null;
        String str6 = null;
        Integer num4 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        List list = null;
        boolean z = true;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        xaf xafVar = null;
        String str15 = null;
        Integer num5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str10;
                    z = false;
                    iqfVar = iqfVar;
                    num3 = num3;
                    str10 = str;
                    str2 = str2;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str10);
                    i2 |= 1;
                    iqfVar = iqfVar;
                    num3 = num3;
                    num2 = num2;
                    str10 = str;
                    str2 = str2;
                    break;
                case 1:
                    num = num3;
                    str11 = (String) h13VarC.y(i9eVar, 1, ocg.a, str11);
                    i2 |= 2;
                    str12 = str12;
                    num3 = num;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 2:
                    num = num3;
                    str12 = (String) h13VarC.y(i9eVar, 2, ocg.a, str12);
                    i2 |= 4;
                    num3 = num;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 3:
                    num = num3;
                    str13 = (String) h13VarC.y(i9eVar, 3, ocg.a, str13);
                    i2 |= 8;
                    num3 = num;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 4:
                    num = num3;
                    str14 = (String) h13VarC.y(i9eVar, 4, ocg.a, str14);
                    i2 |= 16;
                    num3 = num;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 5:
                    num = num3;
                    xafVar = (xaf) h13VarC.y(i9eVar, 5, vaf.a, xafVar);
                    i2 |= 32;
                    num3 = num;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 6:
                    num = num3;
                    str15 = (String) h13VarC.y(i9eVar, 6, ocg.a, str15);
                    i2 |= 64;
                    num3 = num;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 7:
                    num = num3;
                    num5 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num5);
                    i2 |= 128;
                    num3 = num;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 8:
                    str2 = str2;
                    num2 = num2;
                    num3 = (Integer) h13VarC.y(i9eVar, 8, y47.a, num3);
                    i2 |= 256;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 9:
                    str2 = str2;
                    num2 = (Integer) h13VarC.y(i9eVar, 9, y47.a, num2);
                    i2 |= 512;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 10:
                    num2 = num2;
                    num3 = num3;
                    iqfVar = (iqf) h13VarC.y(i9eVar, 10, gqf.a, iqfVar);
                    i2 |= 1024;
                    num3 = num3;
                    num2 = num2;
                    break;
                case 11:
                    num2 = num2;
                    num3 = num3;
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i2 |= 2048;
                    num3 = num3;
                    num2 = num2;
                    break;
                case 12:
                    num2 = num2;
                    num3 = num3;
                    str3 = (String) h13VarC.y(i9eVar, 12, ocg.a, str3);
                    i2 |= 4096;
                    num3 = num3;
                    num2 = num2;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    num2 = num2;
                    num3 = num3;
                    str5 = (String) h13VarC.y(i9eVar, 13, ocg.a, str5);
                    i2 |= 8192;
                    num3 = num3;
                    num2 = num2;
                    break;
                case 14:
                    num2 = num2;
                    num3 = num3;
                    str6 = (String) h13VarC.y(i9eVar, 14, ocg.a, str6);
                    i2 |= 16384;
                    num3 = num3;
                    num2 = num2;
                    break;
                case 15:
                    num4 = (Integer) h13VarC.y(i9eVar, 15, y47.a, num4);
                    i = 32768;
                    i2 |= i;
                    num3 = num3;
                    num2 = num2;
                    break;
                case 16:
                    str7 = (String) h13VarC.y(i9eVar, 16, ocg.a, str7);
                    i = 65536;
                    i2 |= i;
                    num3 = num3;
                    num2 = num2;
                    break;
                case 17:
                    str8 = (String) h13VarC.y(i9eVar, 17, ocg.a, str8);
                    i = 131072;
                    i2 |= i;
                    num3 = num3;
                    num2 = num2;
                    break;
                case 18:
                    str9 = (String) h13VarC.y(i9eVar, 18, ocg.a, str9);
                    i = 262144;
                    i2 |= i;
                    num3 = num3;
                    num2 = num2;
                    break;
                case 19:
                    list = (List) h13VarC.y(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list);
                    i = 524288;
                    i2 |= i;
                    num3 = num3;
                    num2 = num2;
                    break;
                case 20:
                    str4 = (String) h13VarC.y(i9eVar, 20, ocg.a, str4);
                    i = 1048576;
                    i2 |= i;
                    num3 = num3;
                    num2 = num2;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str16 = str2;
        Integer num6 = num3;
        String str17 = str10;
        String str18 = str11;
        String str19 = str12;
        h13VarC.a(i9eVar);
        List list2 = list;
        return new l5f(i2, str17, str18, str19, str13, str14, xafVar, str15, num5, num6, num2, iqfVar, str16, str3, str5, str6, num4, str7, str8, str9, list2, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        l5f l5fVar = (l5f) obj;
        l5fVar.getClass();
        String str = l5fVar.u;
        List list = l5fVar.t;
        String str2 = l5fVar.s;
        String str3 = l5fVar.r;
        String str4 = l5fVar.q;
        Integer num = l5fVar.p;
        String str5 = l5fVar.o;
        String str6 = l5fVar.n;
        String str7 = l5fVar.m;
        String str8 = l5fVar.l;
        iqf iqfVar = l5fVar.k;
        Integer num2 = l5fVar.j;
        Integer num3 = l5fVar.i;
        Integer num4 = l5fVar.h;
        String str9 = l5fVar.g;
        xaf xafVar = l5fVar.f;
        String str10 = l5fVar.e;
        String str11 = l5fVar.d;
        String str12 = l5fVar.c;
        String str13 = l5fVar.b;
        String str14 = l5fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = l5f.v;
        if (i13VarC.f(i9eVar) || str14 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str14);
        }
        if (i13VarC.f(i9eVar) || str13 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str13);
        }
        if (i13VarC.f(i9eVar) || str12 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str12);
        }
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || xafVar != null) {
            i13VarC.z(i9eVar, 5, vaf.a, xafVar);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 8, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 9, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || iqfVar != null) {
            i13VarC.z(i9eVar, 10, gqf.a, iqfVar);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != 0) {
            i13VarC.z(i9eVar, 12, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != 0) {
            i13VarC.z(i9eVar, 13, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 15, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 16, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 17, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 18, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 20, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
