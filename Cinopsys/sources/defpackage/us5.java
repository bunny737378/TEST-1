package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class us5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ zs5 t;

    public /* synthetic */ us5(zs5 zs5Var, byte b) {
        this.q = b;
        this.t = zs5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        zs5 zs5Var = this.t;
        switch (b) {
            case 0:
                n5g n5gVar = zs5Var.d;
                if (!((xs5) n5gVar.getValue()).c && !((xs5) n5gVar.getValue()).e) {
                    i53.A(e9e.r(zs5Var), null, null, new l6(zs5Var, null, (byte) 16), 3);
                }
                break;
            case 1:
                zs5Var.g();
                break;
            default:
                zs5Var.g();
                break;
        }
        return woiVar;
    }
}
