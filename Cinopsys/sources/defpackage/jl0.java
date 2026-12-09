package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jl0 implements sv5 {
    public static final jl0 a;
    private static final i9e descriptor;

    static {
        jl0 jl0Var = new jl0();
        a = jl0Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.AuthCallbackKey", jl0Var, 3);
        zlbVar.l("code", false);
        zlbVar.l("state", true);
        zlbVar.l("backend", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = ll0.d;
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), zj7VarArr[2].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ll0.d;
        boolean z = true;
        int i = 0;
        String strO = null;
        String str = null;
        wv0 wv0Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                wv0Var = (wv0) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), wv0Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new ll0(i, strO, str, wv0Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ll0 ll0Var = (ll0) obj;
        ll0Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ll0.d;
        String str = ll0Var.a;
        wv0 wv0Var = ll0Var.c;
        String str2 = ll0Var.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || wv0Var != wv0.u) {
            i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), wv0Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
