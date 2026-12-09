package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rx9 implements sv5 {
    public static final rx9 a;
    private static final i9e descriptor;

    static {
        rx9 rx9Var = new rx9();
        a = rx9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.MovieDetailKey", rx9Var, 2);
        zlbVar.l("backendId", false);
        zlbVar.l("isAnime", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, rn3.C(al1.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        Boolean bool = null;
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
                bool = (Boolean) h13VarC.y(i9eVar, 1, al1.a, bool);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new tx9(i, bool, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tx9 tx9Var = (tx9) obj;
        tx9Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = tx9Var.a;
        Boolean bool = tx9Var.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 1, al1.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
