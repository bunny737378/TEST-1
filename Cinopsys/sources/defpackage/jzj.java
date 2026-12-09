package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jzj implements sv5 {
    public static final jzj a;
    private static final i9e descriptor;

    static {
        jzj jzjVar = new jzj();
        a = jzjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrSeason", jzjVar, 10);
        zlbVar.l("type", true);
        zlbVar.l("id", true);
        zlbVar.l("media_id", true);
        zlbVar.l("number", true);
        zlbVar.l("ids", true);
        zlbVar.l("air_date", true);
        zlbVar.l("title", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("episode_count", true);
        zlbVar.l("episodes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = lzj.k;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        hg8 hg8Var = hg8.a;
        id7 id7VarC2 = rn3.C(hg8Var);
        id7 id7VarC3 = rn3.C(hg8Var);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, rn3.C(y47Var), rn3.C(tkj.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C((id7) zj7VarArr[9].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = lzj.k;
        List list = null;
        Integer num = null;
        boolean z = true;
        String str = null;
        int i = 0;
        String str2 = null;
        Long l = null;
        Long l2 = null;
        Integer num2 = null;
        vkj vkjVar = null;
        String str3 = null;
        String str4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str2 = (String) h13VarC.y(i9eVar, 0, ocg.a, str2);
                    i |= 1;
                    break;
                case 1:
                    l = (Long) h13VarC.y(i9eVar, 1, hg8.a, l);
                    i |= 2;
                    break;
                case 2:
                    l2 = (Long) h13VarC.y(i9eVar, 2, hg8.a, l2);
                    i |= 4;
                    break;
                case 3:
                    num2 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num2);
                    i |= 8;
                    break;
                case 4:
                    vkjVar = (vkj) h13VarC.y(i9eVar, 4, tkj.a, vkjVar);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) h13VarC.y(i9eVar, 5, ocg.a, str3);
                    i |= 32;
                    break;
                case 6:
                    str4 = (String) h13VarC.y(i9eVar, 6, ocg.a, str4);
                    i |= 64;
                    break;
                case 7:
                    str = (String) h13VarC.y(i9eVar, 7, ocg.a, str);
                    i |= 128;
                    break;
                case 8:
                    num = (Integer) h13VarC.y(i9eVar, 8, y47.a, num);
                    i |= 256;
                    break;
                case 9:
                    list = (List) h13VarC.y(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            zj7VarArr = zj7VarArr;
        }
        h13VarC.a(i9eVar);
        return new lzj(i, str2, l, l2, num2, vkjVar, str3, str4, str, num, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lzj lzjVar = (lzj) obj;
        lzjVar.getClass();
        List list = lzjVar.j;
        Integer num = lzjVar.i;
        String str = lzjVar.h;
        String str2 = lzjVar.g;
        String str3 = lzjVar.f;
        vkj vkjVar = lzjVar.e;
        Integer num2 = lzjVar.d;
        Long l = lzjVar.c;
        Long l2 = lzjVar.b;
        String str4 = lzjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = lzj.k;
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 2, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 4, tkj.a, vkjVar);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 8, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
