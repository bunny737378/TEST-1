package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jbf implements sv5 {
    public static final jbf a;
    private static final i9e descriptor;

    static {
        jbf jbfVar = new jbf();
        a = jbfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklListEpisodeIds", jbfVar, 3);
        zlbVar.l("simkl", true);
        zlbVar.l("tvdb", true);
        zlbVar.l("anidb", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        yf5 yf5Var = yf5.a;
        return new id7[]{id7VarC, rn3.C(yf5Var), rn3.C(yf5Var)};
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
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, yf5.a, str);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 2, yf5.a, str2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new lbf(i, l, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lbf lbfVar = (lbf) obj;
        lbfVar.getClass();
        String str = lbfVar.c;
        String str2 = lbfVar.b;
        Long l = lbfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, yf5.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, yf5.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
