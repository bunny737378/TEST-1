package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c4f implements sv5 {
    public static final c4f a;
    private static final i9e descriptor;

    static {
        c4f c4fVar = new c4f();
        a = c4fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklAnimeDetailDto", c4fVar, 27);
        zlbVar.l("title", false);
        zlbVar.l("type", true);
        zlbVar.l("en_title", true);
        zlbVar.l("year", true);
        zlbVar.l("first_aired", true);
        zlbVar.l("last_aired", true);
        zlbVar.l("status", true);
        zlbVar.l("status_additional", true);
        zlbVar.l("network", true);
        zlbVar.l("runtime", true);
        zlbVar.l("total_episodes", true);
        zlbVar.l("anime_type", true);
        zlbVar.l("certification", true);
        zlbVar.l("country", true);
        zlbVar.l("studios", true);
        zlbVar.l("airs", true);
        zlbVar.l("overview", true);
        zlbVar.l("genres", true);
        zlbVar.l("poster", true);
        zlbVar.l("fanart", true);
        zlbVar.l("trailers", true);
        zlbVar.l("ratings", true);
        zlbVar.l("ids", false);
        zlbVar.l("mapped_tvdb_seasons", true);
        zlbVar.l("seasons", true);
        zlbVar.l("relations", true);
        zlbVar.l("users_recommendations", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = e4f.B;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[14].getValue()), rn3.C(s3f.a), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[17].getValue()), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[20].getValue()), rn3.C(gqf.a), vaf.a, rn3.C((id7) zj7VarArr[23].getValue()), rn3.C((id7) zj7VarArr[24].getValue()), rn3.C((id7) zj7VarArr[25].getValue()), zj7VarArr[26].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        List list;
        List list2;
        int i;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = e4f.B;
        List list3 = null;
        List list4 = null;
        xaf xafVar = null;
        iqf iqfVar = null;
        List list5 = null;
        List list6 = null;
        int i2 = 0;
        List list7 = null;
        List list8 = null;
        u3f u3fVar = null;
        String str = null;
        List list9 = null;
        String str2 = null;
        String str3 = null;
        boolean z = true;
        String strO = null;
        String str4 = null;
        String str5 = null;
        Integer num = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        Integer num2 = null;
        Integer num3 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    z = false;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 0:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    strO = h13VarC.o(i9eVar, 0);
                    i2 |= 1;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 1:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 2;
                    str4 = (String) h13VarC.y(i9eVar, 1, ocg.a, str4);
                    str5 = str5;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 2:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 4;
                    str5 = (String) h13VarC.y(i9eVar, 2, ocg.a, str5);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 3:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 8;
                    num = (Integer) h13VarC.y(i9eVar, 3, y47.a, num);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 4:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 16;
                    str6 = (String) h13VarC.y(i9eVar, 4, ocg.a, str6);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 5:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 32;
                    str7 = (String) h13VarC.y(i9eVar, 5, ocg.a, str7);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 6:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 64;
                    str8 = (String) h13VarC.y(i9eVar, 6, ocg.a, str8);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 7:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 128;
                    str9 = (String) h13VarC.y(i9eVar, 7, ocg.a, str9);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 8:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 256;
                    str10 = (String) h13VarC.y(i9eVar, 8, ocg.a, str10);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 9:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 512;
                    num2 = (Integer) h13VarC.y(i9eVar, 9, y47.a, num2);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 10:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 1024;
                    num3 = (Integer) h13VarC.y(i9eVar, 10, y47.a, num3);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 11:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 2048;
                    str11 = (String) h13VarC.y(i9eVar, 11, ocg.a, str11);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 12:
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    i2 |= 4096;
                    str12 = (String) h13VarC.y(i9eVar, 12, ocg.a, str12);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    list = list3;
                    list8 = list8;
                    list2 = list4;
                    i2 |= 8192;
                    str13 = (String) h13VarC.y(i9eVar, 13, ocg.a, str13);
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 14:
                    list = list3;
                    list8 = (List) h13VarC.y(i9eVar, 14, (id7) zj7VarArr[14].getValue(), list8);
                    i2 |= 16384;
                    list2 = list4;
                    list4 = list2;
                    list3 = list;
                    break;
                case 15:
                    u3fVar = (u3f) h13VarC.y(i9eVar, 15, s3f.a, u3fVar);
                    i = 32768;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 16:
                    str = (String) h13VarC.y(i9eVar, 16, ocg.a, str);
                    i = 65536;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 17:
                    list9 = (List) h13VarC.y(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list9);
                    i = 131072;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 18:
                    str2 = (String) h13VarC.y(i9eVar, 18, ocg.a, str2);
                    i = 262144;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 19:
                    str3 = (String) h13VarC.y(i9eVar, 19, ocg.a, str3);
                    i = 524288;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 20:
                    list6 = (List) h13VarC.y(i9eVar, 20, (id7) zj7VarArr[20].getValue(), list6);
                    i = 1048576;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 21:
                    iqfVar = (iqf) h13VarC.y(i9eVar, 21, gqf.a, iqfVar);
                    i = 2097152;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 22:
                    xafVar = (xaf) h13VarC.s(i9eVar, 22, vaf.a, xafVar);
                    i = 4194304;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 23:
                    list4 = (List) h13VarC.y(i9eVar, 23, (id7) zj7VarArr[23].getValue(), list4);
                    i = 8388608;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 24:
                    list3 = (List) h13VarC.y(i9eVar, 24, (id7) zj7VarArr[24].getValue(), list3);
                    i = 16777216;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 25:
                    list5 = (List) h13VarC.y(i9eVar, 25, (id7) zj7VarArr[25].getValue(), list5);
                    i = 33554432;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                case 26:
                    list7 = (List) h13VarC.s(i9eVar, 26, (id7) zj7VarArr[26].getValue(), list7);
                    i = 67108864;
                    i2 |= i;
                    list = list3;
                    list2 = list4;
                    list8 = list8;
                    list4 = list2;
                    list3 = list;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        List list10 = list4;
        List list11 = list8;
        String str14 = str4;
        String str15 = str5;
        h13VarC.a(i9eVar);
        Integer num4 = num2;
        String str16 = str3;
        return new e4f(i2, strO, str14, str15, num, str6, str7, str8, str9, str10, num4, num3, str11, str12, str13, list11, u3fVar, str, list9, str2, str16, list6, iqfVar, xafVar, list10, list3, list5, list7);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        List list;
        e4f e4fVar = (e4f) obj;
        e4fVar.getClass();
        List list2 = e4fVar.A;
        List list3 = e4fVar.z;
        List list4 = e4fVar.y;
        List list5 = e4fVar.x;
        iqf iqfVar = e4fVar.v;
        List list6 = e4fVar.u;
        String str = e4fVar.t;
        String str2 = e4fVar.s;
        List list7 = e4fVar.r;
        String str3 = e4fVar.q;
        u3f u3fVar = e4fVar.p;
        List list8 = e4fVar.o;
        String str4 = e4fVar.n;
        String str5 = e4fVar.m;
        String str6 = e4fVar.l;
        Integer num = e4fVar.k;
        Integer num2 = e4fVar.j;
        String str7 = e4fVar.i;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = e4f.B;
        String str8 = e4fVar.a;
        String str9 = e4fVar.h;
        String str10 = e4fVar.g;
        String str11 = e4fVar.f;
        String str12 = e4fVar.e;
        Integer num3 = e4fVar.d;
        String str13 = e4fVar.c;
        String str14 = e4fVar.b;
        i13VarC.w(i9eVar, 0, str8);
        if (i13VarC.f(i9eVar) || str14 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str14);
        }
        if (i13VarC.f(i9eVar) || str13 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str13);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || str12 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str12);
        }
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 9, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 10, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || list8 != null) {
            i13VarC.z(i9eVar, 14, (id7) zj7VarArr[14].getValue(), list8);
        }
        if (i13VarC.f(i9eVar) || u3fVar != null) {
            i13VarC.z(i9eVar, 15, s3f.a, u3fVar);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 16, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || list7 != null) {
            i13VarC.z(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list7);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 18, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 19, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list6 != null) {
            i13VarC.z(i9eVar, 20, (id7) zj7VarArr[20].getValue(), list6);
        }
        if (i13VarC.f(i9eVar) || iqfVar != null) {
            i13VarC.z(i9eVar, 21, gqf.a, iqfVar);
        }
        i13VarC.o(i9eVar, 22, vaf.a, e4fVar.w);
        if (i13VarC.f(i9eVar) || list5 != null) {
            i13VarC.z(i9eVar, 23, (id7) zj7VarArr[23].getValue(), list5);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 24, (id7) zj7VarArr[24].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 25, (id7) zj7VarArr[25].getValue(), list3);
        }
        if (!i13VarC.f(i9eVar)) {
            list = list2;
            if (!e77.i(list, mp4.q)) {
            }
            i13VarC.a(i9eVar);
        }
        list = list2;
        i13VarC.o(i9eVar, 26, (id7) zj7VarArr[26].getValue(), list);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
