package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x7f implements sv5 {
    public static final x7f a;
    private static final i9e descriptor;

    static {
        x7f x7fVar = new x7f();
        a = x7fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklCustomList", x7fVar, 14);
        zlbVar.l("id", false);
        zlbVar.l("name", true);
        zlbVar.l("slug", true);
        zlbVar.l("description", true);
        zlbVar.l("privacy", true);
        zlbVar.l("type", true);
        zlbVar.l("media_type", true);
        zlbVar.l("display_number", true);
        zlbVar.l("counts", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("created_at", true);
        zlbVar.l("role", true);
        zlbVar.l("user", true);
        zlbVar.l("permissions", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(dbf.a);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(ocgVar);
        id7 id7VarC7 = rn3.C(al1.a);
        id7 id7VarC8 = rn3.C(abf.a);
        id7 id7VarC9 = rn3.C(ocgVar);
        id7 id7VarC10 = rn3.C(ocgVar);
        id7 id7VarC11 = rn3.C(ocgVar);
        ab7 ab7Var = ab7.a;
        return new id7[]{hg8.a, id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, rn3.C(ab7Var), rn3.C(ab7Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        long jE = 0;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        cbf cbfVar = null;
        Boolean bool = null;
        int i = 0;
        wa7 wa7Var = null;
        wa7 wa7Var2 = null;
        String str6 = null;
        String str7 = null;
        fbf fbfVar = null;
        String str8 = null;
        String str9 = null;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str7 = str7;
                    z = false;
                    str6 = str6;
                    str7 = str7;
                    break;
                case 0:
                    str = str7;
                    jE = h13VarC.E(i9eVar, 0);
                    i |= 1;
                    str6 = str6;
                    str7 = str;
                    str2 = str2;
                    break;
                case 1:
                    str = str7;
                    str6 = (String) h13VarC.y(i9eVar, 1, ocg.a, str6);
                    i |= 2;
                    str7 = str;
                    str2 = str2;
                    break;
                case 2:
                    str2 = str2;
                    str7 = (String) h13VarC.y(i9eVar, 2, ocg.a, str7);
                    i |= 4;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 3:
                    fbfVar = (fbf) h13VarC.y(i9eVar, 3, dbf.a, fbfVar);
                    i |= 8;
                    str6 = str6;
                    str7 = str7;
                    break;
                case 4:
                    str8 = (String) h13VarC.y(i9eVar, 4, ocg.a, str8);
                    i |= 16;
                    str6 = str6;
                    str7 = str7;
                    break;
                case 5:
                    str9 = (String) h13VarC.y(i9eVar, 5, ocg.a, str9);
                    i |= 32;
                    str6 = str6;
                    str7 = str7;
                    break;
                case 6:
                    str5 = (String) h13VarC.y(i9eVar, 6, ocg.a, str5);
                    i |= 64;
                    str6 = str6;
                    str7 = str7;
                    break;
                case 7:
                    bool = (Boolean) h13VarC.y(i9eVar, 7, al1.a, bool);
                    i |= 128;
                    str6 = str6;
                    str7 = str7;
                    break;
                case 8:
                    cbfVar = (cbf) h13VarC.y(i9eVar, 8, abf.a, cbfVar);
                    i |= 256;
                    str6 = str6;
                    str7 = str7;
                    break;
                case 9:
                    str3 = (String) h13VarC.y(i9eVar, 9, ocg.a, str3);
                    i |= 512;
                    str6 = str6;
                    str7 = str7;
                    break;
                case 10:
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i |= 1024;
                    str6 = str6;
                    str7 = str7;
                    break;
                case 11:
                    str4 = (String) h13VarC.y(i9eVar, 11, ocg.a, str4);
                    i |= 2048;
                    str6 = str6;
                    str7 = str7;
                    break;
                case 12:
                    wa7Var = (wa7) h13VarC.y(i9eVar, 12, ab7.a, wa7Var);
                    i |= 4096;
                    str6 = str6;
                    str7 = str7;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    wa7Var2 = (wa7) h13VarC.y(i9eVar, 13, ab7.a, wa7Var2);
                    i |= 8192;
                    str6 = str6;
                    str7 = str7;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str10 = str7;
        h13VarC.a(i9eVar);
        return new z7f(i, jE, str6, str10, fbfVar, str8, str9, str5, bool, cbfVar, str3, str2, str4, wa7Var, wa7Var2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        z7f z7fVar = (z7f) obj;
        z7fVar.getClass();
        wa7 wa7Var = z7fVar.n;
        wa7 wa7Var2 = z7fVar.m;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        long j = z7fVar.a;
        String str = z7fVar.l;
        String str2 = z7fVar.k;
        String str3 = z7fVar.j;
        cbf cbfVar = z7fVar.i;
        Boolean bool = z7fVar.h;
        String str4 = z7fVar.g;
        String str5 = z7fVar.f;
        String str6 = z7fVar.e;
        fbf fbfVar = z7fVar.d;
        String str7 = z7fVar.c;
        String str8 = z7fVar.b;
        i13VarC.j(i9eVar, 0, j);
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || fbfVar != null) {
            i13VarC.z(i9eVar, 3, dbf.a, fbfVar);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 7, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || cbfVar != null) {
            i13VarC.z(i9eVar, 8, abf.a, cbfVar);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || wa7Var2 != null) {
            i13VarC.z(i9eVar, 12, ab7.a, wa7Var2);
        }
        if (i13VarC.f(i9eVar) || wa7Var != null) {
            i13VarC.z(i9eVar, 13, ab7.a, wa7Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
