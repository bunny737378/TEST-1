package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xwh implements sv5 {
    public static final xwh a;
    private static final i9e descriptor;

    static {
        xwh xwhVar = new xwh();
        a = xwhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktEpisode", xwhVar, 18);
        zlbVar.l("season", false);
        zlbVar.l("number", false);
        zlbVar.l("number_abs", true);
        zlbVar.l("title", true);
        zlbVar.l("original_title", true);
        zlbVar.l("ids", false);
        zlbVar.l("overview", true);
        zlbVar.l("runtime", true);
        zlbVar.l("rating", true);
        zlbVar.l("votes", true);
        zlbVar.l("comment_count", true);
        zlbVar.l("first_aired", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("episode_type", true);
        zlbVar.l("after_credits", true);
        zlbVar.l("during_credits", true);
        zlbVar.l("available_translations", true);
        zlbVar.l("images", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = zwh.s;
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(y47Var);
        id7 id7VarC6 = rn3.C(te4.a);
        id7 id7VarC7 = rn3.C(y47Var);
        id7 id7VarC8 = rn3.C(y47Var);
        id7 id7VarC9 = rn3.C(ocgVar);
        id7 id7VarC10 = rn3.C(ocgVar);
        id7 id7VarC11 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        return new id7[]{y47Var, y47Var, id7VarC, id7VarC2, id7VarC3, wyh.a, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, rn3.C(al1Var), rn3.C(al1Var), rn3.C((id7) zj7VarArr[16].getValue()), rn3.C(zyh.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        yyh yyhVar;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = zwh.s;
        String str = null;
        Integer num = null;
        Integer num2 = null;
        Double d = null;
        String str2 = null;
        Integer num3 = null;
        int i2 = 0;
        String str3 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        List list = null;
        bzh bzhVar = null;
        yyh yyhVar2 = null;
        String str4 = null;
        boolean z = true;
        int iT = 0;
        int iT2 = 0;
        Integer num4 = null;
        String str5 = null;
        String str6 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str;
                    str4 = str4;
                    z = false;
                    str4 = str4;
                    str = str;
                    break;
                case 0:
                    yyhVar = yyhVar2;
                    iT = h13VarC.t(i9eVar, 0);
                    i2 |= 1;
                    yyhVar2 = yyhVar;
                    str4 = str4;
                    str = str;
                    break;
                case 1:
                    iT2 = h13VarC.t(i9eVar, 1);
                    i2 |= 2;
                    yyhVar2 = yyhVar2;
                    str = str;
                    break;
                case 2:
                    yyhVar = yyhVar2;
                    num4 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num4);
                    i2 |= 4;
                    yyhVar2 = yyhVar;
                    str4 = str4;
                    str = str;
                    break;
                case 3:
                    yyhVar = yyhVar2;
                    str5 = (String) h13VarC.y(i9eVar, 3, ocg.a, str5);
                    i2 |= 8;
                    yyhVar2 = yyhVar;
                    str4 = str4;
                    str = str;
                    break;
                case 4:
                    yyhVar = yyhVar2;
                    str6 = (String) h13VarC.y(i9eVar, 4, ocg.a, str6);
                    i2 |= 16;
                    yyhVar2 = yyhVar;
                    str4 = str4;
                    str = str;
                    break;
                case 5:
                    str = str;
                    str4 = str4;
                    yyhVar2 = (yyh) h13VarC.s(i9eVar, 5, wyh.a, yyhVar2);
                    i2 |= 32;
                    str4 = str4;
                    str = str;
                    break;
                case 6:
                    str4 = (String) h13VarC.y(i9eVar, 6, ocg.a, str4);
                    i2 |= 64;
                    yyhVar2 = yyhVar2;
                    str = str;
                    break;
                case 7:
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    num3 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num3);
                    i2 |= 128;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                case 8:
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    d = (Double) h13VarC.y(i9eVar, 8, te4.a, d);
                    i2 |= 256;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                case 9:
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    num2 = (Integer) h13VarC.y(i9eVar, 9, y47.a, num2);
                    i2 |= 512;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                case 10:
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    num = (Integer) h13VarC.y(i9eVar, 10, y47.a, num);
                    i2 |= 1024;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                case 11:
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i2 |= 2048;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                case 12:
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    str2 = (String) h13VarC.y(i9eVar, 12, ocg.a, str2);
                    i2 |= 4096;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    str3 = (String) h13VarC.y(i9eVar, 13, ocg.a, str3);
                    i2 |= 8192;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                case 14:
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    bool = (Boolean) h13VarC.y(i9eVar, 14, al1.a, bool);
                    i2 |= 16384;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                case 15:
                    bool2 = (Boolean) h13VarC.y(i9eVar, 15, al1.a, bool2);
                    i = 32768;
                    i2 |= i;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                case 16:
                    list = (List) h13VarC.y(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list);
                    i = 65536;
                    i2 |= i;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                case 17:
                    bzhVar = (bzh) h13VarC.y(i9eVar, 17, zyh.a, bzhVar);
                    i = 131072;
                    i2 |= i;
                    yyhVar2 = yyhVar2;
                    str4 = str4;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str7 = str;
        Integer num5 = num4;
        h13VarC.a(i9eVar);
        List list2 = list;
        return new zwh(i2, iT, iT2, num5, str5, str6, yyhVar2, str4, num3, d, num2, num, str7, str2, str3, bool, bool2, list2, bzhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zwh zwhVar = (zwh) obj;
        zwhVar.getClass();
        bzh bzhVar = zwhVar.r;
        List list = zwhVar.q;
        Boolean bool = zwhVar.p;
        Boolean bool2 = zwhVar.o;
        String str = zwhVar.n;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = zwh.s;
        int i = zwhVar.a;
        String str2 = zwhVar.m;
        String str3 = zwhVar.l;
        Integer num = zwhVar.k;
        Integer num2 = zwhVar.j;
        Double d = zwhVar.i;
        Integer num3 = zwhVar.h;
        String str4 = zwhVar.g;
        String str5 = zwhVar.e;
        String str6 = zwhVar.d;
        Integer num4 = zwhVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.v(1, zwhVar.b, i9eVar);
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str5);
        }
        i13VarC.o(i9eVar, 5, wyh.a, zwhVar.f);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 8, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 9, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 10, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 14, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 15, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 16, (id7) zj7VarArr[16].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || bzhVar != null) {
            i13VarC.z(i9eVar, 17, zyh.a, bzhVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
