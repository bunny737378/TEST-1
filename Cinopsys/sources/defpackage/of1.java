package defpackage;

import android.os.Build;
import android.os.Trace;
import java.text.BreakIterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class of1 {
    public static final zk4 a = new zk4(new wg((byte) 15), (byte) 1);
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static Boolean c;

    public static final void a(final b40 b40Var, final t5h t5hVar, final fn5 fn5Var, final pd8 pd8Var, final List list, final boolean z, uu5 uu5Var) {
        Executor executor = (Executor) uu5Var.k(a);
        if (executor == null || !b(b40Var.t.length())) {
            uu5Var.i0(842552083);
            uu5Var.r(false);
            return;
        }
        uu5Var.i0(841026976);
        final eh7 eh7Var = (eh7) uu5Var.k(x13.j);
        final w04 w04Var = (w04) uu5Var.k(x13.e);
        try {
            executor.execute(new Runnable() { // from class: nf1
                @Override // java.lang.Runnable
                public final void run() {
                    d4a d4aVarC;
                    t5h t5hVar2 = t5hVar;
                    eh7 eh7Var2 = eh7Var;
                    b40 b40Var2 = b40Var;
                    w04 w04Var2 = w04Var;
                    fn5 fn5Var2 = fn5Var;
                    boolean z2 = z;
                    pd8 pd8Var2 = pd8Var;
                    Trace.beginSection("BackgroundTextMeasurement");
                    try {
                        syf syfVarH = xyf.h();
                        d4a d4aVar = syfVarH instanceof d4a ? (d4a) syfVarH : null;
                        if (d4aVar == null || (d4aVarC = d4aVar.C(null, null)) == null) {
                            throw new IllegalStateException("Cannot create a mutable snapshot of a read-only snapshot");
                        }
                        try {
                            syf syfVarJ = d4aVarC.j();
                            try {
                                t5h t5hVarH0 = qgl.h0(t5hVar2, eh7Var2);
                                List list2 = list;
                                if (list2 == null) {
                                    list2 = mp4.q;
                                }
                                new bm2(b40Var2, t5hVarH0, list2, w04Var2, fn5Var2, z2, pd8Var2).i();
                                AtomicBoolean atomicBoolean = of1.b;
                                if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
                                    BreakIterator.getLineInstance();
                                }
                                syf.q(syfVarJ);
                                d4aVarC.w().x();
                                d4aVarC.c();
                                Trace.endSection();
                            } catch (Throwable th) {
                                syf.q(syfVarJ);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                d4aVarC.c();
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
        uu5Var.r(false);
    }

    public static final boolean b(int i) {
        if (Build.VERSION.SDK_INT >= 28 && i >= 8 && i < 1000) {
            Boolean boolValueOf = c;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
                c = boolValueOf;
            }
            if (boolValueOf.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
