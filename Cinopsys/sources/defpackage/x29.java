package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x29 implements sv5 {
    public static final x29 a;
    private static final i9e descriptor;

    static {
        x29 x29Var = new x29();
        a = x29Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistRatedSeason", x29Var, 5);
        zlbVar.l("rated_at", true);
        zlbVar.l("rating", true);
        zlbVar.l("rating_precise", true);
        zlbVar.l("season", true);
        zlbVar.l("show", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(ocg.a);
        te4 te4Var = te4.a;
        return new id7[]{id7VarC, rn3.C(te4Var), rn3.C(te4Var), rn3.C(o49.a), rn3.C(t49.a)};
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
        q49 q49Var = null;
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
            } else if (iK == 3) {
                q49Var = (q49) h13VarC.y(i9eVar, 3, o49.a, q49Var);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                v49Var = (v49) h13VarC.y(i9eVar, 4, t49.a, v49Var);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new z29(i, str, d, d2, q49Var, v49Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        z29 z29Var = (z29) obj;
        z29Var.getClass();
        v49 v49Var = z29Var.e;
        q49 q49Var = z29Var.d;
        Double d = z29Var.c;
        Double d2 = z29Var.b;
        String str = z29Var.a;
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
        if (i13VarC.f(i9eVar) || q49Var != null) {
            i13VarC.z(i9eVar, 3, o49.a, q49Var);
        }
        if (i13VarC.f(i9eVar) || v49Var != null) {
            i13VarC.z(i9eVar, 4, t49.a, v49Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
