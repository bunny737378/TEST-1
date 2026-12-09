package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s9e implements sv5 {
    public static final s9e a;
    private static final i9e descriptor;

    static {
        s9e s9eVar = new s9e();
        a = s9eVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.ServiceAvatarBackup", s9eVar, 4);
        zlbVar.l("backends", true);
        zlbVar.l("base64", true);
        zlbVar.l("extension", true);
        zlbVar.l("recipe", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{u9e.e[0].getValue(), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = u9e.e;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new u9e(i, str, str2, str3, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        u9e u9eVar = (u9e) obj;
        u9eVar.getClass();
        String str = u9eVar.d;
        String str2 = u9eVar.c;
        String str3 = u9eVar.b;
        List list = u9eVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = u9e.e;
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
