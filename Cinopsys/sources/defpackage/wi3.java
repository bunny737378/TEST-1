package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wi3 implements sv5 {
    public static final wi3 a;
    private static final i9e descriptor;

    static {
        wi3 wi3Var = new wi3();
        a = wi3Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.CustomListBackup", wi3Var, 15);
        zlbVar.l("localId", false);
        zlbVar.l("backendId", true);
        zlbVar.l("traktId", true);
        zlbVar.l("slug", true);
        zlbVar.l("name", false);
        zlbVar.l("description", true);
        zlbVar.l("privacy", true);
        zlbVar.l("displayNumbers", true);
        zlbVar.l("allowComments", true);
        zlbVar.l("sortBy", true);
        zlbVar.l("sortHow", true);
        zlbVar.l("shareLink", true);
        zlbVar.l("itemCount", true);
        zlbVar.l("createdAt", false);
        zlbVar.l("updatedAt", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        id7 id7VarC2 = rn3.C(y47Var);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{ocgVar, id7VarC, id7VarC2, id7VarC3, ocgVar, id7VarC4, ocgVar, al1Var, al1Var, ocgVar, ocgVar, id7VarC5, y47Var, ocgVar, ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        String str = null;
        String strO = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String strO2 = null;
        String str4 = null;
        String strO3 = null;
        String strO4 = null;
        String strO5 = null;
        String strO6 = null;
        String strO7 = null;
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        int iT = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    break;
                case 4:
                    strO2 = h13VarC.o(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) h13VarC.y(i9eVar, 5, ocg.a, str4);
                    i |= 32;
                    break;
                case 6:
                    strO3 = h13VarC.o(i9eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    z2 = h13VarC.z(i9eVar, 7);
                    i |= 128;
                    break;
                case 8:
                    z3 = h13VarC.z(i9eVar, 8);
                    i |= 256;
                    break;
                case 9:
                    strO4 = h13VarC.o(i9eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    strO5 = h13VarC.o(i9eVar, 10);
                    i |= 1024;
                    break;
                case 11:
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i |= 2048;
                    break;
                case 12:
                    iT = h13VarC.t(i9eVar, 12);
                    i |= 4096;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    strO6 = h13VarC.o(i9eVar, 13);
                    i |= 8192;
                    break;
                case 14:
                    strO7 = h13VarC.o(i9eVar, 14);
                    i |= 16384;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new yi3(i, strO, str2, num, str3, strO2, str4, strO3, z2, z3, strO4, strO5, str, iT, strO6, strO7);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yi3 yi3Var = (yi3) obj;
        yi3Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = yi3Var.a;
        int i = yi3Var.m;
        String str2 = yi3Var.l;
        String str3 = yi3Var.k;
        String str4 = yi3Var.j;
        boolean z = yi3Var.i;
        boolean z2 = yi3Var.h;
        String str5 = yi3Var.g;
        String str6 = yi3Var.f;
        String str7 = yi3Var.d;
        Integer num = yi3Var.c;
        String str8 = yi3Var.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str7);
        }
        i13VarC.w(i9eVar, 4, yi3Var.e);
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str5, "private")) {
            i13VarC.w(i9eVar, 6, str5);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 7, z2);
        }
        if (i13VarC.f(i9eVar) || !z) {
            i13VarC.n(i9eVar, 8, z);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str4, "rank")) {
            i13VarC.w(i9eVar, 9, str4);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str3, "asc")) {
            i13VarC.w(i9eVar, 10, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(12, i, i9eVar);
        }
        i13VarC.w(i9eVar, 13, yi3Var.n);
        i13VarC.w(i9eVar, 14, yi3Var.o);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
