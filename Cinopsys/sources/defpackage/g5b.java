package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g5b implements sv5 {
    public static final g5b a;
    private static final i9e descriptor;

    static {
        g5b g5bVar = new g5b();
        a = g5bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PartialImageComponent", g5bVar, 11);
        zlbVar.l("visible", true);
        zlbVar.l("source", true);
        zlbVar.l("size", true);
        zlbVar.l("override_source_lid", true);
        zlbVar.l("fit_mode", true);
        zlbVar.l("mask_shape", true);
        zlbVar.l("color_overlay", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(al1.a);
        id7 id7VarC2 = rn3.C(l6h.a);
        id7 id7VarC3 = rn3.C(usf.a);
        id7 id7VarC4 = rn3.C(be8.a);
        id7 id7VarC5 = rn3.C(kf5.e);
        id7 id7VarC6 = rn3.C(jl8.f);
        id7 id7VarC7 = rn3.C(zm2.a);
        i1b i1bVar = i1b.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, rn3.C(i1bVar), rn3.C(i1bVar), rn3.C(bl1.a), rn3.C(tie.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        vie vieVar = null;
        dl1 dl1Var = null;
        boolean z = true;
        l1b l1bVar = null;
        int i = 0;
        Boolean bool = null;
        n6h n6hVar = null;
        xsf xsfVar = null;
        String str = null;
        jf5 jf5Var = null;
        hl8 hl8Var = null;
        bn2 bn2Var = null;
        l1b l1bVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    bool = (Boolean) h13VarC.y(i9eVar, 0, al1.a, bool);
                    i |= 1;
                    break;
                case 1:
                    n6hVar = (n6h) h13VarC.y(i9eVar, 1, l6h.a, n6hVar);
                    i |= 2;
                    break;
                case 2:
                    xsfVar = (xsf) h13VarC.y(i9eVar, 2, usf.a, xsfVar);
                    i |= 4;
                    break;
                case 3:
                    de8 de8Var = (de8) h13VarC.y(i9eVar, 3, be8.a, str != null ? new de8(str) : null);
                    str = de8Var != null ? de8Var.a : null;
                    i |= 8;
                    break;
                case 4:
                    jf5Var = (jf5) h13VarC.y(i9eVar, 4, kf5.e, jf5Var);
                    i |= 16;
                    break;
                case 5:
                    hl8Var = (hl8) h13VarC.y(i9eVar, 5, jl8.f, hl8Var);
                    i |= 32;
                    break;
                case 6:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 6, zm2.a, bn2Var);
                    i |= 64;
                    break;
                case 7:
                    l1bVar2 = (l1b) h13VarC.y(i9eVar, 7, i1b.a, l1bVar2);
                    i |= 128;
                    break;
                case 8:
                    l1bVar = (l1b) h13VarC.y(i9eVar, 8, i1b.a, l1bVar);
                    i |= 256;
                    break;
                case 9:
                    dl1Var = (dl1) h13VarC.y(i9eVar, 9, bl1.a, dl1Var);
                    i |= 512;
                    break;
                case 10:
                    vieVar = (vie) h13VarC.y(i9eVar, 10, tie.a, vieVar);
                    i |= 1024;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            z = z;
        }
        h13VarC.a(i9eVar);
        return new i5b(i, bool, n6hVar, xsfVar, str, jf5Var, hl8Var, bn2Var, l1bVar2, l1bVar, dl1Var, vieVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        i5b i5bVar = (i5b) obj;
        i5bVar.getClass();
        vie vieVar = i5bVar.k;
        dl1 dl1Var = i5bVar.j;
        l1b l1bVar = i5bVar.i;
        l1b l1bVar2 = i5bVar.h;
        bn2 bn2Var = i5bVar.g;
        hl8 hl8Var = i5bVar.f;
        jf5 jf5Var = i5bVar.e;
        String str = i5bVar.d;
        xsf xsfVar = i5bVar.c;
        n6h n6hVar = i5bVar.b;
        Boolean bool = i5bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(bool, Boolean.TRUE)) {
            i13VarC.z(i9eVar, 0, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || n6hVar != null) {
            i13VarC.z(i9eVar, 1, l6h.a, n6hVar);
        }
        if (i13VarC.f(i9eVar) || xsfVar != null) {
            i13VarC.z(i9eVar, 2, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, be8.a, str != null ? new de8(str) : null);
        }
        if (i13VarC.f(i9eVar) || jf5Var != null) {
            i13VarC.z(i9eVar, 4, kf5.e, jf5Var);
        }
        if (i13VarC.f(i9eVar) || hl8Var != null) {
            i13VarC.z(i9eVar, 5, jl8.f, hl8Var);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 6, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || l1bVar2 != null) {
            i13VarC.z(i9eVar, 7, i1b.a, l1bVar2);
        }
        if (i13VarC.f(i9eVar) || l1bVar != null) {
            i13VarC.z(i9eVar, 8, i1b.a, l1bVar);
        }
        if (i13VarC.f(i9eVar) || dl1Var != null) {
            i13VarC.z(i9eVar, 9, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar) || vieVar != null) {
            i13VarC.z(i9eVar, 10, tie.a, vieVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
