package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iu5 implements sv5 {
    public static final iu5 a;
    private static final i9e descriptor;

    static {
        iu5 iu5Var = new iu5();
        a = iu5Var;
        zlb zlbVar = new zlb("io.ktor.util.date.GMTDate", iu5Var, 9);
        zlbVar.l("seconds", false);
        zlbVar.l("minutes", false);
        zlbVar.l("hours", false);
        zlbVar.l("dayOfWeek", false);
        zlbVar.l("dayOfMonth", false);
        zlbVar.l("dayOfYear", false);
        zlbVar.l("month", false);
        zlbVar.l("year", false);
        zlbVar.l("timestamp", false);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = ku5.B;
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var, y47Var, zj7VarArr[3].getValue(), y47Var, y47Var, zj7VarArr[6].getValue(), y47Var, hg8.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = ku5.B;
        Object obj = null;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        int iT4 = 0;
        int iT5 = 0;
        int iT6 = 0;
        h9j h9jVar = null;
        long jE = 0;
        boolean z = true;
        as9 as9Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    iT2 = h13VarC.t(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iT3 = h13VarC.t(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    h9jVar = (h9j) h13VarC.s(i9eVar, 3, (id7) zj7VarArr[3].getValue(), h9jVar);
                    i |= 8;
                    break;
                case 4:
                    iT4 = h13VarC.t(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    iT5 = h13VarC.t(i9eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    as9Var = (as9) h13VarC.s(i9eVar, 6, (id7) zj7VarArr[6].getValue(), as9Var);
                    i |= 64;
                    break;
                case 7:
                    iT6 = h13VarC.t(i9eVar, 7);
                    i |= 128;
                    continue;
                case 8:
                    jE = h13VarC.E(i9eVar, 8);
                    i |= 256;
                    continue;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new ku5(i, iT, iT2, iT3, h9jVar, iT4, iT5, as9Var, iT6, jE);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ku5 ku5Var = (ku5) obj;
        ku5Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = ku5.B;
        i13VarC.v(0, ku5Var.q, i9eVar);
        i13VarC.v(1, ku5Var.t, i9eVar);
        i13VarC.v(2, ku5Var.u, i9eVar);
        i13VarC.o(i9eVar, 3, (id7) zj7VarArr[3].getValue(), ku5Var.v);
        i13VarC.v(4, ku5Var.w, i9eVar);
        i13VarC.v(5, ku5Var.x, i9eVar);
        i13VarC.o(i9eVar, 6, (id7) zj7VarArr[6].getValue(), ku5Var.y);
        i13VarC.v(7, ku5Var.z, i9eVar);
        i13VarC.j(i9eVar, 8, ku5Var.A);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
