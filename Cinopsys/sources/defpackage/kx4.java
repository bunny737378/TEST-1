package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kx4 implements sv5 {
    public static final kx4 a;
    private static final i9e descriptor;

    static {
        kx4 kx4Var = new kx4();
        a = kx4Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.EpisodeStats", kx4Var, 6);
        zlbVar.l("plays", true);
        zlbVar.l("watched", true);
        zlbVar.l("minutes", true);
        zlbVar.l("collected", true);
        zlbVar.l("ratings", true);
        zlbVar.l("comments", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var, y47Var, y47Var, y47Var, y47Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        int iT4 = 0;
        int iT5 = 0;
        int iT6 = 0;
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
                    iT2 = h13VarC.t(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iT3 = h13VarC.t(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    iT4 = h13VarC.t(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    iT5 = h13VarC.t(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    iT6 = h13VarC.t(i9eVar, 5);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new mx4(i, iT, iT2, iT3, iT4, iT5, iT6);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mx4 mx4Var = (mx4) obj;
        mx4Var.getClass();
        int i = mx4Var.f;
        int i2 = mx4Var.e;
        int i3 = mx4Var.d;
        int i4 = mx4Var.c;
        int i5 = mx4Var.b;
        int i6 = mx4Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || i6 != 0) {
            i13VarC.v(0, i6, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i5 != 0) {
            i13VarC.v(1, i5, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i4 != 0) {
            i13VarC.v(2, i4, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i3 != 0) {
            i13VarC.v(3, i3, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(4, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(5, i, i9eVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
