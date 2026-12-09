package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vx1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ xqe t;

    public /* synthetic */ vx1(xqe xqeVar, byte b) {
        this.q = b;
        this.t = xqeVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        xqe xqeVar = this.t;
        switch (b) {
            case 0:
                return xqeVar.d();
            case 1:
                return xqeVar.d();
            default:
                return Boolean.valueOf(((yqe) xqeVar.e.i.getValue()) != yqe.q);
        }
    }
}
