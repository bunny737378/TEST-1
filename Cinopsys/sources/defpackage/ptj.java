package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ptj implements sv5 {
    public static final ptj a;
    private static final i9e descriptor;

    static {
        ptj ptjVar = new ptj();
        a = ptjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrNoteTarget", ptjVar, 6);
        zlbVar.l("type", true);
        zlbVar.l("id", true);
        zlbVar.l("title", true);
        zlbVar.l("media_id", true);
        zlbVar.l("season_number", true);
        zlbVar.l("number", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        hg8 hg8Var = hg8.a;
        id7 id7VarC2 = rn3.C(hg8Var);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(hg8Var);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Long l = null;
        String str2 = null;
        Long l2 = null;
        Integer num = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    l = (Long) h13VarC.y(i9eVar, 1, hg8.a, l);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    l2 = (Long) h13VarC.y(i9eVar, 3, hg8.a, l2);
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
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new rtj(i, str, l, str2, l2, num, num2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        rtj rtjVar = (rtj) obj;
        rtjVar.getClass();
        Integer num = rtjVar.f;
        Integer num2 = rtjVar.e;
        Long l = rtjVar.d;
        String str = rtjVar.c;
        Long l2 = rtjVar.b;
        String str2 = rtjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 3, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
