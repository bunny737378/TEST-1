package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aa9 implements sv5 {
    public static final aa9 a;
    private static final i9e descriptor;

    static {
        aa9 aa9Var = new aa9();
        a = aa9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWriteIds", aa9Var, 1);
        zlbVar.l("tmdb", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new ca9(i, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ca9 ca9Var = (ca9) obj;
        ca9Var.getClass();
        Integer num = ca9Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 0, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
