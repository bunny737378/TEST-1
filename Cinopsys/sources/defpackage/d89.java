package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d89 implements sv5 {
    public static final d89 a;
    private static final i9e descriptor;

    static {
        d89 d89Var = new d89();
        a = d89Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistUserResponse", d89Var, 8);
        zlbVar.l("username", true);
        zlbVar.l("name", true);
        zlbVar.l("avatar_url", true);
        zlbVar.l("limits", true);
        zlbVar.l("api_requests_count", true);
        zlbVar.l("rate_limit_remaining", true);
        zlbVar.l("rate_limit_reset", true);
        zlbVar.l("patron_status", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(o79.a);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, rn3.C(y47Var), rn3.C(y47Var), rn3.C(hg8.a), rn3.C(ab7.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        q79 q79Var = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        wa7 wa7Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                    i |= 4;
                    break;
                case 3:
                    q79Var = (q79) h13VarC.y(i9eVar, 3, o79.a, q79Var);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) h13VarC.y(i9eVar, 4, y47.a, num);
                    i |= 16;
                    break;
                case 5:
                    num2 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num2);
                    i |= 32;
                    break;
                case 6:
                    l = (Long) h13VarC.y(i9eVar, 6, hg8.a, l);
                    i |= 64;
                    break;
                case 7:
                    wa7Var = (wa7) h13VarC.y(i9eVar, 7, ab7.a, wa7Var);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new f89(i, str, str2, str3, q79Var, num, num2, l, wa7Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f89 f89Var = (f89) obj;
        f89Var.getClass();
        wa7 wa7Var = f89Var.h;
        Long l = f89Var.g;
        Integer num = f89Var.f;
        Integer num2 = f89Var.e;
        q79 q79Var = f89Var.d;
        String str = f89Var.c;
        String str2 = f89Var.b;
        String str3 = f89Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || q79Var != null) {
            i13VarC.z(i9eVar, 3, o79.a, q79Var);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 6, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || wa7Var != null) {
            i13VarC.z(i9eVar, 7, ab7.a, wa7Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
