package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ja1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ l76 t;

    public /* synthetic */ ja1(l76 l76Var, byte b) {
        this.q = b;
        this.t = l76Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        l76 l76Var = this.t;
        switch (b) {
            case 0:
                l76Var.a(13);
                break;
            case 1:
                l76Var.a(26);
                break;
            case 2:
                l76Var.a(13);
                break;
            default:
                l76Var.a(13);
                break;
        }
        return woiVar;
    }
}
