package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cdh implements sv5 {
    public static final cdh a;
    private static final i9e descriptor;

    static {
        cdh cdhVar = new cdh();
        a = cdhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.domain.sharecard.TitleCardFacts", cdhVar, 14);
        zlbVar.l("subject", false);
        zlbVar.l("title", true);
        zlbVar.l("watchedOn", true);
        zlbVar.l("watchedKind", true);
        zlbVar.l("rating", true);
        zlbVar.l("review", true);
        zlbVar.l("spoiler", true);
        zlbVar.l("reviewIsNote", true);
        zlbVar.l("overview", true);
        zlbVar.l("otherRatings", true);
        zlbVar.l("posterUrl", true);
        zlbVar.l("backdropUrl", true);
        zlbVar.l("ownBackdrop", true);
        zlbVar.l("logoUrl", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = edh.o;
        ocg ocgVar = ocg.a;
        al1 al1Var = al1.a;
        return new id7[]{zj7VarArr[0].getValue(), ocgVar, rn3.C(la8.a), zj7VarArr[3].getValue(), rn3.C(te4.a), rn3.C(ocgVar), al1Var, al1Var, rn3.C(ocgVar), zj7VarArr[9].getValue(), rn3.C(ocgVar), rn3.C(ocgVar), al1Var, rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = edh.o;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        boolean z = true;
        String str4 = null;
        int i = 0;
        zdh zdhVar = null;
        String strO = null;
        ea8 ea8Var = null;
        q3j q3jVar = null;
        Double d = null;
        String str5 = null;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    zdhVar = (zdh) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), zdhVar);
                    i |= 1;
                    z = z;
                    strO = strO;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    z = z;
                    break;
                case 2:
                    ea8Var = (ea8) h13VarC.y(i9eVar, 2, la8.a, ea8Var);
                    i |= 4;
                    z = z;
                    strO = strO;
                    break;
                case 3:
                    q3jVar = (q3j) h13VarC.s(i9eVar, 3, (id7) zj7VarArr[3].getValue(), q3jVar);
                    i |= 8;
                    z = z;
                    strO = strO;
                    break;
                case 4:
                    d = (Double) h13VarC.y(i9eVar, 4, te4.a, d);
                    i |= 16;
                    z = z;
                    strO = strO;
                    break;
                case 5:
                    str5 = (String) h13VarC.y(i9eVar, 5, ocg.a, str5);
                    i |= 32;
                    z = z;
                    strO = strO;
                    break;
                case 6:
                    z2 = h13VarC.z(i9eVar, 6);
                    i |= 64;
                    z = z;
                    break;
                case 7:
                    z3 = h13VarC.z(i9eVar, 7);
                    i |= 128;
                    z = z;
                    break;
                case 8:
                    str4 = (String) h13VarC.y(i9eVar, 8, ocg.a, str4);
                    i |= 256;
                    z = z;
                    strO = strO;
                    break;
                case 9:
                    list = (List) h13VarC.s(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
                    i |= 512;
                    z = z;
                    strO = strO;
                    break;
                case 10:
                    str3 = (String) h13VarC.y(i9eVar, 10, ocg.a, str3);
                    i |= 1024;
                    z = z;
                    strO = strO;
                    break;
                case 11:
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i |= 2048;
                    z = z;
                    strO = strO;
                    break;
                case 12:
                    z4 = h13VarC.z(i9eVar, 12);
                    i |= 4096;
                    z = z;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str = (String) h13VarC.y(i9eVar, 13, ocg.a, str);
                    i |= 8192;
                    z = z;
                    strO = strO;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new edh(i, zdhVar, strO, ea8Var, q3jVar, d, str5, z2, z3, str4, list, str3, str2, z4, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        edh edhVar = (edh) obj;
        edhVar.getClass();
        String str = edhVar.n;
        boolean z = edhVar.m;
        String str2 = edhVar.l;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = edh.o;
        id7 id7Var = (id7) zj7VarArr[0].getValue();
        zdh zdhVar = edhVar.a;
        String str3 = edhVar.k;
        List list = edhVar.j;
        String str4 = edhVar.i;
        boolean z2 = edhVar.h;
        boolean z3 = edhVar.g;
        String str5 = edhVar.f;
        Double d = edhVar.e;
        q3j q3jVar = edhVar.d;
        ea8 ea8Var = edhVar.c;
        String str6 = edhVar.b;
        i13VarC.o(i9eVar, 0, id7Var, zdhVar);
        if (i13VarC.f(i9eVar) || !e77.i(str6, "")) {
            i13VarC.w(i9eVar, 1, str6);
        }
        if (i13VarC.f(i9eVar) || ea8Var != null) {
            i13VarC.z(i9eVar, 2, la8.a, ea8Var);
        }
        if (i13VarC.f(i9eVar) || q3jVar != q3j.t) {
            i13VarC.o(i9eVar, 3, (id7) zj7VarArr[3].getValue(), q3jVar);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 4, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || z3) {
            i13VarC.n(i9eVar, 6, z3);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 7, z2);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 12, z);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
