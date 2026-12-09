package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sw8 implements sv5 {
    public static final sw8 a;
    private static final i9e descriptor;

    static {
        sw8 sw8Var = new sw8();
        a = sw8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistMembershipWriteResponse", sw8Var, 6);
        zlbVar.l("updated", true);
        zlbVar.l("added", true);
        zlbVar.l("removed", true);
        zlbVar.l("existing", true);
        zlbVar.l("not_found", true);
        zlbVar.l("errors", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = uw8.g;
        n99 n99Var = n99.a;
        return new id7[]{rn3.C(n99Var), rn3.C(n99Var), rn3.C(n99Var), rn3.C(n99Var), rn3.C(n99Var), rn3.C((id7) zj7VarArr[5].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = uw8.g;
        boolean z = true;
        int i = 0;
        p99 p99Var = null;
        p99 p99Var2 = null;
        p99 p99Var3 = null;
        p99 p99Var4 = null;
        p99 p99Var5 = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    p99Var = (p99) h13VarC.y(i9eVar, 0, n99.a, p99Var);
                    i |= 1;
                    break;
                case 1:
                    p99Var2 = (p99) h13VarC.y(i9eVar, 1, n99.a, p99Var2);
                    i |= 2;
                    break;
                case 2:
                    p99Var3 = (p99) h13VarC.y(i9eVar, 2, n99.a, p99Var3);
                    i |= 4;
                    break;
                case 3:
                    p99Var4 = (p99) h13VarC.y(i9eVar, 3, n99.a, p99Var4);
                    i |= 8;
                    break;
                case 4:
                    p99Var5 = (p99) h13VarC.y(i9eVar, 4, n99.a, p99Var5);
                    i |= 16;
                    break;
                case 5:
                    list = (List) h13VarC.y(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new uw8(i, p99Var, p99Var2, p99Var3, p99Var4, p99Var5, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        uw8 uw8Var = (uw8) obj;
        uw8Var.getClass();
        List list = uw8Var.f;
        p99 p99Var = uw8Var.e;
        p99 p99Var2 = uw8Var.d;
        p99 p99Var3 = uw8Var.c;
        p99 p99Var4 = uw8Var.b;
        p99 p99Var5 = uw8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = uw8.g;
        if (i13VarC.f(i9eVar) || p99Var5 != null) {
            i13VarC.z(i9eVar, 0, n99.a, p99Var5);
        }
        if (i13VarC.f(i9eVar) || p99Var4 != null) {
            i13VarC.z(i9eVar, 1, n99.a, p99Var4);
        }
        if (i13VarC.f(i9eVar) || p99Var3 != null) {
            i13VarC.z(i9eVar, 2, n99.a, p99Var3);
        }
        if (i13VarC.f(i9eVar) || p99Var2 != null) {
            i13VarC.z(i9eVar, 3, n99.a, p99Var2);
        }
        if (i13VarC.f(i9eVar) || p99Var != null) {
            i13VarC.z(i9eVar, 4, n99.a, p99Var);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
