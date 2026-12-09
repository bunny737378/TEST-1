package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l49 implements sv5 {
    public static final l49 a;
    private static final i9e descriptor;

    static {
        l49 l49Var = new l49();
        a = l49Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistScrobbleRequest", l49Var, 3);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("progress", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        tm8 tm8Var = tm8.a;
        return new id7[]{rn3.C(tm8Var), rn3.C(tm8Var), rn3.C(mg5.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        vm8 vm8Var = null;
        vm8 vm8Var2 = null;
        Float f = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                vm8Var = (vm8) h13VarC.y(i9eVar, 0, tm8.a, vm8Var);
                i |= 1;
            } else if (iK == 1) {
                vm8Var2 = (vm8) h13VarC.y(i9eVar, 1, tm8.a, vm8Var2);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                f = (Float) h13VarC.y(i9eVar, 2, mg5.a, f);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new n49(i, vm8Var, vm8Var2, f);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        n49 n49Var = (n49) obj;
        n49Var.getClass();
        Float f = n49Var.c;
        vm8 vm8Var = n49Var.b;
        vm8 vm8Var2 = n49Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || vm8Var2 != null) {
            i13VarC.z(i9eVar, 0, tm8.a, vm8Var2);
        }
        if (i13VarC.f(i9eVar) || vm8Var != null) {
            i13VarC.z(i9eVar, 1, tm8.a, vm8Var);
        }
        if (i13VarC.f(i9eVar) || f != null) {
            i13VarC.z(i9eVar, 2, mg5.a, f);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
