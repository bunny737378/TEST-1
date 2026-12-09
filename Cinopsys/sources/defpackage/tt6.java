package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tt6 implements sv5 {
    public static final tt6 a;
    private static final i9e descriptor;

    static {
        tt6 tt6Var = new tt6();
        a = tt6Var;
        zlb zlbVar = new zlb("image", tt6Var, 12);
        zlbVar.l("source", false);
        zlbVar.l("visible", true);
        zlbVar.l("size", true);
        zlbVar.l("override_source_lid", true);
        zlbVar.l("mask_shape", true);
        zlbVar.l("color_overlay", true);
        zlbVar.l("fit_mode", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        zlbVar.l("overrides", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = vt6.m;
        i1b i1bVar = i1b.a;
        return new id7[]{l6h.a, rn3.C(al1.a), usf.a, rn3.C(be8.a), rn3.C(jl8.f), rn3.C(zm2.a), kf5.e, i1bVar, i1bVar, rn3.C(bl1.a), rn3.C(tie.a), zj7VarArr[11].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = vt6.m;
        List list = null;
        vie vieVar = null;
        dl1 dl1Var = null;
        l1b l1bVar = null;
        boolean z = true;
        l1b l1bVar2 = null;
        int i = 0;
        n6h n6hVar = null;
        Boolean bool = null;
        xsf xsfVar = null;
        String str = null;
        hl8 hl8Var = null;
        bn2 bn2Var = null;
        jf5 jf5Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    list = list;
                    break;
                case 0:
                    n6hVar = (n6h) h13VarC.s(i9eVar, 0, l6h.a, n6hVar);
                    i |= 1;
                    z = z;
                    list = list;
                    break;
                case 1:
                    bool = (Boolean) h13VarC.y(i9eVar, 1, al1.a, bool);
                    i |= 2;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                case 2:
                    xsfVar = (xsf) h13VarC.s(i9eVar, 2, usf.a, xsfVar);
                    i |= 4;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                case 3:
                    de8 de8Var = (de8) h13VarC.y(i9eVar, 3, be8.a, str != null ? new de8(str) : null);
                    str = de8Var != null ? de8Var.a : null;
                    i |= 8;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                case 4:
                    hl8Var = (hl8) h13VarC.y(i9eVar, 4, jl8.f, hl8Var);
                    i |= 16;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                case 5:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 5, zm2.a, bn2Var);
                    i |= 32;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                case 6:
                    jf5Var = (jf5) h13VarC.s(i9eVar, 6, kf5.e, jf5Var);
                    i |= 64;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                case 7:
                    l1bVar2 = (l1b) h13VarC.s(i9eVar, 7, i1b.a, l1bVar2);
                    i |= 128;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                case 8:
                    l1bVar = (l1b) h13VarC.s(i9eVar, 8, i1b.a, l1bVar);
                    i |= 256;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                case 9:
                    dl1Var = (dl1) h13VarC.y(i9eVar, 9, bl1.a, dl1Var);
                    i |= 512;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                case 10:
                    vieVar = (vie) h13VarC.y(i9eVar, 10, tie.a, vieVar);
                    i |= 1024;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                case 11:
                    list = (List) h13VarC.s(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
                    i |= 2048;
                    z = z;
                    n6hVar = n6hVar;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new vt6(i, n6hVar, bool, xsfVar, str, hl8Var, bn2Var, jf5Var, l1bVar2, l1bVar, dl1Var, vieVar, list);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vt6 vt6Var = (vt6) obj;
        vt6Var.getClass();
        List list = vt6Var.l;
        vie vieVar = vt6Var.k;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = vt6.m;
        l6h l6hVar = l6h.a;
        n6h n6hVar = vt6Var.a;
        dl1 dl1Var = vt6Var.j;
        l1b l1bVar = vt6Var.i;
        l1b l1bVar2 = vt6Var.h;
        jf5 jf5Var = vt6Var.g;
        bn2 bn2Var = vt6Var.f;
        hl8 hl8Var = vt6Var.e;
        String str = vt6Var.d;
        xsf xsfVar = vt6Var.c;
        Boolean bool = vt6Var.b;
        i13VarC.o(i9eVar, 0, l6hVar, n6hVar);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 1, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || !e77.i(xsfVar, new xsf(new jtf(), new mtf()))) {
            i13VarC.o(i9eVar, 2, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, be8.a, str != null ? new de8(str) : null);
        }
        if (i13VarC.f(i9eVar) || hl8Var != null) {
            i13VarC.z(i9eVar, 4, jl8.f, hl8Var);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 5, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || jf5Var != jf5.FIT) {
            i13VarC.o(i9eVar, 6, kf5.e, jf5Var);
        }
        boolean zF = i13VarC.f(i9eVar);
        l1b l1bVar3 = l1b.e;
        if (zF) {
            i13VarC.o(i9eVar, 7, i1b.a, l1bVar2);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar2, l1bVar3)) {
                i13VarC.o(i9eVar, 7, i1b.a, l1bVar2);
            }
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.o(i9eVar, 8, i1b.a, l1bVar);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar, l1bVar3)) {
                i13VarC.o(i9eVar, 8, i1b.a, l1bVar);
            }
        }
        if (i13VarC.f(i9eVar) || dl1Var != null) {
            i13VarC.z(i9eVar, 9, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar) || vieVar != null) {
            i13VarC.z(i9eVar, 10, tie.a, vieVar);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
