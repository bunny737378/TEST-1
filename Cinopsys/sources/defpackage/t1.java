package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class t1 implements h78 {
    public static final Object v = new Object();
    public static final go7 w = new go7(i1.class);
    public static final boolean x;
    public static final bki y;
    public volatile Object q;
    public volatile d1 t;
    public volatile r1 u;

    static {
        boolean z;
        bki l1Var;
        Throwable th;
        bki p1Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        x = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable e = null;
        if (property == null || property.contains("Android")) {
            try {
                p1Var = new p1();
            } catch (Error | Exception e2) {
                try {
                    l1Var = new k1();
                } catch (Error | Exception e3) {
                    e = e3;
                    l1Var = new l1();
                }
                bki bkiVar = l1Var;
                th = e2;
                p1Var = bkiVar;
            }
        } else {
            try {
                p1Var = new k1();
            } catch (NoClassDefFoundError unused2) {
                p1Var = new l1();
            }
        }
        th = null;
        y = p1Var;
        if (e != null) {
            go7 go7Var = w;
            Logger loggerA = go7Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            go7Var.a().log(level, "AtomicReferenceFieldUpdaterAtomicHelper is broken!", e);
        }
    }

    public final void c(r1 r1Var) {
        r1Var.a = null;
        while (true) {
            r1 r1Var2 = this.u;
            if (r1Var2 != r1.c) {
                r1 r1Var3 = null;
                while (r1Var2 != null) {
                    r1 r1Var4 = r1Var2.b;
                    if (r1Var2.a != null) {
                        r1Var3 = r1Var2;
                    } else if (r1Var3 != null) {
                        r1Var3.b = r1Var4;
                        if (r1Var3.a == null) {
                        }
                    } else if (y.k(this, r1Var2, r1Var4)) {
                    }
                    r1Var2 = r1Var4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
