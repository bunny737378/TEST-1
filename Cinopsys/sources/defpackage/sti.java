package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sti implements sv5 {
    public static final sti a;
    private static final i9e descriptor;

    static {
        sti stiVar = new sti();
        a = stiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.UserCommentItem", stiVar, 7);
        zlbVar.l("type", true);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("list", true);
        zlbVar.l("comment", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(j1i.a), rn3.C(fai.a), rn3.C(z8i.a), rn3.C(gxh.a), rn3.C(lzh.a), rn3.C(wth.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        l1i l1iVar = null;
        hai haiVar = null;
        b9i b9iVar = null;
        ixh ixhVar = null;
        nzh nzhVar = null;
        yth ythVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    l1iVar = (l1i) h13VarC.y(i9eVar, 1, j1i.a, l1iVar);
                    i |= 2;
                    break;
                case 2:
                    haiVar = (hai) h13VarC.y(i9eVar, 2, fai.a, haiVar);
                    i |= 4;
                    break;
                case 3:
                    b9iVar = (b9i) h13VarC.y(i9eVar, 3, z8i.a, b9iVar);
                    i |= 8;
                    break;
                case 4:
                    ixhVar = (ixh) h13VarC.y(i9eVar, 4, gxh.a, ixhVar);
                    i |= 16;
                    break;
                case 5:
                    nzhVar = (nzh) h13VarC.y(i9eVar, 5, lzh.a, nzhVar);
                    i |= 32;
                    break;
                case 6:
                    ythVar = (yth) h13VarC.y(i9eVar, 6, wth.a, ythVar);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new uti(i, str, l1iVar, haiVar, b9iVar, ixhVar, nzhVar, ythVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        uti utiVar = (uti) obj;
        utiVar.getClass();
        yth ythVar = utiVar.g;
        nzh nzhVar = utiVar.f;
        ixh ixhVar = utiVar.e;
        b9i b9iVar = utiVar.d;
        hai haiVar = utiVar.c;
        l1i l1iVar = utiVar.b;
        String str = utiVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 1, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 2, fai.a, haiVar);
        }
        if (i13VarC.f(i9eVar) || b9iVar != null) {
            i13VarC.z(i9eVar, 3, z8i.a, b9iVar);
        }
        if (i13VarC.f(i9eVar) || ixhVar != null) {
            i13VarC.z(i9eVar, 4, gxh.a, ixhVar);
        }
        if (i13VarC.f(i9eVar) || nzhVar != null) {
            i13VarC.z(i9eVar, 5, lzh.a, nzhVar);
        }
        if (i13VarC.f(i9eVar) || ythVar != null) {
            i13VarC.z(i9eVar, 6, wth.a, ythVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
