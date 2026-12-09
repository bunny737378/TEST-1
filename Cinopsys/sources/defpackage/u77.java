package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u77 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ short t;
    public final /* synthetic */ cz2 u;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public /* synthetic */ u77(long j, cz2 cz2Var, int i) {
        this.t = (int) j;
        this.u = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.u;
        short s = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zr4.a(s, cz2Var, (uu5) obj, nal.K(55));
                break;
            default:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    sr9 sr9VarM = ttf.m(pr9.q, 1080.0f, s);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarM);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    fk2.t(0, cz2Var, uu5Var, true);
                }
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u77(int i, cz2 cz2Var) {
        this.t = i;
        this.u = cz2Var;
    }
}
