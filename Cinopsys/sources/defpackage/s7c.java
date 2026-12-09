package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s7c implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yj2 t;

    public /* synthetic */ s7c(yj2 yj2Var, byte b) {
        this.q = b;
        this.t = yj2Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        yj2 yj2Var = this.t;
        xcd xcdVar = (xcd) obj;
        switch (b) {
            case 0:
                xcdVar.getClass();
                float fC = yj2Var.c();
                float fW = tl8.w(1.0f, 0.88f, yj2Var.c());
                xcdVar.c(1.0f - fC);
                xcdVar.o(fW);
                xcdVar.p(fW);
                xcdVar.v(yfi.a(0.0f, xcdVar.E));
                break;
            default:
                xcdVar.getClass();
                xcdVar.o(tl8.w(1.0f, 0.96f, yj2Var.c()));
                xcdVar.p(tl8.w(1.0f, 0.96f, yj2Var.c()));
                xcdVar.v(yfi.a(1.0f, xcdVar.E));
                break;
        }
        return woiVar;
    }
}
