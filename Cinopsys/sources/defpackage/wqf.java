package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wqf implements sv5 {
    public static final wqf a;
    private static final i9e descriptor;

    static {
        wqf wqfVar = new wqf();
        a = wqfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklWatchedQuery", wqfVar, 2);
        zlbVar.l("type", false);
        zlbVar.l("simkl", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, hg8.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        boolean z = true;
        int i = 0;
        String strO = null;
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
                jE = h13VarC.E(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new yqf(i, jE, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        yqf yqfVar = (yqf) obj;
        yqfVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, yqfVar.a);
        i13VarC.j(i9eVar, 1, yqfVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
