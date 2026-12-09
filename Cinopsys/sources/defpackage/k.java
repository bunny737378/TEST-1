package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class k extends CancellationException {
    public final transient Object q;

    public k(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.q = obj;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
