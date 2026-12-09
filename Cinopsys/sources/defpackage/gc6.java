package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gc6 implements sv5 {
    public static final gc6 a;
    private static final i9e descriptor;

    static {
        gc6 gc6Var = new gc6();
        a = gc6Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.HiddenItemBackup", gc6Var, 8);
        zlbVar.l("section", false);
        zlbVar.l("mediaType", false);
        zlbVar.l("backendId", true);
        zlbVar.l("traktId", true);
        zlbVar.l("seasonNumber", true);
        zlbVar.l("hiddenAt", false);
        zlbVar.l("rating", true);
        zlbVar.l("remoteConfirmed", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = ic6.i;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{zj7VarArr[0].getValue(), zj7VarArr[1].getValue(), rn3.C(ocgVar), rn3.C(y47Var), y47Var, ocgVar, rn3.C(te4.a), al1.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ic6.i;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iT = 0;
        boolean z2 = false;
        de6 de6Var = null;
        wh9 wh9Var = null;
        String str = null;
        Integer num = null;
        String strO = null;
        Double d = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    de6Var = (de6) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), de6Var);
                    i |= 1;
                    break;
                case 1:
                    wh9Var = (wh9) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), wh9Var);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) h13VarC.y(i9eVar, 3, y47.a, num);
                    i |= 8;
                    break;
                case 4:
                    iT = h13VarC.t(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strO = h13VarC.o(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    d = (Double) h13VarC.y(i9eVar, 6, te4.a, d);
                    i |= 64;
                    break;
                case 7:
                    z2 = h13VarC.z(i9eVar, 7);
                    i |= 128;
                    continue;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new ic6(i, de6Var, wh9Var, str, num, iT, strO, d, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ic6 ic6Var = (ic6) obj;
        ic6Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ic6.i;
        id7 id7Var = (id7) zj7VarArr[0].getValue();
        de6 de6Var = ic6Var.a;
        boolean z = ic6Var.h;
        Double d = ic6Var.g;
        int i = ic6Var.e;
        Integer num = ic6Var.d;
        String str = ic6Var.c;
        i13VarC.o(i9eVar, 0, id7Var, de6Var);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), ic6Var.b);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 3, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || i != -1) {
            i13VarC.v(4, i, i9eVar);
        }
        i13VarC.w(i9eVar, 5, ic6Var.f);
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 6, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 7, z);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
