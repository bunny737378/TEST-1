package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gtg implements sv5 {
    public static final gtg a;
    private static final i9e descriptor;

    static {
        gtg gtgVar = new gtg();
        a = gtgVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.SyncQueueBackup", gtgVar, 9);
        zlbVar.l("operationType", false);
        zlbVar.l("mediaType", false);
        zlbVar.l("backendId", false);
        zlbVar.l("seasonNumber", true);
        zlbVar.l("episodeNumber", true);
        zlbVar.l("payload", true);
        zlbVar.l("createdAt", false);
        zlbVar.l("retryCount", true);
        zlbVar.l("lastError", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, ocgVar, ocgVar, rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), hg8.a, y47Var, rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        int i = 0;
        int iT = 0;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        long jE = 0;
        boolean z = true;
        String str2 = null;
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
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strO3 = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) h13VarC.y(i9eVar, 3, y47.a, num);
                    i |= 8;
                    break;
                case 4:
                    num2 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num2);
                    i |= 16;
                    break;
                case 5:
                    str = (String) h13VarC.y(i9eVar, 5, ocg.a, str);
                    i |= 32;
                    break;
                case 6:
                    jE = h13VarC.E(i9eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    iT = h13VarC.t(i9eVar, 7);
                    i |= 128;
                    break;
                case 8:
                    str2 = (String) h13VarC.y(i9eVar, 8, ocg.a, str2);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new itg(i, strO, strO2, strO3, num, num2, str, jE, iT, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        itg itgVar = (itg) obj;
        itgVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = itgVar.a;
        String str2 = itgVar.i;
        int i = itgVar.h;
        String str3 = itgVar.f;
        Integer num = itgVar.e;
        Integer num2 = itgVar.d;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, itgVar.b);
        i13VarC.w(i9eVar, 2, itgVar.c);
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str3);
        }
        i13VarC.j(i9eVar, 6, itgVar.g);
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(7, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
