package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b6f implements sv5 {
    public static final b6f a;
    private static final i9e descriptor;

    static {
        b6f b6fVar = new b6f();
        a = b6fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklCheckInMedia", b6fVar, 1);
        zlbVar.l("ids", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y5f.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        a6f a6fVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                a6fVar = (a6f) h13VarC.s(i9eVar, 0, y5f.a, a6fVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new d6f(i, a6fVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        d6f d6fVar = (d6f) obj;
        d6fVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, y5f.a, d6fVar.a);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
