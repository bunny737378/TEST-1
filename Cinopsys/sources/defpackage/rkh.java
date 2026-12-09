package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rkh implements sv5 {
    public static final rkh a;
    private static final i9e descriptor;

    static {
        rkh rkhVar = new rkh();
        a = rkhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbPersonDetails", rkhVar, 14);
        zlbVar.l("id", false);
        zlbVar.l("name", true);
        zlbVar.l("biography", true);
        zlbVar.l("birthday", true);
        zlbVar.l("deathday", true);
        zlbVar.l("place_of_birth", true);
        zlbVar.l("homepage", true);
        zlbVar.l("gender", true);
        zlbVar.l("known_for_department", true);
        zlbVar.l("profile_path", true);
        zlbVar.l("imdb_id", true);
        zlbVar.l("also_known_as", true);
        zlbVar.l("external_ids", true);
        zlbVar.l("combined_credits", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = tkh.o;
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[11].getValue()), rn3.C(ukh.a), rn3.C(lkh.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = tkh.o;
        List list = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        wkh wkhVar = null;
        Integer num = null;
        int i = 0;
        nkh nkhVar = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        boolean z = true;
        int iT = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str6 = str6;
                    z = false;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 0:
                    str = str6;
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    str5 = str5;
                    str6 = str;
                    list = list;
                    break;
                case 1:
                    str = str6;
                    str5 = (String) h13VarC.y(i9eVar, 1, ocg.a, str5);
                    i |= 2;
                    str6 = str;
                    list = list;
                    break;
                case 2:
                    list = list;
                    str6 = (String) h13VarC.y(i9eVar, 2, ocg.a, str6);
                    i |= 4;
                    str5 = str5;
                    list = list;
                    break;
                case 3:
                    str7 = (String) h13VarC.y(i9eVar, 3, ocg.a, str7);
                    i |= 8;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 4:
                    str8 = (String) h13VarC.y(i9eVar, 4, ocg.a, str8);
                    i |= 16;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 5:
                    str9 = (String) h13VarC.y(i9eVar, 5, ocg.a, str9);
                    i |= 32;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 6:
                    str10 = (String) h13VarC.y(i9eVar, 6, ocg.a, str10);
                    i |= 64;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 7:
                    num = (Integer) h13VarC.y(i9eVar, 7, y47.a, num);
                    i |= 128;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 8:
                    str4 = (String) h13VarC.y(i9eVar, 8, ocg.a, str4);
                    i |= 256;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 9:
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i |= 512;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 10:
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i |= 1024;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 11:
                    list = (List) h13VarC.y(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
                    i |= 2048;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 12:
                    wkhVar = (wkh) h13VarC.y(i9eVar, 12, ukh.a, wkhVar);
                    i |= 4096;
                    str5 = str5;
                    str6 = str6;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    nkhVar = (nkh) h13VarC.y(i9eVar, 13, lkh.a, nkhVar);
                    i |= 8192;
                    str5 = str5;
                    str6 = str6;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str11 = str6;
        h13VarC.a(i9eVar);
        return new tkh(i, iT, str5, str11, str7, str8, str9, str10, num, str4, str3, str2, list, wkhVar, nkhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tkh tkhVar = (tkh) obj;
        tkhVar.getClass();
        nkh nkhVar = tkhVar.n;
        wkh wkhVar = tkhVar.m;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = tkh.o;
        int i = tkhVar.a;
        List list = tkhVar.l;
        String str = tkhVar.k;
        String str2 = tkhVar.j;
        String str3 = tkhVar.i;
        Integer num = tkhVar.h;
        String str4 = tkhVar.g;
        String str5 = tkhVar.f;
        String str6 = tkhVar.e;
        String str7 = tkhVar.d;
        String str8 = tkhVar.c;
        String str9 = tkhVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 7, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || wkhVar != null) {
            i13VarC.z(i9eVar, 12, ukh.a, wkhVar);
        }
        if (i13VarC.f(i9eVar) || nkhVar != null) {
            i13VarC.z(i9eVar, 13, lkh.a, nkhVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
