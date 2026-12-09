package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bnf implements sv5 {
    public static final bnf a;
    private static final i9e descriptor;

    static {
        bnf bnfVar = new bnf();
        a = bnfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklShowDetailDto", bnfVar, 21);
        zlbVar.l("title", false);
        zlbVar.l("type", true);
        zlbVar.l("year", true);
        zlbVar.l("first_aired", true);
        zlbVar.l("status", true);
        zlbVar.l("status_additional", true);
        zlbVar.l("network", true);
        zlbVar.l("runtime", true);
        zlbVar.l("total_episodes", true);
        zlbVar.l("certification", true);
        zlbVar.l("country", true);
        zlbVar.l("airs", true);
        zlbVar.l("overview", true);
        zlbVar.l("genres", true);
        zlbVar.l("poster", true);
        zlbVar.l("fanart", true);
        zlbVar.l("trailers", true);
        zlbVar.l("ratings", true);
        zlbVar.l("ids", false);
        zlbVar.l("seasons", true);
        zlbVar.l("users_recommendations", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = dnf.v;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(s3f.a), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[13].getValue()), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[16].getValue()), rn3.C(gqf.a), vaf.a, rn3.C((id7) zj7VarArr[19].getValue()), zj7VarArr[20].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        Integer num;
        int i;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = dnf.v;
        u3f u3fVar = null;
        String str = null;
        String str2 = null;
        Integer num2 = null;
        String str3 = null;
        List list = null;
        int i2 = 0;
        List list2 = null;
        String str4 = null;
        String str5 = null;
        List list3 = null;
        iqf iqfVar = null;
        xaf xafVar = null;
        List list4 = null;
        boolean z = true;
        String strO = null;
        String str6 = null;
        Integer num3 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        Integer num4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    num = num2;
                    z = false;
                    num2 = num;
                    u3fVar = u3fVar;
                    str2 = str2;
                    break;
                case 0:
                    num = num2;
                    strO = h13VarC.o(i9eVar, 0);
                    i2 |= 1;
                    num2 = num;
                    u3fVar = u3fVar;
                    str2 = str2;
                    break;
                case 1:
                    num = num2;
                    str6 = (String) h13VarC.y(i9eVar, 1, ocg.a, str6);
                    i2 |= 2;
                    num3 = num3;
                    num2 = num;
                    u3fVar = u3fVar;
                    str2 = str2;
                    break;
                case 2:
                    num = num2;
                    num3 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num3);
                    i2 |= 4;
                    num2 = num;
                    u3fVar = u3fVar;
                    str2 = str2;
                    break;
                case 3:
                    num = num2;
                    str7 = (String) h13VarC.y(i9eVar, 3, ocg.a, str7);
                    i2 |= 8;
                    num2 = num;
                    u3fVar = u3fVar;
                    str2 = str2;
                    break;
                case 4:
                    num = num2;
                    str8 = (String) h13VarC.y(i9eVar, 4, ocg.a, str8);
                    i2 |= 16;
                    num2 = num;
                    u3fVar = u3fVar;
                    str2 = str2;
                    break;
                case 5:
                    num = num2;
                    str9 = (String) h13VarC.y(i9eVar, 5, ocg.a, str9);
                    i2 |= 32;
                    num2 = num;
                    u3fVar = u3fVar;
                    str2 = str2;
                    break;
                case 6:
                    num = num2;
                    str10 = (String) h13VarC.y(i9eVar, 6, ocg.a, str10);
                    i2 |= 64;
                    num2 = num;
                    u3fVar = u3fVar;
                    str2 = str2;
                    break;
                case 7:
                    num = num2;
                    num4 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num4);
                    i2 |= 128;
                    num2 = num;
                    u3fVar = u3fVar;
                    str2 = str2;
                    break;
                case 8:
                    u3fVar = u3fVar;
                    str2 = str2;
                    num2 = (Integer) h13VarC.y(i9eVar, 8, y47.a, num2);
                    i2 |= 256;
                    u3fVar = u3fVar;
                    str2 = str2;
                    break;
                case 9:
                    str2 = (String) h13VarC.y(i9eVar, 9, ocg.a, str2);
                    i2 |= 512;
                    num2 = num2;
                    u3fVar = u3fVar;
                    break;
                case 10:
                    str2 = str2;
                    num2 = num2;
                    str = (String) h13VarC.y(i9eVar, 10, ocg.a, str);
                    i2 |= 1024;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 11:
                    str2 = str2;
                    num2 = num2;
                    u3fVar = (u3f) h13VarC.y(i9eVar, 11, s3f.a, u3fVar);
                    i2 |= 2048;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 12:
                    str2 = str2;
                    num2 = num2;
                    str3 = (String) h13VarC.y(i9eVar, 12, ocg.a, str3);
                    i2 |= 4096;
                    num2 = num2;
                    str2 = str2;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str2 = str2;
                    num2 = num2;
                    list2 = (List) h13VarC.y(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list2);
                    i2 |= 8192;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 14:
                    str2 = str2;
                    num2 = num2;
                    str4 = (String) h13VarC.y(i9eVar, 14, ocg.a, str4);
                    i2 |= 16384;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 15:
                    str5 = (String) h13VarC.y(i9eVar, 15, ocg.a, str5);
                    i = 32768;
                    i2 |= i;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 16:
                    list3 = (List) h13VarC.y(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list3);
                    i = 65536;
                    i2 |= i;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 17:
                    iqfVar = (iqf) h13VarC.y(i9eVar, 17, gqf.a, iqfVar);
                    i = 131072;
                    i2 |= i;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 18:
                    xafVar = (xaf) h13VarC.s(i9eVar, 18, vaf.a, xafVar);
                    i = 262144;
                    i2 |= i;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 19:
                    list4 = (List) h13VarC.y(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list4);
                    i = 524288;
                    i2 |= i;
                    num2 = num2;
                    str2 = str2;
                    break;
                case 20:
                    list = (List) h13VarC.s(i9eVar, 20, (id7) zj7VarArr[20].getValue(), list);
                    i = 1048576;
                    i2 |= i;
                    num2 = num2;
                    str2 = str2;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str11 = str2;
        Integer num5 = num2;
        String str12 = str6;
        Integer num6 = num3;
        h13VarC.a(i9eVar);
        List list5 = list4;
        String str13 = str10;
        List list6 = list3;
        return new dnf(i2, strO, str12, num6, str7, str8, str9, str13, num4, num5, str11, str, u3fVar, str3, list2, str4, str5, list6, iqfVar, xafVar, list5, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        List list;
        dnf dnfVar = (dnf) obj;
        dnfVar.getClass();
        List list2 = dnfVar.u;
        List list3 = dnfVar.t;
        iqf iqfVar = dnfVar.r;
        List list4 = dnfVar.q;
        String str = dnfVar.p;
        String str2 = dnfVar.o;
        List list5 = dnfVar.n;
        String str3 = dnfVar.m;
        u3f u3fVar = dnfVar.l;
        String str4 = dnfVar.k;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = dnf.v;
        String str5 = dnfVar.a;
        String str6 = dnfVar.j;
        Integer num = dnfVar.i;
        Integer num2 = dnfVar.h;
        String str7 = dnfVar.g;
        String str8 = dnfVar.f;
        String str9 = dnfVar.e;
        String str10 = dnfVar.d;
        Integer num3 = dnfVar.c;
        String str11 = dnfVar.b;
        i13VarC.w(i9eVar, 0, str5);
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num3);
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
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 8, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || u3fVar != null) {
            i13VarC.z(i9eVar, 11, s3f.a, u3fVar);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || list5 != null) {
            i13VarC.z(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list5);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 15, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || iqfVar != null) {
            i13VarC.z(i9eVar, 17, gqf.a, iqfVar);
        }
        i13VarC.o(i9eVar, 18, vaf.a, dnfVar.s);
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list3);
        }
        if (!i13VarC.f(i9eVar)) {
            list = list2;
            if (!e77.i(list, mp4.q)) {
            }
            i13VarC.a(i9eVar);
        }
        list = list2;
        i13VarC.o(i9eVar, 20, (id7) zj7VarArr[20].getValue(), list);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
