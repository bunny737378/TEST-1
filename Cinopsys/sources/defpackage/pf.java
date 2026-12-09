package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pf implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ int u;

    public /* synthetic */ pf(gt5 gt5Var, int i, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = i;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                return Float.valueOf(((Number) gt5Var.j(Integer.valueOf(i))).floatValue());
            case 1:
                gt5Var.j(Integer.valueOf(i));
                return woiVar;
            case 2:
                gt5Var.j(Integer.valueOf(i));
                return woiVar;
            case 3:
                gt5Var.j(Integer.valueOf(i));
                return woiVar;
            case 4:
                gt5Var.j(Integer.valueOf(i));
                return woiVar;
            case 5:
                gt5Var.j(Integer.valueOf(i));
                return Boolean.TRUE;
            case 6:
                gt5Var.j(Integer.valueOf(i));
                return woiVar;
            case 7:
                gt5Var.j(Integer.valueOf(i));
                return woiVar;
            case 8:
                gt5Var.j(Integer.valueOf(i));
                return woiVar;
            case 9:
                gt5Var.j(Integer.valueOf(i));
                return woiVar;
            case 10:
                gt5Var.j(Integer.valueOf(i));
                return woiVar;
            case 11:
                gt5Var.j(Double.valueOf(i));
                return woiVar;
            case 12:
                gt5Var.j(Double.valueOf(i));
                return Boolean.TRUE;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                gt5Var.j(Double.valueOf(((double) i) - 0.5d));
                return Boolean.TRUE;
            case 14:
                gt5Var.j(Double.valueOf(i));
                return Boolean.TRUE;
            case 15:
                gt5Var.j(Double.valueOf(((double) i) - 0.5d));
                return Boolean.TRUE;
            case 16:
                gt5Var.j(new iwd(i));
                return woiVar;
            case 17:
                gt5Var.j(new ewe(i));
                return woiVar;
            default:
                gt5Var.j(Integer.valueOf(i));
                return woiVar;
        }
    }
}
