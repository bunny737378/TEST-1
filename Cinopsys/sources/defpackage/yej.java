package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yej implements sv5 {
    public static final yej a;
    private static final i9e descriptor;

    static {
        yej yejVar = new yej();
        a = yejVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrCommentUserState", yejVar, 1);
        zlbVar.l("like", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ldj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        ndj ndjVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                ndjVar = (ndj) h13VarC.y(i9eVar, 0, ldj.a, ndjVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new afj(i, ndjVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        afj afjVar = (afj) obj;
        afjVar.getClass();
        ndj ndjVar = afjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || ndjVar != null) {
            i13VarC.z(i9eVar, 0, ldj.a, ndjVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
