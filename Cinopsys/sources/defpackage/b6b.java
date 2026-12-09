package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b6b implements sv5 {
    public static final b6b a;
    private static final i9e descriptor;

    static {
        b6b b6bVar = new b6b();
        a = b6bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.PartialVideoComponent", b6bVar, 16);
        zlbVar.l("source", true);
        zlbVar.l("fallback_source", true);
        zlbVar.l("visible", true);
        zlbVar.l("show_controls", true);
        zlbVar.l("auto_play", true);
        zlbVar.l("loop", true);
        zlbVar.l("mute_audio", true);
        zlbVar.l("size", true);
        zlbVar.l("fit_mode", true);
        zlbVar.l("mask_shape", true);
        zlbVar.l("color_overlay", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        zlbVar.l("override_video_lid", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(r7h.a);
        id7 id7VarC2 = rn3.C(l6h.a);
        al1 al1Var = al1.a;
        id7 id7VarC3 = rn3.C(al1Var);
        id7 id7VarC4 = rn3.C(al1Var);
        id7 id7VarC5 = rn3.C(al1Var);
        id7 id7VarC6 = rn3.C(al1Var);
        id7 id7VarC7 = rn3.C(al1Var);
        id7 id7VarC8 = rn3.C(usf.a);
        id7 id7VarC9 = rn3.C(kf5.e);
        id7 id7VarC10 = rn3.C(jl8.f);
        id7 id7VarC11 = rn3.C(zm2.a);
        i1b i1bVar = i1b.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, rn3.C(i1bVar), rn3.C(i1bVar), rn3.C(bl1.a), rn3.C(tie.a), rn3.C(be8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        t7h t7hVar;
        Boolean bool;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        l1b l1bVar = null;
        bn2 bn2Var = null;
        hl8 hl8Var = null;
        l1b l1bVar2 = null;
        jf5 jf5Var = null;
        int i = 0;
        dl1 dl1Var = null;
        vie vieVar = null;
        String str = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        Boolean bool5 = null;
        xsf xsfVar = null;
        boolean z = true;
        t7h t7hVar2 = null;
        n6h n6hVar = null;
        Boolean bool6 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    t7hVar = t7hVar2;
                    z = false;
                    bn2Var = bn2Var;
                    bool3 = bool3;
                    t7hVar2 = t7hVar;
                    l1bVar = l1bVar;
                    break;
                case 0:
                    t7hVar = (t7h) h13VarC.y(i9eVar, 0, r7h.a, t7hVar2);
                    i |= 1;
                    bn2Var = bn2Var;
                    bool2 = bool2;
                    bool3 = bool3;
                    t7hVar2 = t7hVar;
                    l1bVar = l1bVar;
                    break;
                case 1:
                    bool = bool2;
                    n6hVar = (n6h) h13VarC.y(i9eVar, 1, l6h.a, n6hVar);
                    i |= 2;
                    bool6 = bool6;
                    bool2 = bool;
                    bool3 = bool3;
                    l1bVar = l1bVar;
                    break;
                case 2:
                    bool = bool2;
                    bool6 = (Boolean) h13VarC.y(i9eVar, 2, al1.a, bool6);
                    i |= 4;
                    bool2 = bool;
                    bool3 = bool3;
                    l1bVar = l1bVar;
                    break;
                case 3:
                    l1bVar = l1bVar;
                    bool3 = bool3;
                    bool2 = (Boolean) h13VarC.y(i9eVar, 3, al1.a, bool2);
                    i |= 8;
                    bool3 = bool3;
                    l1bVar = l1bVar;
                    break;
                case 4:
                    l1bVar = l1bVar;
                    bool3 = (Boolean) h13VarC.y(i9eVar, 4, al1.a, bool3);
                    i |= 16;
                    bool2 = bool2;
                    l1bVar = l1bVar;
                    break;
                case 5:
                    bool4 = (Boolean) h13VarC.y(i9eVar, 5, al1.a, bool4);
                    i |= 32;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                case 6:
                    bool5 = (Boolean) h13VarC.y(i9eVar, 6, al1.a, bool5);
                    i |= 64;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                case 7:
                    xsfVar = (xsf) h13VarC.y(i9eVar, 7, usf.a, xsfVar);
                    i |= 128;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                case 8:
                    jf5Var = (jf5) h13VarC.y(i9eVar, 8, kf5.e, jf5Var);
                    i |= 256;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                case 9:
                    hl8Var = (hl8) h13VarC.y(i9eVar, 9, jl8.f, hl8Var);
                    i |= 512;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                case 10:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 10, zm2.a, bn2Var);
                    i |= 1024;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                case 11:
                    l1bVar = (l1b) h13VarC.y(i9eVar, 11, i1b.a, l1bVar);
                    i |= 2048;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                case 12:
                    l1bVar2 = (l1b) h13VarC.y(i9eVar, 12, i1b.a, l1bVar2);
                    i |= 4096;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    dl1Var = (dl1) h13VarC.y(i9eVar, 13, bl1.a, dl1Var);
                    i |= 8192;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                case 14:
                    vieVar = (vie) h13VarC.y(i9eVar, 14, tie.a, vieVar);
                    i |= 16384;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                case 15:
                    de8 de8Var = (de8) h13VarC.y(i9eVar, 15, be8.a, str != null ? new de8(str) : null);
                    str = de8Var != null ? de8Var.a : null;
                    i |= 32768;
                    bool2 = bool2;
                    bool3 = bool3;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        l1b l1bVar3 = l1bVar;
        Boolean bool7 = bool3;
        t7h t7hVar3 = t7hVar2;
        n6h n6hVar2 = n6hVar;
        Boolean bool8 = bool6;
        h13VarC.a(i9eVar);
        return new d6b(i, t7hVar3, n6hVar2, bool8, bool2, bool7, bool4, bool5, xsfVar, jf5Var, hl8Var, bn2Var, l1bVar3, l1bVar2, dl1Var, vieVar, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        d6b d6bVar = (d6b) obj;
        d6bVar.getClass();
        String str = d6bVar.p;
        vie vieVar = d6bVar.o;
        dl1 dl1Var = d6bVar.n;
        l1b l1bVar = d6bVar.m;
        l1b l1bVar2 = d6bVar.l;
        bn2 bn2Var = d6bVar.k;
        hl8 hl8Var = d6bVar.j;
        jf5 jf5Var = d6bVar.i;
        xsf xsfVar = d6bVar.h;
        Boolean bool = d6bVar.g;
        Boolean bool2 = d6bVar.f;
        Boolean bool3 = d6bVar.e;
        Boolean bool4 = d6bVar.d;
        Boolean bool5 = d6bVar.c;
        n6h n6hVar = d6bVar.b;
        t7h t7hVar = d6bVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || t7hVar != null) {
            i13VarC.z(i9eVar, 0, r7h.a, t7hVar);
        }
        if (i13VarC.f(i9eVar) || n6hVar != null) {
            i13VarC.z(i9eVar, 1, l6h.a, n6hVar);
        }
        if (i13VarC.f(i9eVar) || bool5 != null) {
            i13VarC.z(i9eVar, 2, al1.a, bool5);
        }
        if (i13VarC.f(i9eVar) || bool4 != null) {
            i13VarC.z(i9eVar, 3, al1.a, bool4);
        }
        if (i13VarC.f(i9eVar) || bool3 != null) {
            i13VarC.z(i9eVar, 4, al1.a, bool3);
        }
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 5, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 6, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || xsfVar != null) {
            i13VarC.z(i9eVar, 7, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || jf5Var != null) {
            i13VarC.z(i9eVar, 8, kf5.e, jf5Var);
        }
        if (i13VarC.f(i9eVar) || hl8Var != null) {
            i13VarC.z(i9eVar, 9, jl8.f, hl8Var);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 10, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || l1bVar2 != null) {
            i13VarC.z(i9eVar, 11, i1b.a, l1bVar2);
        }
        if (i13VarC.f(i9eVar) || l1bVar != 0) {
            i13VarC.z(i9eVar, 12, i1b.a, l1bVar);
        }
        if (i13VarC.f(i9eVar) || dl1Var != 0) {
            i13VarC.z(i9eVar, 13, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar) || vieVar != null) {
            i13VarC.z(i9eVar, 14, tie.a, vieVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 15, be8.a, str != null ? new de8(str) : null);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
