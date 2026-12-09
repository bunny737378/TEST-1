package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lu8 implements sv5 {
    public static final lu8 a;
    private static final i9e descriptor;

    static {
        lu8 lu8Var = new lu8();
        a = lu8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistList", lu8Var, 15);
        zlbVar.l("id", true);
        zlbVar.l("name", true);
        zlbVar.l("slug", true);
        zlbVar.l("description", true);
        zlbVar.l("items", true);
        zlbVar.l("likes", true);
        zlbVar.l("dynamic", true);
        zlbVar.l("private", true);
        zlbVar.l("type", true);
        zlbVar.l("url", true);
        zlbVar.l("user_name", true);
        zlbVar.l("user_avatar_url", true);
        zlbVar.l("poster", true);
        zlbVar.l("last_updated_at", true);
        zlbVar.l("source", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = nu8.p;
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        id7 id7VarC5 = rn3.C(y47Var);
        id7 id7VarC6 = rn3.C(y47Var);
        al1 al1Var = al1.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, rn3.C(al1Var), rn3.C(al1Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[12].getValue()), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        Long l;
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = nu8.p;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        List list = null;
        Boolean bool = null;
        int i = 0;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        Integer num = null;
        Integer num2 = null;
        Boolean bool2 = null;
        boolean z = true;
        Long l2 = null;
        String str10 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    l = l2;
                    z = false;
                    str3 = str3;
                    str9 = str9;
                    l2 = l;
                    str2 = str2;
                    break;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l2);
                    i |= 1;
                    str3 = str3;
                    str8 = str8;
                    str9 = str9;
                    l2 = l;
                    str2 = str2;
                    break;
                case 1:
                    str = str9;
                    str10 = (String) h13VarC.y(i9eVar, 1, ocg.a, str10);
                    i |= 2;
                    str8 = str8;
                    str9 = str;
                    str2 = str2;
                    break;
                case 2:
                    str = str9;
                    str8 = (String) h13VarC.y(i9eVar, 2, ocg.a, str8);
                    i |= 4;
                    str9 = str;
                    str2 = str2;
                    break;
                case 3:
                    str2 = str2;
                    str9 = (String) h13VarC.y(i9eVar, 3, ocg.a, str9);
                    i |= 8;
                    str8 = str8;
                    str2 = str2;
                    break;
                case 4:
                    num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                    i |= 16;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 5:
                    num2 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num2);
                    i |= 32;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 6:
                    bool2 = (Boolean) h13VarC.y(i9eVar, 6, al1.a, bool2);
                    i |= 64;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 7:
                    bool = (Boolean) h13VarC.y(i9eVar, 7, al1.a, bool);
                    i |= 128;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 8:
                    str5 = (String) h13VarC.y(i9eVar, 8, ocg.a, str5);
                    i |= 256;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 9:
                    str4 = (String) h13VarC.y(i9eVar, 9, ocg.a, str4);
                    i |= 512;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 10:
                    str3 = (String) h13VarC.y(i9eVar, 10, ocg.a, str3);
                    i |= 1024;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 11:
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i |= 2048;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 12:
                    list = (List) h13VarC.y(i9eVar, 12, (id7) zj7VarArr[12].getValue(), list);
                    i |= 4096;
                    str8 = str8;
                    str9 = str9;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str6 = (String) h13VarC.y(i9eVar, 13, ocg.a, str6);
                    i |= 8192;
                    str8 = str8;
                    str9 = str9;
                    break;
                case 14:
                    str7 = (String) h13VarC.y(i9eVar, 14, ocg.a, str7);
                    i |= 16384;
                    str8 = str8;
                    str9 = str9;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str11 = str2;
        String str12 = str9;
        h13VarC.a(i9eVar);
        return new nu8(i, l2, str10, str8, str12, num, num2, bool2, bool, str5, str4, str3, str11, list, str6, str7);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nu8 nu8Var = (nu8) obj;
        nu8Var.getClass();
        String str = nu8Var.o;
        String str2 = nu8Var.n;
        List list = nu8Var.m;
        String str3 = nu8Var.l;
        String str4 = nu8Var.k;
        String str5 = nu8Var.j;
        String str6 = nu8Var.i;
        Boolean bool = nu8Var.h;
        Boolean bool2 = nu8Var.g;
        Integer num = nu8Var.f;
        Integer num2 = nu8Var.e;
        String str7 = nu8Var.d;
        String str8 = nu8Var.c;
        String str9 = nu8Var.b;
        Long l = nu8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = nu8.p;
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 6, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 7, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || list != 0) {
            i13VarC.z(i9eVar, 12, (id7) zj7VarArr[12].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str2 != 0) {
            i13VarC.z(i9eVar, 13, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
