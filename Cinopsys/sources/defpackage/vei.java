package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vei implements sv5 {
    public static final vei a;
    private static final i9e descriptor;

    static {
        vei veiVar = new vei();
        a = veiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktUserProfile", veiVar, 12);
        zlbVar.l("username", false);
        zlbVar.l("private", true);
        zlbVar.l("name", true);
        zlbVar.l("vip", true);
        zlbVar.l("vip_ep", true);
        zlbVar.l("ids", true);
        zlbVar.l("images", true);
        zlbVar.l("location", true);
        zlbVar.l("about", true);
        zlbVar.l("gender", true);
        zlbVar.l("age", true);
        zlbVar.l("joined_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(pei.a);
        id7 id7VarC3 = rn3.C(sei.a);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(ocgVar);
        id7 id7VarC7 = rn3.C(y47.a);
        id7 id7VarC8 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{ocgVar, al1Var, id7VarC, al1Var, al1Var, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str = null;
        Integer num = null;
        String str2 = null;
        boolean z = true;
        String str3 = null;
        int i = 0;
        String strO = null;
        boolean z2 = false;
        String str4 = null;
        boolean z3 = false;
        boolean z4 = false;
        rei reiVar = null;
        uei ueiVar = null;
        String str5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    strO = strO;
                    z = false;
                    strO = strO;
                    break;
                case 0:
                    i |= 1;
                    strO = h13VarC.o(i9eVar, 0);
                    z = z;
                    break;
                case 1:
                    z2 = h13VarC.z(i9eVar, 1);
                    i |= 2;
                    z = z;
                    break;
                case 2:
                    str4 = (String) h13VarC.y(i9eVar, 2, ocg.a, str4);
                    i |= 4;
                    z = z;
                    strO = strO;
                    break;
                case 3:
                    z3 = h13VarC.z(i9eVar, 3);
                    i |= 8;
                    z = z;
                    break;
                case 4:
                    z4 = h13VarC.z(i9eVar, 4);
                    i |= 16;
                    z = z;
                    break;
                case 5:
                    reiVar = (rei) h13VarC.y(i9eVar, 5, pei.a, reiVar);
                    i |= 32;
                    z = z;
                    strO = strO;
                    break;
                case 6:
                    ueiVar = (uei) h13VarC.y(i9eVar, 6, sei.a, ueiVar);
                    i |= 64;
                    z = z;
                    strO = strO;
                    break;
                case 7:
                    str5 = (String) h13VarC.y(i9eVar, 7, ocg.a, str5);
                    i |= 128;
                    z = z;
                    strO = strO;
                    break;
                case 8:
                    str3 = (String) h13VarC.y(i9eVar, 8, ocg.a, str3);
                    i |= 256;
                    z = z;
                    strO = strO;
                    break;
                case 9:
                    str2 = (String) h13VarC.y(i9eVar, 9, ocg.a, str2);
                    i |= 512;
                    z = z;
                    strO = strO;
                    break;
                case 10:
                    num = (Integer) h13VarC.y(i9eVar, 10, y47.a, num);
                    i |= 1024;
                    z = z;
                    strO = strO;
                    break;
                case 11:
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i |= 2048;
                    z = z;
                    strO = strO;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new xei(i, strO, z2, str4, z3, z4, reiVar, ueiVar, str5, str3, str2, num, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xei xeiVar = (xei) obj;
        xeiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = xeiVar.a;
        String str2 = xeiVar.l;
        Integer num = xeiVar.k;
        String str3 = xeiVar.j;
        String str4 = xeiVar.i;
        String str5 = xeiVar.h;
        uei ueiVar = xeiVar.g;
        rei reiVar = xeiVar.f;
        boolean z = xeiVar.e;
        boolean z2 = xeiVar.d;
        String str6 = xeiVar.c;
        boolean z3 = xeiVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || z3) {
            i13VarC.n(i9eVar, 1, z3);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 3, z2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 4, z);
        }
        if (i13VarC.f(i9eVar) || reiVar != null) {
            i13VarC.z(i9eVar, 5, pei.a, reiVar);
        }
        if (i13VarC.f(i9eVar) || ueiVar != null) {
            i13VarC.z(i9eVar, 6, sei.a, ueiVar);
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
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 10, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
