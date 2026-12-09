package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r4k implements sv5 {
    public static final r4k a;
    private static final i9e descriptor;

    static {
        r4k r4kVar = new r4k();
        a = r4kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrUserProfile", r4kVar, 10);
        zlbVar.l("id", true);
        zlbVar.l("info", true);
        zlbVar.l("images", true);
        zlbVar.l("plan", true);
        zlbVar.l("activity", true);
        zlbVar.l("stats", true);
        zlbVar.l("location", true);
        zlbVar.l("joined_at", true);
        zlbVar.l("streaming_services", true);
        zlbVar.l("networks", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = t4k.k;
        id7 id7VarC = rn3.C(hg8.a);
        id7 id7VarC2 = rn3.C(l4k.a);
        id7 id7VarC3 = rn3.C(i4k.a);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, rn3.C(ocgVar), rn3.C(c4k.a), rn3.C(x4k.a), rn3.C(o4k.a), rn3.C(ocgVar), rn3.C(mq7.b), rn3.C((id7) zj7VarArr[9].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = t4k.k;
        Map map = null;
        List list = null;
        boolean z = true;
        String str = null;
        int i = 0;
        Long l = null;
        n4k n4kVar = null;
        k4k k4kVar = null;
        String str2 = null;
        e4k e4kVar = null;
        z4k z4kVar = null;
        q4k q4kVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                    i |= 1;
                    break;
                case 1:
                    n4kVar = (n4k) h13VarC.y(i9eVar, 1, l4k.a, n4kVar);
                    i |= 2;
                    break;
                case 2:
                    k4kVar = (k4k) h13VarC.y(i9eVar, 2, i4k.a, k4kVar);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                    i |= 8;
                    break;
                case 4:
                    e4kVar = (e4k) h13VarC.y(i9eVar, 4, c4k.a, e4kVar);
                    i |= 16;
                    break;
                case 5:
                    z4kVar = (z4k) h13VarC.y(i9eVar, 5, x4k.a, z4kVar);
                    i |= 32;
                    break;
                case 6:
                    q4kVar = (q4k) h13VarC.y(i9eVar, 6, o4k.a, q4kVar);
                    i |= 64;
                    break;
                case 7:
                    str = (String) h13VarC.y(i9eVar, 7, ocg.a, str);
                    i |= 128;
                    break;
                case 8:
                    list = (List) h13VarC.y(i9eVar, 8, mq7.b, list);
                    i |= 256;
                    break;
                case 9:
                    map = (Map) h13VarC.y(i9eVar, 9, (id7) zj7VarArr[9].getValue(), map);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            zj7VarArr = zj7VarArr;
        }
        h13VarC.a(i9eVar);
        return new t4k(i, l, n4kVar, k4kVar, str2, e4kVar, z4kVar, q4kVar, str, list, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        t4k t4kVar = (t4k) obj;
        t4kVar.getClass();
        Map map = t4kVar.j;
        List list = t4kVar.i;
        String str = t4kVar.h;
        q4k q4kVar = t4kVar.g;
        z4k z4kVar = t4kVar.f;
        e4k e4kVar = t4kVar.e;
        String str2 = t4kVar.d;
        k4k k4kVar = t4kVar.c;
        n4k n4kVar = t4kVar.b;
        Long l = t4kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = t4k.k;
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || n4kVar != null) {
            i13VarC.z(i9eVar, 1, l4k.a, n4kVar);
        }
        if (i13VarC.f(i9eVar) || k4kVar != null) {
            i13VarC.z(i9eVar, 2, i4k.a, k4kVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || e4kVar != null) {
            i13VarC.z(i9eVar, 4, c4k.a, e4kVar);
        }
        if (i13VarC.f(i9eVar) || z4kVar != null) {
            i13VarC.z(i9eVar, 5, x4k.a, z4kVar);
        }
        if (i13VarC.f(i9eVar) || q4kVar != null) {
            i13VarC.z(i9eVar, 6, o4k.a, q4kVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 8, mq7.b, list);
        }
        if (i13VarC.f(i9eVar) || map != null) {
            i13VarC.z(i9eVar, 9, (id7) zj7VarArr[9].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
