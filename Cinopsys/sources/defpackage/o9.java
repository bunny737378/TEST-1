package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ kb9 t;

    public /* synthetic */ o9(kb9 kb9Var, byte b) {
        this.q = b;
        this.t = kb9Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = false;
        kb9 kb9Var = this.t;
        switch (b) {
            case 0:
                kb9Var.e();
                return Boolean.TRUE;
            case 1:
                kb9Var.e();
                return Boolean.TRUE;
            case 2:
                if (Math.cos((((double) kb9Var.d.h()) * 3.141592653589793d) / 180.0d) < 0.0d) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                kb9Var.e();
                return Boolean.TRUE;
            case 4:
                kb9Var.e();
                return Boolean.TRUE;
            default:
                if (Math.cos((((double) kb9Var.d.h()) * 3.141592653589793d) / 180.0d) < 0.0d) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
