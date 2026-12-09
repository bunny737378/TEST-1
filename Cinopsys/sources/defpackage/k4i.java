package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k4i implements sv5 {
    public static final k4i a;
    private static final i9e descriptor;

    static {
        k4i k4iVar = new k4i();
        a = k4iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktPersonalList", k4iVar, 16);
        zlbVar.l("name", false);
        zlbVar.l("description", true);
        zlbVar.l("privacy", true);
        zlbVar.l("share_link", true);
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
        zlbVar.l("images", true);
        zlbVar.l("user", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        id7 id7VarC4 = rn3.C(al1Var);
        id7 id7VarC5 = rn3.C(al1Var);
        id7 id7VarC6 = rn3.C(ocgVar);
        id7 id7VarC7 = rn3.C(ocgVar);
        id7 id7VarC8 = rn3.C(ocgVar);
        id7 id7VarC9 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, y47Var, rn3.C(y47Var), rn3.C(y47Var), vzh.a, rn3.C(yzh.a), rn3.C(h0i.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Integer num = null;
        Integer num2 = null;
        String str2 = null;
        xzh xzhVar = null;
        String str3 = null;
        int i = 0;
        a0i a0iVar = null;
        j0i j0iVar = null;
        String str4 = null;
        String str5 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str6 = null;
        String str7 = null;
        boolean z = true;
        int iT = 0;
        String strO = null;
        String str8 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    str4 = str4;
                    str5 = str5;
                    break;
                case 0:
                    str = str4;
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    str4 = str;
                    str5 = str5;
                    num = num;
                    break;
                case 1:
                    str = str4;
                    str8 = (String) h13VarC.y(i9eVar, 1, ocg.a, str8);
                    i |= 2;
                    str4 = str;
                    str5 = str5;
                    num = num;
                    break;
                case 2:
                    num = num;
                    str5 = str5;
                    str4 = (String) h13VarC.y(i9eVar, 2, ocg.a, str4);
                    i |= 4;
                    str5 = str5;
                    num = num;
                    break;
                case 3:
                    num = num;
                    str5 = (String) h13VarC.y(i9eVar, 3, ocg.a, str5);
                    i |= 8;
                    str4 = str4;
                    num = num;
                    break;
                case 4:
                    bool = (Boolean) h13VarC.y(i9eVar, 4, al1.a, bool);
                    i |= 16;
                    str4 = str4;
                    str5 = str5;
                    break;
                case 5:
                    bool2 = (Boolean) h13VarC.y(i9eVar, 5, al1.a, bool2);
                    i |= 32;
                    str4 = str4;
                    str5 = str5;
                    break;
                case 6:
                    str6 = (String) h13VarC.y(i9eVar, 6, ocg.a, str6);
                    i |= 64;
                    str4 = str4;
                    str5 = str5;
                    break;
                case 7:
                    str7 = (String) h13VarC.y(i9eVar, 7, ocg.a, str7);
                    i |= 128;
                    str4 = str4;
                    str5 = str5;
                    break;
                case 8:
                    str3 = (String) h13VarC.y(i9eVar, 8, ocg.a, str3);
                    i |= 256;
                    str4 = str4;
                    str5 = str5;
                    break;
                case 9:
                    str2 = (String) h13VarC.y(i9eVar, 9, ocg.a, str2);
                    i |= 512;
                    str4 = str4;
                    str5 = str5;
                    break;
                case 10:
                    iT = h13VarC.t(i9eVar, 10);
                    i |= 1024;
                    str4 = str4;
                    break;
                case 11:
                    num2 = (Integer) h13VarC.y(i9eVar, 11, y47.a, num2);
                    i |= 2048;
                    str4 = str4;
                    str5 = str5;
                    break;
                case 12:
                    num = (Integer) h13VarC.y(i9eVar, 12, y47.a, num);
                    i |= 4096;
                    str4 = str4;
                    str5 = str5;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    xzhVar = (xzh) h13VarC.s(i9eVar, 13, vzh.a, xzhVar);
                    i |= 8192;
                    str4 = str4;
                    str5 = str5;
                    break;
                case 14:
                    a0iVar = (a0i) h13VarC.y(i9eVar, 14, yzh.a, a0iVar);
                    i |= 16384;
                    str4 = str4;
                    str5 = str5;
                    break;
                case 15:
                    j0iVar = (j0i) h13VarC.y(i9eVar, 15, h0i.a, j0iVar);
                    i |= 32768;
                    str4 = str4;
                    str5 = str5;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str9 = str5;
        String str10 = str8;
        h13VarC.a(i9eVar);
        return new m4i(i, strO, str10, str4, str9, bool, bool2, str6, str7, str3, str2, iT, num2, num, xzhVar, a0iVar, j0iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        m4i m4iVar = (m4i) obj;
        m4iVar.getClass();
        j0i j0iVar = m4iVar.p;
        a0i a0iVar = m4iVar.o;
        Integer num = m4iVar.m;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = m4iVar.a;
        Integer num2 = m4iVar.l;
        int i = m4iVar.k;
        String str2 = m4iVar.j;
        String str3 = m4iVar.i;
        String str4 = m4iVar.h;
        String str5 = m4iVar.g;
        Boolean bool = m4iVar.f;
        Boolean bool2 = m4iVar.e;
        String str6 = m4iVar.d;
        String str7 = m4iVar.c;
        String str8 = m4iVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 4, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 5, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(10, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 11, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 12, y47.a, num);
        }
        i13VarC.o(i9eVar, 13, vzh.a, m4iVar.n);
        if (i13VarC.f(i9eVar) || a0iVar != null) {
            i13VarC.z(i9eVar, 14, yzh.a, a0iVar);
        }
        if (i13VarC.f(i9eVar) || j0iVar != null) {
            i13VarC.z(i9eVar, 15, h0i.a, j0iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
