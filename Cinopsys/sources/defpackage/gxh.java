package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gxh implements sv5 {
    public static final gxh a;
    private static final i9e descriptor;

    static {
        gxh gxhVar = new gxh();
        a = gxhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktEpisodeMinimal", gxhVar, 8);
        zlbVar.l("season", false);
        zlbVar.l("number", false);
        zlbVar.l("title", true);
        zlbVar.l("ids", false);
        zlbVar.l("first_aired", true);
        zlbVar.l("runtime", true);
        zlbVar.l("rating", true);
        zlbVar.l("images", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, y47Var, rn3.C(ocgVar), dxh.a, rn3.C(ocgVar), rn3.C(y47Var), rn3.C(te4.a), rn3.C(zyh.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        String str = null;
        fxh fxhVar = null;
        String str2 = null;
        Integer num = null;
        Double d = null;
        bzh bzhVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    iT2 = h13VarC.t(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    fxhVar = (fxh) h13VarC.s(i9eVar, 3, dxh.a, fxhVar);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                    i |= 16;
                    break;
                case 5:
                    num = (Integer) h13VarC.y(i9eVar, 5, y47.a, num);
                    i |= 32;
                    break;
                case 6:
                    d = (Double) h13VarC.y(i9eVar, 6, te4.a, d);
                    i |= 64;
                    break;
                case 7:
                    bzhVar = (bzh) h13VarC.y(i9eVar, 7, zyh.a, bzhVar);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new ixh(i, iT, iT2, str, fxhVar, str2, num, d, bzhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ixh ixhVar = (ixh) obj;
        ixhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = ixhVar.a;
        bzh bzhVar = ixhVar.h;
        Double d = ixhVar.g;
        Integer num = ixhVar.f;
        String str = ixhVar.e;
        String str2 = ixhVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.v(1, ixhVar.b, i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        i13VarC.o(i9eVar, 3, dxh.a, ixhVar.d);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 6, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || bzhVar != null) {
            i13VarC.z(i9eVar, 7, zyh.a, bzhVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
