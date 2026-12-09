package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j48 implements sv5 {
    public static final j48 a;
    private static final i9e descriptor;

    static {
        j48 j48Var = new j48();
        a = j48Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.ListItemsResponse", j48Var, 4);
        zlbVar.l("added", true);
        zlbVar.l("deleted", true);
        zlbVar.l("existing", true);
        zlbVar.l("not_found", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        a48 a48Var = a48.a;
        return new id7[]{rn3.C(a48Var), rn3.C(a48Var), rn3.C(a48Var), rn3.C(d48.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        c48 c48Var = null;
        c48 c48Var2 = null;
        c48 c48Var3 = null;
        f48 f48Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                c48Var = (c48) h13VarC.y(i9eVar, 0, a48.a, c48Var);
                i |= 1;
            } else if (iK == 1) {
                c48Var2 = (c48) h13VarC.y(i9eVar, 1, a48.a, c48Var2);
                i |= 2;
            } else if (iK == 2) {
                c48Var3 = (c48) h13VarC.y(i9eVar, 2, a48.a, c48Var3);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                f48Var = (f48) h13VarC.y(i9eVar, 3, d48.a, f48Var);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new l48(i, c48Var, c48Var2, c48Var3, f48Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        l48 l48Var = (l48) obj;
        l48Var.getClass();
        f48 f48Var = l48Var.d;
        c48 c48Var = l48Var.c;
        c48 c48Var2 = l48Var.b;
        c48 c48Var3 = l48Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || c48Var3 != null) {
            i13VarC.z(i9eVar, 0, a48.a, c48Var3);
        }
        if (i13VarC.f(i9eVar) || c48Var2 != null) {
            i13VarC.z(i9eVar, 1, a48.a, c48Var2);
        }
        if (i13VarC.f(i9eVar) || c48Var != null) {
            i13VarC.z(i9eVar, 2, a48.a, c48Var);
        }
        if (i13VarC.f(i9eVar) || f48Var != null) {
            i13VarC.z(i9eVar, 3, d48.a, f48Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
