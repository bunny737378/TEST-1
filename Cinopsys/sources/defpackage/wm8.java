package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wm8 implements sv5 {
    public static final wm8 a;
    private static final i9e descriptor;

    static {
        wm8 wm8Var = new wm8();
        a = wm8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistCheckInRequest", wm8Var, 3);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("message", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        tm8 tm8Var = tm8.a;
        return new id7[]{rn3.C(tm8Var), rn3.C(tm8Var), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        vm8 vm8Var = null;
        vm8 vm8Var2 = null;
        String str = null;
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
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new ym8(i, vm8Var, vm8Var2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ym8 ym8Var = (ym8) obj;
        ym8Var.getClass();
        String str = ym8Var.c;
        vm8 vm8Var = ym8Var.b;
        vm8 vm8Var2 = ym8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || vm8Var2 != null) {
            i13VarC.z(i9eVar, 0, tm8.a, vm8Var2);
        }
        if (i13VarC.f(i9eVar) || vm8Var != null) {
            i13VarC.z(i9eVar, 1, tm8.a, vm8Var);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
