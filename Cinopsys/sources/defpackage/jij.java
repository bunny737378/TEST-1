package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jij implements sv5 {
    public static final jij a;
    private static final i9e descriptor;

    static {
        jij jijVar = new jij();
        a = jijVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrEpisode", jijVar, 13);
        zlbVar.l("type", true);
        zlbVar.l("id", true);
        zlbVar.l("media_id", true);
        zlbVar.l("ids", true);
        zlbVar.l("title", true);
        zlbVar.l("season_number", true);
        zlbVar.l("number", true);
        zlbVar.l("runtime", true);
        zlbVar.l("air_date", true);
        zlbVar.l("air_datetime", true);
        zlbVar.l("still_path", true);
        zlbVar.l("milestone", true);
        zlbVar.l("community_rating", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        hg8 hg8Var = hg8.a;
        id7 id7VarC2 = rn3.C(hg8Var);
        id7 id7VarC3 = rn3.C(hg8Var);
        id7 id7VarC4 = rn3.C(tkj.a);
        id7 id7VarC5 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(bfj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str = null;
        String str2 = null;
        String str3 = null;
        dfj dfjVar = null;
        String str4 = null;
        int i = 0;
        String str5 = null;
        Long l = null;
        Long l2 = null;
        vkj vkjVar = null;
        String str6 = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    str2 = str2;
                    str = str;
                    break;
                case 0:
                    str5 = (String) h13VarC.y(i9eVar, 0, ocg.a, str5);
                    i |= 1;
                    str2 = str2;
                    str = str;
                    break;
                case 1:
                    str = str;
                    l = (Long) h13VarC.y(i9eVar, 1, hg8.a, l);
                    i |= 2;
                    str5 = str5;
                    str = str;
                    break;
                case 2:
                    l2 = (Long) h13VarC.y(i9eVar, 2, hg8.a, l2);
                    i |= 4;
                    str5 = str5;
                    l = l;
                    break;
                case 3:
                    vkjVar = (vkj) h13VarC.y(i9eVar, 3, tkj.a, vkjVar);
                    i |= 8;
                    str5 = str5;
                    l = l;
                    break;
                case 4:
                    str6 = (String) h13VarC.y(i9eVar, 4, ocg.a, str6);
                    i |= 16;
                    str5 = str5;
                    l = l;
                    break;
                case 5:
                    num = (Integer) h13VarC.y(i9eVar, 5, y47.a, num);
                    i |= 32;
                    str5 = str5;
                    l = l;
                    break;
                case 6:
                    num2 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num2);
                    i |= 64;
                    str5 = str5;
                    l = l;
                    break;
                case 7:
                    num3 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num3);
                    i |= 128;
                    str5 = str5;
                    l = l;
                    break;
                case 8:
                    str4 = (String) h13VarC.y(i9eVar, 8, ocg.a, str4);
                    i |= 256;
                    str5 = str5;
                    l = l;
                    break;
                case 9:
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i |= 512;
                    str5 = str5;
                    l = l;
                    break;
                case 10:
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i |= 1024;
                    str5 = str5;
                    l = l;
                    break;
                case 11:
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i |= 2048;
                    str5 = str5;
                    l = l;
                    break;
                case 12:
                    dfjVar = (dfj) h13VarC.y(i9eVar, 12, bfj.a, dfjVar);
                    i |= 4096;
                    str5 = str5;
                    l = l;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str7 = str2;
        h13VarC.a(i9eVar);
        return new lij(i, str5, l, l2, vkjVar, str6, num, num2, num3, str4, str3, str7, str, dfjVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lij lijVar = (lij) obj;
        lijVar.getClass();
        dfj dfjVar = lijVar.m;
        String str = lijVar.l;
        String str2 = lijVar.k;
        String str3 = lijVar.j;
        String str4 = lijVar.i;
        Integer num = lijVar.h;
        Integer num2 = lijVar.g;
        Integer num3 = lijVar.f;
        String str5 = lijVar.e;
        vkj vkjVar = lijVar.d;
        Long l = lijVar.c;
        Long l2 = lijVar.b;
        String str6 = lijVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 2, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 3, tkj.a, vkjVar);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 7, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || dfjVar != 0) {
            i13VarC.z(i9eVar, 12, bfj.a, dfjVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
