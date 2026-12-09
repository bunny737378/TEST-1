package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yvg implements sv5 {
    public static final yvg a;
    private static final i9e descriptor;

    static {
        yvg yvgVar = new yvg();
        a = yvgVar;
        zlb zlbVar = new zlb("tab_control_toggle", yvgVar, 6);
        zlbVar.l("default_value", false);
        zlbVar.l("name", true);
        zlbVar.l("thumb_color_on", false);
        zlbVar.l("thumb_color_off", false);
        zlbVar.l("track_color_on", false);
        zlbVar.l("track_color_off", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(ocg.a);
        zm2 zm2Var = zm2.a;
        return new id7[]{al1.a, id7VarC, zm2Var, zm2Var, zm2Var, zm2Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        String str = null;
        bn2 bn2Var = null;
        bn2 bn2Var2 = null;
        bn2 bn2Var3 = null;
        bn2 bn2Var4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    z2 = h13VarC.z(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    bn2Var = (bn2) h13VarC.s(i9eVar, 2, zm2.a, bn2Var);
                    i |= 4;
                    break;
                case 3:
                    bn2Var2 = (bn2) h13VarC.s(i9eVar, 3, zm2.a, bn2Var2);
                    i |= 8;
                    break;
                case 4:
                    bn2Var3 = (bn2) h13VarC.s(i9eVar, 4, zm2.a, bn2Var3);
                    i |= 16;
                    break;
                case 5:
                    bn2Var4 = (bn2) h13VarC.s(i9eVar, 5, zm2.a, bn2Var4);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new awg(i, z2, str, bn2Var, bn2Var2, bn2Var3, bn2Var4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        awg awgVar = (awg) obj;
        awgVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        boolean z = awgVar.a;
        String str = awgVar.b;
        i13VarC.n(i9eVar, 0, z);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        zm2 zm2Var = zm2.a;
        i13VarC.o(i9eVar, 2, zm2Var, awgVar.c);
        i13VarC.o(i9eVar, 3, zm2Var, awgVar.d);
        i13VarC.o(i9eVar, 4, zm2Var, awgVar.e);
        i13VarC.o(i9eVar, 5, zm2Var, awgVar.f);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
