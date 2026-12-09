package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class zmk implements Closeable {
    public static final ty t = new ty(2);
    public int q;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.q;
        if (i <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.q = i - 1;
    }
}
