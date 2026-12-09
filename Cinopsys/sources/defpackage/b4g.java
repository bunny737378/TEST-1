package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b4g implements sv5 {
    public static final b4g a;
    private static final i9e descriptor;

    static {
        b4g b4gVar = new b4g();
        a = b4gVar;
        zlb zlbVar = new zlb("stack", b4gVar, 16);
        zlbVar.l("components", false);
        zlbVar.l("visible", true);
        zlbVar.l("dimension", true);
        zlbVar.l("size", true);
        zlbVar.l("spacing", true);
        zlbVar.l("background_color", true);
        zlbVar.l("background", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("shape", true);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        zlbVar.l("badge", true);
        zlbVar.l("overflow", true);
        zlbVar.l("overrides", true);
        zlbVar.l("name", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = f4g.q;
        i1b i1bVar = i1b.a;
        return new id7[]{zj7VarArr[0].getValue(), rn3.C(al1.a), zj7VarArr[2].getValue(), usf.a, rn3.C(mg5.a), rn3.C(zm2.a), rn3.C(w11.f), i1bVar, i1bVar, rn3.C(hje.f), rn3.C(bl1.a), rn3.C(tie.a), rn3.C(p71.a), rn3.C(hka.a), zj7VarArr[14].getValue(), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        List list;
        xsf xsfVar;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = f4g.q;
        vie vieVar = null;
        dl1 dl1Var = null;
        eje ejeVar = null;
        l1b l1bVar = null;
        t71 t71Var = null;
        l1b l1bVar2 = null;
        int i = 0;
        e4g e4gVar = null;
        List list2 = null;
        String str = null;
        xsf xsfVar2 = null;
        Float f = null;
        bn2 bn2Var = null;
        t11 t11Var = null;
        boolean z = true;
        List list3 = null;
        Boolean bool = null;
        t74 t74Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    list = list3;
                    z = false;
                    dl1Var = dl1Var;
                    f = f;
                    list3 = list;
                    vieVar = vieVar;
                    break;
                case 0:
                    list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list3);
                    i |= 1;
                    dl1Var = dl1Var;
                    xsfVar2 = xsfVar2;
                    f = f;
                    list3 = list;
                    vieVar = vieVar;
                    break;
                case 1:
                    xsfVar = xsfVar2;
                    bool = (Boolean) h13VarC.y(i9eVar, 1, al1.a, bool);
                    i |= 2;
                    t74Var = t74Var;
                    xsfVar2 = xsfVar;
                    f = f;
                    vieVar = vieVar;
                    break;
                case 2:
                    xsfVar = xsfVar2;
                    t74Var = (t74) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), t74Var);
                    i |= 4;
                    xsfVar2 = xsfVar;
                    f = f;
                    vieVar = vieVar;
                    break;
                case 3:
                    vieVar = vieVar;
                    f = f;
                    xsfVar2 = (xsf) h13VarC.s(i9eVar, 3, usf.a, xsfVar2);
                    i |= 8;
                    f = f;
                    vieVar = vieVar;
                    break;
                case 4:
                    vieVar = vieVar;
                    f = (Float) h13VarC.y(i9eVar, 4, mg5.a, f);
                    i |= 16;
                    xsfVar2 = xsfVar2;
                    vieVar = vieVar;
                    break;
                case 5:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 5, zm2.a, bn2Var);
                    i |= 32;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                case 6:
                    t11Var = (t11) h13VarC.y(i9eVar, 6, w11.f, t11Var);
                    i |= 64;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                case 7:
                    l1bVar2 = (l1b) h13VarC.s(i9eVar, 7, i1b.a, l1bVar2);
                    i |= 128;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                case 8:
                    l1bVar = (l1b) h13VarC.s(i9eVar, 8, i1b.a, l1bVar);
                    i |= 256;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                case 9:
                    ejeVar = (eje) h13VarC.y(i9eVar, 9, hje.f, ejeVar);
                    i |= 512;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                case 10:
                    dl1Var = (dl1) h13VarC.y(i9eVar, 10, bl1.a, dl1Var);
                    i |= 1024;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                case 11:
                    vieVar = (vie) h13VarC.y(i9eVar, 11, tie.a, vieVar);
                    i |= 2048;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                case 12:
                    t71Var = (t71) h13VarC.y(i9eVar, 12, p71.a, t71Var);
                    i |= 4096;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    e4gVar = (e4g) h13VarC.y(i9eVar, 13, hka.a, e4gVar);
                    i |= 8192;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                case 14:
                    list2 = (List) h13VarC.s(i9eVar, 14, (id7) zj7VarArr[14].getValue(), list2);
                    i |= 16384;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                case 15:
                    str = (String) h13VarC.y(i9eVar, 15, ocg.a, str);
                    i |= 32768;
                    xsfVar2 = xsfVar2;
                    f = f;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        vie vieVar2 = vieVar;
        Float f2 = f;
        List list4 = list3;
        Boolean bool2 = bool;
        t74 t74Var2 = t74Var;
        h13VarC.a(i9eVar);
        return new f4g(i, list4, bool2, t74Var2, xsfVar2, f2, bn2Var, t11Var, l1bVar2, l1bVar, ejeVar, dl1Var, vieVar2, t71Var, e4gVar, list2, str);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        List list;
        f4g f4gVar = (f4g) obj;
        f4gVar.getClass();
        String str = f4gVar.p;
        List list2 = f4gVar.o;
        e4g e4gVar = f4gVar.n;
        t71 t71Var = f4gVar.m;
        vie vieVar = f4gVar.l;
        dl1 dl1Var = f4gVar.k;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = f4g.q;
        id7 id7Var = (id7) zj7VarArr[0].getValue();
        List list3 = f4gVar.a;
        eje ejeVar = f4gVar.j;
        l1b l1bVar = f4gVar.i;
        l1b l1bVar2 = f4gVar.h;
        t11 t11Var = f4gVar.g;
        bn2 bn2Var = f4gVar.f;
        Float f = f4gVar.e;
        xsf xsfVar = f4gVar.d;
        t74 t74Var = f4gVar.c;
        Boolean bool = f4gVar.b;
        i13VarC.o(i9eVar, 0, id7Var, list3);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 1, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || !e77.i(t74Var, new n74(wk6.CENTER, wf5.START))) {
            i13VarC.o(i9eVar, 2, (id7) zj7VarArr[2].getValue(), t74Var);
        }
        if (i13VarC.f(i9eVar) || !e77.i(xsfVar, new xsf(new jtf(), new mtf()))) {
            i13VarC.o(i9eVar, 3, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || f != null) {
            i13VarC.z(i9eVar, 4, mg5.a, f);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 5, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || t11Var != null) {
            i13VarC.z(i9eVar, 6, w11.f, t11Var);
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
        if (i13VarC.f(i9eVar) || ejeVar != null) {
            i13VarC.z(i9eVar, 9, hje.f, ejeVar);
        }
        if (i13VarC.f(i9eVar) || dl1Var != null) {
            i13VarC.z(i9eVar, 10, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar) || vieVar != null) {
            i13VarC.z(i9eVar, 11, tie.a, vieVar);
        }
        if (i13VarC.f(i9eVar) || t71Var != null) {
            i13VarC.z(i9eVar, 12, p71.a, t71Var);
        }
        if (i13VarC.f(i9eVar) || e4gVar != null) {
            i13VarC.z(i9eVar, 13, hka.a, e4gVar);
        }
        if (!i13VarC.f(i9eVar)) {
            list = list2;
            if (!e77.i(list, mp4.q)) {
            }
            if (i13VarC.f(i9eVar) || str != null) {
                i13VarC.z(i9eVar, 15, ocg.a, str);
            }
            i13VarC.a(i9eVar);
        }
        list = list2;
        i13VarC.o(i9eVar, 14, (id7) zj7VarArr[14].getValue(), list);
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 15, ocg.a, str);
        } else {
            i13VarC.z(i9eVar, 15, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
