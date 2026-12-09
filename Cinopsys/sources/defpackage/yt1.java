package defpackage;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yt1 implements Iterable, Serializable {
    public static final tt1 t = new tt1(k67.b);
    public static final ae0 u;
    public int q;

    static {
        u = qr.a() ? new ae0((byte) 9) : new ae0((byte) 6);
    }

    public static int d(int i, int i2, int i3) {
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

    public static tt1 e(byte[] bArr, int i, int i2) {
        d(i, i + i2, bArr.length);
        return new tt1(u.c(bArr, i, i2));
    }

    public abstract byte b(int i);

    public abstract void f(int i, byte[] bArr);

    public final int hashCode() {
        int i = this.q;
        if (i != 0) {
            return i;
        }
        int size = size();
        tt1 tt1Var = (tt1) this;
        int i2 = tt1Var.i();
        int i3 = size;
        for (int i4 = i2; i4 < i2 + size; i4++) {
            i3 = (i3 * 31) + tt1Var.v[i4];
        }
        if (i3 == 0) {
            i3 = 1;
        }
        this.q = i3;
        return i3;
    }

    public abstract int size();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = c6e.b0(this);
        } else {
            tt1 tt1Var = (tt1) this;
            int iD = d(0, 47, tt1Var.size());
            strConcat = c6e.b0(iD == 0 ? t : new nt1(tt1Var.v, tt1Var.i(), iD)).concat("...");
        }
        return tb2.q(b3.n("<ByteString@", size, hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
