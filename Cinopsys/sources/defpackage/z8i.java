package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z8i implements sv5 {
    public static final z8i a;
    private static final i9e descriptor;

    static {
        z8i z8iVar = new z8i();
        a = z8iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktSeasonMinimal", z8iVar, 2);
        zlbVar.l("number", false);
        zlbVar.l("ids", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a, w8i.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        y8i y8iVar = null;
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
                y8iVar = (y8i) h13VarC.s(i9eVar, 1, w8i.a, y8iVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new b9i(i, iT, y8iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        b9i b9iVar = (b9i) obj;
        b9iVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.v(0, b9iVar.a, i9eVar);
        i13VarC.o(i9eVar, 1, w8i.a, b9iVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
