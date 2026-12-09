package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gr9 implements sv5 {
    public static final gr9 a;
    private static final i9e descriptor;

    static {
        gr9 gr9Var = new gr9();
        a = gr9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.moderation.ModerationReportComment", gr9Var, 9);
        zlbVar.l("id", false);
        zlbVar.l("text", true);
        zlbVar.l("url", true);
        zlbVar.l("linkType", true);
        zlbVar.l("createdAt", true);
        zlbVar.l("parentId", true);
        zlbVar.l("language", true);
        zlbVar.l("spoiler", true);
        zlbVar.l("likes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        hg8 hg8Var = hg8.a;
        ocg ocgVar = ocg.a;
        return new id7[]{hg8Var, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(hg8Var), rn3.C(ocgVar), al1.a, rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        long jE = 0;
        String str = null;
        Integer num = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Long l = null;
        int i = 0;
        boolean z = false;
        boolean z2 = true;
        while (z2) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z2 = false;
                    continue;
                case 0:
                    jE = h13VarC.E(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) h13VarC.y(i9eVar, 3, ocg.a, str4);
                    i |= 8;
                    break;
                case 4:
                    str5 = (String) h13VarC.y(i9eVar, 4, ocg.a, str5);
                    i |= 16;
                    break;
                case 5:
                    l = (Long) h13VarC.y(i9eVar, 5, hg8.a, l);
                    i |= 32;
                    break;
                case 6:
                    str = (String) h13VarC.y(i9eVar, 6, ocg.a, str);
                    i |= 64;
                    break;
                case 7:
                    z = h13VarC.z(i9eVar, 7);
                    i |= 128;
                    break;
                case 8:
                    num = (Integer) h13VarC.y(i9eVar, 8, y47.a, num);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new ir9(i, jE, str2, str3, str4, str5, l, str, z, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ir9 ir9Var = (ir9) obj;
        ir9Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        long j = ir9Var.a;
        Integer num = ir9Var.i;
        boolean z = ir9Var.h;
        String str = ir9Var.g;
        Long l = ir9Var.f;
        String str2 = ir9Var.e;
        String str3 = ir9Var.d;
        String str4 = ir9Var.c;
        String str5 = ir9Var.b;
        i13VarC.j(i9eVar, 0, j);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 5, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || z) {
            i13VarC.n(i9eVar, 7, z);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 8, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
