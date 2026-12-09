package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sk implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ boolean u;

    public /* synthetic */ sk(byte b, gt5 gt5Var, boolean z) {
        this.q = b;
        this.t = gt5Var;
        this.u = z;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(Boolean.valueOf(!z));
                return woiVar;
            case 1:
                gt5Var.j(Boolean.valueOf(!z));
                return woiVar;
            case 2:
                gt5Var.j(Boolean.valueOf(!z));
                return woiVar;
            case 3:
                gt5Var.j(z ? ix9.a : cw9.a);
                return woiVar;
            case 4:
                gt5Var.j(z ? mx9.a : tv9.a);
                return woiVar;
            case 5:
                gt5Var.j(z ? nx9.a : yv9.a);
                return woiVar;
            case 6:
                gt5Var.j(new tw9(z));
                return woiVar;
            case 7:
                gt5Var.j(z ? mwd.a : ovd.a);
                return woiVar;
            case 8:
                gt5Var.j(Boolean.valueOf(!z));
                return woiVar;
            case 9:
                gt5Var.j(Boolean.valueOf(!z));
                return woiVar;
            case 10:
                gt5Var.j(Boolean.valueOf(!z));
                return woiVar;
            case 11:
                gt5Var.j(Boolean.valueOf(!z));
                return woiVar;
            case 12:
                gt5Var.j(Boolean.valueOf(!z));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                gt5Var.j(Boolean.valueOf(z));
                return Boolean.TRUE;
            default:
                gt5Var.j(Boolean.valueOf(!z));
                return woiVar;
        }
    }
}
