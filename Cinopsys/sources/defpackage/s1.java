package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s1 implements g78 {
    public static final Object v = new Object();
    public static final boolean w;
    public static final h8e x;
    public volatile Object q;
    public volatile c1 t;
    public volatile q1 u;

    static {
        boolean z;
        h8e j1Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        w = z;
        String property = System.getProperty("java.runtime.name", "");
        if (property == null || property.contains("Android")) {
            try {
                j1Var = new o1();
            } catch (Error | Exception unused2) {
                j1Var = new j1();
            }
        } else {
            j1Var = new j1();
        }
        x = j1Var;
    }

    public final Object c() throws InterruptedException {
        Object obj;
        q1 q1Var = q1.c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.q;
        if (obj2 != null) {
            return h1.j(obj2);
        }
        q1 q1Var2 = this.u;
        if (q1Var2 != q1Var) {
            q1 q1Var3 = new q1();
            do {
                h8e h8eVar = x;
                h8eVar.S(q1Var3, q1Var2);
                if (h8eVar.s(this, q1Var2, q1Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            e(q1Var3);
                            throw new InterruptedException();
                        }
                        obj = this.q;
                    } while (obj == null);
                    return h1.j(obj);
                }
                q1Var2 = this.u;
            } while (q1Var2 != q1Var);
        }
        Object obj3 = this.q;
        Objects.requireNonNull(obj3);
        return h1.j(obj3);
    }

    public final Object d(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        q1 q1Var = q1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.q;
        if (obj != null) {
            return h1.j(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            q1 q1Var2 = this.u;
            if (q1Var2 != q1Var) {
                q1 q1Var3 = new q1();
                while (true) {
                    h8e h8eVar = x;
                    h8eVar.S(q1Var3, q1Var2);
                    boolean zS = h8eVar.s(this, q1Var2, q1Var3);
                    j2 = j3;
                    if (zS) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                e(q1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.q;
                            if (obj2 != null) {
                                return h1.j(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        e(q1Var3);
                        break;
                    }
                    q1Var2 = this.u;
                    if (q1Var2 != q1Var) {
                        j3 = j2;
                    }
                }
            }
            Object obj3 = this.q;
            Objects.requireNonNull(obj3);
            return h1.j(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.q;
            if (obj4 != null) {
                return h1.j(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbU = bjb.u(j, "Waited ", " ");
        sbU.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbU.toString();
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
                String strL = b3.l(jConvert, strConcat, " ", lowerCase);
                if (z) {
                    strL = strL.concat(",");
                }
                strConcat = strL.concat(" ");
            }
            if (z) {
                strConcat = bjb.k(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(lra.p(string3, " for ", string));
    }

    public final void e(q1 q1Var) {
        q1Var.a = null;
        while (true) {
            q1 q1Var2 = this.u;
            if (q1Var2 != q1.c) {
                q1 q1Var3 = null;
                while (q1Var2 != null) {
                    q1 q1Var4 = q1Var2.b;
                    if (q1Var2.a != null) {
                        q1Var3 = q1Var2;
                    } else if (q1Var3 != null) {
                        q1Var3.b = q1Var4;
                        if (q1Var3.a == null) {
                        }
                    } else if (x.s(this, q1Var2, q1Var4)) {
                    }
                    q1Var2 = q1Var4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return c();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return d(j, timeUnit);
    }
}
