package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nw8 implements sv5 {
    public static final nw8 a;
    private static final i9e descriptor;

    static {
        nw8 nw8Var = new nw8();
        a = nw8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistMediaInfo", nw8Var, 13);
        zlbVar.l("released", true);
        zlbVar.l("runtime", true);
        zlbVar.l("score", true);
        zlbVar.l("score_average", true);
        zlbVar.l("imdbid", true);
        zlbVar.l("traktid", true);
        zlbVar.l("ids", true);
        zlbVar.l("ratings", true);
        zlbVar.l("status", true);
        zlbVar.l("certification", true);
        zlbVar.l("language", true);
        zlbVar.l("poster", true);
        zlbVar.l("backdrop", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = pw8.n;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(xs8.a), rn3.C((id7) zj7VarArr[7].getValue()), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = pw8.n;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        List list = null;
        int i = 0;
        String str6 = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        String str7 = null;
        Integer num4 = null;
        zs8 zs8Var = null;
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
                    str6 = (String) h13VarC.y(i9eVar, 0, ocg.a, str6);
                    i |= 1;
                    str2 = str2;
                    str = str;
                    break;
                case 1:
                    str = str;
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    str6 = str6;
                    str = str;
                    break;
                case 2:
                    num2 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num2);
                    i |= 4;
                    str6 = str6;
                    num = num;
                    break;
                case 3:
                    num3 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num3);
                    i |= 8;
                    str6 = str6;
                    num = num;
                    break;
                case 4:
                    str7 = (String) h13VarC.y(i9eVar, 4, ocg.a, str7);
                    i |= 16;
                    str6 = str6;
                    num = num;
                    break;
                case 5:
                    num4 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num4);
                    i |= 32;
                    str6 = str6;
                    num = num;
                    break;
                case 6:
                    zs8Var = (zs8) h13VarC.y(i9eVar, 6, xs8.a, zs8Var);
                    i |= 64;
                    str6 = str6;
                    num = num;
                    break;
                case 7:
                    list = (List) h13VarC.y(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list);
                    i |= 128;
                    str6 = str6;
                    num = num;
                    break;
                case 8:
                    str4 = (String) h13VarC.y(i9eVar, 8, ocg.a, str4);
                    i |= 256;
                    str6 = str6;
                    num = num;
                    break;
                case 9:
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i |= 512;
                    str6 = str6;
                    num = num;
                    break;
                case 10:
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i |= 1024;
                    str6 = str6;
                    num = num;
                    break;
                case 11:
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i |= 2048;
                    str6 = str6;
                    num = num;
                    break;
                case 12:
                    str5 = (String) h13VarC.y(i9eVar, 12, ocg.a, str5);
                    i |= 4096;
                    str6 = str6;
                    num = num;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str8 = str2;
        h13VarC.a(i9eVar);
        return new pw8(i, str6, num, num2, num3, str7, num4, zs8Var, list, str4, str3, str8, str, str5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pw8 pw8Var = (pw8) obj;
        pw8Var.getClass();
        String str = pw8Var.m;
        String str2 = pw8Var.l;
        String str3 = pw8Var.k;
        String str4 = pw8Var.j;
        String str5 = pw8Var.i;
        List list = pw8Var.h;
        zs8 zs8Var = pw8Var.g;
        Integer num = pw8Var.f;
        String str6 = pw8Var.e;
        Integer num2 = pw8Var.d;
        Integer num3 = pw8Var.c;
        Integer num4 = pw8Var.b;
        String str7 = pw8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = pw8.n;
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || zs8Var != null) {
            i13VarC.z(i9eVar, 6, xs8.a, zs8Var);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != 0) {
            i13VarC.z(i9eVar, 12, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
