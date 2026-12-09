package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k2i implements sv5 {
    public static final k2i a;
    private static final i9e descriptor;

    static {
        k2i k2iVar = new k2i();
        a = k2iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktNetworkIds", k2iVar, 2);
        zlbVar.l("trakt", false);
        zlbVar.l("tmdb", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{y47Var, rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new m2i(i, iT, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        m2i m2iVar = (m2i) obj;
        m2iVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = m2iVar.a;
        Integer num = m2iVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
