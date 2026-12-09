package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gk2 implements sv5 {
    public static final gk2 a;
    private static final i9e descriptor;

    static {
        gk2 gk2Var = new gk2();
        a = gk2Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.CollectedItemBackup", gk2Var, 8);
        zlbVar.l("backendId", true);
        zlbVar.l("traktId", true);
        zlbVar.l("itemMediaType", false);
        zlbVar.l("collectedAt", false);
        zlbVar.l("updatedAt", true);
        zlbVar.l("collectedEpisodeCount", true);
        zlbVar.l("collectedSeasonCount", true);
        zlbVar.l("remoteConfirmed", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = ik2.i;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(y47Var), zj7VarArr[2].getValue(), ocgVar, rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), al1.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ik2.i;
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        String str = null;
        Integer num = null;
        wh9 wh9Var = null;
        String strO = null;
        String str2 = null;
        Integer num2 = null;
        Integer num3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    break;
                case 2:
                    wh9Var = (wh9) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), wh9Var);
                    i |= 4;
                    break;
                case 3:
                    strO = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                    i |= 16;
                    break;
                case 5:
                    num2 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num2);
                    i |= 32;
                    break;
                case 6:
                    num3 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num3);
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
        return new ik2(i, str, num, wh9Var, strO, str2, num2, num3, z2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ik2 ik2Var = (ik2) obj;
        ik2Var.getClass();
        Integer num = ik2Var.b;
        String str = ik2Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ik2.i;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        id7 id7Var = (id7) zj7VarArr[2].getValue();
        wh9 wh9Var = ik2Var.c;
        boolean z = ik2Var.h;
        Integer num2 = ik2Var.g;
        Integer num3 = ik2Var.f;
        String str2 = ik2Var.e;
        i13VarC.o(i9eVar, 2, id7Var, wh9Var);
        i13VarC.w(i9eVar, 3, ik2Var.d);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num2);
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
