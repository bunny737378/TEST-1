package defpackage;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class fxk {
    public final wtk a = new wtk();
    public final String b;
    public volatile Logger c;

    public fxk(Class cls) {
        this.b = cls.getName();
    }

    public final Logger a() {
        Logger logger = this.c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.a) {
            Logger logger2 = this.c;
            if (logger2 != null) {
                return logger2;
            }
            Logger logger3 = Logger.getLogger(this.b);
            this.c = logger3;
            return logger3;
        }
    }
}
