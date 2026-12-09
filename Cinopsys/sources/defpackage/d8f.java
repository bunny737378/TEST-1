package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d8f implements sv5 {
    public static final d8f a;
    private static final i9e descriptor;

    static {
        d8f d8fVar = new d8f();
        a = d8fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklCustomListItem", d8fVar, 9);
        zlbVar.l("title", true);
        zlbVar.l("year", true);
        zlbVar.l("type", true);
        zlbVar.l("poster", true);
        zlbVar.l("ids", true);
        zlbVar.l("position", true);
        zlbVar.l("user_position", true);
        zlbVar.l("ratings", true);
        zlbVar.l("release_date", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(y47.a);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        id7 id7VarC5 = rn3.C(pbf.a);
        hg8 hg8Var = hg8.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, rn3.C(hg8Var), rn3.C(hg8Var), rn3.C(sbf.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        rbf rbfVar = null;
        Long l = null;
        Long l2 = null;
        ubf ubfVar = null;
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
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) h13VarC.y(i9eVar, 3, ocg.a, str4);
                    i |= 8;
                    break;
                case 4:
                    rbfVar = (rbf) h13VarC.y(i9eVar, 4, pbf.a, rbfVar);
                    i |= 16;
                    break;
                case 5:
                    l = (Long) h13VarC.y(i9eVar, 5, hg8.a, l);
                    i |= 32;
                    break;
                case 6:
                    l2 = (Long) h13VarC.y(i9eVar, 6, hg8.a, l2);
                    i |= 64;
                    break;
                case 7:
                    ubfVar = (ubf) h13VarC.y(i9eVar, 7, sbf.a, ubfVar);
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
        return new f8f(i, str2, num, str3, str4, rbfVar, l, l2, ubfVar, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        f8f f8fVar = (f8f) obj;
        f8fVar.getClass();
        String str = f8fVar.i;
        ubf ubfVar = f8fVar.h;
        Long l = f8fVar.g;
        Long l2 = f8fVar.f;
        rbf rbfVar = f8fVar.e;
        String str2 = f8fVar.d;
        String str3 = f8fVar.c;
        Integer num = f8fVar.b;
        String str4 = f8fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || rbfVar != null) {
            i13VarC.z(i9eVar, 4, pbf.a, rbfVar);
        }
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 5, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 6, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || ubfVar != null) {
            i13VarC.z(i9eVar, 7, sbf.a, ubfVar);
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
