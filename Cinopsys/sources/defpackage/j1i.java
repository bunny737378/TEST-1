package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j1i implements sv5 {
    public static final j1i a;
    private static final i9e descriptor;

    static {
        j1i j1iVar = new j1i();
        a = j1iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktMovie", j1iVar, 26);
        zlbVar.l("title", false);
        zlbVar.l("year", true);
        zlbVar.l("ids", false);
        zlbVar.l("tagline", true);
        zlbVar.l("overview", true);
        zlbVar.l("runtime", true);
        zlbVar.l("country", true);
        zlbVar.l("trailer", true);
        zlbVar.l("homepage", true);
        zlbVar.l("status", true);
        zlbVar.l("rating", true);
        zlbVar.l("votes", true);
        zlbVar.l("comment_count", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("language", true);
        zlbVar.l("languages", true);
        zlbVar.l("available_translations", true);
        zlbVar.l("genres", true);
        zlbVar.l("subgenres", true);
        zlbVar.l("original_title", true);
        zlbVar.l("images", true);
        zlbVar.l("colors", true);
        zlbVar.l("released", true);
        zlbVar.l("after_credits", true);
        zlbVar.l("during_credits", true);
        zlbVar.l("certification", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = l1i.B;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(y47Var);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(ocgVar);
        id7 id7VarC7 = rn3.C(ocgVar);
        id7 id7VarC8 = rn3.C(ocgVar);
        id7 id7VarC9 = rn3.C(te4.a);
        id7 id7VarC10 = rn3.C(y47Var);
        id7 id7VarC11 = rn3.C(y47Var);
        id7 id7VarC12 = rn3.C(ocgVar);
        id7 id7VarC13 = rn3.C(ocgVar);
        id7 id7VarC14 = rn3.C((id7) zj7VarArr[15].getValue());
        id7 id7VarC15 = rn3.C((id7) zj7VarArr[16].getValue());
        id7 id7VarC16 = rn3.C((id7) zj7VarArr[17].getValue());
        id7 id7VarC17 = rn3.C((id7) zj7VarArr[18].getValue());
        id7 id7VarC18 = rn3.C(ocgVar);
        id7 id7VarC19 = rn3.C(zyh.a);
        id7 id7VarC20 = rn3.C(tth.a);
        id7 id7VarC21 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{ocgVar, id7VarC, wyh.a, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, id7VarC12, id7VarC13, id7VarC14, id7VarC15, id7VarC16, id7VarC17, id7VarC18, id7VarC19, id7VarC20, id7VarC21, rn3.C(al1Var), rn3.C(al1Var), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = l1i.B;
        Boolean bool = null;
        Boolean bool2 = null;
        String str2 = null;
        vth vthVar = null;
        String str3 = null;
        bzh bzhVar = null;
        int i2 = 0;
        String str4 = null;
        String str5 = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        String str6 = null;
        boolean z = true;
        String strO = null;
        Integer num = null;
        yyh yyhVar = null;
        String str7 = null;
        String str8 = null;
        Integer num2 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        Double d = null;
        Integer num3 = null;
        Integer num4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str4;
                    z = false;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 0:
                    str = str4;
                    strO = h13VarC.o(i9eVar, 0);
                    i2 |= 1;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 1:
                    str = str4;
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i2 |= 2;
                    yyhVar = yyhVar;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 2:
                    str = str4;
                    yyhVar = (yyh) h13VarC.s(i9eVar, 2, wyh.a, yyhVar);
                    i2 |= 4;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 3:
                    str = str4;
                    str7 = (String) h13VarC.y(i9eVar, 3, ocg.a, str7);
                    i2 |= 8;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 4:
                    str = str4;
                    str8 = (String) h13VarC.y(i9eVar, 4, ocg.a, str8);
                    i2 |= 16;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 5:
                    str = str4;
                    num2 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num2);
                    i2 |= 32;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 6:
                    str = str4;
                    str9 = (String) h13VarC.y(i9eVar, 6, ocg.a, str9);
                    i2 |= 64;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 7:
                    str = str4;
                    str10 = (String) h13VarC.y(i9eVar, 7, ocg.a, str10);
                    i2 |= 128;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 8:
                    str = str4;
                    str11 = (String) h13VarC.y(i9eVar, 8, ocg.a, str11);
                    i2 |= 256;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 9:
                    str = str4;
                    str12 = (String) h13VarC.y(i9eVar, 9, ocg.a, str12);
                    i2 |= 512;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 10:
                    str = str4;
                    d = (Double) h13VarC.y(i9eVar, 10, te4.a, d);
                    i2 |= 1024;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 11:
                    str = str4;
                    num3 = (Integer) h13VarC.y(i9eVar, 11, y47.a, num3);
                    i2 |= 2048;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 12:
                    str = str4;
                    num4 = (Integer) h13VarC.y(i9eVar, 12, y47.a, num4);
                    i2 |= 4096;
                    str4 = str;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    bool = bool;
                    bool2 = bool2;
                    str4 = (String) h13VarC.y(i9eVar, 13, ocg.a, str4);
                    i2 |= 8192;
                    bool = bool;
                    bool2 = bool2;
                    break;
                case 14:
                    str4 = str4;
                    str5 = (String) h13VarC.y(i9eVar, 14, ocg.a, str5);
                    i2 |= 16384;
                    str4 = str4;
                    break;
                case 15:
                    list = (List) h13VarC.y(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list);
                    i = 32768;
                    i2 |= i;
                    str4 = str4;
                    break;
                case 16:
                    list2 = (List) h13VarC.y(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list2);
                    i = 65536;
                    i2 |= i;
                    str4 = str4;
                    break;
                case 17:
                    list3 = (List) h13VarC.y(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list3);
                    i = 131072;
                    i2 |= i;
                    str4 = str4;
                    break;
                case 18:
                    list4 = (List) h13VarC.y(i9eVar, 18, (id7) zj7VarArr[18].getValue(), list4);
                    i = 262144;
                    i2 |= i;
                    str4 = str4;
                    break;
                case 19:
                    str6 = (String) h13VarC.y(i9eVar, 19, ocg.a, str6);
                    i = 524288;
                    i2 |= i;
                    str4 = str4;
                    break;
                case 20:
                    bzhVar = (bzh) h13VarC.y(i9eVar, 20, zyh.a, bzhVar);
                    i = 1048576;
                    i2 |= i;
                    str4 = str4;
                    break;
                case 21:
                    vthVar = (vth) h13VarC.y(i9eVar, 21, tth.a, vthVar);
                    i = 2097152;
                    i2 |= i;
                    str4 = str4;
                    break;
                case 22:
                    str2 = (String) h13VarC.y(i9eVar, 22, ocg.a, str2);
                    i = 4194304;
                    i2 |= i;
                    str4 = str4;
                    break;
                case 23:
                    bool2 = (Boolean) h13VarC.y(i9eVar, 23, al1.a, bool2);
                    i = 8388608;
                    i2 |= i;
                    str4 = str4;
                    break;
                case 24:
                    bool = (Boolean) h13VarC.y(i9eVar, 24, al1.a, bool);
                    i = 16777216;
                    i2 |= i;
                    str4 = str4;
                    break;
                case 25:
                    str3 = (String) h13VarC.y(i9eVar, 25, ocg.a, str3);
                    i = 33554432;
                    i2 |= i;
                    str4 = str4;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Boolean bool3 = bool2;
        String str13 = str4;
        Integer num5 = num;
        yyh yyhVar2 = yyhVar;
        h13VarC.a(i9eVar);
        String str14 = str12;
        String str15 = str6;
        return new l1i(i2, strO, num5, yyhVar2, str7, str8, num2, str9, str10, str11, str14, d, num3, num4, str13, str5, list, list2, list3, list4, str15, bzhVar, vthVar, str2, bool3, bool, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        l1i l1iVar = (l1i) obj;
        l1iVar.getClass();
        String str = l1iVar.z;
        Boolean bool = l1iVar.y;
        Boolean bool2 = l1iVar.x;
        String str2 = l1iVar.w;
        vth vthVar = l1iVar.v;
        bzh bzhVar = l1iVar.u;
        String str3 = l1iVar.t;
        List list = l1iVar.s;
        List list2 = l1iVar.r;
        List list3 = l1iVar.q;
        List list4 = l1iVar.p;
        String str4 = l1iVar.o;
        String str5 = l1iVar.n;
        Integer num = l1iVar.m;
        Integer num2 = l1iVar.l;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = l1i.B;
        String str6 = l1iVar.a;
        Double d = l1iVar.k;
        String str7 = l1iVar.j;
        String str8 = l1iVar.i;
        String str9 = l1iVar.h;
        String str10 = l1iVar.g;
        Integer num3 = l1iVar.f;
        String str11 = l1iVar.e;
        String str12 = l1iVar.d;
        Integer num4 = l1iVar.b;
        i13VarC.w(i9eVar, 0, str6);
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num4);
        }
        i13VarC.o(i9eVar, 2, wyh.a, l1iVar.c);
        if (i13VarC.f(i9eVar) || str12 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str12);
        }
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 10, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 11, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 12, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 18, (id7) zj7VarArr[18].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 19, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || bzhVar != null) {
            i13VarC.z(i9eVar, 20, zyh.a, bzhVar);
        }
        if (i13VarC.f(i9eVar) || vthVar != null) {
            i13VarC.z(i9eVar, 21, tth.a, vthVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 22, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 23, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 24, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 25, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
