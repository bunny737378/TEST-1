package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fh8 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gh8 t;

    public /* synthetic */ fh8(gh8 gh8Var, byte b) {
        this.q = b;
        this.t = gh8Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        gh8 gh8Var = this.t;
        switch (b) {
            case 0:
                gh8Var.v1();
                return woi.a;
            case 1:
                return new rma(gh8Var.U);
            default:
                dh7 dh7Var = (dh7) gh8Var.S.getValue();
                return new rma(dh7Var != null ? dh7Var.Y(0L) : 9205357640488583168L);
        }
    }
}
