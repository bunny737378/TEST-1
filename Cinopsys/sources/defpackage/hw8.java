package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hw8 implements sv5 {
    public static final hw8 a;
    private static final i9e descriptor;

    static {
        hw8 hw8Var = new hw8();
        a = hw8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistListUpdateRequest", hw8Var, 2);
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
        return new jw8(i, strO, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        jw8 jw8Var = (jw8) obj;
        jw8Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, jw8Var.a);
        i13VarC.n(i9eVar, 1, jw8Var.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
