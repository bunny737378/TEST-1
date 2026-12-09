package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jzg implements sv5 {
    public static final jzg a;
    private static final i9e descriptor;

    static {
        jzg jzgVar = new jzg();
        a = jzgVar;
        zlb zlbVar = new zlb("text", jzgVar, 14);
        zlbVar.l("text_lid", false);
        zlbVar.l("color", false);
        zlbVar.l("visible", true);
        zlbVar.l("background_color", true);
        zlbVar.l("font_name", true);
        zlbVar.l("font_weight", true);
        zlbVar.l("font_weight_int", true);
        zlbVar.l("font_size", true);
        zlbVar.l("horizontal_alignment", true);
        zlbVar.l("size", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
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
        zj7[] zj7VarArr = lzg.o;
        zm2 zm2Var = zm2.a;
        i1b i1bVar = i1b.a;
        return new id7[]{be8.a, zm2Var, rn3.C(al1.a), rn3.C(zm2Var), rn3.C(cn5.a), so5.e, rn3.C(y47.a), co5.a, xk6.e, usf.a, i1bVar, i1bVar, zj7VarArr[12].getValue(), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = lzg.o;
        List list = null;
        l1b l1bVar = null;
        l1b l1bVar2 = null;
        xsf xsfVar = null;
        String str = null;
        wk6 wk6Var = null;
        int i = 0;
        String str2 = null;
        bn2 bn2Var = null;
        Boolean bool = null;
        bn2 bn2Var2 = null;
        String str3 = null;
        oo5 oo5Var = null;
        Integer num = null;
        int iIntValue = 0;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    l1bVar = l1bVar;
                    z = false;
                    l1bVar = l1bVar;
                    list = list;
                    break;
                case 0:
                    String str4 = str2;
                    de8 de8Var = (de8) h13VarC.s(i9eVar, 0, be8.a, str4 != null ? new de8(str4) : null);
                    str2 = de8Var != null ? de8Var.a : null;
                    i |= 1;
                    l1bVar = l1bVar;
                    list = list;
                    break;
                case 1:
                    bn2Var = (bn2) h13VarC.s(i9eVar, 1, zm2.a, bn2Var);
                    i |= 2;
                    str2 = str2;
                    list = list;
                    break;
                case 2:
                    bool = (Boolean) h13VarC.y(i9eVar, 2, al1.a, bool);
                    i |= 4;
                    str2 = str2;
                    list = list;
                    break;
                case 3:
                    bn2Var2 = (bn2) h13VarC.y(i9eVar, 3, zm2.a, bn2Var2);
                    i |= 8;
                    str2 = str2;
                    list = list;
                    break;
                case 4:
                    en5 en5Var = (en5) h13VarC.y(i9eVar, 4, cn5.a, str3 != null ? new en5(str3) : null);
                    str3 = en5Var != null ? en5Var.a : null;
                    i |= 16;
                    str2 = str2;
                    bn2Var = bn2Var;
                    list = list;
                    break;
                case 5:
                    oo5Var = (oo5) h13VarC.s(i9eVar, 5, so5.e, oo5Var);
                    i |= 32;
                    str2 = str2;
                    list = list;
                    break;
                case 6:
                    num = (Integer) h13VarC.y(i9eVar, 6, y47.a, num);
                    i |= 64;
                    str2 = str2;
                    list = list;
                    break;
                case 7:
                    iIntValue = ((Number) h13VarC.s(i9eVar, 7, co5.a, Integer.valueOf(iIntValue))).intValue();
                    i |= 128;
                    str2 = str2;
                    bn2Var = bn2Var;
                    list = list;
                    break;
                case 8:
                    wk6Var = (wk6) h13VarC.s(i9eVar, 8, xk6.e, wk6Var);
                    i |= 256;
                    str2 = str2;
                    bn2Var = bn2Var;
                    break;
                case 9:
                    xsfVar = (xsf) h13VarC.s(i9eVar, 9, usf.a, xsfVar);
                    i |= 512;
                    str2 = str2;
                    bn2Var = bn2Var;
                    break;
                case 10:
                    l1bVar2 = (l1b) h13VarC.s(i9eVar, 10, i1b.a, l1bVar2);
                    i |= 1024;
                    str2 = str2;
                    bn2Var = bn2Var;
                    break;
                case 11:
                    l1bVar = (l1b) h13VarC.s(i9eVar, 11, i1b.a, l1bVar);
                    i |= 2048;
                    str2 = str2;
                    bn2Var = bn2Var;
                    break;
                case 12:
                    list = (List) h13VarC.s(i9eVar, 12, (id7) zj7VarArr[12].getValue(), list);
                    i |= 4096;
                    str2 = str2;
                    bn2Var = bn2Var;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str = (String) h13VarC.y(i9eVar, 13, ocg.a, str);
                    i |= 8192;
                    str2 = str2;
                    bn2Var = bn2Var;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        l1b l1bVar3 = l1bVar;
        h13VarC.a(i9eVar);
        return new lzg(i, str2, bn2Var, bool, bn2Var2, str3, oo5Var, num, iIntValue, wk6Var, xsfVar, l1bVar2, l1bVar3, list, str);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:61:0x0134  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        List list;
        lzg lzgVar = (lzg) obj;
        lzgVar.getClass();
        String str = lzgVar.n;
        List list2 = lzgVar.m;
        l1b l1bVar = lzgVar.l;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = lzg.o;
        be8 be8Var = be8.a;
        String str2 = lzgVar.a;
        l1b l1bVar2 = lzgVar.k;
        xsf xsfVar = lzgVar.j;
        wk6 wk6Var = lzgVar.i;
        int i = lzgVar.h;
        Integer num = lzgVar.g;
        oo5 oo5Var = lzgVar.f;
        String str3 = lzgVar.e;
        bn2 bn2Var = lzgVar.d;
        Boolean bool = lzgVar.c;
        i13VarC.o(i9eVar, 0, be8Var, new de8(str2));
        zm2 zm2Var = zm2.a;
        i13VarC.o(i9eVar, 1, zm2Var, lzgVar.b);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 2, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 3, zm2Var, bn2Var);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 4, cn5.a, str3 != null ? new en5(str3) : null);
        }
        if (i13VarC.f(i9eVar) || oo5Var != oo5.REGULAR) {
            i13VarC.o(i9eVar, 5, so5.e, oo5Var);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 6, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || i != 15) {
            i13VarC.o(i9eVar, 7, co5.a, Integer.valueOf(i));
        }
        if (i13VarC.f(i9eVar) || wk6Var != wk6.CENTER) {
            i13VarC.o(i9eVar, 8, xk6.e, wk6Var);
        }
        if (i13VarC.f(i9eVar) || !e77.i(xsfVar, new xsf(new jtf(), new mtf()))) {
            i13VarC.o(i9eVar, 9, usf.a, xsfVar);
        }
        boolean zF = i13VarC.f(i9eVar);
        l1b l1bVar3 = l1b.e;
        if (zF) {
            i13VarC.o(i9eVar, 10, i1b.a, l1bVar2);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar2, l1bVar3)) {
                i13VarC.o(i9eVar, 10, i1b.a, l1bVar2);
            }
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.o(i9eVar, 11, i1b.a, l1bVar);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar, l1bVar3)) {
                i13VarC.o(i9eVar, 11, i1b.a, l1bVar);
            }
        }
        if (!i13VarC.f(i9eVar)) {
            list = list2;
            if (!e77.i(list, mp4.q)) {
            }
            if (i13VarC.f(i9eVar) || str != null) {
                i13VarC.z(i9eVar, 13, ocg.a, str);
            }
            i13VarC.a(i9eVar);
        }
        list = list2;
        i13VarC.o(i9eVar, 12, (id7) zj7VarArr[12].getValue(), list);
        if (i13VarC.f(i9eVar)) {
            i13VarC.z(i9eVar, 13, ocg.a, str);
        } else {
            i13VarC.z(i9eVar, 13, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
