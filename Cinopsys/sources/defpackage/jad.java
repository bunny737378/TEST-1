package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class jad {
    public final wvi a;
    public long b;
    public int c;

    public jad() {
        uug uugVar = uug.t;
        if (uugVar == null) {
            Pattern pattern = wvi.b;
            uugVar = new uug((byte) 1);
            uug.t = uugVar;
        }
        wvi wviVar = wvi.c;
        if (wviVar == null) {
            wviVar = new wvi(uugVar);
            wvi.c = wviVar;
        }
        this.a = wviVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public final synchronized boolean a() {
        boolean z;
        if (this.c != 0) {
            this.a.a.getClass();
            if (System.currentTimeMillis() <= this.b) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        return z;
    }

    public final synchronized void b(int i) {
        long jMin;
        if ((i >= 200 && i < 300) || i == 401 || i == 404) {
            synchronized (this) {
                try {
                    this.c = 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        this.c++;
        synchronized (this) {
            if (i == 429 || (i >= 500 && i < 600)) {
                try {
                    jMin = (long) Math.min(Math.pow(2.0d, this.c) + ((long) (Math.random() * 1000.0d)), 1800000.0d);
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                jMin = 86400000;
            }
            this.a.a.getClass();
            this.b = System.currentTimeMillis() + jMin;
        }
        return;
        throw th;
    }
}
