package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z95 implements sv5 {
    public static final z95 a;
    private static final i9e descriptor;

    static {
        z95 z95Var = new z95();
        a = z95Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.domain.festive.FestiveThemeConfig", z95Var, 17);
        zlbVar.l("id", true);
        zlbVar.l("name", true);
        zlbVar.l("start", true);
        zlbVar.l("end", true);
        zlbVar.l("clock", true);
        zlbVar.l("priority", true);
        zlbVar.l("regions", true);
        zlbVar.l("enabled", true);
        zlbVar.l("accent", true);
        zlbVar.l("sprite", true);
        zlbVar.l("motion", true);
        zlbVar.l("count", true);
        zlbVar.l("tilt", true);
        zlbVar.l("glow", true);
        zlbVar.l("flicker", true);
        zlbVar.l("palette", true);
        zlbVar.l("flyby", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = ba5.r;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        al1 al1Var = al1.a;
        mg5 mg5Var = mg5.a;
        return new id7[]{ocgVar, zj7VarArr[1].getValue(), ocgVar, ocgVar, ocgVar, y47Var, zj7VarArr[6].getValue(), al1Var, rn3.C(s85.a), ocgVar, ocgVar, y47Var, mg5Var, mg5Var, al1Var, zj7VarArr[15].getValue(), rn3.C(f95.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        zj7[] zj7VarArr;
        int i;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr2 = ba5.r;
        float fJ = 0.0f;
        float fJ2 = 0.0f;
        h95 h95Var = null;
        List list = null;
        boolean z = true;
        u85 u85Var = null;
        int i2 = 0;
        String strO = null;
        Map map = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        int iT = 0;
        List list2 = null;
        boolean z2 = false;
        String strO5 = null;
        String strO6 = null;
        int iT2 = 0;
        boolean z3 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    zj7VarArr = zj7VarArr2;
                    z = false;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 0:
                    zj7VarArr = zj7VarArr2;
                    strO = h13VarC.o(i9eVar, 0);
                    i2 |= 1;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 1:
                    zj7VarArr = zj7VarArr2;
                    map = (Map) h13VarC.s(i9eVar, 1, (id7) zj7VarArr[1].getValue(), map);
                    i2 |= 2;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 2:
                    zj7VarArr = zj7VarArr2;
                    strO2 = h13VarC.o(i9eVar, 2);
                    i2 |= 4;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 3:
                    zj7VarArr = zj7VarArr2;
                    strO3 = h13VarC.o(i9eVar, 3);
                    i2 |= 8;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 4:
                    zj7VarArr = zj7VarArr2;
                    strO4 = h13VarC.o(i9eVar, 4);
                    i2 |= 16;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 5:
                    zj7VarArr = zj7VarArr2;
                    iT = h13VarC.t(i9eVar, 5);
                    i2 |= 32;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 6:
                    zj7VarArr = zj7VarArr2;
                    list2 = (List) h13VarC.s(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list2);
                    i2 |= 64;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 7:
                    zj7VarArr = zj7VarArr2;
                    z2 = h13VarC.z(i9eVar, 7);
                    i2 |= 128;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 8:
                    zj7VarArr = zj7VarArr2;
                    u85Var = (u85) h13VarC.y(i9eVar, 8, s85.a, u85Var);
                    i2 |= 256;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 9:
                    zj7VarArr = zj7VarArr2;
                    strO5 = h13VarC.o(i9eVar, 9);
                    i2 |= 512;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 10:
                    zj7VarArr = zj7VarArr2;
                    strO6 = h13VarC.o(i9eVar, 10);
                    i2 |= 1024;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 11:
                    zj7VarArr = zj7VarArr2;
                    iT2 = h13VarC.t(i9eVar, 11);
                    i2 |= 2048;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 12:
                    zj7VarArr = zj7VarArr2;
                    fJ = h13VarC.j(i9eVar, 12);
                    i2 |= 4096;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    zj7VarArr = zj7VarArr2;
                    fJ2 = h13VarC.j(i9eVar, 13);
                    i2 |= 8192;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 14:
                    zj7VarArr = zj7VarArr2;
                    z3 = h13VarC.z(i9eVar, 14);
                    i2 |= 16384;
                    continue;
                    zj7VarArr2 = zj7VarArr;
                    break;
                case 15:
                    zj7VarArr = zj7VarArr2;
                    list = (List) h13VarC.s(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list);
                    i = 32768;
                    break;
                case 16:
                    zj7VarArr = zj7VarArr2;
                    h95Var = (h95) h13VarC.y(i9eVar, 16, f95.a, h95Var);
                    i = 65536;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            i2 |= i;
            zj7VarArr2 = zj7VarArr;
        }
        h13VarC.a(i9eVar);
        return new ba5(i2, strO, map, strO2, strO3, strO4, iT, list2, z2, u85Var, strO5, strO6, iT2, fJ, fJ2, z3, list, h95Var);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0130  */
    /* JADX WARN: Code duplicated, block: B:68:0x0133  */
    /* JADX WARN: Code duplicated, block: B:73:0x0148 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x014a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0155  */
    /* JADX WARN: Code duplicated, block: B:78:0x0158  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0175  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        float f;
        float f2;
        List list;
        ba5 ba5Var = (ba5) obj;
        ba5Var.getClass();
        h95 h95Var = ba5Var.q;
        List list2 = ba5Var.p;
        boolean z = ba5Var.o;
        float f3 = ba5Var.n;
        float f4 = ba5Var.m;
        int i = ba5Var.l;
        String str = ba5Var.k;
        String str2 = ba5Var.j;
        u85 u85Var = ba5Var.i;
        boolean z2 = ba5Var.h;
        List list3 = ba5Var.g;
        int i2 = ba5Var.f;
        String str3 = ba5Var.e;
        String str4 = ba5Var.d;
        String str5 = ba5Var.c;
        Map map = ba5Var.b;
        String str6 = ba5Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ba5.r;
        if (i13VarC.f(i9eVar) || !e77.i(str6, "")) {
            i13VarC.w(i9eVar, 0, str6);
        }
        if (i13VarC.f(i9eVar) || !e77.i(map, np4.q)) {
            i13VarC.o(i9eVar, 1, (id7) zj7VarArr[1].getValue(), map);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str5, "")) {
            i13VarC.w(i9eVar, 2, str5);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str4, "")) {
            i13VarC.w(i9eVar, 3, str4);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str3, "local")) {
            i13VarC.w(i9eVar, 4, str3);
        }
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(5, i2, i9eVar);
        }
        boolean zF = i13VarC.f(i9eVar);
        mp4 mp4Var = mp4.q;
        if (zF || !e77.i(list3, mp4Var)) {
            i13VarC.o(i9eVar, 6, (id7) zj7VarArr[6].getValue(), list3);
        }
        if (i13VarC.f(i9eVar) || !z2) {
            i13VarC.n(i9eVar, 7, z2);
        }
        if (i13VarC.f(i9eVar) || u85Var != null) {
            i13VarC.z(i9eVar, 8, s85.a, u85Var);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str2, "")) {
            i13VarC.w(i9eVar, 9, str2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str, "fall")) {
            i13VarC.w(i9eVar, 10, str);
        }
        if (i13VarC.f(i9eVar) || i != 14) {
            i13VarC.v(11, i, i9eVar);
        }
        if (!i13VarC.f(i9eVar)) {
            f = f4;
            if (Float.compare(f, 180.0f) != 0) {
            }
            if (i13VarC.f(i9eVar)) {
                f2 = f3;
                if (Float.compare(f2, 0.25f) != 0) {
                }
                if (i13VarC.f(i9eVar) || z) {
                    i13VarC.n(i9eVar, 14, z);
                }
                if (i13VarC.f(i9eVar)) {
                    list = list2;
                    if (!e77.i(list, mp4Var)) {
                    }
                    if (i13VarC.f(i9eVar) || h95Var != null) {
                        i13VarC.z(i9eVar, 16, f95.a, h95Var);
                    }
                    i13VarC.a(i9eVar);
                }
                list = list2;
                i13VarC.o(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list);
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 16, f95.a, h95Var);
                } else {
                    i13VarC.z(i9eVar, 16, f95.a, h95Var);
                }
                i13VarC.a(i9eVar);
            }
            f2 = f3;
            i13VarC.E(i9eVar, 13, f2);
            if (i13VarC.f(i9eVar)) {
                i13VarC.n(i9eVar, 14, z);
            } else {
                i13VarC.n(i9eVar, 14, z);
            }
            if (i13VarC.f(i9eVar)) {
                list = list2;
                if (!e77.i(list, mp4Var)) {
                }
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 16, f95.a, h95Var);
                } else {
                    i13VarC.z(i9eVar, 16, f95.a, h95Var);
                }
                i13VarC.a(i9eVar);
            }
            list = list2;
            i13VarC.o(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list);
            if (i13VarC.f(i9eVar)) {
                i13VarC.z(i9eVar, 16, f95.a, h95Var);
            } else {
                i13VarC.z(i9eVar, 16, f95.a, h95Var);
            }
            i13VarC.a(i9eVar);
        }
        f = f4;
        i13VarC.E(i9eVar, 12, f);
        if (i13VarC.f(i9eVar)) {
            f2 = f3;
            if (Float.compare(f2, 0.25f) != 0) {
            }
            if (i13VarC.f(i9eVar)) {
                i13VarC.n(i9eVar, 14, z);
            } else {
                i13VarC.n(i9eVar, 14, z);
            }
            if (i13VarC.f(i9eVar)) {
                list = list2;
                if (!e77.i(list, mp4Var)) {
                }
                if (i13VarC.f(i9eVar)) {
                    i13VarC.z(i9eVar, 16, f95.a, h95Var);
                } else {
                    i13VarC.z(i9eVar, 16, f95.a, h95Var);
                }
                i13VarC.a(i9eVar);
            }
            list = list2;
            i13VarC.o(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list);
            if (i13VarC.f(i9eVar)) {
                i13VarC.z(i9eVar, 16, f95.a, h95Var);
            } else {
                i13VarC.z(i9eVar, 16, f95.a, h95Var);
            }
            i13VarC.a(i9eVar);
        }
        f2 = f3;
        i13VarC.E(i9eVar, 13, f2);
        if (i13VarC.f(i9eVar)) {
            i13VarC.n(i9eVar, 14, z);
        } else {
            i13VarC.n(i9eVar, 14, z);
        }
        if (i13VarC.f(i9eVar)) {
            list = list2;
            if (!e77.i(list, mp4Var)) {
            }
            if (i13VarC.f(i9eVar)) {
                i13VarC.z(i9eVar, 16, f95.a, h95Var);
            } else {
                i13VarC.z(i9eVar, 16, f95.a, h95Var);
            }
            i13VarC.a(i9eVar);
        }
        list = list2;
        i13VarC.o(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list);
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 16, f95.a, h95Var);
        } else {
            i13VarC.z(i9eVar, 16, f95.a, h95Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
