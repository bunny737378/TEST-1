package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sei implements sv5 {
    public static final sei a;
    private static final i9e descriptor;

    static {
        sei seiVar = new sei();
        a = seiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktUserImages", seiVar, 1);
        zlbVar.l("avatar", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C((id7) uei.b[0].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = uei.b;
        boolean z = true;
        int i = 0;
        Map map = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                map = (Map) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), map);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new uei(i, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        uei ueiVar = (uei) obj;
        ueiVar.getClass();
        Map map = ueiVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = uei.b;
        if (i13VarC.f(i9eVar) || map != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
