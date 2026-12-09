package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class odj implements sv5 {
    public static final odj a;
    private static final i9e descriptor;

    static {
        odj odjVar = new odj();
        a = odjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrCommentMedia", odjVar, 9);
        zlbVar.l("id", true);
        zlbVar.l("ids", true);
        zlbVar.l("title", true);
        zlbVar.l("name", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("release_date", true);
        zlbVar.l("number", true);
        zlbVar.l("season_number", true);
        zlbVar.l("media", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        id7 id7VarC2 = rn3.C(tkj.a);
        ocg ocgVar = ocg.a;
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(ocgVar);
        id7 id7VarC6 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, rn3.C(y47Var), rn3.C(y47Var), rn3.C(a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        qdj qdjVar = null;
        Long l = null;
        vkj vkjVar = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num = null;
        Integer num2 = null;
        int i = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                    i |= 1;
                    break;
                case 1:
                    vkjVar = (vkj) h13VarC.y(i9eVar, 1, tkj.a, vkjVar);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) h13VarC.y(i9eVar, 5, ocg.a, str4);
                    i |= 32;
                    break;
                case 6:
                    num = (Integer) h13VarC.y(i9eVar, 6, y47.a, num);
                    i |= 64;
                    break;
                case 7:
                    num2 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num2);
                    i |= 128;
                    break;
                case 8:
                    qdjVar = (qdj) h13VarC.y(i9eVar, 8, a, qdjVar);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new qdj(i, l, vkjVar, str, str2, str3, str4, num, num2, qdjVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qdj qdjVar = (qdj) obj;
        qdjVar.getClass();
        qdj qdjVar2 = qdjVar.i;
        Integer num = qdjVar.h;
        Integer num2 = qdjVar.g;
        String str = qdjVar.f;
        String str2 = qdjVar.e;
        String str3 = qdjVar.d;
        String str4 = qdjVar.c;
        vkj vkjVar = qdjVar.b;
        Long l = qdjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || vkjVar != null) {
            i13VarC.z(i9eVar, 1, tkj.a, vkjVar);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 7, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || qdjVar2 != null) {
            i13VarC.z(i9eVar, 8, a, qdjVar2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
