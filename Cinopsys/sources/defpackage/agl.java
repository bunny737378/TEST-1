package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public abstract class agl {
    public static final AtomicReference a;
    public static final cyk b;
    public static final WeakHashMap c;
    public static final ty d;

    static {
        rx6.q("androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl", "com.google.apps.tiktok.tracing.contrib.mdd.MddTraceFlush", new String[0]);
        a = new AtomicReference(j2d.B);
        b = new cyk((byte) 16);
        c = new WeakHashMap();
        d = new ty((byte) 4);
    }

    public static ufl a() {
        mgl mglVarC = c();
        ufl uflVar = mglVarC.b;
        if (uflVar != null && uflVar != egl.y) {
            return uflVar;
        }
        k46 k46Var = dgl.x;
        bgl bglVar = bgl.c;
        long jA = bglVar.a() & (-61441);
        long jA2 = bglVar.a() >>> 2;
        UUID uuid = bglVar.a;
        UUID uuid2 = new UUID(uuid.getMostSignificantBits() ^ jA, uuid.getLeastSignificantBits() ^ jA2);
        String strC = ufl.c(uuid2);
        rx6 rx6Var = (rx6) a.get();
        if (!rx6Var.isEmpty()) {
            rx6Var.forEach(new Consumer() { // from class: cgl
                @Override // java.util.function.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    if (obj != null) {
                        throw new ClassCastException();
                    }
                    k46 k46Var2 = dgl.x;
                    throw null;
                }
            });
        }
        k46 k46Var2 = dgl.x;
        return new dgl("<missing root>", uuid2, strC, mglVarC);
    }

    public static ufl b(mgl mglVar, ufl uflVar) {
        mglVar.getClass();
        ufl uflVar2 = mglVar.b;
        if (uflVar2 != uflVar) {
            if (uflVar2 == null) {
                mglVar.a = Build.VERSION.SDK_INT >= 29 ? Trace.isEnabled() : qsh.U(b);
            }
            if (mglVar.a) {
                c2i.F(uflVar2, uflVar);
            }
            if (uflVar2 != uflVar) {
                mglVar.b = uflVar;
                return uflVar2;
            }
        }
        return uflVar;
    }

    public static mgl c() {
        return (mgl) d.get();
    }
}
