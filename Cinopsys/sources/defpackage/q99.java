package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q99 implements sv5 {
    public static final q99 a;
    private static final i9e descriptor;

    static {
        q99 q99Var = new q99();
        a = q99Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWriteEcho", q99Var, 1);
        zlbVar.l("ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(xs8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        zs8 zs8Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                zs8Var = (zs8) h13VarC.y(i9eVar, 0, xs8.a, zs8Var);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new s99(i, zs8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        s99 s99Var = (s99) obj;
        s99Var.getClass();
        zs8 zs8Var = s99Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || zs8Var != null) {
            i13VarC.z(i9eVar, 0, xs8.a, zs8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
