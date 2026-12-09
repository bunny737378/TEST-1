package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iu8 implements sv5 {
    public static final iu8 a;
    private static final i9e descriptor;

    static {
        iu8 iu8Var = new iu8();
        a = iu8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistLastActivities", iu8Var, 11);
        zlbVar.l("watchlisted_at", true);
        zlbVar.l("watched_at", true);
        zlbVar.l("season_watched_at", true);
        zlbVar.l("episode_watched_at", true);
        zlbVar.l("rated_at", true);
        zlbVar.l("journal_at", true);
        zlbVar.l("collected_at", true);
        zlbVar.l("dropped_at", true);
        zlbVar.l("paused_at", true);
        zlbVar.l("list_updated_at", true);
        zlbVar.l("server_time", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str = null;
        String str2 = null;
        boolean z = true;
        String str3 = null;
        int i = 0;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str4 = (String) h13VarC.y(i9eVar, 0, ocg.a, str4);
                    i |= 1;
                    break;
                case 1:
                    str5 = (String) h13VarC.y(i9eVar, 1, ocg.a, str5);
                    i |= 2;
                    break;
                case 2:
                    str6 = (String) h13VarC.y(i9eVar, 2, ocg.a, str6);
                    i |= 4;
                    break;
                case 3:
                    str7 = (String) h13VarC.y(i9eVar, 3, ocg.a, str7);
                    i |= 8;
                    break;
                case 4:
                    str8 = (String) h13VarC.y(i9eVar, 4, ocg.a, str8);
                    i |= 16;
                    break;
                case 5:
                    str9 = (String) h13VarC.y(i9eVar, 5, ocg.a, str9);
                    i |= 32;
                    break;
                case 6:
                    str10 = (String) h13VarC.y(i9eVar, 6, ocg.a, str10);
                    i |= 64;
                    break;
                case 7:
                    str11 = (String) h13VarC.y(i9eVar, 7, ocg.a, str11);
                    i |= 128;
                    break;
                case 8:
                    str3 = (String) h13VarC.y(i9eVar, 8, ocg.a, str3);
                    i |= 256;
                    break;
                case 9:
                    str2 = (String) h13VarC.y(i9eVar, 9, ocg.a, str2);
                    i |= 512;
                    break;
                case 10:
                    str = (String) h13VarC.y(i9eVar, 10, ocg.a, str);
                    i |= 1024;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            z = z;
        }
        h13VarC.a(i9eVar);
        return new ku8(i, str4, str5, str6, str7, str8, str9, str10, str11, str3, str2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ku8 ku8Var = (ku8) obj;
        ku8Var.getClass();
        String str = ku8Var.k;
        String str2 = ku8Var.j;
        String str3 = ku8Var.i;
        String str4 = ku8Var.h;
        String str5 = ku8Var.g;
        String str6 = ku8Var.f;
        String str7 = ku8Var.e;
        String str8 = ku8Var.d;
        String str9 = ku8Var.c;
        String str10 = ku8Var.b;
        String str11 = ku8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str4);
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
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
