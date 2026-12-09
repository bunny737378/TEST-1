package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m5f implements sv5 {
    public static final m5f a;
    private static final i9e descriptor;

    static {
        m5f m5fVar = new m5f();
        a = m5fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.cdn.SimklCalendarV2Response", m5fVar, 2);
        zlbVar.l("calendar", true);
        zlbVar.l("metadata", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = o5f.c;
        return new id7[]{zj7VarArr[0].getValue(), zj7VarArr[1].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = o5f.c;
        boolean z = true;
        int i = 0;
        List list = null;
        Map map = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                map = (Map) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), map);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new o5f(i, list, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        o5f o5fVar = (o5f) obj;
        o5fVar.getClass();
        Map map = o5fVar.b;
        List list = o5fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = o5f.c;
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || !e77.i(map, np4.q)) {
            i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
