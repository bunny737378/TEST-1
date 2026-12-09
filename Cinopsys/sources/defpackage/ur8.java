package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ur8 implements sv5 {
    public static final ur8 a;
    private static final i9e descriptor;

    static {
        ur8 ur8Var = new ur8();
        a = ur8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistEpisodeRef", ur8Var, 8);
        zlbVar.l("season", true);
        zlbVar.l("number", true);
        zlbVar.l("name", true);
        zlbVar.l("title", true);
        zlbVar.l("still", true);
        zlbVar.l("runtime", true);
        zlbVar.l("ids", true);
        zlbVar.l("show", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        id7 id7VarC2 = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(xs8.a), rn3.C(t49.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num3 = null;
        zs8 zs8Var = null;
        v49 v49Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                    i |= 1;
                    break;
                case 1:
                    num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    break;
                case 5:
                    num3 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num3);
                    i |= 32;
                    break;
                case 6:
                    zs8Var = (zs8) h13VarC.y(i9eVar, 6, xs8.a, zs8Var);
                    i |= 64;
                    break;
                case 7:
                    v49Var = (v49) h13VarC.y(i9eVar, 7, t49.a, v49Var);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new wr8(i, num, num2, str, str2, str3, num3, zs8Var, v49Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wr8 wr8Var = (wr8) obj;
        wr8Var.getClass();
        v49 v49Var = wr8Var.h;
        zs8 zs8Var = wr8Var.g;
        Integer num = wr8Var.f;
        String str = wr8Var.e;
        String str2 = wr8Var.d;
        String str3 = wr8Var.c;
        Integer num2 = wr8Var.b;
        Integer num3 = wr8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num2);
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
        if (i13VarC.f(i9eVar) || zs8Var != null) {
            i13VarC.z(i9eVar, 6, xs8.a, zs8Var);
        }
        if (i13VarC.f(i9eVar) || v49Var != null) {
            i13VarC.z(i9eVar, 7, t49.a, v49Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
