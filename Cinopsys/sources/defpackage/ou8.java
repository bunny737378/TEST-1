package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ou8 implements sv5 {
    public static final ou8 a;
    private static final i9e descriptor;

    static {
        ou8 ou8Var = new ou8();
        a = ou8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistListCreateRequest", ou8Var, 2);
        zlbVar.l("name", false);
        zlbVar.l("private", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, al1.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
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
                z2 = h13VarC.z(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new qu8(i, strO, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qu8 qu8Var = (qu8) obj;
        qu8Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, qu8Var.a);
        i13VarC.n(i9eVar, 1, qu8Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
