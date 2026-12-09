package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mj2 {
    public static final Logger b = Logger.getLogger(mj2.class.getName());
    public static final boolean c = dqi.e;
    public ztk a;

    public static int a(int i) {
        return e((i << 1) ^ (i >> 31));
    }

    public static int b(long j) {
        return f((j << 1) ^ (j >> 63));
    }

    public static int c(String str) {
        int length;
        try {
            length = svi.a(str);
        } catch (pvi unused) {
            length = str.getBytes(k67.a).length;
        }
        return e(length) + length;
    }

    public static int d(int i) {
        return e(i << 3);
    }

    public static int e(int i) {
        return tb2.b(i, 9, 352) >>> 6;
    }

    public static int f(long j) {
        return tb2.c(9, 640, j) >>> 6;
    }

    public final void g(String str, pvi pviVar) throws kj2 {
        b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) pviVar);
        byte[] bytes = str.getBytes(k67.a);
        try {
            v(bytes.length);
            q(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(e);
        }
    }

    public abstract void h(byte b2);

    public abstract void i(int i, boolean z);

    public abstract void j(int i, yt1 yt1Var);

    public abstract void k(int i, int i2);

    public abstract void l(int i);

    public abstract void m(int i, long j);

    public abstract void n(long j);

    public abstract void o(int i, int i2);

    public abstract void p(int i);

    public abstract void q(byte[] bArr, int i, int i2);

    public abstract void r(int i, n2 n2Var, qod qodVar);

    public abstract void s(int i, String str);

    public abstract void t(int i, int i2);

    public abstract void u(int i, int i2);

    public abstract void v(int i);

    public abstract void w(int i, long j);

    public abstract void x(long j);
}
