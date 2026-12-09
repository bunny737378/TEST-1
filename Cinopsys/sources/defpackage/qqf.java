package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qqf implements sv5 {
    public static final qqf a;
    private static final i9e descriptor;

    static {
        qqf qqfVar = new qqf();
        a = qqfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklUserRecommendationDto", qqfVar, 9);
        zlbVar.l("title", true);
        zlbVar.l("en_title", true);
        zlbVar.l("year", true);
        zlbVar.l("poster", true);
        zlbVar.l("anime_type", true);
        zlbVar.l("type", true);
        zlbVar.l("users_count", true);
        zlbVar.l("users_percent", true);
        zlbVar.l("ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ab7.a), vaf.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        xaf xafVar = null;
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Integer num2 = null;
        wa7 wa7Var = null;
        int i = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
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
                    str4 = (String) h13VarC.y(i9eVar, 4, ocg.a, str4);
                    i |= 16;
                    break;
                case 5:
                    str5 = (String) h13VarC.y(i9eVar, 5, ocg.a, str5);
                    i |= 32;
                    break;
                case 6:
                    num2 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num2);
                    i |= 64;
                    break;
                case 7:
                    wa7Var = (wa7) h13VarC.y(i9eVar, 7, ab7.a, wa7Var);
                    i |= 128;
                    break;
                case 8:
                    xafVar = (xaf) h13VarC.s(i9eVar, 8, vaf.a, xafVar);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new sqf(i, str, str2, num, str3, str4, str5, num2, wa7Var, xafVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        sqf sqfVar = (sqf) obj;
        sqfVar.getClass();
        xaf xafVar = sqfVar.i;
        wa7 wa7Var = sqfVar.h;
        Integer num = sqfVar.g;
        String str = sqfVar.f;
        String str2 = sqfVar.e;
        String str3 = sqfVar.d;
        Integer num2 = sqfVar.c;
        String str4 = sqfVar.b;
        String str5 = sqfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 6, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || wa7Var != null) {
            i13VarC.z(i9eVar, 7, ab7.a, wa7Var);
        }
        if (i13VarC.f(i9eVar) || !e77.i(xafVar, new xaf())) {
            i13VarC.o(i9eVar, 8, vaf.a, xafVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
