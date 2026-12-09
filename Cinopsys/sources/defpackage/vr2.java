package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vr2 implements sv5 {
    public static final vr2 a;
    private static final i9e descriptor;

    static {
        vr2 vr2Var = new vr2();
        a = vr2Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.CommentTraktIdWrapper", vr2Var, 1);
        zlbVar.l("ids", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{sr2.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        ur2 ur2Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                ur2Var = (ur2) h13VarC.s(i9eVar, 0, sr2.a, ur2Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new xr2(i, ur2Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xr2 xr2Var = (xr2) obj;
        xr2Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, sr2.a, xr2Var.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
