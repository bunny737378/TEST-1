package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e98 implements sv5 {
    public static final e98 a;
    private static final i9e descriptor;

    static {
        e98 e98Var = new e98();
        a = e98Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.LocalBackupBrowserKey", e98Var, 1);
        zlbVar.l("driveTab", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{al1.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                z2 = h13VarC.z(i9eVar, 0);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new g98(i, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        g98 g98Var = (g98) obj;
        g98Var.getClass();
        boolean z = g98Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 0, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
