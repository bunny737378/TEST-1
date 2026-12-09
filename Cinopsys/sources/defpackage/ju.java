package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ju implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ y64 t;

    public /* synthetic */ ju(y64 y64Var, byte b) {
        this.q = b;
        this.t = y64Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        y64 y64Var = this.t;
        switch (b) {
            case 0:
                y64Var.show();
                return new mu(y64Var, (byte) 0);
            default:
                if (y64Var.x.a) {
                    y64Var.w.b();
                }
                return woi.a;
        }
    }
}
