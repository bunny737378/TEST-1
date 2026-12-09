package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class st1 implements Iterable, Serializable {
    public static final vt1 t = new vt1(m67.a);
    public static final qt1 u;
    public int q = 0;

    static {
        u = sr.a() ? new akd((byte) 28) : new ae0((byte) 8);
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

    public static vt1 d(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return t;
        }
        b(i, i + i2, bArr.length);
        return new vt1(u.c(bArr, i, i2));
    }

    public static boolean l(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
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

    public abstract void e(int i, byte[] bArr);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof st1)) {
            return false;
        }
        st1 st1Var = (st1) obj;
        int size = size();
        if (size != st1Var.size()) {
            return false;
        }
        if (size == 0) {
            return true;
        }
        int i = this.q;
        int i2 = st1Var.q;
        if (i == 0 || i2 == 0 || i == i2) {
            return f(st1Var);
        }
        return false;
    }

    public abstract boolean f(st1 st1Var);

    public final int hashCode() {
        int iK = this.q;
        if (iK == 0) {
            int size = size();
            iK = k(size, size);
            if (iK == 0) {
                iK = 1;
            }
            this.q = iK;
        }
        return iK;
    }

    public abstract byte i(int i);

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new mt1(this);
    }

    public abstract int k(int i, int i2);

    public abstract st1 m(int i, int i2);

    public abstract void o(bz bzVar);

    public abstract int size();

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return tb2.q(b3.n("<ByteString@", size(), hexString, " size=", " contents=\""), size() <= 50 ? q6e.A(this) : q6e.A(m(0, 47)).concat("..."), "\">");
    }
}
