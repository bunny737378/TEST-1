package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k8i implements sv5 {
    public static final k8i a;
    private static final i9e descriptor;

    static {
        k8i k8iVar = new k8i();
        a = k8iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktSearchResult", k8iVar, 7);
        zlbVar.l("type", false);
        zlbVar.l("score", true);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("episode", true);
        zlbVar.l("person", true);
        zlbVar.l("list", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, rn3.C(te4.a), rn3.C(j1i.a), rn3.C(fai.a), rn3.C(xwh.a), rn3.C(f3i.a), rn3.C(lzh.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        Double d = null;
        l1i l1iVar = null;
        hai haiVar = null;
        zwh zwhVar = null;
        h3i h3iVar = null;
        nzh nzhVar = null;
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
                    d = (Double) h13VarC.y(i9eVar, 1, te4.a, d);
                    i |= 2;
                    break;
                case 2:
                    l1iVar = (l1i) h13VarC.y(i9eVar, 2, j1i.a, l1iVar);
                    i |= 4;
                    break;
                case 3:
                    haiVar = (hai) h13VarC.y(i9eVar, 3, fai.a, haiVar);
                    i |= 8;
                    break;
                case 4:
                    zwhVar = (zwh) h13VarC.y(i9eVar, 4, xwh.a, zwhVar);
                    i |= 16;
                    break;
                case 5:
                    h3iVar = (h3i) h13VarC.y(i9eVar, 5, f3i.a, h3iVar);
                    i |= 32;
                    break;
                case 6:
                    nzhVar = (nzh) h13VarC.y(i9eVar, 6, lzh.a, nzhVar);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new m8i(i, strO, d, l1iVar, haiVar, zwhVar, h3iVar, nzhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        m8i m8iVar = (m8i) obj;
        m8iVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = m8iVar.a;
        nzh nzhVar = m8iVar.g;
        h3i h3iVar = m8iVar.f;
        zwh zwhVar = m8iVar.e;
        hai haiVar = m8iVar.d;
        l1i l1iVar = m8iVar.c;
        Double d = m8iVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 1, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 2, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 3, fai.a, haiVar);
        }
        if (i13VarC.f(i9eVar) || zwhVar != null) {
            i13VarC.z(i9eVar, 4, xwh.a, zwhVar);
        }
        if (i13VarC.f(i9eVar) || h3iVar != null) {
            i13VarC.z(i9eVar, 5, f3i.a, h3iVar);
        }
        if (i13VarC.f(i9eVar) || nzhVar != null) {
            i13VarC.z(i9eVar, 6, lzh.a, nzhVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
