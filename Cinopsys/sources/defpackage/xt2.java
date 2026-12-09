package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xt2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ yth u;

    public /* synthetic */ xt2(gt5 gt5Var, yth ythVar, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = ythVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        yth ythVar = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(Long.valueOf(ythVar.a));
                break;
            case 1:
                gt5Var.j(Long.valueOf(ythVar.a));
                break;
            case 2:
                gt5Var.j(ythVar);
                break;
            case 3:
                gt5Var.j(Long.valueOf(ythVar.a));
                break;
            default:
                gt5Var.j(Long.valueOf(ythVar.a));
                break;
        }
        return woiVar;
    }
}
