package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class oqa extends jra {
    public static final oqa d;
    public static final oqa e;
    public static final oqa f;
    public static final oqa g;
    public final /* synthetic */ byte c;

    static {
        int i = 1;
        d = new oqa(i, 2, (byte) 0);
        int i2 = 1;
        e = new oqa(i2, i2, (byte) 1);
        f = new oqa(i, 2, (byte) 2);
        int i3 = 1;
        g = new oqa(i3, i3, (byte) 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oqa(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        switch (this.c) {
            case 0:
                Object objB = ((et5) hj2Var.c(0)).b();
                nu5 nu5Var = (nu5) hj2Var.c(1);
                int iB = hj2Var.b(0);
                nu5Var.getClass();
                cvfVar.X(cvfVar.c(nu5Var), objB);
                dd0Var.v(iB, objB);
                dd0Var.b(objB);
                break;
            case 1:
                nu5 nu5Var2 = (nu5) hj2Var.c(0);
                int iB2 = hj2Var.b(0);
                dd0Var.p();
                nu5Var2.getClass();
                dd0Var.a(iB2, cvfVar.E(cvfVar.c(nu5Var2)));
                break;
            case 2:
                Object objC = hj2Var.c(0);
                nu5 nu5Var3 = (nu5) hj2Var.c(1);
                int iB3 = hj2Var.b(0);
                if (objC instanceof x2d) {
                    htaVar.j((x2d) objC);
                }
                Object objM = cvfVar.M(cvfVar.c(nu5Var3), iB3, objC);
                if (objM instanceof x2d) {
                    htaVar.f((x2d) objM);
                } else if (objM instanceof f0d) {
                    ((f0d) objM).d();
                }
                break;
            default:
                Object objC2 = hj2Var.c(0);
                int iB4 = hj2Var.b(0);
                if (objC2 instanceof x2d) {
                    htaVar.j((x2d) objC2);
                }
                Object objM2 = cvfVar.M(cvfVar.t, iB4, objC2);
                if (objM2 instanceof x2d) {
                    htaVar.f((x2d) objM2);
                } else if (objM2 instanceof f0d) {
                    ((f0d) objM2).d();
                }
                break;
        }
    }

    @Override // defpackage.jra
    public final nu5 b(hj2 hj2Var) {
        switch (this.c) {
            case 0:
                return (nu5) hj2Var.c(1);
            case 1:
                return (nu5) hj2Var.c(0);
            default:
                return super.b(hj2Var);
        }
    }
}
