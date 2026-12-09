package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ia1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ nb1 t;

    public /* synthetic */ ia1(nb1 nb1Var, byte b) {
        this.q = b;
        this.t = nb1Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = false;
        nb1 nb1Var = this.t;
        switch (b) {
            case 0:
                return Boolean.valueOf(nb1Var.d.b());
            case 1:
                if (((Number) nb1Var.f.d()).floatValue() > 0.5f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                if (((Number) nb1Var.f.d()).floatValue() > 0.4f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                return Float.valueOf(((Number) nb1Var.f.d()).floatValue());
            case 4:
                nb1Var.b();
                return Boolean.TRUE;
            case 5:
                nb1Var.e();
                return Boolean.TRUE;
            case 6:
                nb1Var.e();
                return Boolean.TRUE;
            default:
                Boolean bool = (Boolean) nb1Var.j.getValue();
                bool.getClass();
                return bool;
        }
    }
}
