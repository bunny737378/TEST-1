package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class r5e extends h23 implements yca {
    public static final /* synthetic */ AtomicIntegerFieldUpdater w = AtomicIntegerFieldUpdater.newUpdater(r5e.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long x = gf0.a.objectFieldOffset(r5e.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long v;

    public r5e(long j, r5e r5eVar, int i) {
        super(r5eVar);
        this.v = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // defpackage.h23
    public final boolean d() {
        return gf0.a.getIntVolatile(this, x) == g() && c() != null;
    }

    public final boolean f() {
        return w.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, yb3 yb3Var);

    public final void i() {
        if (w.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = x;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            r5e r5eVar = this;
            if (unsafe.compareAndSwapInt(r5eVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = r5eVar;
        }
    }
}
