package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r79 implements sv5 {
    public static final r79 a;
    private static final i9e descriptor;

    static {
        r79 r79Var = new r79();
        a = r79Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistUserProfileResponse", r79Var, 3);
        zlbVar.l("user", true);
        zlbVar.l("stats", true);
        zlbVar.l("lists", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(x79.a), rn3.C(u79.a), rn3.C(az8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        z79 z79Var = null;
        w79 w79Var = null;
        cz8 cz8Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                z79Var = (z79) h13VarC.y(i9eVar, 0, x79.a, z79Var);
                i |= 1;
            } else if (iK == 1) {
                w79Var = (w79) h13VarC.y(i9eVar, 1, u79.a, w79Var);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                cz8Var = (cz8) h13VarC.y(i9eVar, 2, az8.a, cz8Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new t79(i, z79Var, w79Var, cz8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        t79 t79Var = (t79) obj;
        t79Var.getClass();
        cz8 cz8Var = t79Var.c;
        w79 w79Var = t79Var.b;
        z79 z79Var = t79Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || z79Var != null) {
            i13VarC.z(i9eVar, 0, x79.a, z79Var);
        }
        if (i13VarC.f(i9eVar) || w79Var != null) {
            i13VarC.z(i9eVar, 1, u79.a, w79Var);
        }
        if (i13VarC.f(i9eVar) || cz8Var != null) {
            i13VarC.z(i9eVar, 2, az8.a, cz8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
