package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z0 extends Throwable {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0() {
        super("Failure occurred while trying to finish a future.");
        this.q = (byte) 1;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.q) {
            case 0:
            case 1:
            case 3:
                return this;
            case 2:
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z0(String str, byte b) {
        super(str);
        this.q = b;
    }
}
