package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aw1 implements sv5 {
    public static final aw1 a;
    private static final i9e descriptor;

    static {
        aw1 aw1Var = new aw1();
        a = aw1Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.CalendarMovieItem", aw1Var, 2);
        zlbVar.l("released", false);
        zlbVar.l("movie", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, j1i.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        l1i l1iVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                l1iVar = (l1i) h13VarC.s(i9eVar, 1, j1i.a, l1iVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new dw1(i, strO, l1iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dw1 dw1Var = (dw1) obj;
        dw1Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, dw1Var.a);
        i13VarC.o(i9eVar, 1, j1i.a, dw1Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
