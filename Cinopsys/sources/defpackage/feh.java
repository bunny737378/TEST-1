package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class feh implements sv5 {
    public static final feh a;
    private static final i9e descriptor;

    static {
        feh fehVar = new feh();
        a = fehVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbAggregateCastMember", fehVar, 8);
        zlbVar.l("id", false);
        zlbVar.l("name", false);
        zlbVar.l("roles", true);
        zlbVar.l("order", true);
        zlbVar.l("total_episode_count", true);
        zlbVar.l("profile_path", true);
        zlbVar.l("gender", true);
        zlbVar.l("popularity", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = heh.i;
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, ocgVar, rn3.C((id7) zj7VarArr[2].getValue()), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(te4.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = heh.i;
        Object obj = null;
        boolean z = true;
        Double d = null;
        String strO = null;
        List list = null;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        Integer num3 = null;
        int i = 0;
        int iT = 0;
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
                    list = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) h13VarC.y(i9eVar, 3, y47.a, num);
                    i |= 8;
                    break;
                case 4:
                    num2 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num2);
                    i |= 16;
                    break;
                case 5:
                    str = (String) h13VarC.y(i9eVar, 5, ocg.a, str);
                    i |= 32;
                    break;
                case 6:
                    num3 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num3);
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
        return new heh(i, iT, strO, list, num, num2, str, num3, d);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        heh hehVar = (heh) obj;
        hehVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = heh.i;
        int i = hehVar.a;
        Double d = hehVar.h;
        Integer num = hehVar.g;
        String str = hehVar.f;
        Integer num2 = hehVar.e;
        Integer num3 = hehVar.d;
        List list = hehVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.w(i9eVar, 1, hehVar.b);
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num2);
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
