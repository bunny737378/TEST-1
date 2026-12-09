package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mm implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ cz2 u;

    public /* synthetic */ mm(cz2 cz2Var, cz2 cz2Var2, byte b) {
        this.q = b;
        this.t = cz2Var;
        this.u = cz2Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.u;
        cz2 cz2Var2 = this.t;
        byte b2 = 1;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    float f = ((cf4) uu5Var.k(x57.c)).q;
                    if (Float.isNaN(f)) {
                        f = 0.0f;
                    }
                    pm.b(((cf4) zsk.x(new cf4(8.0f - (f - qr1.i())), new cf4(0.0f), new cf4(8.0f))).q, ul8.N(-459506658, new mm(cz2Var2, cz2Var, b2), uu5Var), uu5Var, 384);
                }
                break;
            default:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    cz2Var2.p(uu5Var, 0);
                    if (cz2Var == null) {
                        uu5Var.i0(-1102003461);
                    } else {
                        uu5Var.i0(795735494);
                        cz2Var.p(uu5Var, 0);
                    }
                    uu5Var.r(false);
                }
                break;
        }
        return woiVar;
    }
}
