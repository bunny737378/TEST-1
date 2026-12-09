package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d2i implements sv5 {
    public static final d2i a;
    private static final i9e descriptor;

    static {
        d2i d2iVar = new d2i();
        a = d2iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktMovieResponse", d2iVar, 8);
        zlbVar.l("watchers", true);
        zlbVar.l("user_count", true);
        zlbVar.l("watcher_count", true);
        zlbVar.l("play_count", true);
        zlbVar.l("collected_count", true);
        zlbVar.l("list_count", true);
        zlbVar.l("revenue", true);
        zlbVar.l("movie", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), j1i.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        Integer num4 = null;
        Integer num5 = null;
        Integer num6 = null;
        Integer num7 = null;
        l1i l1iVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                    i |= 1;
                    break;
                case 1:
                    num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                    i |= 2;
                    break;
                case 2:
                    num3 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num3);
                    i |= 4;
                    break;
                case 3:
                    num4 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num4);
                    i |= 8;
                    break;
                case 4:
                    num5 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num5);
                    i |= 16;
                    break;
                case 5:
                    num6 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num6);
                    i |= 32;
                    break;
                case 6:
                    num7 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num7);
                    i |= 64;
                    break;
                case 7:
                    l1iVar = (l1i) h13VarC.s(i9eVar, 7, j1i.a, l1iVar);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new f2i(i, num, num2, num3, num4, num5, num6, num7, l1iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f2i f2iVar = (f2i) obj;
        f2iVar.getClass();
        Integer num = f2iVar.g;
        Integer num2 = f2iVar.f;
        Integer num3 = f2iVar.e;
        Integer num4 = f2iVar.d;
        Integer num5 = f2iVar.c;
        Integer num6 = f2iVar.b;
        Integer num7 = f2iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num7 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num7);
        }
        if (i13VarC.f(i9eVar) || num6 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num6);
        }
        if (i13VarC.f(i9eVar) || num5 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num5);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 6, y47.a, num);
        }
        i13VarC.o(i9eVar, 7, j1i.a, f2iVar.h);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
