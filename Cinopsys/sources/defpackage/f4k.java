package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f4k implements sv5 {
    public static final f4k a;
    private static final i9e descriptor;

    static {
        f4k f4kVar = new f4k();
        a = f4kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrUserHit", f4kVar, 6);
        zlbVar.l("id", true);
        zlbVar.l("name", true);
        zlbVar.l("username", true);
        zlbVar.l("image", true);
        zlbVar.l("plan", true);
        zlbVar.l("followers", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    break;
                case 4:
                    str4 = (String) h13VarC.y(i9eVar, 4, ocg.a, str4);
                    i |= 16;
                    break;
                case 5:
                    num = (Integer) h13VarC.y(i9eVar, 5, y47.a, num);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new h4k(i, l, str, str2, str3, str4, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        h4k h4kVar = (h4k) obj;
        h4kVar.getClass();
        Integer num = h4kVar.f;
        String str = h4kVar.e;
        String str2 = h4kVar.d;
        String str3 = h4kVar.c;
        String str4 = h4kVar.b;
        Long l = h4kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
