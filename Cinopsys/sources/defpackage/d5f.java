package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d5f implements sv5 {
    public static final d5f a;
    private static final i9e descriptor;

    static {
        d5f d5fVar = new d5f();
        a = d5fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.cdn.SimklCalendarV2Entry", d5fVar, 4);
        zlbVar.l("simkl_id", true);
        zlbVar.l("date", true);
        zlbVar.l("finale_type", true);
        zlbVar.l("episode", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(hg8.a), rn3.C(ocg.a), rn3.C(y47.a), rn3.C(g5f.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        String str = null;
        Integer num = null;
        i5f i5fVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                i5fVar = (i5f) h13VarC.y(i9eVar, 3, g5f.a, i5fVar);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new f5f(i, l, str, num, i5fVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f5f f5fVar = (f5f) obj;
        f5fVar.getClass();
        i5f i5fVar = f5fVar.d;
        Integer num = f5fVar.c;
        String str = f5fVar.b;
        Long l = f5fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || i5fVar != null) {
            i13VarC.z(i9eVar, 3, g5f.a, i5fVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
