package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z6j implements sv5 {
    public static final z6j a;
    private static final i9e descriptor;

    static {
        z6j z6jVar = new z6j();
        a = z6jVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.WatchingResponse", z6jVar, 7);
        zlbVar.l("expires_at", false);
        zlbVar.l("started_at", false);
        zlbVar.l("action", false);
        zlbVar.l("type", false);
        zlbVar.l("movie", true);
        zlbVar.l("episode", true);
        zlbVar.l("show", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(j1i.a);
        id7 id7VarC2 = rn3.C(xwh.a);
        id7 id7VarC3 = rn3.C(fai.a);
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, ocgVar, ocgVar, id7VarC, id7VarC2, id7VarC3};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        l1i l1iVar = null;
        zwh zwhVar = null;
        hai haiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strO3 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strO4 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    l1iVar = (l1i) h13VarC.y(i9eVar, 4, j1i.a, l1iVar);
                    i |= 16;
                    break;
                case 5:
                    zwhVar = (zwh) h13VarC.y(i9eVar, 5, xwh.a, zwhVar);
                    i |= 32;
                    break;
                case 6:
                    haiVar = (hai) h13VarC.y(i9eVar, 6, fai.a, haiVar);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new b7j(i, strO, strO2, strO3, strO4, l1iVar, zwhVar, haiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        b7j b7jVar = (b7j) obj;
        b7jVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = b7jVar.a;
        hai haiVar = b7jVar.g;
        zwh zwhVar = b7jVar.f;
        l1i l1iVar = b7jVar.e;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, b7jVar.b);
        i13VarC.w(i9eVar, 2, b7jVar.c);
        i13VarC.w(i9eVar, 3, b7jVar.d);
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 4, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || zwhVar != null) {
            i13VarC.z(i9eVar, 5, xwh.a, zwhVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 6, fai.a, haiVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
