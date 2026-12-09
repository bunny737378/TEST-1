package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lr8 implements sv5 {
    public static final lr8 a;
    private static final i9e descriptor;

    static {
        lr8 lr8Var = new lr8();
        a = lr8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistDroppedSeason", lr8Var, 3);
        zlbVar.l("dropped_at", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(t49.a), rn3.C(o49.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        v49 v49Var = null;
        q49 q49Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                v49Var = (v49) h13VarC.y(i9eVar, 1, t49.a, v49Var);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                q49Var = (q49) h13VarC.y(i9eVar, 2, o49.a, q49Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new nr8(i, q49Var, v49Var, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nr8 nr8Var = (nr8) obj;
        nr8Var.getClass();
        q49 q49Var = nr8Var.c;
        v49 v49Var = nr8Var.b;
        String str = nr8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || v49Var != null) {
            i13VarC.z(i9eVar, 1, t49.a, v49Var);
        }
        if (i13VarC.f(i9eVar) || q49Var != null) {
            i13VarC.z(i9eVar, 2, o49.a, q49Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
