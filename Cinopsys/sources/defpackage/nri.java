package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nri implements sv5 {
    public static final nri a;
    private static final i9e descriptor;

    static {
        nri nriVar = new nri();
        a = nriVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.UpdateCommentRequest", nriVar, 3);
        zlbVar.l("comment", false);
        zlbVar.l("spoiler", true);
        zlbVar.l("gif", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, al1.a, rn3.C(ab7.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        String strO = null;
        wa7 wa7Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                z2 = h13VarC.z(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                wa7Var = (wa7) h13VarC.y(i9eVar, 2, ab7.a, wa7Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new pri(i, strO, z2, wa7Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pri priVar = (pri) obj;
        priVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = priVar.a;
        wa7 wa7Var = priVar.c;
        boolean z = priVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 1, z);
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
