package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qq8 implements sv5 {
    public static final qq8 a;
    private static final i9e descriptor;

    static {
        qq8 qq8Var = new qq8();
        a = qq8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistDiscussionLikeResponse", qq8Var, 4);
        zlbVar.l("liked", true);
        zlbVar.l("like_count", true);
        zlbVar.l("my_reaction", true);
        zlbVar.l("reactions", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(al1.a), rn3.C(y47.a), rn3.C(ocg.a), sq8.e[3].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = sq8.e;
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        Integer num = null;
        String str = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool);
                i |= 1;
            } else if (iK == 1) {
                num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                i |= 2;
            } else if (iK == 2) {
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.s(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new sq8(i, bool, num, str, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        sq8 sq8Var = (sq8) obj;
        sq8Var.getClass();
        List list = sq8Var.d;
        String str = sq8Var.c;
        Integer num = sq8Var.b;
        Boolean bool = sq8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = sq8.e;
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 0, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
