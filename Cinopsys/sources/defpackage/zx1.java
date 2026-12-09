package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zx1 implements ay1 {
    public final /* synthetic */ byte q;
    public final Object t;

    public /* synthetic */ zx1(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.ay1
    public final void a(Throwable th) {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                ((gt5) obj).j(th);
                break;
            default:
                ((md4) obj).a();
                break;
        }
    }

    public final String toString() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return "CancelHandler.UserSupplied[" + ((gt5) obj).getClass().getSimpleName() + '@' + bv3.x(this) + ']';
            default:
                return "DisposeOnCancel[" + ((md4) obj) + ']';
        }
    }
}
