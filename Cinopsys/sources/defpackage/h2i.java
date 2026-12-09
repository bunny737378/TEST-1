package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h2i implements sv5 {
    public static final h2i a;
    private static final i9e descriptor;

    static {
        h2i h2iVar = new h2i();
        a = h2iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktNetwork", h2iVar, 3);
        zlbVar.l("name", false);
        zlbVar.l("country", true);
        zlbVar.l("ids", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), k2i.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String str = null;
        m2i m2iVar = null;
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
                m2iVar = (m2i) h13VarC.s(i9eVar, 2, k2i.a, m2iVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new j2i(i, strO, str, m2iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        j2i j2iVar = (j2i) obj;
        j2iVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = j2iVar.a;
        String str2 = j2iVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        i13VarC.o(i9eVar, 2, k2i.a, j2iVar.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
