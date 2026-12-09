package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kjj implements sv5 {
    public static final kjj a;
    private static final i9e descriptor;

    static {
        kjj kjjVar = new kjj();
        a = kjjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrFeedItem", kjjVar, 15);
        zlbVar.l("type", true);
        zlbVar.l("at", true);
        zlbVar.l("user", true);
        zlbVar.l("title", true);
        zlbVar.l("subtitle", true);
        zlbVar.l("media_id", true);
        zlbVar.l("target", true);
        zlbVar.l("rating", true);
        zlbVar.l("list_id", true);
        zlbVar.l("id", true);
        zlbVar.l("ids", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("still_path", true);
        zlbVar.l("season_number", true);
        zlbVar.l("number", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(u4k.a);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        hg8 hg8Var = hg8.a;
        id7 id7VarC6 = rn3.C(hg8Var);
        id7 id7VarC7 = rn3.C(ocgVar);
        id7 id7VarC8 = rn3.C(te4.a);
        id7 id7VarC9 = rn3.C(hg8Var);
        id7 id7VarC10 = rn3.C(ocgVar);
        id7 id7VarC11 = rn3.C(tkj.a);
        id7 id7VarC12 = rn3.C(ocgVar);
        id7 id7VarC13 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, id7VarC12, id7VarC13, rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        String str2;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str3 = null;
        vkj vkjVar = null;
        String str4 = null;
        String str5 = null;
        Long l = null;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        w4k w4kVar = null;
        String str6 = null;
        String str7 = null;
        Long l2 = null;
        String str8 = null;
        Double d = null;
        boolean z = true;
        String str9 = null;
        String str10 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str9;
                    z = false;
                    vkjVar = vkjVar;
                    str6 = str6;
                    str9 = str;
                    str3 = str3;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str9);
                    i |= 1;
                    vkjVar = vkjVar;
                    w4kVar = w4kVar;
                    str6 = str6;
                    str9 = str;
                    str3 = str3;
                    break;
                case 1:
                    str2 = str6;
                    str10 = (String) h13VarC.y(i9eVar, 1, ocg.a, str10);
                    i |= 2;
                    w4kVar = w4kVar;
                    str6 = str2;
                    str3 = str3;
                    break;
                case 2:
                    str2 = str6;
                    w4kVar = (w4k) h13VarC.y(i9eVar, 2, u4k.a, w4kVar);
                    i |= 4;
                    str6 = str2;
                    str3 = str3;
                    break;
                case 3:
                    str3 = str3;
                    str6 = (String) h13VarC.y(i9eVar, 3, ocg.a, str6);
                    i |= 8;
                    w4kVar = w4kVar;
                    str3 = str3;
                    break;
                case 4:
                    str7 = (String) h13VarC.y(i9eVar, 4, ocg.a, str7);
                    i |= 16;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                case 5:
                    l2 = (Long) h13VarC.y(i9eVar, 5, hg8.a, l2);
                    i |= 32;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                case 6:
                    str8 = (String) h13VarC.y(i9eVar, 6, ocg.a, str8);
                    i |= 64;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                case 7:
                    d = (Double) h13VarC.y(i9eVar, 7, te4.a, d);
                    i |= 128;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                case 8:
                    l = (Long) h13VarC.y(i9eVar, 8, hg8.a, l);
                    i |= 256;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                case 9:
                    str4 = (String) h13VarC.y(i9eVar, 9, ocg.a, str4);
                    i |= 512;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                case 10:
                    vkjVar = (vkj) h13VarC.y(i9eVar, 10, tkj.a, vkjVar);
                    i |= 1024;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                case 11:
                    str3 = (String) h13VarC.y(i9eVar, 11, ocg.a, str3);
                    i |= 2048;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                case 12:
                    str5 = (String) h13VarC.y(i9eVar, 12, ocg.a, str5);
                    i |= 4096;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    num = (Integer) h13VarC.y(i9eVar, 13, y47.a, num);
                    i |= 8192;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                case 14:
                    num2 = (Integer) h13VarC.y(i9eVar, 14, y47.a, num2);
                    i |= 16384;
                    w4kVar = w4kVar;
                    str6 = str6;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str11 = str3;
        String str12 = str6;
        h13VarC.a(i9eVar);
        return new mjj(i, str9, str10, w4kVar, str12, str7, l2, str8, d, l, str4, vkjVar, str11, str5, num, num2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mjj mjjVar = (mjj) obj;
        mjjVar.getClass();
        Integer num = mjjVar.o;
        Integer num2 = mjjVar.n;
        String str = mjjVar.m;
        String str2 = mjjVar.l;
        vkj vkjVar = mjjVar.k;
        String str3 = mjjVar.j;
        Long l = mjjVar.i;
        Double d = mjjVar.h;
        String str4 = mjjVar.g;
        Long l2 = mjjVar.f;
        String str5 = mjjVar.e;
        String str6 = mjjVar.d;
        w4k w4kVar = mjjVar.c;
        String str7 = mjjVar.b;
        String str8 = mjjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || w4kVar != null) {
            i13VarC.z(i9eVar, 2, u4k.a, w4kVar);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 5, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 7, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 8, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 10, tkj.a, vkjVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != 0) {
            i13VarC.z(i9eVar, 12, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num2 != 0) {
            i13VarC.z(i9eVar, 13, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 14, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
