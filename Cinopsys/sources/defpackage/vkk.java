package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class vkk {
    public static final ukk c = new ukk(0);
    public final AtomicBoolean a = new AtomicBoolean();
    public final AtomicInteger b = new AtomicInteger();

    public static int a(wkk wkkVar, pkk pkkVar, rn3 rn3Var) {
        vkk vkkVar = (vkk) c.r(pkkVar, rn3Var);
        AtomicInteger atomicInteger = vkkVar.b;
        AtomicBoolean atomicBoolean = vkkVar.a;
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        if (wkkVar == wkk.a || !atomicBoolean.compareAndSet(false, true)) {
            return -1;
        }
        try {
            wkkVar.a();
            atomicBoolean.set(false);
            atomicInteger.addAndGet(-iIncrementAndGet);
            return iIncrementAndGet - 1;
        } catch (Throwable th) {
            atomicBoolean.set(false);
            throw th;
        }
    }
}
