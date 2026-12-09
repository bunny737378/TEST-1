package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d1f implements sv5 {
    public static final d1f a;
    private static final i9e descriptor;

    static {
        d1f d1fVar = new d1f();
        a = d1fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.ShowStats", d1fVar, 4);
        zlbVar.l("watched", true);
        zlbVar.l("collected", true);
        zlbVar.l("ratings", true);
        zlbVar.l("comments", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var, y47Var, y47Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        int iT4 = 0;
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
            } else if (iK == 2) {
                iT3 = h13VarC.t(i9eVar, 2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                iT4 = h13VarC.t(i9eVar, 3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new f1f(i, iT, iT2, iT3, iT4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f1f f1fVar = (f1f) obj;
        f1fVar.getClass();
        int i = f1fVar.d;
        int i2 = f1fVar.c;
        int i3 = f1fVar.b;
        int i4 = f1fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || i4 != 0) {
            i13VarC.v(0, i4, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i3 != 0) {
            i13VarC.v(1, i3, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(2, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(3, i, i9eVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
