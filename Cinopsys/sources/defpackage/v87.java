package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v87 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ x87 t;

    public /* synthetic */ v87(x87 x87Var, byte b) {
        this.q = b;
        this.t = x87Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
            case 1:
                return woiVar;
            default:
                return true;
        }
    }
}
