package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s7a implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ Integer u;

    public /* synthetic */ s7a(Integer num, gt5 gt5Var) {
        this.q = (byte) 0;
        this.u = num;
        this.t = gt5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Integer num = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                if (num != null) {
                    gt5Var.j(num);
                }
                break;
            case 1:
                gt5Var.j(new bvd(num.intValue()));
                break;
            default:
                gt5Var.j(new jwe(num.intValue()));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ s7a(gt5 gt5Var, Integer num, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = num;
    }
}
