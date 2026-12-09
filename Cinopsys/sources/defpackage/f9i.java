package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f9i implements sv5 {
    public static final f9i a;
    private static final i9e descriptor;

    static {
        f9i f9iVar = new f9i();
        a = f9iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktSentiments", f9iVar, 4);
        zlbVar.l("good", true);
        zlbVar.l("bad", true);
        zlbVar.l("analyzed_at", true);
        zlbVar.l("comment_count", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = h9i.e;
        return new id7[]{zj7VarArr[0].getValue(), zj7VarArr[1].getValue(), rn3.C(ocg.a), y47.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = h9i.e;
        boolean z = true;
        int i = 0;
        int iT = 0;
        List list = null;
        List list2 = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i |= 1;
            } else if (iK == 1) {
                list2 = (List) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list2);
                i |= 2;
            } else if (iK == 2) {
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                iT = h13VarC.t(i9eVar, 3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new h9i(i, list, list2, str, iT);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        h9i h9iVar = (h9i) obj;
        h9iVar.getClass();
        int i = h9iVar.d;
        String str = h9iVar.c;
        List list = h9iVar.b;
        List list2 = h9iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = h9i.e;
        boolean zF = i13VarC.f(i9eVar);
        mp4 mp4Var = mp4.q;
        if (zF || !e77.i(list2, mp4Var)) {
            i13VarC.o(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4Var)) {
            i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(3, i, i9eVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
