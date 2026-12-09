package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qob implements sv5 {
    public static final qob a;
    private static final i9e descriptor;

    static {
        qob qobVar = new qob();
        a = qobVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.PostSeasonNumber", qobVar, 1);
        zlbVar.l("number", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                iT = h13VarC.t(i9eVar, 0);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new sob(i, iT);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        sob sobVar = (sob) obj;
        sobVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.v(0, sobVar.a, i9eVar);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
