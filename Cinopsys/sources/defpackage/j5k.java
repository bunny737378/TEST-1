package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j5k implements sv5 {
    public static final j5k a;
    private static final i9e descriptor;

    static {
        j5k j5kVar = new j5k();
        a = j5kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrWatchTimeAll", j5kVar, 6);
        zlbVar.l("minutes", true);
        zlbVar.l("movies_minutes", true);
        zlbVar.l("shows_minutes", true);
        zlbVar.l("movies_unique", true);
        zlbVar.l("shows_unique", true);
        zlbVar.l("episodes_unique", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        hg8 hg8Var = hg8.a;
        id7 id7VarC = rn3.C(hg8Var);
        id7 id7VarC2 = rn3.C(hg8Var);
        id7 id7VarC3 = rn3.C(hg8Var);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        Long l2 = null;
        Long l3 = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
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
                    l2 = (Long) h13VarC.y(i9eVar, 1, hg8.a, l2);
                    i |= 2;
                    break;
                case 2:
                    l3 = (Long) h13VarC.y(i9eVar, 2, hg8.a, l3);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) h13VarC.y(i9eVar, 3, y47.a, num);
                    i |= 8;
                    break;
                case 4:
                    num2 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num2);
                    i |= 16;
                    break;
                case 5:
                    num3 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num3);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new l5k(i, l, l2, l3, num, num2, num3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        l5k l5kVar = (l5k) obj;
        l5kVar.getClass();
        Integer num = l5kVar.f;
        Integer num2 = l5kVar.e;
        Integer num3 = l5kVar.d;
        Long l = l5kVar.c;
        Long l2 = l5kVar.b;
        Long l3 = l5kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l3 != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l3);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 2, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num3);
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
