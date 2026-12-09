package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ubi implements sv5 {
    public static final ubi a;
    private static final i9e descriptor;

    static {
        ubi ubiVar = new ubi();
        a = ubiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktSmartList", ubiVar, 8);
        zlbVar.l("name", true);
        zlbVar.l("privacy", true);
        zlbVar.l("created_at", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("ids", true);
        zlbVar.l("source", true);
        zlbVar.l("media_type", true);
        zlbVar.l("filters", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(xbi.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(sb7.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        zbi zbiVar = null;
        String str5 = null;
        String str6 = null;
        pb7 pb7Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) h13VarC.y(i9eVar, 3, ocg.a, str4);
                    i |= 8;
                    break;
                case 4:
                    zbiVar = (zbi) h13VarC.y(i9eVar, 4, xbi.a, zbiVar);
                    i |= 16;
                    break;
                case 5:
                    str5 = (String) h13VarC.y(i9eVar, 5, ocg.a, str5);
                    i |= 32;
                    break;
                case 6:
                    str6 = (String) h13VarC.y(i9eVar, 6, ocg.a, str6);
                    i |= 64;
                    break;
                case 7:
                    pb7Var = (pb7) h13VarC.y(i9eVar, 7, sb7.a, pb7Var);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new wbi(i, str, str2, str3, str4, zbiVar, str5, str6, pb7Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wbi wbiVar = (wbi) obj;
        wbiVar.getClass();
        pb7 pb7Var = wbiVar.h;
        String str = wbiVar.g;
        String str2 = wbiVar.f;
        zbi zbiVar = wbiVar.e;
        String str3 = wbiVar.d;
        String str4 = wbiVar.c;
        String str5 = wbiVar.b;
        String str6 = wbiVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || zbiVar != null) {
            i13VarC.z(i9eVar, 4, xbi.a, zbiVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || pb7Var != null) {
            i13VarC.z(i9eVar, 7, sb7.a, pb7Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
