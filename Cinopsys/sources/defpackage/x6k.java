package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x6k implements sv5 {
    public static final x6k a;
    private static final i9e descriptor;

    static {
        x6k x6kVar = new x6k();
        a = x6kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrWriteResponse", x6kVar, 3);
        zlbVar.l("notFound", true);
        zlbVar.l("errored", true);
        zlbVar.l("added", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ab7 ab7Var = ab7.a;
        return new id7[]{rn3.C(ab7Var), rn3.C(ab7Var), rn3.C(ab7Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        wa7 wa7Var = null;
        wa7 wa7Var2 = null;
        wa7 wa7Var3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                wa7Var = (wa7) h13VarC.y(i9eVar, 0, ab7.a, wa7Var);
                i |= 1;
            } else if (iK == 1) {
                wa7Var2 = (wa7) h13VarC.y(i9eVar, 1, ab7.a, wa7Var2);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                wa7Var3 = (wa7) h13VarC.y(i9eVar, 2, ab7.a, wa7Var3);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new z6k(i, wa7Var, wa7Var2, wa7Var3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        z6k z6kVar = (z6k) obj;
        z6kVar.getClass();
        wa7 wa7Var = z6kVar.c;
        wa7 wa7Var2 = z6kVar.b;
        wa7 wa7Var3 = z6kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || wa7Var3 != null) {
            i13VarC.z(i9eVar, 0, ab7.a, wa7Var3);
        }
        if (i13VarC.f(i9eVar) || wa7Var2 != null) {
            i13VarC.z(i9eVar, 1, ab7.a, wa7Var2);
        }
        if (i13VarC.f(i9eVar) || wa7Var != null) {
            i13VarC.z(i9eVar, 2, ab7.a, wa7Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
