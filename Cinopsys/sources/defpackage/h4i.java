package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h4i implements sv5 {
    public static final h4i a;
    private static final i9e descriptor;

    static {
        h4i h4iVar = new h4i();
        a = h4iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktPersonShowCrewCredits", h4iVar, 12);
        zlbVar.l("directing", true);
        zlbVar.l("writing", true);
        zlbVar.l("production", true);
        zlbVar.l("created by", true);
        zlbVar.l("art", true);
        zlbVar.l("crew", true);
        zlbVar.l("costume & make-up", true);
        zlbVar.l("sound", true);
        zlbVar.l("camera", true);
        zlbVar.l("lighting", true);
        zlbVar.l("visual effects", true);
        zlbVar.l("editing", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = j4i.m;
        return new id7[]{rn3.C((id7) zj7VarArr[0].getValue()), rn3.C((id7) zj7VarArr[1].getValue()), rn3.C((id7) zj7VarArr[2].getValue()), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C((id7) zj7VarArr[4].getValue()), rn3.C((id7) zj7VarArr[5].getValue()), rn3.C((id7) zj7VarArr[6].getValue()), rn3.C((id7) zj7VarArr[7].getValue()), rn3.C((id7) zj7VarArr[8].getValue()), rn3.C((id7) zj7VarArr[9].getValue()), rn3.C((id7) zj7VarArr[10].getValue()), rn3.C((id7) zj7VarArr[11].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = j4i.m;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        boolean z = true;
        List list5 = null;
        int i = 0;
        List list6 = null;
        List list7 = null;
        List list8 = null;
        List list9 = null;
        List list10 = null;
        List list11 = null;
        List list12 = null;
        while (true) {
            while (true) {
                if (!z) {
                    h13VarC.a(i9eVar);
                    return new j4i(i, list6, list7, list8, list9, list10, list11, list12, list5, list4, list3, list2, list);
                }
                int iK = h13VarC.k(i9eVar);
                switch (iK) {
                    case -1:
                        z = false;
                        continue;
                        break;
                    case 0:
                        list6 = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list6);
                        i |= 1;
                        z = z;
                        continue;
                        break;
                    case 1:
                        list7 = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list7);
                        i |= 2;
                        break;
                    case 2:
                        list8 = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list8);
                        i |= 4;
                        break;
                    case 3:
                        list9 = (List) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list9);
                        i |= 8;
                        break;
                    case 4:
                        list10 = (List) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list10);
                        i |= 16;
                        break;
                    case 5:
                        list11 = (List) h13VarC.y(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list11);
                        i |= 32;
                        break;
                    case 6:
                        list12 = (List) h13VarC.y(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list12);
                        i |= 64;
                        break;
                    case 7:
                        list5 = (List) h13VarC.y(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list5);
                        i |= 128;
                        break;
                    case 8:
                        list4 = (List) h13VarC.y(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list4);
                        i |= 256;
                        break;
                    case 9:
                        list3 = (List) h13VarC.y(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list3);
                        i |= 512;
                        break;
                    case 10:
                        list2 = (List) h13VarC.y(i9eVar, 10, (id7) zj7VarArr[10].getValue(), list2);
                        i |= 1024;
                        break;
                    case 11:
                        list = (List) h13VarC.y(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
                        i |= 2048;
                        break;
                    default:
                        qp3.d(iK);
                        return null;
                }
                z = z;
                list6 = list6;
            }
            list = list;
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        j4i j4iVar = (j4i) obj;
        j4iVar.getClass();
        List list = j4iVar.l;
        List list2 = j4iVar.k;
        List list3 = j4iVar.j;
        List list4 = j4iVar.i;
        List list5 = j4iVar.h;
        List list6 = j4iVar.g;
        List list7 = j4iVar.f;
        List list8 = j4iVar.e;
        List list9 = j4iVar.d;
        List list10 = j4iVar.c;
        List list11 = j4iVar.b;
        List list12 = j4iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = j4i.m;
        if (i13VarC.f(i9eVar) || list12 != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list12);
        }
        if (i13VarC.f(i9eVar) || list11 != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list11);
        }
        if (i13VarC.f(i9eVar) || list10 != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list10);
        }
        if (i13VarC.f(i9eVar) || list9 != null) {
            i13VarC.z(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list9);
        }
        if (i13VarC.f(i9eVar) || list8 != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list8);
        }
        if (i13VarC.f(i9eVar) || list7 != null) {
            i13VarC.z(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list7);
        }
        if (i13VarC.f(i9eVar) || list6 != null) {
            i13VarC.z(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list6);
        }
        if (i13VarC.f(i9eVar) || list5 != null) {
            i13VarC.z(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list5);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 10, (id7) zj7VarArr[10].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
