package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pm9 implements sv5 {
    public static final pm9 a;
    private static final i9e descriptor;

    static {
        pm9 pm9Var = new pm9();
        a = pm9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.data.mirror.MirrorEpisode", pm9Var, 7);
        zlbVar.l("tmdbId", true);
        zlbVar.l("season", false);
        zlbVar.l("episode", false);
        zlbVar.l("watchedAtMs", true);
        zlbVar.l("title", true);
        zlbVar.l("airedAtMs", true);
        zlbVar.l("placedAs", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = rm9.h;
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        hg8 hg8Var = hg8.a;
        return new id7[]{id7VarC, y47Var, y47Var, rn3.C(hg8Var), rn3.C(ocg.a), rn3.C(hg8Var), rn3.C((id7) zj7VarArr[6].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = rm9.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        Integer num = null;
        Long l = null;
        String str = null;
        Long l2 = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                    i |= 1;
                    break;
                case 1:
                    iT = h13VarC.t(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iT2 = h13VarC.t(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    l = (Long) h13VarC.y(i9eVar, 3, hg8.a, l);
                    i |= 8;
                    break;
                case 4:
                    str = (String) h13VarC.y(i9eVar, 4, ocg.a, str);
                    i |= 16;
                    break;
                case 5:
                    l2 = (Long) h13VarC.y(i9eVar, 5, hg8.a, l2);
                    i |= 32;
                    break;
                case 6:
                    list = (List) h13VarC.y(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new rm9(i, num, iT, iT2, l, str, l2, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        rm9 rm9Var = (rm9) obj;
        rm9Var.getClass();
        Integer num = rm9Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = rm9.h;
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 0, y47.a, num);
        }
        int i = rm9Var.b;
        List list = rm9Var.g;
        Long l = rm9Var.f;
        String str = rm9Var.e;
        Long l2 = rm9Var.d;
        i13VarC.v(1, i, i9eVar);
        i13VarC.v(2, rm9Var.c, i9eVar);
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 3, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 5, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
