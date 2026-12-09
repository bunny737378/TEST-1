package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes.dex */
public final class ov extends Handler {
    public static final ov a = new ov();

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        logRecord.getClass();
        CopyOnWriteArraySet copyOnWriteArraySet = nv.a;
        String loggerName = logRecord.getLoggerName();
        loggerName.getClass();
        int iR = k2g.r(logRecord);
        String message = logRecord.getMessage();
        message.getClass();
        nv.a(loggerName, iR, message, logRecord.getThrown());
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }
}
