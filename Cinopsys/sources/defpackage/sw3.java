package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class sw3 extends jz4 implements Runnable {
    public static final sw3 C;
    public static final long D;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Long l;
        sw3 sw3Var = new sw3();
        C = sw3Var;
        sw3Var.l0(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        D = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // defpackage.kz3
    public final md4 g(long j, Runnable runnable, yb3 yb3Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return qca.q;
        }
        long jNanoTime = System.nanoTime();
        gz4 gz4Var = new gz4(j2 + jNanoTime, runnable);
        u0(jNanoTime, gz4Var);
        return gz4Var;
    }

    @Override // defpackage.jz4
    public final void o0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.o0(runnable);
    }

    @Override // defpackage.jz4
    public final Thread r0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(C.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a8h.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    v0();
                    if (s0()) {
                        return;
                    }
                } else {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long jM0 = m0();
                        if (jM0 == Long.MAX_VALUE) {
                            long jNanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = D + jNanoTime;
                            }
                            long j2 = j - jNanoTime;
                            if (j2 <= 0) {
                                _thread = null;
                                v0();
                                if (!s0()) {
                                    break;
                                } else {
                                    return;
                                }
                            }
                            if (jM0 > j2) {
                                jM0 = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (jM0 > 0) {
                            int i2 = debugStatus;
                            if (i2 == 2 || i2 == 3) {
                                _thread = null;
                                v0();
                                if (!s0()) {
                                    break;
                                } else {
                                    return;
                                }
                            }
                            LockSupport.parkNanos(this, jM0);
                        }
                    }
                }
            }
            r0();
        } catch (Throwable th) {
            _thread = null;
            v0();
            if (!s0()) {
                r0();
            }
            throw th;
        }
    }

    @Override // defpackage.jz4, defpackage.ez4
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.jz4
    public final void t0(long j, hz4 hz4Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // defpackage.ac3
    public final String toString() {
        return "DefaultExecutor";
    }

    public final synchronized void v0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = gf0.a;
            unsafe.putObjectVolatile(this, jz4.A, (Object) null);
            unsafe.putObjectVolatile(this, jz4.y, (Object) null);
            notifyAll();
        }
    }
}
