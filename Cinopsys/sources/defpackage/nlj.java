package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nlj implements sv5 {
    public static final nlj a;
    private static final i9e descriptor;

    static {
        nlj nljVar = new nlj();
        a = nljVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrJournalEntry", nljVar, 16);
        zlbVar.l("entry_id", true);
        zlbVar.l("category", true);
        zlbVar.l("status", true);
        zlbVar.l("action_at", true);
        zlbVar.l("type", true);
        zlbVar.l("id", true);
        zlbVar.l("ids", true);
        zlbVar.l("media_id", true);
        zlbVar.l("season_id", true);
        zlbVar.l("season_number", true);
        zlbVar.l("number", true);
        zlbVar.l("play_id", true);
        zlbVar.l("watched_at", true);
        zlbVar.l("watched_at_unknown", true);
        zlbVar.l("rating", true);
        zlbVar.l("note", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        hg8 hg8Var = hg8.a;
        id7 id7VarC6 = rn3.C(hg8Var);
        id7 id7VarC7 = rn3.C(tkj.a);
        id7 id7VarC8 = rn3.C(hg8Var);
        id7 id7VarC9 = rn3.C(hg8Var);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(al1.a), rn3.C(te4.a), rn3.C(qlj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        String str2;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str3 = null;
        Integer num = null;
        Integer num2 = null;
        String str4 = null;
        Long l = null;
        int i = 0;
        Boolean bool = null;
        Double d = null;
        slj sljVar = null;
        String str5 = null;
        String str6 = null;
        Long l2 = null;
        vkj vkjVar = null;
        Long l3 = null;
        boolean z = true;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str7;
                    z = false;
                    num = num;
                    str6 = str6;
                    str7 = str;
                    str3 = str3;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str7);
                    i |= 1;
                    num = num;
                    str5 = str5;
                    str6 = str6;
                    str7 = str;
                    str3 = str3;
                    break;
                case 1:
                    str2 = str5;
                    str8 = (String) h13VarC.y(i9eVar, 1, ocg.a, str8);
                    i |= 2;
                    str9 = str9;
                    str5 = str2;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 2:
                    str2 = str5;
                    str9 = (String) h13VarC.y(i9eVar, 2, ocg.a, str9);
                    i |= 4;
                    str5 = str2;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 3:
                    str3 = str3;
                    str6 = str6;
                    str5 = (String) h13VarC.y(i9eVar, 3, ocg.a, str5);
                    i |= 8;
                    str6 = str6;
                    str3 = str3;
                    break;
                case 4:
                    str3 = str3;
                    str6 = (String) h13VarC.y(i9eVar, 4, ocg.a, str6);
                    i |= 16;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 5:
                    l2 = (Long) h13VarC.y(i9eVar, 5, hg8.a, l2);
                    i |= 32;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 6:
                    vkjVar = (vkj) h13VarC.y(i9eVar, 6, tkj.a, vkjVar);
                    i |= 64;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 7:
                    l3 = (Long) h13VarC.y(i9eVar, 7, hg8.a, l3);
                    i |= 128;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 8:
                    l = (Long) h13VarC.y(i9eVar, 8, hg8.a, l);
                    i |= 256;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 9:
                    num2 = (Integer) h13VarC.y(i9eVar, 9, y47.a, num2);
                    i |= 512;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 10:
                    num = (Integer) h13VarC.y(i9eVar, 10, y47.a, num);
                    i |= 1024;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 11:
                    str3 = (String) h13VarC.y(i9eVar, 11, ocg.a, str3);
                    i |= 2048;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 12:
                    str4 = (String) h13VarC.y(i9eVar, 12, ocg.a, str4);
                    i |= 4096;
                    str5 = str5;
                    str6 = str6;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    bool = (Boolean) h13VarC.y(i9eVar, 13, al1.a, bool);
                    i |= 8192;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 14:
                    d = (Double) h13VarC.y(i9eVar, 14, te4.a, d);
                    i |= 16384;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 15:
                    sljVar = (slj) h13VarC.y(i9eVar, 15, qlj.a, sljVar);
                    i |= 32768;
                    str5 = str5;
                    str6 = str6;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str10 = str3;
        String str11 = str6;
        String str12 = str7;
        String str13 = str8;
        String str14 = str9;
        h13VarC.a(i9eVar);
        return new plj(i, str12, str13, str14, str5, str11, l2, vkjVar, l3, l, num2, num, str10, str4, bool, d, sljVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        plj pljVar = (plj) obj;
        pljVar.getClass();
        slj sljVar = pljVar.p;
        Double d = pljVar.o;
        Boolean bool = pljVar.n;
        String str = pljVar.m;
        String str2 = pljVar.l;
        Integer num = pljVar.k;
        Integer num2 = pljVar.j;
        Long l = pljVar.i;
        Long l2 = pljVar.h;
        vkj vkjVar = pljVar.g;
        Long l3 = pljVar.f;
        String str3 = pljVar.e;
        String str4 = pljVar.d;
        String str5 = pljVar.c;
        String str6 = pljVar.b;
        String str7 = pljVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || l3 != null) {
            i13VarC.z(i9eVar, 5, hg8.a, l3);
        }
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 6, tkj.a, vkjVar);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 7, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 8, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 9, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 10, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != 0) {
            i13VarC.z(i9eVar, 12, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || bool != 0) {
            i13VarC.z(i9eVar, 13, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 14, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || sljVar != null) {
            i13VarC.z(i9eVar, 15, qlj.a, sljVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
