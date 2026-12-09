package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dij implements sv5 {
    public static final dij a;
    private static final i9e descriptor;

    static {
        dij dijVar = new dij();
        a = dijVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrDynamicSource", dijVar, 4);
        zlbVar.l("kind", true);
        zlbVar.l("list_id", true);
        zlbVar.l("slug", true);
        zlbVar.l("params", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(hg8.a), rn3.C(ocgVar), rn3.C(xhj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Long l = null;
        String str2 = null;
        zhj zhjVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                l = (Long) h13VarC.y(i9eVar, 1, hg8.a, l);
                i |= 2;
            } else if (iK == 2) {
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                zhjVar = (zhj) h13VarC.y(i9eVar, 3, xhj.a, zhjVar);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new fij(i, str, l, str2, zhjVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fij fijVar = (fij) obj;
        fijVar.getClass();
        zhj zhjVar = fijVar.d;
        String str = fijVar.c;
        Long l = fijVar.b;
        String str2 = fijVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || zhjVar != null) {
            i13VarC.z(i9eVar, 3, xhj.a, zhjVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
