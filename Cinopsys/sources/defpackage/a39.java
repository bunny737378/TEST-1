package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a39 implements sv5 {
    public static final a39 a;
    private static final i9e descriptor;

    static {
        a39 a39Var = new a39();
        a = a39Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistRatedShow", a39Var, 4);
        zlbVar.l("rated_at", true);
        zlbVar.l("rating", true);
        zlbVar.l("rating_precise", true);
        zlbVar.l("show", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(ocg.a);
        te4 te4Var = te4.a;
        return new id7[]{id7VarC, rn3.C(te4Var), rn3.C(te4Var), rn3.C(t49.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Double d = null;
        Double d2 = null;
        v49 v49Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                d = (Double) h13VarC.y(i9eVar, 1, te4.a, d);
                i |= 2;
            } else if (iK == 2) {
                d2 = (Double) h13VarC.y(i9eVar, 2, te4.a, d2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                v49Var = (v49) h13VarC.y(i9eVar, 3, t49.a, v49Var);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new c39(i, str, d, d2, v49Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        c39 c39Var = (c39) obj;
        c39Var.getClass();
        v49 v49Var = c39Var.d;
        Double d = c39Var.c;
        Double d2 = c39Var.b;
        String str = c39Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || d2 != null) {
            i13VarC.z(i9eVar, 1, te4.a, d2);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 2, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || v49Var != null) {
            i13VarC.z(i9eVar, 3, t49.a, v49Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
