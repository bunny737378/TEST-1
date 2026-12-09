package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class mbh extends CancellationException {
    public final String q;
    public final int t;

    public mbh(String str, int i) {
        super(str);
        this.q = str;
        this.t = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.q;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder("TimeoutCancellationException(");
        sb.append(this.q);
        sb.append(", ");
        return cg5.o(sb, this.t, ')');
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
