package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class o6l implements ThreadFactory {
    public final ThreadFactory a = Executors.defaultThreadFactory();

    public o6l(u8l u8lVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.a.newThread(runnable);
        threadNewThread.setName("ScionClientUpload");
        return threadNewThread;
    }
}
