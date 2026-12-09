package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fae implements sv5 {
    public static final fae a;
    private static final i9e descriptor;

    static {
        fae faeVar = new fae();
        a = faeVar;
        zlb zlbVar = new zlb("com.google.firebase.sessions.SessionData", faeVar, 3);
        zlbVar.l("sessionDetails", false);
        zlbVar.l("backgroundTime", true);
        zlbVar.l("processDataMap", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{jae.a, rn3.C(h9h.a), rn3.C((id7) hae.d[2].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = hae.d;
        boolean z = true;
        int i = 0;
        lae laeVar = null;
        j9h j9hVar = null;
        Map map = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                laeVar = (lae) h13VarC.s(i9eVar, 0, jae.a, laeVar);
                i |= 1;
            } else if (iK == 1) {
                j9hVar = (j9h) h13VarC.y(i9eVar, 1, h9h.a, j9hVar);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                map = (Map) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new hae(i, laeVar, j9hVar, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        hae haeVar = (hae) obj;
        haeVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = hae.d;
        jae jaeVar = jae.a;
        lae laeVar = haeVar.a;
        Map map = haeVar.c;
        j9h j9hVar = haeVar.b;
        i13VarC.o(i9eVar, 0, jaeVar, laeVar);
        if (i13VarC.f(i9eVar) || j9hVar != null) {
            i13VarC.z(i9eVar, 1, h9h.a, j9hVar);
        }
        if (i13VarC.f(i9eVar) || map != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
