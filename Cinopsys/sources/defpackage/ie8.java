package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class ie8 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(ie8.class, Object.class, "_cur$volatile");
    public static final /* synthetic */ long b = gf0.a.objectFieldOffset(ie8.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new ke8(8, false);

    public final boolean a(Runnable runnable) {
        ie8 ie8Var;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = b;
            ke8 ke8Var = (ke8) unsafe.getObjectVolatile(this, j);
            int iA = ke8Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                ke8 ke8VarC = ke8Var.c();
                while (true) {
                    Unsafe unsafe2 = gf0.a;
                    ie8Var = this;
                    if (unsafe2.compareAndSwapObject(ie8Var, b, ke8Var, ke8VarC) || unsafe2.getObjectVolatile(ie8Var, j) != ke8Var) {
                        break;
                    }
                    this = ie8Var;
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                ie8Var = this;
            }
            this = ie8Var;
        }
    }

    public final int b() {
        ke8 ke8Var = (ke8) gf0.a.getObjectVolatile(this, b);
        ke8Var.getClass();
        long longVolatile = gf0.a.getLongVolatile(ke8Var, ke8.g);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final Object c() {
        ie8 ie8Var;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = b;
            ke8 ke8Var = (ke8) unsafe.getObjectVolatile(this, j);
            Object objD = ke8Var.d();
            if (objD != ke8.e) {
                return objD;
            }
            ke8 ke8VarC = ke8Var.c();
            while (true) {
                ie8Var = this;
                if (gf0.a.compareAndSwapObject(ie8Var, b, ke8Var, ke8VarC) || gf0.a.getObjectVolatile(ie8Var, j) != ke8Var) {
                    break;
                }
                this = ie8Var;
            }
            this = ie8Var;
        }
    }
}
