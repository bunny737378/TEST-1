package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lgf implements sv5 {
    public static final lgf a;
    private static final i9e descriptor;

    static {
        lgf lgfVar = new lgf();
        a = lgfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklMovieDetailDto", lgfVar, 16);
        zlbVar.l("title", false);
        zlbVar.l("type", true);
        zlbVar.l("year", true);
        zlbVar.l("released", true);
        zlbVar.l("runtime", true);
        zlbVar.l("status", true);
        zlbVar.l("certification", true);
        zlbVar.l("country", true);
        zlbVar.l("overview", true);
        zlbVar.l("genres", true);
        zlbVar.l("poster", true);
        zlbVar.l("fanart", true);
        zlbVar.l("trailers", true);
        zlbVar.l("ratings", true);
        zlbVar.l("ids", false);
        zlbVar.l("users_recommendations", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = ngf.q;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[9].getValue()), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[12].getValue()), rn3.C(gqf.a), vaf.a, zj7VarArr[15].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ngf.q;
        String str2 = null;
        String str3 = null;
        List list = null;
        String str4 = null;
        List list2 = null;
        String str5 = null;
        int i = 0;
        iqf iqfVar = null;
        xaf xafVar = null;
        List list3 = null;
        String str6 = null;
        Integer num = null;
        String str7 = null;
        String str8 = null;
        boolean z = true;
        String strO = null;
        String str9 = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str6;
                    z = false;
                    str6 = str;
                    str2 = str2;
                    num = num;
                    break;
                case 0:
                    str = str6;
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    str6 = str;
                    str2 = str2;
                    num = num;
                    break;
                case 1:
                    str = str6;
                    str9 = (String) h13VarC.y(i9eVar, 1, ocg.a, str9);
                    i |= 2;
                    num2 = num2;
                    str6 = str;
                    str2 = str2;
                    num = num;
                    break;
                case 2:
                    str = str6;
                    num2 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num2);
                    i |= 4;
                    str6 = str;
                    str2 = str2;
                    num = num;
                    break;
                case 3:
                    str2 = str2;
                    num = num;
                    str6 = (String) h13VarC.y(i9eVar, 3, ocg.a, str6);
                    i |= 8;
                    str2 = str2;
                    num = num;
                    break;
                case 4:
                    num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                    i |= 16;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 5:
                    str7 = (String) h13VarC.y(i9eVar, 5, ocg.a, str7);
                    i |= 32;
                    str6 = str6;
                    num = num;
                    break;
                case 6:
                    str8 = (String) h13VarC.y(i9eVar, 6, ocg.a, str8);
                    i |= 64;
                    str6 = str6;
                    num = num;
                    break;
                case 7:
                    str5 = (String) h13VarC.y(i9eVar, 7, ocg.a, str5);
                    i |= 128;
                    str6 = str6;
                    num = num;
                    break;
                case 8:
                    str4 = (String) h13VarC.y(i9eVar, 8, ocg.a, str4);
                    i |= 256;
                    str6 = str6;
                    num = num;
                    break;
                case 9:
                    list = (List) h13VarC.y(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
                    i |= 512;
                    str6 = str6;
                    num = num;
                    break;
                case 10:
                    str3 = (String) h13VarC.y(i9eVar, 10, ocg.a, str3);
                    i |= 1024;
                    str6 = str6;
                    num = num;
                    break;
                case 11:
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i |= 2048;
                    str6 = str6;
                    num = num;
                    break;
                case 12:
                    list2 = (List) h13VarC.y(i9eVar, 12, (id7) zj7VarArr[12].getValue(), list2);
                    i |= 4096;
                    str6 = str6;
                    num = num;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    iqfVar = (iqf) h13VarC.y(i9eVar, 13, gqf.a, iqfVar);
                    i |= 8192;
                    str6 = str6;
                    num = num;
                    break;
                case 14:
                    xafVar = (xaf) h13VarC.s(i9eVar, 14, vaf.a, xafVar);
                    i |= 16384;
                    str6 = str6;
                    num = num;
                    break;
                case 15:
                    list3 = (List) h13VarC.s(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list3);
                    i |= 32768;
                    str6 = str6;
                    num = num;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Integer num3 = num;
        String str10 = str9;
        Integer num4 = num2;
        h13VarC.a(i9eVar);
        return new ngf(i, strO, str10, num4, str6, num3, str7, str8, str5, str4, list, str3, str2, list2, iqfVar, xafVar, list3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        List list;
        ngf ngfVar = (ngf) obj;
        ngfVar.getClass();
        List list2 = ngfVar.p;
        iqf iqfVar = ngfVar.n;
        List list3 = ngfVar.m;
        String str = ngfVar.l;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ngf.q;
        String str2 = ngfVar.a;
        String str3 = ngfVar.k;
        List list4 = ngfVar.j;
        String str4 = ngfVar.i;
        String str5 = ngfVar.h;
        String str6 = ngfVar.g;
        String str7 = ngfVar.f;
        Integer num = ngfVar.e;
        String str8 = ngfVar.d;
        Integer num2 = ngfVar.c;
        String str9 = ngfVar.b;
        i13VarC.w(i9eVar, 0, str2);
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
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
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 12, (id7) zj7VarArr[12].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || iqfVar != null) {
            i13VarC.z(i9eVar, 13, gqf.a, iqfVar);
        }
        i13VarC.o(i9eVar, 14, vaf.a, ngfVar.o);
        if (!i13VarC.f(i9eVar)) {
            list = list2;
            if (!e77.i(list, mp4.q)) {
            }
            i13VarC.a(i9eVar);
        }
        list = list2;
        i13VarC.o(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
