package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class efj implements sv5 {
    public static final efj a;
    private static final i9e descriptor;

    static {
        efj efjVar = new efj();
        a = efjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrCompactItem", efjVar, 15);
        zlbVar.l("type", true);
        zlbVar.l("id", true);
        zlbVar.l("ids", true);
        zlbVar.l("show_id", true);
        zlbVar.l("show_ids", true);
        zlbVar.l("season_id", true);
        zlbVar.l("season_number", true);
        zlbVar.l("number", true);
        zlbVar.l("play_id", true);
        zlbVar.l("watched_at", true);
        zlbVar.l("watched_at_unknown", true);
        zlbVar.l("status", true);
        zlbVar.l("tracked_at", true);
        zlbVar.l("rating", true);
        zlbVar.l("rated_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        hg8 hg8Var = hg8.a;
        id7 id7VarC2 = rn3.C(hg8Var);
        tkj tkjVar = tkj.a;
        id7 id7VarC3 = rn3.C(tkjVar);
        id7 id7VarC4 = rn3.C(hg8Var);
        id7 id7VarC5 = rn3.C(tkjVar);
        id7 id7VarC6 = rn3.C(hg8Var);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(al1.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(te4.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        Long l;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str2 = null;
        Boolean bool = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i = 0;
        Double d = null;
        String str6 = null;
        vkj vkjVar = null;
        Long l2 = null;
        vkj vkjVar2 = null;
        Long l3 = null;
        Integer num = null;
        Integer num2 = null;
        boolean z = true;
        String str7 = null;
        Long l4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str7;
                    z = false;
                    bool = bool;
                    l2 = l2;
                    str7 = str;
                    str2 = str2;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str7);
                    i |= 1;
                    bool = bool;
                    vkjVar = vkjVar;
                    l2 = l2;
                    str7 = str;
                    str2 = str2;
                    break;
                case 1:
                    l = l2;
                    l4 = (Long) h13VarC.y(i9eVar, 1, hg8.a, l4);
                    i |= 2;
                    vkjVar = vkjVar;
                    l2 = l;
                    str2 = str2;
                    break;
                case 2:
                    l = l2;
                    vkjVar = (vkj) h13VarC.y(i9eVar, 2, tkj.a, vkjVar);
                    i |= 4;
                    l2 = l;
                    str2 = str2;
                    break;
                case 3:
                    str2 = str2;
                    l2 = (Long) h13VarC.y(i9eVar, 3, hg8.a, l2);
                    i |= 8;
                    vkjVar = vkjVar;
                    str2 = str2;
                    break;
                case 4:
                    vkjVar2 = (vkj) h13VarC.y(i9eVar, 4, tkj.a, vkjVar2);
                    i |= 16;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                case 5:
                    l3 = (Long) h13VarC.y(i9eVar, 5, hg8.a, l3);
                    i |= 32;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                case 6:
                    num = (Integer) h13VarC.y(i9eVar, 6, y47.a, num);
                    i |= 64;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                case 7:
                    num2 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num2);
                    i |= 128;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                case 8:
                    str5 = (String) h13VarC.y(i9eVar, 8, ocg.a, str5);
                    i |= 256;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                case 9:
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i |= 512;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                case 10:
                    bool = (Boolean) h13VarC.y(i9eVar, 10, al1.a, bool);
                    i |= 1024;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                case 11:
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i |= 2048;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                case 12:
                    str4 = (String) h13VarC.y(i9eVar, 12, ocg.a, str4);
                    i |= 4096;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    d = (Double) h13VarC.y(i9eVar, 13, te4.a, d);
                    i |= 8192;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                case 14:
                    str6 = (String) h13VarC.y(i9eVar, 14, ocg.a, str6);
                    i |= 16384;
                    vkjVar = vkjVar;
                    l2 = l2;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str8 = str2;
        Long l5 = l2;
        h13VarC.a(i9eVar);
        return new gfj(i, str7, l4, vkjVar, l5, vkjVar2, l3, num, num2, str5, str3, bool, str8, str4, d, str6);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gfj gfjVar = (gfj) obj;
        gfjVar.getClass();
        String str = gfjVar.o;
        Double d = gfjVar.n;
        String str2 = gfjVar.m;
        String str3 = gfjVar.l;
        Boolean bool = gfjVar.k;
        String str4 = gfjVar.j;
        String str5 = gfjVar.i;
        Integer num = gfjVar.h;
        Integer num2 = gfjVar.g;
        Long l = gfjVar.f;
        vkj vkjVar = gfjVar.e;
        Long l2 = gfjVar.d;
        vkj vkjVar2 = gfjVar.c;
        Long l3 = gfjVar.b;
        String str6 = gfjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || l3 != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l3);
        }
        if (i13VarC.f(i9eVar) || vkjVar2 != null) {
            i13VarC.z(i9eVar, 2, tkj.a, vkjVar2);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 3, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 4, tkj.a, vkjVar);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 5, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 7, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 10, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != 0) {
            i13VarC.z(i9eVar, 12, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || d != 0) {
            i13VarC.z(i9eVar, 13, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
