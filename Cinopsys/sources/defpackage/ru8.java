package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ru8 implements sv5 {
    public static final ru8 a;
    private static final i9e descriptor;

    static {
        ru8 ru8Var = new ru8();
        a = ru8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistListCreateResponse", ru8Var, 4);
        zlbVar.l("id", true);
        zlbVar.l("slug", true);
        zlbVar.l("url", true);
        zlbVar.l("list", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(lu8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        String str = null;
        String str2 = null;
        nu8 nu8Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                nu8Var = (nu8) h13VarC.y(i9eVar, 3, lu8.a, nu8Var);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new tu8(i, l, str, str2, nu8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tu8 tu8Var = (tu8) obj;
        tu8Var.getClass();
        nu8 nu8Var = tu8Var.d;
        String str = tu8Var.c;
        String str2 = tu8Var.b;
        Long l = tu8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || nu8Var != null) {
            i13VarC.z(i9eVar, 3, lu8.a, nu8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
