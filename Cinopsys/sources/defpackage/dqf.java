package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dqf implements sv5 {
    public static final dqf a;
    private static final i9e descriptor;

    static {
        dqf dqfVar = new dqf();
        a = dqfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklTrendingItem", dqfVar, 24);
        zlbVar.l("title", false);
        zlbVar.l("title_romaji", true);
        zlbVar.l("year", true);
        zlbVar.l("poster", true);
        zlbVar.l("fanart", true);
        zlbVar.l("ratings", true);
        zlbVar.l("ids", false);
        zlbVar.l("type", true);
        zlbVar.l("anime_type", true);
        zlbVar.l("overview", true);
        zlbVar.l("genres", true);
        zlbVar.l("release_date", true);
        zlbVar.l("network", true);
        zlbVar.l("total_episodes", true);
        zlbVar.l("runtime", true);
        zlbVar.l("country", true);
        zlbVar.l("status", true);
        zlbVar.l("rank", true);
        zlbVar.l("plan_to_watch", true);
        zlbVar.l("watched", true);
        zlbVar.l("theater", true);
        zlbVar.l("dvd_date", true);
        zlbVar.l("metadata", true);
        zlbVar.l("trailer", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = fqf.y;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, id7VarC, rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(gqf.a), vaf.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[10].getValue()), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = fqf.y;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        int i2 = 0;
        Integer num = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        Integer num2 = null;
        Integer num3 = null;
        Integer num4 = null;
        boolean z = true;
        String strO = null;
        String str11 = null;
        Integer num5 = null;
        String str12 = null;
        String str13 = null;
        iqf iqfVar = null;
        xaf xafVar = null;
        String str14 = null;
        String str15 = null;
        String str16 = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str2;
                    z = false;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 0:
                    str = str2;
                    strO = h13VarC.o(i9eVar, 0);
                    i2 |= 1;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 1:
                    str = str2;
                    str11 = (String) h13VarC.y(i9eVar, 1, ocg.a, str11);
                    i2 |= 2;
                    num5 = num5;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 2:
                    str = str2;
                    num5 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num5);
                    i2 |= 4;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 3:
                    str = str2;
                    str12 = (String) h13VarC.y(i9eVar, 3, ocg.a, str12);
                    i2 |= 8;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 4:
                    str = str2;
                    str13 = (String) h13VarC.y(i9eVar, 4, ocg.a, str13);
                    i2 |= 16;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 5:
                    str = str2;
                    iqfVar = (iqf) h13VarC.y(i9eVar, 5, gqf.a, iqfVar);
                    i2 |= 32;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 6:
                    str = str2;
                    xafVar = (xaf) h13VarC.s(i9eVar, 6, vaf.a, xafVar);
                    i2 |= 64;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 7:
                    str = str2;
                    str14 = (String) h13VarC.y(i9eVar, 7, ocg.a, str14);
                    i2 |= 128;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 8:
                    str = str2;
                    str15 = (String) h13VarC.y(i9eVar, 8, ocg.a, str15);
                    i2 |= 256;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 9:
                    str = str2;
                    str16 = (String) h13VarC.y(i9eVar, 9, ocg.a, str16);
                    i2 |= 512;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 10:
                    str = str2;
                    list = (List) h13VarC.y(i9eVar, 10, (id7) zj7VarArr[10].getValue(), list);
                    i2 |= 1024;
                    str2 = str;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 11:
                    str3 = str3;
                    str6 = str6;
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i2 |= 2048;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 12:
                    str3 = str3;
                    str6 = (String) h13VarC.y(i9eVar, 12, ocg.a, str6);
                    i2 |= 4096;
                    str2 = str2;
                    str3 = str3;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str2 = str2;
                    str6 = str6;
                    num = (Integer) h13VarC.y(i9eVar, 13, y47.a, num);
                    i2 |= 8192;
                    str2 = str2;
                    str6 = str6;
                    break;
                case 14:
                    str2 = str2;
                    str6 = str6;
                    str8 = (String) h13VarC.y(i9eVar, 14, ocg.a, str8);
                    i2 |= 16384;
                    str2 = str2;
                    str6 = str6;
                    break;
                case 15:
                    str9 = (String) h13VarC.y(i9eVar, 15, ocg.a, str9);
                    i = 32768;
                    i2 |= i;
                    str2 = str2;
                    str6 = str6;
                    break;
                case 16:
                    str10 = (String) h13VarC.y(i9eVar, 16, ocg.a, str10);
                    i = 65536;
                    i2 |= i;
                    str2 = str2;
                    str6 = str6;
                    break;
                case 17:
                    num2 = (Integer) h13VarC.y(i9eVar, 17, y47.a, num2);
                    i = 131072;
                    i2 |= i;
                    str2 = str2;
                    str6 = str6;
                    break;
                case 18:
                    num3 = (Integer) h13VarC.y(i9eVar, 18, y47.a, num3);
                    i = 262144;
                    i2 |= i;
                    str2 = str2;
                    str6 = str6;
                    break;
                case 19:
                    num4 = (Integer) h13VarC.y(i9eVar, 19, y47.a, num4);
                    i = 524288;
                    i2 |= i;
                    str2 = str2;
                    str6 = str6;
                    break;
                case 20:
                    str7 = (String) h13VarC.y(i9eVar, 20, ocg.a, str7);
                    i = 1048576;
                    i2 |= i;
                    str2 = str2;
                    str6 = str6;
                    break;
                case 21:
                    str5 = (String) h13VarC.y(i9eVar, 21, ocg.a, str5);
                    i = 2097152;
                    i2 |= i;
                    str2 = str2;
                    str6 = str6;
                    break;
                case 22:
                    str4 = (String) h13VarC.y(i9eVar, 22, ocg.a, str4);
                    i = 4194304;
                    i2 |= i;
                    str2 = str2;
                    str6 = str6;
                    break;
                case 23:
                    str3 = (String) h13VarC.y(i9eVar, 23, ocg.a, str3);
                    i = 8388608;
                    i2 |= i;
                    str2 = str2;
                    str6 = str6;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str17 = str3;
        String str18 = str6;
        String str19 = str11;
        Integer num6 = num5;
        h13VarC.a(i9eVar);
        String str20 = str16;
        Integer num7 = num4;
        xaf xafVar2 = xafVar;
        String str21 = str10;
        return new fqf(i2, strO, str19, num6, str12, str13, iqfVar, xafVar2, str14, str15, str20, list, str2, str18, num, str8, str9, str21, num2, num3, num7, str7, str5, str4, str17);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fqf fqfVar = (fqf) obj;
        fqfVar.getClass();
        String str = fqfVar.x;
        String str2 = fqfVar.w;
        String str3 = fqfVar.v;
        String str4 = fqfVar.u;
        Integer num = fqfVar.t;
        Integer num2 = fqfVar.s;
        Integer num3 = fqfVar.r;
        String str5 = fqfVar.q;
        String str6 = fqfVar.p;
        String str7 = fqfVar.o;
        Integer num4 = fqfVar.n;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = fqf.y;
        String str8 = fqfVar.a;
        String str9 = fqfVar.m;
        String str10 = fqfVar.l;
        List list = fqfVar.k;
        String str11 = fqfVar.j;
        String str12 = fqfVar.i;
        String str13 = fqfVar.h;
        iqf iqfVar = fqfVar.f;
        String str14 = fqfVar.e;
        String str15 = fqfVar.d;
        Integer num5 = fqfVar.c;
        String str16 = fqfVar.b;
        i13VarC.w(i9eVar, 0, str8);
        if (i13VarC.f(i9eVar) || str16 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str16);
        }
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || str15 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str15);
        }
        if (i13VarC.f(i9eVar) || str14 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str14);
        }
        if (i13VarC.f(i9eVar) || iqfVar != null) {
            i13VarC.z(i9eVar, 5, gqf.a, iqfVar);
        }
        i13VarC.o(i9eVar, 6, vaf.a, fqfVar.g);
        if (i13VarC.f(i9eVar) || str13 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str13);
        }
        if (i13VarC.f(i9eVar) || str12 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str12);
        }
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 10, (id7) zj7VarArr[10].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 13, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 15, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 16, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 17, y47.a, num3);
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
