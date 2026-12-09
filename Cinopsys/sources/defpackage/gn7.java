package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gn7 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hn7 t;

    public /* synthetic */ gn7(hn7 hn7Var, byte b) {
        this.q = b;
        this.t = hn7Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        hn7 hn7Var = this.t;
        switch (b) {
            case 0:
                return Float.valueOf(hn7Var.H.c());
            case 1:
                return Float.valueOf(hn7Var.H.e());
            default:
                return Float.valueOf(hn7Var.H.a() - hn7Var.H.d());
        }
    }
}
