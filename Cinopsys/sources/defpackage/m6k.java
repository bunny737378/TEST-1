package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m6k implements sv5 {
    public static final m6k a;
    private static final i9e descriptor;

    static {
        m6k m6kVar = new m6k();
        a = m6kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrWriteBody", m6kVar, 6);
        zlbVar.l("movies", true);
        zlbVar.l("shows", true);
        zlbVar.l("seasons", true);
        zlbVar.l("episodes", true);
        zlbVar.l("people", true);
        zlbVar.l("allow_rewatch", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = o6k.g;
        return new id7[]{rn3.C((id7) zj7VarArr[0].getValue()), rn3.C((id7) zj7VarArr[1].getValue()), rn3.C((id7) zj7VarArr[2].getValue()), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C((id7) zj7VarArr[4].getValue()), rn3.C(al1.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = o6k.g;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        Boolean bool = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    list = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                    i |= 1;
                    break;
                case 1:
                    list2 = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list2);
                    i |= 2;
                    break;
                case 2:
                    list3 = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list3);
                    i |= 4;
                    break;
                case 3:
                    list4 = (List) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list4);
                    i |= 8;
                    break;
                case 4:
                    list5 = (List) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list5);
                    i |= 16;
                    break;
                case 5:
                    bool = (Boolean) h13VarC.y(i9eVar, 5, al1.a, bool);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new o6k(i, list, list2, list3, list4, list5, bool);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        o6k o6kVar = (o6k) obj;
        o6kVar.getClass();
        Boolean bool = o6kVar.f;
        List list = o6kVar.e;
        List list2 = o6kVar.d;
        List list3 = o6kVar.c;
        List list4 = o6kVar.b;
        List list5 = o6kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = o6k.g;
        if (i13VarC.f(i9eVar) || list5 != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list5);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 5, al1.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
