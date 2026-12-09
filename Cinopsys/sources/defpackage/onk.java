package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class onk implements Iterable, Serializable {
    public static final nnk t = new nnk(qok.a);
    public int q = 0;

    static {
        int i = knk.a;
    }

    public static nnk m(byte[] bArr, int i, int i2) {
        try {
            return o(bArr, i, i2);
        } catch (vok e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static nnk o(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return t;
        }
        q(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new nnk(bArr2);
    }

    public static int q(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static /* synthetic */ boolean r(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        q(i, i4, bArr.length);
        q(i2, i3 + i2, bArr2.length);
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

    public abstract int d();

    public abstract mnk e(int i, int i2);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof onk)) {
            return false;
        }
        onk onkVar = (onk) obj;
        int iD = d();
        if (iD != onkVar.d()) {
            return false;
        }
        if (iD == 0) {
            return true;
        }
        int i = this.q;
        int i2 = onkVar.q;
        if (i == 0 || i2 == 0 || i == i2) {
            return k(onkVar);
        }
        return false;
    }

    public abstract void f(int i, byte[] bArr);

    public final int hashCode() {
        int iL = this.q;
        if (iL == 0) {
            int iD = d();
            iL = l(iD, iD);
            if (iL == 0) {
                iL = 1;
            }
            this.q = iL;
        }
        return iL;
    }

    public abstract void i(znk znkVar);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new mt1(this);
    }

    public abstract boolean k(onk onkVar);

    public abstract int l(int i, int i2);

    public final byte[] p() {
        int iD = d();
        if (iD == 0) {
            return qok.a;
        }
        byte[] bArr = new byte[iD];
        f(iD, bArr);
        return bArr;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iD = d();
        if (d() <= 50) {
            String[] strArr = ppk.a;
            strConcat = ppk.a(p());
        } else {
            mnk mnkVarE = e(0, 47);
            String[] strArr2 = ppk.a;
            strConcat = ppk.a(mnkVarE.p()).concat("...");
        }
        return tb2.q(b3.n("<ByteString@", iD, hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
