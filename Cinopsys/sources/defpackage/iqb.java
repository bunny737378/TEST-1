package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class iqb implements id7 {
    public static final iqb a = new iqb();
    public static final id7 b = rn3.C(ocg.a);
    public static final id7 c = rn3.C(eyg.a);
    public static final k9e d = zsk.h("PresentedOfferingContext", new i9e[0], new wva((byte) 22));

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        k9e k9eVar = d;
        h13 h13VarC = jv3Var.c(k9eVar);
        String strO = "";
        String str = null;
        gqb gqbVar = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        while (true) {
            int iK = h13VarC.k(k9eVar);
            id7 id7Var = b;
            switch (iK) {
                case -1:
                    strO.getClass();
                    hqb hqbVar = new hqb(strO, str, gqbVar, str2, str3, str4, str5, str6);
                    h13VarC.a(k9eVar);
                    return hqbVar;
                case 0:
                    strO = h13VarC.o(k9eVar, 0);
                    break;
                case 1:
                    str = (String) h13VarC.s(k9eVar, 1, id7Var, null);
                    break;
                case 2:
                    gqbVar = (gqb) h13VarC.s(k9eVar, 2, c, null);
                    break;
                case 3:
                    str2 = (String) h13VarC.s(k9eVar, 3, id7Var, null);
                    break;
                case 4:
                    str3 = (String) h13VarC.s(k9eVar, 4, id7Var, null);
                    break;
                case 5:
                    str4 = (String) h13VarC.s(k9eVar, iK, id7Var, null);
                    break;
                case 6:
                    str5 = (String) h13VarC.s(k9eVar, iK, id7Var, null);
                    break;
                case 7:
                    str6 = (String) h13VarC.s(k9eVar, iK, id7Var, null);
                    break;
                default:
                    ds.r(bjb.n("Unexpected index: ", iK));
                    return null;
            }
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        hqb hqbVar = (hqb) obj;
        hqbVar.getClass();
        k9e k9eVar = d;
        i13 i13VarC = yp4Var.c(k9eVar);
        i13VarC.w(k9eVar, 0, hqbVar.q);
        i13VarC.o(k9eVar, 1, b, hqbVar.t);
        i13VarC.o(k9eVar, 2, c, hqbVar.u);
        String str = hqbVar.v;
        if (str != null) {
            i13VarC.w(k9eVar, 3, str);
        }
        String str2 = hqbVar.w;
        if (str2 != null) {
            i13VarC.w(k9eVar, 4, str2);
        }
        String str3 = hqbVar.x;
        if (str3 != null) {
            i13VarC.w(k9eVar, 5, str3);
        }
        String str4 = hqbVar.y;
        if (str4 != null) {
            i13VarC.w(k9eVar, 6, str4);
        }
        String str5 = hqbVar.z;
        if (str5 != null) {
            i13VarC.w(k9eVar, 7, str5);
        }
        i13VarC.a(k9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return d;
    }
}
