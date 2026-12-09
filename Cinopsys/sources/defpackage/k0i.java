package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k0i implements sv5 {
    public static final k0i a;
    private static final i9e descriptor;

    static {
        k0i k0iVar = new k0i();
        a = k0iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktListResponse", k0iVar, 3);
        zlbVar.l("like_count", true);
        zlbVar.l("comment_count", true);
        zlbVar.l("list", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var, lzh.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        nzh nzhVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT2 = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                nzhVar = (nzh) h13VarC.s(i9eVar, 2, lzh.a, nzhVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new m0i(i, iT, iT2, nzhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        m0i m0iVar = (m0i) obj;
        m0iVar.getClass();
        int i = m0iVar.b;
        int i2 = m0iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(0, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(1, i, i9eVar);
        }
        i13VarC.o(i9eVar, 2, lzh.a, m0iVar.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
