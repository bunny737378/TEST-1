package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class leh implements sv5 {
    public static final leh a;
    private static final i9e descriptor;

    static {
        leh lehVar = new leh();
        a = lehVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbAggregateCrewMember", lehVar, 8);
        zlbVar.l("id", false);
        zlbVar.l("name", false);
        zlbVar.l("jobs", true);
        zlbVar.l("department", true);
        zlbVar.l("total_episode_count", true);
        zlbVar.l("profile_path", true);
        zlbVar.l("gender", true);
        zlbVar.l("popularity", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = neh.i;
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, ocgVar, rn3.C((id7) zj7VarArr[2].getValue()), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(te4.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = neh.i;
        Object obj = null;
        boolean z = true;
        Double d = null;
        String strO = null;
        List list = null;
        String str = null;
        Integer num = null;
        String str2 = null;
        Integer num2 = null;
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
                    str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) h13VarC.y(i9eVar, 5, ocg.a, str2);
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
        return new neh(i, iT, strO, list, str, num, str2, num2, d);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        neh nehVar = (neh) obj;
        nehVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = neh.i;
        int i = nehVar.a;
        Double d = nehVar.h;
        Integer num = nehVar.g;
        String str = nehVar.f;
        Integer num2 = nehVar.e;
        String str2 = nehVar.d;
        List list = nehVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.w(i9eVar, 1, nehVar.b);
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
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
