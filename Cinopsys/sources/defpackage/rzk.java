package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class rzk implements Iterable, Serializable {
    public static final tzk t = new tzk(m1l.a);
    public int q = 0;

    static {
        int i = gzk.a;
    }

    public static int m(int i, int i2, int i3) {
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

    public static tzk o(byte[] bArr, int i, int i2) {
        try {
            m(i, i + i2, bArr.length);
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return new tzk(bArr2);
        } catch (c2l e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static /* bridge */ /* synthetic */ boolean p(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        m(i, i4, bArr.length);
        m(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract byte b(int i);

    public abstract int d(int i, int i2);

    public abstract int e();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rzk)) {
            return false;
        }
        rzk rzkVar = (rzk) obj;
        int iE = e();
        if (iE != rzkVar.e()) {
            return false;
        }
        if (iE == 0) {
            return true;
        }
        int i = this.q;
        int i2 = rzkVar.q;
        if (i == 0 || i2 == 0 || i == i2) {
            return l(rzkVar);
        }
        return false;
    }

    public abstract rzk f(int i, int i2);

    public final int hashCode() {
        int iD = this.q;
        if (iD == 0) {
            int iE = e();
            iD = d(iE, iE);
            if (iD == 0) {
                iD = 1;
            }
            this.q = iD;
        }
        return iD;
    }

    public abstract void i(int i, byte[] bArr);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new mt1(this);
    }

    public abstract void k(ij2 ij2Var);

    public abstract boolean l(rzk rzkVar);

    public final String toString() {
        byte[] bArr;
        String strConcat;
        byte[] bArr2;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iE = e();
        if (e() <= 50) {
            int iE2 = e();
            if (iE2 == 0) {
                bArr2 = m1l.a;
            } else {
                byte[] bArr3 = new byte[iE2];
                i(iE2, bArr3);
                bArr2 = bArr3;
            }
            strConcat = xuh.N(bArr2);
        } else {
            rzk rzkVarF = f(0, 47);
            int iE3 = rzkVarF.e();
            if (iE3 == 0) {
                bArr = m1l.a;
            } else {
                byte[] bArr4 = new byte[iE3];
                rzkVarF.i(iE3, bArr4);
                bArr = bArr4;
            }
            strConcat = xuh.N(bArr).concat("...");
        }
        return tb2.q(b3.n("<ByteString@", iE, hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
