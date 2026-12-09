package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v3i implements sv5 {
    public static final v3i a;
    private static final i9e descriptor;

    static {
        v3i v3iVar = new v3i();
        a = v3iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktPersonMovieCrewCredits", v3iVar, 11);
        zlbVar.l("directing", true);
        zlbVar.l("writing", true);
        zlbVar.l("production", true);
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
        zj7[] zj7VarArr = x3i.l;
        return new id7[]{rn3.C((id7) zj7VarArr[0].getValue()), rn3.C((id7) zj7VarArr[1].getValue()), rn3.C((id7) zj7VarArr[2].getValue()), rn3.C((id7) zj7VarArr[3].getValue()), rn3.C((id7) zj7VarArr[4].getValue()), rn3.C((id7) zj7VarArr[5].getValue()), rn3.C((id7) zj7VarArr[6].getValue()), rn3.C((id7) zj7VarArr[7].getValue()), rn3.C((id7) zj7VarArr[8].getValue()), rn3.C((id7) zj7VarArr[9].getValue()), rn3.C((id7) zj7VarArr[10].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        zj7[] zj7VarArr;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr2 = x3i.l;
        List list = null;
        List list2 = null;
        List list3 = null;
        boolean z = true;
        List list4 = null;
        int i = 0;
        List list5 = null;
        List list6 = null;
        List list7 = null;
        List list8 = null;
        List list9 = null;
        List list10 = null;
        List list11 = null;
        while (true) {
            while (true) {
                if (!z) {
                    h13VarC.a(i9eVar);
                    return new x3i(i, list5, list6, list7, list8, list9, list10, list11, list4, list3, list2, list);
                }
                int iK = h13VarC.k(i9eVar);
                switch (iK) {
                    case -1:
                        z = false;
                        continue;
                        break;
                    case 0:
                        zj7[] zj7VarArr3 = zj7VarArr2;
                        list5 = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr3[0].getValue(), list5);
                        i |= 1;
                        zj7VarArr2 = zj7VarArr3;
                        z = z;
                        continue;
                        break;
                    case 1:
                        zj7VarArr = zj7VarArr2;
                        list6 = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list6);
                        i |= 2;
                        break;
                    case 2:
                        zj7VarArr = zj7VarArr2;
                        list7 = (List) h13VarC.y(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list7);
                        i |= 4;
                        break;
                    case 3:
                        zj7VarArr = zj7VarArr2;
                        list8 = (List) h13VarC.y(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list8);
                        i |= 8;
                        break;
                    case 4:
                        zj7VarArr = zj7VarArr2;
                        list9 = (List) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list9);
                        i |= 16;
                        break;
                    case 5:
                        zj7VarArr = zj7VarArr2;
                        list10 = (List) h13VarC.y(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list10);
                        i |= 32;
                        break;
                    case 6:
                        zj7VarArr = zj7VarArr2;
                        list11 = (List) h13VarC.y(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list11);
                        i |= 64;
                        break;
                    case 7:
                        zj7VarArr = zj7VarArr2;
                        list4 = (List) h13VarC.y(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list4);
                        i |= 128;
                        break;
                    case 8:
                        zj7VarArr = zj7VarArr2;
                        list3 = (List) h13VarC.y(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list3);
                        i |= 256;
                        break;
                    case 9:
                        zj7VarArr = zj7VarArr2;
                        list2 = (List) h13VarC.y(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list2);
                        i |= 512;
                        break;
                    case 10:
                        zj7VarArr = zj7VarArr2;
                        list = (List) h13VarC.y(i9eVar, 10, (id7) zj7VarArr[10].getValue(), list);
                        i |= 1024;
                        break;
                    default:
                        qp3.d(iK);
                        return null;
                }
                zj7VarArr2 = zj7VarArr;
                z = z;
            }
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        x3i x3iVar = (x3i) obj;
        x3iVar.getClass();
        List list = x3iVar.k;
        List list2 = x3iVar.j;
        List list3 = x3iVar.i;
        List list4 = x3iVar.h;
        List list5 = x3iVar.g;
        List list6 = x3iVar.f;
        List list7 = x3iVar.e;
        List list8 = x3iVar.d;
        List list9 = x3iVar.c;
        List list10 = x3iVar.b;
        List list11 = x3iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = x3i.l;
        if (i13VarC.f(i9eVar) || list11 != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list11);
        }
        if (i13VarC.f(i9eVar) || list10 != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list10);
        }
        if (i13VarC.f(i9eVar) || list9 != null) {
            i13VarC.z(i9eVar, 2, (id7) zj7VarArr[2].getValue(), list9);
        }
        if (i13VarC.f(i9eVar) || list8 != null) {
            i13VarC.z(i9eVar, 3, (id7) zj7VarArr[3].getValue(), list8);
        }
        if (i13VarC.f(i9eVar) || list7 != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list7);
        }
        if (i13VarC.f(i9eVar) || list6 != null) {
            i13VarC.z(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list6);
        }
        if (i13VarC.f(i9eVar) || list5 != null) {
            i13VarC.z(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list5);
        }
        if (i13VarC.f(i9eVar) || list4 != null) {
            i13VarC.z(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list4);
        }
        if (i13VarC.f(i9eVar) || list3 != null) {
            i13VarC.z(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 10, (id7) zj7VarArr[10].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
