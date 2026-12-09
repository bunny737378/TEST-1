package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o58 implements sv5 {
    public static final o58 a;
    private static final i9e descriptor;

    static {
        o58 o58Var = new o58();
        a = o58Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.ListSeasonItem", o58Var, 1);
        zlbVar.l("ids", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{tyh.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        vyh vyhVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                vyhVar = (vyh) h13VarC.s(i9eVar, 0, tyh.a, vyhVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new q58(i, vyhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        q58 q58Var = (q58) obj;
        q58Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, tyh.a, q58Var.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
