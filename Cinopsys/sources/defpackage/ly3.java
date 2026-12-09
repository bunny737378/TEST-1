package defpackage;

import java.io.Serializable;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class ly3 implements ThreadFactory {
    public final /* synthetic */ byte a;
    public final Object b;

    public ly3() {
        this.a = (byte) 0;
        this.b = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + ((AtomicInteger) obj).getAndIncrement());
                return thread;
            case 1:
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(new k05(runnable));
                threadNewThread.setName("awaitEvenIfOnMainThread task continuation executor" + ((AtomicLong) obj).getAndIncrement());
                return threadNewThread;
            case 2:
                return new Thread(new n0(runnable, (byte) 13), (String) obj);
            default:
                Thread threadNewThread2 = ((ThreadFactory) obj).newThread(runnable);
                threadNewThread2.setName("ScionFrontendApi");
                return threadNewThread2;
        }
    }

    public ly3(uyk uykVar) {
        this.a = (byte) 3;
        this.b = Executors.defaultThreadFactory();
    }

    public /* synthetic */ ly3(Serializable serializable, byte b) {
        this.a = b;
        this.b = serializable;
    }
}
