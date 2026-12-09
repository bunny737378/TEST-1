package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x79 implements sv5 {
    public static final x79 a;
    private static final i9e descriptor;

    static {
        x79 x79Var = new x79();
        a = x79Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistUserProfileUser", x79Var, 9);
        zlbVar.l("username", true);
        zlbVar.l("name", true);
        zlbVar.l("avatar_url", true);
        zlbVar.l("is_private", true);
        zlbVar.l("follows_you", true);
        zlbVar.l("followers_count", true);
        zlbVar.l("following_count", true);
        zlbVar.l("date_joined", true);
        zlbVar.l("last_active", true);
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
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        Integer num = null;
        Integer num2 = null;
        String str5 = null;
        int i = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str2 = (String) h13VarC.y(i9eVar, 0, ocg.a, str2);
                    i |= 1;
                    break;
                case 1:
                    str3 = (String) h13VarC.y(i9eVar, 1, ocg.a, str3);
                    i |= 2;
                    break;
                case 2:
                    str4 = (String) h13VarC.y(i9eVar, 2, ocg.a, str4);
                    i |= 4;
                    break;
                case 3:
                    bool = (Boolean) h13VarC.y(i9eVar, 3, al1.a, bool);
                    i |= 8;
                    break;
                case 4:
                    bool2 = (Boolean) h13VarC.y(i9eVar, 4, al1.a, bool2);
                    i |= 16;
                    break;
                case 5:
                    num = (Integer) h13VarC.y(i9eVar, 5, y47.a, num);
                    i |= 32;
                    break;
                case 6:
                    num2 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num2);
                    i |= 64;
                    break;
                case 7:
                    str5 = (String) h13VarC.y(i9eVar, 7, ocg.a, str5);
                    i |= 128;
                    break;
                case 8:
                    str = (String) h13VarC.y(i9eVar, 8, ocg.a, str);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new z79(i, str2, str3, str4, bool, bool2, num, num2, str5, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        z79 z79Var = (z79) obj;
        z79Var.getClass();
        String str = z79Var.i;
        String str2 = z79Var.h;
        Integer num = z79Var.g;
        Integer num2 = z79Var.f;
        Boolean bool = z79Var.e;
        Boolean bool2 = z79Var.d;
        String str3 = z79Var.c;
        String str4 = z79Var.b;
        String str5 = z79Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 3, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 4, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 6, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
