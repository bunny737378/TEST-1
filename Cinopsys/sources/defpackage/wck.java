package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class wck {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(wck.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = gf0.a;
        g = unsafe.objectFieldOffset(wck.class.getDeclaredField("lastScheduledTask$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(wck.class, "producerIndex$volatile");
        h = unsafe.objectFieldOffset(wck.class.getDeclaredField("producerIndex$volatile"));
        f = unsafe.objectFieldOffset(wck.class.getDeclaredField("consumerIndex$volatile"));
        d = AtomicIntegerFieldUpdater.newUpdater(wck.class, "blockingTasksInBuffer$volatile");
        e = unsafe.objectFieldOffset(wck.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final gyg a(gyg gygVar) {
        if (b() == 127) {
            return gygVar;
        }
        if (gygVar.t) {
            d.incrementAndGet(this);
        }
        int intVolatile = gf0.a.getIntVolatile(this, h) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, gygVar);
                c.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int b() {
        return gf0.a.getIntVolatile(this, h) - gf0.a.getIntVolatile(this, f);
    }

    public final gyg c() {
        gyg gygVar;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, h) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            wck wckVar = this;
            if (unsafe.compareAndSwapInt(wckVar, j, intVolatile, intVolatile + 1) && (gygVar = (gyg) wckVar.a.getAndSet(i, null)) != null) {
                if (gygVar.t) {
                    d.decrementAndGet(wckVar);
                }
                return gygVar;
            }
            this = wckVar;
        }
    }

    public final gyg d(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        gyg gygVar = (gyg) atomicReferenceArray.get(i2);
        if (gygVar != null && gygVar.t == z) {
            while (!atomicReferenceArray.compareAndSet(i2, gygVar, null)) {
                if (atomicReferenceArray.get(i2) != gygVar) {
                }
            }
            if (z) {
                d.decrementAndGet(this);
            }
            return gygVar;
        }
        return null;
    }
}
