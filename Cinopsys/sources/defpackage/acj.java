package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class acj implements sv5 {
    public static final acj a;
    private static final i9e descriptor;

    static {
        acj acjVar = new acj();
        a = acjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrCalendarEpisode", acjVar, 9);
        zlbVar.l("id", true);
        zlbVar.l("media_id", true);
        zlbVar.l("air_datetime", true);
        zlbVar.l("season_number", true);
        zlbVar.l("number", true);
        zlbVar.l("milestone", true);
        zlbVar.l("episode_type", true);
        zlbVar.l("show", true);
        zlbVar.l("network", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        hg8 hg8Var = hg8.a;
        id7 id7VarC = rn3.C(hg8Var);
        id7 id7VarC2 = rn3.C(hg8Var);
        ocg ocgVar = ocg.a;
        id7 id7VarC3 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(qzj.a), rn3.C(ftj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        htj htjVar = null;
        Long l = null;
        Long l2 = null;
        String str = null;
        Integer num = null;
        Integer num2 = null;
        String str2 = null;
        String str3 = null;
        szj szjVar = null;
        int i = 0;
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
                    l2 = (Long) h13VarC.y(i9eVar, 1, hg8.a, l2);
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
                    num2 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num2);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) h13VarC.y(i9eVar, 5, ocg.a, str2);
                    i |= 32;
                    break;
                case 6:
                    str3 = (String) h13VarC.y(i9eVar, 6, ocg.a, str3);
                    i |= 64;
                    break;
                case 7:
                    szjVar = (szj) h13VarC.y(i9eVar, 7, qzj.a, szjVar);
                    i |= 128;
                    break;
                case 8:
                    htjVar = (htj) h13VarC.y(i9eVar, 8, ftj.a, htjVar);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new ccj(i, l, l2, str, num, num2, str2, str3, szjVar, htjVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ccj ccjVar = (ccj) obj;
        ccjVar.getClass();
        htj htjVar = ccjVar.i;
        szj szjVar = ccjVar.h;
        String str = ccjVar.g;
        String str2 = ccjVar.f;
        Integer num = ccjVar.e;
        Integer num2 = ccjVar.d;
        String str3 = ccjVar.c;
        Long l = ccjVar.b;
        Long l2 = ccjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || szjVar != null) {
            i13VarC.z(i9eVar, 7, qzj.a, szjVar);
        }
        if (i13VarC.f(i9eVar) || htjVar != null) {
            i13VarC.z(i9eVar, 8, ftj.a, htjVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
