package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t9f implements sv5 {
    public static final t9f a;
    private static final i9e descriptor;

    static {
        t9f t9fVar = new t9f();
        a = t9fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklEpisodeTvdbNumber", t9fVar, 2);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new v9f(i, num, num2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        v9f v9fVar = (v9f) obj;
        v9fVar.getClass();
        Integer num = v9fVar.b;
        Integer num2 = v9fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
