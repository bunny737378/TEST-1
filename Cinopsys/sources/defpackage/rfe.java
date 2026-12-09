package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rfe implements sv5 {
    public static final rfe a;
    private static final i9e descriptor;

    static {
        rfe rfeVar = new rfe();
        a = rfeVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.SettingsBackup", rfeVar, 1);
        zlbVar.l("values", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{tfe.b[0].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = tfe.b;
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
                map = (Map) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), map);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new tfe(i, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tfe tfeVar = (tfe) obj;
        tfeVar.getClass();
        Map map = tfeVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = tfe.b;
        if (i13VarC.f(i9eVar) || !e77.i(map, np4.q)) {
            i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
