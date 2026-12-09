package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class myb implements sv5 {
    public static final myb a;
    private static final i9e descriptor;

    static {
        myb mybVar = new myb();
        a = mybVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.ProfileSeeAllKey", mybVar, 9);
        zlbVar.l("contentType", false);
        zlbVar.l("userSlug", true);
        zlbVar.l("itemBackendId", true);
        zlbVar.l("itemMediaType", true);
        zlbVar.l("itemTitle", true);
        zlbVar.l("seasonBackendId", true);
        zlbVar.l("seasonShowBackendId", true);
        zlbVar.l("seasonNumber", true);
        zlbVar.l("episodeNumber", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = oyb.j;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{zj7VarArr[0].getValue(), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = oyb.j;
        Integer num = null;
        boolean z = true;
        Integer num2 = null;
        int i = 0;
        c1e c1eVar = null;
        String str = null;
        String str2 = null;
        wh9 wh9Var = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    c1eVar = (c1e) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), c1eVar);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    wh9Var = (wh9) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), wh9Var);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) h13VarC.y(i9eVar, 5, ocg.a, str4);
                    i |= 32;
                    break;
                case 6:
                    str5 = (String) h13VarC.y(i9eVar, 6, ocg.a, str5);
                    i |= 64;
                    break;
                case 7:
                    num2 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num2);
                    i |= 128;
                    break;
                case 8:
                    num = (Integer) h13VarC.y(i9eVar, 8, y47.a, num);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new oyb(i, c1eVar, str, str2, wh9Var, str3, str4, str5, num2, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        oyb oybVar = (oyb) obj;
        oybVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = oyb.j;
        id7 id7Var = (id7) zj7VarArr[0].getValue();
        c1e c1eVar = oybVar.a;
        Integer num = oybVar.i;
        Integer num2 = oybVar.h;
        String str = oybVar.g;
        String str2 = oybVar.f;
        String str3 = oybVar.e;
        wh9 wh9Var = oybVar.d;
        String str4 = oybVar.c;
        String str5 = oybVar.b;
        i13VarC.o(i9eVar, 0, id7Var, c1eVar);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || wh9Var != null) {
            i13VarC.z(i9eVar, 3, (id7) zj7VarArr[3].getValue(), wh9Var);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 8, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
