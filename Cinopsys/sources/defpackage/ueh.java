package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ueh implements sv5 {
    public static final ueh a;
    private static final i9e descriptor;

    static {
        ueh uehVar = new ueh();
        a = uehVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbCastMember", uehVar, 8);
        zlbVar.l("id", false);
        zlbVar.l("name", false);
        zlbVar.l("character", true);
        zlbVar.l("order", true);
        zlbVar.l("profile_path", true);
        zlbVar.l("known_for_department", true);
        zlbVar.l("gender", true);
        zlbVar.l("popularity", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, ocgVar, rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(te4.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iT = 0;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        String strO = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) h13VarC.y(i9eVar, 3, y47.a, num);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) h13VarC.y(i9eVar, 5, ocg.a, str3);
                    i |= 32;
                    break;
                case 6:
                    num2 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num2);
                    i |= 64;
                    break;
                case 7:
                    d = (Double) h13VarC.y(i9eVar, 7, te4.a, d);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new weh(i, iT, d, num, num2, strO, str, str2, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        weh wehVar = (weh) obj;
        wehVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = wehVar.a;
        Double d = wehVar.h;
        Integer num = wehVar.g;
        String str = wehVar.f;
        String str2 = wehVar.e;
        Integer num2 = wehVar.d;
        String str3 = wehVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.w(i9eVar, 1, wehVar.b);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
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
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 7, te4.a, d);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
