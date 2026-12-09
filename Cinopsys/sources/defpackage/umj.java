package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class umj implements sv5 {
    public static final umj a;
    private static final i9e descriptor;

    static {
        umj umjVar = new umj();
        a = umjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrListItem", umjVar, 20);
        zlbVar.l("type", true);
        zlbVar.l("id", true);
        zlbVar.l("ids", true);
        zlbVar.l("title", true);
        zlbVar.l("name", true);
        zlbVar.l("overview", true);
        zlbVar.l("number", true);
        zlbVar.l("season_number", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("still_path", true);
        zlbVar.l("profile_path", true);
        zlbVar.l("release_date", true);
        zlbVar.l("first_air_date", true);
        zlbVar.l("air_date", true);
        zlbVar.l("runtime", true);
        zlbVar.l("show", true);
        zlbVar.l("media", true);
        zlbVar.l("list_item_id", true);
        zlbVar.l("list_item_rank", true);
        zlbVar.l("list_item_created_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        hg8 hg8Var = hg8.a;
        id7 id7VarC2 = rn3.C(hg8Var);
        id7 id7VarC3 = rn3.C(tkj.a);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        id7 id7VarC7 = rn3.C(y47Var);
        id7 id7VarC8 = rn3.C(y47Var);
        id7 id7VarC9 = rn3.C(ocgVar);
        id7 id7VarC10 = rn3.C(ocgVar);
        id7 id7VarC11 = rn3.C(ocgVar);
        id7 id7VarC12 = rn3.C(ocgVar);
        id7 id7VarC13 = rn3.C(ocgVar);
        id7 id7VarC14 = rn3.C(ocgVar);
        id7 id7VarC15 = rn3.C(y47Var);
        snj snjVar = snj.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, id7VarC12, id7VarC13, id7VarC14, id7VarC15, rn3.C(snjVar), rn3.C(snjVar), rn3.C(ocgVar), rn3.C(hg8Var), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        Integer num;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        int i2 = 0;
        String str7 = null;
        Integer num2 = null;
        unj unjVar = null;
        unj unjVar2 = null;
        String str8 = null;
        Long l = null;
        String str9 = null;
        Integer num3 = null;
        boolean z = true;
        String str10 = null;
        Long l2 = null;
        vkj vkjVar = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        Integer num4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str10;
                    z = false;
                    str3 = str3;
                    num3 = num3;
                    str10 = str;
                    str2 = str2;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str10);
                    i2 |= 1;
                    str3 = str3;
                    num3 = num3;
                    str6 = str6;
                    str10 = str;
                    str2 = str2;
                    break;
                case 1:
                    num = num3;
                    l2 = (Long) h13VarC.y(i9eVar, 1, hg8.a, l2);
                    i2 |= 2;
                    vkjVar = vkjVar;
                    num3 = num;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 2:
                    num = num3;
                    vkjVar = (vkj) h13VarC.y(i9eVar, 2, tkj.a, vkjVar);
                    i2 |= 4;
                    num3 = num;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 3:
                    num = num3;
                    str11 = (String) h13VarC.y(i9eVar, 3, ocg.a, str11);
                    i2 |= 8;
                    num3 = num;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 4:
                    num = num3;
                    str12 = (String) h13VarC.y(i9eVar, 4, ocg.a, str12);
                    i2 |= 16;
                    num3 = num;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 5:
                    num = num3;
                    str13 = (String) h13VarC.y(i9eVar, 5, ocg.a, str13);
                    i2 |= 32;
                    num3 = num;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 6:
                    num = num3;
                    num4 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num4);
                    i2 |= 64;
                    num3 = num;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 7:
                    str2 = str2;
                    str6 = str6;
                    num3 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num3);
                    i2 |= 128;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 8:
                    str2 = str2;
                    str6 = (String) h13VarC.y(i9eVar, 8, ocg.a, str6);
                    i2 |= 256;
                    num3 = num3;
                    str2 = str2;
                    break;
                case 9:
                    str6 = str6;
                    num3 = num3;
                    str4 = (String) h13VarC.y(i9eVar, 9, ocg.a, str4);
                    i2 |= 512;
                    num3 = num3;
                    str6 = str6;
                    break;
                case 10:
                    str6 = str6;
                    num3 = num3;
                    str3 = (String) h13VarC.y(i9eVar, 10, ocg.a, str3);
                    i2 |= 1024;
                    num3 = num3;
                    str6 = str6;
                    break;
                case 11:
                    str6 = str6;
                    num3 = num3;
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i2 |= 2048;
                    num3 = num3;
                    str6 = str6;
                    break;
                case 12:
                    str6 = str6;
                    num3 = num3;
                    str5 = (String) h13VarC.y(i9eVar, 12, ocg.a, str5);
                    i2 |= 4096;
                    num3 = num3;
                    str6 = str6;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str6 = str6;
                    num3 = num3;
                    str7 = (String) h13VarC.y(i9eVar, 13, ocg.a, str7);
                    i2 |= 8192;
                    num3 = num3;
                    str6 = str6;
                    break;
                case 14:
                    str6 = str6;
                    num3 = num3;
                    num2 = (Integer) h13VarC.y(i9eVar, 14, y47.a, num2);
                    i2 |= 16384;
                    num3 = num3;
                    str6 = str6;
                    break;
                case 15:
                    unjVar = (unj) h13VarC.y(i9eVar, 15, snj.a, unjVar);
                    i = 32768;
                    i2 |= i;
                    num3 = num3;
                    str6 = str6;
                    break;
                case 16:
                    unjVar2 = (unj) h13VarC.y(i9eVar, 16, snj.a, unjVar2);
                    i = 65536;
                    i2 |= i;
                    num3 = num3;
                    str6 = str6;
                    break;
                case 17:
                    str8 = (String) h13VarC.y(i9eVar, 17, ocg.a, str8);
                    i = 131072;
                    i2 |= i;
                    num3 = num3;
                    str6 = str6;
                    break;
                case 18:
                    l = (Long) h13VarC.y(i9eVar, 18, hg8.a, l);
                    i = 262144;
                    i2 |= i;
                    num3 = num3;
                    str6 = str6;
                    break;
                case 19:
                    str9 = (String) h13VarC.y(i9eVar, 19, ocg.a, str9);
                    i = 524288;
                    i2 |= i;
                    num3 = num3;
                    str6 = str6;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str14 = str2;
        Integer num5 = num3;
        String str15 = str10;
        Long l3 = l2;
        vkj vkjVar2 = vkjVar;
        h13VarC.a(i9eVar);
        String str16 = str9;
        return new wmj(i2, str15, l3, vkjVar2, str11, str12, str13, num4, num5, str6, str4, str3, str14, str5, str7, num2, unjVar, unjVar2, str8, l, str16);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wmj wmjVar = (wmj) obj;
        wmjVar.getClass();
        String str = wmjVar.t;
        Long l = wmjVar.s;
        String str2 = wmjVar.r;
        unj unjVar = wmjVar.q;
        unj unjVar2 = wmjVar.p;
        Integer num = wmjVar.o;
        String str3 = wmjVar.n;
        String str4 = wmjVar.m;
        String str5 = wmjVar.l;
        String str6 = wmjVar.k;
        String str7 = wmjVar.j;
        String str8 = wmjVar.i;
        Integer num2 = wmjVar.h;
        Integer num3 = wmjVar.g;
        String str9 = wmjVar.f;
        String str10 = wmjVar.e;
        String str11 = wmjVar.d;
        vkj vkjVar = wmjVar.c;
        Long l2 = wmjVar.b;
        String str12 = wmjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str12 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str12);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 2, tkj.a, vkjVar);
        }
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != 0) {
            i13VarC.z(i9eVar, 12, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != 0) {
            i13VarC.z(i9eVar, 13, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 14, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || unjVar2 != null) {
            i13VarC.z(i9eVar, 15, snj.a, unjVar2);
        }
        if (i13VarC.f(i9eVar) || unjVar != null) {
            i13VarC.z(i9eVar, 16, snj.a, unjVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 17, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 18, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 19, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
