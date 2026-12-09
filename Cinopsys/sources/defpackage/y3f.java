package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y3f implements sv5 {
    public static final y3f a;
    private static final i9e descriptor;

    static {
        y3f y3fVar = new y3f();
        a = y3fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklAnimeActivities", y3fVar, 8);
        zlbVar.l("all", true);
        zlbVar.l("watching", true);
        zlbVar.l("plantowatch", true);
        zlbVar.l("hold", true);
        zlbVar.l("completed", true);
        zlbVar.l("dropped", true);
        zlbVar.l("removed_from_list", true);
        zlbVar.l("rated_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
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
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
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
                    str5 = (String) h13VarC.y(i9eVar, 4, ocg.a, str5);
                    i |= 16;
                    break;
                case 5:
                    str6 = (String) h13VarC.y(i9eVar, 5, ocg.a, str6);
                    i |= 32;
                    break;
                case 6:
                    str7 = (String) h13VarC.y(i9eVar, 6, ocg.a, str7);
                    i |= 64;
                    break;
                case 7:
                    str8 = (String) h13VarC.y(i9eVar, 7, ocg.a, str8);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new a4f(i, str, str2, str3, str4, str5, str6, str7, str8);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        a4f a4fVar = (a4f) obj;
        a4fVar.getClass();
        String str = a4fVar.h;
        String str2 = a4fVar.g;
        String str3 = a4fVar.f;
        String str4 = a4fVar.e;
        String str5 = a4fVar.d;
        String str6 = a4fVar.c;
        String str7 = a4fVar.b;
        String str8 = a4fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
