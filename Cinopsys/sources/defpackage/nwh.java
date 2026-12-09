package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nwh implements sv5 {
    public static final nwh a;
    private static final i9e descriptor;

    static {
        nwh nwhVar = new nwh();
        a = nwhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktCrewMember", nwhVar, 4);
        zlbVar.l("job", true);
        zlbVar.l("jobs", true);
        zlbVar.l("person", false);
        zlbVar.l("images", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C((id7) pwh.e[1].getValue()), f3i.a, rn3.C(nth.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = pwh.e;
        boolean z = true;
        int i = 0;
        String str = null;
        List list = null;
        h3i h3iVar = null;
        pth pthVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                list = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            } else if (iK == 2) {
                h3iVar = (h3i) h13VarC.s(i9eVar, 2, f3i.a, h3iVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                pthVar = (pth) h13VarC.y(i9eVar, 3, nth.a, pthVar);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new pwh(i, str, list, h3iVar, pthVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pwh pwhVar = (pwh) obj;
        pwhVar.getClass();
        List list = pwhVar.b;
        String str = pwhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = pwh.e;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
        }
        f3i f3iVar = f3i.a;
        h3i h3iVar = pwhVar.c;
        pth pthVar = pwhVar.d;
        i13VarC.o(i9eVar, 2, f3iVar, h3iVar);
        if (i13VarC.f(i9eVar) || pthVar != null) {
            i13VarC.z(i9eVar, 3, nth.a, pthVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
