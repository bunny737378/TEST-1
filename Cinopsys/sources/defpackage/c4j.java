package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c4j implements sv5 {
    public static final c4j a;
    private static final i9e descriptor;

    static {
        c4j c4jVar = new c4j();
        a = c4jVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.WatchedShowItem", c4jVar, 6);
        zlbVar.l("plays", false);
        zlbVar.l("last_watched_at", true);
        zlbVar.l("last_updated_at", true);
        zlbVar.l("reset_at", true);
        zlbVar.l("show", false);
        zlbVar.l("seasons", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = e4j.g;
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), fai.a, zj7VarArr[5].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = e4j.g;
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        hai haiVar = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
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
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    break;
                case 4:
                    haiVar = (hai) h13VarC.s(i9eVar, 4, fai.a, haiVar);
                    i |= 16;
                    break;
                case 5:
                    list = (List) h13VarC.s(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new e4j(i, iT, str, str2, str3, haiVar, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        e4j e4jVar = (e4j) obj;
        e4jVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = e4j.g;
        int i = e4jVar.a;
        List list = e4jVar.f;
        String str = e4jVar.d;
        String str2 = e4jVar.c;
        String str3 = e4jVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.o(i9eVar, 4, fai.a, e4jVar.e);
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
