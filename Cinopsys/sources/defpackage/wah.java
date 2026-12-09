package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wah implements sv5 {
    public static final wah a;
    private static final i9e descriptor;

    static {
        wah wahVar = new wah();
        a = wahVar;
        zlb zlbVar = new zlb("timeline", wahVar, 10);
        zlbVar.l("item_spacing", false);
        zlbVar.l("text_spacing", false);
        zlbVar.l("column_gutter", false);
        zlbVar.l("icon_alignment", false);
        zlbVar.l("visible", true);
        zlbVar.l("size", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("items", true);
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
        zj7[] zj7VarArr = gbh.k;
        y47 y47Var = y47.a;
        i1b i1bVar = i1b.a;
        return new id7[]{y47Var, y47Var, y47Var, ibh.e, rn3.C(al1.a), usf.a, i1bVar, i1bVar, zj7VarArr[8].getValue(), zj7VarArr[9].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        zj7[] zj7VarArr;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr2 = gbh.k;
        List list = null;
        List list2 = null;
        boolean z = true;
        l1b l1bVar = null;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        cbh cbhVar = null;
        Boolean bool = null;
        xsf xsfVar = null;
        l1b l1bVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    zj7VarArr = zj7VarArr2;
                    z = false;
                    break;
                case 0:
                    zj7VarArr = zj7VarArr2;
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    zj7VarArr = zj7VarArr2;
                    iT2 = h13VarC.t(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    zj7VarArr = zj7VarArr2;
                    iT3 = h13VarC.t(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    zj7VarArr = zj7VarArr2;
                    cbhVar = (cbh) h13VarC.s(i9eVar, 3, ibh.e, cbhVar);
                    i |= 8;
                    break;
                case 4:
                    zj7VarArr = zj7VarArr2;
                    bool = (Boolean) h13VarC.y(i9eVar, 4, al1.a, bool);
                    i |= 16;
                    break;
                case 5:
                    zj7VarArr = zj7VarArr2;
                    xsfVar = (xsf) h13VarC.s(i9eVar, 5, usf.a, xsfVar);
                    i |= 32;
                    break;
                case 6:
                    zj7VarArr = zj7VarArr2;
                    l1bVar2 = (l1b) h13VarC.s(i9eVar, 6, i1b.a, l1bVar2);
                    i |= 64;
                    break;
                case 7:
                    zj7VarArr = zj7VarArr2;
                    l1bVar = (l1b) h13VarC.s(i9eVar, 7, i1b.a, l1bVar);
                    i |= 128;
                    break;
                case 8:
                    zj7VarArr = zj7VarArr2;
                    list2 = (List) h13VarC.s(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list2);
                    i |= 256;
                    break;
                case 9:
                    zj7VarArr = zj7VarArr2;
                    list = (List) h13VarC.s(i9eVar, 9, (id7) zj7VarArr2[9].getValue(), list);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            zj7VarArr2 = zj7VarArr;
        }
        h13VarC.a(i9eVar);
        return new gbh(i, iT, iT2, iT3, cbhVar, bool, xsfVar, l1bVar2, l1bVar, list2, list);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    /* JADX WARN: Code duplicated, block: B:20:0x008c  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gbh gbhVar = (gbh) obj;
        gbhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = gbh.k;
        int i = gbhVar.a;
        List list = gbhVar.j;
        List list2 = gbhVar.i;
        l1b l1bVar = gbhVar.h;
        l1b l1bVar2 = gbhVar.g;
        xsf xsfVar = gbhVar.f;
        Boolean bool = gbhVar.e;
        i13VarC.v(0, i, i9eVar);
        i13VarC.v(1, gbhVar.b, i9eVar);
        i13VarC.v(2, gbhVar.c, i9eVar);
        i13VarC.o(i9eVar, 3, ibh.e, gbhVar.d);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 4, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || !e77.i(xsfVar, new xsf(new jtf(), new mtf()))) {
            i13VarC.o(i9eVar, 5, usf.a, xsfVar);
        }
        boolean zF = i13VarC.f(i9eVar);
        l1b l1bVar3 = l1b.e;
        if (zF) {
            i13VarC.o(i9eVar, 6, i1b.a, l1bVar2);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar2, l1bVar3)) {
                i13VarC.o(i9eVar, 6, i1b.a, l1bVar2);
            }
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.o(i9eVar, 7, i1b.a, l1bVar);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar, l1bVar3)) {
                i13VarC.o(i9eVar, 7, i1b.a, l1bVar);
            }
        }
        boolean zF2 = i13VarC.f(i9eVar);
        mp4 mp4Var = mp4.q;
        if (zF2 || !e77.i(list2, mp4Var)) {
            i13VarC.o(i9eVar, 8, (id7) zj7VarArr[8].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4Var)) {
            i13VarC.o(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
