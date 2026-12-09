package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lzh implements sv5 {
    public static final lzh a;
    private static final i9e descriptor;

    static {
        lzh lzhVar = new lzh();
        a = lzhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktList", lzhVar, 17);
        zlbVar.l("name", false);
        zlbVar.l("description", true);
        zlbVar.l("privacy", true);
        zlbVar.l("share_link", true);
        zlbVar.l("type", true);
        zlbVar.l("display_numbers", true);
        zlbVar.l("allow_comments", true);
        zlbVar.l("sort_by", true);
        zlbVar.l("sort_how", true);
        zlbVar.l("created_at", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("item_count", true);
        zlbVar.l("comment_count", true);
        zlbVar.l("likes", true);
        zlbVar.l("ids", false);
        zlbVar.l("user", true);
        zlbVar.l("images", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        id7 id7VarC5 = rn3.C(al1Var);
        id7 id7VarC6 = rn3.C(al1Var);
        id7 id7VarC7 = rn3.C(ocgVar);
        id7 id7VarC8 = rn3.C(ocgVar);
        id7 id7VarC9 = rn3.C(ocgVar);
        id7 id7VarC10 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), vzh.a, rn3.C(mei.a), rn3.C(yzh.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Integer num = null;
        String str2 = null;
        String str3 = null;
        Integer num2 = null;
        String str4 = null;
        int i2 = 0;
        Integer num3 = null;
        xzh xzhVar = null;
        oei oeiVar = null;
        a0i a0iVar = null;
        String str5 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str6 = null;
        boolean z = true;
        String strO = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str5;
                    z = false;
                    str5 = str;
                    bool = bool;
                    num = num;
                    break;
                case 0:
                    str = str5;
                    strO = h13VarC.o(i9eVar, 0);
                    i2 |= 1;
                    str5 = str;
                    bool = bool;
                    num = num;
                    break;
                case 1:
                    str = str5;
                    str7 = (String) h13VarC.y(i9eVar, 1, ocg.a, str7);
                    i2 |= 2;
                    str8 = str8;
                    str5 = str;
                    bool = bool;
                    num = num;
                    break;
                case 2:
                    str = str5;
                    str8 = (String) h13VarC.y(i9eVar, 2, ocg.a, str8);
                    i2 |= 4;
                    str5 = str;
                    bool = bool;
                    num = num;
                    break;
                case 3:
                    str = str5;
                    str9 = (String) h13VarC.y(i9eVar, 3, ocg.a, str9);
                    i2 |= 8;
                    str5 = str;
                    bool = bool;
                    num = num;
                    break;
                case 4:
                    num = num;
                    bool = bool;
                    str5 = (String) h13VarC.y(i9eVar, 4, ocg.a, str5);
                    i2 |= 16;
                    bool = bool;
                    num = num;
                    break;
                case 5:
                    num = num;
                    bool = (Boolean) h13VarC.y(i9eVar, 5, al1.a, bool);
                    i2 |= 32;
                    str5 = str5;
                    num = num;
                    break;
                case 6:
                    str5 = str5;
                    bool = bool;
                    bool2 = (Boolean) h13VarC.y(i9eVar, 6, al1.a, bool2);
                    i2 |= 64;
                    str5 = str5;
                    bool = bool;
                    break;
                case 7:
                    str5 = str5;
                    bool = bool;
                    str6 = (String) h13VarC.y(i9eVar, 7, ocg.a, str6);
                    i2 |= 128;
                    str5 = str5;
                    bool = bool;
                    break;
                case 8:
                    str5 = str5;
                    bool = bool;
                    str4 = (String) h13VarC.y(i9eVar, 8, ocg.a, str4);
                    i2 |= 256;
                    str5 = str5;
                    bool = bool;
                    break;
                case 9:
                    str5 = str5;
                    bool = bool;
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i2 |= 512;
                    str5 = str5;
                    bool = bool;
                    break;
                case 10:
                    str5 = str5;
                    bool = bool;
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i2 |= 1024;
                    str5 = str5;
                    bool = bool;
                    break;
                case 11:
                    str5 = str5;
                    bool = bool;
                    num = (Integer) h13VarC.y(i9eVar, 11, y47.a, num);
                    i2 |= 2048;
                    str5 = str5;
                    bool = bool;
                    break;
                case 12:
                    str5 = str5;
                    bool = bool;
                    num2 = (Integer) h13VarC.y(i9eVar, 12, y47.a, num2);
                    i2 |= 4096;
                    str5 = str5;
                    bool = bool;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str5 = str5;
                    bool = bool;
                    num3 = (Integer) h13VarC.y(i9eVar, 13, y47.a, num3);
                    i2 |= 8192;
                    str5 = str5;
                    bool = bool;
                    break;
                case 14:
                    str5 = str5;
                    bool = bool;
                    xzhVar = (xzh) h13VarC.s(i9eVar, 14, vzh.a, xzhVar);
                    i2 |= 16384;
                    str5 = str5;
                    bool = bool;
                    break;
                case 15:
                    oeiVar = (oei) h13VarC.y(i9eVar, 15, mei.a, oeiVar);
                    i = 32768;
                    i2 |= i;
                    str5 = str5;
                    bool = bool;
                    break;
                case 16:
                    a0iVar = (a0i) h13VarC.y(i9eVar, 16, yzh.a, a0iVar);
                    i = 65536;
                    i2 |= i;
                    str5 = str5;
                    bool = bool;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        Boolean bool3 = bool;
        String str10 = str7;
        String str11 = str8;
        h13VarC.a(i9eVar);
        a0i a0iVar2 = a0iVar;
        return new nzh(i2, strO, str10, str11, str9, str5, bool3, bool2, str6, str4, str3, str2, num, num2, num3, xzhVar, oeiVar, a0iVar2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nzh nzhVar = (nzh) obj;
        nzhVar.getClass();
        a0i a0iVar = nzhVar.q;
        oei oeiVar = nzhVar.p;
        Integer num = nzhVar.n;
        Integer num2 = nzhVar.m;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = nzhVar.a;
        Integer num3 = nzhVar.l;
        String str2 = nzhVar.k;
        String str3 = nzhVar.j;
        String str4 = nzhVar.i;
        String str5 = nzhVar.h;
        Boolean bool = nzhVar.g;
        Boolean bool2 = nzhVar.f;
        String str6 = nzhVar.e;
        String str7 = nzhVar.d;
        String str8 = nzhVar.c;
        String str9 = nzhVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 5, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 6, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str5);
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
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 11, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 12, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 13, y47.a, num);
        }
        i13VarC.o(i9eVar, 14, vzh.a, nzhVar.o);
        if (i13VarC.f(i9eVar) || oeiVar != null) {
            i13VarC.z(i9eVar, 15, mei.a, oeiVar);
        }
        if (i13VarC.f(i9eVar) || a0iVar != null) {
            i13VarC.z(i9eVar, 16, yzh.a, a0iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
