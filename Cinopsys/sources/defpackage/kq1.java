package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kq1 implements sv5 {
    public static final kq1 a;
    private static final i9e descriptor;

    static {
        kq1 kq1Var = new kq1();
        a = kq1Var;
        zlb zlbVar = new zlb("button", kq1Var, 8);
        zlbVar.l("action", false);
        zlbVar.l("stack", false);
        zlbVar.l("transition", true);
        zlbVar.l("name", true);
        zlbVar.l("id", true);
        zlbVar.l("state_updates", true);
        zlbVar.l("visible", true);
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
        zj7[] zj7VarArr = pr1.i;
        ocg ocgVar = ocg.a;
        return new id7[]{pe.a, b4g.a, rn3.C(kab.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[5].getValue()), rn3.C(al1.a), zj7VarArr[7].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = pr1.i;
        Object obj = null;
        boolean z = true;
        List list = null;
        vq1 vq1Var = null;
        f4g f4gVar = null;
        qab qabVar = null;
        String str = null;
        String str2 = null;
        List list2 = null;
        Boolean bool = null;
        int i = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    vq1Var = (vq1) h13VarC.s(i9eVar, 0, pe.a, vq1Var);
                    i |= 1;
                    break;
                case 1:
                    f4gVar = (f4g) h13VarC.s(i9eVar, 1, b4g.a, f4gVar);
                    i |= 2;
                    break;
                case 2:
                    qabVar = (qab) h13VarC.y(i9eVar, 2, kab.a, qabVar);
                    i |= 4;
                    break;
                case 3:
                    str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                    i |= 16;
                    break;
                case 5:
                    list2 = (List) h13VarC.y(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list2);
                    i |= 32;
                    break;
                case 6:
                    bool = (Boolean) h13VarC.y(i9eVar, 6, al1.a, bool);
                    i |= 64;
                    break;
                case 7:
                    list = (List) h13VarC.s(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new pr1(i, vq1Var, f4gVar, qabVar, str, str2, list2, bool, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pr1 pr1Var = (pr1) obj;
        pr1Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = pr1.i;
        pe peVar = pe.a;
        vq1 vq1Var = pr1Var.a;
        List list = pr1Var.h;
        Boolean bool = pr1Var.g;
        List list2 = pr1Var.f;
        String str = pr1Var.e;
        String str2 = pr1Var.d;
        qab qabVar = pr1Var.c;
        i13VarC.o(i9eVar, 0, peVar, vq1Var);
        i13VarC.o(i9eVar, 1, b4g.a, pr1Var.b);
        if (i13VarC.f(i9eVar) || qabVar != null) {
            i13VarC.z(i9eVar, 2, kab.a, qabVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || list2 != null) {
            i13VarC.z(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 6, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 7, (id7) zj7VarArr[7].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
