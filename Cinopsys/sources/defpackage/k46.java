package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k46 extends Exception {
    public final /* synthetic */ byte q;

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        switch (this.q) {
            case 2:
                synchronized (this) {
                    setStackTrace(new StackTraceElement[0]);
                }
                return this;
            default:
                return super.fillInStackTrace();
        }
    }
}
