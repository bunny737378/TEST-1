package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ofh implements sv5 {
    public static final ofh a;
    private static final i9e descriptor;

    static {
        ofh ofhVar = new ofh();
        a = ofhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbCountryProviders", ofhVar, 6);
        zlbVar.l("link", true);
        zlbVar.l("flatrate", true);
        zlbVar.l("buy", true);
        zlbVar.l("rent", true);
        zlbVar.l("free", true);
        zlbVar.l("ads", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = qfh.g;
        return new id7[]{rn3.C(ocg.a), rn3.C((id7) zj7VarArr[1].getValue()), rn3.C((id7) zj7VarArr[2].getValue()), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C((id7) zj7VarArr[4].getValue()), rn3.C((id7) zj7VarArr[5].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = qfh.g;
        boolean z = true;
        int i = 0;
        String str = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    list = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    list2 = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list2);
                    i |= 4;
                    break;
                case 3:
                    list3 = (List) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list3);
                    i |= 8;
                    break;
                case 4:
                    list4 = (List) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list4);
                    i |= 16;
                    break;
                case 5:
                    list5 = (List) h13VarC.y(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list5);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new qfh(i, str, list, list2, list3, list4, list5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qfh qfhVar = (qfh) obj;
        qfhVar.getClass();
        List list = qfhVar.f;
        List list2 = qfhVar.e;
        List list3 = qfhVar.d;
        List list4 = qfhVar.c;
        List list5 = qfhVar.b;
        String str = qfhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = qfh.g;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list5 != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list5);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list2);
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
