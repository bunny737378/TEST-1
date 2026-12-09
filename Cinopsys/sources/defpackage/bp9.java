package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bp9 implements sv5 {
    public static final bp9 a;
    private static final i9e descriptor;

    static {
        bp9 bp9Var = new bp9();
        a = bp9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.data.mirror.MirrorRow", bp9Var, 12);
        zlbVar.l("key", false);
        zlbVar.l("version", false);
        zlbVar.l("target", false);
        zlbVar.l("createdAt", false);
        zlbVar.l("intent", false);
        zlbVar.l("manual", true);
        zlbVar.l("overrideBackendId", true);
        zlbVar.l("overrideIsAnime", true);
        zlbVar.l("overrideSeason", true);
        zlbVar.l("overrideEpisode", true);
        zlbVar.l("attempts", true);
        zlbVar.l("retryAtMs", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = dp9.m;
        ocg ocgVar = ocg.a;
        hg8 hg8Var = hg8.a;
        al1 al1Var = al1.a;
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, ocgVar, zj7VarArr[2].getValue(), hg8Var, wm9.a, al1Var, rn3.C(ocgVar), al1Var, rn3.C(y47Var), rn3.C(y47Var), y47Var, hg8Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = dp9.m;
        long jE = 0;
        long jE2 = 0;
        Integer num = null;
        boolean z = true;
        String str = null;
        Integer num2 = null;
        int i = 0;
        String strO = null;
        String strO2 = null;
        wv0 wv0Var = null;
        ym9 ym9Var = null;
        boolean z2 = false;
        boolean z3 = false;
        int iT = 0;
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
                    wv0Var = (wv0) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), wv0Var);
                    i |= 4;
                    break;
                case 3:
                    jE = h13VarC.E(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    ym9Var = (ym9) h13VarC.s(i9eVar, 4, wm9.a, ym9Var);
                    i |= 16;
                    break;
                case 5:
                    z2 = h13VarC.z(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    str = (String) h13VarC.y(i9eVar, 6, ocg.a, str);
                    i |= 64;
                    break;
                case 7:
                    z3 = h13VarC.z(i9eVar, 7);
                    i |= 128;
                    break;
                case 8:
                    num2 = (Integer) h13VarC.y(i9eVar, 8, y47.a, num2);
                    i |= 256;
                    break;
                case 9:
                    num = (Integer) h13VarC.y(i9eVar, 9, y47.a, num);
                    i |= 512;
                    break;
                case 10:
                    iT = h13VarC.t(i9eVar, 10);
                    i |= 1024;
                    break;
                case 11:
                    jE2 = h13VarC.E(i9eVar, 11);
                    i |= 2048;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new dp9(i, strO, strO2, wv0Var, jE, ym9Var, z2, str, z3, num2, num, iT, jE2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dp9 dp9Var = (dp9) obj;
        dp9Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = dp9.m;
        String str = dp9Var.a;
        long j = dp9Var.l;
        int i = dp9Var.k;
        Integer num = dp9Var.j;
        Integer num2 = dp9Var.i;
        boolean z = dp9Var.h;
        String str2 = dp9Var.g;
        boolean z2 = dp9Var.f;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, dp9Var.b);
        i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), dp9Var.c);
        i13VarC.j(i9eVar, 3, dp9Var.d);
        i13VarC.o(i9eVar, 4, wm9.a, dp9Var.e);
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 5, z2);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 7, z);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 8, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 9, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(10, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || j != 0) {
            i13VarC.j(i9eVar, 11, j);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
