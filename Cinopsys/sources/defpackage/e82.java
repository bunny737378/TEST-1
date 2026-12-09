package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e82 implements sv5 {
    public static final e82 a;
    private static final i9e descriptor;

    static {
        e82 e82Var = new e82();
        a = e82Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.CheckInRequest", e82Var, 4);
        zlbVar.l("movie", true);
        zlbVar.l("episode", true);
        zlbVar.l("show", true);
        zlbVar.l("message", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        p62 p62Var = p62.a;
        return new id7[]{rn3.C(p62Var), rn3.C(p62Var), rn3.C(p62Var), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        r62 r62Var = null;
        r62 r62Var2 = null;
        r62 r62Var3 = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                r62Var = (r62) h13VarC.y(i9eVar, 0, p62.a, r62Var);
                i |= 1;
            } else if (iK == 1) {
                r62Var2 = (r62) h13VarC.y(i9eVar, 1, p62.a, r62Var2);
                i |= 2;
            } else if (iK == 2) {
                r62Var3 = (r62) h13VarC.y(i9eVar, 2, p62.a, r62Var3);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new h82(i, r62Var, r62Var2, r62Var3, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        h82 h82Var = (h82) obj;
        h82Var.getClass();
        String str = h82Var.d;
        r62 r62Var = h82Var.c;
        r62 r62Var2 = h82Var.b;
        r62 r62Var3 = h82Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || r62Var3 != null) {
            i13VarC.z(i9eVar, 0, p62.a, r62Var3);
        }
        if (i13VarC.f(i9eVar) || r62Var2 != null) {
            i13VarC.z(i9eVar, 1, p62.a, r62Var2);
        }
        if (i13VarC.f(i9eVar) || r62Var != null) {
            i13VarC.z(i9eVar, 2, p62.a, r62Var);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
