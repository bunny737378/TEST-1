package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hwh implements sv5 {
    public static final hwh a;
    private static final i9e descriptor;

    static {
        hwh hwhVar = new hwh();
        a = hwhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktCredits", hwhVar, 2);
        zlbVar.l("cast", true);
        zlbVar.l("crew", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C((id7) jwh.c[0].getValue()), rn3.C(kwh.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = jwh.c;
        boolean z = true;
        int i = 0;
        List list = null;
        mwh mwhVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                mwhVar = (mwh) h13VarC.y(i9eVar, 1, kwh.a, mwhVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new jwh(i, list, mwhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        jwh jwhVar = (jwh) obj;
        jwhVar.getClass();
        mwh mwhVar = jwhVar.b;
        List list = jwhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = jwh.c;
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || mwhVar != null) {
            i13VarC.z(i9eVar, 1, kwh.a, mwhVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
