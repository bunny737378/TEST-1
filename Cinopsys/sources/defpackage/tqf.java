package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tqf implements sv5 {
    public static final tqf a;
    private static final i9e descriptor;

    static {
        tqf tqfVar = new tqf();
        a = tqfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklUserSettingsResponse", tqfVar, 2);
        zlbVar.l("user", false);
        zlbVar.l("account", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{nqf.a, r2f.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        pqf pqfVar = null;
        t2f t2fVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                pqfVar = (pqf) h13VarC.s(i9eVar, 0, nqf.a, pqfVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                t2fVar = (t2f) h13VarC.s(i9eVar, 1, r2f.a, t2fVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new vqf(i, pqfVar, t2fVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vqf vqfVar = (vqf) obj;
        vqfVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, nqf.a, vqfVar.a);
        i13VarC.o(i9eVar, 1, r2f.a, vqfVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
