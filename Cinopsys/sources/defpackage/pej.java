package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pej implements sv5 {
    public static final pej a;
    private static final i9e descriptor;

    static {
        pej pejVar = new pej();
        a = pejVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrCommentTargetId", pejVar, 1);
        zlbVar.l("id", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{hg8.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        boolean z = true;
        int i = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                jE = h13VarC.E(i9eVar, 0);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new rej(i, jE);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        rej rejVar = (rej) obj;
        rejVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.j(i9eVar, 0, rejVar.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
