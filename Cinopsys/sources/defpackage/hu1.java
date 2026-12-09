package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;

/* JADX INFO: loaded from: classes.dex */
public final class hu1 implements Closeable, Flushable {
    public final kc4 q;

    public hu1(File file, long j) {
        wc7 wc7Var = mb5.q;
        String str = p6b.t;
        p6b p6bVarO = bg2.o(file);
        wc7Var.getClass();
        oyg oygVar = oyg.l;
        oygVar.getClass();
        this.q = new kc4(wc7Var, p6bVarO, j, oygVar);
    }

    public final void c(bad badVar) {
        badVar.getClass();
        kc4 kc4Var = this.q;
        String strO = ayc.O(badVar.a);
        synchronized (kc4Var) {
            strO.getClass();
            kc4Var.m();
            kc4Var.c();
            kc4.E(strO);
            dc4 dc4Var = (dc4) kc4Var.A.get(strO);
            if (dc4Var == null) {
                return;
            }
            kc4Var.z(dc4Var);
            if (kc4Var.y <= kc4Var.u) {
                kc4Var.G = false;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.q.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.q.flush();
    }
}
