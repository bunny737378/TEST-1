package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ikh implements sv5 {
    public static final ikh a;
    private static final i9e descriptor;

    static {
        ikh ikhVar = new ikh();
        a = ikhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbPersonCastCredit", ikhVar, 18);
        zlbVar.l("id", false);
        zlbVar.l("media_type", false);
        zlbVar.l("title", true);
        zlbVar.l("name", true);
        zlbVar.l("original_title", true);
        zlbVar.l("original_name", true);
        zlbVar.l("character", true);
        zlbVar.l("release_date", true);
        zlbVar.l("first_air_date", true);
        zlbVar.l("first_credit_air_date", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("episode_count", true);
        zlbVar.l("order", true);
        zlbVar.l("vote_average", true);
        zlbVar.l("vote_count", true);
        zlbVar.l("popularity", true);
        zlbVar.l("origin_country", true);
        zlbVar.l("overview", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = kkh.s;
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(ocgVar);
        id7 id7VarC7 = rn3.C(ocgVar);
        id7 id7VarC8 = rn3.C(ocgVar);
        id7 id7VarC9 = rn3.C(ocgVar);
        id7 id7VarC10 = rn3.C(y47Var);
        id7 id7VarC11 = rn3.C(y47Var);
        te4 te4Var = te4.a;
        return new id7[]{y47Var, ocgVar, id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, rn3.C(te4Var), rn3.C(y47Var), rn3.C(te4Var), rn3.C((id7) zj7VarArr[16].getValue()), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = kkh.s;
        Integer num = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num2 = null;
        String str5 = null;
        int i2 = 0;
        Double d = null;
        Integer num3 = null;
        Double d2 = null;
        List list = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        boolean z = true;
        int iT = 0;
        String strO = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    num = num;
                    str8 = str8;
                    z = false;
                    str8 = str8;
                    num = num;
                    break;
                case 0:
                    str = str7;
                    iT = h13VarC.t(i9eVar, 0);
                    i2 |= 1;
                    str7 = str;
                    str8 = str8;
                    num = num;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i2 |= 2;
                    str7 = str7;
                    num = num;
                    break;
                case 2:
                    str = str7;
                    str9 = (String) h13VarC.y(i9eVar, 2, ocg.a, str9);
                    i2 |= 4;
                    str7 = str;
                    str8 = str8;
                    num = num;
                    break;
                case 3:
                    str = str7;
                    str10 = (String) h13VarC.y(i9eVar, 3, ocg.a, str10);
                    i2 |= 8;
                    str7 = str;
                    str8 = str8;
                    num = num;
                    break;
                case 4:
                    str = str7;
                    str11 = (String) h13VarC.y(i9eVar, 4, ocg.a, str11);
                    i2 |= 16;
                    str7 = str;
                    str8 = str8;
                    num = num;
                    break;
                case 5:
                    num = num;
                    str8 = str8;
                    str7 = (String) h13VarC.y(i9eVar, 5, ocg.a, str7);
                    i2 |= 32;
                    str8 = str8;
                    num = num;
                    break;
                case 6:
                    str8 = (String) h13VarC.y(i9eVar, 6, ocg.a, str8);
                    i2 |= 64;
                    str7 = str7;
                    num = num;
                    break;
                case 7:
                    str7 = str7;
                    str8 = str8;
                    str5 = (String) h13VarC.y(i9eVar, 7, ocg.a, str5);
                    i2 |= 128;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 8:
                    str7 = str7;
                    str8 = str8;
                    str4 = (String) h13VarC.y(i9eVar, 8, ocg.a, str4);
                    i2 |= 256;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 9:
                    str7 = str7;
                    str8 = str8;
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i2 |= 512;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 10:
                    str7 = str7;
                    str8 = str8;
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i2 |= 1024;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 11:
                    str7 = str7;
                    str8 = str8;
                    num = (Integer) h13VarC.y(i9eVar, 11, y47.a, num);
                    i2 |= 2048;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 12:
                    str7 = str7;
                    str8 = str8;
                    num2 = (Integer) h13VarC.y(i9eVar, 12, y47.a, num2);
                    i2 |= 4096;
                    str7 = str7;
                    str8 = str8;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str7 = str7;
                    str8 = str8;
                    d = (Double) h13VarC.y(i9eVar, 13, te4.a, d);
                    i2 |= 8192;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 14:
                    str7 = str7;
                    str8 = str8;
                    num3 = (Integer) h13VarC.y(i9eVar, 14, y47.a, num3);
                    i2 |= 16384;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 15:
                    d2 = (Double) h13VarC.y(i9eVar, 15, te4.a, d2);
                    i = 32768;
                    i2 |= i;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 16:
                    list = (List) h13VarC.y(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list);
                    i = 65536;
                    i2 |= i;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 17:
                    str6 = (String) h13VarC.y(i9eVar, 17, ocg.a, str6);
                    i = 131072;
                    i2 |= i;
                    str7 = str7;
                    str8 = str8;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Integer num4 = num;
        String str12 = str9;
        h13VarC.a(i9eVar);
        List list2 = list;
        return new kkh(i2, iT, strO, str12, str10, str11, str7, str8, str5, str4, str3, str2, num4, num2, d, num3, d2, list2, str6);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        kkh kkhVar = (kkh) obj;
        kkhVar.getClass();
        String str = kkhVar.r;
        List list = kkhVar.q;
        Double d = kkhVar.p;
        Integer num = kkhVar.o;
        Double d2 = kkhVar.n;
        Integer num2 = kkhVar.m;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = kkh.s;
        int i = kkhVar.a;
        Integer num3 = kkhVar.l;
        String str2 = kkhVar.k;
        String str3 = kkhVar.j;
        String str4 = kkhVar.i;
        String str5 = kkhVar.h;
        String str6 = kkhVar.g;
        String str7 = kkhVar.f;
        String str8 = kkhVar.e;
        String str9 = kkhVar.d;
        String str10 = kkhVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.w(i9eVar, 1, kkhVar.b);
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 11, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 12, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || d2 != null) {
            i13VarC.z(i9eVar, 13, te4.a, d2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 14, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 15, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 17, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
