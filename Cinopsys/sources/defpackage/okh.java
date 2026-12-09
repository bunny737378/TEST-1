package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class okh implements sv5 {
    public static final okh a;
    private static final i9e descriptor;

    static {
        okh okhVar = new okh();
        a = okhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbPersonCrewCredit", okhVar, 18);
        zlbVar.l("id", false);
        zlbVar.l("media_type", false);
        zlbVar.l("title", true);
        zlbVar.l("name", true);
        zlbVar.l("original_title", true);
        zlbVar.l("original_name", true);
        zlbVar.l("job", true);
        zlbVar.l("department", true);
        zlbVar.l("release_date", true);
        zlbVar.l("first_air_date", true);
        zlbVar.l("first_credit_air_date", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("episode_count", true);
        zlbVar.l("vote_average", true);
        zlbVar.l("vote_count", true);
        zlbVar.l("popularity", true);
        zlbVar.l("origin_country", true);
        zlbVar.l("overview", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = qkh.s;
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
        id7 id7VarC10 = rn3.C(ocgVar);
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
        zj7[] zj7VarArr = qkh.s;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Integer num = null;
        String str6 = null;
        int i2 = 0;
        Double d = null;
        Integer num2 = null;
        Double d2 = null;
        List list = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        boolean z = true;
        int iT = 0;
        String strO = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str2 = str2;
                    str9 = str9;
                    z = false;
                    str9 = str9;
                    str2 = str2;
                    break;
                case 0:
                    str = str8;
                    iT = h13VarC.t(i9eVar, 0);
                    i2 |= 1;
                    str8 = str;
                    str9 = str9;
                    str2 = str2;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i2 |= 2;
                    str8 = str8;
                    str2 = str2;
                    break;
                case 2:
                    str = str8;
                    str10 = (String) h13VarC.y(i9eVar, 2, ocg.a, str10);
                    i2 |= 4;
                    str8 = str;
                    str9 = str9;
                    str2 = str2;
                    break;
                case 3:
                    str = str8;
                    str11 = (String) h13VarC.y(i9eVar, 3, ocg.a, str11);
                    i2 |= 8;
                    str8 = str;
                    str9 = str9;
                    str2 = str2;
                    break;
                case 4:
                    str = str8;
                    str12 = (String) h13VarC.y(i9eVar, 4, ocg.a, str12);
                    i2 |= 16;
                    str8 = str;
                    str9 = str9;
                    str2 = str2;
                    break;
                case 5:
                    str2 = str2;
                    str9 = str9;
                    str8 = (String) h13VarC.y(i9eVar, 5, ocg.a, str8);
                    i2 |= 32;
                    str9 = str9;
                    str2 = str2;
                    break;
                case 6:
                    str9 = (String) h13VarC.y(i9eVar, 6, ocg.a, str9);
                    i2 |= 64;
                    str8 = str8;
                    str2 = str2;
                    break;
                case 7:
                    str8 = str8;
                    str9 = str9;
                    str6 = (String) h13VarC.y(i9eVar, 7, ocg.a, str6);
                    i2 |= 128;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 8:
                    str8 = str8;
                    str9 = str9;
                    str5 = (String) h13VarC.y(i9eVar, 8, ocg.a, str5);
                    i2 |= 256;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 9:
                    str8 = str8;
                    str9 = str9;
                    str4 = (String) h13VarC.y(i9eVar, 9, ocg.a, str4);
                    i2 |= 512;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 10:
                    str8 = str8;
                    str9 = str9;
                    str3 = (String) h13VarC.y(i9eVar, 10, ocg.a, str3);
                    i2 |= 1024;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 11:
                    str8 = str8;
                    str9 = str9;
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i2 |= 2048;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 12:
                    str8 = str8;
                    str9 = str9;
                    num = (Integer) h13VarC.y(i9eVar, 12, y47.a, num);
                    i2 |= 4096;
                    str8 = str8;
                    str9 = str9;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str8 = str8;
                    str9 = str9;
                    d = (Double) h13VarC.y(i9eVar, 13, te4.a, d);
                    i2 |= 8192;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 14:
                    str8 = str8;
                    str9 = str9;
                    num2 = (Integer) h13VarC.y(i9eVar, 14, y47.a, num2);
                    i2 |= 16384;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 15:
                    d2 = (Double) h13VarC.y(i9eVar, 15, te4.a, d2);
                    i = 32768;
                    i2 |= i;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 16:
                    list = (List) h13VarC.y(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list);
                    i = 65536;
                    i2 |= i;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 17:
                    str7 = (String) h13VarC.y(i9eVar, 17, ocg.a, str7);
                    i = 131072;
                    i2 |= i;
                    str8 = str8;
                    str9 = str9;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str13 = str2;
        String str14 = str10;
        h13VarC.a(i9eVar);
        List list2 = list;
        return new qkh(i2, iT, strO, str14, str11, str12, str8, str9, str6, str5, str4, str3, str13, num, d, num2, d2, list2, str7);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qkh qkhVar = (qkh) obj;
        qkhVar.getClass();
        String str = qkhVar.r;
        List list = qkhVar.q;
        Double d = qkhVar.p;
        Integer num = qkhVar.o;
        Double d2 = qkhVar.n;
        Integer num2 = qkhVar.m;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = qkh.s;
        int i = qkhVar.a;
        String str2 = qkhVar.l;
        String str3 = qkhVar.k;
        String str4 = qkhVar.j;
        String str5 = qkhVar.i;
        String str6 = qkhVar.h;
        String str7 = qkhVar.g;
        String str8 = qkhVar.f;
        String str9 = qkhVar.e;
        String str10 = qkhVar.d;
        String str11 = qkhVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.w(i9eVar, 1, qkhVar.b);
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str2);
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
