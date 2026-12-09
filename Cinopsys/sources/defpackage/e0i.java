package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0i implements sv5 {
    public static final e0i a;
    private static final i9e descriptor;

    static {
        e0i e0iVar = new e0i();
        a = e0iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktListLimits", e0iVar, 2);
        zlbVar.l("count", true);
        zlbVar.l("item_count", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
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
                iT2 = h13VarC.t(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new g0i(i, iT, iT2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        g0i g0iVar = (g0i) obj;
        g0iVar.getClass();
        int i = g0iVar.b;
        int i2 = g0iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(0, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(1, i, i9eVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
