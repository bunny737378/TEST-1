package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c8i implements sv5 {
    public static final c8i a;
    private static final i9e descriptor;

    static {
        c8i c8iVar = new c8i();
        a = c8iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktRottenTomatoesRating", c8iVar, 5);
        zlbVar.l("rating", true);
        zlbVar.l("state", true);
        zlbVar.l("user_rating", true);
        zlbVar.l("user_state", true);
        zlbVar.l("link", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                num2 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num2);
                i |= 4;
            } else if (iK == 3) {
                str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new e8i(i, num, num2, str, str2, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        e8i e8iVar = (e8i) obj;
        e8iVar.getClass();
        String str = e8iVar.e;
        String str2 = e8iVar.d;
        Integer num = e8iVar.c;
        String str3 = e8iVar.b;
        Integer num2 = e8iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
