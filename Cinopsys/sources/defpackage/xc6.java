package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xc6 implements sv5 {
    public static final xc6 a;
    private static final i9e descriptor;

    static {
        xc6 xc6Var = new xc6();
        a = xc6Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.HiddenItemsRemovedResponse", xc6Var, 2);
        zlbVar.l("deleted", true);
        zlbVar.l("not_found", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ac6.a), rn3.C(zd6.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        cc6 cc6Var = null;
        be6 be6Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                cc6Var = (cc6) h13VarC.y(i9eVar, 0, ac6.a, cc6Var);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                be6Var = (be6) h13VarC.y(i9eVar, 1, zd6.a, be6Var);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new zc6(i, cc6Var, be6Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zc6 zc6Var = (zc6) obj;
        zc6Var.getClass();
        be6 be6Var = zc6Var.b;
        cc6 cc6Var = zc6Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || cc6Var != null) {
            i13VarC.z(i9eVar, 0, ac6.a, cc6Var);
        }
        if (i13VarC.f(i9eVar) || be6Var != null) {
            i13VarC.z(i9eVar, 1, zd6.a, be6Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
