package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface rgg extends Closeable {
    rr5 J();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z);
}
