package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zqf implements sv5 {
    public static final zqf a;
    private static final i9e descriptor;

    static {
        zqf zqfVar = new zqf();
        a = zqfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklWatchedRow", zqfVar, 4);
        zlbVar.l("simkl", true);
        zlbVar.l("result", true);
        zlbVar.l("list", true);
        zlbVar.l("last_watched_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        id7 id7VarC2 = rn3.C(cc7.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        zb7 zb7Var = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else if (iK == 1) {
                zb7Var = (zb7) h13VarC.y(i9eVar, 1, cc7.a, zb7Var);
                i |= 2;
            } else if (iK == 2) {
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new brf(i, l, zb7Var, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        brf brfVar = (brf) obj;
        brfVar.getClass();
        String str = brfVar.d;
        String str2 = brfVar.c;
        zb7 zb7Var = brfVar.b;
        Long l = brfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || zb7Var != null) {
            i13VarC.z(i9eVar, 1, cc7.a, zb7Var);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
