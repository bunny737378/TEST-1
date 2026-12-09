package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cu8 implements sv5 {
    public static final cu8 a;
    private static final i9e descriptor;

    static {
        cu8 cu8Var = new cu8();
        a = cu8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistJournalResponse", cu8Var, 5);
        zlbVar.l("journal", true);
        zlbVar.l("server_time", true);
        zlbVar.l("requires_full_sync", true);
        zlbVar.l("reason", true);
        zlbVar.l("pagination", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C((id7) eu8.f[0].getValue());
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(al1.a), rn3.C(ocgVar), rn3.C(qt8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = eu8.f;
        boolean z = true;
        int i = 0;
        List list = null;
        String str = null;
        Boolean bool = null;
        String str2 = null;
        st8 st8Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                bool = (Boolean) h13VarC.y(i9eVar, 2, al1.a, bool);
                i |= 4;
            } else if (iK == 3) {
                str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                st8Var = (st8) h13VarC.y(i9eVar, 4, qt8.a, st8Var);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new eu8(i, list, str, bool, str2, st8Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        eu8 eu8Var = (eu8) obj;
        eu8Var.getClass();
        st8 st8Var = eu8Var.e;
        String str = eu8Var.d;
        Boolean bool = eu8Var.c;
        String str2 = eu8Var.b;
        List list = eu8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = eu8.f;
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 2, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || st8Var != null) {
            i13VarC.z(i9eVar, 4, qt8.a, st8Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
