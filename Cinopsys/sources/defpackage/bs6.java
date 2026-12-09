package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bs6 implements sv5 {
    public static final bs6 a;
    private static final i9e descriptor;

    static {
        bs6 bs6Var = new bs6();
        a = bs6Var;
        zlb zlbVar = new zlb("icon", bs6Var, 10);
        zlbVar.l("base_url", false);
        zlbVar.l("icon_name", false);
        zlbVar.l("formats", false);
        zlbVar.l("visible", true);
        zlbVar.l("size", true);
        zlbVar.l("color", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("icon_background", true);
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
        zj7[] zj7VarArr = js6.k;
        ocg ocgVar = ocg.a;
        i1b i1bVar = i1b.a;
        return new id7[]{ocgVar, ocgVar, ds6.a, rn3.C(al1.a), usf.a, rn3.C(zm2.a), i1bVar, i1bVar, rn3.C(gs6.a), zj7VarArr[9].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = js6.k;
        List list = null;
        is6 is6Var = null;
        boolean z = true;
        l1b l1bVar = null;
        int i = 0;
        String strO = null;
        String strO2 = null;
        fs6 fs6Var = null;
        Boolean bool = null;
        xsf xsfVar = null;
        bn2 bn2Var = null;
        l1b l1bVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    fs6Var = (fs6) h13VarC.s(i9eVar, 2, ds6.a, fs6Var);
                    i |= 4;
                    break;
                case 3:
                    bool = (Boolean) h13VarC.y(i9eVar, 3, al1.a, bool);
                    i |= 8;
                    break;
                case 4:
                    xsfVar = (xsf) h13VarC.s(i9eVar, 4, usf.a, xsfVar);
                    i |= 16;
                    break;
                case 5:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 5, zm2.a, bn2Var);
                    i |= 32;
                    break;
                case 6:
                    l1bVar2 = (l1b) h13VarC.s(i9eVar, 6, i1b.a, l1bVar2);
                    i |= 64;
                    break;
                case 7:
                    l1bVar = (l1b) h13VarC.s(i9eVar, 7, i1b.a, l1bVar);
                    i |= 128;
                    break;
                case 8:
                    is6Var = (is6) h13VarC.y(i9eVar, 8, gs6.a, is6Var);
                    i |= 256;
                    break;
                case 9:
                    list = (List) h13VarC.s(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            zj7VarArr = zj7VarArr;
        }
        h13VarC.a(i9eVar);
        return new js6(i, strO, strO2, fs6Var, bool, xsfVar, bn2Var, l1bVar2, l1bVar, is6Var, list);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        js6 js6Var = (js6) obj;
        js6Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = js6.k;
        String str = js6Var.a;
        List list = js6Var.j;
        is6 is6Var = js6Var.i;
        l1b l1bVar = js6Var.h;
        l1b l1bVar2 = js6Var.g;
        bn2 bn2Var = js6Var.f;
        xsf xsfVar = js6Var.e;
        Boolean bool = js6Var.d;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, js6Var.b);
        i13VarC.o(i9eVar, 2, ds6.a, js6Var.c);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 3, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || !e77.i(xsfVar, new xsf(new jtf(), new mtf()))) {
            i13VarC.o(i9eVar, 4, usf.a, xsfVar);
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 5, zm2.a, bn2Var);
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
        if (i13VarC.f(i9eVar) || is6Var != null) {
            i13VarC.z(i9eVar, 8, gs6.a, is6Var);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
