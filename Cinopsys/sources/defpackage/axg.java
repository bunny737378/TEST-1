package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class axg implements sv5 {
    public static final axg a;
    private static final i9e descriptor;

    static {
        axg axgVar = new axg();
        a = axgVar;
        zlb zlbVar = new zlb("tabs", axgVar, 15);
        zlbVar.l("name", true);
        zlbVar.l("visible", true);
        zlbVar.l("size", true);
        zlbVar.l("padding", true);
        zlbVar.l("margin", true);
        zlbVar.l("background_color", true);
        zlbVar.l("background", true);
        zlbVar.l("shape", true);
        zlbVar.l("border", true);
        zlbVar.l("shadow", true);
        zlbVar.l("control", false);
        zlbVar.l("tabs", false);
        zlbVar.l("default_tab_id", true);
        zlbVar.l("overrides", true);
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
        zj7[] zj7VarArr = nxg.p;
        ocg ocgVar = ocg.a;
        i1b i1bVar = i1b.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(al1.a), usf.a, i1bVar, i1bVar, rn3.C(zm2.a), rn3.C(w11.f), rn3.C(hje.f), rn3.C(bl1.a), rn3.C(tie.a), zj7VarArr[10].getValue(), zj7VarArr[11].getValue(), rn3.C(ocgVar), zj7VarArr[13].getValue(), rn3.C((id7) zj7VarArr[14].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = nxg.p;
        List list = null;
        mxg mxgVar = null;
        vie vieVar = null;
        dl1 dl1Var = null;
        String str2 = null;
        eje ejeVar = null;
        int i = 0;
        List list2 = null;
        List list3 = null;
        xsf xsfVar = null;
        l1b l1bVar = null;
        l1b l1bVar2 = null;
        bn2 bn2Var = null;
        t11 t11Var = null;
        boolean z = true;
        String str3 = null;
        Boolean bool = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str3;
                    z = false;
                    mxgVar = mxgVar;
                    l1bVar = l1bVar;
                    str3 = str;
                    list = list;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str3);
                    i |= 1;
                    mxgVar = mxgVar;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    str3 = str;
                    list = list;
                    break;
                case 1:
                    l1bVar = l1bVar;
                    bool = (Boolean) h13VarC.y(i9eVar, 1, al1.a, bool);
                    i |= 2;
                    xsfVar = xsfVar;
                    list = list;
                    l1bVar = l1bVar;
                    break;
                case 2:
                    l1bVar = l1bVar;
                    xsfVar = (xsf) h13VarC.s(i9eVar, 2, usf.a, xsfVar);
                    i |= 4;
                    list = list;
                    l1bVar = l1bVar;
                    break;
                case 3:
                    list = list;
                    l1bVar = (l1b) h13VarC.s(i9eVar, 3, i1b.a, l1bVar);
                    i |= 8;
                    xsfVar = xsfVar;
                    list = list;
                    break;
                case 4:
                    l1bVar2 = (l1b) h13VarC.s(i9eVar, 4, i1b.a, l1bVar2);
                    i |= 16;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                case 5:
                    bn2Var = (bn2) h13VarC.y(i9eVar, 5, zm2.a, bn2Var);
                    i |= 32;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                case 6:
                    t11Var = (t11) h13VarC.y(i9eVar, 6, w11.f, t11Var);
                    i |= 64;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                case 7:
                    ejeVar = (eje) h13VarC.y(i9eVar, 7, hje.f, ejeVar);
                    i |= 128;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                case 8:
                    dl1Var = (dl1) h13VarC.y(i9eVar, 8, bl1.a, dl1Var);
                    i |= 256;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                case 9:
                    vieVar = (vie) h13VarC.y(i9eVar, 9, tie.a, vieVar);
                    i |= 512;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                case 10:
                    mxgVar = (mxg) h13VarC.s(i9eVar, 10, (id7) zj7VarArr[10].getValue(), mxgVar);
                    i |= 1024;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                case 11:
                    list = (List) h13VarC.s(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
                    i |= 2048;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                case 12:
                    str2 = (String) h13VarC.y(i9eVar, 12, ocg.a, str2);
                    i |= 4096;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    list2 = (List) h13VarC.s(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list2);
                    i |= 8192;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                case 14:
                    list3 = (List) h13VarC.y(i9eVar, 14, (id7) zj7VarArr[14].getValue(), list3);
                    i |= 16384;
                    xsfVar = xsfVar;
                    l1bVar = l1bVar;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        List list4 = list;
        l1b l1bVar3 = l1bVar;
        String str4 = str3;
        Boolean bool2 = bool;
        h13VarC.a(i9eVar);
        return new nxg(i, str4, bool2, xsfVar, l1bVar3, l1bVar2, bn2Var, t11Var, ejeVar, dl1Var, vieVar, mxgVar, list4, str2, list2, list3);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nxg nxgVar = (nxg) obj;
        nxgVar.getClass();
        vie vieVar = nxgVar.j;
        dl1 dl1Var = nxgVar.i;
        eje ejeVar = nxgVar.h;
        t11 t11Var = nxgVar.g;
        bn2 bn2Var = nxgVar.f;
        l1b l1bVar = nxgVar.e;
        l1b l1bVar2 = nxgVar.d;
        xsf xsfVar = nxgVar.c;
        Boolean bool = nxgVar.b;
        String str = nxgVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = nxg.p;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 1, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || !e77.i(xsfVar, new xsf(new jtf(), new mtf()))) {
            i13VarC.o(i9eVar, 2, usf.a, xsfVar);
        }
        boolean zF = i13VarC.f(i9eVar);
        l1b l1bVar3 = l1b.e;
        if (zF) {
            i13VarC.o(i9eVar, 3, i1b.a, l1bVar2);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar2, l1bVar3)) {
                i13VarC.o(i9eVar, 3, i1b.a, l1bVar2);
            }
        }
        if (i13VarC.f(i9eVar)) {
            i13VarC.o(i9eVar, 4, i1b.a, l1bVar);
        } else {
            l1b.Companion.getClass();
            if (!e77.i(l1bVar, l1bVar3)) {
                i13VarC.o(i9eVar, 4, i1b.a, l1bVar);
            }
        }
        if (i13VarC.f(i9eVar) || bn2Var != null) {
            i13VarC.z(i9eVar, 5, zm2.a, bn2Var);
        }
        if (i13VarC.f(i9eVar) || t11Var != null) {
            i13VarC.z(i9eVar, 6, w11.f, t11Var);
        }
        if (i13VarC.f(i9eVar) || ejeVar != null) {
            i13VarC.z(i9eVar, 7, hje.f, ejeVar);
        }
        if (i13VarC.f(i9eVar) || dl1Var != null) {
            i13VarC.z(i9eVar, 8, bl1.a, dl1Var);
        }
        if (i13VarC.f(i9eVar) || vieVar != null) {
            i13VarC.z(i9eVar, 9, tie.a, vieVar);
        }
        id7 id7Var = (id7) zj7VarArr[10].getValue();
        mxg mxgVar = nxgVar.k;
        List list = nxgVar.o;
        List list2 = nxgVar.n;
        String str2 = nxgVar.m;
        i13VarC.o(i9eVar, 10, id7Var, mxgVar);
        i13VarC.o(i9eVar, 11, (id7) zj7VarArr[11].getValue(), nxgVar.l);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list2, mp4.q)) {
            i13VarC.o(i9eVar, 13, (id7) zj7VarArr[13].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 14, (id7) zj7VarArr[14].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
