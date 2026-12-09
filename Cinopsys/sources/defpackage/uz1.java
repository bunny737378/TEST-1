package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uz1 implements sv5 {
    public static final uz1 a;
    private static final i9e descriptor;

    static {
        uz1 uz1Var = new uz1();
        a = uz1Var;
        zlb zlbVar = new zlb("carousel", uz1Var, 20);
        zlbVar.l("pages", false);
        zlbVar.l("visible", true);
        zlbVar.l("initial_page_index", true);
        zlbVar.l("page_alignment", false);
        zlbVar.l("size", true);
        zlbVar.l("page_peek", true);
        zlbVar.l("page_spacing", true);
        zlbVar.l("background_color", true);
        zlbVar.l("background", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("shape", true);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        zlbVar.l("page_control", true);
        zlbVar.l("loop", true);
        zlbVar.l("auto_advance", true);
        zlbVar.l("overrides", true);
        zlbVar.l("name", true);
        zlbVar.l("state_updates", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = j02.u;
        al1 al1Var = al1.a;
        y47 y47Var = y47.a;
        i1b i1bVar = i1b.a;
        return new id7[]{zj7VarArr[0].getValue(), rn3.C(al1Var), rn3.C(y47Var), fyi.e, usf.a, rn3.C(y47Var), rn3.C(mg5.a), rn3.C(zm2.a), rn3.C(w11.f), i1bVar, i1bVar, rn3.C(hje.f), rn3.C(bl1.a), rn3.C(tie.a), rn3.C(b02.a), rn3.C(al1Var), rn3.C(vz1.a), zj7VarArr[17].getValue(), rn3.C(ocg.a), rn3.C((id7) zj7VarArr[19].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        bn2 bn2Var;
        int i;
        List list;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = j02.u;
        eje ejeVar = null;
        l1b l1bVar = null;
        l1b l1bVar2 = null;
        t11 t11Var = null;
        dl1 dl1Var = null;
        bn2 bn2Var2 = null;
        int i2 = 0;
        vie vieVar = null;
        i02 i02Var = null;
        Boolean bool = null;
        zz1 zz1Var = null;
        List list2 = null;
        String str = null;
        List list3 = null;
        boolean z = true;
        List list4 = null;
        Boolean bool2 = null;
        Integer num = null;
        eyi eyiVar = null;
        xsf xsfVar = null;
        Integer num2 = null;
        Float f = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    list = list4;
                    z = false;
                    l1bVar = l1bVar;
                    bn2Var2 = bn2Var2;
                    list4 = list;
                    ejeVar = ejeVar;
                    break;
                case 0:
                    list = (List) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list4);
                    i2 |= 1;
                    l1bVar = l1bVar;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    list4 = list;
                    ejeVar = ejeVar;
                    break;
                case 1:
                    bn2Var = bn2Var2;
                    bool2 = (Boolean) h13VarC.y(i9eVar, 1, al1.a, bool2);
                    i2 |= 2;
                    num = num;
                    bn2Var2 = bn2Var;
                    ejeVar = ejeVar;
                    t11Var = t11Var;
                    break;
                case 2:
                    bn2Var = bn2Var2;
                    num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                    i2 |= 4;
                    bn2Var2 = bn2Var;
                    ejeVar = ejeVar;
                    t11Var = t11Var;
                    break;
                case 3:
                    bn2Var = bn2Var2;
                    eyiVar = (eyi) h13VarC.s(i9eVar, 3, fyi.e, eyiVar);
                    i2 |= 8;
                    bn2Var2 = bn2Var;
                    ejeVar = ejeVar;
                    t11Var = t11Var;
                    break;
                case 4:
                    bn2Var = bn2Var2;
                    xsfVar = (xsf) h13VarC.s(i9eVar, 4, usf.a, xsfVar);
                    i2 |= 16;
                    bn2Var2 = bn2Var;
                    ejeVar = ejeVar;
                    t11Var = t11Var;
                    break;
                case 5:
                    bn2Var = bn2Var2;
                    num2 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num2);
                    i2 |= 32;
                    bn2Var2 = bn2Var;
                    ejeVar = ejeVar;
                    t11Var = t11Var;
                    break;
                case 6:
                    bn2Var = bn2Var2;
                    f = (Float) h13VarC.y(i9eVar, 6, mg5.a, f);
                    i2 |= 64;
                    bn2Var2 = bn2Var;
                    ejeVar = ejeVar;
                    t11Var = t11Var;
                    break;
                case 7:
                    ejeVar = ejeVar;
                    t11Var = t11Var;
                    bn2Var2 = (bn2) h13VarC.y(i9eVar, 7, zm2.a, bn2Var2);
                    i2 |= 128;
                    ejeVar = ejeVar;
                    t11Var = t11Var;
                    break;
                case 8:
                    ejeVar = ejeVar;
                    t11Var = (t11) h13VarC.y(i9eVar, 8, w11.f, t11Var);
                    i2 |= 256;
                    bn2Var2 = bn2Var2;
                    ejeVar = ejeVar;
                    break;
                case 9:
                    t11Var = t11Var;
                    bn2Var2 = bn2Var2;
                    l1bVar2 = (l1b) h13VarC.s(i9eVar, 9, i1b.a, l1bVar2);
                    i2 |= 512;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                case 10:
                    t11Var = t11Var;
                    bn2Var2 = bn2Var2;
                    l1bVar = (l1b) h13VarC.s(i9eVar, 10, i1b.a, l1bVar);
                    i2 |= 1024;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                case 11:
                    t11Var = t11Var;
                    bn2Var2 = bn2Var2;
                    ejeVar = (eje) h13VarC.y(i9eVar, 11, hje.f, ejeVar);
                    i2 |= 2048;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                case 12:
                    t11Var = t11Var;
                    bn2Var2 = bn2Var2;
                    dl1Var = (dl1) h13VarC.y(i9eVar, 12, bl1.a, dl1Var);
                    i2 |= 4096;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    t11Var = t11Var;
                    bn2Var2 = bn2Var2;
                    vieVar = (vie) h13VarC.y(i9eVar, 13, tie.a, vieVar);
                    i2 |= 8192;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                case 14:
                    t11Var = t11Var;
                    bn2Var2 = bn2Var2;
                    i02Var = (i02) h13VarC.y(i9eVar, 14, b02.a, i02Var);
                    i2 |= 16384;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                case 15:
                    bool = (Boolean) h13VarC.y(i9eVar, 15, al1.a, bool);
                    i = 32768;
                    i2 |= i;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                case 16:
                    zz1Var = (zz1) h13VarC.y(i9eVar, 16, vz1.a, zz1Var);
                    i = 65536;
                    i2 |= i;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                case 17:
                    list2 = (List) h13VarC.s(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list2);
                    i = 131072;
                    i2 |= i;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                case 18:
                    str = (String) h13VarC.y(i9eVar, 18, ocg.a, str);
                    i = 262144;
                    i2 |= i;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                case 19:
                    list3 = (List) h13VarC.y(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list3);
                    i = 524288;
                    i2 |= i;
                    bn2Var2 = bn2Var2;
                    t11Var = t11Var;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        eje ejeVar2 = ejeVar;
        bn2 bn2Var3 = bn2Var2;
        List list5 = list4;
        Boolean bool3 = bool2;
        Integer num3 = num;
        h13VarC.a(i9eVar);
        List list6 = list3;
        return new j02(i2, list5, bool3, num3, eyiVar, xsfVar, num2, f, bn2Var3, t11Var, l1bVar2, l1bVar, ejeVar2, dl1Var, vieVar, i02Var, bool, zz1Var, list2, str, list6);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:74:0x0192  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a3  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        List list;
        j02 j02Var = (j02) obj;
        j02Var.getClass();
        List list2 = j02Var.t;
        String str = j02Var.s;
        List list3 = j02Var.r;
        zz1 zz1Var = j02Var.q;
        Boolean bool = j02Var.p;
        i02 i02Var = j02Var.o;
        vie vieVar = j02Var.n;
        dl1 dl1Var = j02Var.m;
        eje ejeVar = j02Var.l;
        l1b l1bVar = j02Var.k;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = j02.u;
        id7 id7Var = (id7) zj7VarArr[0].getValue();
        List list4 = j02Var.a;
        l1b l1bVar2 = j02Var.j;
        t11 t11Var = j02Var.i;
        bn2 bn2Var = j02Var.h;
        Float f = j02Var.g;
        Integer num = j02Var.f;
        xsf xsfVar = j02Var.e;
        Integer num2 = j02Var.c;
        Boolean bool2 = j02Var.b;
        i13VarC.o(i9eVar, 0, id7Var, list4);
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 1, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
        }
        i13VarC.o(i9eVar, 3, fyi.e, j02Var.d);
        if (i13VarC.f(i9eVar) || !e77.i(xsfVar, new xsf(new mtf(), new mtf()))) {
            i13VarC.o(i9eVar, 4, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || f != null) {
            i13VarC.z(i9eVar, 6, mg5.a, f);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 7, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || t11Var != null) {
            i13VarC.z(i9eVar, 8, w11.f, t11Var);
        }
        boolean zF = i13VarC.f(i9eVar);
        l1b l1bVar3 = l1b.e;
        if (zF) {
            i13VarC.o(i9eVar, 9, i1b.a, l1bVar2);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar2, l1bVar3)) {
                i13VarC.o(i9eVar, 9, i1b.a, l1bVar2);
            }
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.o(i9eVar, 10, i1b.a, l1bVar);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar, l1bVar3)) {
                i13VarC.o(i9eVar, 10, i1b.a, l1bVar);
            }
        }
        if (i13VarC.f(i9eVar) || ejeVar != null) {
            i13VarC.z(i9eVar, 11, hje.f, ejeVar);
        }
        if (i13VarC.f(i9eVar) || dl1Var != null) {
            i13VarC.z(i9eVar, 12, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar) || vieVar != null) {
            i13VarC.z(i9eVar, 13, tie.a, vieVar);
        }
        if (i13VarC.f(i9eVar) || i02Var != null) {
            i13VarC.z(i9eVar, 14, b02.a, i02Var);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 15, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || zz1Var != null) {
            i13VarC.z(i9eVar, 16, vz1.a, zz1Var);
        }
        if (!i13VarC.f(i9eVar)) {
            list = list3;
            if (!e77.i(list, mp4.q)) {
            }
            if (i13VarC.f(i9eVar) || str != null) {
                i13VarC.z(i9eVar, 18, ocg.a, str);
            }
            if (i13VarC.f(i9eVar) || list2 != null) {
                i13VarC.z(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list2);
            }
            i13VarC.a(i9eVar);
        }
        list = list3;
        i13VarC.o(i9eVar, 17, (id7) zj7VarArr[17].getValue(), list);
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 18, ocg.a, str);
        } else {
            i13VarC.z(i9eVar, 18, ocg.a, str);
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list2);
        } else {
            i13VarC.z(i9eVar, 19, (id7) zj7VarArr[19].getValue(), list2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
