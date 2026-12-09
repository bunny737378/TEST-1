package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c64 extends RuntimeException {
    public final transient yb3 q;

    public c64(yb3 yb3Var) {
        this.q = yb3Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return String.valueOf(this.q);
    }
}
