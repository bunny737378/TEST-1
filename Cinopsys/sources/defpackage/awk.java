package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class awk implements gxk {
    public static final Object v = new Object();
    public static final fxk w = new fxk(jxk.class);
    public static final boolean x;
    public static final xuh y;
    public volatile Object q;
    public volatile vvk t;
    public volatile zvk u;

    static {
        boolean z;
        xuh xvkVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        x = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property == null || property.contains("Android")) {
            try {
                xvkVar = new yvk();
            } catch (Error | Exception e) {
                try {
                    xvkVar = new wvk();
                } catch (Error | Exception e2) {
                    th3 = e2;
                    xvkVar = new xvk();
                }
                th = th3;
                th2 = e;
            }
        } else {
            try {
                xvkVar = new wvk();
            } catch (NoClassDefFoundError unused2) {
                xvkVar = new xvk();
            }
        }
        th = null;
        th2 = null;
        y = xvkVar;
        if (th != null) {
            fxk fxkVar = w;
            Logger loggerA = fxkVar.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            fxkVar.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void c(zvk zvkVar) {
        zvkVar.a = null;
        while (true) {
            zvk zvkVar2 = this.u;
            if (zvkVar2 != zvk.c) {
                zvk zvkVar3 = null;
                while (zvkVar2 != null) {
                    zvk zvkVar4 = zvkVar2.b;
                    if (zvkVar2.a != null) {
                        zvkVar3 = zvkVar2;
                    } else if (zvkVar3 != null) {
                        zvkVar3.b = zvkVar4;
                        if (zvkVar3.a == null) {
                        }
                    } else if (y.W(this, zvkVar2, zvkVar4)) {
                    }
                    zvkVar2 = zvkVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
