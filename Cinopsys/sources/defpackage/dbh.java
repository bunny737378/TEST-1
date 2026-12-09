package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dbh implements sv5 {
    public static final dbh a;
    private static final i9e descriptor;

    static {
        dbh dbhVar = new dbh();
        a = dbhVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.TimelineComponent.Item", dbhVar, 6);
        zlbVar.l("title", false);
        zlbVar.l("visible", true);
        zlbVar.l("description", true);
        zlbVar.l("icon", false);
        zlbVar.l("connector", true);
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
        zj7[] zj7VarArr = fbh.g;
        jzg jzgVar = jzg.a;
        return new id7[]{jzgVar, rn3.C(al1.a), rn3.C(jzgVar), bs6.a, rn3.C(yah.a), zj7VarArr[5].getValue()};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = fbh.g;
        boolean z = true;
        int i = 0;
        lzg lzgVar = null;
        Boolean bool = null;
        lzg lzgVar2 = null;
        js6 js6Var = null;
        abh abhVar = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    lzgVar = (lzg) h13VarC.s(i9eVar, 0, jzg.a, lzgVar);
                    i |= 1;
                    break;
                case 1:
                    bool = (Boolean) h13VarC.y(i9eVar, 1, al1.a, bool);
                    i |= 2;
                    break;
                case 2:
                    lzgVar2 = (lzg) h13VarC.y(i9eVar, 2, jzg.a, lzgVar2);
                    i |= 4;
                    break;
                case 3:
                    js6Var = (js6) h13VarC.s(i9eVar, 3, bs6.a, js6Var);
                    i |= 8;
                    break;
                case 4:
                    abhVar = (abh) h13VarC.y(i9eVar, 4, yah.a, abhVar);
                    i |= 16;
                    break;
                case 5:
                    list = (List) h13VarC.s(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new fbh(i, lzgVar, bool, lzgVar2, js6Var, abhVar, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fbh fbhVar = (fbh) obj;
        fbhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = fbh.g;
        jzg jzgVar = jzg.a;
        lzg lzgVar = fbhVar.a;
        List list = fbhVar.f;
        abh abhVar = fbhVar.e;
        lzg lzgVar2 = fbhVar.c;
        Boolean bool = fbhVar.b;
        i13VarC.o(i9eVar, 0, jzgVar, lzgVar);
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 1, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || lzgVar2 != null) {
            i13VarC.z(i9eVar, 2, jzgVar, lzgVar2);
        }
        i13VarC.o(i9eVar, 3, bs6.a, fbhVar.d);
        if (i13VarC.f(i9eVar) || abhVar != null) {
            i13VarC.z(i9eVar, 4, yah.a, abhVar);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 5, (id7) zj7VarArr[5].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
