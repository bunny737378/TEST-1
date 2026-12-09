package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t6k implements sv5 {
    public static final t6k a;
    private static final i9e descriptor;

    static {
        t6k t6kVar = new t6k();
        a = t6kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrWriteItem", t6kVar, 8);
        zlbVar.l("id", true);
        zlbVar.l("status", true);
        zlbVar.l("tracked_at", true);
        zlbVar.l("tracked_at_unknown", true);
        zlbVar.l("rating", true);
        zlbVar.l("rated_at", true);
        zlbVar.l("text", true);
        zlbVar.l("seasons", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = v6k.i;
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(al1.a), rn3.C(te4.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[7].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = v6k.i;
        Object obj = null;
        boolean z = true;
        List list = null;
        Long l = null;
        String str = null;
        String str2 = null;
        Boolean bool = null;
        Double d = null;
        String str3 = null;
        String str4 = null;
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
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    bool = (Boolean) h13VarC.y(i9eVar, 3, al1.a, bool);
                    i |= 8;
                    break;
                case 4:
                    d = (Double) h13VarC.y(i9eVar, 4, te4.a, d);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) h13VarC.y(i9eVar, 5, ocg.a, str3);
                    i |= 32;
                    break;
                case 6:
                    str4 = (String) h13VarC.y(i9eVar, 6, ocg.a, str4);
                    i |= 64;
                    break;
                case 7:
                    list = (List) h13VarC.y(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new v6k(i, l, str, str2, bool, d, str3, str4, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        v6k v6kVar = (v6k) obj;
        v6kVar.getClass();
        List list = v6kVar.h;
        String str = v6kVar.g;
        String str2 = v6kVar.f;
        Double d = v6kVar.e;
        Boolean bool = v6kVar.d;
        String str3 = v6kVar.c;
        String str4 = v6kVar.b;
        Long l = v6kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = v6k.i;
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 3, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 4, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
