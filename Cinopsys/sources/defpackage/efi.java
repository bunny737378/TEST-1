package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class efi implements sv5 {
    public static final efi a;
    private static final i9e descriptor;

    static {
        efi efiVar = new efi();
        a = efiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktVideo", efiVar, 9);
        zlbVar.l("title", true);
        zlbVar.l("url", true);
        zlbVar.l("site", true);
        zlbVar.l("type", true);
        zlbVar.l("size", true);
        zlbVar.l("official", true);
        zlbVar.l("published_at", true);
        zlbVar.l("country", true);
        zlbVar.l("language", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47.a), al1.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Integer num = null;
        String str6 = null;
        String str7 = null;
        int i = 0;
        boolean z2 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str2 = (String) h13VarC.y(i9eVar, 0, ocg.a, str2);
                    i |= 1;
                    break;
                case 1:
                    str3 = (String) h13VarC.y(i9eVar, 1, ocg.a, str3);
                    i |= 2;
                    break;
                case 2:
                    str4 = (String) h13VarC.y(i9eVar, 2, ocg.a, str4);
                    i |= 4;
                    break;
                case 3:
                    str5 = (String) h13VarC.y(i9eVar, 3, ocg.a, str5);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                    i |= 16;
                    break;
                case 5:
                    z2 = h13VarC.z(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    str6 = (String) h13VarC.y(i9eVar, 6, ocg.a, str6);
                    i |= 64;
                    break;
                case 7:
                    str7 = (String) h13VarC.y(i9eVar, 7, ocg.a, str7);
                    i |= 128;
                    break;
                case 8:
                    str = (String) h13VarC.y(i9eVar, 8, ocg.a, str);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new gfi(i, str2, str3, str4, str5, num, z2, str6, str7, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gfi gfiVar = (gfi) obj;
        gfiVar.getClass();
        String str = gfiVar.i;
        String str2 = gfiVar.h;
        String str3 = gfiVar.g;
        boolean z = gfiVar.f;
        Integer num = gfiVar.e;
        String str4 = gfiVar.d;
        String str5 = gfiVar.c;
        String str6 = gfiVar.b;
        String str7 = gfiVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 5, z);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
