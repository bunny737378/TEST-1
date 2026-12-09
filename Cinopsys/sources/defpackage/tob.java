package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tob implements sv5 {
    public static final tob a;
    private static final i9e descriptor;

    static {
        tob tobVar = new tob();
        a = tobVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.PostSeasonWithShow", tobVar, 2);
        zlbVar.l("ids", false);
        zlbVar.l("seasons", false);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{tyh.a, vob.c[1].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = vob.c;
        boolean z = true;
        int i = 0;
        vyh vyhVar = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                vyhVar = (vyh) h13VarC.s(i9eVar, 0, tyh.a, vyhVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new vob(i, vyhVar, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vob vobVar = (vob) obj;
        vobVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = vob.c;
        i13VarC.o(i9eVar, 0, tyh.a, vobVar.a);
        i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), vobVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
