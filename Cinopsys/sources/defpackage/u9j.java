package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u9j implements sv5 {
    public static final u9j a;
    private static final i9e descriptor;

    static {
        u9j u9jVar = new u9j();
        a = u9jVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrAccountSettings", u9jVar, 6);
        zlbVar.l("id", true);
        zlbVar.l("info", true);
        zlbVar.l("images", true);
        zlbVar.l("location", true);
        zlbVar.l("plan", true);
        zlbVar.l("privacy", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(hg8.a), rn3.C(n9j.a), rn3.C(k9j.a), rn3.C(q9j.a), rn3.C(ocg.a), rn3.C((id7) w9j.g[5].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = w9j.g;
        boolean z = true;
        int i = 0;
        Long l = null;
        p9j p9jVar = null;
        m9j m9jVar = null;
        s9j s9jVar = null;
        String str = null;
        Map map = null;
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
                    p9jVar = (p9j) h13VarC.y(i9eVar, 1, n9j.a, p9jVar);
                    i |= 2;
                    break;
                case 2:
                    m9jVar = (m9j) h13VarC.y(i9eVar, 2, k9j.a, m9jVar);
                    i |= 4;
                    break;
                case 3:
                    s9jVar = (s9j) h13VarC.y(i9eVar, 3, q9j.a, s9jVar);
                    i |= 8;
                    break;
                case 4:
                    str = (String) h13VarC.y(i9eVar, 4, ocg.a, str);
                    i |= 16;
                    break;
                case 5:
                    map = (Map) h13VarC.y(i9eVar, 5, (id7) zj7VarArr[5].getValue(), map);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new w9j(i, l, p9jVar, m9jVar, s9jVar, str, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        w9j w9jVar = (w9j) obj;
        w9jVar.getClass();
        Map map = w9jVar.f;
        String str = w9jVar.e;
        s9j s9jVar = w9jVar.d;
        m9j m9jVar = w9jVar.c;
        p9j p9jVar = w9jVar.b;
        Long l = w9jVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = w9j.g;
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || p9jVar != null) {
            i13VarC.z(i9eVar, 1, n9j.a, p9jVar);
        }
        if (i13VarC.f(i9eVar) || m9jVar != null) {
            i13VarC.z(i9eVar, 2, k9j.a, m9jVar);
        }
        if (i13VarC.f(i9eVar) || s9jVar != null) {
            i13VarC.z(i9eVar, 3, q9j.a, s9jVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || map != null) {
            i13VarC.z(i9eVar, 5, (id7) zj7VarArr[5].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
