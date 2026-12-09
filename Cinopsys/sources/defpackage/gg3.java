package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gg3 implements sv5 {
    public static final gg3 a;
    private static final i9e descriptor;

    static {
        gg3 gg3Var = new gg3();
        a = gg3Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.CreateCommentRequest", gg3Var, 8);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("list", true);
        zlbVar.l("comment", false);
        zlbVar.l("spoiler", true);
        zlbVar.l("gif", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        vr2 vr2Var = vr2.a;
        return new id7[]{rn3.C(vr2Var), rn3.C(vr2Var), rn3.C(vr2Var), rn3.C(vr2Var), rn3.C(vr2Var), ocg.a, al1.a, rn3.C(cuh.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        xr2 xr2Var = null;
        xr2 xr2Var2 = null;
        xr2 xr2Var3 = null;
        xr2 xr2Var4 = null;
        xr2 xr2Var5 = null;
        String strO = null;
        euh euhVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    xr2Var = (xr2) h13VarC.y(i9eVar, 0, vr2.a, xr2Var);
                    i |= 1;
                    break;
                case 1:
                    xr2Var2 = (xr2) h13VarC.y(i9eVar, 1, vr2.a, xr2Var2);
                    i |= 2;
                    break;
                case 2:
                    xr2Var3 = (xr2) h13VarC.y(i9eVar, 2, vr2.a, xr2Var3);
                    i |= 4;
                    break;
                case 3:
                    xr2Var4 = (xr2) h13VarC.y(i9eVar, 3, vr2.a, xr2Var4);
                    i |= 8;
                    break;
                case 4:
                    xr2Var5 = (xr2) h13VarC.y(i9eVar, 4, vr2.a, xr2Var5);
                    i |= 16;
                    break;
                case 5:
                    strO = h13VarC.o(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    z2 = h13VarC.z(i9eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    euhVar = (euh) h13VarC.y(i9eVar, 7, cuh.a, euhVar);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new ig3(i, xr2Var, xr2Var2, xr2Var3, xr2Var4, xr2Var5, strO, z2, euhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ig3 ig3Var = (ig3) obj;
        ig3Var.getClass();
        xr2 xr2Var = ig3Var.e;
        xr2 xr2Var2 = ig3Var.d;
        xr2 xr2Var3 = ig3Var.c;
        xr2 xr2Var4 = ig3Var.b;
        xr2 xr2Var5 = ig3Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || xr2Var5 != null) {
            i13VarC.z(i9eVar, 0, vr2.a, xr2Var5);
        }
        if (i13VarC.f(i9eVar) || xr2Var4 != null) {
            i13VarC.z(i9eVar, 1, vr2.a, xr2Var4);
        }
        if (i13VarC.f(i9eVar) || xr2Var3 != null) {
            i13VarC.z(i9eVar, 2, vr2.a, xr2Var3);
        }
        if (i13VarC.f(i9eVar) || xr2Var2 != null) {
            i13VarC.z(i9eVar, 3, vr2.a, xr2Var2);
        }
        if (i13VarC.f(i9eVar) || xr2Var != null) {
            i13VarC.z(i9eVar, 4, vr2.a, xr2Var);
        }
        String str = ig3Var.f;
        euh euhVar = ig3Var.h;
        boolean z = ig3Var.g;
        i13VarC.w(i9eVar, 5, str);
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 6, z);
        }
        if (i13VarC.f(i9eVar) || euhVar != null) {
            i13VarC.z(i9eVar, 7, cuh.a, euhVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
