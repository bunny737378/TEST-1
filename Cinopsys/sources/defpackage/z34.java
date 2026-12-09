package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z34 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qx3 t;

    public /* synthetic */ z34(qx3 qx3Var, byte b) {
        this.q = b;
        this.t = qx3Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        qx3 qx3Var = this.t;
        switch (b) {
            case 0:
                return Integer.valueOf(qx3Var.p());
            case 1:
                return Float.valueOf(((b4b) qx3Var.e.v).h());
            case 2:
                return Integer.valueOf(((c4b) qx3Var.e.u).h());
            case 3:
                return Integer.valueOf(qx3Var.p());
            case 4:
                return Integer.valueOf(((c4b) qx3Var.e.u).h());
            case 5:
                return Boolean.valueOf(((c4b) qx3Var.e.u).h() == 2);
            case 6:
                return Integer.valueOf(qx3Var.p());
            case 7:
                return Integer.valueOf(qx3Var.p());
            case 8:
                return Integer.valueOf(qx3Var.p());
            case 9:
                return Integer.valueOf(qx3Var.p());
            case 10:
                return Integer.valueOf(qx3Var.p());
            case 11:
                return Boolean.valueOf(qx3Var.l.a());
            case 12:
                return Integer.valueOf(qx3Var.p());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return Integer.valueOf(qx3Var.p());
            default:
                return Integer.valueOf(qx3Var.p());
        }
    }
}
