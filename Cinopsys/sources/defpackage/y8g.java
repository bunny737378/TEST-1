package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y8g implements sv5 {
    public static final y8g a;
    private static final i9e descriptor;

    static {
        y8g y8gVar = new y8g();
        a = y8gVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.data.remote.config.StatsPaywallConfig", y8gVar, 4);
        zlbVar.l("enabled", true);
        zlbVar.l("min_version", true);
        zlbVar.l("free_sections_count", true);
        zlbVar.l("unlock_product_ids", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{al1.a, ocg.a, y47.a, a9g.e[3].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = a9g.e;
        boolean z = true;
        int i = 0;
        int iT = 0;
        boolean z2 = false;
        String strO = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                z2 = h13VarC.z(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                iT = h13VarC.t(i9eVar, 2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.s(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new a9g(i, iT, strO, list, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        a9g a9gVar = (a9g) obj;
        a9gVar.getClass();
        List list = a9gVar.d;
        int i = a9gVar.c;
        String str = a9gVar.b;
        boolean z = a9gVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = a9g.e;
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 0, z);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str, "")) {
            i13VarC.w(i9eVar, 1, str);
        }
        if (i13VarC.f(i9eVar) || i != 3) {
            i13VarC.v(2, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
