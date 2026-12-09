package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xu8 implements sv5 {
    public static final xu8 a;
    private static final i9e descriptor;

    static {
        xu8 xu8Var = new xu8();
        a = xu8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistListItem", xu8Var, 8);
        zlbVar.l("id", true);
        zlbVar.l("rank", true);
        zlbVar.l("mediatype", true);
        zlbVar.l("ids", true);
        zlbVar.l("title", true);
        zlbVar.l("release_year", true);
        zlbVar.l("release_date", true);
        zlbVar.l("poster", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        hg8 hg8Var = hg8.a;
        id7 id7VarC = rn3.C(hg8Var);
        id7 id7VarC2 = rn3.C(hg8Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(ocgVar), rn3.C(xs8.a), rn3.C(ocgVar), rn3.C(y47.a), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Long l = null;
        Long l2 = null;
        String str = null;
        zs8 zs8Var = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                    i |= 1;
                    break;
                case 1:
                    l2 = (Long) h13VarC.y(i9eVar, 1, hg8.a, l2);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    zs8Var = (zs8) h13VarC.y(i9eVar, 3, xs8.a, zs8Var);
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
                    str3 = (String) h13VarC.y(i9eVar, 6, ocg.a, str3);
                    i |= 64;
                    break;
                case 7:
                    str4 = (String) h13VarC.y(i9eVar, 7, ocg.a, str4);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new zu8(i, l, l2, str, zs8Var, str2, num, str3, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zu8 zu8Var = (zu8) obj;
        zu8Var.getClass();
        String str = zu8Var.h;
        String str2 = zu8Var.g;
        Integer num = zu8Var.f;
        String str3 = zu8Var.e;
        zs8 zs8Var = zu8Var.d;
        String str4 = zu8Var.c;
        Long l = zu8Var.b;
        Long l2 = zu8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || zs8Var != null) {
            i13VarC.z(i9eVar, 3, xs8.a, zs8Var);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
