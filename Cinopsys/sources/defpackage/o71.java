package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o71 extends Exception {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o71(String str, byte b) {
        super("Bad Content-Type format: ".concat(str));
        this.q = b;
        switch (b) {
            case 2:
                str.getClass();
                super(str);
                break;
            case 7:
                str.getClass();
                super(str);
                break;
            default:
                break;
        }
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.q) {
            case 8:
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o71(Throwable th, zkk zkkVar, StackTraceElement[] stackTraceElementArr) {
        super(zkkVar.toString(), th);
        this.q = (byte) 8;
        setStackTrace(stackTraceElementArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o71(int i) {
        super(bjb.C(i, "HTTP "));
        this.q = (byte) 4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o71(byte b) {
        super("comment_error_unsupported");
        this.q = b;
        switch (b) {
            case 5:
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o71(byte b, String str, boolean z) {
        super(str);
        this.q = b;
    }
}
