package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sa1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ nb1 t;

    public /* synthetic */ sa1(nb1 nb1Var, byte b) {
        this.q = b;
        this.t = nb1Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        nb1 nb1Var = this.t;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.c(zsk.t(((Number) nb1Var.f.d()).floatValue(), 0.0f, 1.0f));
                break;
            default:
                if (((Number) ((yz) obj).d()).floatValue() < 0.03f) {
                    nb1Var.d.d(false);
                }
                break;
        }
        return woiVar;
    }
}
