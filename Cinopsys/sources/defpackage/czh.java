package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class czh implements sv5 {
    public static final czh a;
    private static final i9e descriptor;

    static {
        czh czhVar = new czh();
        a = czhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktLastActivities", czhVar, 11);
        zlbVar.l("all", false);
        zlbVar.l("movies", false);
        zlbVar.l("episodes", false);
        zlbVar.l("shows", false);
        zlbVar.l("seasons", false);
        zlbVar.l("comments", true);
        zlbVar.l("lists", true);
        zlbVar.l("watchlist", true);
        zlbVar.l("favorites", true);
        zlbVar.l("account", true);
        zlbVar.l("notes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{ocg.a, m1i.a, axh.a, iai.a, q8i.a, rn3.C(zth.a), rn3.C(ozh.a), rn3.C(ifi.a), rn3.C(mxh.a), rn3.C(wsh.a), rn3.C(w2i.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        y2i y2iVar = null;
        ysh yshVar = null;
        boolean z = true;
        oxh oxhVar = null;
        int i = 0;
        String strO = null;
        o1i o1iVar = null;
        cxh cxhVar = null;
        kai kaiVar = null;
        s8i s8iVar = null;
        buh buhVar = null;
        qzh qzhVar = null;
        kfi kfiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    o1iVar = (o1i) h13VarC.s(i9eVar, 1, m1i.a, o1iVar);
                    i |= 2;
                    break;
                case 2:
                    cxhVar = (cxh) h13VarC.s(i9eVar, 2, axh.a, cxhVar);
                    i |= 4;
                    break;
                case 3:
                    kaiVar = (kai) h13VarC.s(i9eVar, 3, iai.a, kaiVar);
                    i |= 8;
                    break;
                case 4:
                    s8iVar = (s8i) h13VarC.s(i9eVar, 4, q8i.a, s8iVar);
                    i |= 16;
                    break;
                case 5:
                    buhVar = (buh) h13VarC.y(i9eVar, 5, zth.a, buhVar);
                    i |= 32;
                    break;
                case 6:
                    qzhVar = (qzh) h13VarC.y(i9eVar, 6, ozh.a, qzhVar);
                    i |= 64;
                    break;
                case 7:
                    kfiVar = (kfi) h13VarC.y(i9eVar, 7, ifi.a, kfiVar);
                    i |= 128;
                    break;
                case 8:
                    oxhVar = (oxh) h13VarC.y(i9eVar, 8, mxh.a, oxhVar);
                    i |= 256;
                    break;
                case 9:
                    yshVar = (ysh) h13VarC.y(i9eVar, 9, wsh.a, yshVar);
                    i |= 512;
                    break;
                case 10:
                    y2iVar = (y2i) h13VarC.y(i9eVar, 10, w2i.a, y2iVar);
                    i |= 1024;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            z = z;
        }
        h13VarC.a(i9eVar);
        return new ezh(i, strO, o1iVar, cxhVar, kaiVar, s8iVar, buhVar, qzhVar, kfiVar, oxhVar, yshVar, y2iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ezh ezhVar = (ezh) obj;
        ezhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = ezhVar.a;
        y2i y2iVar = ezhVar.k;
        ysh yshVar = ezhVar.j;
        oxh oxhVar = ezhVar.i;
        kfi kfiVar = ezhVar.h;
        qzh qzhVar = ezhVar.g;
        buh buhVar = ezhVar.f;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.o(i9eVar, 1, m1i.a, ezhVar.b);
        i13VarC.o(i9eVar, 2, axh.a, ezhVar.c);
        i13VarC.o(i9eVar, 3, iai.a, ezhVar.d);
        i13VarC.o(i9eVar, 4, q8i.a, ezhVar.e);
        if (i13VarC.f(i9eVar) || buhVar != null) {
            i13VarC.z(i9eVar, 5, zth.a, buhVar);
        }
        if (i13VarC.f(i9eVar) || qzhVar != null) {
            i13VarC.z(i9eVar, 6, ozh.a, qzhVar);
        }
        if (i13VarC.f(i9eVar) || kfiVar != null) {
            i13VarC.z(i9eVar, 7, ifi.a, kfiVar);
        }
        if (i13VarC.f(i9eVar) || oxhVar != null) {
            i13VarC.z(i9eVar, 8, mxh.a, oxhVar);
        }
        if (i13VarC.f(i9eVar) || yshVar != null) {
            i13VarC.z(i9eVar, 9, wsh.a, yshVar);
        }
        if (i13VarC.f(i9eVar) || y2iVar != null) {
            i13VarC.z(i9eVar, 10, w2i.a, y2iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
