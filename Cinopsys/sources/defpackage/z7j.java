package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z7j implements sv5 {
    public static final z7j a;
    private static final i9e descriptor;

    static {
        z7j z7jVar = new z7j();
        a = z7jVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.WatchlistShowItem", z7jVar, 6);
        zlbVar.l("rank", false);
        zlbVar.l("id", false);
        zlbVar.l("listed_at", false);
        zlbVar.l("notes", true);
        zlbVar.l("type", false);
        zlbVar.l("show", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, hg8.a, ocgVar, rn3.C(ocgVar), ocgVar, fai.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        int i = 0;
        int iT = 0;
        long jE = 0;
        String strO = null;
        String str = null;
        String strO2 = null;
        hai haiVar = null;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    jE = h13VarC.E(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strO = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                    i |= 8;
                    break;
                case 4:
                    strO2 = h13VarC.o(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    haiVar = (hai) h13VarC.s(i9eVar, 5, fai.a, haiVar);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new b8j(i, iT, jE, strO, str, strO2, haiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        b8j b8jVar = (b8j) obj;
        b8jVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = b8jVar.a;
        String str = b8jVar.d;
        i13VarC.v(0, i, i9eVar);
        i13VarC.j(i9eVar, 1, b8jVar.b);
        i13VarC.w(i9eVar, 2, b8jVar.c);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.w(i9eVar, 4, b8jVar.e);
        i13VarC.o(i9eVar, 5, fai.a, b8jVar.f);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
