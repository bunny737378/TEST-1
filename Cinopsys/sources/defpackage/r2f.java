package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r2f implements sv5 {
    public static final r2f a;
    private static final i9e descriptor;

    static {
        r2f r2fVar = new r2f();
        a = r2fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklAccount", r2fVar, 2);
        zlbVar.l("id", false);
        zlbVar.l("type", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{hg8.a, rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                jE = h13VarC.E(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new t2f(i, jE, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        t2f t2fVar = (t2f) obj;
        t2fVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        long j = t2fVar.a;
        String str = t2fVar.b;
        i13VarC.j(i9eVar, 0, j);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
