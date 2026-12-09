package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jyi implements sv5 {
    public static final jyi a;
    private static final i9e descriptor;

    static {
        jyi jyiVar = new jyi();
        a = jyiVar;
        zlb zlbVar = new zlb("video", jyiVar, 17);
        zlbVar.l("source", false);
        zlbVar.l("fallback_source", false);
        zlbVar.l("visible", false);
        zlbVar.l("show_controls", false);
        zlbVar.l("auto_play", false);
        zlbVar.l("loop", false);
        zlbVar.l("mute_audio", false);
        zlbVar.l("size", false);
        zlbVar.l("fit_mode", false);
        zlbVar.l("mask_shape", false);
        zlbVar.l("color_overlay", false);
        zlbVar.l("padding", false);
        zlbVar.l("margin", false);
        zlbVar.l("border", false);
        zlbVar.l("shadow", false);
        zlbVar.l("overrides", false);
        zlbVar.l("override_video_lid", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = lyi.r;
        id7 id7VarC = rn3.C(l6h.a);
        al1 al1Var = al1.a;
        id7 id7VarC2 = rn3.C(al1Var);
        id7 id7VarC3 = rn3.C(jl8.f);
        id7 id7VarC4 = rn3.C(zm2.a);
        i1b i1bVar = i1b.a;
        return new id7[]{r7h.a, id7VarC, id7VarC2, al1Var, al1Var, al1Var, al1Var, usf.a, kf5.e, id7VarC3, id7VarC4, rn3.C(i1bVar), rn3.C(i1bVar), rn3.C(bl1.a), rn3.C(tie.a), rn3.C((id7) zj7VarArr[15].getValue()), rn3.C(be8.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = lyi.r;
        List list = null;
        vie vieVar = null;
        dl1 dl1Var = null;
        l1b l1bVar = null;
        String str = null;
        xsf xsfVar = null;
        int i2 = 0;
        t7h t7hVar = null;
        n6h n6hVar = null;
        Boolean bool = null;
        jf5 jf5Var = null;
        hl8 hl8Var = null;
        bn2 bn2Var = null;
        l1b l1bVar2 = null;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    vieVar = vieVar;
                    list = list;
                    break;
                case 0:
                    t7hVar = (t7h) h13VarC.s(i9eVar, 0, r7h.a, t7hVar);
                    i2 |= 1;
                    vieVar = vieVar;
                    list = list;
                    break;
                case 1:
                    list = list;
                    n6hVar = (n6h) h13VarC.y(i9eVar, 1, l6h.a, n6hVar);
                    i2 |= 2;
                    t7hVar = t7hVar;
                    list = list;
                    break;
                case 2:
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    bool = (Boolean) h13VarC.y(i9eVar, 2, al1.a, bool);
                    i2 |= 4;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                case 3:
                    z2 = h13VarC.z(i9eVar, 3);
                    i2 |= 8;
                    t7hVar = t7hVar;
                    break;
                case 4:
                    z3 = h13VarC.z(i9eVar, 4);
                    i2 |= 16;
                    t7hVar = t7hVar;
                    break;
                case 5:
                    z4 = h13VarC.z(i9eVar, 5);
                    i2 |= 32;
                    t7hVar = t7hVar;
                    break;
                case 6:
                    z5 = h13VarC.z(i9eVar, 6);
                    i2 |= 64;
                    t7hVar = t7hVar;
                    break;
                case 7:
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    xsfVar = (xsf) h13VarC.s(i9eVar, 7, usf.a, xsfVar);
                    i2 |= 128;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                case 8:
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    jf5Var = (jf5) h13VarC.s(i9eVar, 8, kf5.e, jf5Var);
                    i2 |= 256;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                case 9:
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    hl8Var = (hl8) h13VarC.y(i9eVar, 9, jl8.f, hl8Var);
                    i2 |= 512;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                case 10:
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    bn2Var = (bn2) h13VarC.y(i9eVar, 10, zm2.a, bn2Var);
                    i2 |= 1024;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                case 11:
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    l1bVar2 = (l1b) h13VarC.y(i9eVar, 11, i1b.a, l1bVar2);
                    i2 |= 2048;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                case 12:
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    l1bVar = (l1b) h13VarC.y(i9eVar, 12, i1b.a, l1bVar);
                    i2 |= 4096;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    dl1Var = (dl1) h13VarC.y(i9eVar, 13, bl1.a, dl1Var);
                    i2 |= 8192;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                case 14:
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    vieVar = (vie) h13VarC.y(i9eVar, 14, tie.a, vieVar);
                    i2 |= 16384;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                case 15:
                    list = (List) h13VarC.y(i9eVar, 15, (id7) zj7VarArr[15].getValue(), list);
                    i = 32768;
                    i2 |= i;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                case 16:
                    de8 de8Var = (de8) h13VarC.y(i9eVar, 16, be8.a, str != null ? new de8(str) : null);
                    str = de8Var != null ? de8Var.a : null;
                    i = 65536;
                    i2 |= i;
                    t7hVar = t7hVar;
                    n6hVar = n6hVar;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        vie vieVar2 = vieVar;
        h13VarC.a(i9eVar);
        return new lyi(i2, t7hVar, n6hVar, bool, z2, z3, z4, z5, xsfVar, jf5Var, hl8Var, bn2Var, l1bVar2, l1bVar, dl1Var, vieVar2, list, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lyi lyiVar = (lyi) obj;
        lyiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = lyi.r;
        r7h r7hVar = r7h.a;
        t7h t7hVar = lyiVar.a;
        String str = lyiVar.q;
        i13VarC.o(i9eVar, 0, r7hVar, t7hVar);
        i13VarC.z(i9eVar, 1, l6h.a, lyiVar.b);
        i13VarC.z(i9eVar, 2, al1.a, lyiVar.c);
        i13VarC.n(i9eVar, 3, lyiVar.d);
        i13VarC.n(i9eVar, 4, lyiVar.e);
        i13VarC.n(i9eVar, 5, lyiVar.f);
        i13VarC.n(i9eVar, 6, lyiVar.g);
        i13VarC.o(i9eVar, 7, usf.a, lyiVar.h);
        i13VarC.o(i9eVar, 8, kf5.e, lyiVar.i);
        i13VarC.z(i9eVar, 9, jl8.f, lyiVar.j);
        i13VarC.z(i9eVar, 10, zm2.a, lyiVar.k);
        i1b i1bVar = i1b.a;
        i13VarC.z(i9eVar, 11, i1bVar, lyiVar.l);
        i13VarC.z(i9eVar, 12, i1bVar, lyiVar.m);
        i13VarC.z(i9eVar, 13, bl1.a, lyiVar.n);
        i13VarC.z(i9eVar, 14, tie.a, lyiVar.o);
        i13VarC.z(i9eVar, 15, (id7) zj7VarArr[15].getValue(), lyiVar.p);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 16, be8.a, str != null ? new de8(str) : null);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
