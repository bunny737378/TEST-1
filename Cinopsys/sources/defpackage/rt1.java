package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class rt1 implements Iterable, Serializable {
    public static final ut1 t = new ut1(l67.a);
    public int q = 0;

    static {
        if (rr.a()) {
            return;
        }
        new ae0((byte) 7);
    }

    public static int b(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            ds.l(tb2.k(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            ds.l(bjb.i(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        ds.l(bjb.i(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static boolean k(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        b(i, i4, bArr.length);
        b(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract void d(int i, byte[] bArr);

    public abstract boolean e(rt1 rt1Var);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rt1)) {
            return false;
        }
        rt1 rt1Var = (rt1) obj;
        int size = size();
        if (size != rt1Var.size()) {
            return false;
        }
        if (size == 0) {
            return true;
        }
        int i = this.q;
        int i2 = rt1Var.q;
        if (i == 0 || i2 == 0 || i == i2) {
            return e(rt1Var);
        }
        return false;
    }

    public abstract byte f(int i);

    public final int hashCode() {
        int i = this.q;
        if (i == 0) {
            int size = size();
            i = i(size, size);
            if (i == 0) {
                i = 1;
            }
            this.q = i;
        }
        return i;
    }

    public abstract int i(int i, int i2);

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new mt1(this);
    }

    public abstract rt1 l(int i, int i2);

    public abstract void m(ij2 ij2Var);

    public abstract int size();

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return tb2.q(b3.n("<ByteString@", size(), hexString, " size=", " contents=\""), size() <= 50 ? h6e.e0(this) : h6e.e0(l(0, 47)).concat("..."), "\">");
    }
}
