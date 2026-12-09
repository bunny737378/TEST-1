package defpackage;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes.dex */
public interface ssf extends Closeable, Flushable {
    void V(dp1 dp1Var, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    kbh d();

    void flush();
}
