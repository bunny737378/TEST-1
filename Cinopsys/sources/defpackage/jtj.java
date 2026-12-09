package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jtj implements sv5 {
    public static final jtj a;
    private static final i9e descriptor;

    static {
        jtj jtjVar = new jtj();
        a = jtjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrNextEpisode", jtjVar, 8);
        zlbVar.l("id", true);
        zlbVar.l("season_number", true);
        zlbVar.l("number", true);
        zlbVar.l("title", true);
        zlbVar.l("air_date", true);
        zlbVar.l("air_datetime", true);
        zlbVar.l("runtime", true);
        zlbVar.l("ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        y47 y47Var = y47.a;
        id7 id7VarC2 = rn3.C(y47Var);
        id7 id7VarC3 = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(tkj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Long l = null;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num3 = null;
        vkj vkjVar = null;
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
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    break;
                case 2:
                    num2 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num2);
                    i |= 4;
                    break;
                case 3:
                    str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) h13VarC.y(i9eVar, 5, ocg.a, str3);
                    i |= 32;
                    break;
                case 6:
                    num3 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num3);
                    i |= 64;
                    break;
                case 7:
                    vkjVar = (vkj) h13VarC.y(i9eVar, 7, tkj.a, vkjVar);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new ltj(i, l, num, num2, str, str2, str3, num3, vkjVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ltj ltjVar = (ltj) obj;
        ltjVar.getClass();
        vkj vkjVar = ltjVar.h;
        Integer num = ltjVar.g;
        String str = ltjVar.f;
        String str2 = ltjVar.e;
        String str3 = ltjVar.d;
        Integer num2 = ltjVar.c;
        Integer num3 = ltjVar.b;
        Long l = ltjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 6, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 7, tkj.a, vkjVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
