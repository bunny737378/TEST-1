package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fai implements sv5 {
    public static final fai a;
    private static final i9e descriptor;

    static {
        fai faiVar = new fai();
        a = faiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktShow", faiVar, 27);
        zlbVar.l("title", false);
        zlbVar.l("year", true);
        zlbVar.l("ids", false);
        zlbVar.l("tagline", true);
        zlbVar.l("overview", true);
        zlbVar.l("runtime", true);
        zlbVar.l("country", true);
        zlbVar.l("trailer", true);
        zlbVar.l("homepage", true);
        zlbVar.l("status", true);
        zlbVar.l("rating", true);
        zlbVar.l("votes", true);
        zlbVar.l("comment_count", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("language", true);
        zlbVar.l("languages", true);
        zlbVar.l("available_translations", true);
        zlbVar.l("genres", true);
        zlbVar.l("subgenres", true);
        zlbVar.l("original_title", true);
        zlbVar.l("images", true);
        zlbVar.l("colors", true);
        zlbVar.l("first_aired", true);
        zlbVar.l("aired_episodes", true);
        zlbVar.l("certification", true);
        zlbVar.l("airs", true);
        zlbVar.l("network", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = hai.C;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, rn3.C(y47Var), wyh.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(te4.a), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[15].getValue()), rn3.C((id7) zj7VarArr[16].getValue()), rn3.C((id7) zj7VarArr[17].getValue()), rn3.C((id7) zj7VarArr[18].getValue()), rn3.C(ocgVar), rn3.C(zyh.a), rn3.C(tth.a), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ath.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        Integer num;
        int i;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = hai.C;
        String str2 = null;
        Integer num2 = null;
        String str3 = null;
        vth vthVar = null;
        cth cthVar = null;
        bzh bzhVar = null;
        int i2 = 0;
        String str4 = null;
        String str5 = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        String str6 = null;
        boolean z = true;
        String strO = null;
        Integer num3 = null;
        yyh yyhVar = null;
        String str7 = null;
        String str8 = null;
        Integer num4 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        Double d = null;
        Integer num5 = null;
        Integer num6 = null;
        String str13 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    z = false;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 0:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    strO = h13VarC.o(i9eVar, 0);
                    i2 |= 1;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 1:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 2;
                    num3 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num3);
                    yyhVar = yyhVar;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 2:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 4;
                    yyhVar = (yyh) h13VarC.s(i9eVar, 2, wyh.a, yyhVar);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 3:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 8;
                    str7 = (String) h13VarC.y(i9eVar, 3, ocg.a, str7);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 4:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 16;
                    str8 = (String) h13VarC.y(i9eVar, 4, ocg.a, str8);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 5:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 32;
                    num4 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num4);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 6:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 64;
                    str9 = (String) h13VarC.y(i9eVar, 6, ocg.a, str9);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 7:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 128;
                    str10 = (String) h13VarC.y(i9eVar, 7, ocg.a, str10);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 8:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 256;
                    str11 = (String) h13VarC.y(i9eVar, 8, ocg.a, str11);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 9:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 512;
                    str12 = (String) h13VarC.y(i9eVar, 9, ocg.a, str12);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 10:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 1024;
                    d = (Double) h13VarC.y(i9eVar, 10, te4.a, d);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 11:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 2048;
                    num5 = (Integer) h13VarC.y(i9eVar, 11, y47.a, num5);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 12:
                    str = str2;
                    num = num2;
                    str5 = str5;
                    i2 |= 4096;
                    num6 = (Integer) h13VarC.y(i9eVar, 12, y47.a, num6);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str = str2;
                    str5 = str5;
                    num = num2;
                    i2 |= 8192;
                    str13 = (String) h13VarC.y(i9eVar, 13, ocg.a, str13);
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 14:
                    str = str2;
                    str5 = (String) h13VarC.y(i9eVar, 14, ocg.a, str5);
                    i2 |= 16384;
                    num = num2;
                    num2 = num;
                    str2 = str;
                    break;
                case 15:
                    list = (List) h13VarC.y(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list);
                    i = 32768;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 16:
                    list2 = (List) h13VarC.y(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list2);
                    i = 65536;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 17:
                    list3 = (List) h13VarC.y(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list3);
                    i = 131072;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 18:
                    list4 = (List) h13VarC.y(i9eVar, 18, (id7) zj7VarArr[18].getValue(), list4);
                    i = 262144;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 19:
                    str6 = (String) h13VarC.y(i9eVar, 19, ocg.a, str6);
                    i = 524288;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 20:
                    bzhVar = (bzh) h13VarC.y(i9eVar, 20, zyh.a, bzhVar);
                    i = 1048576;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 21:
                    vthVar = (vth) h13VarC.y(i9eVar, 21, tth.a, vthVar);
                    i = 2097152;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 22:
                    str3 = (String) h13VarC.y(i9eVar, 22, ocg.a, str3);
                    i = 4194304;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 23:
                    num2 = (Integer) h13VarC.y(i9eVar, 23, y47.a, num2);
                    i = 8388608;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 24:
                    str2 = (String) h13VarC.y(i9eVar, 24, ocg.a, str2);
                    i = 16777216;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 25:
                    cthVar = (cth) h13VarC.y(i9eVar, 25, ath.a, cthVar);
                    i = 33554432;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                case 26:
                    str4 = (String) h13VarC.y(i9eVar, 26, ocg.a, str4);
                    i = 67108864;
                    i2 |= i;
                    str = str2;
                    num = num2;
                    str5 = str5;
                    num2 = num;
                    str2 = str;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Integer num7 = num2;
        String str14 = str5;
        Integer num8 = num3;
        yyh yyhVar2 = yyhVar;
        h13VarC.a(i9eVar);
        String str15 = str12;
        String str16 = str6;
        return new hai(i2, strO, num8, yyhVar2, str7, str8, num4, str9, str10, str11, str15, d, num5, num6, str13, str14, list, list2, list3, list4, str16, bzhVar, vthVar, str3, num7, str2, cthVar, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        hai haiVar = (hai) obj;
        haiVar.getClass();
        String str = haiVar.A;
        cth cthVar = haiVar.z;
        String str2 = haiVar.y;
        Integer num = haiVar.x;
        String str3 = haiVar.w;
        vth vthVar = haiVar.v;
        bzh bzhVar = haiVar.u;
        String str4 = haiVar.t;
        List list = haiVar.s;
        List list2 = haiVar.r;
        List list3 = haiVar.q;
        List list4 = haiVar.p;
        String str5 = haiVar.o;
        String str6 = haiVar.n;
        Integer num2 = haiVar.m;
        Integer num3 = haiVar.l;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = hai.C;
        String str7 = haiVar.a;
        Double d = haiVar.k;
        String str8 = haiVar.j;
        String str9 = haiVar.i;
        String str10 = haiVar.h;
        String str11 = haiVar.g;
        Integer num4 = haiVar.f;
        String str12 = haiVar.e;
        String str13 = haiVar.d;
        Integer num5 = haiVar.b;
        i13VarC.w(i9eVar, 0, str7);
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num5);
        }
        i13VarC.o(i9eVar, 2, wyh.a, haiVar.c);
        if (i13VarC.f(i9eVar) || str13 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str13);
        }
        if (i13VarC.f(i9eVar) || str12 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str12);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 10, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 11, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 12, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 18, (id7) zj7VarArr[18].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 19, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || bzhVar != null) {
            i13VarC.z(i9eVar, 20, zyh.a, bzhVar);
        }
        if (i13VarC.f(i9eVar) || vthVar != null) {
            i13VarC.z(i9eVar, 21, tth.a, vthVar);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 22, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 23, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 24, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || cthVar != null) {
            i13VarC.z(i9eVar, 25, ath.a, cthVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 26, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
