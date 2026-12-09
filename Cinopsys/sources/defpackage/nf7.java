package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class nf7 {
    public static final boolean a;
    public static final AtomicBoolean b;

    static {
        boolean z;
        try {
            Class.forName("android.os.Build");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
        b = new AtomicBoolean(false);
    }

    public static final ff8 a(String str) {
        if (!a) {
            return if8.c(str);
        }
        byte b2 = 1;
        if (b.compareAndSet(false, true)) {
            Thread thread = new Thread(new vs(b2), "ktor-slf4j-init");
            thread.setDaemon(true);
            thread.start();
        }
        return new mf7(str);
    }
}
