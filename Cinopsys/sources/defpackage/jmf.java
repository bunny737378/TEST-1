package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jmf implements sv5 {
    public static final jmf a;
    private static final i9e descriptor;

    static {
        jmf jmfVar = new jmf();
        a = jmfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklSearchItem", jmfVar, 19);
        zlbVar.l("title", false);
        zlbVar.l("title_en", true);
        zlbVar.l("title_romaji", true);
        zlbVar.l("year", true);
        zlbVar.l("poster", true);
        zlbVar.l("fanart", true);
        zlbVar.l("overview", true);
        zlbVar.l("ratings", true);
        zlbVar.l("ids", false);
        zlbVar.l("type", true);
        zlbVar.l("anime_type", true);
        zlbVar.l("endpoint_type", true);
        zlbVar.l("release_date", true);
        zlbVar.l("genres", true);
        zlbVar.l("network", true);
        zlbVar.l("total_episodes", true);
        zlbVar.l("runtime", true);
        zlbVar.l("country", true);
        zlbVar.l("status", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = lmf.t;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, id7VarC, id7VarC2, rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(gqf.a), vaf.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[13].getValue()), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = lmf.t;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        xaf xafVar = null;
        String str5 = null;
        iqf iqfVar = null;
        int i2 = 0;
        List list = null;
        String str6 = null;
        Integer num = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        boolean z = true;
        String strO = null;
        String str11 = null;
        String str12 = null;
        Integer num2 = null;
        String str13 = null;
        String str14 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str10;
                    z = false;
                    str10 = str;
                    iqfVar = iqfVar;
                    str2 = str2;
                    break;
                case 0:
                    str = str10;
                    strO = h13VarC.o(i9eVar, 0);
                    i2 |= 1;
                    str10 = str;
                    iqfVar = iqfVar;
                    str2 = str2;
                    break;
                case 1:
                    str = str10;
                    str11 = (String) h13VarC.y(i9eVar, 1, ocg.a, str11);
                    i2 |= 2;
                    str12 = str12;
                    str10 = str;
                    iqfVar = iqfVar;
                    str2 = str2;
                    break;
                case 2:
                    str = str10;
                    str12 = (String) h13VarC.y(i9eVar, 2, ocg.a, str12);
                    i2 |= 4;
                    str10 = str;
                    iqfVar = iqfVar;
                    str2 = str2;
                    break;
                case 3:
                    str = str10;
                    num2 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num2);
                    i2 |= 8;
                    str10 = str;
                    iqfVar = iqfVar;
                    str2 = str2;
                    break;
                case 4:
                    str = str10;
                    str13 = (String) h13VarC.y(i9eVar, 4, ocg.a, str13);
                    i2 |= 16;
                    str10 = str;
                    iqfVar = iqfVar;
                    str2 = str2;
                    break;
                case 5:
                    str = str10;
                    str14 = (String) h13VarC.y(i9eVar, 5, ocg.a, str14);
                    i2 |= 32;
                    str10 = str;
                    iqfVar = iqfVar;
                    str2 = str2;
                    break;
                case 6:
                    str2 = str2;
                    iqfVar = iqfVar;
                    str10 = (String) h13VarC.y(i9eVar, 6, ocg.a, str10);
                    i2 |= 64;
                    iqfVar = iqfVar;
                    str2 = str2;
                    break;
                case 7:
                    str2 = str2;
                    iqfVar = (iqf) h13VarC.y(i9eVar, 7, gqf.a, iqfVar);
                    i2 |= 128;
                    str10 = str10;
                    str2 = str2;
                    break;
                case 8:
                    iqfVar = iqfVar;
                    str10 = str10;
                    xafVar = (xaf) h13VarC.s(i9eVar, 8, vaf.a, xafVar);
                    i2 |= 256;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                case 9:
                    iqfVar = iqfVar;
                    str10 = str10;
                    str4 = (String) h13VarC.y(i9eVar, 9, ocg.a, str4);
                    i2 |= 512;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                case 10:
                    iqfVar = iqfVar;
                    str10 = str10;
                    str3 = (String) h13VarC.y(i9eVar, 10, ocg.a, str3);
                    i2 |= 1024;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                case 11:
                    iqfVar = iqfVar;
                    str10 = str10;
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i2 |= 2048;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                case 12:
                    iqfVar = iqfVar;
                    str10 = str10;
                    str5 = (String) h13VarC.y(i9eVar, 12, ocg.a, str5);
                    i2 |= 4096;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    iqfVar = iqfVar;
                    str10 = str10;
                    list = (List) h13VarC.y(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list);
                    i2 |= 8192;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                case 14:
                    iqfVar = iqfVar;
                    str10 = str10;
                    str6 = (String) h13VarC.y(i9eVar, 14, ocg.a, str6);
                    i2 |= 16384;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                case 15:
                    num = (Integer) h13VarC.y(i9eVar, 15, y47.a, num);
                    i = 32768;
                    i2 |= i;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                case 16:
                    str7 = (String) h13VarC.y(i9eVar, 16, ocg.a, str7);
                    i = 65536;
                    i2 |= i;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                case 17:
                    str8 = (String) h13VarC.y(i9eVar, 17, ocg.a, str8);
                    i = 131072;
                    i2 |= i;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                case 18:
                    str9 = (String) h13VarC.y(i9eVar, 18, ocg.a, str9);
                    i = 262144;
                    i2 |= i;
                    str10 = str10;
                    iqfVar = iqfVar;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        iqf iqfVar2 = iqfVar;
        String str15 = str10;
        String str16 = str11;
        String str17 = str12;
        h13VarC.a(i9eVar);
        String str18 = str7;
        return new lmf(i2, strO, str16, str17, num2, str13, str14, str15, iqfVar2, xafVar, str4, str3, str2, str5, list, str6, num, str18, str8, str9);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lmf lmfVar = (lmf) obj;
        lmfVar.getClass();
        String str = lmfVar.s;
        String str2 = lmfVar.r;
        String str3 = lmfVar.q;
        Integer num = lmfVar.p;
        String str4 = lmfVar.o;
        List list = lmfVar.n;
        String str5 = lmfVar.m;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = lmf.t;
        String str6 = lmfVar.a;
        String str7 = lmfVar.l;
        String str8 = lmfVar.k;
        String str9 = lmfVar.j;
        iqf iqfVar = lmfVar.h;
        String str10 = lmfVar.g;
        String str11 = lmfVar.f;
        String str12 = lmfVar.e;
        Integer num2 = lmfVar.d;
        String str13 = lmfVar.c;
        String str14 = lmfVar.b;
        i13VarC.w(i9eVar, 0, str6);
        if (i13VarC.f(i9eVar) || str14 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str14);
        }
        if (i13VarC.f(i9eVar) || str13 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str13);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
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
        if (i13VarC.f(i9eVar) || iqfVar != null) {
            i13VarC.z(i9eVar, 7, gqf.a, iqfVar);
        }
        i13VarC.o(i9eVar, 8, vaf.a, lmfVar.i);
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 15, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 16, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 17, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 18, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
